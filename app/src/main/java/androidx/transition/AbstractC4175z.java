package androidx.transition;

import android.os.Build;
import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.transition.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC4175z {

    /* JADX INFO: renamed from: a */
    private static boolean f19505a = true;

    /* JADX INFO: renamed from: androidx.transition.z$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {
        /* JADX INFO: renamed from: a */
        static int m21876a(ViewGroup viewGroup, int i8) {
            return viewGroup.getChildDrawingOrder(i8);
        }

        /* JADX INFO: renamed from: b */
        static void m21877b(ViewGroup viewGroup, boolean z8) {
            viewGroup.suppressLayout(z8);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m21874a(ViewGroup viewGroup, boolean z8) {
        if (f19505a) {
            try {
                a.m21877b(viewGroup, z8);
            } catch (NoSuchMethodError unused) {
                f19505a = false;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    static void m21875b(ViewGroup viewGroup, boolean z8) {
        if (Build.VERSION.SDK_INT >= 29) {
            a.m21877b(viewGroup, z8);
        } else {
            m21874a(viewGroup, z8);
        }
    }
}
