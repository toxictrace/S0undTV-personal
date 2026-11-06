package androidx.transition;

import android.os.Build;
import android.view.View;

/* JADX INFO: renamed from: androidx.transition.L */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C4147L extends AbstractC4145J {

    /* JADX INFO: renamed from: g */
    private static boolean f19351g = true;

    /* JADX INFO: renamed from: androidx.transition.L$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {
        /* JADX INFO: renamed from: a */
        static void m21745a(View view, int i8) {
            view.setTransitionVisibility(i8);
        }
    }

    C4147L() {
    }

    @Override // androidx.transition.AbstractC4139D
    /* JADX INFO: renamed from: f */
    public void mo21731f(View view, int i8) {
        if (Build.VERSION.SDK_INT == 28) {
            super.mo21731f(view, i8);
        } else if (f19351g) {
            try {
                a.m21745a(view, i8);
            } catch (NoSuchMethodError unused) {
                f19351g = false;
            }
        }
    }
}
