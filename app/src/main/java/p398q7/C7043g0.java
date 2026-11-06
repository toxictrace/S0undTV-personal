package p398q7;

import java.util.concurrent.Future;

/* JADX INFO: renamed from: q7.g0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C7043g0 implements InterfaceC7046h0 {

    /* JADX INFO: renamed from: n */
    private final Future f30737n;

    public C7043g0(Future future) {
        this.f30737n = future;
    }

    @Override // p398q7.InterfaceC7046h0
    /* JADX INFO: renamed from: j */
    public void mo13619j() {
        this.f30737n.cancel(false);
    }

    public String toString() {
        return "DisposableFutureHandle[" + this.f30737n + ']';
    }
}
