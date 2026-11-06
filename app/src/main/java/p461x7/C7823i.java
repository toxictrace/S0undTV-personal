package p461x7;

import p398q7.AbstractC7010T;

/* JADX INFO: renamed from: x7.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C7823i extends AbstractRunnableC7822h {

    /* JADX INFO: renamed from: p */
    public final Runnable f34073p;

    public C7823i(Runnable runnable, long j8, boolean z8) {
        super(j8, z8);
        this.f34073p = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f34073p.run();
    }

    public String toString() {
        return "Task[" + AbstractC7010T.m33204a(this.f34073p) + '@' + AbstractC7010T.m33205b(this.f34073p) + ", " + this.f34071n + ", " + AbstractC7824j.m36502c(this.f34072o) + ']';
    }
}
