package p342k6;

import java.lang.reflect.Array;
import p213X5.AbstractC2867a;
import p333j6.AbstractC6496a;

/* JADX INFO: renamed from: k6.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC6547i {

    /* JADX INFO: renamed from: a */
    private static final float[][] f28844a = (float[][]) Array.newInstance((Class<?>) Float.TYPE, AbstractC6496a.f28666b.length, 8);

    static {
        int i8;
        int i9 = 0;
        while (true) {
            int[] iArr = AbstractC6496a.f28666b;
            if (i9 >= iArr.length) {
                return;
            }
            int i10 = iArr[i9];
            int i11 = i10 & 1;
            int i12 = 0;
            while (i12 < 8) {
                float f9 = 0.0f;
                while (true) {
                    i8 = i10 & 1;
                    if (i8 == i11) {
                        f9 += 1.0f;
                        i10 >>= 1;
                    }
                }
                f28844a[i9][7 - i12] = f9 / 17.0f;
                i12++;
                i11 = i8;
            }
            i9++;
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m31989a(int[] iArr) {
        long j8 = 0;
        for (int i8 = 0; i8 < iArr.length; i8++) {
            for (int i9 = 0; i9 < iArr[i8]; i9++) {
                int i10 = 1;
                long j9 = j8 << 1;
                if (i8 % 2 != 0) {
                    i10 = 0;
                }
                j8 = j9 | ((long) i10);
            }
        }
        return (int) j8;
    }

    /* JADX INFO: renamed from: b */
    private static int m31990b(int[] iArr) {
        int iM13412d = AbstractC2867a.m13412d(iArr);
        float[] fArr = new float[8];
        if (iM13412d > 1) {
            for (int i8 = 0; i8 < 8; i8++) {
                fArr[i8] = iArr[i8] / iM13412d;
            }
        }
        float f9 = Float.MAX_VALUE;
        int i9 = -1;
        int i10 = 0;
        while (true) {
            float[][] fArr2 = f28844a;
            if (i10 >= fArr2.length) {
                return i9;
            }
            float[] fArr3 = fArr2[i10];
            float f10 = 0.0f;
            for (int i11 = 0; i11 < 8; i11++) {
                float f11 = fArr3[i11] - fArr[i11];
                f10 += f11 * f11;
                if (f10 >= f9) {
                    break;
                }
            }
            if (f10 < f9) {
                i9 = AbstractC6496a.f28666b[i10];
                f9 = f10;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: c */
    private static int m31991c(int[] iArr) {
        int iM31989a = m31989a(iArr);
        if (AbstractC6496a.m31816a(iM31989a) == -1) {
            return -1;
        }
        return iM31989a;
    }

    /* JADX INFO: renamed from: d */
    static int m31992d(int[] iArr) {
        int iM31991c = m31991c(m31993e(iArr));
        return iM31991c != -1 ? iM31991c : m31990b(iArr);
    }

    /* JADX INFO: renamed from: e */
    private static int[] m31993e(int[] iArr) {
        float fM13412d = AbstractC2867a.m13412d(iArr);
        int[] iArr2 = new int[8];
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < 17; i10++) {
            float f9 = (fM13412d / 34.0f) + ((i10 * fM13412d) / 17.0f);
            int i11 = iArr[i9];
            if (i8 + i11 <= f9) {
                i8 += i11;
                i9++;
            }
            iArr2[i9] = iArr2[i9] + 1;
        }
        return iArr2;
    }
}
