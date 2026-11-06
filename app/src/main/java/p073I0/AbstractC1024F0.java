package p073I0;

import android.os.Build;

/* JADX INFO: renamed from: I0.F0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1024F0 {
    /* JADX INFO: renamed from: a */
    public static boolean m4532a(int i8) {
        if (i8 == 8 || i8 == 7) {
            return true;
        }
        int i9 = Build.VERSION.SDK_INT;
        if (i9 < 31 || !(i8 == 26 || i8 == 27)) {
            return i9 >= 33 && i8 == 30;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m4533b(int i8) {
        return i8 == 1;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m4534c(int i8) {
        return i8 == 2;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m4535d(int i8) {
        return i8 == 10;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m4536e(int i8) {
        return Build.VERSION.SDK_INT >= 31 && i8 == 29;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m4537f(int i8) {
        if (i8 == 11 || i8 == 12) {
            return true;
        }
        return Build.VERSION.SDK_INT >= 31 && i8 == 22;
    }
}
