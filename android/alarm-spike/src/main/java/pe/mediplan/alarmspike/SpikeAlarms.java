package pe.mediplan.alarmspike;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;

import java.util.UUID;

final class SpikeAlarms {
    static final String FIRE = "pe.mediplan.alarmspike.FIRE";
    private static final String TAG = "MediPlanAlarmSpike";
    private static final String CHANNEL = "synthetic-reminders";
    private static final long GAP_MS = 600_000;

    private enum Alert {
        PREAVISO(1, "Preaviso de prueba"),
        PRINCIPAL(2, "Alarma principal de prueba");

        final int id;
        final String title;

        Alert(int id, String title) {
            this.id = id;
            this.title = title;
        }

        String receiptKey() {
            return name() + ".received";
        }
    }

    private SpikeAlarms() {}

    static void start(Context context, int leadSeconds, boolean principalOnly) {
        var alarmManager = context.getSystemService(AlarmManager.class);
        var notifications = context.getSystemService(NotificationManager.class);
        var state = state(context);
        String previousRun = state.getString("run", null);
        String run = UUID.randomUUID().toString();
        long preaviso = System.currentTimeMillis() + leadSeconds * 1000L;
        var edit = state.edit().clear().putString("run", run)
                .putLong(Alert.PRINCIPAL.name(), preaviso + GAP_MS);
        if (!principalOnly) {
            edit.putLong(Alert.PREAVISO.name(), preaviso);
        }
        if (!edit.commit()) {
            record("state_write_failed", run, null, 0);
            return;
        }
        for (Alert alert : Alert.values()) {
            if (previousRun != null) {
                PendingIntent previous = alarmIntent(context, alert, previousRun,
                        PendingIntent.FLAG_NO_CREATE);
                if (previous != null) {
                    alarmManager.cancel(previous);
                    previous.cancel();
                }
            }
            notifications.cancel(alert.id);
        }
        schedulePending(context, "start");
    }

    static void restore(Context context) {
        schedulePending(context, "boot");
    }

    private static void schedulePending(Context context, String source) {
        var state = state(context);
        String run = state.getString("run", null);
        if (run == null) {
            return;
        }
        var alarms = context.getSystemService(AlarmManager.class);
        for (Alert alert : Alert.values()) {
            long target = state.getLong(alert.name(), 0);
            if (target == 0 || state.contains(alert.receiptKey())) {
                continue;
            }
            if (target <= System.currentTimeMillis()) {
                record(source + "_expired", run, alert, target);
            } else if (!exactAllowed(context)) {
                record(source + "_exact_denied", run, alert, target);
            } else {
                try {
                    alarms.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, target,
                            alarmIntent(context, alert, run, 0));
                    record(source + "_scheduled", run, alert, target);
                } catch (SecurityException denied) {
                    record(source + "_exact_denied", run, alert, target);
                }
            }
        }
    }

    static void receive(Context context, Intent intent) {
        var state = state(context);
        String run = intent.getStringExtra("run");
        if (run == null || !run.equals(state.getString("run", null))) {
            return;
        }
        Alert alert = Alert.valueOf(intent.getStringExtra("alert"));
        long target = state.getLong(alert.name(), 0);
        if (target == 0 || state.contains(alert.receiptKey())) {
            record("ignored_duplicate_or_disabled", run, alert, target);
            return;
        }
        record("received", run, alert, target);
        if (!state.edit().putLong(alert.receiptKey(), System.currentTimeMillis()).commit()) {
            record("receipt_write_failed", run, alert, target);
            return;
        }

        var notifications = context.getSystemService(NotificationManager.class);
        notifications.createNotificationChannel(new NotificationChannel(
                CHANNEL, "Alarmas de prueba", NotificationManager.IMPORTANCE_HIGH));
        if (!notificationsAllowed(context)) {
            record("notification_denied", run, alert, target);
            return;
        }
        var notification = new Notification.Builder(context, CHANNEL)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle(alert.title)
                .setContentText("Recordatorio ficticio")
                .setCategory(Notification.CATEGORY_REMINDER)
                .setVisibility(Notification.VISIBILITY_PRIVATE)
                .build();
        try {
            notifications.notify(alert.id, notification);
            record("notification_submitted", run, alert, target);
        } catch (SecurityException denied) {
            record("notification_denied", run, alert, target);
        }
    }

    static boolean exactAllowed(Context context) {
        return Build.VERSION.SDK_INT < 31
                || context.getSystemService(AlarmManager.class).canScheduleExactAlarms();
    }

    static boolean notificationsAllowed(Context context) {
        var notifications = context.getSystemService(NotificationManager.class);
        var channel = notifications.getNotificationChannel(CHANNEL);
        return notifications.areNotificationsEnabled()
                && (channel == null || channel.getImportance() != NotificationManager.IMPORTANCE_NONE);
    }

    private static PendingIntent alarmIntent(Context context, Alert alert, String run, int flags) {
        var intent = new Intent(context, SpikeReceiver.class).setAction(FIRE)
                .setData(Uri.parse("alarmspike://test/" + run + "/" + alert.name()))
                .putExtra("alert", alert.name()).putExtra("run", run);
        return PendingIntent.getBroadcast(context, alert.id, intent,
                flags | PendingIntent.FLAG_IMMUTABLE);
    }

    private static SharedPreferences state(Context context) {
        return context.getSharedPreferences("synthetic-run", Context.MODE_PRIVATE);
    }

    private static void record(String event, String run, Alert alert, long plannedMs) {
        Log.i(TAG, "event=" + event + " run=" + run
                + " alert=" + (alert == null ? "-" : alert.name())
                + " planned_ms=" + plannedMs + " actual_ms=" + System.currentTimeMillis()
                + " elapsed_ms=" + SystemClock.elapsedRealtime());
    }
}
