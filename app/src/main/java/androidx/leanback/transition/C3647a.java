package androidx.leanback.transition;

import android.animation.Animator;
import android.transition.ChangeBounds;
import android.transition.TransitionValues;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;

/* JADX INFO: renamed from: androidx.leanback.transition.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C3647a extends ChangeBounds {

    /* JADX INFO: renamed from: n */
    int f16366n;

    /* JADX INFO: renamed from: o */
    final HashMap f16367o = new HashMap();

    /* JADX INFO: renamed from: p */
    final SparseIntArray f16368p = new SparseIntArray();

    /* JADX INFO: renamed from: q */
    final HashMap f16369q = new HashMap();

    C3647a() {
    }

    /* JADX INFO: renamed from: a */
    private int m17905a(View view) {
        Integer num = (Integer) this.f16367o.get(view);
        if (num != null) {
            return num.intValue();
        }
        int i8 = this.f16368p.get(view.getId(), -1);
        if (i8 != -1) {
            return i8;
        }
        Integer num2 = (Integer) this.f16369q.get(view.getClass().getName());
        return num2 != null ? num2.intValue() : this.f16366n;
    }

    @Override // android.transition.ChangeBounds, android.transition.Transition
    public Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        View view;
        Animator animatorCreateAnimator = super.createAnimator(viewGroup, transitionValues, transitionValues2);
        if (animatorCreateAnimator != null && transitionValues2 != null && (view = transitionValues2.view) != null) {
            animatorCreateAnimator.setStartDelay(m17905a(view));
        }
        return animatorCreateAnimator;
    }
}
