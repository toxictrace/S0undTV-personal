package p416s7;

import p205W6.InterfaceC2717e;
import p295f7.InterfaceC6123l;

/* JADX INFO: renamed from: s7.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC7293y {

    /* JADX INFO: renamed from: s7.y$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ boolean m34298a(InterfaceC7293y interfaceC7293y, Throwable th, int i8, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: close");
            }
            if ((i8 & 1) != 0) {
                th = null;
            }
            return interfaceC7293y.mo34196g(th);
        }
    }

    /* JADX INFO: renamed from: g */
    boolean mo34196g(Throwable th);

    /* JADX INFO: renamed from: i */
    Object mo34197i(Object obj, InterfaceC2717e interfaceC2717e);

    /* JADX INFO: renamed from: j */
    void mo34199j(InterfaceC6123l interfaceC6123l);

    /* JADX INFO: renamed from: t */
    Object mo34205t(Object obj);

    /* JADX INFO: renamed from: u */
    boolean mo34206u();
}
