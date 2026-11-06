package androidx.lifecycle;

import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: androidx.lifecycle.T */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3794T implements InterfaceC3818o {

    /* JADX INFO: renamed from: n */
    private final InterfaceC3813j f17255n;

    public C3794T(InterfaceC3813j interfaceC3813j) {
        AbstractC6232n.m31003e(interfaceC3813j, "generatedAdapter");
        this.f17255n = interfaceC3813j;
    }

    @Override // androidx.lifecycle.InterfaceC3818o
    /* JADX INFO: renamed from: c */
    public void mo13172c(InterfaceC3820q interfaceC3820q, AbstractC3816m.a aVar) {
        AbstractC6232n.m31003e(interfaceC3820q, "source");
        AbstractC6232n.m31003e(aVar, "event");
        this.f17255n.mo19013a(interfaceC3820q, aVar, false, null);
        this.f17255n.mo19013a(interfaceC3820q, aVar, true, null);
    }
}
