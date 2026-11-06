package p141P5;

import p213X5.AbstractC2867a;

/* JADX INFO: renamed from: P5.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1992s {

    /* JADX INFO: renamed from: a */
    private final float f8503a;

    /* JADX INFO: renamed from: b */
    private final float f8504b;

    public C1992s(float f9, float f10) {
        this.f8503a = f9;
        this.f8504b = f10;
    }

    /* JADX INFO: renamed from: a */
    private static float m9447a(C1992s c1992s, C1992s c1992s2, C1992s c1992s3) {
        float f9 = c1992s2.f8503a;
        float f10 = c1992s2.f8504b;
        return ((c1992s3.f8503a - f9) * (c1992s.f8504b - f10)) - ((c1992s3.f8504b - f10) * (c1992s.f8503a - f9));
    }

    /* JADX INFO: renamed from: b */
    public static float m9448b(C1992s c1992s, C1992s c1992s2) {
        return AbstractC2867a.m13409a(c1992s.f8503a, c1992s.f8504b, c1992s2.f8503a, c1992s2.f8504b);
    }

    /* JADX INFO: renamed from: e */
    public static void m9449e(C1992s[] c1992sArr) {
        C1992s c1992s;
        C1992s c1992s2;
        C1992s c1992s3;
        float fM9448b = m9448b(c1992sArr[0], c1992sArr[1]);
        float fM9448b2 = m9448b(c1992sArr[1], c1992sArr[2]);
        float fM9448b3 = m9448b(c1992sArr[0], c1992sArr[2]);
        if (fM9448b2 >= fM9448b && fM9448b2 >= fM9448b3) {
            c1992s = c1992sArr[0];
            c1992s2 = c1992sArr[1];
            c1992s3 = c1992sArr[2];
        } else if (fM9448b3 < fM9448b2 || fM9448b3 < fM9448b) {
            c1992s = c1992sArr[2];
            c1992s2 = c1992sArr[0];
            c1992s3 = c1992sArr[1];
        } else {
            c1992s = c1992sArr[1];
            c1992s2 = c1992sArr[0];
            c1992s3 = c1992sArr[2];
        }
        if (m9447a(c1992s2, c1992s, c1992s3) < 0.0f) {
            C1992s c1992s4 = c1992s3;
            c1992s3 = c1992s2;
            c1992s2 = c1992s4;
        }
        c1992sArr[0] = c1992s2;
        c1992sArr[1] = c1992s;
        c1992sArr[2] = c1992s3;
    }

    /* JADX INFO: renamed from: c */
    public final float m9450c() {
        return this.f8503a;
    }

    /* JADX INFO: renamed from: d */
    public final float m9451d() {
        return this.f8504b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1992s) {
            C1992s c1992s = (C1992s) obj;
            if (this.f8503a == c1992s.f8503a && this.f8504b == c1992s.f8504b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f8503a) * 31) + Float.floatToIntBits(this.f8504b);
    }

    public final String toString() {
        return "(" + this.f8503a + ',' + this.f8504b + ')';
    }
}
