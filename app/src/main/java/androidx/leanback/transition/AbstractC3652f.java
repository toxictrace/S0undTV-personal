package androidx.leanback.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.transition.Transition;
import android.transition.TransitionValues;
import android.util.Property;
import android.view.View;
import p354m0.AbstractC6596g;

/* JADX INFO: renamed from: androidx.leanback.transition.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3652f {
    /* JADX INFO: renamed from: a */
    static Animator m17940a(View view, TransitionValues transitionValues, int i8, int i9, float f9, float f10, float f11, float f12, TimeInterpolator timeInterpolator, Transition transition) {
        float f13 = f10;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) transitionValues.view.getTag(AbstractC6596g.f29083F0);
        if (iArr != null) {
            f9 = (iArr[0] - i8) + translationX;
            f13 = (iArr[1] - i9) + translationY;
        }
        int iRound = i8 + Math.round(f9 - translationX);
        int iRound2 = i9 + Math.round(f13 - translationY);
        view.setTranslationX(f9);
        view.setTranslationY(f13);
        if (f9 == f11 && f13 == f12) {
            return null;
        }
        Path path = new Path();
        path.moveTo(f9, f13);
        path.lineTo(f11, f12);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_X, (Property<View, Float>) View.TRANSLATION_Y, path);
        a aVar = new a(view, transitionValues.view, iRound, iRound2, translationX, translationY);
        transition.addListener(aVar);
        objectAnimatorOfFloat.addListener(aVar);
        objectAnimatorOfFloat.addPauseListener(aVar);
        objectAnimatorOfFloat.setInterpolator(timeInterpolator);
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: androidx.leanback.transition.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a extends AnimatorListenerAdapter implements Transition.TransitionListener {

        /* JADX INFO: renamed from: a */
        private final View f16373a;

        /* JADX INFO: renamed from: b */
        private final View f16374b;

        /* JADX INFO: renamed from: c */
        private final int f16375c;

        /* JADX INFO: renamed from: d */
        private final int f16376d;

        /* JADX INFO: renamed from: e */
        private int[] f16377e;

        /* JADX INFO: renamed from: f */
        private float f16378f;

        /* JADX INFO: renamed from: g */
        private float f16379g;

        /* JADX INFO: renamed from: h */
        private final float f16380h;

        /* JADX INFO: renamed from: i */
        private final float f16381i;

        a(View view, View view2, int i8, int i9, float f9, float f10) {
            this.f16374b = view;
            this.f16373a = view2;
            this.f16375c = i8 - Math.round(view.getTranslationX());
            this.f16376d = i9 - Math.round(view.getTranslationY());
            this.f16380h = f9;
            this.f16381i = f10;
            int[] iArr = (int[]) view2.getTag(AbstractC6596g.f29083F0);
            this.f16377e = iArr;
            if (iArr != null) {
                view2.setTag(AbstractC6596g.f29083F0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f16377e == null) {
                this.f16377e = new int[2];
            }
            this.f16377e[0] = Math.round(this.f16375c + this.f16374b.getTranslationX());
            this.f16377e[1] = Math.round(this.f16376d + this.f16374b.getTranslationY());
            this.f16373a.setTag(AbstractC6596g.f29083F0, this.f16377e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f16378f = this.f16374b.getTranslationX();
            this.f16379g = this.f16374b.getTranslationY();
            this.f16374b.setTranslationX(this.f16380h);
            this.f16374b.setTranslationY(this.f16381i);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            this.f16374b.setTranslationX(this.f16378f);
            this.f16374b.setTranslationY(this.f16379g);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            this.f16374b.setTranslationX(this.f16380h);
            this.f16374b.setTranslationY(this.f16381i);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
        }
    }
}
