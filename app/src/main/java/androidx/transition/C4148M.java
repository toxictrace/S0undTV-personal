package androidx.transition;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: renamed from: androidx.transition.M */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C4148M extends C4147L {
    C4148M() {
    }

    @Override // androidx.transition.AbstractC4139D
    /* JADX INFO: renamed from: b */
    public float mo21727b(View view) {
        return view.getTransitionAlpha();
    }

    @Override // androidx.transition.AbstractC4145J, androidx.transition.AbstractC4139D
    /* JADX INFO: renamed from: d */
    public void mo21729d(View view, int i8, int i9, int i10, int i11) {
        view.setLeftTopRightBottom(i8, i9, i10, i11);
    }

    @Override // androidx.transition.AbstractC4139D
    /* JADX INFO: renamed from: e */
    public void mo21730e(View view, float f9) {
        view.setTransitionAlpha(f9);
    }

    @Override // androidx.transition.C4147L, androidx.transition.AbstractC4139D
    /* JADX INFO: renamed from: f */
    public void mo21731f(View view, int i8) {
        view.setTransitionVisibility(i8);
    }

    @Override // androidx.transition.AbstractC4143H, androidx.transition.AbstractC4139D
    /* JADX INFO: renamed from: g */
    public void mo21732g(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // androidx.transition.AbstractC4143H, androidx.transition.AbstractC4139D
    /* JADX INFO: renamed from: h */
    public void mo21733h(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
