package p056G1;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import p010B0.AbstractC0144e0;
import p010B0.C0118I;
import p086J4.AbstractC1315o;
import p131O4.AbstractC1798h;
import p226Z0.AbstractC3030q;
import p226Z0.InterfaceC3010Z;
import p226Z0.InterfaceC3034u;
import p463y0.C7849G;
import p463y0.C7889x;

/* JADX INFO: renamed from: G1.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0677k implements InterfaceC0680n {

    /* JADX INFO: renamed from: a */
    private final C0118I f2733a;

    /* JADX INFO: renamed from: c */
    private final String f2735c;

    /* JADX INFO: renamed from: d */
    private final int f2736d;

    /* JADX INFO: renamed from: e */
    private final String f2737e;

    /* JADX INFO: renamed from: f */
    private String f2738f;

    /* JADX INFO: renamed from: g */
    private InterfaceC3010Z f2739g;

    /* JADX INFO: renamed from: i */
    private int f2741i;

    /* JADX INFO: renamed from: j */
    private int f2742j;

    /* JADX INFO: renamed from: k */
    private int f2743k;

    /* JADX INFO: renamed from: l */
    private long f2744l;

    /* JADX INFO: renamed from: m */
    private C7889x f2745m;

    /* JADX INFO: renamed from: n */
    private int f2746n;

    /* JADX INFO: renamed from: o */
    private int f2747o;

    /* JADX INFO: renamed from: p */
    private int f2748p;

    /* JADX INFO: renamed from: s */
    private boolean f2751s;

    /* JADX INFO: renamed from: v */
    private boolean f2754v;

    /* JADX INFO: renamed from: w */
    private boolean f2755w;

    /* JADX INFO: renamed from: h */
    private int f2740h = 0;

    /* JADX INFO: renamed from: t */
    private long f2752t = -9223372036854775807L;

    /* JADX INFO: renamed from: u */
    private long f2753u = -9223372036854775807L;

    /* JADX INFO: renamed from: b */
    private final AtomicInteger f2734b = new AtomicInteger();

    /* JADX INFO: renamed from: q */
    private int f2749q = -1;

    /* JADX INFO: renamed from: r */
    private int f2750r = -1;

    public C0677k(String str, int i8, int i9, String str2) {
        this.f2733a = new C0118I(new byte[i9]);
        this.f2735c = str;
        this.f2736d = i8;
        this.f2737e = str2;
    }

    /* JADX INFO: renamed from: g */
    private boolean m3044g(C0118I c0118i, byte[] bArr, int i8) {
        int iMin = Math.min(c0118i.m167b(), i8 - this.f2741i);
        c0118i.m189x(bArr, this.f2741i, iMin);
        int i9 = this.f2741i + iMin;
        this.f2741i = i9;
        return i9 == i8;
    }

    /* JADX INFO: renamed from: h */
    private void m3045h() {
        this.f2754v = true;
        byte[] bArrM175g = this.f2733a.m175g();
        if (this.f2745m == null) {
            this.f2745m = AbstractC3030q.m13996l(bArrM175g, this.f2738f, this.f2735c, this.f2736d, this.f2737e, null);
            this.f2751s = true;
        }
        this.f2746n = AbstractC3030q.m13986b(bArrM175g);
        this.f2744l = AbstractC1798h.m8562e(AbstractC0144e0.m404k1(AbstractC3030q.m13995k(bArrM175g), this.f2745m.f34867M));
    }

    /* JADX INFO: renamed from: i */
    private void m3046i() throws C7849G {
        AbstractC3030q.b bVarM13997m = AbstractC3030q.m13997m(this.f2733a.m175g());
        m3050m(bVarM13997m);
        this.f2746n = bVarM13997m.f12703d;
        long j8 = bVarM13997m.f12704e;
        if (j8 != -9223372036854775807L) {
            this.f2744l = j8;
        }
    }

    /* JADX INFO: renamed from: j */
    private void m3047j() throws C7849G {
        AbstractC3030q.b bVarM13999o = AbstractC3030q.m13999o(this.f2733a.m175g(), this.f2734b);
        if (this.f2748p == 3) {
            m3050m(bVarM13999o);
        }
        this.f2746n = bVarM13999o.f12703d;
        long j8 = bVarM13999o.f12704e;
        if (j8 == -9223372036854775807L) {
            j8 = 0;
        }
        this.f2744l = j8;
    }

    /* JADX INFO: renamed from: k */
    private void m3048k(int i8) {
        byte[] bArrM175g = this.f2733a.m175g();
        bArrM175g[0] = (byte) ((i8 >> 24) & 255);
        bArrM175g[1] = (byte) ((i8 >> 16) & 255);
        bArrM175g[2] = (byte) ((i8 >> 8) & 255);
        bArrM175g[3] = (byte) (i8 & 255);
        this.f2741i = 4;
    }

    /* JADX INFO: renamed from: l */
    private boolean m3049l(C0118I c0118i) {
        while (c0118i.m167b() > 0) {
            int i8 = this.f2743k << 8;
            this.f2743k = i8;
            int iM159T = i8 | c0118i.m159T();
            this.f2743k = iM159T;
            int iM13987c = AbstractC3030q.m13987c(iM159T);
            this.f2748p = iM13987c;
            if (iM13987c != 0) {
                m3048k(this.f2743k);
                this.f2743k = 0;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    private void m3050m(AbstractC3030q.b bVar) {
        int i8;
        int i9 = bVar.f12701b;
        if (i9 == -2147483647 || (i8 = bVar.f12702c) == -1) {
            return;
        }
        String str = bVar.f12700a;
        if (str == null) {
            C7889x c7889x = this.f2745m;
            str = c7889x != null ? c7889x.f34893q : null;
        }
        C7889x c7889x2 = this.f2745m;
        if (c7889x2 != null && !this.f2751s && i8 == c7889x2.f34865K && i9 == c7889x2.f34867M && Objects.equals(str, c7889x2.f34893q)) {
            return;
        }
        C7889x c7889x3 = this.f2745m;
        C7889x c7889xM37104U = (c7889x3 == null ? new C7889x.b() : c7889x3.m37038b()).m37125p0(this.f2738f).m37112c0(this.f2737e).m37095G0(str).m37108Y(bVar.f12702c).m37096H0(bVar.f12701b).m37129t0(this.f2735c).m37093E0(this.f2736d).m37104U();
        this.f2745m = c7889xM37104U;
        this.f2739g.mo9917c(c7889xM37104U);
        this.f2751s = false;
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: a */
    public void mo3006a(C0118I c0118i) throws C7849G {
        AbstractC1315o.m5662p(this.f2739g);
        while (c0118i.m167b() > 0) {
            switch (this.f2740h) {
                case 0:
                    if (m3049l(c0118i)) {
                        if (this.f2755w && this.f2748p == 2) {
                            this.f2741i = 0;
                        } else {
                            int i8 = this.f2748p;
                            if (i8 == 1) {
                                this.f2755w = false;
                            }
                            if (i8 == 3 || i8 == 4) {
                                this.f2740h = 4;
                            } else if (i8 != 1) {
                                this.f2740h = 2;
                            } else {
                                this.f2740h = 1;
                            }
                        }
                    }
                    break;
                case 1:
                    if (m3044g(c0118i, this.f2733a.m175g(), 18)) {
                        m3045h();
                        this.f2733a.m179i0(0);
                        this.f2739g.mo9803e(this.f2733a, 18);
                        this.f2740h = 6;
                    }
                    break;
                case 2:
                    if (m3044g(c0118i, this.f2733a.m175g(), 7)) {
                        this.f2749q = AbstractC3030q.m13998n(this.f2733a.m175g());
                        this.f2740h = 3;
                    }
                    break;
                case 3:
                    if (m3044g(c0118i, this.f2733a.m175g(), this.f2749q)) {
                        m3046i();
                        this.f2733a.m179i0(0);
                        this.f2739g.mo9803e(this.f2733a, this.f2749q);
                        this.f2740h = 6;
                    }
                    break;
                case 4:
                    if (m3044g(c0118i, this.f2733a.m175g(), 6)) {
                        int iM14000p = AbstractC3030q.m14000p(this.f2733a.m175g());
                        this.f2750r = iM14000p;
                        int i9 = this.f2741i;
                        if (i9 > iM14000p) {
                            int i10 = i9 - iM14000p;
                            this.f2741i = i9 - i10;
                            c0118i.m179i0(c0118i.m177h() - i10);
                        }
                        this.f2740h = 5;
                    }
                    break;
                case 5:
                    if (m3044g(c0118i, this.f2733a.m175g(), this.f2750r)) {
                        m3047j();
                        this.f2733a.m179i0(0);
                        this.f2739g.mo9803e(this.f2733a, this.f2750r);
                        this.f2740h = 6;
                    }
                    break;
                case 6:
                    int iMin = Math.min(c0118i.m167b(), this.f2746n - this.f2741i);
                    this.f2739g.mo9803e(c0118i, iMin);
                    int i11 = this.f2741i + iMin;
                    this.f2741i = i11;
                    int i12 = this.f2746n;
                    if (i11 == i12) {
                        if (this.f2748p != 1) {
                            AbstractC1315o.m5667u(this.f2752t != -9223372036854775807L);
                            int i13 = this.f2746n;
                            int i14 = this.f2748p;
                            int i15 = i13 + (i14 == 2 ? this.f2747o : 0);
                            long j8 = this.f2752t;
                            this.f2739g.mo9804f(j8, i14 == 4 ? 0 : 1, i15, 0, null);
                            this.f2752t += this.f2744l;
                            long j9 = this.f2753u;
                            if (j9 != -9223372036854775807L) {
                                if (j9 != j8) {
                                    this.f2752t = j9;
                                }
                                this.f2753u = -9223372036854775807L;
                            }
                            this.f2747o = 0;
                            this.f2740h = 0;
                        } else {
                            this.f2747o = i12;
                            this.f2741i = 0;
                            this.f2742j = 0;
                            this.f2740h = 7;
                        }
                    }
                    break;
                case 7:
                    while (c0118i.m167b() > 0 && this.f2741i < 4) {
                        int i16 = this.f2742j << 8;
                        this.f2742j = i16;
                        this.f2742j = i16 | c0118i.m159T();
                        this.f2741i++;
                    }
                    if (this.f2741i == 4) {
                        if (AbstractC3030q.m13987c(this.f2742j) != 2) {
                            if (this.f2751s) {
                                this.f2739g.mo9917c((C7889x) AbstractC1315o.m5662p(this.f2745m));
                                this.f2751s = false;
                            }
                            AbstractC1315o.m5667u(this.f2752t != -9223372036854775807L);
                            long j10 = this.f2752t;
                            this.f2739g.mo9804f(j10, 1, this.f2747o, 0, null);
                            this.f2752t += this.f2744l;
                            long j11 = this.f2753u;
                            if (j11 != -9223372036854775807L) {
                                if (j11 != j10) {
                                    this.f2752t = j11;
                                }
                                this.f2753u = -9223372036854775807L;
                            }
                            this.f2747o = 0;
                            int i17 = this.f2742j;
                            this.f2743k = i17;
                            this.f2742j = 0;
                            int iM13987c = AbstractC3030q.m13987c(i17);
                            this.f2748p = iM13987c;
                            if (iM13987c == 3 || iM13987c == 4) {
                                m3048k(this.f2743k);
                                this.f2743k = 0;
                                this.f2740h = 4;
                            } else if (iM13987c != 1) {
                                this.f2741i = 0;
                                this.f2740h = 0;
                            } else {
                                m3048k(this.f2743k);
                                this.f2743k = 0;
                                this.f2740h = 1;
                            }
                        } else {
                            m3048k(this.f2742j);
                            this.f2748p = 2;
                            this.f2742j = 0;
                            this.f2740h = 2;
                        }
                    }
                    break;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: b */
    public void mo3007b() {
        this.f2740h = 0;
        this.f2741i = 0;
        this.f2743k = 0;
        this.f2742j = 0;
        this.f2747o = 0;
        this.f2752t = -9223372036854775807L;
        this.f2753u = -9223372036854775807L;
        this.f2734b.set(0);
        this.f2751s = false;
        this.f2755w = this.f2754v;
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void mo3008c() {
        AbstractC0679m.m3053b(this);
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: d */
    public void mo3009d() {
        if (this.f2740h == 7) {
            AbstractC1315o.m5662p(this.f2739g);
            if (this.f2751s) {
                this.f2739g.mo9917c((C7889x) AbstractC1315o.m5662p(this.f2745m));
                this.f2751s = false;
            }
            long j8 = this.f2752t;
            if (j8 != -9223372036854775807L) {
                this.f2739g.mo9804f(j8, 1, this.f2747o, 0, null);
                this.f2752t += this.f2744l;
            }
            this.f2747o = 0;
            this.f2741i = 0;
            this.f2743k = 0;
            this.f2742j = 0;
            this.f2740h = 0;
        }
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: e */
    public void mo3010e(long j8, int i8) {
        if (j8 != -9223372036854775807L) {
            if (this.f2740h != 0) {
                this.f2753u = j8;
            } else {
                this.f2752t = j8;
                this.f2753u = -9223372036854775807L;
            }
        }
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: f */
    public void mo3011f(InterfaceC3034u interfaceC3034u, InterfaceC0663M.d dVar) {
        dVar.m2992a();
        this.f2738f = dVar.m2993b();
        this.f2739g = interfaceC3034u.mo9799v(dVar.m2994c(), 1);
    }
}
