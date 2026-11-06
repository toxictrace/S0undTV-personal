package p053F7;

import java.util.Iterator;
import p017B7.InterfaceC0207b;
import p044E7.InterfaceC0432c;
import p044E7.InterfaceC0434e;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: F7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0546a implements InterfaceC0207b {
    public /* synthetic */ AbstractC0546a(AbstractC6226h abstractC6226h) {
        this();
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m2617n(AbstractC0546a abstractC0546a, InterfaceC0432c interfaceC0432c, int i8, Object obj, boolean z8, int i9, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readElement");
        }
        if ((i9 & 8) != 0) {
            z8 = true;
        }
        abstractC0546a.mo2626m(interfaceC0432c, i8, obj, z8);
    }

    /* JADX INFO: renamed from: o */
    private final int m2618o(InterfaceC0432c interfaceC0432c, Object obj) {
        int iMo1945f = interfaceC0432c.mo1945f(mo758a());
        mo2621h(obj, iMo1945f);
        return iMo1945f;
    }

    @Override // p017B7.InterfaceC0206a
    /* JADX INFO: renamed from: c */
    public Object mo759c(InterfaceC0434e interfaceC0434e) {
        AbstractC6232n.m31003e(interfaceC0434e, "decoder");
        return m2624k(interfaceC0434e, null);
    }

    /* JADX INFO: renamed from: f */
    protected abstract Object mo2619f();

    /* JADX INFO: renamed from: g */
    protected abstract int mo2620g(Object obj);

    /* JADX INFO: renamed from: h */
    protected abstract void mo2621h(Object obj, int i8);

    /* JADX INFO: renamed from: i */
    protected abstract Iterator mo2622i(Object obj);

    /* JADX INFO: renamed from: j */
    protected abstract int mo2623j(Object obj);

    /* JADX INFO: renamed from: k */
    public final Object m2624k(InterfaceC0434e interfaceC0434e, Object obj) {
        Object objMo2619f;
        AbstractC6232n.m31003e(interfaceC0434e, "decoder");
        if (obj == null || (objMo2619f = mo2627p(obj)) == null) {
            objMo2619f = mo2619f();
        }
        Object obj2 = objMo2619f;
        int iMo2620g = mo2620g(obj2);
        InterfaceC0432c interfaceC0432cMo1975a = interfaceC0434e.mo1975a(mo758a());
        if (!interfaceC0432cMo1975a.mo1952o()) {
            while (true) {
                int iMo1969p = interfaceC0432cMo1975a.mo1969p(mo758a());
                if (iMo1969p == -1) {
                    break;
                }
                m2617n(this, interfaceC0432cMo1975a, iMo2620g + iMo1969p, obj2, false, 8, null);
            }
        } else {
            mo2625l(interfaceC0432cMo1975a, obj2, iMo2620g, m2618o(interfaceC0432cMo1975a, obj2));
        }
        interfaceC0432cMo1975a.mo1968b(mo758a());
        return mo2628q(obj2);
    }

    /* JADX INFO: renamed from: l */
    protected abstract void mo2625l(InterfaceC0432c interfaceC0432c, Object obj, int i8, int i9);

    /* JADX INFO: renamed from: m */
    protected abstract void mo2626m(InterfaceC0432c interfaceC0432c, int i8, Object obj, boolean z8);

    /* JADX INFO: renamed from: p */
    protected abstract Object mo2627p(Object obj);

    /* JADX INFO: renamed from: q */
    protected abstract Object mo2628q(Object obj);

    private AbstractC0546a() {
    }
}
