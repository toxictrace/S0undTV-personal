package p049F3;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.View;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: F3.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0488g {

    /* JADX INFO: renamed from: c */
    private float f2107c;

    /* JADX INFO: renamed from: d */
    private float f2108d;

    /* JADX INFO: renamed from: k */
    private float f2115k;

    /* JADX INFO: renamed from: l */
    private float f2116l;

    /* JADX INFO: renamed from: m */
    private float f2117m;

    /* JADX INFO: renamed from: n */
    private float f2118n;

    /* JADX INFO: renamed from: a */
    private final Matrix f2105a = new Matrix();

    /* JADX INFO: renamed from: b */
    private final RectF f2106b = new RectF();

    /* JADX INFO: renamed from: e */
    private float f2109e = 1.0f;

    /* JADX INFO: renamed from: f */
    private float f2110f = Float.MAX_VALUE;

    /* JADX INFO: renamed from: g */
    private float f2111g = 1.0f;

    /* JADX INFO: renamed from: h */
    private float f2112h = Float.MAX_VALUE;

    /* JADX INFO: renamed from: i */
    private float f2113i = 1.0f;

    /* JADX INFO: renamed from: j */
    private float f2114j = 1.0f;

    /* JADX INFO: renamed from: o */
    private final float[] f2119o = new float[9];

    /* JADX INFO: renamed from: p */
    private final Matrix f2120p = new Matrix();

    /* JADX INFO: renamed from: q */
    private final float[] f2121q = new float[9];

    /* JADX INFO: renamed from: A */
    public final float m2395A() {
        return this.f2106b.top;
    }

    /* JADX INFO: renamed from: B */
    public final float m2396B() {
        return this.f2113i;
    }

    /* JADX INFO: renamed from: C */
    public final float m2397C() {
        return this.f2114j;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m2398D() {
        return this.f2108d > 0.0f && this.f2107c > 0.0f;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m2399E() {
        return m2400F() && m2401G();
    }

    /* JADX INFO: renamed from: F */
    public final boolean m2400F() {
        float f9 = this.f2113i;
        float f10 = this.f2111g;
        return f9 <= f10 && f10 <= 1.0f;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m2401G() {
        float f9 = this.f2114j;
        float f10 = this.f2109e;
        return f9 <= f10 && f10 <= 1.0f;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m2402H(float f9) {
        return this.f2106b.bottom >= ((float) ((int) (f9 * 100.0f))) / 100.0f;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m2403I(float f9) {
        return this.f2106b.left <= f9 + ((float) 1);
    }

    /* JADX INFO: renamed from: J */
    public final boolean m2404J(float f9) {
        return this.f2106b.right >= (((float) ((int) (f9 * 100.0f))) / 100.0f) - ((float) 1);
    }

    /* JADX INFO: renamed from: K */
    public final boolean m2405K(float f9) {
        return this.f2106b.top <= f9;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m2406L(float f9) {
        return m2403I(f9) && m2404J(f9);
    }

    /* JADX INFO: renamed from: M */
    public final boolean m2407M(float f9) {
        return m2405K(f9) && m2402H(f9);
    }

    /* JADX INFO: renamed from: N */
    public final void m2408N(Matrix matrix, RectF rectF) {
        AbstractC6232n.m31003e(matrix, "matrix");
        matrix.getValues(this.f2121q);
        float[] fArr = this.f2121q;
        float f9 = fArr[2];
        float f10 = fArr[0];
        float f11 = fArr[5];
        float f12 = fArr[4];
        this.f2113i = Math.min(Math.max(this.f2111g, f10), this.f2112h);
        this.f2114j = Math.min(Math.max(this.f2109e, f12), this.f2110f);
        float fWidth = rectF != null ? rectF.width() : 0.0f;
        float fHeight = rectF != null ? rectF.height() : 0.0f;
        C0487f c0487f = C0487f.f2093a;
        float fM2378e = c0487f.m2378e(this.f2117m);
        float fM2378e2 = c0487f.m2378e(this.f2118n);
        this.f2115k = Math.min(Math.max(f9, ((-fWidth) * (this.f2113i - 1.0f)) - fM2378e), fM2378e);
        float fMax = Math.max(Math.min(f11, (fHeight * (this.f2114j - 1.0f)) + fM2378e2), -fM2378e2);
        this.f2116l = fMax;
        float[] fArr2 = this.f2121q;
        fArr2[2] = this.f2115k;
        fArr2[0] = this.f2113i;
        fArr2[5] = fMax;
        fArr2[4] = this.f2114j;
        matrix.setValues(fArr2);
    }

    /* JADX INFO: renamed from: O */
    public final Matrix m2409O(Matrix matrix, View view, boolean z8) {
        AbstractC6232n.m31003e(matrix, "newMatrix");
        AbstractC6232n.m31003e(view, "chart");
        this.f2105a.set(matrix);
        m2408N(this.f2105a, this.f2106b);
        if (z8) {
            view.invalidate();
        }
        matrix.set(this.f2105a);
        return matrix;
    }

    /* JADX INFO: renamed from: P */
    public final void m2410P(float f9, float f10, float f11, float f12) {
        this.f2106b.set(f9, f10, this.f2107c - f11, this.f2108d - f12);
    }

    /* JADX INFO: renamed from: Q */
    public final void m2411Q(float f9, float f10) {
        float fM2441y = m2441y();
        float fM2395A = m2395A();
        float fM2442z = m2442z();
        float fM2440x = m2440x();
        this.f2108d = f10;
        this.f2107c = f9;
        m2410P(fM2441y, fM2395A, fM2442z, fM2440x);
    }

    /* JADX INFO: renamed from: R */
    public final void m2412R(float f9) {
        this.f2117m = f9;
    }

    /* JADX INFO: renamed from: S */
    public final void m2413S(float f9) {
        this.f2118n = f9;
    }

    /* JADX INFO: renamed from: T */
    public final void m2414T(float f9) {
        if (f9 == 0.0f) {
            f9 = Float.MAX_VALUE;
        }
        this.f2112h = f9;
        m2408N(this.f2105a, this.f2106b);
    }

    /* JADX INFO: renamed from: U */
    public final void m2415U(float f9) {
        this.f2111g = Math.max(f9, 1.0f);
        m2408N(this.f2105a, this.f2106b);
    }

    /* JADX INFO: renamed from: V */
    public final void m2416V(float f9, float f10, float f11, float f12, Matrix matrix) {
        AbstractC6232n.m31003e(matrix, "outputMatrix");
        matrix.reset();
        matrix.set(this.f2105a);
        matrix.postScale(f9, f10, f11, f12);
    }

    /* JADX INFO: renamed from: a */
    public final void m2417a(float[] fArr, View view) {
        AbstractC6232n.m31003e(fArr, "transformedPts");
        AbstractC6232n.m31003e(view, "view");
        Matrix matrix = this.f2120p;
        matrix.reset();
        matrix.set(this.f2105a);
        matrix.postTranslate(-(fArr[0] - m2441y()), -(fArr[1] - m2395A()));
        m2409O(matrix, view, true);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m2418b() {
        return this.f2113i < this.f2112h;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m2419c() {
        return this.f2114j < this.f2110f;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m2420d() {
        return this.f2113i > this.f2111g;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m2421e() {
        return this.f2114j > this.f2109e;
    }

    /* JADX INFO: renamed from: f */
    public final float m2422f() {
        return this.f2108d;
    }

    /* JADX INFO: renamed from: g */
    public final float m2423g() {
        return this.f2107c;
    }

    /* JADX INFO: renamed from: h */
    public final float m2424h() {
        return this.f2106b.bottom;
    }

    /* JADX INFO: renamed from: i */
    public final C0484c m2425i() {
        return new C0484c(this.f2106b.centerX(), this.f2106b.centerY());
    }

    /* JADX INFO: renamed from: j */
    public final float m2426j() {
        return this.f2106b.height();
    }

    /* JADX INFO: renamed from: k */
    public final float m2427k() {
        return this.f2106b.left;
    }

    /* JADX INFO: renamed from: l */
    public final RectF m2428l() {
        return this.f2106b;
    }

    /* JADX INFO: renamed from: m */
    public final float m2429m() {
        return this.f2106b.right;
    }

    /* JADX INFO: renamed from: n */
    public final float m2430n() {
        return this.f2106b.top;
    }

    /* JADX INFO: renamed from: o */
    public final float m2431o() {
        return this.f2106b.width();
    }

    /* JADX INFO: renamed from: p */
    public final float m2432p() {
        return this.f2117m;
    }

    /* JADX INFO: renamed from: q */
    public final float m2433q() {
        return this.f2118n;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m2434r() {
        return this.f2117m <= 0.0f && this.f2118n <= 0.0f;
    }

    /* JADX INFO: renamed from: s */
    public final Matrix m2435s() {
        return this.f2105a;
    }

    /* JADX INFO: renamed from: t */
    public final float m2436t() {
        return this.f2112h;
    }

    /* JADX INFO: renamed from: u */
    public final float m2437u() {
        return this.f2110f;
    }

    /* JADX INFO: renamed from: v */
    public final float m2438v() {
        return this.f2111g;
    }

    /* JADX INFO: renamed from: w */
    public final float m2439w() {
        return this.f2109e;
    }

    /* JADX INFO: renamed from: x */
    public final float m2440x() {
        return this.f2108d - this.f2106b.bottom;
    }

    /* JADX INFO: renamed from: y */
    public final float m2441y() {
        return this.f2106b.left;
    }

    /* JADX INFO: renamed from: z */
    public final float m2442z() {
        return this.f2107c - this.f2106b.right;
    }
}
