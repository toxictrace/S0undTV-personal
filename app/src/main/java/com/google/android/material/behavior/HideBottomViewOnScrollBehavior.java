package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.support.v4.media.session.AbstractC3307b;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityManager;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p023C4.AbstractC0264d;
import p027D.AbstractC0274b;
import p395q4.AbstractC6951a;
import p404r4.AbstractC7133a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.AbstractC3457b {

    /* JADX INFO: renamed from: o */
    private static final int f22977o = AbstractC6951a.f30091v;

    /* JADX INFO: renamed from: p */
    private static final int f22978p = AbstractC6951a.f30093x;

    /* JADX INFO: renamed from: q */
    private static final int f22979q = AbstractC6951a.f30061C;

    /* JADX INFO: renamed from: a */
    private final LinkedHashSet f22980a;

    /* JADX INFO: renamed from: b */
    private int f22981b;

    /* JADX INFO: renamed from: c */
    private int f22982c;

    /* JADX INFO: renamed from: d */
    private TimeInterpolator f22983d;

    /* JADX INFO: renamed from: e */
    private TimeInterpolator f22984e;

    /* JADX INFO: renamed from: f */
    private int f22985f;

    /* JADX INFO: renamed from: g */
    private AccessibilityManager f22986g;

    /* JADX INFO: renamed from: h */
    private AccessibilityManager.TouchExplorationStateChangeListener f22987h;

    /* JADX INFO: renamed from: i */
    private boolean f22988i;

    /* JADX INFO: renamed from: j */
    private int f22989j;

    /* JADX INFO: renamed from: k */
    private int f22990k;

    /* JADX INFO: renamed from: l */
    private ViewPropertyAnimator f22991l;

    /* JADX INFO: renamed from: m */
    private int f22992m;

    /* JADX INFO: renamed from: n */
    private int f22993n;

    /* JADX INFO: renamed from: com.google.android.material.behavior.HideBottomViewOnScrollBehavior$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5373b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f22995a;

        C5373b(View view) {
            this.f22995a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.f22991l = null;
            if (HideBottomViewOnScrollBehavior.this.f22989j == 1 && this.f22995a.getVisibility() == 0) {
                this.f22995a.setVisibility(4);
            }
        }
    }

    public HideBottomViewOnScrollBehavior() {
        this.f22980a = new LinkedHashSet();
        this.f22985f = 0;
        this.f22988i = true;
        this.f22989j = 2;
        this.f22990k = 0;
        this.f22992m = 0;
        this.f22993n = 0;
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ void m26215E(HideBottomViewOnScrollBehavior hideBottomViewOnScrollBehavior, View view, boolean z8) {
        if (!z8) {
            hideBottomViewOnScrollBehavior.getClass();
        } else if (hideBottomViewOnScrollBehavior.m26225M()) {
            hideBottomViewOnScrollBehavior.m26229Q(view);
        }
    }

    /* JADX INFO: renamed from: K */
    private void m26221K(View view, int i8, long j8, TimeInterpolator timeInterpolator) {
        this.f22991l = view.animate().translationY(i8).setInterpolator(timeInterpolator).setDuration(j8).setListener(new C5373b(view));
    }

    /* JADX INFO: renamed from: L */
    private void m26222L(final View view) {
        if (this.f22986g == null) {
            this.f22986g = (AccessibilityManager) AbstractC0274b.m1185h(view.getContext(), AccessibilityManager.class);
        }
        if (this.f22986g == null || this.f22987h != null) {
            return;
        }
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: s4.a
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z8) {
                HideBottomViewOnScrollBehavior.m26215E(this.f31400a, view, z8);
            }
        };
        this.f22987h = touchExplorationStateChangeListener;
        this.f22986g.addTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
        view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC5372a());
    }

    /* JADX INFO: renamed from: S */
    private void m26223S(View view, int i8) {
        this.f22989j = i8;
        m26224T(view, i8);
        Iterator it = this.f22980a.iterator();
        if (it.hasNext()) {
            AbstractC3307b.m14783a(it.next());
            throw null;
        }
    }

    /* JADX INFO: renamed from: T */
    private void m26224T(View view, int i8) {
        if (i8 == 1) {
            if (view.hasFocus()) {
                view.clearFocus();
            }
            if (view.getImportantForAccessibility() != 4) {
                this.f22992m = view.getImportantForAccessibility();
            }
            if (view.getVisibility() != 4) {
                this.f22993n = view.getVisibility();
            }
            view.setImportantForAccessibility(4);
            return;
        }
        if (i8 == 2) {
            if (view.getImportantForAccessibility() == 4) {
                view.setImportantForAccessibility(this.f22992m);
            }
            if (view.getVisibility() == 4) {
                view.setVisibility(this.f22993n);
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: A */
    public boolean mo15757A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i8, int i9) {
        return i8 == 2;
    }

    /* JADX INFO: renamed from: M */
    public boolean m26225M() {
        return this.f22989j == 1;
    }

    /* JADX INFO: renamed from: N */
    public boolean m26226N() {
        return this.f22989j == 2;
    }

    /* JADX INFO: renamed from: O */
    public void m26227O(View view) {
        m26228P(view, true);
    }

    /* JADX INFO: renamed from: P */
    public void m26228P(View view, boolean z8) {
        AccessibilityManager accessibilityManager;
        if (m26225M()) {
            return;
        }
        if (this.f22988i && (accessibilityManager = this.f22986g) != null && accessibilityManager.isTouchExplorationEnabled()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f22991l;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        m26223S(view, 1);
        int i8 = this.f22985f + this.f22990k;
        if (z8) {
            m26221K(view, i8, this.f22982c, this.f22984e);
            return;
        }
        view.setTranslationY(i8);
        if (view.getVisibility() == 0) {
            view.setVisibility(4);
        }
    }

    /* JADX INFO: renamed from: Q */
    public void m26229Q(View view) {
        m26230R(view, true);
    }

    /* JADX INFO: renamed from: R */
    public void m26230R(View view, boolean z8) {
        if (m26226N()) {
            return;
        }
        m26223S(view, 2);
        ViewPropertyAnimator viewPropertyAnimator = this.f22991l;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        if (z8) {
            m26221K(view, 0, this.f22981b, this.f22983d);
        } else {
            view.setTranslationY(0);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: l */
    public boolean mo15772l(CoordinatorLayout coordinatorLayout, View view, int i8) {
        this.f22985f = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.f22981b = AbstractC0264d.m1116f(view.getContext(), f22977o, 225);
        this.f22982c = AbstractC0264d.m1116f(view.getContext(), f22978p, 175);
        Context context = view.getContext();
        int i9 = f22979q;
        this.f22983d = AbstractC0264d.m1117g(context, i9, AbstractC7133a.f31094d);
        this.f22984e = AbstractC0264d.m1117g(view.getContext(), i9, AbstractC7133a.f31093c);
        m26222L(view);
        return super.mo15772l(coordinatorLayout, view, i8);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: t */
    public void mo15780t(CoordinatorLayout coordinatorLayout, View view, View view2, int i8, int i9, int i10, int i11, int i12, int[] iArr) {
        if (i9 > 0) {
            m26227O(view);
        } else if (i9 < 0) {
            m26229Q(view);
        }
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22980a = new LinkedHashSet();
        this.f22985f = 0;
        this.f22988i = true;
        this.f22989j = 2;
        this.f22990k = 0;
        this.f22992m = 0;
        this.f22993n = 0;
    }

    /* JADX INFO: renamed from: com.google.android.material.behavior.HideBottomViewOnScrollBehavior$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class ViewOnAttachStateChangeListenerC5372a implements View.OnAttachStateChangeListener {
        ViewOnAttachStateChangeListenerC5372a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (HideBottomViewOnScrollBehavior.this.f22987h == null || HideBottomViewOnScrollBehavior.this.f22986g == null) {
                return;
            }
            HideBottomViewOnScrollBehavior.this.f22986g.removeTouchExplorationStateChangeListener(HideBottomViewOnScrollBehavior.this.f22987h);
            HideBottomViewOnScrollBehavior.this.f22987h = null;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
