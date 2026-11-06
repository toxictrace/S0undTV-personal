package androidx.leanback.transition;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionValues;
import android.transition.Visibility;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import p354m0.AbstractC6602m;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class FadeAndShortSlide extends Visibility {

    /* JADX INFO: renamed from: r */
    private static final TimeInterpolator f16335r = new DecelerateInterpolator();

    /* JADX INFO: renamed from: s */
    static final AbstractC3635g f16336s = new C3629a();

    /* JADX INFO: renamed from: t */
    static final AbstractC3635g f16337t = new C3630b();

    /* JADX INFO: renamed from: u */
    static final AbstractC3635g f16338u = new C3631c();

    /* JADX INFO: renamed from: v */
    static final AbstractC3635g f16339v = new C3632d();

    /* JADX INFO: renamed from: w */
    static final AbstractC3635g f16340w = new C3633e();

    /* JADX INFO: renamed from: n */
    private AbstractC3635g f16341n;

    /* JADX INFO: renamed from: o */
    private Visibility f16342o;

    /* JADX INFO: renamed from: p */
    private float f16343p;

    /* JADX INFO: renamed from: q */
    final AbstractC3635g f16344q;

    /* JADX INFO: renamed from: androidx.leanback.transition.FadeAndShortSlide$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3629a extends AbstractC3635g {
        C3629a() {
        }

        @Override // androidx.leanback.transition.FadeAndShortSlide.AbstractC3635g
        /* JADX INFO: renamed from: a */
        public float mo17897a(FadeAndShortSlide fadeAndShortSlide, ViewGroup viewGroup, View view, int[] iArr) {
            return viewGroup.getLayoutDirection() == 1 ? view.getTranslationX() + fadeAndShortSlide.m17893b(viewGroup) : view.getTranslationX() - fadeAndShortSlide.m17893b(viewGroup);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.transition.FadeAndShortSlide$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3630b extends AbstractC3635g {
        C3630b() {
        }

        @Override // androidx.leanback.transition.FadeAndShortSlide.AbstractC3635g
        /* JADX INFO: renamed from: a */
        public float mo17897a(FadeAndShortSlide fadeAndShortSlide, ViewGroup viewGroup, View view, int[] iArr) {
            return viewGroup.getLayoutDirection() == 1 ? view.getTranslationX() - fadeAndShortSlide.m17893b(viewGroup) : view.getTranslationX() + fadeAndShortSlide.m17893b(viewGroup);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.transition.FadeAndShortSlide$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3631c extends AbstractC3635g {
        C3631c() {
        }

        @Override // androidx.leanback.transition.FadeAndShortSlide.AbstractC3635g
        /* JADX INFO: renamed from: a */
        public float mo17897a(FadeAndShortSlide fadeAndShortSlide, ViewGroup viewGroup, View view, int[] iArr) {
            int width = iArr[0] + (view.getWidth() / 2);
            viewGroup.getLocationOnScreen(iArr);
            Rect epicenter = fadeAndShortSlide.getEpicenter();
            return width < (epicenter == null ? iArr[0] + (viewGroup.getWidth() / 2) : epicenter.centerX()) ? view.getTranslationX() - fadeAndShortSlide.m17893b(viewGroup) : view.getTranslationX() + fadeAndShortSlide.m17893b(viewGroup);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.transition.FadeAndShortSlide$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3632d extends AbstractC3635g {
        C3632d() {
        }

        @Override // androidx.leanback.transition.FadeAndShortSlide.AbstractC3635g
        /* JADX INFO: renamed from: b */
        public float mo17898b(FadeAndShortSlide fadeAndShortSlide, ViewGroup viewGroup, View view, int[] iArr) {
            return view.getTranslationY() + fadeAndShortSlide.m17894c(viewGroup);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.transition.FadeAndShortSlide$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3633e extends AbstractC3635g {
        C3633e() {
        }

        @Override // androidx.leanback.transition.FadeAndShortSlide.AbstractC3635g
        /* JADX INFO: renamed from: b */
        public float mo17898b(FadeAndShortSlide fadeAndShortSlide, ViewGroup viewGroup, View view, int[] iArr) {
            return view.getTranslationY() - fadeAndShortSlide.m17894c(viewGroup);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.transition.FadeAndShortSlide$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3634f extends AbstractC3635g {
        C3634f() {
        }

        @Override // androidx.leanback.transition.FadeAndShortSlide.AbstractC3635g
        /* JADX INFO: renamed from: b */
        public float mo17898b(FadeAndShortSlide fadeAndShortSlide, ViewGroup viewGroup, View view, int[] iArr) {
            int height = iArr[1] + (view.getHeight() / 2);
            viewGroup.getLocationOnScreen(iArr);
            Rect epicenter = FadeAndShortSlide.this.getEpicenter();
            return height < (epicenter == null ? iArr[1] + (viewGroup.getHeight() / 2) : epicenter.centerY()) ? view.getTranslationY() - fadeAndShortSlide.m17894c(viewGroup) : view.getTranslationY() + fadeAndShortSlide.m17894c(viewGroup);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.transition.FadeAndShortSlide$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static abstract class AbstractC3635g {
        AbstractC3635g() {
        }

        /* JADX INFO: renamed from: a */
        float mo17897a(FadeAndShortSlide fadeAndShortSlide, ViewGroup viewGroup, View view, int[] iArr) {
            return view.getTranslationX();
        }

        /* JADX INFO: renamed from: b */
        float mo17898b(FadeAndShortSlide fadeAndShortSlide, ViewGroup viewGroup, View view, int[] iArr) {
            return view.getTranslationY();
        }
    }

    public FadeAndShortSlide(int i8) {
        this.f16342o = new Fade();
        this.f16343p = -1.0f;
        this.f16344q = new C3634f();
        m17896e(i8);
    }

    /* JADX INFO: renamed from: a */
    private void m17892a(TransitionValues transitionValues) {
        int[] iArr = new int[2];
        transitionValues.view.getLocationOnScreen(iArr);
        transitionValues.values.put("android:fadeAndShortSlideTransition:screenPosition", iArr);
    }

    @Override // android.transition.Transition
    public Transition addListener(Transition.TransitionListener transitionListener) {
        this.f16342o.addListener(transitionListener);
        return super.addListener(transitionListener);
    }

    /* JADX INFO: renamed from: b */
    float m17893b(ViewGroup viewGroup) {
        float f9 = this.f16343p;
        return f9 >= 0.0f ? f9 : viewGroup.getWidth() / 4;
    }

    /* JADX INFO: renamed from: c */
    float m17894c(ViewGroup viewGroup) {
        float f9 = this.f16343p;
        return f9 >= 0.0f ? f9 : viewGroup.getHeight() / 4;
    }

    @Override // android.transition.Visibility, android.transition.Transition
    public void captureEndValues(TransitionValues transitionValues) {
        this.f16342o.captureEndValues(transitionValues);
        super.captureEndValues(transitionValues);
        m17892a(transitionValues);
    }

    @Override // android.transition.Visibility, android.transition.Transition
    public void captureStartValues(TransitionValues transitionValues) {
        this.f16342o.captureStartValues(transitionValues);
        super.captureStartValues(transitionValues);
        m17892a(transitionValues);
    }

    /* JADX INFO: renamed from: d */
    public void m17895d(float f9) {
        this.f16343p = f9;
    }

    /* JADX INFO: renamed from: e */
    public void m17896e(int i8) {
        if (i8 == 48) {
            this.f16341n = f16340w;
            return;
        }
        if (i8 == 80) {
            this.f16341n = f16339v;
            return;
        }
        if (i8 == 112) {
            this.f16341n = this.f16344q;
            return;
        }
        if (i8 == 8388611) {
            this.f16341n = f16336s;
        } else if (i8 == 8388613) {
            this.f16341n = f16337t;
        } else {
            if (i8 != 8388615) {
                throw new IllegalArgumentException("Invalid slide direction");
            }
            this.f16341n = f16338u;
        }
    }

    @Override // android.transition.Visibility
    public Animator onAppear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues2 == null || viewGroup == view) {
            return null;
        }
        int[] iArr = (int[]) transitionValues2.values.get("android:fadeAndShortSlideTransition:screenPosition");
        int i8 = iArr[0];
        int i9 = iArr[1];
        float translationX = view.getTranslationX();
        Animator animatorM17940a = AbstractC3652f.m17940a(view, transitionValues2, i8, i9, this.f16341n.mo17897a(this, viewGroup, view, iArr), this.f16341n.mo17898b(this, viewGroup, view, iArr), translationX, view.getTranslationY(), f16335r, this);
        Animator animatorOnAppear = this.f16342o.onAppear(viewGroup, view, transitionValues, transitionValues2);
        if (animatorM17940a == null) {
            return animatorOnAppear;
        }
        if (animatorOnAppear == null) {
            return animatorM17940a;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(animatorM17940a).with(animatorOnAppear);
        return animatorSet;
    }

    @Override // android.transition.Visibility
    public Animator onDisappear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues == null || viewGroup == view) {
            return null;
        }
        int[] iArr = (int[]) transitionValues.values.get("android:fadeAndShortSlideTransition:screenPosition");
        Animator animatorM17940a = AbstractC3652f.m17940a(view, transitionValues, iArr[0], iArr[1], view.getTranslationX(), view.getTranslationY(), this.f16341n.mo17897a(this, viewGroup, view, iArr), this.f16341n.mo17898b(this, viewGroup, view, iArr), f16335r, this);
        Animator animatorOnDisappear = this.f16342o.onDisappear(viewGroup, view, transitionValues, transitionValues2);
        if (animatorM17940a == null) {
            return animatorOnDisappear;
        }
        if (animatorOnDisappear == null) {
            return animatorM17940a;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(animatorM17940a).with(animatorOnDisappear);
        return animatorSet;
    }

    @Override // android.transition.Transition
    public Transition removeListener(Transition.TransitionListener transitionListener) {
        this.f16342o.removeListener(transitionListener);
        return super.removeListener(transitionListener);
    }

    @Override // android.transition.Transition
    public void setEpicenterCallback(Transition.EpicenterCallback epicenterCallback) {
        this.f16342o.setEpicenterCallback(epicenterCallback);
        super.setEpicenterCallback(epicenterCallback);
    }

    @Override // android.transition.Transition
    public Transition clone() {
        FadeAndShortSlide fadeAndShortSlide = (FadeAndShortSlide) super.clone();
        fadeAndShortSlide.f16342o = (Visibility) this.f16342o.clone();
        return fadeAndShortSlide;
    }

    public FadeAndShortSlide(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16342o = new Fade();
        this.f16343p = -1.0f;
        this.f16344q = new C3634f();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6602m.f29244a0);
        m17896e(typedArrayObtainStyledAttributes.getInt(AbstractC6602m.f29252e0, 8388611));
        typedArrayObtainStyledAttributes.recycle();
    }
}
