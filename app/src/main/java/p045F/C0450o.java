package p045F;

/* JADX INFO: renamed from: F.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0450o {

    /* JADX INFO: renamed from: k */
    static final C0450o f1815k = m2099k(AbstractC0437b.f1784c, (float) ((((double) AbstractC0437b.m2010h(50.0f)) * 63.66197723675813d) / 100.0d), 50.0f, 2.0f, false);

    /* JADX INFO: renamed from: a */
    private final float f1816a;

    /* JADX INFO: renamed from: b */
    private final float f1817b;

    /* JADX INFO: renamed from: c */
    private final float f1818c;

    /* JADX INFO: renamed from: d */
    private final float f1819d;

    /* JADX INFO: renamed from: e */
    private final float f1820e;

    /* JADX INFO: renamed from: f */
    private final float f1821f;

    /* JADX INFO: renamed from: g */
    private final float[] f1822g;

    /* JADX INFO: renamed from: h */
    private final float f1823h;

    /* JADX INFO: renamed from: i */
    private final float f1824i;

    /* JADX INFO: renamed from: j */
    private final float f1825j;

    private C0450o(float f9, float f10, float f11, float f12, float f13, float f14, float[] fArr, float f15, float f16, float f17) {
        this.f1821f = f9;
        this.f1816a = f10;
        this.f1817b = f11;
        this.f1818c = f12;
        this.f1819d = f13;
        this.f1820e = f14;
        this.f1822g = fArr;
        this.f1823h = f15;
        this.f1824i = f16;
        this.f1825j = f17;
    }

    /* JADX INFO: renamed from: k */
    static C0450o m2099k(float[] fArr, float f9, float f10, float f11, boolean z8) {
        float[][] fArr2 = AbstractC0437b.f1782a;
        float f12 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f13 = fArr3[0] * f12;
        float f14 = fArr[1];
        float f15 = f13 + (fArr3[1] * f14);
        float f16 = fArr[2];
        float f17 = f15 + (fArr3[2] * f16);
        float[] fArr4 = fArr2[1];
        float f18 = (fArr4[0] * f12) + (fArr4[1] * f14) + (fArr4[2] * f16);
        float[] fArr5 = fArr2[2];
        float f19 = (f12 * fArr5[0]) + (f14 * fArr5[1]) + (f16 * fArr5[2]);
        float f20 = (f11 / 10.0f) + 0.8f;
        float fM2006d = ((double) f20) >= 0.9d ? AbstractC0437b.m2006d(0.59f, 0.69f, (f20 - 0.9f) * 10.0f) : AbstractC0437b.m2006d(0.525f, 0.59f, (f20 - 0.8f) * 10.0f);
        float fExp = z8 ? 1.0f : (1.0f - (((float) Math.exp(((-f9) - 42.0f) / 92.0f)) * 0.2777778f)) * f20;
        double d9 = fExp;
        if (d9 > 1.0d) {
            fExp = 1.0f;
        } else if (d9 < 0.0d) {
            fExp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f17) * fExp) + 1.0f) - fExp, (((100.0f / f18) * fExp) + 1.0f) - fExp, (((100.0f / f19) * fExp) + 1.0f) - fExp};
        float f21 = 1.0f / ((5.0f * f9) + 1.0f);
        float f22 = f21 * f21 * f21 * f21;
        float f23 = 1.0f - f22;
        float fCbrt = (f22 * f9) + (0.1f * f23 * f23 * ((float) Math.cbrt(((double) f9) * 5.0d)));
        float fM2010h = AbstractC0437b.m2010h(f10) / fArr[1];
        double d10 = fM2010h;
        float fSqrt = ((float) Math.sqrt(d10)) + 1.48f;
        float fPow = 0.725f / ((float) Math.pow(d10, 0.2d));
        float[] fArr7 = {(float) Math.pow(((double) ((fArr6[0] * fCbrt) * f17)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[1] * fCbrt) * f18)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[2] * fCbrt) * f19)) / 100.0d, 0.42d)};
        float f24 = fArr7[0];
        float f25 = (f24 * 400.0f) / (f24 + 27.13f);
        float f26 = fArr7[1];
        float f27 = (f26 * 400.0f) / (f26 + 27.13f);
        float f28 = fArr7[2];
        float[] fArr8 = {f25, f27, (400.0f * f28) / (f28 + 27.13f)};
        return new C0450o(fM2010h, ((fArr8[0] * 2.0f) + fArr8[1] + (fArr8[2] * 0.05f)) * fPow, fPow, fPow, fM2006d, f20, fArr6, fCbrt, (float) Math.pow(fCbrt, 0.25d), fSqrt);
    }

    /* JADX INFO: renamed from: a */
    float m2100a() {
        return this.f1816a;
    }

    /* JADX INFO: renamed from: b */
    float m2101b() {
        return this.f1819d;
    }

    /* JADX INFO: renamed from: c */
    float m2102c() {
        return this.f1823h;
    }

    /* JADX INFO: renamed from: d */
    float m2103d() {
        return this.f1824i;
    }

    /* JADX INFO: renamed from: e */
    float m2104e() {
        return this.f1821f;
    }

    /* JADX INFO: renamed from: f */
    float m2105f() {
        return this.f1817b;
    }

    /* JADX INFO: renamed from: g */
    float m2106g() {
        return this.f1820e;
    }

    /* JADX INFO: renamed from: h */
    float m2107h() {
        return this.f1818c;
    }

    /* JADX INFO: renamed from: i */
    float[] m2108i() {
        return this.f1822g;
    }

    /* JADX INFO: renamed from: j */
    float m2109j() {
        return this.f1825j;
    }
}
