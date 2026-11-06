package p051F5;

import p069H5.InterfaceC0955b;
import p078I5.C1147j;
import p133O6.InterfaceC1807a;
import p149Q4.C2178f;
import p205W6.InterfaceC2721i;
import p441v5.InterfaceC7497e;

/* JADX INFO: renamed from: F5.N */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0503N implements InterfaceC0955b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1807a f2185a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1807a f2186b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1807a f2187c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC1807a f2188d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC1807a f2189e;

    public C0503N(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2, InterfaceC1807a interfaceC1807a3, InterfaceC1807a interfaceC1807a4, InterfaceC1807a interfaceC1807a5) {
        this.f2185a = interfaceC1807a;
        this.f2186b = interfaceC1807a2;
        this.f2187c = interfaceC1807a3;
        this.f2188d = interfaceC1807a4;
        this.f2189e = interfaceC1807a5;
    }

    /* JADX INFO: renamed from: a */
    public static C0503N m2516a(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2, InterfaceC1807a interfaceC1807a3, InterfaceC1807a interfaceC1807a4, InterfaceC1807a interfaceC1807a5) {
        return new C0503N(interfaceC1807a, interfaceC1807a2, interfaceC1807a3, interfaceC1807a4, interfaceC1807a5);
    }

    /* JADX INFO: renamed from: c */
    public static C0502M m2517c(C2178f c2178f, InterfaceC7497e interfaceC7497e, C1147j c1147j, InterfaceC0525i interfaceC0525i, InterfaceC2721i interfaceC2721i) {
        return new C0502M(c2178f, interfaceC7497e, c1147j, interfaceC0525i, interfaceC2721i);
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0502M get() {
        return m2517c((C2178f) this.f2185a.get(), (InterfaceC7497e) this.f2186b.get(), (C1147j) this.f2187c.get(), (InterfaceC0525i) this.f2188d.get(), (InterfaceC2721i) this.f2189e.get());
    }
}
