package p054G;

import android.graphics.Color;

/* JADX INFO: renamed from: G.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0577c {

    /* JADX INFO: renamed from: a */
    private static final ThreadLocal f2444a = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    public static void m2702a(int i8, int i9, int i10, float[] fArr) {
        float f9;
        float fAbs;
        float f10 = i8 / 255.0f;
        float f11 = i9 / 255.0f;
        float f12 = i10 / 255.0f;
        float fMax = Math.max(f10, Math.max(f11, f12));
        float fMin = Math.min(f10, Math.min(f11, f12));
        float f13 = fMax - fMin;
        float f14 = (fMax + fMin) / 2.0f;
        if (fMax == fMin) {
            f9 = 0.0f;
            fAbs = 0.0f;
        } else {
            if (fMax == f10) {
                f9 = ((f11 - f12) / f13) % 6.0f;
            } else {
                f9 = fMax == f11 ? ((f12 - f10) / f13) + 2.0f : 4.0f + ((f10 - f11) / f13);
            }
            fAbs = f13 / (1.0f - Math.abs((2.0f * f14) - 1.0f));
        }
        float f15 = (f9 * 60.0f) % 360.0f;
        if (f15 < 0.0f) {
            f15 += 360.0f;
        }
        fArr[0] = m2714m(f15, 0.0f, 360.0f);
        fArr[1] = m2714m(fAbs, 0.0f, 1.0f);
        fArr[2] = m2714m(f14, 0.0f, 1.0f);
    }

    /* JADX INFO: renamed from: b */
    public static void m2703b(int i8, int i9, int i10, double[] dArr) {
        if (dArr.length != 3) {
            throw new IllegalArgumentException("outXyz must have a length of 3.");
        }
        double d9 = ((double) i8) / 255.0d;
        double dPow = d9 < 0.04045d ? d9 / 12.92d : Math.pow((d9 + 0.055d) / 1.055d, 2.4d);
        double d10 = ((double) i9) / 255.0d;
        double dPow2 = d10 < 0.04045d ? d10 / 12.92d : Math.pow((d10 + 0.055d) / 1.055d, 2.4d);
        double d11 = ((double) i10) / 255.0d;
        double dPow3 = d11 < 0.04045d ? d11 / 12.92d : Math.pow((d11 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.4124d * dPow) + (0.3576d * dPow2) + (0.1805d * dPow3)) * 100.0d;
        dArr[1] = ((0.2126d * dPow) + (0.7152d * dPow2) + (0.0722d * dPow3)) * 100.0d;
        dArr[2] = ((dPow * 0.0193d) + (dPow2 * 0.1192d) + (dPow3 * 0.9505d)) * 100.0d;
    }

    /* JADX INFO: renamed from: c */
    public static int m2704c(double d9, double d10, double d11) {
        double d12 = (((3.2406d * d9) + ((-1.5372d) * d10)) + ((-0.4986d) * d11)) / 100.0d;
        double d13 = ((((-0.9689d) * d9) + (1.8758d * d10)) + (0.0415d * d11)) / 100.0d;
        double d14 = (((0.0557d * d9) + ((-0.204d) * d10)) + (1.057d * d11)) / 100.0d;
        return Color.rgb(m2715n((int) Math.round((d12 > 0.0031308d ? (Math.pow(d12, 0.4166666666666667d) * 1.055d) - 0.055d : d12 * 12.92d) * 255.0d), 0, 255), m2715n((int) Math.round((d13 > 0.0031308d ? (Math.pow(d13, 0.4166666666666667d) * 1.055d) - 0.055d : d13 * 12.92d) * 255.0d), 0, 255), m2715n((int) Math.round((d14 > 0.0031308d ? (Math.pow(d14, 0.4166666666666667d) * 1.055d) - 0.055d : d14 * 12.92d) * 255.0d), 0, 255));
    }

    /* JADX INFO: renamed from: d */
    public static int m2705d(int i8, int i9, float f9) {
        float f10 = 1.0f - f9;
        return Color.argb((int) ((Color.alpha(i8) * f10) + (Color.alpha(i9) * f9)), (int) ((Color.red(i8) * f10) + (Color.red(i9) * f9)), (int) ((Color.green(i8) * f10) + (Color.green(i9) * f9)), (int) ((Color.blue(i8) * f10) + (Color.blue(i9) * f9)));
    }

    /* JADX INFO: renamed from: e */
    public static double m2706e(int i8, int i9) {
        if (Color.alpha(i9) != 255) {
            throw new IllegalArgumentException("background can not be translucent: #" + Integer.toHexString(i9));
        }
        if (Color.alpha(i8) < 255) {
            i8 = m2712k(i8, i9);
        }
        double dM2707f = m2707f(i8) + 0.05d;
        double dM2707f2 = m2707f(i9) + 0.05d;
        return Math.max(dM2707f, dM2707f2) / Math.min(dM2707f, dM2707f2);
    }

    /* JADX INFO: renamed from: f */
    public static double m2707f(int i8) {
        double[] dArrM2716o = m2716o();
        m2710i(i8, dArrM2716o);
        return dArrM2716o[1] / 100.0d;
    }

    /* JADX INFO: renamed from: g */
    public static int m2708g(int i8, int i9, float f9) {
        int i10 = 255;
        if (Color.alpha(i9) != 255) {
            throw new IllegalArgumentException("background can not be translucent: #" + Integer.toHexString(i9));
        }
        double d9 = f9;
        if (m2706e(m2717p(i8, 255), i9) < d9) {
            return -1;
        }
        int i11 = 0;
        for (int i12 = 0; i12 <= 10 && i10 - i11 > 1; i12++) {
            int i13 = (i11 + i10) / 2;
            if (m2706e(m2717p(i8, i13), i9) < d9) {
                i11 = i13;
            } else {
                i10 = i13;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: h */
    public static void m2709h(int i8, float[] fArr) {
        m2702a(Color.red(i8), Color.green(i8), Color.blue(i8), fArr);
    }

    /* JADX INFO: renamed from: i */
    public static void m2710i(int i8, double[] dArr) {
        m2703b(Color.red(i8), Color.green(i8), Color.blue(i8), dArr);
    }

    /* JADX INFO: renamed from: j */
    private static int m2711j(int i8, int i9) {
        return 255 - (((255 - i9) * (255 - i8)) / 255);
    }

    /* JADX INFO: renamed from: k */
    public static int m2712k(int i8, int i9) {
        int iAlpha = Color.alpha(i9);
        int iAlpha2 = Color.alpha(i8);
        int iM2711j = m2711j(iAlpha2, iAlpha);
        return Color.argb(iM2711j, m2713l(Color.red(i8), iAlpha2, Color.red(i9), iAlpha, iM2711j), m2713l(Color.green(i8), iAlpha2, Color.green(i9), iAlpha, iM2711j), m2713l(Color.blue(i8), iAlpha2, Color.blue(i9), iAlpha, iM2711j));
    }

    /* JADX INFO: renamed from: l */
    private static int m2713l(int i8, int i9, int i10, int i11, int i12) {
        if (i12 == 0) {
            return 0;
        }
        return (((i8 * 255) * i9) + ((i10 * i11) * (255 - i9))) / (i12 * 255);
    }

    /* JADX INFO: renamed from: m */
    private static float m2714m(float f9, float f10, float f11) {
        return f9 < f10 ? f10 : Math.min(f9, f11);
    }

    /* JADX INFO: renamed from: n */
    private static int m2715n(int i8, int i9, int i10) {
        return i8 < i9 ? i9 : Math.min(i8, i10);
    }

    /* JADX INFO: renamed from: o */
    private static double[] m2716o() {
        ThreadLocal threadLocal = f2444a;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr != null) {
            return dArr;
        }
        double[] dArr2 = new double[3];
        threadLocal.set(dArr2);
        return dArr2;
    }

    /* JADX INFO: renamed from: p */
    public static int m2717p(int i8, int i9) {
        if (i9 < 0 || i9 > 255) {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
        return (i8 & 16777215) | (i9 << 24);
    }
}
