package p208X0;

import p010B0.C0127S;
import p010B0.C0174w;
import p010B0.InterfaceC0149h;
import p086J4.AbstractC1315o;
import p463y0.C7864W;

/* JADX INFO: renamed from: X0.K */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2740K {

    /* JADX INFO: renamed from: a */
    private final a f11467a;

    /* JADX INFO: renamed from: b */
    private final C2730A f11468b;

    /* JADX INFO: renamed from: g */
    private final C2731B f11473g;

    /* JADX INFO: renamed from: h */
    private final C2765k f11474h;

    /* JADX INFO: renamed from: m */
    private long f11479m;

    /* JADX INFO: renamed from: c */
    private final C2730A.a f11469c = new C2730A.a();

    /* JADX INFO: renamed from: d */
    private final C0127S f11470d = new C0127S();

    /* JADX INFO: renamed from: e */
    private final C0127S f11471e = new C0127S();

    /* JADX INFO: renamed from: f */
    private final C0174w f11472f = new C0174w();

    /* JADX INFO: renamed from: i */
    private long f11475i = -9223372036854775807L;

    /* JADX INFO: renamed from: l */
    private C7864W f11478l = C7864W.f34683e;

    /* JADX INFO: renamed from: j */
    private long f11476j = -9223372036854775807L;

    /* JADX INFO: renamed from: k */
    private long f11477k = -9223372036854775807L;

    /* JADX INFO: renamed from: X0.K$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface a {
        /* JADX INFO: renamed from: a */
        void mo12889a(C7864W c7864w);

        /* JADX INFO: renamed from: b */
        void mo12890b();

        /* JADX INFO: renamed from: c */
        void mo12891c(long j8, long j9, boolean z8);
    }

    public C2740K(a aVar, C2730A c2730a, C2731B c2731b, C2765k c2765k) {
        this.f11467a = aVar;
        this.f11468b = c2730a;
        this.f11473g = c2731b;
        this.f11474h = c2765k;
    }

    /* JADX INFO: renamed from: a */
    private void m12877a() {
        this.f11472f.m628f();
        this.f11467a.mo12890b();
    }

    /* JADX INFO: renamed from: c */
    private static Object m12878c(C0127S c0127s) {
        AbstractC1315o.m5650d(c0127s.m281l() > 0);
        while (c0127s.m281l() > 1) {
            c0127s.m279i();
        }
        return AbstractC1315o.m5662p(c0127s.m279i());
    }

    /* JADX INFO: renamed from: e */
    private boolean m12879e(long j8) {
        Long l8 = (Long) this.f11471e.m280j(j8);
        if (l8 == null || l8.longValue() == this.f11479m) {
            return false;
        }
        this.f11479m = l8.longValue();
        return true;
    }

    /* JADX INFO: renamed from: f */
    private boolean m12880f(long j8) {
        C7864W c7864w = (C7864W) this.f11470d.m280j(j8);
        if (c7864w == null || c7864w.equals(C7864W.f34683e) || c7864w.equals(this.f11478l)) {
            return false;
        }
        this.f11478l = c7864w;
        return true;
    }

    /* JADX INFO: renamed from: k */
    private void m12881k(boolean z8) {
        long jM628f = this.f11472f.m628f();
        if (m12880f(jM628f)) {
            this.f11467a.mo12889a(this.f11478l);
        }
        this.f11467a.mo12891c(z8 ? InterfaceC0149h.f495a.mo244b() : this.f11469c.m12841g(), jM628f, this.f11468b.m12823h());
    }

    /* JADX INFO: renamed from: b */
    public void m12882b() {
        this.f11472f.m625b();
        this.f11475i = -9223372036854775807L;
        this.f11476j = -9223372036854775807L;
        this.f11477k = -9223372036854775807L;
        if (this.f11471e.m281l() > 0) {
            this.f11479m = ((Long) m12878c(this.f11471e)).longValue();
        }
        if (this.f11470d.m281l() > 0) {
            this.f11470d.m276a(0L, (C7864W) m12878c(this.f11470d));
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m12883d() {
        long j8 = this.f11477k;
        return j8 != -9223372036854775807L && this.f11476j == j8;
    }

    /* JADX INFO: renamed from: g */
    public void m12884g(long j8) {
        this.f11472f.m624a(j8);
        this.f11475i = j8;
        this.f11477k = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: h */
    public void m12885h(int i8, long j8) {
        if (this.f11472f.m627e()) {
            this.f11468b.m12826k(i8);
            this.f11479m = j8;
        } else {
            C0127S c0127s = this.f11471e;
            long j9 = this.f11475i;
            c0127s.m276a(j9 == -9223372036854775807L ? -4611686018427387904L : j9 + 1, Long.valueOf(j8));
        }
    }

    /* JADX INFO: renamed from: i */
    public void m12886i(int i8, int i9) {
        C0127S c0127s = this.f11470d;
        long j8 = this.f11475i;
        c0127s.m276a(j8 == -9223372036854775807L ? 0L : j8 + 1, new C7864W(i8, i9));
    }

    /* JADX INFO: renamed from: j */
    public void m12887j(long j8, long j9) {
        while (!this.f11472f.m627e()) {
            long jM626d = this.f11472f.m626d();
            if (m12879e(jM626d)) {
                this.f11468b.m12826k(2);
            }
            this.f11474h.m12987d(1000 * jM626d);
            int iM12819c = this.f11468b.m12819c(jM626d, j8, j9, this.f11479m, false, false, this.f11474h.m12984a(), this.f11474h.m12985b(), this.f11469c);
            if (iM12819c != 5 && iM12819c != 4) {
                this.f11473g.m12847b(jM626d, this.f11469c.m12840f());
            }
            if (iM12819c == 0 || iM12819c == 1) {
                this.f11476j = jM626d;
                m12881k(iM12819c == 0);
            } else if (iM12819c == 2 || iM12819c == 3) {
                this.f11476j = jM626d;
                m12877a();
            } else {
                if (iM12819c != 4) {
                    if (iM12819c != 5) {
                        throw new IllegalStateException(String.valueOf(iM12819c));
                    }
                    return;
                }
                this.f11476j = jM626d;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public void m12888l() {
        if (this.f11475i == -9223372036854775807L) {
            this.f11475i = Long.MIN_VALUE;
            this.f11476j = Long.MIN_VALUE;
        }
        this.f11477k = this.f11475i;
    }
}
