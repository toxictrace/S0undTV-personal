package p051F5;

import p069H5.InterfaceC0955b;
import p078I5.C1147j;
import p133O6.InterfaceC1807a;
import p149Q4.C2178f;
import p205W6.InterfaceC2721i;

/* JADX INFO: renamed from: F5.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0536t implements InterfaceC0955b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1807a f2337a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1807a f2338b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1807a f2339c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC1807a f2340d;

    public C0536t(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2, InterfaceC1807a interfaceC1807a3, InterfaceC1807a interfaceC1807a4) {
        this.f2337a = interfaceC1807a;
        this.f2338b = interfaceC1807a2;
        this.f2339c = interfaceC1807a3;
        this.f2340d = interfaceC1807a4;
    }

    /* JADX INFO: renamed from: a */
    public static C0536t m2603a(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2, InterfaceC1807a interfaceC1807a3, InterfaceC1807a interfaceC1807a4) {
        return new C0536t(interfaceC1807a, interfaceC1807a2, interfaceC1807a3, interfaceC1807a4);
    }

    /* JADX INFO: renamed from: c */
    public static C0529m m2604c(C2178f c2178f, C1147j c1147j, InterfaceC2721i interfaceC2721i, C0507S c0507s) {
        return new C0529m(c2178f, c1147j, interfaceC2721i, c0507s);
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0529m get() {
        return m2604c((C2178f) this.f2337a.get(), (C1147j) this.f2338b.get(), (InterfaceC2721i) this.f2339c.get(), (C0507S) this.f2340d.get());
    }
}
