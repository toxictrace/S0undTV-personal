package p379o7;

import p305g7.AbstractC6232n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: o7.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6828y extends AbstractC6827x {
    /* JADX INFO: renamed from: s */
    public static Integer m32616s(String str) {
        AbstractC6232n.m31003e(str, "<this>");
        return m32617t(str, 10);
    }

    /* JADX INFO: renamed from: t */
    public static final Integer m32617t(String str, int i8) {
        boolean z8;
        int i9;
        int i10;
        AbstractC6232n.m31003e(str, "<this>");
        AbstractC6805b.m32564a(i8);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i11 = 0;
        char cCharAt = str.charAt(0);
        int i12 = -2147483647;
        if (AbstractC6232n.m31004f(cCharAt, 48) < 0) {
            i9 = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z8 = false;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                i12 = Integer.MIN_VALUE;
                z8 = true;
            }
        } else {
            z8 = false;
            i9 = 0;
        }
        int i13 = -59652323;
        while (i9 < length) {
            int iM32565b = AbstractC6805b.m32565b(str.charAt(i9), i8);
            if (iM32565b < 0) {
                return null;
            }
            if ((i11 < i13 && (i13 != -59652323 || i11 < (i13 = i12 / i8))) || (i10 = i11 * i8) < i12 + iM32565b) {
                return null;
            }
            i11 = i10 - iM32565b;
            i9++;
        }
        return z8 ? Integer.valueOf(i11) : Integer.valueOf(-i11);
    }

    /* JADX INFO: renamed from: u */
    public static Long m32618u(String str) {
        AbstractC6232n.m31003e(str, "<this>");
        return m32619v(str, 10);
    }

    /* JADX INFO: renamed from: v */
    public static final Long m32619v(String str, int i8) {
        boolean z8;
        AbstractC6232n.m31003e(str, "<this>");
        AbstractC6805b.m32564a(i8);
        int length = str.length();
        Long l8 = null;
        if (length == 0) {
            return null;
        }
        int i9 = 0;
        char cCharAt = str.charAt(0);
        long j8 = -9223372036854775807L;
        if (AbstractC6232n.m31004f(cCharAt, 48) < 0) {
            z8 = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z8 = false;
                i9 = 1;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                j8 = Long.MIN_VALUE;
                i9 = 1;
            }
        } else {
            z8 = false;
        }
        long j9 = 0;
        long j10 = -256204778801521550L;
        while (i9 < length) {
            int iM32565b = AbstractC6805b.m32565b(str.charAt(i9), i8);
            if (iM32565b < 0) {
                return l8;
            }
            if (j9 < j10) {
                if (j10 != -256204778801521550L) {
                    return l8;
                }
                j10 = j8 / ((long) i8);
                if (j9 < j10) {
                    return l8;
                }
            }
            Long l9 = l8;
            int i10 = i9;
            long j11 = j9 * ((long) i8);
            long j12 = iM32565b;
            if (j11 < j8 + j12) {
                return l9;
            }
            j9 = j11 - j12;
            i9 = i10 + 1;
            l8 = l9;
        }
        return z8 ? Long.valueOf(j9) : Long.valueOf(-j9);
    }
}
