package p056G1;

import p010B0.C0115F;
import p010B0.C0118I;
import p086J4.AbstractC1315o;
import p226Z0.AbstractC3015c;
import p226Z0.InterfaceC3010Z;
import p226Z0.InterfaceC3034u;
import p463y0.C7889x;

/* JADX INFO: renamed from: G1.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0672f implements InterfaceC0680n {

    /* JADX INFO: renamed from: a */
    private final C0115F f2679a;

    /* JADX INFO: renamed from: b */
    private final C0118I f2680b;

    /* JADX INFO: renamed from: c */
    private final String f2681c;

    /* JADX INFO: renamed from: d */
    private final int f2682d;

    /* JADX INFO: renamed from: e */
    private final String f2683e;

    /* JADX INFO: renamed from: f */
    private String f2684f;

    /* JADX INFO: renamed from: g */
    private InterfaceC3010Z f2685g;

    /* JADX INFO: renamed from: h */
    private int f2686h;

    /* JADX INFO: renamed from: i */
    private int f2687i;

    /* JADX INFO: renamed from: j */
    private boolean f2688j;

    /* JADX INFO: renamed from: k */
    private boolean f2689k;

    /* JADX INFO: renamed from: l */
    private long f2690l;

    /* JADX INFO: renamed from: m */
    private C7889x f2691m;

    /* JADX INFO: renamed from: n */
    private int f2692n;

    /* JADX INFO: renamed from: o */
    private long f2693o;

    public C0672f(String str) {
        this(null, 0, str);
    }

    /* JADX INFO: renamed from: g */
    private boolean m3013g(C0118I c0118i, byte[] bArr, int i8) {
        int iMin = Math.min(c0118i.m167b(), i8 - this.f2687i);
        c0118i.m189x(bArr, this.f2687i, iMin);
        int i9 = this.f2687i + iMin;
        this.f2687i = i9;
        return i9 == i8;
    }

    /* JADX INFO: renamed from: h */
    private void m3014h() {
        this.f2679a.m123p(0);
        AbstractC3015c.c cVarM13901g = AbstractC3015c.m13901g(this.f2679a);
        C7889x c7889x = this.f2691m;
        if (c7889x == null || cVarM13901g.f12595c != c7889x.f34865K || cVarM13901g.f12594b != c7889x.f34867M || !"audio/ac4".equals(c7889x.f34893q)) {
            C7889x c7889xM37104U = new C7889x.b().m37125p0(this.f2684f).m37112c0(this.f2683e).m37095G0("audio/ac4").m37108Y(cVarM13901g.f12595c).m37096H0(cVarM13901g.f12594b).m37129t0(this.f2681c).m37093E0(this.f2682d).m37104U();
            this.f2691m = c7889xM37104U;
            this.f2685g.mo9917c(c7889xM37104U);
        }
        this.f2692n = cVarM13901g.f12596d;
        this.f2690l = (((long) cVarM13901g.f12597e) * 1000000) / ((long) this.f2691m.f34867M);
    }

    /* JADX INFO: renamed from: i */
    private boolean m3015i(C0118I c0118i) {
        while (true) {
            if (c0118i.m167b() <= 0) {
                return false;
            }
            if (this.f2688j) {
                int iM159T = c0118i.m159T();
                this.f2688j = iM159T == 172;
                if (iM159T == 64 || iM159T == 65) {
                    this.f2689k = iM159T == 65;
                    return true;
                }
            } else {
                this.f2688j = c0118i.m159T() == 172;
            }
        }
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: a */
    public void mo3006a(C0118I c0118i) {
        AbstractC1315o.m5662p(this.f2685g);
        while (c0118i.m167b() > 0) {
            int i8 = this.f2686h;
            if (i8 != 0) {
                if (i8 != 1) {
                    if (i8 == 2) {
                        int iMin = Math.min(c0118i.m167b(), this.f2692n - this.f2687i);
                        this.f2685g.mo9803e(c0118i, iMin);
                        int i9 = this.f2687i + iMin;
                        this.f2687i = i9;
                        if (i9 == this.f2692n) {
                            AbstractC1315o.m5667u(this.f2693o != -9223372036854775807L);
                            this.f2685g.mo9804f(this.f2693o, 1, this.f2692n, 0, null);
                            this.f2693o += this.f2690l;
                            this.f2686h = 0;
                        }
                    }
                } else if (m3013g(c0118i, this.f2680b.m175g(), 16)) {
                    m3014h();
                    this.f2680b.m179i0(0);
                    this.f2685g.mo9803e(this.f2680b, 16);
                    this.f2686h = 2;
                }
            } else if (m3015i(c0118i)) {
                this.f2686h = 1;
                this.f2680b.m175g()[0] = -84;
                this.f2680b.m175g()[1] = (byte) (this.f2689k ? 65 : 64);
                this.f2687i = 2;
            }
        }
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: b */
    public void mo3007b() {
        this.f2686h = 0;
        this.f2687i = 0;
        this.f2688j = false;
        this.f2689k = false;
        this.f2693o = -9223372036854775807L;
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
        this.f2693o = j8;
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: f */
    public void mo3011f(InterfaceC3034u interfaceC3034u, InterfaceC0663M.d dVar) {
        dVar.m2992a();
        this.f2684f = dVar.m2993b();
        this.f2685g = interfaceC3034u.mo9799v(dVar.m2994c(), 1);
    }

    public C0672f(String str, int i8, String str2) {
        C0115F c0115f = new C0115F(new byte[16]);
        this.f2679a = c0115f;
        this.f2680b = new C0118I(c0115f.f381a);
        this.f2686h = 0;
        this.f2687i = 0;
        this.f2688j = false;
        this.f2689k = false;
        this.f2693o = -9223372036854775807L;
        this.f2681c = str;
        this.f2682d = i8;
        this.f2683e = str2;
    }
}
