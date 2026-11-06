package androidx.leanback.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.leanback.widget.F */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3665F extends AbstractC3731f0 {

    /* JADX INFO: renamed from: e */
    int f16466e;

    /* JADX INFO: renamed from: f */
    int f16467f;

    /* JADX INFO: renamed from: g */
    private int[] f16468g = new int[2];

    /* JADX INFO: renamed from: h */
    private Rect f16469h = new Rect();

    @Override // androidx.leanback.widget.AbstractC3731f0
    /* JADX INFO: renamed from: d */
    protected void mo18050d(View view) {
        m18588b().addView(view);
    }

    @Override // androidx.leanback.widget.AbstractC3731f0
    /* JADX INFO: renamed from: e */
    protected void mo18051e(View view) {
        int width = m18588b().getWidth() - m18588b().getPaddingRight();
        int paddingLeft = m18588b().getPaddingLeft();
        view.measure(0, 0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        boolean z8 = view.getLayoutDirection() == 1;
        if (!z8 && this.f16466e + view.getMeasuredWidth() > width) {
            marginLayoutParams.leftMargin = width - view.getMeasuredWidth();
        } else if (z8 && this.f16466e < paddingLeft) {
            marginLayoutParams.leftMargin = paddingLeft;
        } else if (z8) {
            marginLayoutParams.leftMargin = this.f16467f - view.getMeasuredWidth();
        } else {
            marginLayoutParams.leftMargin = this.f16466e;
        }
        view.requestLayout();
    }

    /* JADX INFO: renamed from: k */
    public void m18052k(HorizontalGridView horizontalGridView, View view, Object obj) {
        ViewGroup viewGroupM18588b = m18588b();
        horizontalGridView.m18578T1(view, this.f16468g);
        this.f16469h.set(0, 0, view.getWidth(), view.getHeight());
        viewGroupM18588b.offsetDescendantRectToMyCoords(view, this.f16469h);
        Rect rect = this.f16469h;
        int i8 = rect.left;
        int i9 = this.f16468g[0];
        this.f16466e = i8 - i9;
        this.f16467f = rect.right - i9;
        m18590f(obj);
    }
}
