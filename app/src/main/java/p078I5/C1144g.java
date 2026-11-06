package p078I5;

import p051F5.C0517b;
import p051F5.InterfaceC0513Y;
import p069H5.InterfaceC0955b;
import p133O6.InterfaceC1807a;
import p441v5.InterfaceC7497e;

/* JADX INFO: renamed from: I5.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1144g implements InterfaceC0955b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1807a f4555a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1807a f4556b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1807a f4557c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC1807a f4558d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC1807a f4559e;

    public C1144g(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2, InterfaceC1807a interfaceC1807a3, InterfaceC1807a interfaceC1807a4, InterfaceC1807a interfaceC1807a5) {
        this.f4555a = interfaceC1807a;
        this.f4556b = interfaceC1807a2;
        this.f4557c = interfaceC1807a3;
        this.f4558d = interfaceC1807a4;
        this.f4559e = interfaceC1807a5;
    }

    /* JADX INFO: renamed from: a */
    public static C1144g m5106a(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2, InterfaceC1807a interfaceC1807a3, InterfaceC1807a interfaceC1807a4, InterfaceC1807a interfaceC1807a5) {
        return new C1144g(interfaceC1807a, interfaceC1807a2, interfaceC1807a3, interfaceC1807a4, interfaceC1807a5);
    }

    /* JADX INFO: renamed from: c */
    public static C1141d m5107c(InterfaceC0513Y interfaceC0513Y, InterfaceC7497e interfaceC7497e, C0517b c0517b, InterfaceC1138a interfaceC1138a, InterfaceC1149l interfaceC1149l) {
        return new C1141d(interfaceC0513Y, interfaceC7497e, c0517b, interfaceC1138a, interfaceC1149l);
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1141d get() {
        return m5107c((InterfaceC0513Y) this.f4555a.get(), (InterfaceC7497e) this.f4556b.get(), (C0517b) this.f4557c.get(), (InterfaceC1138a) this.f4558d.get(), (InterfaceC1149l) this.f4559e.get());
    }
}
