package p051F5;

import p069H5.InterfaceC0955b;
import p133O6.InterfaceC1807a;

/* JADX INFO: renamed from: F5.H */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0497H implements InterfaceC0955b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1807a f2154a;

    public C0497H(InterfaceC1807a interfaceC1807a) {
        this.f2154a = interfaceC1807a;
    }

    /* JADX INFO: renamed from: a */
    public static C0497H m2490a(InterfaceC1807a interfaceC1807a) {
        return new C0497H(interfaceC1807a);
    }

    /* JADX INFO: renamed from: c */
    public static C0496G m2491c(C0504O c0504o) {
        return new C0496G(c0504o);
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0496G get() {
        return m2491c((C0504O) this.f2154a.get());
    }
}
