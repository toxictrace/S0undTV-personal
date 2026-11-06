package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.support.v4.media.session.AbstractC3307b;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityManager;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.HideViewOnScrollBehavior;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p023C4.AbstractC0264d;
import p027D.AbstractC0274b;
import p395q4.AbstractC6951a;
import p404r4.AbstractC7133a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class HideViewOnScrollBehavior<V extends View> extends CoordinatorLayout.AbstractC3457b {

    /* JADX INFO: renamed from: q */
    private static final int f22997q = AbstractC6951a.f30091v;

    /* JADX INFO: renamed from: r */
    private static final int f22998r = AbstractC6951a.f30093x;

    /* JADX INFO: renamed from: s */
    private static final int f22999s = AbstractC6951a.f30061C;

    /* JADX INFO: renamed from: a */
    private AbstractC5382d f23000a;

    /* JADX INFO: renamed from: b */
    private AccessibilityManager f23001b;

    /* JADX INFO: renamed from: c */
    private AccessibilityManager.TouchExplorationStateChangeListener f23002c;

    /* JADX INFO: renamed from: d */
    private boolean f23003d;

    /* JADX INFO: renamed from: e */
    private final LinkedHashSet f23004e;

    /* JADX INFO: renamed from: f */
    private int f23005f;

    /* JADX INFO: renamed from: g */
    private int f23006g;

    /* JADX INFO: renamed from: h */
    private TimeInterpolator f23007h;

    /* JADX INFO: renamed from: i */
    private TimeInterpolator f23008i;

    /* JADX INFO: renamed from: j */
    private int f23009j;

    /* JADX INFO: renamed from: k */
    private int f23010k;

    /* JADX INFO: renamed from: l */
    private int f23011l;

    /* JADX INFO: renamed from: m */
    private ViewPropertyAnimator f23012m;

    /* JADX INFO: renamed from: n */
    private int f23013n;

    /* JADX INFO: renamed from: o */
    private int f23014o;

    /* JADX INFO: renamed from: p */
    private boolean f23015p;

    /* JADX INFO: renamed from: com.google.android.material.behavior.HideViewOnScrollBehavior$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5375b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f23017a;

        C5375b(View view) {
            this.f23017a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideViewOnScrollBehavior.this.f23012m = null;
            if (HideViewOnScrollBehavior.this.f23010k == 1 && this.f23017a.getVisibility() == 0) {
                this.f23017a.setVisibility(4);
            }
        }
    }

    public HideViewOnScrollBehavior() {
        this.f23003d = true;
        this.f23004e = new LinkedHashSet();
        this.f23009j = 0;
        this.f23010k = 2;
        this.f23011l = 0;
        this.f23013n = 0;
        this.f23014o = 0;
        this.f23015p = false;
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ void m26231E(HideViewOnScrollBehavior hideViewOnScrollBehavior, View view, boolean z8) {
        if (hideViewOnScrollBehavior.f23003d && z8 && hideViewOnScrollBehavior.m26246P()) {
            hideViewOnScrollBehavior.m26247S(view);
        }
    }

    /* JADX INFO: renamed from: K */
    private void m26237K(View view, int i8, long j8, TimeInterpolator timeInterpolator) {
        this.f23012m = this.f23000a.mo26265d(view, i8).setInterpolator(timeInterpolator).setDuration(j8).setListener(new C5375b(view));
    }

    /* JADX INFO: renamed from: L */
    private void m26238L(final View view) {
        if (this.f23001b == null) {
            this.f23001b = (AccessibilityManager) AbstractC0274b.m1185h(view.getContext(), AccessibilityManager.class);
        }
        if (this.f23001b == null || this.f23002c != null) {
            return;
        }
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: s4.b
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z8) {
                HideViewOnScrollBehavior.m26231E(this.f31402a, view, z8);
            }
        };
        this.f23002c = touchExplorationStateChangeListener;
        this.f23001b.addTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
        view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC5374a());
    }

    /* JADX INFO: renamed from: M */
    private boolean m26239M(int i8) {
        return i8 == 80 || i8 == 81;
    }

    /* JADX INFO: renamed from: N */
    private boolean m26240N(int i8) {
        return i8 == 3 || i8 == 19;
    }

    /* JADX INFO: renamed from: Q */
    private void m26241Q(View view, int i8) {
        if (this.f23015p) {
            return;
        }
        int i9 = ((CoordinatorLayout.C3460e) view.getLayoutParams()).f14978c;
        if (m26239M(i9)) {
            m26242R(1);
        } else {
            m26242R(m26240N(Gravity.getAbsoluteGravity(i9, i8)) ? 2 : 0);
        }
    }

    /* JADX INFO: renamed from: R */
    private void m26242R(int i8) {
        AbstractC5382d abstractC5382d = this.f23000a;
        if (abstractC5382d == null || abstractC5382d.mo26264c() != i8) {
            if (i8 == 0) {
                this.f23000a = new C5381c();
                return;
            }
            if (i8 == 1) {
                this.f23000a = new C5379a();
                return;
            }
            if (i8 == 2) {
                this.f23000a = new C5380b();
                return;
            }
            throw new IllegalArgumentException("Invalid view edge position value: " + i8 + ". Must be 0, 1 or 2.");
        }
    }

    /* JADX INFO: renamed from: W */
    private void m26243W(View view, int i8) {
        this.f23010k = i8;
        m26244X(view, i8);
        Iterator it = this.f23004e.iterator();
        if (it.hasNext()) {
            AbstractC3307b.m14783a(it.next());
            throw null;
        }
    }

    /* JADX INFO: renamed from: X */
    private void m26244X(View view, int i8) {
        if (i8 == 1) {
            if (view.hasFocus()) {
                view.clearFocus();
            }
            if (view.getImportantForAccessibility() != 4) {
                this.f23013n = view.getImportantForAccessibility();
            }
            if (view.getVisibility() != 4) {
                this.f23014o = view.getVisibility();
            }
            view.setImportantForAccessibility(4);
            return;
        }
        if (i8 == 2) {
            if (view.getImportantForAccessibility() == 4) {
                view.setImportantForAccessibility(this.f23013n);
            }
            if (view.getVisibility() == 4) {
                view.setVisibility(this.f23014o);
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: A */
    public boolean mo15757A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i8, int i9) {
        return i8 == 2;
    }

    /* JADX INFO: renamed from: O */
    public boolean m26245O() {
        return this.f23010k == 2;
    }

    /* JADX INFO: renamed from: P */
    public boolean m26246P() {
        return this.f23010k == 1;
    }

    /* JADX INFO: renamed from: S */
    public void m26247S(View view) {
        m26248T(view, true);
    }

    /* JADX INFO: renamed from: T */
    public void m26248T(View view, boolean z8) {
        if (m26245O()) {
            return;
        }
        m26243W(view, 2);
        ViewPropertyAnimator viewPropertyAnimator = this.f23012m;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        int iMo26263b = this.f23000a.mo26263b();
        if (z8) {
            m26237K(view, iMo26263b, this.f23005f, this.f23007h);
        } else {
            this.f23000a.mo26266e(view, iMo26263b);
        }
    }

    /* JADX INFO: renamed from: U */
    public void m26249U(View view) {
        m26250V(view, true);
    }

    /* JADX INFO: renamed from: V */
    public void m26250V(View view, boolean z8) {
        AccessibilityManager accessibilityManager;
        if (m26246P() || (this.f23003d && (accessibilityManager = this.f23001b) != null && accessibilityManager.isTouchExplorationEnabled())) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f23012m;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        m26243W(view, 1);
        int i8 = this.f23009j + this.f23011l;
        if (z8) {
            m26237K(view, i8, this.f23006g, this.f23008i);
            return;
        }
        this.f23000a.mo26266e(view, i8);
        if (view.getVisibility() == 0) {
            view.setVisibility(4);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: l */
    public boolean mo15772l(CoordinatorLayout coordinatorLayout, View view, int i8) {
        m26238L(view);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        m26241Q(view, i8);
        this.f23009j = this.f23000a.mo26262a(view, marginLayoutParams);
        this.f23005f = AbstractC0264d.m1116f(view.getContext(), f22997q, 225);
        this.f23006g = AbstractC0264d.m1116f(view.getContext(), f22998r, 175);
        Context context = view.getContext();
        int i9 = f22999s;
        this.f23007h = AbstractC0264d.m1117g(context, i9, AbstractC7133a.f31094d);
        this.f23008i = AbstractC0264d.m1117g(view.getContext(), i9, AbstractC7133a.f31093c);
        return super.mo15772l(coordinatorLayout, view, i8);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: t */
    public void mo15780t(CoordinatorLayout coordinatorLayout, View view, View view2, int i8, int i9, int i10, int i11, int i12, int[] iArr) {
        if (i9 > 0) {
            m26249U(view);
        } else if (i9 < 0) {
            m26247S(view);
        }
    }

    public HideViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23003d = true;
        this.f23004e = new LinkedHashSet();
        this.f23009j = 0;
        this.f23010k = 2;
        this.f23011l = 0;
        this.f23013n = 0;
        this.f23014o = 0;
        this.f23015p = false;
    }

    /* JADX INFO: renamed from: com.google.android.material.behavior.HideViewOnScrollBehavior$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class ViewOnAttachStateChangeListenerC5374a implements View.OnAttachStateChangeListener {
        ViewOnAttachStateChangeListenerC5374a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (HideViewOnScrollBehavior.this.f23002c == null || HideViewOnScrollBehavior.this.f23001b == null) {
                return;
            }
            HideViewOnScrollBehavior.this.f23001b.removeTouchExplorationStateChangeListener(HideViewOnScrollBehavior.this.f23002c);
            HideViewOnScrollBehavior.this.f23002c = null;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
