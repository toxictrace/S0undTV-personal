package p419t1;

import p010B0.AbstractC0144e0;

/* JADX INFO: renamed from: t1.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC7305d {

    /* JADX INFO: renamed from: t1.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final long[] f31593a;

        /* JADX INFO: renamed from: b */
        public final int[] f31594b;

        /* JADX INFO: renamed from: c */
        public final int f31595c;

        /* JADX INFO: renamed from: d */
        public final long[] f31596d;

        /* JADX INFO: renamed from: e */
        public final int[] f31597e;

        /* JADX INFO: renamed from: f */
        public final long f31598f;

        /* JADX INFO: renamed from: g */
        public final long f31599g;

        private b(long[] jArr, int[] iArr, int i8, long[] jArr2, int[] iArr2, long j8, long j9) {
            this.f31593a = jArr;
            this.f31594b = iArr;
            this.f31595c = i8;
            this.f31596d = jArr2;
            this.f31597e = iArr2;
            this.f31598f = j8;
            this.f31599g = j9;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m34383a(int i8, long[] jArr, int[] iArr, long j8) {
        int[] iArr2 = iArr;
        int i9 = 1;
        int iMax = Math.max(1, 8192 / i8);
        int i10 = 0;
        int iM402k = 0;
        for (int i11 : iArr2) {
            iM402k += AbstractC0144e0.m402k(i11, iMax);
        }
        long[] jArr2 = new long[iM402k];
        int[] iArr3 = new int[iM402k];
        long[] jArr3 = new long[iM402k];
        int[] iArr4 = new int[iM402k];
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int iMax2 = 0;
        while (i10 < iArr2.length) {
            int i15 = iArr2[i10];
            long j9 = jArr[i10];
            while (i15 > 0) {
                int iMin = Math.min(iMax, i15);
                jArr2[i14] = j9;
                int i16 = i9;
                int i17 = i8 * iMin;
                iArr3[i14] = i17;
                i13 += i17;
                iMax2 = Math.max(iMax2, i17);
                jArr3[i14] = ((long) i12) * j8;
                iArr4[i14] = i16;
                j9 += (long) iArr3[i14];
                i12 += iMin;
                i15 -= iMin;
                i14++;
                iMax = iMax;
                i9 = i16;
            }
            i10++;
            iArr2 = iArr;
            i9 = i9;
        }
        return new b(jArr2, iArr3, iMax2, jArr3, iArr4, j8 * ((long) i12), i13);
    }
}
