package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Iterator;
import java.util.List;
import p320i2.AbstractC6340v;
import p320i2.C6322d;
import p320i2.EnumC6341w;
import p402r2.C7123w;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class ConstraintProxy extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    private static final String f19702a = AbstractC6340v.m31331i("ConstraintProxy");

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class BatteryChargingProxy extends ConstraintProxy {
        @Override // androidx.work.impl.background.systemalarm.ConstraintProxy, android.content.BroadcastReceiver
        public /* bridge */ /* synthetic */ void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class BatteryNotLowProxy extends ConstraintProxy {
        @Override // androidx.work.impl.background.systemalarm.ConstraintProxy, android.content.BroadcastReceiver
        public /* bridge */ /* synthetic */ void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class NetworkStateProxy extends ConstraintProxy {
        @Override // androidx.work.impl.background.systemalarm.ConstraintProxy, android.content.BroadcastReceiver
        public /* bridge */ /* synthetic */ void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class StorageNotLowProxy extends ConstraintProxy {
        @Override // androidx.work.impl.background.systemalarm.ConstraintProxy, android.content.BroadcastReceiver
        public /* bridge */ /* synthetic */ void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
        }
    }

    ConstraintProxy() {
    }

    /* JADX INFO: renamed from: a */
    static void m22104a(Context context, List list) {
        Iterator it = list.iterator();
        boolean zM31285h = false;
        boolean zM31286i = false;
        boolean zM31288k = false;
        boolean z8 = false;
        while (it.hasNext()) {
            C6322d c6322d = ((C7123w) it.next()).f31024j;
            zM31285h |= c6322d.m31285h();
            zM31286i |= c6322d.m31286i();
            zM31288k |= c6322d.m31288k();
            z8 |= c6322d.m31283f() != EnumC6341w.NOT_REQUIRED;
            if (zM31285h && zM31286i && zM31288k && z8) {
                break;
            }
        }
        context.sendBroadcast(ConstraintProxyUpdateReceiver.m22105a(context, zM31285h, zM31286i, zM31288k, z8));
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        AbstractC6340v.m31329e().mo31332a(f19702a, "onReceive : " + intent);
        context.startService(C4201b.m22112a(context));
    }
}
