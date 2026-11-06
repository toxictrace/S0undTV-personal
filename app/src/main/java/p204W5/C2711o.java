package p204W5;

/* JADX INFO: renamed from: W5.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2711o {

    /* JADX INFO: renamed from: a */
    private final float f11400a;

    /* JADX INFO: renamed from: b */
    private final float f11401b;

    /* JADX INFO: renamed from: c */
    private final float f11402c;

    /* JADX INFO: renamed from: d */
    private final float f11403d;

    /* JADX INFO: renamed from: e */
    private final float f11404e;

    /* JADX INFO: renamed from: f */
    private final float f11405f;

    /* JADX INFO: renamed from: g */
    private final float f11406g;

    /* JADX INFO: renamed from: h */
    private final float f11407h;

    /* JADX INFO: renamed from: i */
    private final float f11408i;

    private C2711o(float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        this.f11400a = f9;
        this.f11401b = f12;
        this.f11402c = f15;
        this.f11403d = f10;
        this.f11404e = f13;
        this.f11405f = f16;
        this.f11406g = f11;
        this.f11407h = f14;
        this.f11408i = f17;
    }

    /* JADX INFO: renamed from: b */
    public static C2711o m12781b(float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f20, float f21, float f22, float f23, float f24) {
        return m12783d(f17, f18, f19, f20, f21, f22, f23, f24).m12785e(m12782c(f9, f10, f11, f12, f13, f14, f15, f16));
    }

    /* JADX INFO: renamed from: c */
    public static C2711o m12782c(float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        return m12783d(f9, f10, f11, f12, f13, f14, f15, f16).m12784a();
    }

    /* JADX INFO: renamed from: d */
    public static C2711o m12783d(float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        float f17 = ((f9 - f11) + f13) - f15;
        float f18 = ((f10 - f12) + f14) - f16;
        if (f17 == 0.0f && f18 == 0.0f) {
            return new C2711o(f11 - f9, f13 - f11, f9, f12 - f10, f14 - f12, f10, 0.0f, 0.0f, 1.0f);
        }
        float f19 = f11 - f13;
        float f20 = f15 - f13;
        float f21 = f12 - f14;
        float f22 = f16 - f14;
        float f23 = (f19 * f22) - (f20 * f21);
        float f24 = ((f22 * f17) - (f20 * f18)) / f23;
        float f25 = ((f19 * f18) - (f17 * f21)) / f23;
        return new C2711o((f11 - f9) + (f24 * f11), (f15 - f9) + (f25 * f15), f9, (f12 - f10) + (f24 * f12), (f16 - f10) + (f25 * f16), f10, f24, f25, 1.0f);
    }

    /* JADX INFO: renamed from: a */
    C2711o m12784a() {
        float f9 = this.f11404e;
        float f10 = this.f11408i;
        float f11 = this.f11405f;
        float f12 = this.f11407h;
        float f13 = (f9 * f10) - (f11 * f12);
        float f14 = this.f11406g;
        float f15 = this.f11403d;
        float f16 = (f11 * f14) - (f15 * f10);
        float f17 = (f15 * f12) - (f9 * f14);
        float f18 = this.f11402c;
        float f19 = this.f11401b;
        float f20 = (f18 * f12) - (f19 * f10);
        float f21 = this.f11400a;
        return new C2711o(f13, f16, f17, f20, (f10 * f21) - (f18 * f14), (f14 * f19) - (f12 * f21), (f19 * f11) - (f18 * f9), (f18 * f15) - (f11 * f21), (f21 * f9) - (f19 * f15));
    }

    /* JADX INFO: renamed from: e */
    C2711o m12785e(C2711o c2711o) {
        float f9 = this.f11400a;
        float f10 = c2711o.f11400a;
        float f11 = this.f11403d;
        float f12 = c2711o.f11401b;
        float f13 = this.f11406g;
        float f14 = c2711o.f11402c;
        float f15 = (f9 * f10) + (f11 * f12) + (f13 * f14);
        float f16 = c2711o.f11403d;
        float f17 = c2711o.f11404e;
        float f18 = c2711o.f11405f;
        float f19 = (f9 * f16) + (f11 * f17) + (f13 * f18);
        float f20 = c2711o.f11406g;
        float f21 = c2711o.f11407h;
        float f22 = c2711o.f11408i;
        float f23 = (f9 * f20) + (f11 * f21) + (f13 * f22);
        float f24 = this.f11401b;
        float f25 = this.f11404e;
        float f26 = (f24 * f10) + (f25 * f12);
        float f27 = this.f11407h;
        float f28 = f26 + (f27 * f14);
        float f29 = (f24 * f16) + (f25 * f17) + (f27 * f18);
        float f30 = (f24 * f20) + (f25 * f21) + (f27 * f22);
        float f31 = this.f11402c;
        float f32 = f10 * f31;
        float f33 = this.f11405f;
        float f34 = f32 + (f12 * f33);
        float f35 = this.f11408i;
        return new C2711o(f15, f19, f23, f28, f29, f30, f34 + (f14 * f35), (f31 * f16) + (f17 * f33) + (f18 * f35), (f31 * f20) + (f33 * f21) + (f35 * f22));
    }

    /* JADX INFO: renamed from: f */
    public void m12786f(float[] fArr) {
        float f9 = this.f11400a;
        float f10 = this.f11401b;
        float f11 = this.f11402c;
        float f12 = this.f11403d;
        float f13 = this.f11404e;
        float f14 = this.f11405f;
        float f15 = this.f11406g;
        float f16 = this.f11407h;
        float f17 = this.f11408i;
        int length = fArr.length - 1;
        for (int i8 = 0; i8 < length; i8 += 2) {
            float f18 = fArr[i8];
            int i9 = i8 + 1;
            float f19 = fArr[i9];
            float f20 = (f11 * f18) + (f14 * f19) + f17;
            fArr[i8] = (((f9 * f18) + (f12 * f19)) + f15) / f20;
            fArr[i9] = (((f18 * f10) + (f19 * f13)) + f16) / f20;
        }
    }
}
