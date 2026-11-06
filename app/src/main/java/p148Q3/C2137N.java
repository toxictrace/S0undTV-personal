package p148Q3;

import p094K3.InterfaceC1392b;
import p133O6.InterfaceC1807a;
import p166S3.InterfaceC2331a;

/* JADX INFO: renamed from: Q3.N */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2137N implements InterfaceC1392b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1807a f9180a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1807a f9181b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1807a f9182c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC1807a f9183d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC1807a f9184e;

    public C2137N(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2, InterfaceC1807a interfaceC1807a3, InterfaceC1807a interfaceC1807a4, InterfaceC1807a interfaceC1807a5) {
        this.f9180a = interfaceC1807a;
        this.f9181b = interfaceC1807a2;
        this.f9182c = interfaceC1807a3;
        this.f9183d = interfaceC1807a4;
        this.f9184e = interfaceC1807a5;
    }

    /* JADX INFO: renamed from: a */
    public static C2137N m10234a(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2, InterfaceC1807a interfaceC1807a3, InterfaceC1807a interfaceC1807a4, InterfaceC1807a interfaceC1807a5) {
        return new C2137N(interfaceC1807a, interfaceC1807a2, interfaceC1807a3, interfaceC1807a4, interfaceC1807a5);
    }

    /* JADX INFO: renamed from: c */
    public static C2136M m10235c(InterfaceC2331a interfaceC2331a, InterfaceC2331a interfaceC2331a2, Object obj, Object obj2, InterfaceC1807a interfaceC1807a) {
        return new C2136M(interfaceC2331a, interfaceC2331a2, (AbstractC2151e) obj, (C2145W) obj2, interfaceC1807a);
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C2136M get() {
        return m10235c((InterfaceC2331a) this.f9180a.get(), (InterfaceC2331a) this.f9181b.get(), this.f9182c.get(), this.f9183d.get(), this.f9184e);
    }
}
