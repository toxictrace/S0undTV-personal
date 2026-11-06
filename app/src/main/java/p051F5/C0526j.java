package p051F5;

import p069H5.InterfaceC0955b;
import p133O6.InterfaceC1807a;
import p432u5.InterfaceC7433b;

/* JADX INFO: renamed from: F5.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0526j implements InterfaceC0955b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1807a f2321a;

    public C0526j(InterfaceC1807a interfaceC1807a) {
        this.f2321a = interfaceC1807a;
    }

    /* JADX INFO: renamed from: a */
    public static C0526j m2597a(InterfaceC1807a interfaceC1807a) {
        return new C0526j(interfaceC1807a);
    }

    /* JADX INFO: renamed from: c */
    public static C0524h m2598c(InterfaceC7433b interfaceC7433b) {
        return new C0524h(interfaceC7433b);
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0524h get() {
        return m2598c((InterfaceC7433b) this.f2321a.get());
    }
}
