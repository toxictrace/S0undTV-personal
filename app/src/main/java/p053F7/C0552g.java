package p053F7;

import p017B7.InterfaceC0207b;
import p035D7.AbstractC0367c;
import p035D7.InterfaceC0368d;
import p044E7.InterfaceC0434e;
import p044E7.InterfaceC0435f;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: F7.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0552g implements InterfaceC0207b {

    /* JADX INFO: renamed from: a */
    public static final C0552g f2373a = new C0552g();

    /* JADX INFO: renamed from: b */
    private static final InterfaceC0368d f2374b = new C0568w("kotlin.Int", AbstractC0367c.c.f1421a);

    private C0552g() {
    }

    @Override // p017B7.InterfaceC0207b, p017B7.InterfaceC0210e, p017B7.InterfaceC0206a
    /* JADX INFO: renamed from: a */
    public InterfaceC0368d mo758a() {
        return f2374b;
    }

    @Override // p017B7.InterfaceC0210e
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ void mo761b(InterfaceC0435f interfaceC0435f, Object obj) {
        m2641g(interfaceC0435f, ((Number) obj).intValue());
    }

    @Override // p017B7.InterfaceC0206a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Integer mo759c(InterfaceC0434e interfaceC0434e) {
        AbstractC6232n.m31003e(interfaceC0434e, "decoder");
        return Integer.valueOf(interfaceC0434e.mo1944e());
    }

    /* JADX INFO: renamed from: g */
    public void m2641g(InterfaceC0435f interfaceC0435f, int i8) {
        AbstractC6232n.m31003e(interfaceC0435f, "encoder");
        interfaceC0435f.mo1961n(i8);
    }
}
