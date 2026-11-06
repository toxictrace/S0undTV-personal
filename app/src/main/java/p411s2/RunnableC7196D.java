package p411s2;

import p305g7.AbstractC6232n;
import p320i2.AbstractC6340v;
import p329j2.C6457t;
import p329j2.C6462y;

/* JADX INFO: renamed from: s2.D */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC7196D implements Runnable {

    /* JADX INFO: renamed from: n */
    private final C6457t f31328n;

    /* JADX INFO: renamed from: o */
    private final C6462y f31329o;

    /* JADX INFO: renamed from: p */
    private final boolean f31330p;

    /* JADX INFO: renamed from: q */
    private final int f31331q;

    public RunnableC7196D(C6457t c6457t, C6462y c6462y, boolean z8, int i8) {
        AbstractC6232n.m31003e(c6457t, "processor");
        AbstractC6232n.m31003e(c6462y, "token");
        this.f31328n = c6457t;
        this.f31329o = c6462y;
        this.f31330p = z8;
        this.f31331q = i8;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zM31663s = this.f31330p ? this.f31328n.m31663s(this.f31329o, this.f31331q) : this.f31328n.m31664t(this.f31329o, this.f31331q);
        AbstractC6340v.m31329e().mo31332a(AbstractC6340v.m31331i("StopWorkRunnable"), "StopWorkRunnable for " + this.f31329o.m31668a().m33541b() + "; Processor.stopWork = " + zM31663s);
    }
}
