package p352l7;

import p305g7.AbstractC6232n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: l7.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6586f extends AbstractC6585e {
    /* JADX INFO: renamed from: b */
    public static int m32088b(int i8, int i9) {
        return i8 < i9 ? i9 : i8;
    }

    /* JADX INFO: renamed from: c */
    public static long m32089c(long j8, long j9) {
        return j8 < j9 ? j9 : j8;
    }

    /* JADX INFO: renamed from: d */
    public static int m32090d(int i8, int i9) {
        return i8 > i9 ? i9 : i8;
    }

    /* JADX INFO: renamed from: e */
    public static long m32091e(long j8, long j9) {
        return j8 > j9 ? j9 : j8;
    }

    /* JADX INFO: renamed from: f */
    public static float m32092f(float f9, float f10, float f11) {
        if (f10 <= f11) {
            if (f9 < f10) {
                return f10;
            }
            return f9 > f11 ? f11 : f9;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f11 + " is less than minimum " + f10 + '.');
    }

    /* JADX INFO: renamed from: g */
    public static int m32093g(int i8, int i9, int i10) {
        if (i9 <= i10) {
            if (i8 < i9) {
                return i9;
            }
            return i8 > i10 ? i10 : i8;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i10 + " is less than minimum " + i9 + '.');
    }

    /* JADX INFO: renamed from: h */
    public static long m32094h(long j8, long j9, long j10) {
        if (j9 <= j10) {
            if (j8 < j9) {
                return j9;
            }
            return j8 > j10 ? j10 : j8;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j10 + " is less than minimum " + j9 + '.');
    }

    /* JADX INFO: renamed from: i */
    public static C6581a m32095i(int i8, int i9) {
        return C6581a.f28897q.m32082a(i8, i9, -1);
    }

    /* JADX INFO: renamed from: j */
    public static C6581a m32096j(C6581a c6581a, int i8) {
        AbstractC6232n.m31003e(c6581a, "<this>");
        AbstractC6585e.m32087a(i8 > 0, Integer.valueOf(i8));
        C6581a.a aVar = C6581a.f28897q;
        int iM32078b = c6581a.m32078b();
        int iM32079d = c6581a.m32079d();
        if (c6581a.m32080e() <= 0) {
            i8 = -i8;
        }
        return aVar.m32082a(iM32078b, iM32079d, i8);
    }

    /* JADX INFO: renamed from: k */
    public static C6583c m32097k(int i8, int i9) {
        return i9 <= Integer.MIN_VALUE ? C6583c.f28905r.m32086a() : new C6583c(i8, i9 - 1);
    }
}
