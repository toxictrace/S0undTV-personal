package p078I5;

import p051F5.C0517b;
import p069H5.InterfaceC0955b;
import p133O6.InterfaceC1807a;
import p205W6.InterfaceC2721i;

/* JADX INFO: renamed from: I5.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1143f implements InterfaceC0955b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1807a f4553a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1807a f4554b;

    public C1143f(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2) {
        this.f4553a = interfaceC1807a;
        this.f4554b = interfaceC1807a2;
    }

    /* JADX INFO: renamed from: a */
    public static C1143f m5103a(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2) {
        return new C1143f(interfaceC1807a, interfaceC1807a2);
    }

    /* JADX INFO: renamed from: c */
    public static C1142e m5104c(C0517b c0517b, InterfaceC2721i interfaceC2721i) {
        return new C1142e(c0517b, interfaceC2721i);
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1142e get() {
        return m5104c((C0517b) this.f4553a.get(), (InterfaceC2721i) this.f4554b.get());
    }
}
