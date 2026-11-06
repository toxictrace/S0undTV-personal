package p056G1;

import java.util.Arrays;
import java.util.Collections;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p010B0.C0115F;
import p010B0.C0118I;
import p086J4.AbstractC1315o;
import p226Z0.AbstractC3011a;
import p226Z0.C3029p;
import p226Z0.InterfaceC3010Z;
import p226Z0.InterfaceC3034u;
import p463y0.C7889x;

/* JADX INFO: renamed from: G1.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0675i implements InterfaceC0680n {

    /* JADX INFO: renamed from: x */
    private static final byte[] f2707x = {73, 68, 51};

    /* JADX INFO: renamed from: a */
    private final boolean f2708a;

    /* JADX INFO: renamed from: b */
    private final C0115F f2709b;

    /* JADX INFO: renamed from: c */
    private final C0118I f2710c;

    /* JADX INFO: renamed from: d */
    private final String f2711d;

    /* JADX INFO: renamed from: e */
    private final int f2712e;

    /* JADX INFO: renamed from: f */
    private final String f2713f;

    /* JADX INFO: renamed from: g */
    private String f2714g;

    /* JADX INFO: renamed from: h */
    private InterfaceC3010Z f2715h;

    /* JADX INFO: renamed from: i */
    private InterfaceC3010Z f2716i;

    /* JADX INFO: renamed from: j */
    private int f2717j;

    /* JADX INFO: renamed from: k */
    private int f2718k;

    /* JADX INFO: renamed from: l */
    private int f2719l;

    /* JADX INFO: renamed from: m */
    private boolean f2720m;

    /* JADX INFO: renamed from: n */
    private boolean f2721n;

    /* JADX INFO: renamed from: o */
    private int f2722o;

    /* JADX INFO: renamed from: p */
    private int f2723p;

    /* JADX INFO: renamed from: q */
    private int f2724q;

    /* JADX INFO: renamed from: r */
    private boolean f2725r;

    /* JADX INFO: renamed from: s */
    private long f2726s;

    /* JADX INFO: renamed from: t */
    private int f2727t;

    /* JADX INFO: renamed from: u */
    private long f2728u;

    /* JADX INFO: renamed from: v */
    private InterfaceC3010Z f2729v;

    /* JADX INFO: renamed from: w */
    private long f2730w;

    public C0675i(boolean z8, String str) {
        this(z8, null, 0, str);
    }

    /* JADX INFO: renamed from: g */
    private void m3022g() {
        AbstractC1315o.m5662p(this.f2715h);
        AbstractC0144e0.m396i(this.f2729v);
        AbstractC0144e0.m396i(this.f2716i);
    }

    /* JADX INFO: renamed from: h */
    private void m3023h(C0118I c0118i) {
        if (c0118i.m167b() == 0) {
            return;
        }
        this.f2709b.f381a[0] = c0118i.m175g()[c0118i.m177h()];
        this.f2709b.m123p(2);
        int iM115h = this.f2709b.m115h(4);
        int i8 = this.f2723p;
        if (i8 != -1 && iM115h != i8) {
            m3032r();
            return;
        }
        if (!this.f2721n) {
            this.f2721n = true;
            this.f2722o = this.f2724q;
            this.f2723p = iM115h;
        }
        m3035u();
    }

    /* JADX INFO: renamed from: i */
    private boolean m3024i(C0118I c0118i, int i8) {
        c0118i.m179i0(i8 + 1);
        if (!m3038x(c0118i, this.f2709b.f381a, 1)) {
            return false;
        }
        this.f2709b.m123p(4);
        int iM115h = this.f2709b.m115h(1);
        int i9 = this.f2722o;
        if (i9 != -1 && iM115h != i9) {
            return false;
        }
        if (this.f2723p != -1) {
            if (!m3038x(c0118i, this.f2709b.f381a, 1)) {
                return true;
            }
            this.f2709b.m123p(2);
            if (this.f2709b.m115h(4) != this.f2723p) {
                return false;
            }
            c0118i.m179i0(i8 + 2);
        }
        if (!m3038x(c0118i, this.f2709b.f381a, 4)) {
            return true;
        }
        this.f2709b.m123p(14);
        int iM115h2 = this.f2709b.m115h(13);
        if (iM115h2 < 7) {
            return false;
        }
        byte[] bArrM175g = c0118i.m175g();
        int iM182l = c0118i.m182l();
        int i10 = i8 + iM115h2;
        if (i10 >= iM182l) {
            return true;
        }
        byte b9 = bArrM175g[i10];
        if (b9 == -1) {
            int i11 = i10 + 1;
            if (i11 == iM182l) {
                return true;
            }
            return m3027m((byte) -1, bArrM175g[i11]) && ((bArrM175g[i11] & 8) >> 3) == iM115h;
        }
        if (b9 != 73) {
            return false;
        }
        int i12 = i10 + 1;
        if (i12 == iM182l) {
            return true;
        }
        if (bArrM175g[i12] != 68) {
            return false;
        }
        int i13 = i10 + 2;
        return i13 == iM182l || bArrM175g[i13] == 51;
    }

    /* JADX INFO: renamed from: j */
    private boolean m3025j(C0118I c0118i, byte[] bArr, int i8) {
        int iMin = Math.min(c0118i.m167b(), i8 - this.f2718k);
        c0118i.m189x(bArr, this.f2718k, iMin);
        int i9 = this.f2718k + iMin;
        this.f2718k = i9;
        return i9 == i8;
    }

    /* JADX INFO: renamed from: k */
    private void m3026k(C0118I c0118i) {
        byte[] bArrM175g = c0118i.m175g();
        int iM177h = c0118i.m177h();
        int iM182l = c0118i.m182l();
        while (iM177h < iM182l) {
            int i8 = iM177h + 1;
            byte b9 = bArrM175g[iM177h];
            int i9 = b9 & 255;
            if (this.f2719l == 512 && m3027m((byte) -1, (byte) i9) && (this.f2721n || m3024i(c0118i, iM177h - 1))) {
                this.f2724q = (b9 & 8) >> 3;
                this.f2720m = (b9 & 1) == 0;
                if (this.f2721n) {
                    m3035u();
                } else {
                    m3033s();
                }
                c0118i.m179i0(i8);
                return;
            }
            int i10 = this.f2719l;
            int i11 = i9 | i10;
            if (i11 == 329) {
                this.f2719l = 768;
            } else if (i11 == 511) {
                this.f2719l = 512;
            } else if (i11 == 836) {
                this.f2719l = 1024;
            } else if (i11 == 1075) {
                m3036v();
                c0118i.m179i0(i8);
                return;
            } else if (i10 != 256) {
                this.f2719l = 256;
            }
            iM177h = i8;
        }
        c0118i.m179i0(iM177h);
    }

    /* JADX INFO: renamed from: m */
    private boolean m3027m(byte b9, byte b10) {
        return m3028n(((b9 & 255) << 8) | (b10 & 255));
    }

    /* JADX INFO: renamed from: n */
    public static boolean m3028n(int i8) {
        return (i8 & 65526) == 65520;
    }

    /* JADX INFO: renamed from: o */
    private void m3029o() {
        this.f2709b.m123p(0);
        if (this.f2725r) {
            this.f2709b.m125r(10);
        } else {
            int i8 = 2;
            int iM115h = this.f2709b.m115h(2) + 1;
            if (iM115h != 2) {
                AbstractC0172u.m613h("AdtsReader", "Detected audio object type: " + iM115h + ", but assuming AAC LC.");
            } else {
                i8 = iM115h;
            }
            this.f2709b.m125r(5);
            byte[] bArrM13872a = AbstractC3011a.m13872a(i8, this.f2723p, this.f2709b.m115h(3));
            AbstractC3011a.b bVarM13876e = AbstractC3011a.m13876e(bArrM13872a);
            C7889x c7889xM37104U = new C7889x.b().m37125p0(this.f2714g).m37112c0(this.f2713f).m37095G0("audio/mp4a-latm").m37110a0(bVarM13876e.f12559c).m37108Y(bVarM13876e.f12558b).m37096H0(bVarM13876e.f12557a).m37126q0(Collections.singletonList(bArrM13872a)).m37129t0(this.f2711d).m37093E0(this.f2712e).m37104U();
            this.f2726s = 1024000000 / ((long) c7889xM37104U.f34867M);
            this.f2715h.mo9917c(c7889xM37104U);
            this.f2725r = true;
        }
        this.f2709b.m125r(4);
        int iM115h2 = this.f2709b.m115h(13);
        int i9 = iM115h2 - 7;
        if (this.f2720m) {
            i9 = iM115h2 - 9;
        }
        m3037w(this.f2715h, this.f2726s, 0, i9);
    }

    /* JADX INFO: renamed from: p */
    private void m3030p() {
        this.f2716i.mo9803e(this.f2710c, 10);
        this.f2710c.m179i0(6);
        m3037w(this.f2716i, 0L, 10, this.f2710c.m158S() + 10);
    }

    /* JADX INFO: renamed from: q */
    private void m3031q(C0118I c0118i) {
        int iMin = Math.min(c0118i.m167b(), this.f2727t - this.f2718k);
        this.f2729v.mo9803e(c0118i, iMin);
        int i8 = this.f2718k + iMin;
        this.f2718k = i8;
        if (i8 == this.f2727t) {
            AbstractC1315o.m5667u(this.f2728u != -9223372036854775807L);
            this.f2729v.mo9804f(this.f2728u, 1, this.f2727t, 0, null);
            this.f2728u += this.f2730w;
            m3034t();
        }
    }

    /* JADX INFO: renamed from: r */
    private void m3032r() {
        this.f2721n = false;
        m3034t();
    }

    /* JADX INFO: renamed from: s */
    private void m3033s() {
        this.f2717j = 1;
        this.f2718k = 0;
    }

    /* JADX INFO: renamed from: t */
    private void m3034t() {
        this.f2717j = 0;
        this.f2718k = 0;
        this.f2719l = 256;
    }

    /* JADX INFO: renamed from: u */
    private void m3035u() {
        this.f2717j = 3;
        this.f2718k = 0;
    }

    /* JADX INFO: renamed from: v */
    private void m3036v() {
        this.f2717j = 2;
        this.f2718k = f2707x.length;
        this.f2727t = 0;
        this.f2710c.m179i0(0);
    }

    /* JADX INFO: renamed from: w */
    private void m3037w(InterfaceC3010Z interfaceC3010Z, long j8, int i8, int i9) {
        this.f2717j = 4;
        this.f2718k = i8;
        this.f2729v = interfaceC3010Z;
        this.f2730w = j8;
        this.f2727t = i9;
    }

    /* JADX INFO: renamed from: x */
    private boolean m3038x(C0118I c0118i, byte[] bArr, int i8) {
        if (c0118i.m167b() < i8) {
            return false;
        }
        c0118i.m189x(bArr, 0, i8);
        return true;
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: a */
    public void mo3006a(C0118I c0118i) {
        m3022g();
        while (c0118i.m167b() > 0) {
            int i8 = this.f2717j;
            if (i8 == 0) {
                m3026k(c0118i);
            } else if (i8 == 1) {
                m3023h(c0118i);
            } else if (i8 != 2) {
                if (i8 == 3) {
                    if (m3025j(c0118i, this.f2709b.f381a, this.f2720m ? 7 : 5)) {
                        m3029o();
                    }
                } else {
                    if (i8 != 4) {
                        throw new IllegalStateException();
                    }
                    m3031q(c0118i);
                }
            } else if (m3025j(c0118i, this.f2710c.m175g(), 10)) {
                m3030p();
            }
        }
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: b */
    public void mo3007b() {
        this.f2728u = -9223372036854775807L;
        m3032r();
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
        this.f2728u = j8;
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: f */
    public void mo3011f(InterfaceC3034u interfaceC3034u, InterfaceC0663M.d dVar) {
        dVar.m2992a();
        this.f2714g = dVar.m2993b();
        InterfaceC3010Z interfaceC3010ZMo9799v = interfaceC3034u.mo9799v(dVar.m2994c(), 1);
        this.f2715h = interfaceC3010ZMo9799v;
        this.f2729v = interfaceC3010ZMo9799v;
        if (!this.f2708a) {
            this.f2716i = new C3029p();
            return;
        }
        dVar.m2992a();
        InterfaceC3010Z interfaceC3010ZMo9799v2 = interfaceC3034u.mo9799v(dVar.m2994c(), 5);
        this.f2716i = interfaceC3010ZMo9799v2;
        interfaceC3010ZMo9799v2.mo9917c(new C7889x.b().m37125p0(dVar.m2993b()).m37112c0(this.f2713f).m37095G0("application/id3").m37104U());
    }

    /* JADX INFO: renamed from: l */
    public long m3039l() {
        return this.f2726s;
    }

    public C0675i(boolean z8, String str, int i8, String str2) {
        this.f2709b = new C0115F(new byte[7]);
        this.f2710c = new C0118I(Arrays.copyOf(f2707x, 10));
        this.f2722o = -1;
        this.f2723p = -1;
        this.f2726s = -9223372036854775807L;
        this.f2728u = -9223372036854775807L;
        this.f2708a = z8;
        this.f2711d = str;
        this.f2712e = i8;
        this.f2713f = str2;
        m3034t();
    }
}
