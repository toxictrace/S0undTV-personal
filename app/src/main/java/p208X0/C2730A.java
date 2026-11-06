package p208X0;

import android.content.Context;
import android.view.Surface;
import p010B0.AbstractC0144e0;
import p010B0.InterfaceC0149h;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: X0.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2730A {

    /* JADX INFO: renamed from: b */
    private final b f11423b;

    /* JADX INFO: renamed from: c */
    private final C2732C f11424c;

    /* JADX INFO: renamed from: d */
    private final long f11425d;

    /* JADX INFO: renamed from: e */
    private boolean f11426e;

    /* JADX INFO: renamed from: h */
    private long f11429h;

    /* JADX INFO: renamed from: j */
    private boolean f11431j;

    /* JADX INFO: renamed from: m */
    private boolean f11434m;

    /* JADX INFO: renamed from: n */
    private boolean f11435n;

    /* JADX INFO: renamed from: o */
    private boolean f11436o;

    /* JADX INFO: renamed from: f */
    private int f11427f = 0;

    /* JADX INFO: renamed from: g */
    private long f11428g = -9223372036854775807L;

    /* JADX INFO: renamed from: i */
    private long f11430i = -9223372036854775807L;

    /* JADX INFO: renamed from: k */
    private float f11432k = 1.0f;

    /* JADX INFO: renamed from: l */
    private InterfaceC0149h f11433l = InterfaceC0149h.f495a;

    /* JADX INFO: renamed from: p */
    private boolean f11437p = true;

    /* JADX INFO: renamed from: a */
    private long f11422a = 50000;

    /* JADX INFO: renamed from: X0.A$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {

        /* JADX INFO: renamed from: a */
        private long f11438a = -9223372036854775807L;

        /* JADX INFO: renamed from: b */
        private long f11439b = -9223372036854775807L;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public void m12839h() {
            this.f11438a = -9223372036854775807L;
            this.f11439b = -9223372036854775807L;
        }

        /* JADX INFO: renamed from: f */
        public long m12840f() {
            return this.f11438a;
        }

        /* JADX INFO: renamed from: g */
        public long m12841g() {
            return this.f11439b;
        }
    }

    /* JADX INFO: renamed from: X0.A$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: E */
        boolean mo12842E(long j8, long j9);

        /* JADX INFO: renamed from: l */
        boolean mo12843l(long j8, long j9, long j10, boolean z8, boolean z9);

        /* JADX INFO: renamed from: x */
        boolean mo12844x(long j8, long j9, boolean z8);
    }

    public C2730A(Context context, b bVar, long j8) {
        this.f11423b = bVar;
        this.f11425d = j8;
        this.f11424c = new C2732C(context);
    }

    /* JADX INFO: renamed from: b */
    private long m12815b(long j8, long j9, long j10) {
        long j11 = (long) ((j10 - j8) / ((double) this.f11432k));
        return this.f11426e ? j11 - (AbstractC0144e0.m365W0(this.f11433l.mo245c()) - j9) : j11;
    }

    /* JADX INFO: renamed from: g */
    private void m12816g(int i8) {
        this.f11427f = Math.min(this.f11427f, i8);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0045 A[RETURN] */
    /* JADX INFO: renamed from: s */
    private boolean m12817s(long j8, long j9, long j10) {
        if (this.f11430i != -9223372036854775807L && !this.f11431j) {
            return false;
        }
        int i8 = this.f11427f;
        if (i8 == 0) {
            return this.f11426e;
        }
        if (i8 == 1) {
            return true;
        }
        if (i8 == 2) {
            return j8 >= j10;
        }
        if (i8 != 3) {
            throw new IllegalStateException();
        }
        long jM365W0 = AbstractC0144e0.m365W0(this.f11433l.mo245c()) - this.f11429h;
        if (this.f11426e) {
            if (!this.f11436o) {
                long j11 = this.f11428g;
                if (j11 != -9223372036854775807L && j11 != j8) {
                    if (this.f11423b.mo12842E(j9, jM365W0)) {
                        return true;
                    }
                }
            } else if (this.f11423b.mo12842E(j9, jM365W0)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m12818a() {
        if (this.f11427f == 0) {
            this.f11427f = 1;
        }
    }

    /* JADX INFO: renamed from: c */
    public int m12819c(long j8, long j9, long j10, long j11, boolean z8, boolean z9, long j12, long j13, a aVar) {
        aVar.m12839h();
        if (this.f11426e && this.f11428g == -9223372036854775807L) {
            this.f11428g = j9;
        }
        aVar.f11438a = m12815b(j9, j10, j8);
        if (z8 && !z9) {
            return 3;
        }
        if (!this.f11434m && this.f11437p) {
            if (this.f11423b.mo12843l(aVar.f11438a, j9, j10, z9, true)) {
                return 4;
            }
            if (this.f11426e && aVar.f11438a < 30000) {
                return 3;
            }
            this.f11435n = true;
            return 5;
        }
        if (!this.f11437p) {
            this.f11435n = true;
        }
        if (m12817s(j9, aVar.f11438a, j11)) {
            return 0;
        }
        if (!this.f11426e || j9 == this.f11428g) {
            return 5;
        }
        long jMo244b = this.f11433l.mo244b();
        aVar.f11439b = this.f11424c.m12856a((aVar.f11438a * 1000) + jMo244b, j8, j12, j13);
        aVar.f11438a = (aVar.f11439b - jMo244b) / 1000;
        boolean z10 = (this.f11430i == -9223372036854775807L || this.f11431j) ? false : true;
        if (this.f11423b.mo12843l(aVar.f11438a, j9, j10, z9, z10)) {
            return 4;
        }
        if (this.f11423b.mo12844x(aVar.f11438a, j10, z9)) {
            return z10 ? 3 : 2;
        }
        return aVar.f11438a > this.f11422a ? 5 : 1;
    }

    /* JADX INFO: renamed from: d */
    public boolean m12820d() {
        return this.f11430i != -9223372036854775807L;
    }

    /* JADX INFO: renamed from: e */
    public boolean m12821e(boolean z8) {
        if (z8 && (this.f11427f == 3 || (this.f11435n && (!this.f11434m || !this.f11437p)))) {
            this.f11430i = -9223372036854775807L;
            return true;
        }
        if (this.f11430i == -9223372036854775807L) {
            return false;
        }
        if (this.f11433l.mo245c() < this.f11430i) {
            return true;
        }
        this.f11430i = -9223372036854775807L;
        return false;
    }

    /* JADX INFO: renamed from: f */
    public void m12822f(boolean z8) {
        this.f11431j = z8;
        this.f11430i = this.f11425d > 0 ? this.f11433l.mo245c() + this.f11425d : -9223372036854775807L;
    }

    /* JADX INFO: renamed from: h */
    public boolean m12823h() {
        boolean z8 = this.f11427f != 3;
        this.f11427f = 3;
        this.f11429h = AbstractC0144e0.m365W0(this.f11433l.mo245c());
        return z8;
    }

    /* JADX INFO: renamed from: i */
    public void m12824i() {
        this.f11426e = true;
        this.f11429h = AbstractC0144e0.m365W0(this.f11433l.mo245c());
        this.f11424c.m12859g();
    }

    /* JADX INFO: renamed from: j */
    public void m12825j() {
        this.f11426e = false;
        this.f11430i = -9223372036854775807L;
        this.f11424c.m12860h();
    }

    /* JADX INFO: renamed from: k */
    public void m12826k(int i8) {
        if (i8 == 0) {
            this.f11427f = 1;
        } else if (i8 == 1) {
            this.f11427f = 0;
        } else {
            if (i8 != 2) {
                throw new IllegalStateException();
            }
            m12816g(2);
        }
        this.f11424c.m12858f();
    }

    /* JADX INFO: renamed from: l */
    public void m12827l() {
        this.f11424c.m12858f();
        this.f11428g = -9223372036854775807L;
        m12816g(1);
        this.f11430i = -9223372036854775807L;
        this.f11435n = false;
    }

    /* JADX INFO: renamed from: m */
    public void m12828m(int i8) {
        this.f11424c.m12862k(i8);
    }

    /* JADX INFO: renamed from: n */
    public void m12829n(InterfaceC0149h interfaceC0149h) {
        this.f11433l = interfaceC0149h;
    }

    /* JADX INFO: renamed from: o */
    public void m12830o(long j8) {
        this.f11422a = j8;
    }

    /* JADX INFO: renamed from: p */
    public void m12831p(Surface surface) {
        this.f11434m = surface != null;
        this.f11435n = false;
        this.f11424c.m12861i(surface);
        m12816g(1);
    }

    /* JADX INFO: renamed from: q */
    public void m12832q(float f9) {
        AbstractC1315o.m5650d(f9 > 0.0f);
        if (f9 == this.f11432k) {
            return;
        }
        this.f11432k = f9;
        this.f11424c.m12857e(f9);
    }

    /* JADX INFO: renamed from: r */
    public void m12833r(float f9) {
        this.f11424c.m12863l(f9);
    }
}
