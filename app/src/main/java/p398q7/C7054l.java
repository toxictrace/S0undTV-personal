package p398q7;

import java.util.concurrent.Future;

/* JADX INFO: renamed from: q7.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C7054l implements InterfaceC7056m {

    /* JADX INFO: renamed from: a */
    private final Future f30744a;

    public C7054l(Future future) {
        this.f30744a = future;
    }

    @Override // p398q7.InterfaceC7056m
    /* JADX INFO: renamed from: a */
    public void mo33274a(Throwable th) {
        this.f30744a.cancel(false);
    }

    public String toString() {
        return "CancelFutureOnCancel[" + this.f30744a + ']';
    }
}
