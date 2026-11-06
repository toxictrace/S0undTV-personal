package p448w3;

import android.graphics.Paint;
import p049F3.C0482a;
import p049F3.C0487f;
import p223Y6.AbstractC2981b;
import p223Y6.InterfaceC2980a;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: w3.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7724i extends AbstractC7716a {

    /* JADX INFO: renamed from: L */
    private final a f33257L;

    /* JADX INFO: renamed from: M */
    private boolean f33258M;

    /* JADX INFO: renamed from: N */
    private boolean f33259N;

    /* JADX INFO: renamed from: O */
    private boolean f33260O;

    /* JADX INFO: renamed from: P */
    private boolean f33261P;

    /* JADX INFO: renamed from: Q */
    private int f33262Q;

    /* JADX INFO: renamed from: R */
    private float f33263R;

    /* JADX INFO: renamed from: S */
    private float f33264S;

    /* JADX INFO: renamed from: T */
    private float f33265T;

    /* JADX INFO: renamed from: U */
    private b f33266U;

    /* JADX INFO: renamed from: V */
    private float f33267V;

    /* JADX INFO: renamed from: W */
    private float f33268W;

    /* JADX INFO: renamed from: X */
    private float f33269X;

    /* JADX INFO: renamed from: Y */
    private float f33270Y;

    /* JADX INFO: renamed from: w3.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum a {
        LEFT,
        RIGHT;


        /* JADX INFO: renamed from: q */
        private static final /* synthetic */ InterfaceC2980a f33274q = AbstractC2981b.m13799a(m35574b());
    }

    /* JADX INFO: renamed from: w3.i$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum b {
        OUTSIDE_CHART,
        INSIDE_CHART;


        /* JADX INFO: renamed from: q */
        private static final /* synthetic */ InterfaceC2980a f33278q = AbstractC2981b.m13799a(m35575b());
    }

    public C7724i(a aVar) {
        AbstractC6232n.m31003e(aVar, "axisDependency");
        this.f33257L = aVar;
        this.f33258M = true;
        this.f33259N = true;
        this.f33262Q = -7829368;
        this.f33263R = 0.5f;
        this.f33264S = 10.0f;
        this.f33265T = 10.0f;
        this.f33266U = b.OUTSIDE_CHART;
        this.f33270Y = Float.POSITIVE_INFINITY;
        m35502k(0.0f);
    }

    /* JADX INFO: renamed from: d0 */
    public final a m35561d0() {
        return this.f33257L;
    }

    /* JADX INFO: renamed from: e0 */
    public final b m35562e0() {
        return this.f33266U;
    }

    /* JADX INFO: renamed from: f0 */
    public final float m35563f0() {
        return this.f33268W;
    }

    /* JADX INFO: renamed from: g0 */
    public final float m35564g0() {
        return this.f33267V;
    }

    /* JADX INFO: renamed from: h0 */
    public final boolean m35565h0() {
        return m35497f() && m35461N() && this.f33266U == b.OUTSIDE_CHART;
    }

    /* JADX INFO: renamed from: i0 */
    public final float m35566i0(Paint paint) {
        AbstractC6232n.m31003e(paint, "p");
        C0487f c0487f = C0487f.f2093a;
        paint.setTextSize(c0487f.m2378e(m35493b()));
        float fM2377d = c0487f.m2377d(paint, m35453F());
        if (this.f33268W != 0.0f) {
            C0482a c0482aM2388q = c0487f.m2388q(fM2377d, C0487f.m2372l(c0487f, paint, null, 2, null), this.f33268W);
            fM2377d = c0482aM2388q.f2066p;
            C0482a.f2064r.m2341b(c0482aM2388q);
        }
        float fM2378e = fM2377d + (c0487f.m2378e(m35495d()) * 2.0f);
        float fM2378e2 = this.f33269X;
        float fM2378e3 = this.f33270Y;
        if (fM2378e2 > 0.0f) {
            fM2378e2 = c0487f.m2378e(fM2378e2);
        }
        if (fM2378e3 > 0.0f && fM2378e3 != Float.POSITIVE_INFINITY) {
            fM2378e3 = c0487f.m2378e(fM2378e3);
        }
        if (fM2378e3 <= 0.0d) {
            fM2378e3 = fM2378e;
        }
        return Math.max(fM2378e2, Math.min(fM2378e, fM2378e3));
    }

    /* JADX INFO: renamed from: j0 */
    public final int m35567j0() {
        return this.f33262Q;
    }

    /* JADX INFO: renamed from: k0 */
    public final float m35568k0() {
        return this.f33263R;
    }

    /* JADX INFO: renamed from: l0 */
    public final boolean m35569l0() {
        return this.f33258M;
    }

    @Override // p448w3.AbstractC7716a
    /* JADX INFO: renamed from: m */
    public void mo35478m(float f9, float f10) {
        if (f9 <= f10) {
            f10 = f9;
            f9 = f10;
        } else if (!m35455H() || !m35456I()) {
            if (m35455H()) {
                f9 = f10 < 0.0f ? 1.5f * f10 : 0.5f * f10;
            } else if (m35456I()) {
                f10 = f9;
                f9 = f9 < 0.0f ? 0.5f * f9 : f9 * 1.5f;
            }
            f10 = f9;
            f9 = f10;
        }
        if (Math.abs(f9 - f10) == 0.0f) {
            float fM35479n = m35479n(f9);
            f9 += fM35479n;
            f10 -= fM35479n;
        }
        float fAbs = Math.abs(f9 - f10);
        m35477l(m35456I() ? m35485t() : f10 - ((fAbs / 100.0f) * this.f33265T), m35455H() ? m35484s() : f9 + ((fAbs / 100.0f) * this.f33264S));
    }

    /* JADX INFO: renamed from: m0 */
    public final boolean m35570m0() {
        return this.f33259N;
    }

    /* JADX INFO: renamed from: n0 */
    public final boolean m35571n0() {
        return this.f33261P;
    }

    /* JADX INFO: renamed from: o0 */
    public final boolean m35572o0() {
        return this.f33260O;
    }

    /* JADX INFO: renamed from: p0 */
    public final void m35573p0(float f9) {
        this.f33264S = f9;
    }
}
