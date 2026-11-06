package p056G1;

import p010B0.AbstractC0144e0;
import p010B0.C0118I;
import p010B0.C0128T;
import p226Z0.C3000O;
import p226Z0.InterfaceC3033t;

/* JADX INFO: renamed from: G1.J */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0660J {

    /* JADX INFO: renamed from: a */
    private final int f2601a;

    /* JADX INFO: renamed from: d */
    private boolean f2604d;

    /* JADX INFO: renamed from: e */
    private boolean f2605e;

    /* JADX INFO: renamed from: f */
    private boolean f2606f;

    /* JADX INFO: renamed from: b */
    private final C0128T f2602b = new C0128T(0);

    /* JADX INFO: renamed from: g */
    private long f2607g = -9223372036854775807L;

    /* JADX INFO: renamed from: h */
    private long f2608h = -9223372036854775807L;

    /* JADX INFO: renamed from: i */
    private long f2609i = -9223372036854775807L;

    /* JADX INFO: renamed from: c */
    private final C0118I f2603c = new C0118I();

    C0660J(int i8) {
        this.f2601a = i8;
    }

    /* JADX INFO: renamed from: a */
    private int m2957a(InterfaceC3033t interfaceC3033t) {
        this.f2603c.m174f0(AbstractC0144e0.f474f);
        this.f2604d = true;
        interfaceC3033t.mo13833j();
        return 0;
    }

    /* JADX INFO: renamed from: f */
    private int m2958f(InterfaceC3033t interfaceC3033t, C3000O c3000o, int i8) {
        int iMin = (int) Math.min(this.f2601a, interfaceC3033t.mo13826b());
        long j8 = 0;
        if (interfaceC3033t.getPosition() != j8) {
            c3000o.f12529a = j8;
            return 1;
        }
        this.f2603c.m173e0(iMin);
        interfaceC3033t.mo13833j();
        interfaceC3033t.mo13836p(this.f2603c.m175g(), 0, iMin);
        this.f2607g = m2959g(this.f2603c, i8);
        this.f2605e = true;
        return 0;
    }

    /* JADX INFO: renamed from: g */
    private long m2959g(C0118I c0118i, int i8) {
        int iM182l = c0118i.m182l();
        for (int iM177h = c0118i.m177h(); iM177h < iM182l; iM177h++) {
            if (c0118i.m175g()[iM177h] == 71) {
                long jM2997c = AbstractC0664N.m2997c(c0118i, iM177h, i8);
                if (jM2997c != -9223372036854775807L) {
                    return jM2997c;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: h */
    private int m2960h(InterfaceC3033t interfaceC3033t, C3000O c3000o, int i8) {
        long jMo13826b = interfaceC3033t.mo13826b();
        int iMin = (int) Math.min(this.f2601a, jMo13826b);
        long j8 = jMo13826b - ((long) iMin);
        if (interfaceC3033t.getPosition() != j8) {
            c3000o.f12529a = j8;
            return 1;
        }
        this.f2603c.m173e0(iMin);
        interfaceC3033t.mo13833j();
        interfaceC3033t.mo13836p(this.f2603c.m175g(), 0, iMin);
        this.f2608h = m2961i(this.f2603c, i8);
        this.f2606f = true;
        return 0;
    }

    /* JADX INFO: renamed from: i */
    private long m2961i(C0118I c0118i, int i8) {
        int iM177h = c0118i.m177h();
        int iM182l = c0118i.m182l();
        for (int i9 = iM182l - 188; i9 >= iM177h; i9--) {
            if (AbstractC0664N.m2996b(c0118i.m175g(), iM177h, iM182l, i9)) {
                long jM2997c = AbstractC0664N.m2997c(c0118i, i9, i8);
                if (jM2997c != -9223372036854775807L) {
                    return jM2997c;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: b */
    public long m2962b() {
        return this.f2609i;
    }

    /* JADX INFO: renamed from: c */
    public C0128T m2963c() {
        return this.f2602b;
    }

    /* JADX INFO: renamed from: d */
    public boolean m2964d() {
        return this.f2604d;
    }

    /* JADX INFO: renamed from: e */
    public int m2965e(InterfaceC3033t interfaceC3033t, C3000O c3000o, int i8) {
        if (i8 <= 0) {
            return m2957a(interfaceC3033t);
        }
        if (!this.f2606f) {
            return m2960h(interfaceC3033t, c3000o, i8);
        }
        if (this.f2608h == -9223372036854775807L) {
            return m2957a(interfaceC3033t);
        }
        if (!this.f2605e) {
            return m2958f(interfaceC3033t, c3000o, i8);
        }
        long j8 = this.f2607g;
        if (j8 == -9223372036854775807L) {
            return m2957a(interfaceC3033t);
        }
        this.f2609i = this.f2602b.m287c(this.f2608h) - this.f2602b.m286b(j8);
        return m2957a(interfaceC3033t);
    }
}
