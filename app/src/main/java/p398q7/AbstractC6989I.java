package p398q7;

import kotlin.coroutines.jvm.internal.InterfaceC6554e;
import p205W6.C2722j;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2718f;
import p205W6.InterfaceC2721i;
import p295f7.InterfaceC6127p;
import p305g7.C6214B;

/* JADX INFO: renamed from: q7.I */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6989I {
    /* JADX INFO: renamed from: d */
    private static final InterfaceC2721i m33164d(InterfaceC2721i interfaceC2721i, InterfaceC2721i interfaceC2721i2, final boolean z8) {
        boolean zM33168h = m33168h(interfaceC2721i);
        boolean zM33168h2 = m33168h(interfaceC2721i2);
        if (!zM33168h && !zM33168h2) {
            return interfaceC2721i.mo10364W0(interfaceC2721i2);
        }
        final C6214B c6214b = new C6214B();
        c6214b.f27849n = interfaceC2721i2;
        C2722j c2722j = C2722j.f11421n;
        InterfaceC2721i interfaceC2721i3 = (InterfaceC2721i) interfaceC2721i.mo10365X(c2722j, new InterfaceC6127p() { // from class: q7.G
            @Override // p295f7.InterfaceC6127p
            public final Object invoke(Object obj, Object obj2) {
                return AbstractC6989I.m33165e(c6214b, z8, (InterfaceC2721i) obj, (InterfaceC2721i.b) obj2);
            }
        });
        if (zM33168h2) {
            c6214b.f27849n = ((InterfaceC2721i) c6214b.f27849n).mo10365X(c2722j, new InterfaceC6127p() { // from class: q7.H
                @Override // p295f7.InterfaceC6127p
                public final Object invoke(Object obj, Object obj2) {
                    return AbstractC6989I.m33166f((InterfaceC2721i) obj, (InterfaceC2721i.b) obj2);
                }
            });
        }
        return interfaceC2721i3.mo10364W0((InterfaceC2721i) c6214b.f27849n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final InterfaceC2721i m33165e(C6214B c6214b, boolean z8, InterfaceC2721i interfaceC2721i, InterfaceC2721i.b bVar) {
        return interfaceC2721i.mo10364W0(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final InterfaceC2721i m33166f(InterfaceC2721i interfaceC2721i, InterfaceC2721i.b bVar) {
        return interfaceC2721i.mo10364W0(bVar);
    }

    /* JADX INFO: renamed from: g */
    public static final String m33167g(InterfaceC2721i interfaceC2721i) {
        return null;
    }

    /* JADX INFO: renamed from: h */
    private static final boolean m33168h(InterfaceC2721i interfaceC2721i) {
        return ((Boolean) interfaceC2721i.mo10365X(Boolean.FALSE, new InterfaceC6127p() { // from class: q7.F
            @Override // p295f7.InterfaceC6127p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(AbstractC6989I.m33169i(((Boolean) obj).booleanValue(), (InterfaceC2721i.b) obj2));
            }
        })).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final boolean m33169i(boolean z8, InterfaceC2721i.b bVar) {
        return z8;
    }

    /* JADX INFO: renamed from: j */
    public static final InterfaceC2721i m33170j(InterfaceC2721i interfaceC2721i, InterfaceC2721i interfaceC2721i2) {
        return !m33168h(interfaceC2721i2) ? interfaceC2721i.mo10364W0(interfaceC2721i2) : m33164d(interfaceC2721i, interfaceC2721i2, false);
    }

    /* JADX INFO: renamed from: k */
    public static final InterfaceC2721i m33171k(InterfaceC7001O interfaceC7001O, InterfaceC2721i interfaceC2721i) {
        InterfaceC2721i interfaceC2721iM33164d = m33164d(interfaceC7001O.mo33193h(), interfaceC2721i, true);
        return (interfaceC2721iM33164d == C7040f0.m33277a() || interfaceC2721iM33164d.mo10367c(InterfaceC2718f.f11419a) != null) ? interfaceC2721iM33164d : interfaceC2721iM33164d.mo10364W0(C7040f0.m33277a());
    }

    /* JADX INFO: renamed from: l */
    public static final C7035d1 m33172l(InterfaceC6554e interfaceC6554e) {
        while (!(interfaceC6554e instanceof C7028b0) && (interfaceC6554e = interfaceC6554e.getCallerFrame()) != null) {
            if (interfaceC6554e instanceof C7035d1) {
                return (C7035d1) interfaceC6554e;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static final C7035d1 m33173m(InterfaceC2717e interfaceC2717e, InterfaceC2721i interfaceC2721i, Object obj) {
        if (!(interfaceC2717e instanceof InterfaceC6554e) || interfaceC2721i.mo10367c(C7038e1.f30731n) == null) {
            return null;
        }
        C7035d1 c7035d1M33172l = m33172l((InterfaceC6554e) interfaceC2717e);
        if (c7035d1M33172l != null) {
            c7035d1M33172l.m33264Z0(interfaceC2721i, obj);
        }
        return c7035d1M33172l;
    }
}
