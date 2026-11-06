package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import org.joda.time.DateTimeConstants;

/* JADX INFO: renamed from: com.google.android.material.appbar.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5368a extends AbstractC5370c {

    /* JADX INFO: renamed from: d */
    private Runnable f22953d;

    /* JADX INFO: renamed from: e */
    OverScroller f22954e;

    /* JADX INFO: renamed from: f */
    private boolean f22955f;

    /* JADX INFO: renamed from: g */
    private int f22956g;

    /* JADX INFO: renamed from: h */
    private int f22957h;

    /* JADX INFO: renamed from: i */
    private int f22958i;

    /* JADX INFO: renamed from: j */
    private VelocityTracker f22959j;

    /* JADX INFO: renamed from: com.google.android.material.appbar.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class a implements Runnable {

        /* JADX INFO: renamed from: n */
        private final CoordinatorLayout f22960n;

        /* JADX INFO: renamed from: o */
        private final View f22961o;

        a(CoordinatorLayout coordinatorLayout, View view) {
            this.f22960n = coordinatorLayout;
            this.f22961o = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f22961o == null || (overScroller = AbstractC5368a.this.f22954e) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                AbstractC5368a.this.mo26167M(this.f22960n, this.f22961o);
                return;
            }
            AbstractC5368a abstractC5368a = AbstractC5368a.this;
            abstractC5368a.m26203O(this.f22960n, this.f22961o, abstractC5368a.f22954e.getCurrY());
            this.f22961o.postOnAnimation(this);
        }
    }

    public AbstractC5368a() {
        this.f22956g = -1;
        this.f22958i = -1;
    }

    /* JADX INFO: renamed from: H */
    private void m26200H() {
        if (this.f22959j == null) {
            this.f22959j = VelocityTracker.obtain();
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0084  */
    /* JADX WARN: Code duplicated, block: B:33:0x008b A[ADDED_TO_REGION] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: D */
    public boolean mo15760D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z8;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            VelocityTracker velocityTracker3 = this.f22959j;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
                this.f22959j.computeCurrentVelocity(DateTimeConstants.MILLIS_PER_SECOND);
                m26201I(coordinatorLayout, view, -mo26165K(view), 0, this.f22959j.getYVelocity(this.f22956g));
                z8 = true;
            }
            this.f22955f = false;
            this.f22956g = -1;
            velocityTracker = this.f22959j;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f22959j = null;
            }
            velocityTracker2 = this.f22959j;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            if (this.f22955f) {
            }
        }
        if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f22956g);
            if (iFindPointerIndex == -1) {
                return false;
            }
            int y8 = (int) motionEvent.getY(iFindPointerIndex);
            int i8 = this.f22957h - y8;
            this.f22957h = y8;
            m26202N(coordinatorLayout, view, i8, mo26164J(view), 0);
        } else if (actionMasked != 3) {
            if (actionMasked == 6) {
                int i9 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                this.f22956g = motionEvent.getPointerId(i9);
                this.f22957h = (int) (motionEvent.getY(i9) + 0.5f);
            }
        }
        z8 = false;
        velocityTracker2 = this.f22959j;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return !this.f22955f || z8;
        z8 = false;
        this.f22955f = false;
        this.f22956g = -1;
        velocityTracker = this.f22959j;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f22959j = null;
        }
        velocityTracker2 = this.f22959j;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.f22955f) {
        }
    }

    /* JADX INFO: renamed from: G */
    abstract boolean mo26163G(View view);

    /* JADX INFO: renamed from: I */
    final boolean m26201I(CoordinatorLayout coordinatorLayout, View view, int i8, int i9, float f9) {
        Runnable runnable = this.f22953d;
        if (runnable != null) {
            view.removeCallbacks(runnable);
            this.f22953d = null;
        }
        if (this.f22954e == null) {
            this.f22954e = new OverScroller(view.getContext());
        }
        this.f22954e.fling(0, mo26187E(), 0, Math.round(f9), 0, 0, i8, i9);
        if (!this.f22954e.computeScrollOffset()) {
            mo26167M(coordinatorLayout, view);
            return false;
        }
        a aVar = new a(coordinatorLayout, view);
        this.f22953d = aVar;
        view.postOnAnimation(aVar);
        return true;
    }

    /* JADX INFO: renamed from: J */
    abstract int mo26164J(View view);

    /* JADX INFO: renamed from: K */
    abstract int mo26165K(View view);

    /* JADX INFO: renamed from: L */
    abstract int mo26166L();

    /* JADX INFO: renamed from: M */
    abstract void mo26167M(CoordinatorLayout coordinatorLayout, View view);

    /* JADX INFO: renamed from: N */
    final int m26202N(CoordinatorLayout coordinatorLayout, View view, int i8, int i9, int i10) {
        return mo26168P(coordinatorLayout, view, mo26166L() - i8, i9, i10);
    }

    /* JADX INFO: renamed from: O */
    int m26203O(CoordinatorLayout coordinatorLayout, View view, int i8) {
        return mo26168P(coordinatorLayout, view, i8, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: P */
    abstract int mo26168P(CoordinatorLayout coordinatorLayout, View view, int i8, int i9, int i10);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: k */
    public boolean mo15771k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.f22958i < 0) {
            this.f22958i = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f22955f) {
            int i8 = this.f22956g;
            if (i8 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i8)) == -1) {
                return false;
            }
            int y8 = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y8 - this.f22957h) > this.f22958i) {
                this.f22957h = y8;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f22956g = -1;
            int x8 = (int) motionEvent.getX();
            int y9 = (int) motionEvent.getY();
            boolean z8 = mo26163G(view) && coordinatorLayout.m15756z(view, x8, y9);
            this.f22955f = z8;
            if (z8) {
                this.f22957h = y9;
                this.f22956g = motionEvent.getPointerId(0);
                m26200H();
                OverScroller overScroller = this.f22954e;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f22954e.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f22959j;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    public AbstractC5368a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22956g = -1;
        this.f22958i = -1;
    }
}
