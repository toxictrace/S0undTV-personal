package p217Y0;

import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: Y0.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2935e {

    /* JADX INFO: renamed from: a */
    public final a f12297a;

    /* JADX INFO: renamed from: b */
    public final a f12298b;

    /* JADX INFO: renamed from: c */
    public final int f12299c;

    /* JADX INFO: renamed from: d */
    public final boolean f12300d;

    /* JADX INFO: renamed from: Y0.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final b[] f12301a;

        public a(b... bVarArr) {
            this.f12301a = bVarArr;
        }

        /* JADX INFO: renamed from: a */
        public b m13637a(int i8) {
            return this.f12301a[i8];
        }

        /* JADX INFO: renamed from: b */
        public int m13638b() {
            return this.f12301a.length;
        }
    }

    /* JADX INFO: renamed from: Y0.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f12302a;

        /* JADX INFO: renamed from: b */
        public final int f12303b;

        /* JADX INFO: renamed from: c */
        public final float[] f12304c;

        /* JADX INFO: renamed from: d */
        public final float[] f12305d;

        public b(int i8, float[] fArr, float[] fArr2, int i9) {
            this.f12302a = i8;
            AbstractC1315o.m5650d(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
            this.f12304c = fArr;
            this.f12305d = fArr2;
            this.f12303b = i9;
        }

        /* JADX INFO: renamed from: a */
        public int m13639a() {
            return this.f12304c.length / 3;
        }
    }

    public C2935e(a aVar, int i8) {
        this(aVar, aVar, i8);
    }

    /* JADX INFO: renamed from: a */
    public static C2935e m13635a(float f9, int i8, int i9, float f10, float f11, int i10) {
        int i11;
        int i12 = i8;
        AbstractC1315o.m5650d(f9 > 0.0f);
        AbstractC1315o.m5650d(i12 >= 1);
        AbstractC1315o.m5650d(i9 >= 1);
        AbstractC1315o.m5650d(f10 > 0.0f && f10 <= 180.0f);
        AbstractC1315o.m5650d(f11 > 0.0f && f11 <= 360.0f);
        float radians = (float) Math.toRadians(f10);
        float radians2 = (float) Math.toRadians(f11);
        float f12 = radians / i12;
        float f13 = radians2 / i9;
        int i13 = i9 + 1;
        int i14 = ((i13 * 2) + 2) * i12;
        float[] fArr = new float[i14 * 3];
        float[] fArr2 = new float[i14 * 2];
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (i15 < i12) {
            float f14 = radians / 2.0f;
            float f15 = (i15 * f12) - f14;
            int i18 = i15 + 1;
            float f16 = (i18 * f12) - f14;
            int i19 = 0;
            while (i19 < i13) {
                float f17 = radians;
                float f18 = radians2;
                int i20 = 0;
                int i21 = 2;
                while (i20 < i21) {
                    float f19 = f12;
                    float f20 = i19 * f13;
                    float f21 = f13;
                    float f22 = f15;
                    double d9 = f9;
                    double d10 = (f20 + 3.1415927f) - (f18 / 2.0f);
                    double d11 = i20 == 0 ? f15 : f16;
                    fArr[i16] = -((float) (Math.cos(d11) * Math.sin(d10) * d9));
                    fArr[i16 + 1] = (float) (d9 * Math.sin(d11));
                    int i22 = i16 + 3;
                    fArr[i16 + 2] = (float) (d9 * Math.cos(d10) * Math.cos(d11));
                    fArr2[i17] = f20 / f18;
                    int i23 = i17 + 2;
                    fArr2[i17 + 1] = ((i15 + i20) * f19) / f17;
                    if ((i19 == 0 && i20 == 0) || (i19 == i9 && i20 == 1)) {
                        System.arraycopy(fArr, i16, fArr, i22, 3);
                        i16 += 6;
                        i11 = 2;
                        System.arraycopy(fArr2, i17, fArr2, i23, 2);
                        i17 += 4;
                    } else {
                        i11 = 2;
                        i16 = i22;
                        i17 = i23;
                    }
                    i20++;
                    i21 = i11;
                    f12 = f19;
                    f13 = f21;
                    f15 = f22;
                }
                i19++;
                radians2 = f18;
                radians = f17;
                f12 = f12;
            }
            i12 = i8;
            i15 = i18;
        }
        return new C2935e(new a(new b(0, fArr, fArr2, 1)), i10);
    }

    /* JADX INFO: renamed from: b */
    public static C2935e m13636b(int i8) {
        return m13635a(50.0f, 36, 72, 180.0f, 360.0f, i8);
    }

    public C2935e(a aVar, a aVar2, int i8) {
        this.f12297a = aVar;
        this.f12298b = aVar2;
        this.f12299c = i8;
        this.f12300d = aVar == aVar2;
    }
}
