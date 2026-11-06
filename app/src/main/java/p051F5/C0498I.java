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
import p053F7.C0555j;
import p053F7.C0565t;
import p053F7.C0571z;
import p053F7.InterfaceC0551f;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p402r2.AbstractC7121u;

/* JADX INFO: renamed from: F5.I */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0498I {
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: a */
    private final String f2155a;

    /* JADX INFO: renamed from: b */
    private final String f2156b;

    /* JADX INFO: renamed from: c */
    private final int f2157c;

    /* JADX INFO: renamed from: d */
    private final long f2158d;

    /* JADX INFO: renamed from: F5.I$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public /* synthetic */ class a implements InterfaceC0551f {

        /* JADX INFO: renamed from: a */
        public static final a f2159a;
        private static final InterfaceC0368d descriptor;

        static {
            a aVar = new a();
            f2159a = aVar;
            C0565t c0565t = new C0565t("com.google.firebase.sessions.SessionDetails", aVar, 4);
            c0565t.m2669q("sessionId", false);
            c0565t.m2669q("firstSessionId", false);
            c0565t.m2669q("sessionIndex", false);
            c0565t.m2669q("sessionStartTimestampUs", false);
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
            C0571z c0571z = C0571z.f2409a;
            return new InterfaceC0207b[]{c0571z, c0571z, C0552g.f2373a, C0555j.f2376a};
        }

        @Override // p017B7.InterfaceC0206a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final C0498I mo759c(InterfaceC0434e interfaceC0434e) {
            String strMo1943c;
            int i8;
            int iMo1951n;
            String str;
            long jMo1946h;
            AbstractC6232n.m31003e(interfaceC0434e, "decoder");
            InterfaceC0368d interfaceC0368d = descriptor;
            InterfaceC0432c interfaceC0432cMo1975a = interfaceC0434e.mo1975a(interfaceC0368d);
            if (interfaceC0432cMo1975a.mo1952o()) {
                strMo1943c = interfaceC0432cMo1975a.mo1943c(interfaceC0368d, 0);
                String strMo1943c2 = interfaceC0432cMo1975a.mo1943c(interfaceC0368d, 1);
                i8 = 15;
                iMo1951n = interfaceC0432cMo1975a.mo1951n(interfaceC0368d, 2);
                str = strMo1943c2;
                jMo1946h = interfaceC0432cMo1975a.mo1946h(interfaceC0368d, 3);
            } else {
                strMo1943c = null;
                String strMo1943c3 = null;
                boolean z8 = true;
                long jMo1946h2 = 0;
                int i9 = 0;
                int iMo1951n2 = 0;
                while (z8) {
                    int iMo1969p = interfaceC0432cMo1975a.mo1969p(interfaceC0368d);
                    if (iMo1969p == -1) {
                        z8 = false;
                    } else if (iMo1969p == 0) {
                        strMo1943c = interfaceC0432cMo1975a.mo1943c(interfaceC0368d, 0);
                        i9 |= 1;
                    } else if (iMo1969p == 1) {
                        strMo1943c3 = interfaceC0432cMo1975a.mo1943c(interfaceC0368d, 1);
                        i9 |= 2;
                    } else if (iMo1969p == 2) {
                        iMo1951n2 = interfaceC0432cMo1975a.mo1951n(interfaceC0368d, 2);
                        i9 |= 4;
                    } else {
                        if (iMo1969p != 3) {
                            throw new C0211f(iMo1969p);
                        }
                        jMo1946h2 = interfaceC0432cMo1975a.mo1946h(interfaceC0368d, 3);
                        i9 |= 8;
                    }
                }
                i8 = i9;
                iMo1951n = iMo1951n2;
                str = strMo1943c3;
                jMo1946h = jMo1946h2;
            }
            String str2 = strMo1943c;
            interfaceC0432cMo1975a.mo1968b(interfaceC0368d);
            return new C0498I(i8, str2, str, iMo1951n, jMo1946h, null);
        }

        @Override // p017B7.InterfaceC0210e
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final void mo761b(InterfaceC0435f interfaceC0435f, C0498I c0498i) {
            AbstractC6232n.m31003e(interfaceC0435f, "encoder");
            AbstractC6232n.m31003e(c0498i, "value");
            InterfaceC0368d interfaceC0368d = descriptor;
            InterfaceC0433d interfaceC0433dMo1980a = interfaceC0435f.mo1980a(interfaceC0368d);
            C0498I.m2493e(c0498i, interfaceC0433dMo1980a, interfaceC0368d);
            interfaceC0433dMo1980a.mo1973b(interfaceC0368d);
        }
    }

    /* JADX INFO: renamed from: F5.I$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        private b() {
        }

        public final InterfaceC0207b serializer() {
            return a.f2159a;
        }

        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }
    }

    public /* synthetic */ C0498I(int i8, String str, String str2, int i9, long j8, AbstractC0570y abstractC0570y) {
        if (15 != (i8 & 15)) {
            AbstractC0560o.m2657a(i8, 15, a.f2159a.mo758a());
        }
        this.f2155a = str;
        this.f2156b = str2;
        this.f2157c = i9;
        this.f2158d = j8;
    }

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ void m2493e(C0498I c0498i, InterfaceC0433d interfaceC0433d, InterfaceC0368d interfaceC0368d) {
        interfaceC0433d.mo1964q(interfaceC0368d, 0, c0498i.f2155a);
        interfaceC0433d.mo1964q(interfaceC0368d, 1, c0498i.f2156b);
        interfaceC0433d.mo1959k(interfaceC0368d, 2, c0498i.f2157c);
        interfaceC0433d.mo1958j(interfaceC0368d, 3, c0498i.f2158d);
    }

    /* JADX INFO: renamed from: a */
    public final String m2494a() {
        return this.f2156b;
    }

    /* JADX INFO: renamed from: b */
    public final String m2495b() {
        return this.f2155a;
    }

    /* JADX INFO: renamed from: c */
    public final int m2496c() {
        return this.f2157c;
    }

    /* JADX INFO: renamed from: d */
    public final long m2497d() {
        return this.f2158d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0498I)) {
            return false;
        }
        C0498I c0498i = (C0498I) obj;
        return AbstractC6232n.m30999a(this.f2155a, c0498i.f2155a) && AbstractC6232n.m30999a(this.f2156b, c0498i.f2156b) && this.f2157c == c0498i.f2157c && this.f2158d == c0498i.f2158d;
    }

    public int hashCode() {
        return (((((this.f2155a.hashCode() * 31) + this.f2156b.hashCode()) * 31) + this.f2157c) * 31) + AbstractC7121u.m33552a(this.f2158d);
    }

    public String toString() {
        return "SessionDetails(sessionId=" + this.f2155a + ", firstSessionId=" + this.f2156b + ", sessionIndex=" + this.f2157c + ", sessionStartTimestampUs=" + this.f2158d + ')';
    }

    public C0498I(String str, String str2, int i8, long j8) {
        AbstractC6232n.m31003e(str, "sessionId");
        AbstractC6232n.m31003e(str2, "firstSessionId");
        this.f2155a = str;
        this.f2156b = str2;
        this.f2157c = i8;
        this.f2158d = j8;
    }
}
