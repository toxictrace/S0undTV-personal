package p051F5;

import p069H5.InterfaceC0955b;
import p078I5.C1147j;
import p133O6.InterfaceC1807a;
import p205W6.InterfaceC2721i;
import p216Y.InterfaceC2913i;

/* JADX INFO: renamed from: F5.W */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0511W implements InterfaceC0955b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1807a f2245a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1807a f2246b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1807a f2247c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC1807a f2248d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC1807a f2249e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC1807a f2250f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC1807a f2251g;

    public C0511W(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2, InterfaceC1807a interfaceC1807a3, InterfaceC1807a interfaceC1807a4, InterfaceC1807a interfaceC1807a5, InterfaceC1807a interfaceC1807a6, InterfaceC1807a interfaceC1807a7) {
        this.f2245a = interfaceC1807a;
        this.f2246b = interfaceC1807a2;
        this.f2247c = interfaceC1807a3;
        this.f2248d = interfaceC1807a4;
        this.f2249e = interfaceC1807a5;
        this.f2250f = interfaceC1807a6;
        this.f2251g = interfaceC1807a7;
    }

    /* JADX INFO: renamed from: a */
    public static C0511W m2560a(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2, InterfaceC1807a interfaceC1807a3, InterfaceC1807a interfaceC1807a4, InterfaceC1807a interfaceC1807a5, InterfaceC1807a interfaceC1807a6, InterfaceC1807a interfaceC1807a7) {
        return new C0511W(interfaceC1807a, interfaceC1807a2, interfaceC1807a3, interfaceC1807a4, interfaceC1807a5, interfaceC1807a6, interfaceC1807a7);
    }

    /* JADX INFO: renamed from: c */
    public static C0510V m2561c(C1147j c1147j, C0504O c0504o, InterfaceC0501L interfaceC0501L, InterfaceC0513Y interfaceC0513Y, InterfaceC2913i interfaceC2913i, InterfaceC0540x interfaceC0540x, InterfaceC2721i interfaceC2721i) {
        return new C0510V(c1147j, c0504o, interfaceC0501L, interfaceC0513Y, interfaceC2913i, interfaceC0540x, interfaceC2721i);
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0510V get() {
        return m2561c((C1147j) this.f2245a.get(), (C0504O) this.f2246b.get(), (InterfaceC0501L) this.f2247c.get(), (InterfaceC0513Y) this.f2248d.get(), (InterfaceC2913i) this.f2249e.get(), (InterfaceC0540x) this.f2250f.get(), (InterfaceC2721i) this.f2251g.get());
    }
}
