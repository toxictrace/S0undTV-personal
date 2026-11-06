package p213X5;

/* JADX INFO: renamed from: X5.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2867a {
    /* JADX INFO: renamed from: a */
    public static float m13409a(float f9, float f10, float f11, float f12) {
        double d9 = f9 - f11;
        double d10 = f10 - f12;
        return (float) Math.sqrt((d9 * d9) + (d10 * d10));
    }

    /* JADX INFO: renamed from: b */
    public static float m13410b(int i8, int i9, int i10, int i11) {
        double d9 = i8 - i10;
        double d10 = i9 - i11;
        return (float) Math.sqrt((d9 * d9) + (d10 * d10));
    }

    /* JADX INFO: renamed from: c */
    public static int m13411c(float f9) {
        return (int) (f9 + (f9 < 0.0f ? -0.5f : 0.5f));
    }

    /* JADX INFO: renamed from: d */
    public static int m13412d(int[] iArr) {
        int i8 = 0;
        for (int i9 : iArr) {
            i8 += i9;
        }
        return i8;
    }
}
