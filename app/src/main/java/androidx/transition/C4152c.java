package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.transition.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4152c extends AbstractC4149N {

    /* JADX INFO: renamed from: androidx.transition.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a extends AnimatorListenerAdapter implements AbstractC4160k.f {

        /* JADX INFO: renamed from: a */
        private final View f19404a;

        /* JADX INFO: renamed from: b */
        private boolean f19405b = false;

        a(View view) {
            this.f19404a = view;
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: b */
        public void mo21761b(AbstractC4160k abstractC4160k) {
            this.f19404a.setTag(AbstractC4157h.f19428d, Float.valueOf(this.f19404a.getVisibility() == 0 ? AbstractC4136A.m21713b(this.f19404a) : 0.0f));
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void mo21762c(AbstractC4160k abstractC4160k, boolean z8) {
            AbstractC4161l.m21847a(this, abstractC4160k, z8);
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: g */
        public void mo21766g(AbstractC4160k abstractC4160k) {
            this.f19404a.setTag(AbstractC4157h.f19428d, null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            AbstractC4136A.m21716e(this.f19404a, 1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f19404a.hasOverlappingRendering() && this.f19404a.getLayerType() == 0) {
                this.f19405b = true;
                this.f19404a.setLayerType(2, null);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z8) {
            if (this.f19405b) {
                this.f19404a.setLayerType(0, null);
            }
            if (z8) {
                return;
            }
            AbstractC4136A.m21716e(this.f19404a, 1.0f);
            AbstractC4136A.m21712a(this.f19404a);
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: a */
        public void mo21760a(AbstractC4160k abstractC4160k) {
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: d */
        public void mo21763d(AbstractC4160k abstractC4160k) {
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: e */
        public void mo21764e(AbstractC4160k abstractC4160k) {
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: f */
        public void mo21765f(AbstractC4160k abstractC4160k, boolean z8) {
        }
    }

    public C4152c(int i8) {
        m21757q0(i8);
    }

    /* JADX INFO: renamed from: r0 */
    private Animator m21783r0(View view, float f9, float f10) {
        if (f9 == f10) {
            return null;
        }
        AbstractC4136A.m21716e(view, f9);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) AbstractC4136A.f19343b, f10);
        a aVar = new a(view);
        objectAnimatorOfFloat.addListener(aVar);
        m21809C().mo21823a(aVar);
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: s0 */
    private static float m21784s0(C4173x c4173x, float f9) {
        Float f10;
        return (c4173x == null || (f10 = (Float) c4173x.f19498a.get("android:fade:transitionAlpha")) == null) ? f9 : f10.floatValue();
    }

    @Override // androidx.transition.AbstractC4149N, androidx.transition.AbstractC4160k
    /* JADX INFO: renamed from: j */
    public void mo21751j(C4173x c4173x) {
        super.mo21751j(c4173x);
        Float fValueOf = (Float) c4173x.f19499b.getTag(AbstractC4157h.f19428d);
        if (fValueOf == null) {
            fValueOf = c4173x.f19499b.getVisibility() == 0 ? Float.valueOf(AbstractC4136A.m21713b(c4173x.f19499b)) : Float.valueOf(0.0f);
        }
        c4173x.f19498a.put("android:fade:transitionAlpha", fValueOf);
    }

    @Override // androidx.transition.AbstractC4149N
    /* JADX INFO: renamed from: m0 */
    public Animator mo21752m0(ViewGroup viewGroup, View view, C4173x c4173x, C4173x c4173x2) {
        AbstractC4136A.m21714c(view);
        return m21783r0(view, m21784s0(c4173x, 0.0f), 1.0f);
    }

    @Override // androidx.transition.AbstractC4149N
    /* JADX INFO: renamed from: o0 */
    public Animator mo21754o0(ViewGroup viewGroup, View view, C4173x c4173x, C4173x c4173x2) {
        AbstractC4136A.m21714c(view);
        Animator animatorM21783r0 = m21783r0(view, m21784s0(c4173x, 1.0f), 0.0f);
        if (animatorM21783r0 == null) {
            AbstractC4136A.m21716e(view, m21784s0(c4173x2, 1.0f));
        }
        return animatorM21783r0;
    }

    public C4152c() {
    }
}
