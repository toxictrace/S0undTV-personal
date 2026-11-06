package androidx.datastore.preferences.protobuf;

import android.support.v4.media.session.AbstractC3307b;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.N */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3502N implements InterfaceC3512Y {

    /* JADX INFO: renamed from: a */
    private final InterfaceC3498J f15151a;

    /* JADX INFO: renamed from: b */
    private final AbstractC3525f0 f15152b;

    /* JADX INFO: renamed from: c */
    private final boolean f15153c;

    /* JADX INFO: renamed from: d */
    private final AbstractC3539n f15154d;

    private C3502N(AbstractC3525f0 abstractC3525f0, AbstractC3539n abstractC3539n, InterfaceC3498J interfaceC3498J) {
        this.f15152b = abstractC3525f0;
        this.f15153c = abstractC3539n.mo16718e(interfaceC3498J);
        this.f15154d = abstractC3539n;
        this.f15151a = interfaceC3498J;
    }

    /* JADX INFO: renamed from: j */
    private int m16131j(AbstractC3525f0 abstractC3525f0, Object obj) {
        return abstractC3525f0.mo16327i(abstractC3525f0.mo16325g(obj));
    }

    /* JADX INFO: renamed from: k */
    private void m16132k(AbstractC3525f0 abstractC3525f0, AbstractC3539n abstractC3539n, Object obj, InterfaceC3511X interfaceC3511X, C3538m c3538m) throws Throwable {
        AbstractC3525f0 abstractC3525f1;
        Object objMo16324f = abstractC3525f0.mo16324f(obj);
        C3542q c3542qMo16717d = abstractC3539n.mo16717d(obj);
        while (interfaceC3511X.mo16191z() != Integer.MAX_VALUE) {
            try {
                abstractC3525f1 = abstractC3525f0;
                AbstractC3539n abstractC3539n2 = abstractC3539n;
                InterfaceC3511X interfaceC3511X2 = interfaceC3511X;
                C3538m c3538m2 = c3538m;
                try {
                    if (!m16134m(interfaceC3511X2, c3538m2, abstractC3539n2, c3542qMo16717d, abstractC3525f1, objMo16324f)) {
                        abstractC3525f1.mo16332o(obj, objMo16324f);
                        return;
                    }
                    interfaceC3511X = interfaceC3511X2;
                    c3538m = c3538m2;
                    abstractC3539n = abstractC3539n2;
                    abstractC3525f0 = abstractC3525f1;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    abstractC3525f1.mo16332o(obj, objMo16324f);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                abstractC3525f1 = abstractC3525f0;
            }
        }
        abstractC3525f0.mo16332o(obj, objMo16324f);
    }

    /* JADX INFO: renamed from: l */
    static C3502N m16133l(AbstractC3525f0 abstractC3525f0, AbstractC3539n abstractC3539n, InterfaceC3498J interfaceC3498J) {
        return new C3502N(abstractC3525f0, abstractC3539n, interfaceC3498J);
    }

    /* JADX INFO: renamed from: m */
    private boolean m16134m(InterfaceC3511X interfaceC3511X, C3538m c3538m, AbstractC3539n abstractC3539n, C3542q c3542q, AbstractC3525f0 abstractC3525f0, Object obj) throws C3547v {
        int iMo16166a = interfaceC3511X.mo16166a();
        int iMo16177l = 0;
        if (iMo16166a != AbstractC3535k0.f15281a) {
            if (AbstractC3535k0.m16705b(iMo16166a) != 2) {
                return interfaceC3511X.mo16158G();
            }
            Object objMo16715b = abstractC3539n.mo16715b(c3538m, this.f15151a, AbstractC3535k0.m16704a(iMo16166a));
            if (objMo16715b == null) {
                return abstractC3525f0.m16330m(obj, interfaceC3511X, 0);
            }
            abstractC3539n.mo16721h(interfaceC3511X, objMo16715b, c3538m, c3542q);
            return true;
        }
        Object objMo16715b2 = null;
        AbstractC3524f abstractC3524fMo16154C = null;
        while (interfaceC3511X.mo16191z() != Integer.MAX_VALUE) {
            int iMo16166a2 = interfaceC3511X.mo16166a();
            if (iMo16166a2 == AbstractC3535k0.f15283c) {
                iMo16177l = interfaceC3511X.mo16177l();
                objMo16715b2 = abstractC3539n.mo16715b(c3538m, this.f15151a, iMo16177l);
            } else if (iMo16166a2 == AbstractC3535k0.f15284d) {
                if (objMo16715b2 != null) {
                    abstractC3539n.mo16721h(interfaceC3511X, objMo16715b2, c3538m, c3542q);
                } else {
                    abstractC3524fMo16154C = interfaceC3511X.mo16154C();
                }
            } else if (!interfaceC3511X.mo16158G()) {
                break;
            }
        }
        if (interfaceC3511X.mo16166a() != AbstractC3535k0.f15282b) {
            throw C3547v.m16802b();
        }
        if (abstractC3524fMo16154C != null) {
            if (objMo16715b2 != null) {
                abstractC3539n.mo16722i(abstractC3524fMo16154C, objMo16715b2, c3538m, c3542q);
            } else {
                abstractC3525f0.mo16322d(obj, iMo16177l, abstractC3524fMo16154C);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: n */
    private void m16135n(AbstractC3525f0 abstractC3525f0, Object obj, InterfaceC3537l0 interfaceC3537l0) {
        abstractC3525f0.mo16336s(abstractC3525f0.mo16325g(obj), interfaceC3537l0);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3512Y
    /* JADX INFO: renamed from: a */
    public void mo16122a(Object obj, Object obj2) {
        AbstractC3515a0.m16204F(this.f15152b, obj, obj2);
        if (this.f15153c) {
            AbstractC3515a0.m16202D(this.f15154d, obj, obj2);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3512Y
    /* JADX INFO: renamed from: b */
    public void mo16123b(Object obj, InterfaceC3511X interfaceC3511X, C3538m c3538m) throws Throwable {
        m16132k(this.f15152b, this.f15154d, obj, interfaceC3511X, c3538m);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3512Y
    /* JADX INFO: renamed from: c */
    public void mo16124c(Object obj) {
        this.f15152b.mo16328j(obj);
        this.f15154d.mo16719f(obj);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3512Y
    /* JADX INFO: renamed from: d */
    public final boolean mo16125d(Object obj) {
        return this.f15154d.mo16716c(obj).m16744k();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3512Y
    /* JADX INFO: renamed from: e */
    public void mo16126e(Object obj, InterfaceC3537l0 interfaceC3537l0) {
        Iterator itM16745n = this.f15154d.mo16716c(obj).m16745n();
        if (itM16745n.hasNext()) {
            AbstractC3307b.m14783a(((Map.Entry) itM16745n.next()).getKey());
            throw null;
        }
        m16135n(this.f15152b, obj, interfaceC3537l0);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3512Y
    /* JADX INFO: renamed from: f */
    public boolean mo16127f(Object obj, Object obj2) {
        if (!this.f15152b.mo16325g(obj).equals(this.f15152b.mo16325g(obj2))) {
            return false;
        }
        if (this.f15153c) {
            return this.f15154d.mo16716c(obj).equals(this.f15154d.mo16716c(obj2));
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3512Y
    /* JADX INFO: renamed from: g */
    public int mo16128g(Object obj) {
        int iM16131j = m16131j(this.f15152b, obj);
        return this.f15153c ? iM16131j + this.f15154d.mo16716c(obj).m16741f() : iM16131j;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3512Y
    /* JADX INFO: renamed from: h */
    public Object mo16129h() {
        InterfaceC3498J interfaceC3498J = this.f15151a;
        return interfaceC3498J instanceof AbstractC3545t ? ((AbstractC3545t) interfaceC3498J).m16771I() : interfaceC3498J.mo16054d().mo16055r();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3512Y
    /* JADX INFO: renamed from: i */
    public int mo16130i(Object obj) {
        int iHashCode = this.f15152b.mo16325g(obj).hashCode();
        return this.f15153c ? (iHashCode * 53) + this.f15154d.mo16716c(obj).hashCode() : iHashCode;
    }
}
