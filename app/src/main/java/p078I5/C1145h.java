package p078I5;

import p017B7.C0211f;
import p017B7.InterfaceC0207b;
import p026C7.AbstractC0272a;
import p035D7.InterfaceC0368d;
import p044E7.InterfaceC0432c;
import p044E7.InterfaceC0433d;
import p044E7.InterfaceC0434e;
import p044E7.InterfaceC0435f;
import p053F7.AbstractC0560o;
import p053F7.AbstractC0570y;
import p053F7.C0547b;
import p053F7.C0549d;
import p053F7.C0552g;
import p053F7.C0555j;
import p053F7.C0565t;
import p053F7.InterfaceC0551f;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: I5.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1145h {
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: a */
    private final Boolean f4560a;

    /* JADX INFO: renamed from: b */
    private final Double f4561b;

    /* JADX INFO: renamed from: c */
    private final Integer f4562c;

    /* JADX INFO: renamed from: d */
    private final Integer f4563d;

    /* JADX INFO: renamed from: e */
    private final Long f4564e;

    /* JADX INFO: renamed from: I5.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public /* synthetic */ class a implements InterfaceC0551f {

        /* JADX INFO: renamed from: a */
        public static final a f4565a;
        private static final InterfaceC0368d descriptor;

        static {
            a aVar = new a();
            f4565a = aVar;
            C0565t c0565t = new C0565t("com.google.firebase.sessions.settings.SessionConfigs", aVar, 5);
            c0565t.m2669q("sessionsEnabled", false);
            c0565t.m2669q("sessionSamplingRate", false);
            c0565t.m2669q("sessionTimeoutSeconds", false);
            c0565t.m2669q("cacheDurationSeconds", false);
            c0565t.m2669q("cacheUpdatedTimeSeconds", false);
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
            InterfaceC0207b interfaceC0207bM1176a = AbstractC0272a.m1176a(C0547b.f2363a);
            InterfaceC0207b interfaceC0207bM1176a2 = AbstractC0272a.m1176a(C0549d.f2365a);
            C0552g c0552g = C0552g.f2373a;
            return new InterfaceC0207b[]{interfaceC0207bM1176a, interfaceC0207bM1176a2, AbstractC0272a.m1176a(c0552g), AbstractC0272a.m1176a(c0552g), AbstractC0272a.m1176a(C0555j.f2376a)};
        }

        @Override // p017B7.InterfaceC0206a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final C1145h mo759c(InterfaceC0434e interfaceC0434e) {
            int i8;
            Boolean bool;
            Double d9;
            Integer num;
            Integer num2;
            Long l8;
            AbstractC6232n.m31003e(interfaceC0434e, "decoder");
            InterfaceC0368d interfaceC0368d = descriptor;
            InterfaceC0432c interfaceC0432cMo1975a = interfaceC0434e.mo1975a(interfaceC0368d);
            Boolean bool2 = null;
            if (interfaceC0432cMo1975a.mo1952o()) {
                Boolean bool3 = (Boolean) interfaceC0432cMo1975a.mo1950m(interfaceC0368d, 0, C0547b.f2363a, null);
                Double d10 = (Double) interfaceC0432cMo1975a.mo1950m(interfaceC0368d, 1, C0549d.f2365a, null);
                C0552g c0552g = C0552g.f2373a;
                Integer num3 = (Integer) interfaceC0432cMo1975a.mo1950m(interfaceC0368d, 2, c0552g, null);
                bool = bool3;
                num2 = (Integer) interfaceC0432cMo1975a.mo1950m(interfaceC0368d, 3, c0552g, null);
                l8 = (Long) interfaceC0432cMo1975a.mo1950m(interfaceC0368d, 4, C0555j.f2376a, null);
                num = num3;
                d9 = d10;
                i8 = 31;
            } else {
                boolean z8 = true;
                int i9 = 0;
                Double d11 = null;
                Integer num4 = null;
                Integer num5 = null;
                Long l9 = null;
                while (z8) {
                    int iMo1969p = interfaceC0432cMo1975a.mo1969p(interfaceC0368d);
                    if (iMo1969p == -1) {
                        z8 = false;
                    } else if (iMo1969p == 0) {
                        bool2 = (Boolean) interfaceC0432cMo1975a.mo1950m(interfaceC0368d, 0, C0547b.f2363a, bool2);
                        i9 |= 1;
                    } else if (iMo1969p == 1) {
                        d11 = (Double) interfaceC0432cMo1975a.mo1950m(interfaceC0368d, 1, C0549d.f2365a, d11);
                        i9 |= 2;
                    } else if (iMo1969p == 2) {
                        num4 = (Integer) interfaceC0432cMo1975a.mo1950m(interfaceC0368d, 2, C0552g.f2373a, num4);
                        i9 |= 4;
                    } else if (iMo1969p == 3) {
                        num5 = (Integer) interfaceC0432cMo1975a.mo1950m(interfaceC0368d, 3, C0552g.f2373a, num5);
                        i9 |= 8;
                    } else {
                        if (iMo1969p != 4) {
                            throw new C0211f(iMo1969p);
                        }
                        l9 = (Long) interfaceC0432cMo1975a.mo1950m(interfaceC0368d, 4, C0555j.f2376a, l9);
                        i9 |= 16;
                    }
                }
                i8 = i9;
                bool = bool2;
                d9 = d11;
                num = num4;
                num2 = num5;
                l8 = l9;
            }
            interfaceC0432cMo1975a.mo1968b(interfaceC0368d);
            return new C1145h(i8, bool, d9, num, num2, l8, null);
        }

        @Override // p017B7.InterfaceC0210e
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final void mo761b(InterfaceC0435f interfaceC0435f, C1145h c1145h) {
            AbstractC6232n.m31003e(interfaceC0435f, "encoder");
            AbstractC6232n.m31003e(c1145h, "value");
            InterfaceC0368d interfaceC0368d = descriptor;
            InterfaceC0433d interfaceC0433dMo1980a = interfaceC0435f.mo1980a(interfaceC0368d);
            C1145h.m5109f(c1145h, interfaceC0433dMo1980a, interfaceC0368d);
            interfaceC0433dMo1980a.mo1973b(interfaceC0368d);
        }
    }

    /* JADX INFO: renamed from: I5.h$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        private b() {
        }

        public final InterfaceC0207b serializer() {
            return a.f4565a;
        }

        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }
    }

    public /* synthetic */ C1145h(int i8, Boolean bool, Double d9, Integer num, Integer num2, Long l8, AbstractC0570y abstractC0570y) {
        if (31 != (i8 & 31)) {
            AbstractC0560o.m2657a(i8, 31, a.f4565a.mo758a());
        }
        this.f4560a = bool;
        this.f4561b = d9;
        this.f4562c = num;
        this.f4563d = num2;
        this.f4564e = l8;
    }

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ void m5109f(C1145h c1145h, InterfaceC0433d interfaceC0433d, InterfaceC0368d interfaceC0368d) {
        interfaceC0433d.mo1956h(interfaceC0368d, 0, C0547b.f2363a, c1145h.f4560a);
        interfaceC0433d.mo1956h(interfaceC0368d, 1, C0549d.f2365a, c1145h.f4561b);
        C0552g c0552g = C0552g.f2373a;
        interfaceC0433d.mo1956h(interfaceC0368d, 2, c0552g, c1145h.f4562c);
        interfaceC0433d.mo1956h(interfaceC0368d, 3, c0552g, c1145h.f4563d);
        interfaceC0433d.mo1956h(interfaceC0368d, 4, C0555j.f2376a, c1145h.f4564e);
    }

    /* JADX INFO: renamed from: a */
    public final Integer m5110a() {
        return this.f4563d;
    }

    /* JADX INFO: renamed from: b */
    public final Long m5111b() {
        return this.f4564e;
    }

    /* JADX INFO: renamed from: c */
    public final Double m5112c() {
        return this.f4561b;
    }

    /* JADX INFO: renamed from: d */
    public final Integer m5113d() {
        return this.f4562c;
    }

    /* JADX INFO: renamed from: e */
    public final Boolean m5114e() {
        return this.f4560a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1145h)) {
            return false;
        }
        C1145h c1145h = (C1145h) obj;
        return AbstractC6232n.m30999a(this.f4560a, c1145h.f4560a) && AbstractC6232n.m30999a(this.f4561b, c1145h.f4561b) && AbstractC6232n.m30999a(this.f4562c, c1145h.f4562c) && AbstractC6232n.m30999a(this.f4563d, c1145h.f4563d) && AbstractC6232n.m30999a(this.f4564e, c1145h.f4564e);
    }

    public int hashCode() {
        Boolean bool = this.f4560a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Double d9 = this.f4561b;
        int iHashCode2 = (iHashCode + (d9 == null ? 0 : d9.hashCode())) * 31;
        Integer num = this.f4562c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f4563d;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l8 = this.f4564e;
        return iHashCode4 + (l8 != null ? l8.hashCode() : 0);
    }

    public String toString() {
        return "SessionConfigs(sessionsEnabled=" + this.f4560a + ", sessionSamplingRate=" + this.f4561b + ", sessionTimeoutSeconds=" + this.f4562c + ", cacheDurationSeconds=" + this.f4563d + ", cacheUpdatedTimeSeconds=" + this.f4564e + ')';
    }

    public C1145h(Boolean bool, Double d9, Integer num, Integer num2, Long l8) {
        this.f4560a = bool;
        this.f4561b = d9;
        this.f4562c = num;
        this.f4563d = num2;
        this.f4564e = l8;
    }
}
