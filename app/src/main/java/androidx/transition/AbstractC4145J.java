package androidx.transition;

import android.view.View;

/* JADX INFO: renamed from: androidx.transition.J */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC4145J extends AbstractC4143H {

    /* JADX INFO: renamed from: f */
    private static boolean f19350f = true;

    /* JADX INFO: renamed from: androidx.transition.J$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {
        /* JADX INFO: renamed from: a */
        static void m21743a(View view, int i8, int i9, int i10, int i11) {
            view.setLeftTopRightBottom(i8, i9, i10, i11);
        }
    }

    AbstractC4145J() {
    }

    @Override // androidx.transition.AbstractC4139D
    /* JADX INFO: renamed from: d */
    public void mo21729d(View view, int i8, int i9, int i10, int i11) {
        if (f19350f) {
            try {
                a.m21743a(view, i8, i9, i10, i11);
            } catch (NoSuchMethodError unused) {
                f19350f = false;
            }
        }
    }
}
