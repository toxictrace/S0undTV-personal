package p479z7;

import p205W6.InterfaceC2717e;

/* JADX INFO: renamed from: z7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC8012a {

    /* JADX INFO: renamed from: z7.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ boolean m37566a(InterfaceC8012a interfaceC8012a, Object obj, int i8, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryLock");
            }
            if ((i8 & 1) != 0) {
                obj = null;
            }
            return interfaceC8012a.mo11332c(obj);
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m37567b(InterfaceC8012a interfaceC8012a, Object obj, int i8, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unlock");
            }
            if ((i8 & 1) != 0) {
                obj = null;
            }
            interfaceC8012a.mo11335m(obj);
        }
    }

    /* JADX INFO: renamed from: c */
    boolean mo11332c(Object obj);

    /* JADX INFO: renamed from: k */
    boolean mo11334k();

    /* JADX INFO: renamed from: m */
    void mo11335m(Object obj);

    /* JADX INFO: renamed from: n */
    Object mo11336n(Object obj, InterfaceC2717e interfaceC2717e);
}
