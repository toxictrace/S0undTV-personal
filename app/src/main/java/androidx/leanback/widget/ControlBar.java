package androidx.leanback.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class ControlBar extends LinearLayout {

    /* JADX INFO: renamed from: n */
    private int f16413n;

    /* JADX INFO: renamed from: o */
    int f16414o;

    /* JADX INFO: renamed from: p */
    boolean f16415p;

    public ControlBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16414o = -1;
        this.f16415p = true;
    }

    /* JADX INFO: renamed from: a */
    int m17972a() {
        if (this.f16415p) {
            return getChildCount() / 2;
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i8, int i9) {
        if (i8 != 33 && i8 != 130) {
            super.addFocusables(arrayList, i8, i9);
            return;
        }
        int i10 = this.f16414o;
        if (i10 >= 0 && i10 < getChildCount()) {
            arrayList.add(getChildAt(this.f16414o));
        } else if (getChildCount() > 0) {
            arrayList.add(getChildAt(m17972a()));
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i8, int i9) {
        super.onMeasure(i8, i9);
        if (this.f16413n <= 0) {
            return;
        }
        int i10 = 0;
        int i11 = 0;
        while (i10 < getChildCount() - 1) {
            View childAt = getChildAt(i10);
            i10++;
            View childAt2 = getChildAt(i10);
            int measuredWidth = this.f16413n - ((childAt.getMeasuredWidth() + childAt2.getMeasuredWidth()) / 2);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt2.getLayoutParams();
            int marginStart = measuredWidth - layoutParams.getMarginStart();
            layoutParams.setMarginStart(measuredWidth);
            childAt2.setLayoutParams(layoutParams);
            i11 += marginStart;
        }
        setMeasuredDimension(getMeasuredWidth() + i11, getMeasuredHeight());
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i8, Rect rect) {
        if (getChildCount() > 0) {
            int i9 = this.f16414o;
            if (getChildAt((i9 < 0 || i9 >= getChildCount()) ? m17972a() : this.f16414o).requestFocus(i8, rect)) {
                return true;
            }
        }
        return super.onRequestFocusInDescendants(i8, rect);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        super.requestChildFocus(view, view2);
        this.f16414o = indexOfChild(view);
    }
}
