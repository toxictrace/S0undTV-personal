package org.joda.time.field;

import java.math.BigDecimal;
import java.math.RoundingMode;
import org.joda.time.DateTimeField;
import org.joda.time.DateTimeFieldType;
import org.joda.time.IllegalFieldValueException;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class FieldUtils {
    private FieldUtils() {
    }

    public static boolean equals(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    public static int getWrappedValue(int i8, int i9, int i10, int i11) {
        return getWrappedValue(i8 + i9, i10, i11);
    }

    public static int safeAdd(int i8, int i9) {
        int i10 = i8 + i9;
        if ((i8 ^ i10) >= 0 || (i8 ^ i9) < 0) {
            return i10;
        }
        throw new ArithmeticException("The calculation caused an overflow: " + i8 + " + " + i9);
    }

    public static long safeDivide(long j8, long j9) {
        if (j8 != Long.MIN_VALUE || j9 != -1) {
            return j8 / j9;
        }
        throw new ArithmeticException("Multiplication overflows a long: " + j8 + " / " + j9);
    }

    public static int safeMultiply(int i8, int i9) {
        long j8 = ((long) i8) * ((long) i9);
        if (j8 >= -2147483648L && j8 <= 2147483647L) {
            return (int) j8;
        }
        throw new ArithmeticException("Multiplication overflows an int: " + i8 + " * " + i9);
    }

    public static int safeMultiplyToInt(long j8, long j9) {
        return safeToInt(safeMultiply(j8, j9));
    }

    public static int safeNegate(int i8) {
        if (i8 != Integer.MIN_VALUE) {
            return -i8;
        }
        throw new ArithmeticException("Integer.MIN_VALUE cannot be negated");
    }

    public static long safeSubtract(long j8, long j9) {
        long j10 = j8 - j9;
        if ((j8 ^ j10) >= 0 || (j8 ^ j9) >= 0) {
            return j10;
        }
        throw new ArithmeticException("The calculation caused an overflow: " + j8 + " - " + j9);
    }

    public static int safeToInt(long j8) {
        if (-2147483648L <= j8 && j8 <= 2147483647L) {
            return (int) j8;
        }
        throw new ArithmeticException("Value cannot fit in an int: " + j8);
    }

    public static void verifyValueBounds(DateTimeField dateTimeField, int i8, int i9, int i10) {
        if (i8 < i9 || i8 > i10) {
            throw new IllegalFieldValueException(dateTimeField.getType(), Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i10));
        }
    }

    public static int getWrappedValue(int i8, int i9, int i10) {
        if (i9 >= i10) {
            throw new IllegalArgumentException("MIN > MAX");
        }
        int i11 = (i10 - i9) + 1;
        int i12 = i8 - i9;
        if (i12 >= 0) {
            return (i12 % i11) + i9;
        }
        int i13 = (-i12) % i11;
        return i13 == 0 ? i9 : (i11 - i13) + i9;
    }

    public static long safeAdd(long j8, long j9) {
        long j10 = j8 + j9;
        if ((j8 ^ j10) >= 0 || (j8 ^ j9) < 0) {
            return j10;
        }
        throw new ArithmeticException("The calculation caused an overflow: " + j8 + " + " + j9);
    }

    public static long safeMultiply(long j8, int i8) {
        if (i8 == -1) {
            if (j8 != Long.MIN_VALUE) {
                return -j8;
            }
            throw new ArithmeticException("Multiplication overflows a long: " + j8 + " * " + i8);
        }
        if (i8 == 0) {
            return 0L;
        }
        if (i8 == 1) {
            return j8;
        }
        long j9 = i8;
        long j10 = j8 * j9;
        if (j10 / j9 == j8) {
            return j10;
        }
        throw new ArithmeticException("Multiplication overflows a long: " + j8 + " * " + i8);
    }

    public static long safeDivide(long j8, long j9, RoundingMode roundingMode) {
        if (j8 == Long.MIN_VALUE && j9 == -1) {
            throw new ArithmeticException("Multiplication overflows a long: " + j8 + " / " + j9);
        }
        return new BigDecimal(j8).divide(new BigDecimal(j9), roundingMode).longValue();
    }

    public static void verifyValueBounds(DateTimeFieldType dateTimeFieldType, int i8, int i9, int i10) {
        if (i8 < i9 || i8 > i10) {
            throw new IllegalFieldValueException(dateTimeFieldType, Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i10));
        }
    }

    public static long safeMultiply(long j8, long j9) {
        if (j9 == 1) {
            return j8;
        }
        if (j8 == 1) {
            return j9;
        }
        if (j8 == 0 || j9 == 0) {
            return 0L;
        }
        long j10 = j8 * j9;
        if (j10 / j9 == j8 && ((j8 != Long.MIN_VALUE || j9 != -1) && (j9 != Long.MIN_VALUE || j8 != -1))) {
            return j10;
        }
        throw new ArithmeticException("Multiplication overflows a long: " + j8 + " * " + j9);
    }

    public static void verifyValueBounds(String str, int i8, int i9, int i10) {
        if (i8 < i9 || i8 > i10) {
            throw new IllegalFieldValueException(str, Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i10));
        }
    }
}
