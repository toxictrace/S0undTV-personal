package p056G1;

import p010B0.AbstractC0144e0;
import p010B0.C0115F;
import p010B0.C0118I;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1451w;
import p226Z0.InterfaceC3010Z;
import p226Z0.InterfaceC3034u;
import p463y0.C7849G;
import p463y0.C7889x;

/* JADX INFO: renamed from: G1.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0688v implements InterfaceC0680n {

    /* JADX INFO: renamed from: a */
    private final String f2936a;

    /* JADX INFO: renamed from: f */
    private String f2941f;

    /* JADX INFO: renamed from: g */
    private InterfaceC3010Z f2942g;

    /* JADX INFO: renamed from: j */
    private boolean f2945j;

    /* JADX INFO: renamed from: l */
    private int f2947l;

    /* JADX INFO: renamed from: m */
    private int f2948m;

    /* JADX INFO: renamed from: o */
    private int f2950o;

    /* JADX INFO: renamed from: p */
    private int f2951p;

    /* JADX INFO: renamed from: t */
    private int f2955t;

    /* JADX INFO: renamed from: v */
    private boolean f2957v;

    /* JADX INFO: renamed from: e */
    private int f2940e = 0;

    /* JADX INFO: renamed from: b */
    private final C0118I f2937b = new C0118I(new byte[15], 2);

    /* JADX INFO: renamed from: c */
    private final C0115F f2938c = new C0115F();

    /* JADX INFO: renamed from: d */
    private final C0118I f2939d = new C0118I();

    /* JADX INFO: renamed from: q */
    private AbstractC0689w.b f2952q = new AbstractC0689w.b();

    /* JADX INFO: renamed from: r */
    private int f2953r = -2147483647;

    /* JADX INFO: renamed from: s */
    private int f2954s = -1;

    /* JADX INFO: renamed from: u */
    private long f2956u = -1;

    /* JADX INFO: renamed from: k */
    private boolean f2946k = true;

    /* JADX INFO: renamed from: n */
    private boolean f2949n = true;

    /* JADX INFO: renamed from: h */
    private double f2943h = -9.223372036854776E18d;

    /* JADX INFO: renamed from: i */
    private double f2944i = -9.223372036854776E18d;

    public C0688v(String str) {
        this.f2936a = str;
    }

    /* JADX INFO: renamed from: g */
    private void m3108g(C0118I c0118i, C0118I c0118i2, boolean z8) {
        int iM177h = c0118i.m177h();
        int iMin = Math.min(c0118i.m167b(), c0118i2.m167b());
        c0118i.m189x(c0118i2.m175g(), c0118i2.m177h(), iMin);
        c0118i2.m180j0(iMin);
        if (z8) {
            c0118i.m179i0(iM177h);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m3109h() {
        int i8;
        if (this.f2957v) {
            this.f2946k = false;
            i8 = 1;
        } else {
            i8 = 0;
        }
        double d9 = (((double) (this.f2954s - this.f2955t)) * 1000000.0d) / ((double) this.f2953r);
        long jRound = Math.round(this.f2943h);
        if (this.f2945j) {
            this.f2945j = false;
            this.f2943h = this.f2944i;
        } else {
            this.f2943h += d9;
        }
        this.f2942g.mo9804f(jRound, i8, this.f2951p, 0, null);
        this.f2957v = false;
        this.f2955t = 0;
        this.f2951p = 0;
    }

    /* JADX INFO: renamed from: i */
    private void m3110i(C0115F c0115f) throws C7849G {
        AbstractC0689w.c cVarM3122h = AbstractC0689w.m3122h(c0115f);
        this.f2953r = cVarM3122h.f2962b;
        this.f2954s = cVarM3122h.f2963c;
        long j8 = this.f2956u;
        long j9 = this.f2952q.f2959b;
        if (j8 != j9) {
            this.f2956u = j9;
            String str = "mhm1";
            if (cVarM3122h.f2961a != -1) {
                str = "mhm1" + String.format(".%02X", Integer.valueOf(cVarM3122h.f2961a));
            }
            byte[] bArr = cVarM3122h.f2964d;
            this.f2942g.mo9917c(new C7889x.b().m37125p0(this.f2941f).m37112c0(this.f2936a).m37095G0("audio/mhm1").m37096H0(this.f2953r).m37110a0(str).m37126q0((bArr == null || bArr.length <= 0) ? null : AbstractC1451w.m6717D(AbstractC0144e0.f474f, bArr)).m37104U());
        }
        this.f2957v = true;
    }

    /* JADX INFO: renamed from: j */
    private boolean m3111j() throws C7849G {
        int iM182l = this.f2937b.m182l();
        this.f2938c.m122o(this.f2937b.m175g(), iM182l);
        boolean zM3121g = AbstractC0689w.m3121g(this.f2938c, this.f2952q);
        if (zM3121g) {
            this.f2950o = 0;
            this.f2951p += this.f2952q.f2960c + iM182l;
        }
        return zM3121g;
    }

    /* JADX INFO: renamed from: k */
    private boolean m3112k(int i8) {
        return i8 == 1 || i8 == 17;
    }

    /* JADX INFO: renamed from: l */
    private boolean m3113l(C0118I c0118i) {
        int i8 = this.f2947l;
        if ((i8 & 2) == 0) {
            c0118i.m179i0(c0118i.m182l());
            return false;
        }
        if ((i8 & 4) != 0) {
            return true;
        }
        while (c0118i.m167b() > 0) {
            int i9 = this.f2948m << 8;
            this.f2948m = i9;
            int iM159T = i9 | c0118i.m159T();
            this.f2948m = iM159T;
            if (AbstractC0689w.m3119e(iM159T)) {
                c0118i.m179i0(c0118i.m177h() - 3);
                this.f2948m = 0;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    private void m3114m(C0118I c0118i) {
        int iMin = Math.min(c0118i.m167b(), this.f2952q.f2960c - this.f2950o);
        this.f2942g.mo9803e(c0118i, iMin);
        this.f2950o += iMin;
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: a */
    public void mo3006a(C0118I c0118i) throws C7849G {
        AbstractC1315o.m5662p(this.f2942g);
        while (c0118i.m167b() > 0) {
            int i8 = this.f2940e;
            if (i8 != 0) {
                if (i8 == 1) {
                    m3108g(c0118i, this.f2937b, false);
                    if (this.f2937b.m167b() != 0) {
                        this.f2949n = false;
                    } else if (m3111j()) {
                        this.f2937b.m179i0(0);
                        InterfaceC3010Z interfaceC3010Z = this.f2942g;
                        C0118I c0118i2 = this.f2937b;
                        interfaceC3010Z.mo9803e(c0118i2, c0118i2.m182l());
                        this.f2937b.m173e0(2);
                        this.f2939d.m173e0(this.f2952q.f2960c);
                        this.f2949n = true;
                        this.f2940e = 2;
                    } else if (this.f2937b.m182l() < 15) {
                        C0118I c0118i3 = this.f2937b;
                        c0118i3.m178h0(c0118i3.m182l() + 1);
                        this.f2949n = false;
                    }
                } else {
                    if (i8 != 2) {
                        throw new IllegalStateException();
                    }
                    if (m3112k(this.f2952q.f2958a)) {
                        m3108g(c0118i, this.f2939d, true);
                    }
                    m3114m(c0118i);
                    int i9 = this.f2950o;
                    AbstractC0689w.b bVar = this.f2952q;
                    if (i9 == bVar.f2960c) {
                        int i10 = bVar.f2958a;
                        if (i10 == 1) {
                            m3110i(new C0115F(this.f2939d.m175g()));
                        } else if (i10 == 17) {
                            this.f2955t = AbstractC0689w.m3120f(new C0115F(this.f2939d.m175g()));
                        } else if (i10 == 2) {
                            m3109h();
                        }
                        this.f2940e = 1;
                    }
                }
            } else if (m3113l(c0118i)) {
                this.f2940e = 1;
            }
        }
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: b */
    public void mo3007b() {
        this.f2940e = 0;
        this.f2948m = 0;
        this.f2937b.m173e0(2);
        this.f2950o = 0;
        this.f2951p = 0;
        this.f2953r = -2147483647;
        this.f2954s = -1;
        this.f2955t = 0;
        this.f2956u = -1L;
        this.f2957v = false;
        this.f2945j = false;
        this.f2949n = true;
        this.f2946k = true;
        this.f2943h = -9.223372036854776E18d;
        this.f2944i = -9.223372036854776E18d;
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void mo3008c() {
        AbstractC0679m.m3053b(this);
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void mo3009d() {
        AbstractC0679m.m3052a(this);
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: e */
    public void mo3010e(long j8, int i8) {
        this.f2947l = i8;
        if (!this.f2946k && (this.f2951p != 0 || !this.f2949n)) {
            this.f2945j = true;
        }
        if (j8 != -9223372036854775807L) {
            if (this.f2945j) {
                this.f2944i = j8;
            } else {
                this.f2943h = j8;
            }
        }
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: f */
    public void mo3011f(InterfaceC3034u interfaceC3034u, InterfaceC0663M.d dVar) {
        dVar.m2992a();
        this.f2941f = dVar.m2993b();
        this.f2942g = interfaceC3034u.mo9799v(dVar.m2994c(), 1);
    }
}
