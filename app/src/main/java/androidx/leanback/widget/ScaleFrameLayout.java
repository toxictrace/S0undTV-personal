package androidx.leanback.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class ScaleFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: n */
    private float f16718n;

    /* JADX INFO: renamed from: o */
    private float f16719o;

    /* JADX INFO: renamed from: p */
    private float f16720p;

    public ScaleFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: a */
    private static int m18444a(int i8, float f9) {
        return f9 == 1.0f ? i8 : View.MeasureSpec.makeMeasureSpec((int) ((View.MeasureSpec.getSize(i8) / f9) + 0.5f), View.MeasureSpec.getMode(i8));
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i8, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i8, layoutParams);
        view.setScaleX(this.f16720p);
        view.setScaleY(this.f16720p);
    }

    @Override // android.view.ViewGroup
    protected boolean addViewInLayout(View view, int i8, ViewGroup.LayoutParams layoutParams, boolean z8) {
        boolean zAddViewInLayout = super.addViewInLayout(view, i8, layoutParams, z8);
        if (zAddViewInLayout) {
            view.setScaleX(this.f16720p);
            view.setScaleY(this.f16720p);
        }
        return zAddViewInLayout;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00de  */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        int paddingLeft;
        int i12;
        int paddingRight;
        int paddingTop;
        int i13;
        int paddingBottom;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        ScaleFrameLayout scaleFrameLayout = this;
        int childCount = scaleFrameLayout.getChildCount();
        int layoutDirection = scaleFrameLayout.getLayoutDirection();
        float width = layoutDirection == 1 ? scaleFrameLayout.getWidth() - scaleFrameLayout.getPivotX() : scaleFrameLayout.getPivotX();
        if (scaleFrameLayout.f16718n != 1.0f) {
            int paddingLeft2 = scaleFrameLayout.getPaddingLeft();
            float f9 = scaleFrameLayout.f16718n;
            paddingLeft = paddingLeft2 + ((int) ((width - (width / f9)) + 0.5f));
            i12 = (int) ((((i10 - i8) - width) / f9) + width + 0.5f);
            paddingRight = scaleFrameLayout.getPaddingRight();
        } else {
            paddingLeft = scaleFrameLayout.getPaddingLeft();
            i12 = i10 - i8;
            paddingRight = scaleFrameLayout.getPaddingRight();
        }
        int i20 = i12 - paddingRight;
        float pivotY = scaleFrameLayout.getPivotY();
        if (scaleFrameLayout.f16719o != 1.0f) {
            int paddingTop2 = scaleFrameLayout.getPaddingTop();
            float f10 = scaleFrameLayout.f16719o;
            paddingTop = paddingTop2 + ((int) ((pivotY - (pivotY / f10)) + 0.5f));
            i13 = (int) ((((i11 - i9) - pivotY) / f10) + pivotY + 0.5f);
            paddingBottom = scaleFrameLayout.getPaddingBottom();
        } else {
            paddingTop = scaleFrameLayout.getPaddingTop();
            i13 = i11 - i9;
            paddingBottom = scaleFrameLayout.getPaddingBottom();
        }
        int i21 = i13 - paddingBottom;
        int i22 = 0;
        while (i22 < childCount) {
            View childAt = scaleFrameLayout.getChildAt(i22);
            if (childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i23 = layoutParams.gravity;
                if (i23 == -1) {
                    i23 = 8388659;
                }
                int absoluteGravity = Gravity.getAbsoluteGravity(i23, layoutDirection);
                int i24 = i23 & 112;
                int i25 = absoluteGravity & 7;
                if (i25 != 1) {
                    if (i25 != 5) {
                        i16 = layoutParams.leftMargin + paddingLeft;
                    } else {
                        i14 = i20 - measuredWidth;
                        i15 = layoutParams.rightMargin;
                    }
                    if (i24 == 16) {
                        i17 = (((i21 - paddingTop) - measuredHeight) / 2) + paddingTop + layoutParams.topMargin;
                        i18 = layoutParams.bottomMargin;
                    } else if (i24 == 48 && i24 == 80) {
                        i17 = i21 - measuredHeight;
                        i18 = layoutParams.bottomMargin;
                    } else {
                        i19 = i + paddingTop;
                        childAt.layout(i16, i19, measuredWidth + i16, measuredHeight + i19);
                        childAt.setPivotX(width - i16);
                        childAt.setPivotY(pivotY - i19);
                    }
                    i19 = i17 - i18;
                    childAt.layout(i16, i19, measuredWidth + i16, measuredHeight + i19);
                    childAt.setPivotX(width - i16);
                    childAt.setPivotY(pivotY - i19);
                } else {
                    i14 = (((i20 - paddingLeft) - measuredWidth) / 2) + paddingLeft + layoutParams.leftMargin;
                    i15 = layoutParams.rightMargin;
                }
                i16 = i14 - i15;
                if (i24 == 16) {
                    int i26 = i24 == 48 ? layoutParams.topMargin : layoutParams.topMargin;
                    i19 = i26 + paddingTop;
                    childAt.layout(i16, i19, measuredWidth + i16, measuredHeight + i19);
                    childAt.setPivotX(width - i16);
                    childAt.setPivotY(pivotY - i19);
                } else {
                    i17 = (((i21 - paddingTop) - measuredHeight) / 2) + paddingTop + layoutParams.topMargin;
                    i18 = layoutParams.bottomMargin;
                }
                i19 = i17 - i18;
                childAt.layout(i16, i19, measuredWidth + i16, measuredHeight + i19);
                childAt.setPivotX(width - i16);
                childAt.setPivotY(pivotY - i19);
            }
            i22++;
            scaleFrameLayout = this;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i8, int i9) {
        float f9 = this.f16718n;
        if (f9 == 1.0f && this.f16719o == 1.0f) {
            super.onMeasure(i8, i9);
        } else {
            super.onMeasure(m18444a(i8, f9), m18444a(i9, this.f16719o));
            setMeasuredDimension((int) ((getMeasuredWidth() * this.f16718n) + 0.5f), (int) ((getMeasuredHeight() * this.f16719o) + 0.5f));
        }
    }

    public void setChildScale(float f9) {
        if (this.f16720p != f9) {
            this.f16720p = f9;
            for (int i8 = 0; i8 < getChildCount(); i8++) {
                getChildAt(i8).setScaleX(f9);
                getChildAt(i8).setScaleY(f9);
            }
        }
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        throw new UnsupportedOperationException();
    }

    public void setLayoutScaleX(float f9) {
        if (f9 != this.f16718n) {
            this.f16718n = f9;
            requestLayout();
        }
    }

    public void setLayoutScaleY(float f9) {
        if (f9 != this.f16719o) {
            this.f16719o = f9;
            requestLayout();
        }
    }

    public ScaleFrameLayout(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f16718n = 1.0f;
        this.f16719o = 1.0f;
        this.f16720p = 1.0f;
    }
}
