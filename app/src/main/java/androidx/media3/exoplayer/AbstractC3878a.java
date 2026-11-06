package androidx.media3.exoplayer;

import java.util.Objects;
import p010B0.InterfaceC0149h;
import p046F0.C0459i;
import p055G0.AbstractC0618S;
import p055G0.AbstractC0619T;
import p055G0.C0613M;
import p055G0.C0620U;
import p055G0.InterfaceC0616P;
import p064H0.C0767G1;
import p086J4.AbstractC1315o;
import p145Q0.InterfaceC2039G;
import p145Q0.InterfaceC2071g0;
import p463y0.AbstractC7856N;
import p463y0.C7889x;

/* JADX INFO: renamed from: androidx.media3.exoplayer.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3878a implements InterfaceC3852I0, InterfaceC3854J0 {

    /* JADX INFO: renamed from: A */
    private boolean f17638A;

    /* JADX INFO: renamed from: B */
    private boolean f17639B;

    /* JADX INFO: renamed from: D */
    private InterfaceC2039G.b f17641D;

    /* JADX INFO: renamed from: F */
    private InterfaceC3854J0.a f17643F;

    /* JADX INFO: renamed from: o */
    private final int f17645o;

    /* JADX INFO: renamed from: q */
    private C0620U f17647q;

    /* JADX INFO: renamed from: r */
    private int f17648r;

    /* JADX INFO: renamed from: s */
    private C0767G1 f17649s;

    /* JADX INFO: renamed from: t */
    private InterfaceC0149h f17650t;

    /* JADX INFO: renamed from: u */
    private int f17651u;

    /* JADX INFO: renamed from: v */
    private InterfaceC2071g0 f17652v;

    /* JADX INFO: renamed from: w */
    private C7889x[] f17653w;

    /* JADX INFO: renamed from: x */
    private long f17654x;

    /* JADX INFO: renamed from: y */
    private long f17655y;

    /* JADX INFO: renamed from: n */
    private final Object f17644n = new Object();

    /* JADX INFO: renamed from: p */
    private final C0613M f17646p = new C0613M();

    /* JADX INFO: renamed from: z */
    private long f17656z = Long.MIN_VALUE;

    /* JADX INFO: renamed from: C */
    private AbstractC7856N f17640C = AbstractC7856N.f34488a;

    /* JADX INFO: renamed from: E */
    private long f17642E = -9223372036854775807L;

    public AbstractC3878a(int i8) {
        this.f17645o = i8;
    }

    /* JADX INFO: renamed from: j0 */
    private void m19446j0(long j8, boolean z8, boolean z9) {
        this.f17638A = false;
        this.f17655y = j8;
        this.f17656z = j8;
        if (!z9) {
            z9 = m19464k0(j8) != 0;
        }
        mo4567a0(j8, z8, z9);
    }

    /* JADX INFO: renamed from: l0 */
    private void m19447l0() {
        InterfaceC2039G.b bVar;
        if (this.f17640C.m36846q() || (bVar = this.f17641D) == null) {
            this.f17642E = -9223372036854775807L;
            return;
        }
        int iMo2856b = this.f17640C.mo2856b(bVar.f8606a);
        if (iMo2856b == -1) {
            this.f17642E = -9223372036854775807L;
            return;
        }
        AbstractC7856N.b bVarM36842f = this.f17640C.m36842f(iMo2856b, new AbstractC7856N.b());
        this.f17642E = bVarM36842f.f34502d;
        int i8 = bVar.f8607b;
        if (i8 != -1) {
            this.f17642E = bVarM36842f.f34505g.m36942a(i8).f34727g[bVar.f8608c];
            return;
        }
        int i9 = bVar.f8610e;
        if (i9 != -1) {
            long j8 = bVarM36842f.f34505g.m36942a(i9).f34721a;
            if (j8 != Long.MIN_VALUE) {
                this.f17642E = j8;
            }
        }
    }

    /* JADX INFO: renamed from: A */
    public int mo8084A() {
        return 0;
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: C */
    public final void mo19175C() {
        ((InterfaceC2071g0) AbstractC1315o.m5662p(this.f17652v)).mo9739c();
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: D */
    public final long mo19176D() {
        return this.f17656z;
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: F */
    public final boolean mo19177F() {
        return this.f17638A;
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: G */
    public /* synthetic */ boolean mo13041G(long j8) {
        return AbstractC0618S.m2821d(this, j8);
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: H */
    public InterfaceC0616P mo4559H() {
        return null;
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: I */
    public final void mo19178I(int i8, C0767G1 c0767g1, InterfaceC0149h interfaceC0149h) {
        this.f17648r = i8;
        this.f17649s = c0767g1;
        this.f17650t = interfaceC0149h;
        mo13045Z();
    }

    /* JADX INFO: renamed from: J */
    protected final C3917m m19448J(Throwable th, C7889x c7889x, int i8) {
        return m19449K(th, c7889x, false, i8);
    }

    /* JADX INFO: renamed from: K */
    protected final C3917m m19449K(Throwable th, C7889x c7889x, boolean z8, int i8) {
        int iM2829h;
        if (c7889x == null || this.f17639B) {
            iM2829h = 4;
        } else {
            this.f17639B = true;
            try {
                iM2829h = AbstractC0619T.m2829h(mo7491a(c7889x));
                this.f17639B = false;
            } catch (C3917m unused) {
                this.f17639B = false;
                iM2829h = 4;
            } catch (Throwable th2) {
                this.f17639B = false;
                throw th2;
            }
        }
        return C3917m.m19893b(th, getName(), m19453O(), c7889x, iM2829h, this.f17641D, z8, i8);
    }

    /* JADX INFO: renamed from: L */
    protected final InterfaceC0149h m19450L() {
        return (InterfaceC0149h) AbstractC1315o.m5662p(this.f17650t);
    }

    /* JADX INFO: renamed from: M */
    protected final C0620U m19451M() {
        return (C0620U) AbstractC1315o.m5662p(this.f17647q);
    }

    /* JADX INFO: renamed from: N */
    protected final C0613M m19452N() {
        this.f17646p.m2805a();
        return this.f17646p;
    }

    /* JADX INFO: renamed from: O */
    protected final int m19453O() {
        return this.f17648r;
    }

    /* JADX INFO: renamed from: P */
    protected final long m19454P() {
        return this.f17655y;
    }

    /* JADX INFO: renamed from: Q */
    protected final InterfaceC2039G.b m19455Q() {
        return this.f17641D;
    }

    /* JADX INFO: renamed from: R */
    protected final C0767G1 m19456R() {
        return (C0767G1) AbstractC1315o.m5662p(this.f17649s);
    }

    /* JADX INFO: renamed from: S */
    protected final long m19457S() {
        return this.f17642E;
    }

    /* JADX INFO: renamed from: T */
    protected final C7889x[] m19458T() {
        return (C7889x[]) AbstractC1315o.m5662p(this.f17653w);
    }

    /* JADX INFO: renamed from: U */
    protected final long m19459U() {
        return this.f17654x;
    }

    /* JADX INFO: renamed from: V */
    protected final AbstractC7856N m19460V() {
        return this.f17640C;
    }

    /* JADX INFO: renamed from: W */
    protected final boolean m19461W() {
        return mo19183n() ? this.f17638A : ((InterfaceC2071g0) AbstractC1315o.m5662p(this.f17652v)).mo9741f();
    }

    /* JADX INFO: renamed from: X */
    protected abstract void mo4564X();

    /* JADX INFO: renamed from: a0 */
    protected abstract void mo4567a0(long j8, boolean z8, boolean z9);

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: b */
    public final void mo19179b() {
        AbstractC1315o.m5667u(this.f17651u == 0);
        mo4569b0();
    }

    /* JADX INFO: renamed from: c0 */
    protected final void m19462c0() {
        InterfaceC3854J0.a aVar;
        synchronized (this.f17644n) {
            aVar = this.f17643F;
        }
        if (aVar != null) {
            aVar.mo11196a(this);
        }
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: g */
    public final void mo19180g() {
        AbstractC1315o.m5667u(this.f17651u == 1);
        this.f17646p.m2805a();
        this.f17651u = 0;
        this.f17652v = null;
        this.f17653w = null;
        this.f17638A = false;
        mo4564X();
        this.f17641D = null;
        this.f17642E = -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    public final int getState() {
        return this.f17651u;
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: h */
    public final InterfaceC2071g0 mo19181h() {
        return this.f17652v;
    }

    /* JADX INFO: renamed from: i0 */
    protected final int m19463i0(C0613M c0613m, C0459i c0459i, int i8) {
        boolean z8 = (i8 & 1) != 0;
        int iMo9737a = ((InterfaceC2071g0) AbstractC1315o.m5662p(this.f17652v)).mo9737a(c0613m, c0459i, i8);
        if (iMo9737a == -4) {
            if (c0459i.m2114p()) {
                if (!z8) {
                    this.f17656z = Long.MIN_VALUE;
                }
                return this.f17638A ? -4 : -3;
            }
            long j8 = c0459i.f1843s + this.f17654x;
            c0459i.f1843s = j8;
            if (!z8) {
                this.f17656z = Math.max(this.f17656z, j8);
                return iMo9737a;
            }
        } else if (iMo9737a == -5) {
            C7889x c7889x = (C7889x) AbstractC1315o.m5662p(c0613m.f2482b);
            if (c7889x.f34898v != Long.MAX_VALUE) {
                c0613m.f2482b = c7889x.m37038b().m37100L0(c7889x.f34898v + this.f17654x).m37104U();
            }
        }
        return iMo9737a;
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0, androidx.media3.exoplayer.InterfaceC3854J0
    /* JADX INFO: renamed from: k */
    public final int mo19182k() {
        return this.f17645o;
    }

    /* JADX INFO: renamed from: k0 */
    protected int m19464k0(long j8) {
        return ((InterfaceC2071g0) AbstractC1315o.m5662p(this.f17652v)).mo9740d(j8 - this.f17654x);
    }

    @Override // androidx.media3.exoplayer.InterfaceC3854J0
    /* JADX INFO: renamed from: m */
    public final void mo19192m() {
        synchronized (this.f17644n) {
            this.f17643F = null;
        }
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: n */
    public final boolean mo19183n() {
        return this.f17656z == Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: o */
    public /* synthetic */ long mo8118o(long j8, long j9) {
        return AbstractC0618S.m2819b(this, j8, j9);
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: p */
    public /* synthetic */ void mo13055p() {
        AbstractC0618S.m2818a(this);
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: q */
    public final void mo19184q() {
        this.f17638A = true;
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: r */
    public final void mo19185r(C0620U c0620u, C7889x[] c7889xArr, InterfaceC2071g0 interfaceC2071g0, long j8, boolean z8, boolean z9, long j9, long j10, InterfaceC2039G.b bVar) {
        AbstractC1315o.m5667u(this.f17651u == 0);
        this.f17647q = c0620u;
        this.f17641D = bVar;
        this.f17651u = 1;
        mo4566Y(z8, z9);
        mo19189z(c7889xArr, interfaceC2071g0, j9, j10, bVar);
        m19446j0(j9, z8, true);
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    public final void reset() {
        AbstractC1315o.m5667u(this.f17651u == 0);
        this.f17646p.m2805a();
        mo4572d0();
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: s */
    public final void mo19186s(AbstractC7856N abstractC7856N) {
        if (Objects.equals(this.f17640C, abstractC7856N)) {
            return;
        }
        this.f17640C = abstractC7856N;
        m19447l0();
        mo8113h0(this.f17640C);
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    public final void start() {
        AbstractC1315o.m5667u(this.f17651u == 1);
        this.f17651u = 2;
        mo4574e0();
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    public final void stop() {
        AbstractC1315o.m5667u(this.f17651u == 2);
        this.f17651u = 1;
        mo4576f0();
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: t */
    public final void mo19187t(long j8, boolean z8) {
        m19446j0(j8, false, z8);
    }

    @Override // androidx.media3.exoplayer.InterfaceC3854J0
    /* JADX INFO: renamed from: v */
    public final void mo19193v(InterfaceC3854J0.a aVar) {
        synchronized (this.f17644n) {
            this.f17643F = aVar;
        }
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: w */
    public /* synthetic */ void mo8122w(float f9, float f10) {
        AbstractC0618S.m2820c(this, f9, f10);
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: z */
    public final void mo19189z(C7889x[] c7889xArr, InterfaceC2071g0 interfaceC2071g0, long j8, long j9, InterfaceC2039G.b bVar) {
        AbstractC1315o.m5667u(!this.f17638A);
        this.f17652v = interfaceC2071g0;
        this.f17641D = bVar;
        m19447l0();
        if (this.f17656z == Long.MIN_VALUE) {
            this.f17656z = j8;
        }
        this.f17653w = c7889xArr;
        this.f17654x = j9;
        mo7492g0(c7889xArr, j8, j9, bVar);
    }

    /* JADX INFO: renamed from: Z */
    protected void mo13045Z() {
    }

    /* JADX INFO: renamed from: b0 */
    protected void mo4569b0() {
    }

    /* JADX INFO: renamed from: d0 */
    protected void mo4572d0() {
    }

    /* JADX INFO: renamed from: e0 */
    protected void mo4574e0() {
    }

    /* JADX INFO: renamed from: f0 */
    protected void mo4576f0() {
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: u */
    public final InterfaceC3854J0 mo19188u() {
        return this;
    }

    /* JADX INFO: renamed from: h0 */
    protected void mo8113h0(AbstractC7856N abstractC7856N) {
    }

    @Override // androidx.media3.exoplayer.C3848G0.b
    /* JADX INFO: renamed from: B */
    public void mo4557B(int i8, Object obj) {
    }

    /* JADX INFO: renamed from: Y */
    protected void mo4566Y(boolean z8, boolean z9) {
    }

    /* JADX INFO: renamed from: g0 */
    protected void mo7492g0(C7889x[] c7889xArr, long j8, long j9, InterfaceC2039G.b bVar) {
    }
}
