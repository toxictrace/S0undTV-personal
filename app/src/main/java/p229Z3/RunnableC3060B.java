package p229Z3;

import android.util.Log;
import p211X3.C2835b;

/* JADX INFO: renamed from: Z3.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC3060B implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ C2835b f12721n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ C3061C f12722o;

    RunnableC3060B(C3061C c3061c, C2835b c2835b) {
        this.f12722o = c3061c;
        this.f12721n = c2835b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3061C c3061c = this.f12722o;
        C3111y c3111y = (C3111y) c3061c.f12728f.f12805w.get(c3061c.f12724b);
        if (c3111y == null) {
            return;
        }
        if (!this.f12721n.m13342n()) {
            c3111y.m14208H(this.f12721n, null);
            return;
        }
        this.f12722o.f12727e = true;
        if (this.f12722o.f12723a.mo13717o()) {
            this.f12722o.m14048i();
            return;
        }
        try {
            C3061C c3061c2 = this.f12722o;
            c3061c2.f12723a.m13707d(null, c3061c2.f12723a.mo13704a());
        } catch (SecurityException e9) {
            Log.e("GoogleApiManager", "Failed to get service from broker. ", e9);
            this.f12722o.f12723a.m13705b("Failed to get service from broker.");
            c3111y.m14208H(new C2835b(10), null);
        }
    }
}
