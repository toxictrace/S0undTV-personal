package p045F;

import android.graphics.Color;
import p054G.AbstractC0577c;

/* JADX INFO: renamed from: F.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0437b {

    /* JADX INFO: renamed from: a */
    static final float[][] f1782a = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};

    /* JADX INFO: renamed from: b */
    static final float[][] f1783b = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};

    /* JADX INFO: renamed from: c */
    static final float[] f1784c = {95.047f, 100.0f, 108.883f};

    /* JADX INFO: renamed from: d */
    static final float[][] f1785d = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};

    /* JADX INFO: renamed from: a */
    static int m2003a(float f9) {
        if (f9 < 1.0f) {
            return -16777216;
        }
        if (f9 > 99.0f) {
            return -1;
        }
        float f10 = (f9 + 16.0f) / 116.0f;
        float f11 = f9 > 8.0f ? f10 * f10 * f10 : f9 / 903.2963f;
        float f12 = f10 * f10 * f10;
        boolean z8 = f12 > 0.008856452f;
        float f13 = z8 ? f12 : ((f10 * 116.0f) - 16.0f) / 903.2963f;
        if (!z8) {
            f12 = ((f10 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = f1784c;
        return AbstractC0577c.m2704c(f13 * fArr[0], f11 * fArr[1], f12 * fArr[2]);
    }

    /* JADX INFO: renamed from: b */
    static float m2004b(int i8) {
        return m2005c(m2009g(i8));
    }

    /* JADX INFO: renamed from: c */
    static float m2005c(float f9) {
        float f10 = f9 / 100.0f;
        return f10 <= 0.008856452f ? f10 * 903.2963f : (((float) Math.cbrt(f10)) * 116.0f) - 16.0f;
    }

    /* JADX INFO: renamed from: d */
    static float m2006d(float f9, float f10, float f11) {
        return f9 + ((f10 - f9) * f11);
    }

    /* JADX INFO: renamed from: e */
    static float m2007e(int i8) {
        float f9 = i8 / 255.0f;
        return (f9 <= 0.04045f ? f9 / 12.92f : (float) Math.pow((f9 + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    /* JADX INFO: renamed from: f */
    static void m2008f(int i8, float[] fArr) {
        float fM2007e = m2007e(Color.red(i8));
        float fM2007e2 = m2007e(Color.green(i8));
        float fM2007e3 = m2007e(Color.blue(i8));
        float[][] fArr2 = f1785d;
        float[] fArr3 = fArr2[0];
        fArr[0] = (fArr3[0] * fM2007e) + (fArr3[1] * fM2007e2) + (fArr3[2] * fM2007e3);
        float[] fArr4 = fArr2[1];
        fArr[1] = (fArr4[0] * fM2007e) + (fArr4[1] * fM2007e2) + (fArr4[2] * fM2007e3);
        float[] fArr5 = fArr2[2];
        fArr[2] = (fM2007e * fArr5[0]) + (fM2007e2 * fArr5[1]) + (fM2007e3 * fArr5[2]);
    }

    /* JADX INFO: renamed from: g */
    static float m2009g(int i8) {
        float fM2007e = m2007e(Color.red(i8));
        float fM2007e2 = m2007e(Color.green(i8));
        float fM2007e3 = m2007e(Color.blue(i8));
        float[] fArr = f1785d[1];
        return (fM2007e * fArr[0]) + (fM2007e2 * fArr[1]) + (fM2007e3 * fArr[2]);
    }

    /* JADX INFO: renamed from: h */
    static float m2010h(float f9) {
        return (f9 > 8.0f ? (float) Math.pow((((double) f9) + 16.0d) / 116.0d, 3.0d) : f9 / 903.2963f) * 100.0f;
    }
}
