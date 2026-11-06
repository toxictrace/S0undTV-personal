package p044E7;

import p017B7.InterfaceC0206a;
import p035D7.InterfaceC0368d;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: E7.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC0432c {

    /* JADX INFO: renamed from: E7.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static int m1970a(InterfaceC0432c interfaceC0432c, InterfaceC0368d interfaceC0368d) {
            AbstractC6232n.m31003e(interfaceC0368d, "descriptor");
            return -1;
        }

        /* JADX INFO: renamed from: b */
        public static boolean m1971b(InterfaceC0432c interfaceC0432c) {
            return false;
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ Object m1972c(InterfaceC0432c interfaceC0432c, InterfaceC0368d interfaceC0368d, int i8, InterfaceC0206a interfaceC0206a, Object obj, int i9, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeSerializableElement");
            }
            if ((i9 & 8) != 0) {
                obj = null;
            }
            return interfaceC0432c.mo1953q(interfaceC0368d, i8, interfaceC0206a, obj);
        }
    }

    /* JADX INFO: renamed from: b */
    void mo1968b(InterfaceC0368d interfaceC0368d);

    /* JADX INFO: renamed from: c */
    String mo1943c(InterfaceC0368d interfaceC0368d, int i8);

    /* JADX INFO: renamed from: f */
    int mo1945f(InterfaceC0368d interfaceC0368d);

    /* JADX INFO: renamed from: h */
    long mo1946h(InterfaceC0368d interfaceC0368d, int i8);

    /* JADX INFO: renamed from: m */
    Object mo1950m(InterfaceC0368d interfaceC0368d, int i8, InterfaceC0206a interfaceC0206a, Object obj);

    /* JADX INFO: renamed from: n */
    int mo1951n(InterfaceC0368d interfaceC0368d, int i8);

    /* JADX INFO: renamed from: o */
    boolean mo1952o();

    /* JADX INFO: renamed from: p */
    int mo1969p(InterfaceC0368d interfaceC0368d);

    /* JADX INFO: renamed from: q */
    Object mo1953q(InterfaceC0368d interfaceC0368d, int i8, InterfaceC0206a interfaceC0206a, Object obj);
}
