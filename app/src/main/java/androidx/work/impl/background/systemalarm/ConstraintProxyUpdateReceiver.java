package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import p320i2.AbstractC6340v;
import p329j2.C6428S;
import p411s2.AbstractC7230z;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    static final String f19703a = AbstractC6340v.m31331i("ConstrntProxyUpdtRecvr");

    /* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class RunnableC4199a implements Runnable {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Intent f19704n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ Context f19705o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ BroadcastReceiver.PendingResult f19706p;

        RunnableC4199a(Intent intent, Context context, BroadcastReceiver.PendingResult pendingResult) {
            this.f19704n = intent;
            this.f19705o = context;
            this.f19706p = pendingResult;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                boolean booleanExtra = this.f19704n.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                boolean booleanExtra2 = this.f19704n.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                boolean booleanExtra3 = this.f19704n.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                boolean booleanExtra4 = this.f19704n.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                AbstractC6340v.m31329e().mo31332a(ConstraintProxyUpdateReceiver.f19703a, "Updating proxies: (BatteryNotLowProxy (" + booleanExtra + "), BatteryChargingProxy (" + booleanExtra2 + "), StorageNotLowProxy (" + booleanExtra3 + "), NetworkStateProxy (" + booleanExtra4 + "), ");
                AbstractC7230z.m34027c(this.f19705o, ConstraintProxy.BatteryNotLowProxy.class, booleanExtra);
                AbstractC7230z.m34027c(this.f19705o, ConstraintProxy.BatteryChargingProxy.class, booleanExtra2);
                AbstractC7230z.m34027c(this.f19705o, ConstraintProxy.StorageNotLowProxy.class, booleanExtra3);
                AbstractC7230z.m34027c(this.f19705o, ConstraintProxy.NetworkStateProxy.class, booleanExtra4);
            } finally {
                this.f19706p.finish();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static Intent m22105a(Context context, boolean z8, boolean z9, boolean z10, boolean z11) {
        Intent intent = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
        intent.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
        intent.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z8).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z9).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z10).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z11);
        return intent;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if ("androidx.work.impl.background.systemalarm.UpdateProxies".equals(action)) {
            C6428S.m31566l(context).m31576r().mo34564d(new RunnableC4199a(intent, context, goAsync()));
            return;
        }
        AbstractC6340v.m31329e().mo31332a(f19703a, "Ignoring unknown action " + action);
    }
}
