package androidx.media3.exoplayer;

import java.io.IOException;
import p010B0.AbstractC0172u;
import p086J4.AbstractC1315o;
import p145Q0.C2093r0;
import p145Q0.C2094s;
import p145Q0.InterfaceC2036D;
import p145Q0.InterfaceC2039G;
import p145Q0.InterfaceC2071g0;
import p172T0.AbstractC2408y;
import p172T0.C2409z;
import p172T0.InterfaceC2402s;
import p181U0.InterfaceC2507b;
import p463y0.AbstractC7856N;

/* JADX INFO: renamed from: androidx.media3.exoplayer.m0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3918m0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2036D f18069a;

    /* JADX INFO: renamed from: b */
    public final Object f18070b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2071g0[] f18071c;

    /* JADX INFO: renamed from: d */
    public final long f18072d;

    /* JADX INFO: renamed from: e */
    public boolean f18073e;

    /* JADX INFO: renamed from: f */
    public boolean f18074f;

    /* JADX INFO: renamed from: g */
    public boolean f18075g;

    /* JADX INFO: renamed from: h */
    public C3920n0 f18076h;

    /* JADX INFO: renamed from: i */
    private final boolean[] f18077i;

    /* JADX INFO: renamed from: j */
    private final boolean[] f18078j;

    /* JADX INFO: renamed from: k */
    private final InterfaceC3854J0[] f18079k;

    /* JADX INFO: renamed from: l */
    private final AbstractC2408y f18080l;

    /* JADX INFO: renamed from: m */
    private final C3841E0 f18081m;

    /* JADX INFO: renamed from: n */
    private C3918m0 f18082n;

    /* JADX INFO: renamed from: o */
    private C2093r0 f18083o;

    /* JADX INFO: renamed from: p */
    private C2409z f18084p;

    /* JADX INFO: renamed from: q */
    private long f18085q;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.m0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface a {
        /* JADX INFO: renamed from: a */
        C3918m0 mo19540a(C3920n0 c3920n0, long j8);
    }

    public C3918m0(InterfaceC3854J0[] interfaceC3854J0Arr, long j8, AbstractC2408y abstractC2408y, InterfaceC2507b interfaceC2507b, C3841E0 c3841e0, C3920n0 c3920n0, C2409z c2409z, long j9, boolean z8) {
        this.f18079k = interfaceC3854J0Arr;
        this.f18085q = j8;
        this.f18080l = abstractC2408y;
        this.f18081m = c3841e0;
        InterfaceC2039G.b bVar = c3920n0.f18088a;
        this.f18070b = bVar.f8606a;
        this.f18076h = c3920n0;
        this.f18072d = j9;
        this.f18083o = C2093r0.f8998d;
        this.f18084p = c2409z;
        this.f18071c = new InterfaceC2071g0[interfaceC3854J0Arr.length];
        this.f18077i = new boolean[interfaceC3854J0Arr.length];
        this.f18078j = new boolean[interfaceC3854J0Arr.length];
        InterfaceC2036D interfaceC2036DM19100h = c3841e0.m19100h(bVar, interfaceC2507b, c3920n0.f18089b);
        this.f18069a = interfaceC2036DM19100h;
        if (z8) {
            interfaceC2036DM19100h.mo9650j();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m19898c(InterfaceC2071g0[] interfaceC2071g0Arr) {
        int i8 = 0;
        while (true) {
            InterfaceC3854J0[] interfaceC3854J0Arr = this.f18079k;
            if (i8 >= interfaceC3854J0Arr.length) {
                return;
            }
            if (interfaceC3854J0Arr[i8].mo19182k() == -2 && this.f18084p.m11314c(i8)) {
                interfaceC2071g0Arr[i8] = new C2094s();
            }
            i8++;
        }
    }

    /* JADX INFO: renamed from: f */
    private void m19899f() {
        if (!m19902t()) {
            return;
        }
        int i8 = 0;
        while (true) {
            C2409z c2409z = this.f18084p;
            if (i8 >= c2409z.f9992a) {
                return;
            }
            boolean zM11314c = c2409z.m11314c(i8);
            InterfaceC2402s interfaceC2402s = this.f18084p.f9994c[i8];
            if (zM11314c && interfaceC2402s != null) {
                interfaceC2402s.mo11133g();
            }
            i8++;
        }
    }

    /* JADX INFO: renamed from: g */
    private void m19900g(InterfaceC2071g0[] interfaceC2071g0Arr) {
        int i8 = 0;
        while (true) {
            InterfaceC3854J0[] interfaceC3854J0Arr = this.f18079k;
            if (i8 >= interfaceC3854J0Arr.length) {
                return;
            }
            if (interfaceC3854J0Arr[i8].mo19182k() == -2) {
                interfaceC2071g0Arr[i8] = null;
            }
            i8++;
        }
    }

    /* JADX INFO: renamed from: h */
    private void m19901h() {
        if (!m19902t()) {
            return;
        }
        int i8 = 0;
        while (true) {
            C2409z c2409z = this.f18084p;
            if (i8 >= c2409z.f9992a) {
                return;
            }
            boolean zM11314c = c2409z.m11314c(i8);
            InterfaceC2402s interfaceC2402s = this.f18084p.f9994c[i8];
            if (zM11314c && interfaceC2402s != null) {
                interfaceC2402s.mo11136n();
            }
            i8++;
        }
    }

    /* JADX INFO: renamed from: t */
    private boolean m19902t() {
        return this.f18082n == null;
    }

    /* JADX INFO: renamed from: y */
    private static void m19903y(C3841E0 c3841e0, InterfaceC2036D interfaceC2036D) {
        try {
            c3841e0.m19107y(interfaceC2036D);
        } catch (RuntimeException e9) {
            AbstractC0172u.m609d("MediaPeriodHolder", "Period release failed.", e9);
        }
    }

    /* JADX INFO: renamed from: A */
    public void m19904A(C3918m0 c3918m0) {
        if (c3918m0 == this.f18082n) {
            return;
        }
        m19899f();
        this.f18082n = c3918m0;
        m19901h();
    }

    /* JADX INFO: renamed from: B */
    public void m19905B(long j8) {
        this.f18085q = j8;
    }

    /* JADX INFO: renamed from: C */
    public void m19906C(int i8) {
        this.f18077i[i8] = true;
    }

    /* JADX INFO: renamed from: D */
    public long m19907D(long j8) {
        return j8 - m19916l();
    }

    /* JADX INFO: renamed from: E */
    public long m19908E(long j8) {
        return j8 + m19916l();
    }

    /* JADX INFO: renamed from: a */
    public long m19909a(C2409z c2409z, long j8, boolean z8) {
        return m19910b(c2409z, j8, z8, new boolean[this.f18079k.length]);
    }

    /* JADX INFO: renamed from: b */
    public long m19910b(C2409z c2409z, long j8, boolean z8, boolean[] zArr) {
        int i8 = 0;
        while (true) {
            boolean z9 = true;
            if (i8 >= c2409z.f9992a) {
                break;
            }
            boolean[] zArr2 = this.f18078j;
            if (z8 || !c2409z.m11313b(this.f18084p, i8)) {
                z9 = false;
            }
            zArr2[i8] = z9;
            i8++;
        }
        m19900g(this.f18071c);
        m19899f();
        this.f18084p = c2409z;
        m19901h();
        long jMo9651k = this.f18069a.mo9651k(c2409z.f9994c, this.f18078j, this.f18071c, zArr, j8);
        m19898c(this.f18071c);
        this.f18075g = false;
        int i9 = 0;
        while (true) {
            InterfaceC2071g0[] interfaceC2071g0Arr = this.f18071c;
            if (i9 >= interfaceC2071g0Arr.length) {
                return jMo9651k;
            }
            if (interfaceC2071g0Arr[i9] != null) {
                AbstractC1315o.m5667u(c2409z.m11314c(i9));
                if (this.f18079k[i9].mo19182k() != -2) {
                    this.f18075g = true;
                }
            } else {
                AbstractC1315o.m5667u(c2409z.f9994c[i9] == null);
            }
            i9++;
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m19911d(C3920n0 c3920n0) {
        if (!C3924p0.m19948g(this.f18076h.f18092e, c3920n0.f18092e)) {
            return false;
        }
        C3920n0 c3920n1 = this.f18076h;
        return c3920n1.f18089b == c3920n0.f18089b && c3920n1.f18088a.equals(c3920n0.f18088a);
    }

    /* JADX INFO: renamed from: e */
    public void m19912e(C3916l0 c3916l0) {
        AbstractC1315o.m5667u(m19902t());
        this.f18069a.mo9643a(c3916l0);
    }

    /* JADX INFO: renamed from: i */
    public long m19913i() {
        if (!this.f18074f) {
            return this.f18076h.f18089b;
        }
        long jMo9646d = this.f18075g ? this.f18069a.mo9646d() : Long.MIN_VALUE;
        return jMo9646d == Long.MIN_VALUE ? this.f18076h.f18092e : jMo9646d;
    }

    /* JADX INFO: renamed from: j */
    public C3918m0 m19914j() {
        return this.f18082n;
    }

    /* JADX INFO: renamed from: k */
    public long m19915k() {
        if (this.f18074f) {
            return this.f18069a.mo9644b();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: l */
    public long m19916l() {
        return this.f18085q;
    }

    /* JADX INFO: renamed from: m */
    public long m19917m() {
        return this.f18076h.f18089b + this.f18085q;
    }

    /* JADX INFO: renamed from: n */
    public C2093r0 m19918n() {
        return this.f18083o;
    }

    /* JADX INFO: renamed from: o */
    public C2409z m19919o() {
        return this.f18084p;
    }

    /* JADX INFO: renamed from: p */
    public void m19920p(float f9, AbstractC7856N abstractC7856N, boolean z8) {
        this.f18074f = true;
        this.f18083o = this.f18069a.mo9656u();
        C2409z c2409zM19928z = m19928z(f9, abstractC7856N, z8);
        C3920n0 c3920n0 = this.f18076h;
        long jMax = c3920n0.f18089b;
        long j8 = c3920n0.f18092e;
        if (j8 != -9223372036854775807L && jMax >= j8) {
            jMax = Math.max(0L, j8 - 1);
        }
        long jM19909a = m19909a(c2409zM19928z, jMax, false);
        long j9 = this.f18085q;
        C3920n0 c3920n1 = this.f18076h;
        this.f18085q = j9 + (c3920n1.f18089b - jM19909a);
        this.f18076h = c3920n1.m19930b(jM19909a, c3920n1.f18090c);
    }

    /* JADX INFO: renamed from: q */
    public boolean m19921q() {
        try {
            if (this.f18074f) {
                for (InterfaceC2071g0 interfaceC2071g0 : this.f18071c) {
                    if (interfaceC2071g0 != null) {
                        interfaceC2071g0.mo9739c();
                    }
                }
            } else {
                this.f18069a.mo9652l();
            }
            return false;
        } catch (IOException unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: r */
    public boolean m19922r() {
        if (this.f18074f) {
            return !this.f18075g || this.f18069a.mo9646d() == Long.MIN_VALUE;
        }
        return false;
    }

    /* JADX INFO: renamed from: s */
    public boolean m19923s() {
        if (this.f18074f) {
            return m19922r() || m19913i() - this.f18076h.f18089b >= this.f18072d;
        }
        return false;
    }

    /* JADX INFO: renamed from: u */
    public boolean m19924u(int i8) {
        return this.f18077i[i8];
    }

    /* JADX INFO: renamed from: v */
    public void m19925v(InterfaceC2036D.a aVar, long j8) {
        this.f18073e = true;
        this.f18069a.mo9654o(aVar, j8);
    }

    /* JADX INFO: renamed from: w */
    public void m19926w(long j8) {
        AbstractC1315o.m5667u(m19902t());
        if (this.f18074f) {
            this.f18069a.mo9647e(m19907D(j8));
        }
    }

    /* JADX INFO: renamed from: x */
    public void m19927x() {
        m19899f();
        m19903y(this.f18081m, this.f18069a);
    }

    /* JADX INFO: renamed from: z */
    public C2409z m19928z(float f9, AbstractC7856N abstractC7856N, boolean z8) {
        C2409z c2409zMo11295l = this.f18080l.mo11295l(this.f18079k, m19918n(), this.f18076h.f18088a, abstractC7856N);
        for (int i8 = 0; i8 < c2409zMo11295l.f9992a; i8++) {
            boolean z9 = true;
            if (c2409zMo11295l.m11314c(i8)) {
                if (c2409zMo11295l.f9994c[i8] == null && this.f18079k[i8].mo19182k() != -2) {
                    z9 = false;
                }
                AbstractC1315o.m5667u(z9);
            } else {
                AbstractC1315o.m5667u(c2409zMo11295l.f9994c[i8] == null);
            }
        }
        for (InterfaceC2402s interfaceC2402s : c2409zMo11295l.f9994c) {
            if (interfaceC2402s != null) {
                interfaceC2402s.mo11139t(f9);
                interfaceC2402s.mo11151m(z8);
            }
        }
        return c2409zMo11295l;
    }
}
