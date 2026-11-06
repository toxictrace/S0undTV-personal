package androidx.lifecycle;

import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: androidx.lifecycle.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3807d implements InterfaceC3818o {

    /* JADX INFO: renamed from: n */
    private final InterfaceC3813j[] f17277n;

    public C3807d(InterfaceC3813j[] interfaceC3813jArr) {
        AbstractC6232n.m31003e(interfaceC3813jArr, "generatedAdapters");
        this.f17277n = interfaceC3813jArr;
    }

    @Override // androidx.lifecycle.InterfaceC3818o
    /* JADX INFO: renamed from: c */
    public void mo13172c(InterfaceC3820q interfaceC3820q, AbstractC3816m.a aVar) {
        AbstractC6232n.m31003e(interfaceC3820q, "source");
        AbstractC6232n.m31003e(aVar, "event");
        C3829z c3829z = new C3829z();
        for (InterfaceC3813j interfaceC3813j : this.f17277n) {
            interfaceC3813j.mo19013a(interfaceC3820q, aVar, false, c3829z);
        }
        for (InterfaceC3813j interfaceC3813j2 : this.f17277n) {
            interfaceC3813j2.mo19013a(interfaceC3820q, aVar, true, c3829z);
        }
    }
}
