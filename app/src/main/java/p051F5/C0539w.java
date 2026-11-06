package p051F5;

import p017B7.C0211f;
import p017B7.InterfaceC0207b;
import p035D7.InterfaceC0368d;
import p044E7.InterfaceC0432c;
import p044E7.InterfaceC0433d;
import p044E7.InterfaceC0434e;
import p044E7.InterfaceC0435f;
import p053F7.AbstractC0560o;
import p053F7.AbstractC0570y;
import p053F7.C0552g;
import p053F7.C0565t;
import p053F7.C0571z;
import p053F7.InterfaceC0551f;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: F5.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0539w {
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: a */
    private final int f2355a;

    /* JADX INFO: renamed from: b */
    private final String f2356b;

    /* JADX INFO: renamed from: F5.w$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public /* synthetic */ class a implements InterfaceC0551f {

        /* JADX INFO: renamed from: a */
        public static final a f2357a;
        private static final InterfaceC0368d descriptor;

        static {
            a aVar = new a();
            f2357a = aVar;
            C0565t c0565t = new C0565t("com.google.firebase.sessions.ProcessData", aVar, 2);
            c0565t.m2669q("pid", false);
            c0565t.m2669q("uuid", false);
            descriptor = c0565t;
        }

        private a() {
        }

        @Override // p017B7.InterfaceC0207b, p017B7.InterfaceC0210e, p017B7.InterfaceC0206a
        /* JADX INFO: renamed from: a */
        public final InterfaceC0368d mo758a() {
            return descriptor;
        }

        @Override // p053F7.InterfaceC0551f
        /* JADX INFO: renamed from: d */
        public InterfaceC0207b[] mo2481d() {
            return InterfaceC0551f.a.m2639a(this);
        }

        @Override // p053F7.InterfaceC0551f
        /* JADX INFO: renamed from: e */
        public final InterfaceC0207b[] mo2482e() {
            return new InterfaceC0207b[]{C0552g.f2373a, C0571z.f2409a};
        }

        @Override // p017B7.InterfaceC0206a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final C0539w mo759c(InterfaceC0434e interfaceC0434e) {
            int iMo1951n;
            String strMo1943c;
            int i8;
            AbstractC6232n.m31003e(interfaceC0434e, "decoder");
            InterfaceC0368d interfaceC0368d = descriptor;
            InterfaceC0432c interfaceC0432cMo1975a = interfaceC0434e.mo1975a(interfaceC0368d);
            AbstractC0570y abstractC0570y = null;
            if (interfaceC0432cMo1975a.mo1952o()) {
                iMo1951n = interfaceC0432cMo1975a.mo1951n(interfaceC0368d, 0);
                strMo1943c = interfaceC0432cMo1975a.mo1943c(interfaceC0368d, 1);
                i8 = 3;
            } else {
                boolean z8 = true;
                iMo1951n = 0;
                int i9 = 0;
                String strMo1943c2 = null;
                while (z8) {
                    int iMo1969p = interfaceC0432cMo1975a.mo1969p(interfaceC0368d);
                    if (iMo1969p == -1) {
                        z8 = false;
                    } else if (iMo1969p == 0) {
                        iMo1951n = interfaceC0432cMo1975a.mo1951n(interfaceC0368d, 0);
                        i9 |= 1;
                    } else {
                        if (iMo1969p != 1) {
                            throw new C0211f(iMo1969p);
                        }
                        strMo1943c2 = interfaceC0432cMo1975a.mo1943c(interfaceC0368d, 1);
                        i9 |= 2;
                    }
                }
                strMo1943c = strMo1943c2;
                i8 = i9;
            }
            interfaceC0432cMo1975a.mo1968b(interfaceC0368d);
            return new C0539w(i8, iMo1951n, strMo1943c, abstractC0570y);
        }

        @Override // p017B7.InterfaceC0210e
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final void mo761b(InterfaceC0435f interfaceC0435f, C0539w c0539w) {
            AbstractC6232n.m31003e(interfaceC0435f, "encoder");
            AbstractC6232n.m31003e(c0539w, "value");
            InterfaceC0368d interfaceC0368d = descriptor;
            InterfaceC0433d interfaceC0433dMo1980a = interfaceC0435f.mo1980a(interfaceC0368d);
            C0539w.m2610c(c0539w, interfaceC0433dMo1980a, interfaceC0368d);
            interfaceC0433dMo1980a.mo1973b(interfaceC0368d);
        }
    }

    /* JADX INFO: renamed from: F5.w$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        private b() {
        }

        public final InterfaceC0207b serializer() {
            return a.f2357a;
        }

        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }
    }

    public /* synthetic */ C0539w(int i8, int i9, String str, AbstractC0570y abstractC0570y) {
        if (3 != (i8 & 3)) {
            AbstractC0560o.m2657a(i8, 3, a.f2357a.mo758a());
        }
        this.f2355a = i9;
        this.f2356b = str;
    }

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ void m2610c(C0539w c0539w, InterfaceC0433d interfaceC0433d, InterfaceC0368d interfaceC0368d) {
        interfaceC0433d.mo1959k(interfaceC0368d, 0, c0539w.f2355a);
        interfaceC0433d.mo1964q(interfaceC0368d, 1, c0539w.f2356b);
    }

    /* JADX INFO: renamed from: a */
    public final int m2611a() {
        return this.f2355a;
    }

    /* JADX INFO: renamed from: b */
    public final String m2612b() {
        return this.f2356b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0539w)) {
            return false;
        }
        C0539w c0539w = (C0539w) obj;
        return this.f2355a == c0539w.f2355a && AbstractC6232n.m30999a(this.f2356b, c0539w.f2356b);
    }

    public int hashCode() {
        return (this.f2355a * 31) + this.f2356b.hashCode();
    }

    public String toString() {
        return "ProcessData(pid=" + this.f2355a + ", uuid=" + this.f2356b + ')';
    }

    public C0539w(int i8, String str) {
        AbstractC6232n.m31003e(str, "uuid");
        this.f2355a = i8;
        this.f2356b = str;
    }
}
