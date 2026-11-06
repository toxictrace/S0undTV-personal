package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3525f0 {

    /* JADX INFO: renamed from: a */
    private static volatile int f15210a = 100;

    AbstractC3525f0() {
    }

    /* JADX INFO: renamed from: l */
    private final void m16318l(Object obj, InterfaceC3511X interfaceC3511X, int i8) {
        while (interfaceC3511X.mo16191z() != Integer.MAX_VALUE && m16330m(obj, interfaceC3511X, i8)) {
        }
    }

    /* JADX INFO: renamed from: a */
    abstract void mo16319a(Object obj, int i8, int i9);

    /* JADX INFO: renamed from: b */
    abstract void mo16320b(Object obj, int i8, long j8);

    /* JADX INFO: renamed from: c */
    abstract void mo16321c(Object obj, int i8, Object obj2);

    /* JADX INFO: renamed from: d */
    abstract void mo16322d(Object obj, int i8, AbstractC3524f abstractC3524f);

    /* JADX INFO: renamed from: e */
    abstract void mo16323e(Object obj, int i8, long j8);

    /* JADX INFO: renamed from: f */
    abstract Object mo16324f(Object obj);

    /* JADX INFO: renamed from: g */
    abstract Object mo16325g(Object obj);

    /* JADX INFO: renamed from: h */
    abstract int mo16326h(Object obj);

    /* JADX INFO: renamed from: i */
    abstract int mo16327i(Object obj);

    /* JADX INFO: renamed from: j */
    abstract void mo16328j(Object obj);

    /* JADX INFO: renamed from: k */
    abstract Object mo16329k(Object obj, Object obj2);

    /* JADX INFO: renamed from: m */
    final boolean m16330m(Object obj, InterfaceC3511X interfaceC3511X, int i8) throws C3547v {
        int iMo16166a = interfaceC3511X.mo16166a();
        int iM16704a = AbstractC3535k0.m16704a(iMo16166a);
        int iM16705b = AbstractC3535k0.m16705b(iMo16166a);
        if (iM16705b == 0) {
            mo16323e(obj, iM16704a, interfaceC3511X.mo16163L());
            return true;
        }
        if (iM16705b == 1) {
            mo16320b(obj, iM16704a, interfaceC3511X.mo16169d());
            return true;
        }
        if (iM16705b == 2) {
            mo16322d(obj, iM16704a, interfaceC3511X.mo16154C());
            return true;
        }
        if (iM16705b != 3) {
            if (iM16705b == 4) {
                return false;
            }
            if (iM16705b != 5) {
                throw C3547v.m16805e();
            }
            mo16319a(obj, iM16704a, interfaceC3511X.mo16173h());
            return true;
        }
        Object objMo16331n = mo16331n();
        int iM16706c = AbstractC3535k0.m16706c(iM16704a, 4);
        int i9 = i8 + 1;
        if (i9 >= f15210a) {
            throw C3547v.m16809i();
        }
        m16318l(objMo16331n, interfaceC3511X, i9);
        if (iM16706c != interfaceC3511X.mo16166a()) {
            throw C3547v.m16802b();
        }
        mo16321c(obj, iM16704a, mo16335r(objMo16331n));
        return true;
    }

    /* JADX INFO: renamed from: n */
    abstract Object mo16331n();

    /* JADX INFO: renamed from: o */
    abstract void mo16332o(Object obj, Object obj2);

    /* JADX INFO: renamed from: p */
    abstract void mo16333p(Object obj, Object obj2);

    /* JADX INFO: renamed from: q */
    abstract boolean mo16334q(InterfaceC3511X interfaceC3511X);

    /* JADX INFO: renamed from: r */
    abstract Object mo16335r(Object obj);

    /* JADX INFO: renamed from: s */
    abstract void mo16336s(Object obj, InterfaceC3537l0 interfaceC3537l0);

    /* JADX INFO: renamed from: t */
    abstract void mo16337t(Object obj, InterfaceC3537l0 interfaceC3537l0);
}
