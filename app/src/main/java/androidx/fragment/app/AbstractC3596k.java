package androidx.fragment.app;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import p135P.ViewTreeObserverOnPreDrawListenerC1851K;
import p318i0.AbstractC6286a;
import p318i0.AbstractC6287b;

/* JADX INFO: renamed from: androidx.fragment.app.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3596k {
    /* JADX INFO: renamed from: a */
    private static int m17275a(ComponentCallbacksC3594i componentCallbacksC3594i, boolean z8, boolean z9) {
        if (z9) {
            return z8 ? componentCallbacksC3594i.m17187S() : componentCallbacksC3594i.m17190T();
        }
        return z8 ? componentCallbacksC3594i.m17148D() : componentCallbacksC3594i.m17156G();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0071 A[Catch: RuntimeException -> 0x0077, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x0077, blocks: (B:32:0x006b, B:34:0x0071), top: B:45:0x006b }] */
    /* JADX INFO: renamed from: b */
    static a m17276b(Context context, ComponentCallbacksC3594i componentCallbacksC3594i, boolean z8, boolean z9) {
        Animator animatorLoadAnimator;
        int iM17175O = componentCallbacksC3594i.m17175O();
        int iM17275a = m17275a(componentCallbacksC3594i, z8, z9);
        componentCallbacksC3594i.m17160I1(0, 0, 0, 0);
        ViewGroup viewGroup = componentCallbacksC3594i.f15677U;
        if (viewGroup != null && viewGroup.getTag(AbstractC6287b.f28049c) != null) {
            componentCallbacksC3594i.f15677U.setTag(AbstractC6287b.f28049c, null);
        }
        ViewGroup viewGroup2 = componentCallbacksC3594i.f15677U;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation animationM17141A0 = componentCallbacksC3594i.m17141A0(iM17175O, z8, iM17275a);
        if (animationM17141A0 != null) {
            return new a(animationM17141A0);
        }
        Animator animatorM17143B0 = componentCallbacksC3594i.m17143B0(iM17175O, z8, iM17275a);
        if (animatorM17143B0 != null) {
            return new a(animatorM17143B0);
        }
        if (iM17275a == 0 && iM17175O != 0) {
            iM17275a = m17278d(context, iM17175O, z8);
        }
        if (iM17275a != 0) {
            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(iM17275a));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, iM17275a);
                    if (animationLoadAnimation != null) {
                        return new a(animationLoadAnimation);
                    }
                } catch (Resources.NotFoundException e9) {
                    throw e9;
                } catch (RuntimeException unused) {
                    try {
                        animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iM17275a);
                        if (animatorLoadAnimator != null) {
                            return new a(animatorLoadAnimator);
                        }
                    } catch (RuntimeException e10) {
                        if (zEquals) {
                            throw e10;
                        }
                        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, iM17275a);
                        if (animationLoadAnimation2 != null) {
                            return new a(animationLoadAnimation2);
                        }
                    }
                }
            } else {
                animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iM17275a);
                if (animatorLoadAnimator != null) {
                    return new a(animatorLoadAnimator);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private static int m17277c(Context context, int i8) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i8});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    /* JADX INFO: renamed from: d */
    private static int m17278d(Context context, int i8, boolean z8) {
        if (i8 == 4097) {
            return z8 ? AbstractC6286a.f28045e : AbstractC6286a.f28046f;
        }
        if (i8 == 8194) {
            return z8 ? AbstractC6286a.f28041a : AbstractC6286a.f28042b;
        }
        if (i8 == 8197) {
            return z8 ? m17277c(context, R.attr.activityCloseEnterAnimation) : m17277c(context, R.attr.activityCloseExitAnimation);
        }
        if (i8 == 4099) {
            return z8 ? AbstractC6286a.f28043c : AbstractC6286a.f28044d;
        }
        if (i8 != 4100) {
            return -1;
        }
        return z8 ? m17277c(context, R.attr.activityOpenEnterAnimation) : m17277c(context, R.attr.activityOpenExitAnimation);
    }

    /* JADX INFO: renamed from: androidx.fragment.app.k$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {

        /* JADX INFO: renamed from: a */
        public final Animation f15753a;

        /* JADX INFO: renamed from: b */
        public final Animator f15754b;

        a(Animation animation) {
            this.f15753a = animation;
            this.f15754b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        a(Animator animator) {
            this.f15753a = null;
            this.f15754b = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.k$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b extends AnimationSet implements Runnable {

        /* JADX INFO: renamed from: n */
        private final ViewGroup f15755n;

        /* JADX INFO: renamed from: o */
        private final View f15756o;

        /* JADX INFO: renamed from: p */
        private boolean f15757p;

        /* JADX INFO: renamed from: q */
        private boolean f15758q;

        /* JADX INFO: renamed from: r */
        private boolean f15759r;

        b(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f15759r = true;
            this.f15755n = viewGroup;
            this.f15756o = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j8, Transformation transformation) {
            this.f15759r = true;
            if (this.f15757p) {
                return !this.f15758q;
            }
            if (!super.getTransformation(j8, transformation)) {
                this.f15757p = true;
                ViewTreeObserverOnPreDrawListenerC1851K.m8900a(this.f15755n, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f15757p || !this.f15759r) {
                this.f15755n.endViewTransition(this.f15756o);
                this.f15758q = true;
            } else {
                this.f15759r = false;
                this.f15755n.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j8, Transformation transformation, float f9) {
            this.f15759r = true;
            if (this.f15757p) {
                return !this.f15758q;
            }
            if (!super.getTransformation(j8, transformation, f9)) {
                this.f15757p = true;
                ViewTreeObserverOnPreDrawListenerC1851K.m8900a(this.f15755n, this);
            }
            return true;
        }
    }
}
