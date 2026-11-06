package p084J2;

/* JADX INFO: renamed from: J2.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1266e {
    /* JADX INFO: renamed from: a */
    private static float m5451a(float f9) {
        return f9 <= 0.04045f ? f9 / 12.92f : (float) Math.pow((f9 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    /* JADX INFO: renamed from: b */
    private static float m5452b(float f9) {
        return f9 <= 0.0031308f ? f9 * 12.92f : (float) ((Math.pow(f9, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    /* JADX INFO: renamed from: c */
    public static int m5453c(float f9, int i8, int i9) {
        if (i8 == i9 || f9 <= 0.0f) {
            return i8;
        }
        if (f9 >= 1.0f) {
            return i9;
        }
        float f10 = ((i8 >> 24) & 255) / 255.0f;
        float fM5451a = m5451a(((i8 >> 16) & 255) / 255.0f);
        float fM5451a2 = m5451a(((i8 >> 8) & 255) / 255.0f);
        float fM5451a3 = m5451a((i8 & 255) / 255.0f);
        float fM5451a4 = m5451a(((i9 >> 16) & 255) / 255.0f);
        float f11 = f10 + (((((i9 >> 24) & 255) / 255.0f) - f10) * f9);
        float fM5451a5 = fM5451a2 + ((m5451a(((i9 >> 8) & 255) / 255.0f) - fM5451a2) * f9);
        float fM5451a6 = fM5451a3 + (f9 * (m5451a((i9 & 255) / 255.0f) - fM5451a3));
        return (Math.round(m5452b(fM5451a + ((fM5451a4 - fM5451a) * f9)) * 255.0f) << 16) | (Math.round(f11 * 255.0f) << 24) | (Math.round(m5452b(fM5451a5) * 255.0f) << 8) | Math.round(m5452b(fM5451a6) * 255.0f);
    }
}
