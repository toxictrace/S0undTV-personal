package p078I5;

import p069H5.InterfaceC0955b;
import p133O6.InterfaceC1807a;

/* JADX INFO: renamed from: I5.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1148k implements InterfaceC0955b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1807a f4575a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1807a f4576b;

    public C1148k(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2) {
        this.f4575a = interfaceC1807a;
        this.f4576b = interfaceC1807a2;
    }

    /* JADX INFO: renamed from: a */
    public static C1148k m5125a(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2) {
        return new C1148k(interfaceC1807a, interfaceC1807a2);
    }

    /* JADX INFO: renamed from: c */
    public static C1147j m5126c(InterfaceC1152o interfaceC1152o, InterfaceC1152o interfaceC1152o2) {
        return new C1147j(interfaceC1152o, interfaceC1152o2);
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1147j get() {
        return m5126c((InterfaceC1152o) this.f4575a.get(), (InterfaceC1152o) this.f4576b.get());
    }
}
