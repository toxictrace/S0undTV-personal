package p010B0;

/* JADX INFO: renamed from: B0.J */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0119J {
    /* JADX INFO: renamed from: a */
    public static int m191a(int i8, int i9) {
        for (int i10 = 1; i10 <= 2; i10++) {
            int i11 = (i8 + i10) % 3;
            if (m192b(i11, i9)) {
                return i11;
            }
        }
        return i8;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m192b(int i8, int i9) {
        if (i8 == 0) {
            return true;
        }
        if (i8 != 1) {
            return i8 == 2 && (i9 & 2) != 0;
        }
        return (i9 & 1) != 0;
    }
}
