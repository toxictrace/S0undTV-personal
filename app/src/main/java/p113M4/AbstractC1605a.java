package p113M4;

import java.math.RoundingMode;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: M4.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1605a {

    /* JADX INFO: renamed from: a */
    private static final double f6929a = Math.log(2.0d);

    /* JADX INFO: renamed from: b */
    static final double[] f6930b = {1.0d, 2.0922789888E13d, 2.631308369336935E35d, 1.2413915592536073E61d, 1.2688693218588417E89d, 7.156945704626381E118d, 9.916779348709496E149d, 1.974506857221074E182d, 3.856204823625804E215d, 5.5502938327393044E249d, 4.7147236359920616E284d};

    /* JADX INFO: renamed from: M4.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f6931a;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            f6931a = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6931a[RoundingMode.FLOOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6931a[RoundingMode.CEILING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6931a[RoundingMode.DOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6931a[RoundingMode.UP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6931a[RoundingMode.HALF_EVEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6931a[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6931a[RoundingMode.HALF_DOWN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m7520a(double d9, double d10, double d11) {
        AbstractC1609e.m7545d("tolerance", d11);
        if (Math.copySign(d9 - d10, 1.0d) <= d11 || d9 == d10) {
            return true;
        }
        return Double.isNaN(d9) && Double.isNaN(d10);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m7521b(double d9) {
        if (AbstractC1606b.m7527b(d9)) {
            return d9 == 0.0d || 52 - Long.numberOfTrailingZeros(AbstractC1606b.m7526a(d9)) <= Math.getExponent(d9);
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m7522c(double d9) {
        if (d9 > 0.0d && AbstractC1606b.m7527b(d9)) {
            long jM7526a = AbstractC1606b.m7526a(d9);
            if ((jM7526a & (jM7526a - 1)) == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x006a  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public static int m7523d(double d9, RoundingMode roundingMode) {
        boolean zM7522c;
        boolean z8 = false;
        AbstractC1315o.m5651e(d9 > 0.0d && AbstractC1606b.m7527b(d9), "x must be positive and finite");
        int exponent = Math.getExponent(d9);
        if (!AbstractC1606b.m7528c(d9)) {
            return m7523d(d9 * 4.503599627370496E15d, roundingMode) - 52;
        }
        switch (a.f6931a[roundingMode.ordinal()]) {
            case 1:
                AbstractC1609e.m7548g(m7522c(d9));
                if (z8) {
                    return exponent + 1;
                }
                return exponent;
            case 2:
                if (z8) {
                    return exponent + 1;
                }
                return exponent;
            case 3:
                z8 = !m7522c(d9);
                if (z8) {
                    return exponent + 1;
                }
                return exponent;
            case 4:
                z8 = exponent < 0;
                zM7522c = m7522c(d9);
                z8 &= !zM7522c;
                if (z8) {
                    return exponent + 1;
                }
                return exponent;
            case 5:
                z8 = exponent >= 0;
                zM7522c = m7522c(d9);
                z8 &= !zM7522c;
                if (z8) {
                    return exponent + 1;
                }
                return exponent;
            case 6:
            case 7:
            case 8:
                double dM7529d = AbstractC1606b.m7529d(d9);
                if (dM7529d * dM7529d > 2.0d) {
                    z8 = true;
                }
                if (z8) {
                    return exponent + 1;
                }
                return exponent;
            default:
                throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: e */
    static double m7524e(double d9, RoundingMode roundingMode) {
        if (!AbstractC1606b.m7527b(d9)) {
            throw new ArithmeticException("input is infinite or NaN");
        }
        switch (a.f6931a[roundingMode.ordinal()]) {
            case 1:
                AbstractC1609e.m7548g(m7521b(d9));
                return d9;
            case 2:
                return (d9 >= 0.0d || m7521b(d9)) ? d9 : ((long) d9) - 1;
            case 3:
                return (d9 <= 0.0d || m7521b(d9)) ? d9 : ((long) d9) + 1;
            case 4:
                return d9;
            case 5:
                if (m7521b(d9)) {
                    return d9;
                }
                return ((long) d9) + ((long) (d9 > 0.0d ? 1 : -1));
            case 6:
                return Math.rint(d9);
            case 7:
                double dRint = Math.rint(d9);
                return Math.abs(d9 - dRint) == 0.5d ? d9 + Math.copySign(0.5d, d9) : dRint;
            case 8:
                double dRint2 = Math.rint(d9);
                return Math.abs(d9 - dRint2) == 0.5d ? d9 : dRint2;
            default:
                throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: f */
    public static long m7525f(double d9, RoundingMode roundingMode) {
        double dM7524e = m7524e(d9, roundingMode);
        AbstractC1609e.m7542a(((-9.223372036854776E18d) - dM7524e < 1.0d) & (dM7524e < 9.223372036854776E18d), d9, roundingMode);
        return (long) dM7524e;
    }
}
