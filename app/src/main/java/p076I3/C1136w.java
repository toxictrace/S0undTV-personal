package p076I3;

import p094K3.InterfaceC1392b;
import p130O3.InterfaceC1786e;
import p133O6.InterfaceC1807a;
import p139P3.C1965r;
import p139P3.C1969v;
import p166S3.InterfaceC2331a;

/* JADX INFO: renamed from: I3.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1136w implements InterfaceC1392b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1807a f4516a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1807a f4517b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1807a f4518c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC1807a f4519d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC1807a f4520e;

    public C1136w(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2, InterfaceC1807a interfaceC1807a3, InterfaceC1807a interfaceC1807a4, InterfaceC1807a interfaceC1807a5) {
        this.f4516a = interfaceC1807a;
        this.f4517b = interfaceC1807a2;
        this.f4518c = interfaceC1807a3;
        this.f4519d = interfaceC1807a4;
        this.f4520e = interfaceC1807a5;
    }

    /* JADX INFO: renamed from: a */
    public static C1136w m5077a(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2, InterfaceC1807a interfaceC1807a3, InterfaceC1807a interfaceC1807a4, InterfaceC1807a interfaceC1807a5) {
        return new C1136w(interfaceC1807a, interfaceC1807a2, interfaceC1807a3, interfaceC1807a4, interfaceC1807a5);
    }

    /* JADX INFO: renamed from: c */
    public static C1134u m5078c(InterfaceC2331a interfaceC2331a, InterfaceC2331a interfaceC2331a2, InterfaceC1786e interfaceC1786e, C1965r c1965r, C1969v c1969v) {
        return new C1134u(interfaceC2331a, interfaceC2331a2, interfaceC1786e, c1965r, c1969v);
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1134u get() {
        return m5078c((InterfaceC2331a) this.f4516a.get(), (InterfaceC2331a) this.f4517b.get(), (InterfaceC1786e) this.f4518c.get(), (C1965r) this.f4519d.get(), (C1969v) this.f4520e.get());
    }
}
