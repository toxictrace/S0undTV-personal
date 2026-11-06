package p417t;

import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: t.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7295a {

    /* JADX INFO: renamed from: a */
    public static final int[] f31525a = new int[0];

    /* JADX INFO: renamed from: b */
    public static final long[] f31526b = new long[0];

    /* JADX INFO: renamed from: c */
    public static final Object[] f31527c = new Object[0];

    /* JADX INFO: renamed from: a */
    public static final int m34299a(int[] iArr, int i8, int i9) {
        AbstractC6232n.m31003e(iArr, "array");
        int i10 = i8 - 1;
        int i11 = 0;
        while (i11 <= i10) {
            int i12 = (i11 + i10) >>> 1;
            int i13 = iArr[i12];
            if (i13 < i9) {
                i11 = i12 + 1;
            } else {
                if (i13 <= i9) {
                    return i12;
                }
                i10 = i12 - 1;
            }
        }
        return ~i11;
    }

    /* JADX INFO: renamed from: b */
    public static final int m34300b(long[] jArr, int i8, long j8) {
        AbstractC6232n.m31003e(jArr, "array");
        int i9 = i8 - 1;
        int i10 = 0;
        while (i10 <= i9) {
            int i11 = (i10 + i9) >>> 1;
            long j9 = jArr[i11];
            if (j9 < j8) {
                i10 = i11 + 1;
            } else {
                if (j9 <= j8) {
                    return i11;
                }
                i9 = i11 - 1;
            }
        }
        return ~i10;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m34301c(Object obj, Object obj2) {
        return AbstractC6232n.m30999a(obj, obj2);
    }

    /* JADX INFO: renamed from: d */
    public static final int m34302d(int i8) {
        for (int i9 = 4; i9 < 32; i9++) {
            int i10 = (1 << i9) - 12;
            if (i8 <= i10) {
                return i10;
            }
        }
        return i8;
    }

    /* JADX INFO: renamed from: e */
    public static final int m34303e(int i8) {
        return m34302d(i8 * 4) / 4;
    }

    /* JADX INFO: renamed from: f */
    public static final int m34304f(int i8) {
        return m34302d(i8 * 8) / 8;
    }
}
