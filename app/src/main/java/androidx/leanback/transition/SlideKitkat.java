package androidx.leanback.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.transition.TransitionValues;
import android.transition.Visibility;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import p354m0.AbstractC6596g;
import p354m0.AbstractC6602m;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class SlideKitkat extends Visibility {

    /* JADX INFO: renamed from: p */
    private static final TimeInterpolator f16349p = new DecelerateInterpolator();

    /* JADX INFO: renamed from: q */
    private static final TimeInterpolator f16350q = new AccelerateInterpolator();

    /* JADX INFO: renamed from: r */
    private static final InterfaceC3643g f16351r = new C3637a();

    /* JADX INFO: renamed from: s */
    private static final InterfaceC3643g f16352s = new C3638b();

    /* JADX INFO: renamed from: t */
    private static final InterfaceC3643g f16353t = new C3639c();

    /* JADX INFO: renamed from: u */
    private static final InterfaceC3643g f16354u = new C3640d();

    /* JADX INFO: renamed from: v */
    private static final InterfaceC3643g f16355v = new C3641e();

    /* JADX INFO: renamed from: w */
    private static final InterfaceC3643g f16356w = new C3642f();

    /* JADX INFO: renamed from: n */
    private int f16357n;

    /* JADX INFO: renamed from: o */
    private InterfaceC3643g f16358o;

    /* JADX INFO: renamed from: androidx.leanback.transition.SlideKitkat$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3637a extends AbstractC3644h {
        C3637a() {
        }

        @Override // androidx.leanback.transition.SlideKitkat.InterfaceC3643g
        /* JADX INFO: renamed from: a */
        public float mo17902a(View view) {
            return view.getTranslationX() - view.getWidth();
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.transition.SlideKitkat$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3638b extends AbstractC3645i {
        C3638b() {
        }

        @Override // androidx.leanback.transition.SlideKitkat.InterfaceC3643g
        /* JADX INFO: renamed from: a */
        public float mo17902a(View view) {
            return view.getTranslationY() - view.getHeight();
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.transition.SlideKitkat$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3639c extends AbstractC3644h {
        C3639c() {
        }

        @Override // androidx.leanback.transition.SlideKitkat.InterfaceC3643g
        /* JADX INFO: renamed from: a */
        public float mo17902a(View view) {
            return view.getTranslationX() + view.getWidth();
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.transition.SlideKitkat$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3640d extends AbstractC3645i {
        C3640d() {
        }

        @Override // androidx.leanback.transition.SlideKitkat.InterfaceC3643g
        /* JADX INFO: renamed from: a */
        public float mo17902a(View view) {
            return view.getTranslationY() + view.getHeight();
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.transition.SlideKitkat$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3641e extends AbstractC3644h {
        C3641e() {
        }

        @Override // androidx.leanback.transition.SlideKitkat.InterfaceC3643g
        /* JADX INFO: renamed from: a */
        public float mo17902a(View view) {
            return view.getLayoutDirection() == 1 ? view.getTranslationX() + view.getWidth() : view.getTranslationX() - view.getWidth();
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.transition.SlideKitkat$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3642f extends AbstractC3644h {
        C3642f() {
        }

        @Override // androidx.leanback.transition.SlideKitkat.InterfaceC3643g
        /* JADX INFO: renamed from: a */
        public float mo17902a(View view) {
            return view.getLayoutDirection() == 1 ? view.getTranslationX() - view.getWidth() : view.getTranslationX() + view.getWidth();
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.transition.SlideKitkat$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private interface InterfaceC3643g {
        /* JADX INFO: renamed from: a */
        float mo17902a(View view);

        /* JADX INFO: renamed from: b */
        float mo17903b(View view);

        /* JADX INFO: renamed from: c */
        Property mo17904c();
    }

    /* JADX INFO: renamed from: androidx.leanback.transition.SlideKitkat$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static abstract class AbstractC3644h implements InterfaceC3643g {
        AbstractC3644h() {
        }

        @Override // androidx.leanback.transition.SlideKitkat.InterfaceC3643g
        /* JADX INFO: renamed from: b */
        public float mo17903b(View view) {
            return view.getTranslationX();
        }

        @Override // androidx.leanback.transition.SlideKitkat.InterfaceC3643g
        /* JADX INFO: renamed from: c */
        public Property mo17904c() {
            return View.TRANSLATION_X;
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.transition.SlideKitkat$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static abstract class AbstractC3645i implements InterfaceC3643g {
        AbstractC3645i() {
        }

        @Override // androidx.leanback.transition.SlideKitkat.InterfaceC3643g
        /* JADX INFO: renamed from: b */
        public float mo17903b(View view) {
            return view.getTranslationY();
        }

        @Override // androidx.leanback.transition.SlideKitkat.InterfaceC3643g
        /* JADX INFO: renamed from: c */
        public Property mo17904c() {
            return View.TRANSLATION_Y;
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.transition.SlideKitkat$j */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class C3646j extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        private boolean f16359a = false;

        /* JADX INFO: renamed from: b */
        private float f16360b;

        /* JADX INFO: renamed from: c */
        private final View f16361c;

        /* JADX INFO: renamed from: d */
        private final float f16362d;

        /* JADX INFO: renamed from: e */
        private final float f16363e;

        /* JADX INFO: renamed from: f */
        private final int f16364f;

        /* JADX INFO: renamed from: g */
        private final Property f16365g;

        public C3646j(View view, Property property, float f9, float f10, int i8) {
            this.f16365g = property;
            this.f16361c = view;
            this.f16363e = f9;
            this.f16362d = f10;
            this.f16364f = i8;
            view.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f16361c.setTag(AbstractC6596g.f29130m0, new float[]{this.f16361c.getTranslationX(), this.f16361c.getTranslationY()});
            this.f16365g.set(this.f16361c, Float.valueOf(this.f16363e));
            this.f16359a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f16359a) {
                this.f16365g.set(this.f16361c, Float.valueOf(this.f16363e));
            }
            this.f16361c.setVisibility(this.f16364f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f16360b = ((Float) this.f16365g.get(this.f16361c)).floatValue();
            this.f16365g.set(this.f16361c, Float.valueOf(this.f16362d));
            this.f16361c.setVisibility(this.f16364f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            this.f16365g.set(this.f16361c, Float.valueOf(this.f16360b));
            this.f16361c.setVisibility(0);
        }
    }

    public SlideKitkat(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6602m.f29244a0);
        m17901b(typedArrayObtainStyledAttributes.getInt(AbstractC6602m.f29252e0, 80));
        long j8 = typedArrayObtainStyledAttributes.getInt(AbstractC6602m.f29248c0, -1);
        if (j8 >= 0) {
            setDuration(j8);
        }
        long j9 = typedArrayObtainStyledAttributes.getInt(AbstractC6602m.f29250d0, -1);
        if (j9 > 0) {
            setStartDelay(j9);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(AbstractC6602m.f29246b0, 0);
        if (resourceId > 0) {
            setInterpolator(AnimationUtils.loadInterpolator(context, resourceId));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: a */
    private Animator m17900a(View view, Property property, float f9, float f10, float f11, TimeInterpolator timeInterpolator, int i8) {
        float[] fArr = (float[]) view.getTag(AbstractC6596g.f29130m0);
        if (fArr != null) {
            f9 = View.TRANSLATION_Y == property ? fArr[1] : fArr[0];
            view.setTag(AbstractC6596g.f29130m0, null);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, f9, f10);
        C3646j c3646j = new C3646j(view, property, f11, f10, i8);
        objectAnimatorOfFloat.addListener(c3646j);
        objectAnimatorOfFloat.addPauseListener(c3646j);
        objectAnimatorOfFloat.setInterpolator(timeInterpolator);
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: b */
    public void m17901b(int i8) {
        if (i8 == 3) {
            this.f16358o = f16351r;
        } else if (i8 == 5) {
            this.f16358o = f16353t;
        } else if (i8 == 48) {
            this.f16358o = f16352s;
        } else if (i8 == 80) {
            this.f16358o = f16354u;
        } else if (i8 == 8388611) {
            this.f16358o = f16355v;
        } else {
            if (i8 != 8388613) {
                throw new IllegalArgumentException("Invalid slide direction");
            }
            this.f16358o = f16356w;
        }
        this.f16357n = i8;
    }

    @Override // android.transition.Visibility
    public Animator onAppear(ViewGroup viewGroup, TransitionValues transitionValues, int i8, TransitionValues transitionValues2, int i9) {
        View view = transitionValues2 != null ? transitionValues2.view : null;
        if (view == null) {
            return null;
        }
        float fMo17903b = this.f16358o.mo17903b(view);
        return m17900a(view, this.f16358o.mo17904c(), this.f16358o.mo17902a(view), fMo17903b, fMo17903b, f16349p, 0);
    }

    @Override // android.transition.Visibility
    public Animator onDisappear(ViewGroup viewGroup, TransitionValues transitionValues, int i8, TransitionValues transitionValues2, int i9) {
        View view = transitionValues != null ? transitionValues.view : null;
        if (view == null) {
            return null;
        }
        float fMo17903b = this.f16358o.mo17903b(view);
        return m17900a(view, this.f16358o.mo17904c(), fMo17903b, this.f16358o.mo17902a(view), fMo17903b, f16350q, 4);
    }
}
