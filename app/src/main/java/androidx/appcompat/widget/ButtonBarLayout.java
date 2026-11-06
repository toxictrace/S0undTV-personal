package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import p135P.AbstractC1883a0;
import p297g.AbstractC6156e;
import p297g.AbstractC6160i;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class ButtonBarLayout extends LinearLayout {

    /* JADX INFO: renamed from: n */
    private boolean f13730n;

    /* JADX INFO: renamed from: o */
    private boolean f13731o;

    /* JADX INFO: renamed from: p */
    private int f13732p;

    public ButtonBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13732p = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6160i.f27670q0);
        AbstractC1883a0.m8987b0(this, context, AbstractC6160i.f27670q0, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        this.f13730n = typedArrayObtainStyledAttributes.getBoolean(AbstractC6160i.f27674r0, true);
        typedArrayObtainStyledAttributes.recycle();
        if (getOrientation() == 1) {
            setStacked(this.f13730n);
        }
    }

    /* JADX INFO: renamed from: a */
    private int m15121a(int i8) {
        int childCount = getChildCount();
        while (i8 < childCount) {
            if (getChildAt(i8).getVisibility() == 0) {
                return i8;
            }
            i8++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    private boolean m15122b() {
        return this.f13731o;
    }

    private void setStacked(boolean z8) {
        if (this.f13731o != z8) {
            if (!z8 || this.f13730n) {
                this.f13731o = z8;
                setOrientation(z8 ? 1 : 0);
                setGravity(z8 ? 8388613 : 80);
                View viewFindViewById = findViewById(AbstractC6156e.f27470n);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(z8 ? 8 : 4);
                }
                for (int childCount = getChildCount() - 2; childCount >= 0; childCount--) {
                    bringChildToFront(getChildAt(childCount));
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i8, int i9) {
        int iMakeMeasureSpec;
        boolean z8;
        int size = View.MeasureSpec.getSize(i8);
        int paddingBottom = 0;
        if (this.f13730n) {
            if (size > this.f13732p && m15122b()) {
                setStacked(false);
            }
            this.f13732p = size;
        }
        if (m15122b() || View.MeasureSpec.getMode(i8) != 1073741824) {
            iMakeMeasureSpec = i8;
            z8 = false;
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
            z8 = true;
        }
        super.onMeasure(iMakeMeasureSpec, i9);
        if (this.f13730n && !m15122b() && (getMeasuredWidthAndState() & (-16777216)) == 16777216) {
            setStacked(true);
            z8 = true;
        }
        if (z8) {
            super.onMeasure(i8, i9);
        }
        int iM15121a = m15121a(0);
        if (iM15121a >= 0) {
            View childAt = getChildAt(iM15121a);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            int paddingTop = getPaddingTop() + childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (m15122b()) {
                int iM15121a2 = m15121a(iM15121a + 1);
                if (iM15121a2 >= 0) {
                    paddingTop += getChildAt(iM15121a2).getPaddingTop() + ((int) (getResources().getDisplayMetrics().density * 16.0f));
                }
                paddingBottom = paddingTop;
            } else {
                paddingBottom = paddingTop + getPaddingBottom();
            }
        }
        if (AbstractC1883a0.m9028x(this) != paddingBottom) {
            setMinimumHeight(paddingBottom);
            if (i9 == 0) {
                super.onMeasure(i8, i9);
            }
        }
    }

    public void setAllowStacking(boolean z8) {
        if (this.f13730n != z8) {
            this.f13730n = z8;
            if (!z8 && m15122b()) {
                setStacked(false);
            }
            requestLayout();
        }
    }
}
