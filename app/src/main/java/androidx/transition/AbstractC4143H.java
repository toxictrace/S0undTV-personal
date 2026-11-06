package androidx.transition;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: renamed from: androidx.transition.H */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC4143H extends AbstractC4139D {

    /* JADX INFO: renamed from: d */
    private static boolean f19348d = true;

    /* JADX INFO: renamed from: e */
    private static boolean f19349e = true;

    /* JADX INFO: renamed from: androidx.transition.H$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {
        /* JADX INFO: renamed from: a */
        static void m21739a(View view, Matrix matrix) {
            view.setAnimationMatrix(matrix);
        }

        /* JADX INFO: renamed from: b */
        static void m21740b(View view, Matrix matrix) {
            view.transformMatrixToGlobal(matrix);
        }

        /* JADX INFO: renamed from: c */
        static void m21741c(View view, Matrix matrix) {
            view.transformMatrixToLocal(matrix);
        }
    }

    AbstractC4143H() {
    }

    @Override // androidx.transition.AbstractC4139D
    /* JADX INFO: renamed from: g */
    public void mo21732g(View view, Matrix matrix) {
        if (f19348d) {
            try {
                a.m21740b(view, matrix);
            } catch (NoSuchMethodError unused) {
                f19348d = false;
            }
        }
    }

    @Override // androidx.transition.AbstractC4139D
    /* JADX INFO: renamed from: h */
    public void mo21733h(View view, Matrix matrix) {
        if (f19349e) {
            try {
                a.m21741c(view, matrix);
            } catch (NoSuchMethodError unused) {
                f19349e = false;
            }
        }
    }
}
