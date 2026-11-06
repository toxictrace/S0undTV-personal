package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import p320i2.AbstractC6340v;
import p329j2.C6428S;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    private static final String f19708a = AbstractC6340v.m31331i("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        AbstractC6340v.m31329e().mo31332a(f19708a, "Received intent " + intent);
        try {
            C6428S.m31566l(context).m31579u(goAsync());
        } catch (IllegalStateException e9) {
            AbstractC6340v.m31329e().mo31335d(f19708a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e9);
        }
    }
}
