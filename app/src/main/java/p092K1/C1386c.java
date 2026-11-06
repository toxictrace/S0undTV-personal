package p092K1;

/* JADX INFO: renamed from: K1.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1386c {

    /* JADX INFO: renamed from: e */
    public static final C1386c f5768e;

    /* JADX INFO: renamed from: f */
    public static final C1386c f5769f;

    /* JADX INFO: renamed from: g */
    public static final C1386c f5770g;

    /* JADX INFO: renamed from: h */
    public static final C1386c f5771h;

    /* JADX INFO: renamed from: i */
    public static final C1386c f5772i;

    /* JADX INFO: renamed from: j */
    public static final C1386c f5773j;

    /* JADX INFO: renamed from: a */
    final float[] f5774a;

    /* JADX INFO: renamed from: b */
    final float[] f5775b;

    /* JADX INFO: renamed from: c */
    final float[] f5776c = new float[3];

    /* JADX INFO: renamed from: d */
    boolean f5777d = true;

    static {
        C1386c c1386c = new C1386c();
        f5768e = c1386c;
        m6296m(c1386c);
        m6299p(c1386c);
        C1386c c1386c2 = new C1386c();
        f5769f = c1386c2;
        m6298o(c1386c2);
        m6299p(c1386c2);
        C1386c c1386c3 = new C1386c();
        f5770g = c1386c3;
        m6295l(c1386c3);
        m6299p(c1386c3);
        C1386c c1386c4 = new C1386c();
        f5771h = c1386c4;
        m6296m(c1386c4);
        m6297n(c1386c4);
        C1386c c1386c5 = new C1386c();
        f5772i = c1386c5;
        m6298o(c1386c5);
        m6297n(c1386c5);
        C1386c c1386c6 = new C1386c();
        f5773j = c1386c6;
        m6295l(c1386c6);
        m6297n(c1386c6);
    }

    C1386c() {
        float[] fArr = new float[3];
        this.f5774a = fArr;
        float[] fArr2 = new float[3];
        this.f5775b = fArr2;
        m6301r(fArr);
        m6301r(fArr2);
        m6300q();
    }

    /* JADX INFO: renamed from: l */
    private static void m6295l(C1386c c1386c) {
        float[] fArr = c1386c.f5775b;
        fArr[1] = 0.26f;
        fArr[2] = 0.45f;
    }

    /* JADX INFO: renamed from: m */
    private static void m6296m(C1386c c1386c) {
        float[] fArr = c1386c.f5775b;
        fArr[0] = 0.55f;
        fArr[1] = 0.74f;
    }

    /* JADX INFO: renamed from: n */
    private static void m6297n(C1386c c1386c) {
        float[] fArr = c1386c.f5774a;
        fArr[1] = 0.3f;
        fArr[2] = 0.4f;
    }

    /* JADX INFO: renamed from: o */
    private static void m6298o(C1386c c1386c) {
        float[] fArr = c1386c.f5775b;
        fArr[0] = 0.3f;
        fArr[1] = 0.5f;
        fArr[2] = 0.7f;
    }

    /* JADX INFO: renamed from: p */
    private static void m6299p(C1386c c1386c) {
        float[] fArr = c1386c.f5774a;
        fArr[0] = 0.35f;
        fArr[1] = 1.0f;
    }

    /* JADX INFO: renamed from: q */
    private void m6300q() {
        float[] fArr = this.f5776c;
        fArr[0] = 0.24f;
        fArr[1] = 0.52f;
        fArr[2] = 0.24f;
    }

    /* JADX INFO: renamed from: r */
    private static void m6301r(float[] fArr) {
        fArr[0] = 0.0f;
        fArr[1] = 0.5f;
        fArr[2] = 1.0f;
    }

    /* JADX INFO: renamed from: a */
    public float m6302a() {
        return this.f5776c[1];
    }

    /* JADX INFO: renamed from: b */
    public float m6303b() {
        return this.f5775b[2];
    }

    /* JADX INFO: renamed from: c */
    public float m6304c() {
        return this.f5774a[2];
    }

    /* JADX INFO: renamed from: d */
    public float m6305d() {
        return this.f5775b[0];
    }

    /* JADX INFO: renamed from: e */
    public float m6306e() {
        return this.f5774a[0];
    }

    /* JADX INFO: renamed from: f */
    public float m6307f() {
        return this.f5776c[2];
    }

    /* JADX INFO: renamed from: g */
    public float m6308g() {
        return this.f5776c[0];
    }

    /* JADX INFO: renamed from: h */
    public float m6309h() {
        return this.f5775b[1];
    }

    /* JADX INFO: renamed from: i */
    public float m6310i() {
        return this.f5774a[1];
    }

    /* JADX INFO: renamed from: j */
    public boolean m6311j() {
        return this.f5777d;
    }

    /* JADX INFO: renamed from: k */
    void m6312k() {
        int length = this.f5776c.length;
        float f9 = 0.0f;
        for (int i8 = 0; i8 < length; i8++) {
            float f10 = this.f5776c[i8];
            if (f10 > 0.0f) {
                f9 += f10;
            }
        }
        if (f9 != 0.0f) {
            int length2 = this.f5776c.length;
            for (int i9 = 0; i9 < length2; i9++) {
                float[] fArr = this.f5776c;
                float f11 = fArr[i9];
                if (f11 > 0.0f) {
                    fArr[i9] = f11 / f9;
                }
            }
        }
    }
}
