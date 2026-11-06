package p056G1;

import p010B0.AbstractC0144e0;
import p010B0.C0118I;
import p010B0.C0128T;
import p226Z0.C3000O;
import p226Z0.InterfaceC3033t;

/* JADX INFO: renamed from: G1.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0652B {

    /* JADX INFO: renamed from: c */
    private boolean f2560c;

    /* JADX INFO: renamed from: d */
    private boolean f2561d;

    /* JADX INFO: renamed from: e */
    private boolean f2562e;

    /* JADX INFO: renamed from: a */
    private final C0128T f2558a = new C0128T(0);

    /* JADX INFO: renamed from: f */
    private long f2563f = -9223372036854775807L;

    /* JADX INFO: renamed from: g */
    private long f2564g = -9223372036854775807L;

    /* JADX INFO: renamed from: h */
    private long f2565h = -9223372036854775807L;

    /* JADX INFO: renamed from: b */
    private final C0118I f2559b = new C0118I();

    C0652B() {
    }

    /* JADX INFO: renamed from: a */
    private static boolean m2911a(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    /* JADX INFO: renamed from: b */
    private int m2912b(InterfaceC3033t interfaceC3033t) {
        this.f2559b.m174f0(AbstractC0144e0.f474f);
        this.f2560c = true;
        interfaceC3033t.mo13833j();
        return 0;
    }

    /* JADX INFO: renamed from: f */
    private int m2913f(byte[] bArr, int i8) {
        return (bArr[i8 + 3] & 255) | ((bArr[i8] & 255) << 24) | ((bArr[i8 + 1] & 255) << 16) | ((bArr[i8 + 2] & 255) << 8);
    }

    /* JADX INFO: renamed from: h */
    private int m2914h(InterfaceC3033t interfaceC3033t, C3000O c3000o) {
        int iMin = (int) Math.min(20000L, interfaceC3033t.mo13826b());
        long j8 = 0;
        if (interfaceC3033t.getPosition() != j8) {
            c3000o.f12529a = j8;
            return 1;
        }
        this.f2559b.m173e0(iMin);
        interfaceC3033t.mo13833j();
        interfaceC3033t.mo13836p(this.f2559b.m175g(), 0, iMin);
        this.f2563f = m2915i(this.f2559b);
        this.f2561d = true;
        return 0;
    }

    /* JADX INFO: renamed from: i */
    private long m2915i(C0118I c0118i) {
        int iM182l = c0118i.m182l();
        for (int iM177h = c0118i.m177h(); iM177h < iM182l - 3; iM177h++) {
            if (m2913f(c0118i.m175g(), iM177h) == 442) {
                c0118i.m179i0(iM177h + 4);
                long jM2918l = m2918l(c0118i);
                if (jM2918l != -9223372036854775807L) {
                    return jM2918l;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: j */
    private int m2916j(InterfaceC3033t interfaceC3033t, C3000O c3000o) {
        long jMo13826b = interfaceC3033t.mo13826b();
        int iMin = (int) Math.min(20000L, jMo13826b);
        long j8 = jMo13826b - ((long) iMin);
        if (interfaceC3033t.getPosition() != j8) {
            c3000o.f12529a = j8;
            return 1;
        }
        this.f2559b.m173e0(iMin);
        interfaceC3033t.mo13833j();
        interfaceC3033t.mo13836p(this.f2559b.m175g(), 0, iMin);
        this.f2564g = m2917k(this.f2559b);
        this.f2562e = true;
        return 0;
    }

    /* JADX INFO: renamed from: k */
    private long m2917k(C0118I c0118i) {
        int iM177h = c0118i.m177h();
        for (int iM182l = c0118i.m182l() - 4; iM182l >= iM177h; iM182l--) {
            if (m2913f(c0118i.m175g(), iM182l) == 442) {
                c0118i.m179i0(iM182l + 4);
                long jM2918l = m2918l(c0118i);
                if (jM2918l != -9223372036854775807L) {
                    return jM2918l;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: l */
    public static long m2918l(C0118I c0118i) {
        int iM177h = c0118i.m177h();
        if (c0118i.m167b() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        c0118i.m189x(bArr, 0, 9);
        c0118i.m179i0(iM177h);
        if (m2911a(bArr)) {
            return m2919m(bArr);
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: m */
    private static long m2919m(byte[] bArr) {
        byte b9 = bArr[0];
        long j8 = (((((long) b9) & 56) >> 3) << 30) | ((((long) b9) & 3) << 28) | ((((long) bArr[1]) & 255) << 20);
        byte b10 = bArr[2];
        return j8 | (((((long) b10) & 248) >> 3) << 15) | ((((long) b10) & 3) << 13) | ((((long) bArr[3]) & 255) << 5) | ((((long) bArr[4]) & 248) >> 3);
    }

    /* JADX INFO: renamed from: c */
    public long m2920c() {
        return this.f2565h;
    }

    /* JADX INFO: renamed from: d */
    public C0128T m2921d() {
        return this.f2558a;
    }

    /* JADX INFO: renamed from: e */
    public boolean m2922e() {
        return this.f2560c;
    }

    /* JADX INFO: renamed from: g */
    public int m2923g(InterfaceC3033t interfaceC3033t, C3000O c3000o) {
        if (!this.f2562e) {
            return m2916j(interfaceC3033t, c3000o);
        }
        if (this.f2564g == -9223372036854775807L) {
            return m2912b(interfaceC3033t);
        }
        if (!this.f2561d) {
            return m2914h(interfaceC3033t, c3000o);
        }
        long j8 = this.f2563f;
        if (j8 == -9223372036854775807L) {
            return m2912b(interfaceC3033t);
        }
        this.f2565h = this.f2558a.m287c(this.f2564g) - this.f2558a.m286b(j8);
        return m2912b(interfaceC3033t);
    }
}
