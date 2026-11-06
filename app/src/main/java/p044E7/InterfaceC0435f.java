package p044E7;

import p017B7.InterfaceC0210e;
import p035D7.InterfaceC0368d;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: E7.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC0435f {
    /* JADX INFO: renamed from: a */
    InterfaceC0433d mo1980a(InterfaceC0368d interfaceC0368d);

    /* JADX INFO: renamed from: c */
    void mo1981c();

    /* JADX INFO: renamed from: d */
    InterfaceC0433d mo1955d(InterfaceC0368d interfaceC0368d, int i8);

    /* JADX INFO: renamed from: e */
    void mo1982e(double d9);

    /* JADX INFO: renamed from: f */
    void mo1983f(boolean z8);

    /* JADX INFO: renamed from: i */
    void mo1957i();

    /* JADX INFO: renamed from: n */
    void mo1961n(int i8);

    /* JADX INFO: renamed from: o */
    void mo1962o(InterfaceC0210e interfaceC0210e, Object obj);

    /* JADX INFO: renamed from: p */
    void mo1963p(long j8);

    /* JADX INFO: renamed from: r */
    void mo1965r(String str);

    /* JADX INFO: renamed from: E7.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static InterfaceC0433d m1984a(InterfaceC0435f interfaceC0435f, InterfaceC0368d interfaceC0368d, int i8) {
            AbstractC6232n.m31003e(interfaceC0368d, "descriptor");
            return interfaceC0435f.mo1980a(interfaceC0368d);
        }

        /* JADX INFO: renamed from: c */
        public static void m1986c(InterfaceC0435f interfaceC0435f, InterfaceC0210e interfaceC0210e, Object obj) {
            AbstractC6232n.m31003e(interfaceC0210e, "serializer");
            if (interfaceC0210e.mo758a().mo1625c()) {
                interfaceC0435f.mo1962o(interfaceC0210e, obj);
            } else if (obj == null) {
                interfaceC0435f.mo1981c();
            } else {
                interfaceC0435f.mo1957i();
                interfaceC0435f.mo1962o(interfaceC0210e, obj);
            }
        }

        /* JADX INFO: renamed from: b */
        public static void m1985b(InterfaceC0435f interfaceC0435f) {
        }
    }
}
