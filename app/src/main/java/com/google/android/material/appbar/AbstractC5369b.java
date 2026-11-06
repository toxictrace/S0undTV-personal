package com.google.android.material.appbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.List;
import p081J.AbstractC1182a;
import p135P.C1935y0;

/* JADX INFO: renamed from: com.google.android.material.appbar.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5369b extends AbstractC5370c {

    /* JADX INFO: renamed from: d */
    final Rect f22963d;

    /* JADX INFO: renamed from: e */
    final Rect f22964e;

    /* JADX INFO: renamed from: f */
    private int f22965f;

    /* JADX INFO: renamed from: g */
    private int f22966g;

    public AbstractC5369b() {
        this.f22963d = new Rect();
        this.f22964e = new Rect();
        this.f22965f = 0;
    }

    /* JADX INFO: renamed from: L */
    private static int m26204L(int i8) {
        if (i8 == 0) {
            return 8388659;
        }
        return i8;
    }

    @Override // com.google.android.material.appbar.AbstractC5370c
    /* JADX INFO: renamed from: F */
    protected void mo26205F(CoordinatorLayout coordinatorLayout, View view, int i8) {
        View viewMo26190G = mo26190G(coordinatorLayout.m15751q(view));
        if (viewMo26190G == null) {
            super.mo26205F(coordinatorLayout, view, i8);
            this.f22965f = 0;
            return;
        }
        CoordinatorLayout.C3460e c3460e = (CoordinatorLayout.C3460e) view.getLayoutParams();
        Rect rect = this.f22963d;
        rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c3460e).leftMargin, viewMo26190G.getBottom() + ((ViewGroup.MarginLayoutParams) c3460e).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c3460e).rightMargin, ((coordinatorLayout.getHeight() + viewMo26190G.getBottom()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c3460e).bottomMargin);
        C1935y0 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null && coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            rect.left += lastWindowInsets.m9270k();
            rect.right -= lastWindowInsets.m9271l();
        }
        Rect rect2 = this.f22964e;
        Gravity.apply(m26204L(c3460e.f14978c), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i8);
        int iM26206H = m26206H(viewMo26190G);
        view.layout(rect2.left, rect2.top - iM26206H, rect2.right, rect2.bottom - iM26206H);
        this.f22965f = rect2.top - viewMo26190G.getBottom();
    }

    /* JADX INFO: renamed from: G */
    abstract View mo26190G(List list);

    /* JADX INFO: renamed from: H */
    final int m26206H(View view) {
        if (this.f22966g == 0) {
            return 0;
        }
        float fMo26191I = mo26191I(view);
        int i8 = this.f22966g;
        return AbstractC1182a.m5229b((int) (fMo26191I * i8), 0, i8);
    }

    /* JADX INFO: renamed from: I */
    abstract float mo26191I(View view);

    /* JADX INFO: renamed from: J */
    int mo26192J(View view) {
        return view.getMeasuredHeight();
    }

    /* JADX INFO: renamed from: K */
    final int m26207K() {
        return this.f22965f;
    }

    /* JADX INFO: renamed from: M */
    public final void m26208M(int i8) {
        this.f22966g = i8;
    }

    /* JADX INFO: renamed from: N */
    protected boolean mo26209N() {
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: m */
    public boolean mo15773m(CoordinatorLayout coordinatorLayout, View view, int i8, int i9, int i10, int i11) {
        View viewMo26190G;
        C1935y0 lastWindowInsets;
        int i12 = view.getLayoutParams().height;
        if ((i12 != -1 && i12 != -2) || (viewMo26190G = mo26190G(coordinatorLayout.m15751q(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i10);
        if (size <= 0) {
            size = coordinatorLayout.getHeight();
        } else if (viewMo26190G.getFitsSystemWindows() && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
            size += lastWindowInsets.m9272m() + lastWindowInsets.m9269j();
        }
        int iMo26192J = size + mo26192J(viewMo26190G);
        int measuredHeight = viewMo26190G.getMeasuredHeight();
        if (mo26209N()) {
            view.setTranslationY(-measuredHeight);
        } else {
            view.setTranslationY(0.0f);
            iMo26192J -= measuredHeight;
        }
        coordinatorLayout.m15741H(view, i8, i9, View.MeasureSpec.makeMeasureSpec(iMo26192J, i12 == -1 ? 1073741824 : Integer.MIN_VALUE), i11);
        return true;
    }

    public AbstractC5369b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22963d = new Rect();
        this.f22964e = new Rect();
        this.f22965f = 0;
    }
}
