package p135P;

import android.graphics.Rect;
import android.view.Gravity;

/* JADX INFO: renamed from: P.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1928v {
    /* JADX INFO: renamed from: a */
    public static void m9241a(int i8, int i9, int i10, Rect rect, Rect rect2, int i11) {
        Gravity.apply(i8, i9, i10, rect, rect2, i11);
    }

    /* JADX INFO: renamed from: b */
    public static int m9242b(int i8, int i9) {
        return Gravity.getAbsoluteGravity(i8, i9);
    }
}
