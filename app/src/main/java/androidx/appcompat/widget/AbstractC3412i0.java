package androidx.appcompat.widget;

import android.os.Build;
import android.view.View;

/* JADX INFO: renamed from: androidx.appcompat.widget.i0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3412i0 {

    /* JADX INFO: renamed from: a */
    static final boolean f14098a;

    static {
        f14098a = Build.VERSION.SDK_INT >= 27;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m15435a(View view) {
        return view.getLayoutDirection() == 1;
    }
}
