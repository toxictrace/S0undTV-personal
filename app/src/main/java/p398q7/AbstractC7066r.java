package p398q7;

import p205W6.InterfaceC2717e;
import p443v7.C7638i;

/* JADX INFO: renamed from: q7.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7066r {
    /* JADX INFO: renamed from: a */
    public static final void m33379a(InterfaceC7058n interfaceC7058n, InterfaceC7046h0 interfaceC7046h0) {
        m33381c(interfaceC7058n, new C7049i0(interfaceC7046h0));
    }

    /* JADX INFO: renamed from: b */
    public static final C7062p m33380b(InterfaceC2717e interfaceC2717e) {
        if (!(interfaceC2717e instanceof C7638i)) {
            return new C7062p(interfaceC2717e, 1);
        }
        C7062p c7062pM35250i = ((C7638i) interfaceC2717e).m35250i();
        if (c7062pM35250i != null) {
            if (!c7062pM35250i.m33369P()) {
                c7062pM35250i = null;
            }
            if (c7062pM35250i != null) {
                return c7062pM35250i;
            }
        }
        return new C7062p(interfaceC2717e, 2);
    }

    /* JADX INFO: renamed from: c */
    public static final void m33381c(InterfaceC7058n interfaceC7058n, InterfaceC7056m interfaceC7056m) {
        if (!(interfaceC7058n instanceof C7062p)) {
            throw new UnsupportedOperationException("third-party implementation of CancellableContinuation is not supported");
        }
        ((C7062p) interfaceC7058n).m33366J(interfaceC7056m);
    }
}
