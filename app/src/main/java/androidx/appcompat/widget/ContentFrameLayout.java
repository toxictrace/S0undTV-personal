package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: n */
    private TypedValue f13733n;

    /* JADX INFO: renamed from: o */
    private TypedValue f13734o;

    /* JADX INFO: renamed from: p */
    private TypedValue f13735p;

    /* JADX INFO: renamed from: q */
    private TypedValue f13736q;

    /* JADX INFO: renamed from: r */
    private TypedValue f13737r;

    /* JADX INFO: renamed from: s */
    private TypedValue f13738s;

    /* JADX INFO: renamed from: t */
    private final Rect f13739t;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ContentFrameLayout$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC3359a {
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f13737r == null) {
            this.f13737r = new TypedValue();
        }
        return this.f13737r;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f13738s == null) {
            this.f13738s = new TypedValue();
        }
        return this.f13738s;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f13735p == null) {
            this.f13735p = new TypedValue();
        }
        return this.f13735p;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f13736q == null) {
            this.f13736q = new TypedValue();
        }
        return this.f13736q;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f13733n == null) {
            this.f13733n = new TypedValue();
        }
        return this.f13733n;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f13734o == null) {
            this.f13734o = new TypedValue();
        }
        return this.f13734o;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00db  */
    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i8, int i9) {
        boolean z8;
        int i10;
        int i11;
        float fraction;
        int i12;
        int i13;
        float fraction2;
        int i14;
        int i15;
        float fraction3;
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        boolean z9 = true;
        boolean z10 = displayMetrics.widthPixels < displayMetrics.heightPixels;
        int mode = View.MeasureSpec.getMode(i8);
        int mode2 = View.MeasureSpec.getMode(i9);
        if (mode != Integer.MIN_VALUE) {
            z8 = false;
        } else {
            TypedValue typedValue = z10 ? this.f13736q : this.f13735p;
            if (typedValue == null || (i14 = typedValue.type) == 0) {
                z8 = false;
            } else {
                if (i14 == 5) {
                    fraction3 = typedValue.getDimension(displayMetrics);
                } else {
                    if (i14 == 6) {
                        int i16 = displayMetrics.widthPixels;
                        fraction3 = typedValue.getFraction(i16, i16);
                    } else {
                        i15 = 0;
                    }
                    if (i15 > 0) {
                        Rect rect = this.f13739t;
                        i8 = View.MeasureSpec.makeMeasureSpec(Math.min(i15 - (rect.left + rect.right), View.MeasureSpec.getSize(i8)), 1073741824);
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                }
                i15 = (int) fraction3;
                if (i15 > 0) {
                    Rect rect2 = this.f13739t;
                    i8 = View.MeasureSpec.makeMeasureSpec(Math.min(i15 - (rect2.left + rect2.right), View.MeasureSpec.getSize(i8)), 1073741824);
                    z8 = true;
                } else {
                    z8 = false;
                }
            }
        }
        if (mode2 == Integer.MIN_VALUE) {
            TypedValue typedValue2 = z10 ? this.f13737r : this.f13738s;
            if (typedValue2 != null && (i12 = typedValue2.type) != 0) {
                if (i12 == 5) {
                    fraction2 = typedValue2.getDimension(displayMetrics);
                } else {
                    if (i12 == 6) {
                        int i17 = displayMetrics.heightPixels;
                        fraction2 = typedValue2.getFraction(i17, i17);
                    } else {
                        i13 = 0;
                    }
                    if (i13 > 0) {
                        Rect rect3 = this.f13739t;
                        i9 = View.MeasureSpec.makeMeasureSpec(Math.min(i13 - (rect3.top + rect3.bottom), View.MeasureSpec.getSize(i9)), 1073741824);
                    }
                }
                i13 = (int) fraction2;
                if (i13 > 0) {
                    Rect rect4 = this.f13739t;
                    i9 = View.MeasureSpec.makeMeasureSpec(Math.min(i13 - (rect4.top + rect4.bottom), View.MeasureSpec.getSize(i9)), 1073741824);
                }
            }
        }
        super.onMeasure(i8, i9);
        int measuredWidth = getMeasuredWidth();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        if (z8 || mode != Integer.MIN_VALUE) {
            z9 = false;
        } else {
            TypedValue typedValue3 = z10 ? this.f13734o : this.f13733n;
            if (typedValue3 == null || (i10 = typedValue3.type) == 0) {
                z9 = false;
            } else {
                if (i10 == 5) {
                    fraction = typedValue3.getDimension(displayMetrics);
                } else {
                    if (i10 == 6) {
                        int i18 = displayMetrics.widthPixels;
                        fraction = typedValue3.getFraction(i18, i18);
                    } else {
                        i11 = 0;
                    }
                    if (i11 > 0) {
                        Rect rect5 = this.f13739t;
                        i11 -= rect5.left + rect5.right;
                    }
                    if (measuredWidth < i11) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
                    } else {
                        z9 = false;
                    }
                }
                i11 = (int) fraction;
                if (i11 > 0) {
                    Rect rect6 = this.f13739t;
                    i11 -= rect6.left + rect6.right;
                }
                if (measuredWidth < i11) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
                } else {
                    z9 = false;
                }
            }
        }
        if (z9) {
            super.onMeasure(iMakeMeasureSpec, i9);
        }
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f13739t = new Rect();
    }

    public void setAttachListener(InterfaceC3359a interfaceC3359a) {
    }
}
