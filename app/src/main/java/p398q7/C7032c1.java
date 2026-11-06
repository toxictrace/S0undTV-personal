package p398q7;

import p205W6.InterfaceC2721i;

/* JADX INFO: renamed from: q7.c1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7032c1 extends AbstractC6993K {

    /* JADX INFO: renamed from: p */
    public static final C7032c1 f30719p = new C7032c1();

    private C7032c1() {
    }

    @Override // p398q7.AbstractC6993K
    /* JADX INFO: renamed from: d1 */
    public void mo21992d1(InterfaceC2721i interfaceC2721i, Runnable runnable) {
        C7044g1 c7044g1 = (C7044g1) interfaceC2721i.mo10367c(C7044g1.f30738p);
        if (c7044g1 == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        c7044g1.f30739o = true;
    }

    @Override // p398q7.AbstractC6993K
    /* JADX INFO: renamed from: f1 */
    public boolean mo21993f1(InterfaceC2721i interfaceC2721i) {
        return false;
    }

    @Override // p398q7.AbstractC6993K
    /* JADX INFO: renamed from: h1 */
    public AbstractC6993K mo33185h1(int i8, String str) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // p398q7.AbstractC6993K
    public String toString() {
        return "Dispatchers.Unconfined";
    }
}
