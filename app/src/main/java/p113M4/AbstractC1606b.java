package p113M4;

import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: M4.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1606b {
    /* JADX INFO: renamed from: a */
    static long m7526a(double d9) {
        AbstractC1315o.m5651e(m7527b(d9), "not a normal value");
        int exponent = Math.getExponent(d9);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d9) & 4503599627370495L;
        return exponent == -1023 ? jDoubleToRawLongBits << 1 : jDoubleToRawLongBits | 4503599627370496L;
    }

    /* JADX INFO: renamed from: b */
    static boolean m7527b(double d9) {
        return Math.getExponent(d9) <= 1023;
    }

    /* JADX INFO: renamed from: c */
    static boolean m7528c(double d9) {
        return Math.getExponent(d9) >= -1022;
    }

    /* JADX INFO: renamed from: d */
    static double m7529d(double d9) {
        return Double.longBitsToDouble((Double.doubleToRawLongBits(d9) & 4503599627370495L) | 4607182418800017408L);
    }
}
