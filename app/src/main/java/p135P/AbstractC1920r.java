package p135P;

import android.os.Build;
import android.view.Display;

/* JADX INFO: renamed from: P.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1920r {
    /* JADX INFO: renamed from: a */
    public static C1859O m9224a(Display display, int i8) {
        if (Build.VERSION.SDK_INT >= 31) {
            return C1859O.m8911d(display.getRoundedCorner(i8));
        }
        return null;
    }
}
