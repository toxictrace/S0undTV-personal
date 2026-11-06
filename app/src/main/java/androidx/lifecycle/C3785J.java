package androidx.lifecycle;

import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: androidx.lifecycle.J */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3785J implements InterfaceC3818o {

    /* JADX INFO: renamed from: n */
    private final C3789N f17229n;

    public C3785J(C3789N c3789n) {
        AbstractC6232n.m31003e(c3789n, "provider");
        this.f17229n = c3789n;
    }

    @Override // androidx.lifecycle.InterfaceC3818o
    /* JADX INFO: renamed from: c */
    public void mo13172c(InterfaceC3820q interfaceC3820q, AbstractC3816m.a aVar) {
        AbstractC6232n.m31003e(interfaceC3820q, "source");
        AbstractC6232n.m31003e(aVar, "event");
        if (aVar == AbstractC3816m.a.ON_CREATE) {
            interfaceC3820q.mo14807s().mo19019c(this);
            this.f17229n.m18942e();
        } else {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + aVar).toString());
        }
    }
}
