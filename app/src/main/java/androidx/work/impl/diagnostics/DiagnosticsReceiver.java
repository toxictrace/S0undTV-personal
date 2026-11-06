package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import p320i2.AbstractC6310O;
import p320i2.AbstractC6340v;
import p320i2.C6343y;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    private static final String f19763a = AbstractC6340v.m31331i("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        AbstractC6340v.m31329e().mo31332a(f19763a, "Requesting diagnostics");
        try {
            AbstractC6310O.m31238d(context).m31240a(C6343y.m31343e(DiagnosticsWorker.class));
        } catch (IllegalStateException e9) {
            AbstractC6340v.m31329e().mo31335d(f19763a, "WorkManager is not initialized", e9);
        }
    }
}
