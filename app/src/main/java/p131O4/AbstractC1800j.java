package p131O4;

import java.util.Arrays;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: O4.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1800j {

    /* JADX INFO: renamed from: O4.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a {

        /* JADX INFO: renamed from: a */
        private static final byte[] f7929a;

        static {
            byte[] bArr = new byte[128];
            Arrays.fill(bArr, (byte) -1);
            for (int i8 = 0; i8 < 10; i8++) {
                bArr[i8 + 48] = (byte) i8;
            }
            for (int i9 = 0; i9 < 26; i9++) {
                byte b9 = (byte) (i9 + 10);
                bArr[i9 + 65] = b9;
                bArr[i9 + 97] = b9;
            }
            f7929a = bArr;
        }

        /* JADX INFO: renamed from: a */
        static int m8584a(char c9) {
            if (c9 < 128) {
                return f7929a[c9];
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m8579a(long j8) {
        int i8 = (int) j8;
        AbstractC1315o.m5655i(j8 == ((long) i8), "the total number of elements (%s) in the arrays must fit in an int", j8);
        return i8;
    }

    /* JADX INFO: renamed from: b */
    public static long[] m8580b(long[]... jArr) {
        long length = 0;
        for (long[] jArr2 : jArr) {
            length += (long) jArr2.length;
        }
        long[] jArr3 = new long[m8579a(length)];
        int length2 = 0;
        for (long[] jArr4 : jArr) {
            System.arraycopy(jArr4, 0, jArr3, length2, jArr4.length);
            length2 += jArr4.length;
        }
        return jArr3;
    }

    /* JADX INFO: renamed from: c */
    public static int m8581c(long j8) {
        return (int) (j8 ^ (j8 >>> 32));
    }

    /* JADX INFO: renamed from: d */
    public static long m8582d(long... jArr) {
        AbstractC1315o.m5650d(jArr.length > 0);
        long j8 = jArr[0];
        for (int i8 = 1; i8 < jArr.length; i8++) {
            long j9 = jArr[i8];
            if (j9 > j8) {
                j8 = j9;
            }
        }
        return j8;
    }

    /* JADX INFO: renamed from: e */
    public static Long m8583e(String str, int i8) {
        if (((String) AbstractC1315o.m5662p(str)).isEmpty()) {
            return null;
        }
        if (i8 < 2 || i8 > 36) {
            throw new IllegalArgumentException("radix must be between MIN_RADIX and MAX_RADIX but was " + i8);
        }
        int i9 = str.charAt(0) == '-' ? 1 : 0;
        if (i9 == str.length()) {
            return null;
        }
        int i10 = i9 + 1;
        int iM8584a = a.m8584a(str.charAt(i9));
        if (iM8584a < 0 || iM8584a >= i8) {
            return null;
        }
        long j8 = -iM8584a;
        long j9 = i8;
        long j10 = Long.MIN_VALUE / j9;
        while (i10 < str.length()) {
            int i11 = i10 + 1;
            int iM8584a2 = a.m8584a(str.charAt(i10));
            if (iM8584a2 < 0 || iM8584a2 >= i8 || j8 < j10) {
                return null;
            }
            long j11 = j8 * j9;
            long j12 = iM8584a2;
            if (j11 < j12 - Long.MIN_VALUE) {
                return null;
            }
            j8 = j11 - j12;
            i10 = i11;
        }
        if (i9 != 0) {
            return Long.valueOf(j8);
        }
        if (j8 == Long.MIN_VALUE) {
            return null;
        }
        return Long.valueOf(-j8);
    }
}
