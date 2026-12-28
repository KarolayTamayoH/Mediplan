package pe.mediplan.alarmspike;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public final class SpikeActivity extends Activity {
    private TextView status;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        status = new TextView(this);
        panel.addView(status);
        addButton(panel, "Permitir alarmas exactas", () -> {
            if (Build.VERSION.SDK_INT >= 31) {
                startActivity(new Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM,
                        Uri.parse("package:" + getPackageName())));
            }
        });
        addButton(panel, "Permitir notificaciones", () -> {
            if (Build.VERSION.SDK_INT >= 33) {
                requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, 1);
            }
        });
        addButton(panel, "Programar ambos avisos de prueba", () -> start(60, false));
        addButton(panel, "Programar solo la alarma principal", () -> start(60, true));
        setContentView(panel);
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateStatus();
    }

    @Override
    public void onRequestPermissionsResult(
            int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        updateStatus();
    }

    private void start(int leadSeconds, boolean principalOnly) {
        SpikeAlarms.start(this, leadSeconds, principalOnly);
        updateStatus();
    }

    private void updateStatus() {
        status.setText("Prueba de alarmas con recordatorios ficticios\n"
                + "Alarmas exactas: " + (SpikeAlarms.exactAllowed(this) ? "permitidas" : "denegadas")
                + "\nNotificaciones: "
                + (SpikeAlarms.notificationsAllowed(this) ? "permitidas" : "denegadas")
                + "\nConsulta Logcat con la etiqueta MediPlanAlarmSpike.");
    }

    private void addButton(LinearLayout panel, String label, Runnable action) {
        Button button = new Button(this);
        button.setText(label);
        button.setOnClickListener(view -> action.run());
        panel.addView(button);
    }
}
