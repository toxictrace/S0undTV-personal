package p014B4;

/* JADX INFO: renamed from: B4.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0186a {
    /* JADX INFO: renamed from: a */
    public static boolean m729a(float[] fArr) {
        if (fArr.length <= 1) {
            return true;
        }
        float f9 = fArr[0];
        for (int i8 = 1; i8 < fArr.length; i8++) {
            if (fArr[i8] != f9) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static float m730b(float f9, float f10, float f11, float f12) {
        return (float) Math.hypot(f11 - f9, f12 - f10);
    }
}
