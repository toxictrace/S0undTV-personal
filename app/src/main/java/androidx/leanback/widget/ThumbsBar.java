package androidx.leanback.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import p354m0.AbstractC6593d;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class ThumbsBar extends LinearLayout {

    /* JADX INFO: renamed from: n */
    int f16808n;

    /* JADX INFO: renamed from: o */
    int f16809o;

    /* JADX INFO: renamed from: p */
    int f16810p;

    /* JADX INFO: renamed from: q */
    int f16811q;

    /* JADX INFO: renamed from: r */
    int f16812r;

    /* JADX INFO: renamed from: s */
    int f16813s;

    /* JADX INFO: renamed from: t */
    final SparseArray f16814t;

    /* JADX INFO: renamed from: u */
    private boolean f16815u;

    public ThumbsBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: a */
    private int m18495a(int i8) {
        int iM18496c = m18496c(i8 - this.f16811q, this.f16809o + this.f16813s);
        if (iM18496c < 2) {
            iM18496c = 2;
        } else if ((iM18496c & 1) != 0) {
            iM18496c++;
        }
        return iM18496c + 1;
    }

    /* JADX INFO: renamed from: c */
    private static int m18496c(int i8, int i9) {
        return ((i8 + i9) - 1) / i9;
    }

    /* JADX INFO: renamed from: d */
    private void m18497d() {
        while (getChildCount() > this.f16808n) {
            removeView(getChildAt(getChildCount() - 1));
        }
        while (getChildCount() < this.f16808n) {
            addView(m18498b(this), new LinearLayout.LayoutParams(this.f16809o, this.f16810p));
        }
        int heroIndex = getHeroIndex();
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (heroIndex == i8) {
                layoutParams.width = this.f16811q;
                layoutParams.height = this.f16812r;
            } else {
                layoutParams.width = this.f16809o;
                layoutParams.height = this.f16810p;
            }
            childAt.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: renamed from: b */
    protected View m18498b(ViewGroup viewGroup) {
        return new ImageView(viewGroup.getContext());
    }

    public int getHeroIndex() {
        return getChildCount() / 2;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        super.onLayout(z8, i8, i9, i10, i11);
        int heroIndex = getHeroIndex();
        View childAt = getChildAt(heroIndex);
        int width = (getWidth() / 2) - (childAt.getMeasuredWidth() / 2);
        int width2 = (getWidth() / 2) + (childAt.getMeasuredWidth() / 2);
        childAt.layout(width, getPaddingTop(), width2, getPaddingTop() + childAt.getMeasuredHeight());
        int paddingTop = getPaddingTop() + (childAt.getMeasuredHeight() / 2);
        for (int i12 = heroIndex - 1; i12 >= 0; i12--) {
            int i13 = width - this.f16813s;
            View childAt2 = getChildAt(i12);
            childAt2.layout(i13 - childAt2.getMeasuredWidth(), paddingTop - (childAt2.getMeasuredHeight() / 2), i13, (childAt2.getMeasuredHeight() / 2) + paddingTop);
            width = i13 - childAt2.getMeasuredWidth();
        }
        while (true) {
            heroIndex++;
            if (heroIndex >= this.f16808n) {
                return;
            }
            int i14 = width2 + this.f16813s;
            View childAt3 = getChildAt(heroIndex);
            childAt3.layout(i14, paddingTop - (childAt3.getMeasuredHeight() / 2), childAt3.getMeasuredWidth() + i14, (childAt3.getMeasuredHeight() / 2) + paddingTop);
            width2 = i14 + childAt3.getMeasuredWidth();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i8, int i9) {
        int iM18495a;
        super.onMeasure(i8, i9);
        int measuredWidth = getMeasuredWidth();
        if (this.f16815u || this.f16808n == (iM18495a = m18495a(measuredWidth))) {
            return;
        }
        this.f16808n = iM18495a;
        m18497d();
    }

    public void setNumberOfThumbs(int i8) {
        this.f16815u = true;
        this.f16808n = i8;
        m18497d();
    }

    public void setThumbSpace(int i8) {
        this.f16813s = i8;
        requestLayout();
    }

    public ThumbsBar(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f16808n = -1;
        this.f16814t = new SparseArray();
        this.f16815u = false;
        this.f16809o = context.getResources().getDimensionPixelSize(AbstractC6593d.f29022R);
        this.f16810p = context.getResources().getDimensionPixelSize(AbstractC6593d.f29020P);
        this.f16812r = context.getResources().getDimensionPixelSize(AbstractC6593d.f29016L);
        this.f16811q = context.getResources().getDimensionPixelSize(AbstractC6593d.f29015K);
        this.f16813s = context.getResources().getDimensionPixelSize(AbstractC6593d.f29021Q);
    }
}
