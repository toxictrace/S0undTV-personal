package p051F5;

import org.joda.time.DateTimeConstants;
import p017B7.C0211f;
import p017B7.InterfaceC0207b;
import p035D7.InterfaceC0368d;
import p044E7.InterfaceC0432c;
import p044E7.InterfaceC0433d;
import p044E7.InterfaceC0434e;
import p044E7.InterfaceC0435f;
import p053F7.AbstractC0560o;
import p053F7.AbstractC0570y;
import p053F7.C0555j;
import p053F7.C0565t;
import p053F7.InterfaceC0551f;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p389p7.AbstractC6924c;
import p389p7.C6922a;
import p389p7.EnumC6925d;
import p402r2.AbstractC7121u;

/* JADX INFO: renamed from: F5.X */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0512X {
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: a */
    private final long f2252a;

    /* JADX INFO: renamed from: b */
    private final long f2253b;

    /* JADX INFO: renamed from: c */
    private final long f2254c;

    /* JADX INFO: renamed from: F5.X$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public /* synthetic */ class a implements InterfaceC0551f {

        /* JADX INFO: renamed from: a */
        public static final a f2255a;
        private static final InterfaceC0368d descriptor;

        static {
            a aVar = new a();
            f2255a = aVar;
            C0565t c0565t = new C0565t("com.google.firebase.sessions.Time", aVar, 3);
            c0565t.m2669q("ms", false);
            c0565t.m2669q("us", true);
            c0565t.m2669q("seconds", true);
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
            C0555j c0555j = C0555j.f2376a;
            return new InterfaceC0207b[]{c0555j, c0555j, c0555j};
        }

        @Override // p017B7.InterfaceC0206a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final C0512X mo759c(InterfaceC0434e interfaceC0434e) {
            int i8;
            long jMo1946h;
            long j8;
            long j9;
            AbstractC6232n.m31003e(interfaceC0434e, "decoder");
            InterfaceC0368d interfaceC0368d = descriptor;
            InterfaceC0432c interfaceC0432cMo1975a = interfaceC0434e.mo1975a(interfaceC0368d);
            if (interfaceC0432cMo1975a.mo1952o()) {
                long jMo1946h2 = interfaceC0432cMo1975a.mo1946h(interfaceC0368d, 0);
                long jMo1946h3 = interfaceC0432cMo1975a.mo1946h(interfaceC0368d, 1);
                jMo1946h = interfaceC0432cMo1975a.mo1946h(interfaceC0368d, 2);
                i8 = 7;
                j8 = jMo1946h2;
                j9 = jMo1946h3;
            } else {
                long jMo1946h4 = 0;
                boolean z8 = true;
                int i9 = 0;
                long jMo1946h5 = 0;
                long jMo1946h6 = 0;
                while (z8) {
                    int iMo1969p = interfaceC0432cMo1975a.mo1969p(interfaceC0368d);
                    if (iMo1969p == -1) {
                        z8 = false;
                    } else if (iMo1969p == 0) {
                        jMo1946h5 = interfaceC0432cMo1975a.mo1946h(interfaceC0368d, 0);
                        i9 |= 1;
                    } else if (iMo1969p == 1) {
                        jMo1946h6 = interfaceC0432cMo1975a.mo1946h(interfaceC0368d, 1);
                        i9 |= 2;
                    } else {
                        if (iMo1969p != 2) {
                            throw new C0211f(iMo1969p);
                        }
                        jMo1946h4 = interfaceC0432cMo1975a.mo1946h(interfaceC0368d, 2);
                        i9 |= 4;
                    }
                }
                i8 = i9;
                jMo1946h = jMo1946h4;
                j8 = jMo1946h5;
                j9 = jMo1946h6;
            }
            interfaceC0432cMo1975a.mo1968b(interfaceC0368d);
            return new C0512X(i8, j8, j9, jMo1946h, null);
        }

        @Override // p017B7.InterfaceC0210e
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final void mo761b(InterfaceC0435f interfaceC0435f, C0512X c0512x) {
            AbstractC6232n.m31003e(interfaceC0435f, "encoder");
            AbstractC6232n.m31003e(c0512x, "value");
            InterfaceC0368d interfaceC0368d = descriptor;
            InterfaceC0433d interfaceC0433dMo1980a = interfaceC0435f.mo1980a(interfaceC0368d);
            C0512X.m2563d(c0512x, interfaceC0433dMo1980a, interfaceC0368d);
            interfaceC0433dMo1980a.mo1973b(interfaceC0368d);
        }
    }

    /* JADX INFO: renamed from: F5.X$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        private b() {
        }

        public final InterfaceC0207b serializer() {
            return a.f2255a;
        }

        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }
    }

    public /* synthetic */ C0512X(int i8, long j8, long j9, long j10, AbstractC0570y abstractC0570y) {
        if (1 != (i8 & 1)) {
            AbstractC0560o.m2657a(i8, 1, a.f2255a.mo758a());
        }
        this.f2252a = j8;
        this.f2253b = (i8 & 2) == 0 ? ((long) DateTimeConstants.MILLIS_PER_SECOND) * j8 : j9;
        if ((i8 & 4) == 0) {
            this.f2254c = j8 / ((long) DateTimeConstants.MILLIS_PER_SECOND);
        } else {
            this.f2254c = j10;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ void m2563d(C0512X c0512x, InterfaceC0433d interfaceC0433d, InterfaceC0368d interfaceC0368d) {
        interfaceC0433d.mo1958j(interfaceC0368d, 0, c0512x.f2252a);
        if (interfaceC0433d.mo1974g(interfaceC0368d, 1) || c0512x.f2253b != c0512x.f2252a * ((long) DateTimeConstants.MILLIS_PER_SECOND)) {
            interfaceC0433d.mo1958j(interfaceC0368d, 1, c0512x.f2253b);
        }
        if (!interfaceC0433d.mo1974g(interfaceC0368d, 2) && c0512x.f2254c == c0512x.f2252a / ((long) DateTimeConstants.MILLIS_PER_SECOND)) {
            return;
        }
        interfaceC0433d.mo1958j(interfaceC0368d, 2, c0512x.f2254c);
    }

    /* JADX INFO: renamed from: a */
    public final long m2564a() {
        return this.f2254c;
    }

    /* JADX INFO: renamed from: b */
    public final long m2565b() {
        return this.f2253b;
    }

    /* JADX INFO: renamed from: c */
    public final long m2566c(C0512X c0512x) {
        AbstractC6232n.m31003e(c0512x, "time");
        C6922a.a aVar = C6922a.f29952o;
        return AbstractC6924c.m32908p(this.f2252a - c0512x.f2252a, EnumC6925d.MILLISECONDS);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0512X) && this.f2252a == ((C0512X) obj).f2252a;
    }

    public int hashCode() {
        return AbstractC7121u.m33552a(this.f2252a);
    }

    public String toString() {
        return "Time(ms=" + this.f2252a + ')';
    }

    public C0512X(long j8) {
        this.f2252a = j8;
        long j9 = DateTimeConstants.MILLIS_PER_SECOND;
        this.f2253b = j8 * j9;
        this.f2254c = j8 / j9;
    }
}
