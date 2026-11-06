package p078I5;

import p051F5.InterfaceC0513Y;
import p069H5.InterfaceC0955b;
import p133O6.InterfaceC1807a;
import p205W6.InterfaceC2721i;
import p216Y.InterfaceC2913i;

/* JADX INFO: renamed from: I5.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1151n implements InterfaceC0955b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1807a f4591a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1807a f4592b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1807a f4593c;

    public C1151n(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2, InterfaceC1807a interfaceC1807a3) {
        this.f4591a = interfaceC1807a;
        this.f4592b = interfaceC1807a2;
        this.f4593c = interfaceC1807a3;
    }

    /* JADX INFO: renamed from: a */
    public static C1151n m5141a(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2, InterfaceC1807a interfaceC1807a3) {
        return new C1151n(interfaceC1807a, interfaceC1807a2, interfaceC1807a3);
    }

    /* JADX INFO: renamed from: c */
    public static C1150m m5142c(InterfaceC2721i interfaceC2721i, InterfaceC0513Y interfaceC0513Y, InterfaceC2913i interfaceC2913i) {
        return new C1150m(interfaceC2721i, interfaceC0513Y, interfaceC2913i);
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1150m get() {
        return m5142c((InterfaceC2721i) this.f4591a.get(), (InterfaceC0513Y) this.f4592b.get(), (InterfaceC2913i) this.f4593c.get());
    }
}
