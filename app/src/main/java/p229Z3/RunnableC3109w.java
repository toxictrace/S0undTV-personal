package p229Z3;

/* JADX INFO: renamed from: Z3.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC3109w implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ C3110x f12830n;

    RunnableC3109w(C3110x c3110x) {
        this.f12830n = c3110x;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3111y c3111y = this.f12830n.f12831a;
        c3111y.f12833e.m13705b(c3111y.f12833e.getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
