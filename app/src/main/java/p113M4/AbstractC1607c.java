package p113M4;

import java.math.RoundingMode;
import org.joda.time.DateTimeConstants;
import p086J4.AbstractC1315o;
import p131O4.AbstractC1798h;

/* JADX INFO: renamed from: M4.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1607c {

    /* JADX INFO: renamed from: a */
    static final byte[] f6932a = {9, 9, 9, 8, 8, 8, 7, 7, 7, 6, 6, 6, 6, 5, 5, 5, 4, 4, 4, 3, 3, 3, 3, 2, 2, 2, 1, 1, 1, 0, 0, 0, 0};

    /* JADX INFO: renamed from: b */
    static final int[] f6933b = {1, 10, 100, DateTimeConstants.MILLIS_PER_SECOND, 10000, 100000, 1000000, 10000000, 100000000, 1000000000};

    /* JADX INFO: renamed from: c */
    static final int[] f6934c = {3, 31, 316, 3162, 31622, 316227, 3162277, 31622776, 316227766, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: d */
    private static final int[] f6935d = {1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880, 3628800, 39916800, 479001600};

    /* JADX INFO: renamed from: e */
    static int[] f6936e = {Integer.MAX_VALUE, Integer.MAX_VALUE, 65536, 2345, 477, 193, 110, 75, 58, 49, 43, 39, 37, 35, 34, 34, 33};

    /* JADX INFO: renamed from: M4.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f6937a;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            f6937a = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6937a[RoundingMode.DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6937a[RoundingMode.FLOOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6937a[RoundingMode.UP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6937a[RoundingMode.CEILING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6937a[RoundingMode.HALF_DOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6937a[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6937a[RoundingMode.HALF_EVEN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m7530a(int i8, int i9) {
        long j8 = ((long) i8) + ((long) i9);
        int i10 = (int) j8;
        AbstractC1609e.m7543b(j8 == ((long) i10), "checkedAdd", i8, i9);
        return i10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: b */
    public static int m7531b(int i8, int i9, RoundingMode roundingMode) {
        AbstractC1315o.m5662p(roundingMode);
        if (i9 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i10 = i8 / i9;
        int i11 = i8 - (i9 * i10);
        if (i11 == 0) {
            return i10;
        }
        int i12 = ((i8 ^ i9) >> 31) | 1;
        switch (a.f6937a[roundingMode.ordinal()]) {
            case 1:
                AbstractC1609e.m7548g(i11 == 0);
                return i10;
            case 2:
                return i10;
            case 3:
                if (i12 >= 0) {
                    return i10;
                }
                return i10 + i12;
            case 4:
                return i10 + i12;
            case 5:
                if (i12 <= 0) {
                    return i10;
                }
                return i10 + i12;
            case 6:
            case 7:
            case 8:
                int iAbs = Math.abs(i11);
                int iAbs2 = iAbs - (Math.abs(i9) - iAbs);
                if (iAbs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP) {
                        if (!((roundingMode == RoundingMode.HALF_EVEN) & ((i10 & 1) != 0))) {
                            return i10;
                        }
                    }
                } else if (iAbs2 <= 0) {
                    return i10;
                }
                return i10 + i12;
            default:
                throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m7532c(int i8) {
        return (i8 > 0) & ((i8 & (i8 + (-1))) == 0);
    }

    /* JADX INFO: renamed from: d */
    static int m7533d(int i8, int i9) {
        return (~(~(i8 - i9))) >>> 31;
    }

    /* JADX INFO: renamed from: e */
    public static int m7534e(int i8, RoundingMode roundingMode) {
        AbstractC1609e.m7547f("x", i8);
        switch (a.f6937a[roundingMode.ordinal()]) {
            case 1:
                AbstractC1609e.m7548g(m7532c(i8));
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 32 - Integer.numberOfLeadingZeros(i8 - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i8);
                return (31 - iNumberOfLeadingZeros) + m7533d((-1257966797) >>> iNumberOfLeadingZeros, i8);
            default:
                throw new AssertionError();
        }
        return 31 - Integer.numberOfLeadingZeros(i8);
    }

    /* JADX INFO: renamed from: f */
    public static int m7535f(int i8, int i9) {
        return AbstractC1798h.m8571n(((long) i8) * ((long) i9));
    }
}
