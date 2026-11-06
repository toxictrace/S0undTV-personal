package p051F5;

import p069H5.InterfaceC0955b;
import p133O6.InterfaceC1807a;

/* JADX INFO: renamed from: F5.T */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0508T implements InterfaceC0955b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1807a f2203a;

    public C0508T(InterfaceC1807a interfaceC1807a) {
        this.f2203a = interfaceC1807a;
    }

    /* JADX INFO: renamed from: a */
    public static C0508T m2531a(InterfaceC1807a interfaceC1807a) {
        return new C0508T(interfaceC1807a);
    }

    /* JADX INFO: renamed from: c */
    public static C0507S m2532c(InterfaceC0509U interfaceC0509U) {
        return new C0507S(interfaceC0509U);
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0507S get() {
        return m2532c((InterfaceC0509U) this.f2203a.get());
    }
}
