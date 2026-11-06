package p113M4;

import java.math.RoundingMode;

/* JADX INFO: renamed from: M4.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1609e {
    /* JADX INFO: renamed from: a */
    static void m7542a(boolean z8, double d9, RoundingMode roundingMode) {
        if (z8) {
            return;
        }
        throw new ArithmeticException("rounded value is out of range for input " + d9 + " and rounding mode " + roundingMode);
    }

    /* JADX INFO: renamed from: b */
    static void m7543b(boolean z8, String str, int i8, int i9) {
        if (z8) {
            return;
        }
        throw new ArithmeticException("overflow: " + str + "(" + i8 + ", " + i9 + ")");
    }

    /* JADX INFO: renamed from: c */
    static void m7544c(boolean z8, String str, long j8, long j9) {
        if (z8) {
            return;
        }
        throw new ArithmeticException("overflow: " + str + "(" + j8 + ", " + j9 + ")");
    }

    /* JADX INFO: renamed from: d */
    static double m7545d(String str, double d9) {
        if (d9 >= 0.0d) {
            return d9;
        }
        throw new IllegalArgumentException(str + " (" + d9 + ") must be >= 0");
    }

    /* JADX INFO: renamed from: e */
    static long m7546e(String str, long j8) {
        if (j8 >= 0) {
            return j8;
        }
        throw new IllegalArgumentException(str + " (" + j8 + ") must be >= 0");
    }

    /* JADX INFO: renamed from: f */
    static int m7547f(String str, int i8) {
        if (i8 > 0) {
            return i8;
        }
        throw new IllegalArgumentException(str + " (" + i8 + ") must be > 0");
    }

    /* JADX INFO: renamed from: g */
    static void m7548g(boolean z8) {
        if (!z8) {
            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
        }
    }
}
