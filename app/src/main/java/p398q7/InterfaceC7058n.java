package p398q7;

import p205W6.InterfaceC2717e;
import p295f7.InterfaceC6123l;
import p295f7.InterfaceC6128q;

/* JADX INFO: renamed from: q7.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC7058n extends InterfaceC2717e {

    /* JADX INFO: renamed from: q7.n$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ boolean m33339a(InterfaceC7058n interfaceC7058n, Throwable th, int i8, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i8 & 1) != 0) {
                th = null;
            }
            return interfaceC7058n.mo33337s(th);
        }
    }

    /* JADX INFO: renamed from: k */
    boolean mo33331k();

    /* JADX INFO: renamed from: l */
    void mo33332l(AbstractC6993K abstractC6993K, Object obj);

    /* JADX INFO: renamed from: n */
    void mo33333n(InterfaceC6123l interfaceC6123l);

    /* JADX INFO: renamed from: o */
    void mo33334o(Object obj, InterfaceC6128q interfaceC6128q);

    /* JADX INFO: renamed from: p */
    Object mo33335p(Throwable th);

    /* JADX INFO: renamed from: q */
    Object mo33336q(Object obj, Object obj2, InterfaceC6128q interfaceC6128q);

    /* JADX INFO: renamed from: s */
    boolean mo33337s(Throwable th);

    /* JADX INFO: renamed from: w */
    void mo33338w(Object obj);
}
