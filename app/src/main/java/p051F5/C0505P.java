package p051F5;

import p069H5.InterfaceC0955b;
import p133O6.InterfaceC1807a;

/* JADX INFO: renamed from: F5.P */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0505P implements InterfaceC0955b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1807a f2192a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1807a f2193b;

    public C0505P(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2) {
        this.f2192a = interfaceC1807a;
        this.f2193b = interfaceC1807a2;
    }

    /* JADX INFO: renamed from: a */
    public static C0505P m2521a(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2) {
        return new C0505P(interfaceC1807a, interfaceC1807a2);
    }

    /* JADX INFO: renamed from: c */
    public static C0504O m2522c(InterfaceC0513Y interfaceC0513Y, InterfaceC0516a0 interfaceC0516a0) {
        return new C0504O(interfaceC0513Y, interfaceC0516a0);
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0504O get() {
        return m2522c((InterfaceC0513Y) this.f2192a.get(), (InterfaceC0516a0) this.f2193b.get());
    }
}
