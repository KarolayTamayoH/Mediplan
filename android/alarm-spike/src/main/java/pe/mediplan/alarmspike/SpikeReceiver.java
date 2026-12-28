package pe.mediplan.alarmspike;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public final class SpikeReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        if (Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())) {
            SpikeAlarms.restore(context);
        } else if (SpikeAlarms.FIRE.equals(intent.getAction())) {
            SpikeAlarms.receive(context, intent);
        }
    }
}
