package p130O3;

import p094K3.AbstractC1394d;
import p094K3.InterfaceC1392b;
import p133O6.InterfaceC1807a;
import p139P3.AbstractC1953f;
import p166S3.InterfaceC2331a;

/* JADX INFO: renamed from: O3.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1788g implements InterfaceC1392b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1807a f7909a;

    public C1788g(InterfaceC1807a interfaceC1807a) {
        this.f7909a = interfaceC1807a;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC1953f m8520a(InterfaceC2331a interfaceC2331a) {
        return (AbstractC1953f) AbstractC1394d.m6343d(AbstractC1787f.m8519a(interfaceC2331a));
    }

    /* JADX INFO: renamed from: b */
    public static C1788g m8521b(InterfaceC1807a interfaceC1807a) {
        return new C1788g(interfaceC1807a);
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC1953f get() {
        return m8520a((InterfaceC2331a) this.f7909a.get());
    }
}
