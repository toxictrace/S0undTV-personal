package p421t3;

import p315h7.AbstractC6281a;

/* JADX INFO: renamed from: t3.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7332a {

    /* JADX INFO: renamed from: a */
    private final int f31790a;

    /* JADX INFO: renamed from: b */
    private final int f31791b;

    /* JADX INFO: renamed from: c */
    private final int f31792c;

    /* JADX INFO: renamed from: d */
    private final float f31793d;

    public C7332a(int i8, int i9, int i10, float f9) {
        this.f31790a = i8;
        this.f31791b = i9;
        this.f31792c = i10;
        this.f31793d = f9;
        int iM34567b = m34567b();
        boolean z8 = false;
        if (!(iM34567b >= 0 && 360 >= iM34567b)) {
            throw new IllegalArgumentException("h must be in range [0, 360]");
        }
        if (!(i9 >= 0 && 100 >= i9)) {
            throw new IllegalArgumentException("s must be in range [0, 100]");
        }
        if (!(i10 >= 0 && 100 >= i10)) {
            throw new IllegalArgumentException("l must be in range [0, 100]");
        }
        if (f9 >= 0.0f && f9 <= 1.0f) {
            z8 = true;
        }
        if (z8) {
            return;
        }
        throw new IllegalArgumentException(("a must be in range [0, 1] in " + this).toString());
    }

    /* JADX INFO: renamed from: a */
    public float m34566a() {
        return this.f31793d;
    }

    /* JADX INFO: renamed from: b */
    public int m34567b() {
        return this.f31790a;
    }

    /* JADX INFO: renamed from: c */
    public C7333b m34568c() {
        char c9;
        double d9;
        double dM34567b = ((double) m34567b()) / 360.0d;
        double d10 = ((double) this.f31791b) / 100.0d;
        double d11 = ((double) this.f31792c) / 100.0d;
        Double dValueOf = Double.valueOf(0.0d);
        if (d10 == 0.0d) {
            int iA = AbstractC6281a.m31206a(d11 * ((double) 255));
            return new C7333b(iA, iA, iA, 0.0f, 8, null);
        }
        int i8 = 1;
        double d12 = d11 < 0.5d ? (((double) 1) + d10) * d11 : (d11 + d10) - (d10 * d11);
        int i9 = 2;
        double d13 = 2;
        double d14 = (d11 * d13) - d12;
        Double[] dArr = {dValueOf, dValueOf, dValueOf};
        int i10 = 0;
        while (i10 <= i9) {
            int i11 = i9;
            double d15 = d13;
            double d16 = ((-(((double) i10) - 1.0d)) * 0.3333333333333333d) + dM34567b;
            Double[] dArr2 = dArr;
            if (d16 < 0) {
                d16 += 1.0d;
            }
            double d17 = i8;
            if (d16 > d17) {
                d16 -= 1.0d;
            }
            int i12 = i8;
            double d18 = d14;
            double d19 = 6;
            if (d19 * d16 < d17) {
                d9 = d18 + ((d12 - d18) * d19 * d16);
            } else {
                if (d15 * d16 < d17) {
                    d9 = d12;
                } else {
                    c9 = 3;
                    d9 = ((double) 3) * d16 < d15 ? d18 + ((d12 - d18) * (0.6666666666666666d - d16) * d19) : d18;
                }
                dArr2[i10] = Double.valueOf(d9);
                i10++;
                i9 = i11;
                d13 = d15;
                i8 = i12;
                dArr = dArr2;
                d14 = d18;
            }
            c9 = 3;
            dArr2[i10] = Double.valueOf(d9);
            i10++;
            i9 = i11;
            d13 = d15;
            i8 = i12;
            dArr = dArr2;
            d14 = d18;
        }
        Double[] dArr3 = dArr;
        return new C7333b(dArr3[0].doubleValue(), dArr3[i8].doubleValue(), dArr3[i9].doubleValue(), m34566a());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7332a)) {
            return false;
        }
        C7332a c7332a = (C7332a) obj;
        return m34567b() == c7332a.m34567b() && this.f31791b == c7332a.f31791b && this.f31792c == c7332a.f31792c && Float.compare(this.f31793d, c7332a.f31793d) == 0;
    }

    public int hashCode() {
        return (((((m34567b() * 31) + this.f31791b) * 31) + this.f31792c) * 31) + Float.floatToIntBits(this.f31793d);
    }

    public String toString() {
        return "HSL(h=" + m34567b() + ", s=" + this.f31791b + ", l=" + this.f31792c + ", a=" + this.f31793d + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C7332a(float f9, float f10, float f11, float f12) {
        float f13 = 100;
        this(AbstractC6281a.m31207b(f9), AbstractC6281a.m31207b(f10 * f13), AbstractC6281a.m31207b(f11 * f13), f12);
    }
}
