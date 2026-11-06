package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import p135P.AbstractC1883a0;
import p135P.AbstractC1928v;
import p297g.AbstractC6160i;

/* JADX INFO: renamed from: androidx.appcompat.widget.N */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3370N extends ViewGroup {

    /* JADX INFO: renamed from: A */
    private int f13779A;

    /* JADX INFO: renamed from: B */
    private int f13780B;

    /* JADX INFO: renamed from: n */
    private boolean f13781n;

    /* JADX INFO: renamed from: o */
    private int f13782o;

    /* JADX INFO: renamed from: p */
    private int f13783p;

    /* JADX INFO: renamed from: q */
    private int f13784q;

    /* JADX INFO: renamed from: r */
    private int f13785r;

    /* JADX INFO: renamed from: s */
    private int f13786s;

    /* JADX INFO: renamed from: t */
    private float f13787t;

    /* JADX INFO: renamed from: u */
    private boolean f13788u;

    /* JADX INFO: renamed from: v */
    private int[] f13789v;

    /* JADX INFO: renamed from: w */
    private int[] f13790w;

    /* JADX INFO: renamed from: x */
    private Drawable f13791x;

    /* JADX INFO: renamed from: y */
    private int f13792y;

    /* JADX INFO: renamed from: z */
    private int f13793z;

    /* JADX INFO: renamed from: androidx.appcompat.widget.N$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a extends LinearLayout.LayoutParams {
        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public a(int i8, int i9) {
            super(i8, i9);
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    public AbstractC3370N(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    /* JADX INFO: renamed from: h */
    private void m15170h(int i8, int i9) {
        int i10;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        int i11 = 0;
        while (i11 < i8) {
            View viewM15180p = m15180p(i11);
            if (viewM15180p.getVisibility() != 8) {
                a aVar = (a) viewM15180p.getLayoutParams();
                if (((LinearLayout.LayoutParams) aVar).height == -1) {
                    int i12 = ((LinearLayout.LayoutParams) aVar).width;
                    ((LinearLayout.LayoutParams) aVar).width = viewM15180p.getMeasuredWidth();
                    i10 = i9;
                    measureChildWithMargins(viewM15180p, i10, 0, iMakeMeasureSpec, 0);
                    ((LinearLayout.LayoutParams) aVar).width = i12;
                } else {
                    i10 = i9;
                }
            } else {
                i10 = i9;
            }
            i11++;
            i9 = i10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    /* JADX INFO: renamed from: i */
    private void m15171i(int i8, int i9) {
        int i10;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int i11 = 0;
        while (i11 < i8) {
            View viewM15180p = m15180p(i11);
            if (viewM15180p.getVisibility() != 8) {
                a aVar = (a) viewM15180p.getLayoutParams();
                if (((LinearLayout.LayoutParams) aVar).width == -1) {
                    int i12 = ((LinearLayout.LayoutParams) aVar).height;
                    ((LinearLayout.LayoutParams) aVar).height = viewM15180p.getMeasuredHeight();
                    i10 = i9;
                    measureChildWithMargins(viewM15180p, iMakeMeasureSpec, 0, i10, 0);
                    ((LinearLayout.LayoutParams) aVar).height = i12;
                } else {
                    i10 = i9;
                }
            } else {
                i10 = i9;
            }
            i11++;
            i9 = i10;
        }
    }

    /* JADX INFO: renamed from: x */
    private void m15172x(View view, int i8, int i9, int i10, int i11) {
        view.layout(i8, i9, i10 + i8, i11 + i9);
    }

    /* JADX INFO: renamed from: b */
    void m15173b(Canvas canvas) {
        int right;
        int left;
        int i8;
        int virtualChildCount = getVirtualChildCount();
        boolean zM15435a = AbstractC3412i0.m15435a(this);
        for (int i9 = 0; i9 < virtualChildCount; i9++) {
            View viewM15180p = m15180p(i9);
            if (viewM15180p != null && viewM15180p.getVisibility() != 8 && m15181q(i9)) {
                a aVar = (a) viewM15180p.getLayoutParams();
                m15176g(canvas, zM15435a ? viewM15180p.getRight() + ((LinearLayout.LayoutParams) aVar).rightMargin : (viewM15180p.getLeft() - ((LinearLayout.LayoutParams) aVar).leftMargin) - this.f13792y);
            }
        }
        if (m15181q(virtualChildCount)) {
            View viewM15180p2 = m15180p(virtualChildCount - 1);
            if (viewM15180p2 != null) {
                a aVar2 = (a) viewM15180p2.getLayoutParams();
                if (zM15435a) {
                    left = viewM15180p2.getLeft() - ((LinearLayout.LayoutParams) aVar2).leftMargin;
                    i8 = this.f13792y;
                    right = left - i8;
                } else {
                    right = viewM15180p2.getRight() + ((LinearLayout.LayoutParams) aVar2).rightMargin;
                }
            } else if (zM15435a) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i8 = this.f13792y;
                right = left - i8;
            }
            m15176g(canvas, right);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    /* JADX INFO: renamed from: e */
    void m15174e(Canvas canvas) {
        int virtualChildCount = getVirtualChildCount();
        for (int i8 = 0; i8 < virtualChildCount; i8++) {
            View viewM15180p = m15180p(i8);
            if (viewM15180p != null && viewM15180p.getVisibility() != 8 && m15181q(i8)) {
                m15175f(canvas, (viewM15180p.getTop() - ((LinearLayout.LayoutParams) ((a) viewM15180p.getLayoutParams())).topMargin) - this.f13793z);
            }
        }
        if (m15181q(virtualChildCount)) {
            View viewM15180p2 = m15180p(virtualChildCount - 1);
            m15175f(canvas, viewM15180p2 == null ? (getHeight() - getPaddingBottom()) - this.f13793z : viewM15180p2.getBottom() + ((LinearLayout.LayoutParams) ((a) viewM15180p2.getLayoutParams())).bottomMargin);
        }
    }

    /* JADX INFO: renamed from: f */
    void m15175f(Canvas canvas, int i8) {
        this.f13791x.setBounds(getPaddingLeft() + this.f13780B, i8, (getWidth() - getPaddingRight()) - this.f13780B, this.f13793z + i8);
        this.f13791x.draw(canvas);
    }

    /* JADX INFO: renamed from: g */
    void m15176g(Canvas canvas, int i8) {
        this.f13791x.setBounds(i8, getPaddingTop() + this.f13780B, this.f13792y + i8, (getHeight() - getPaddingBottom()) - this.f13780B);
        this.f13791x.draw(canvas);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i8;
        if (this.f13782o < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i9 = this.f13782o;
        if (childCount <= i9) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i9);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f13782o == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.f13783p;
        if (this.f13784q == 1 && (i8 = this.f13785r & 112) != 48) {
            if (i8 == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f13786s) / 2;
            } else if (i8 == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.f13786s;
            }
        }
        return bottom + ((LinearLayout.LayoutParams) ((a) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f13782o;
    }

    public Drawable getDividerDrawable() {
        return this.f13791x;
    }

    public int getDividerPadding() {
        return this.f13780B;
    }

    public int getDividerWidth() {
        return this.f13792y;
    }

    public int getGravity() {
        return this.f13785r;
    }

    public int getOrientation() {
        return this.f13784q;
    }

    public int getShowDividers() {
        return this.f13779A;
    }

    int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f13787t;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public a generateDefaultLayoutParams() {
        int i8 = this.f13784q;
        if (i8 == 0) {
            return new a(-2, -2);
        }
        if (i8 == 1) {
            return new a(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof a) {
            return new a((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new a((ViewGroup.MarginLayoutParams) layoutParams) : new a(layoutParams);
    }

    /* JADX INFO: renamed from: m */
    int m15177m(View view, int i8) {
        return 0;
    }

    /* JADX INFO: renamed from: n */
    int m15178n(View view) {
        return 0;
    }

    /* JADX INFO: renamed from: o */
    int m15179o(View view) {
        return 0;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f13791x == null) {
            return;
        }
        if (this.f13784q == 1) {
            m15174e(canvas);
        } else {
            m15173b(canvas);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        if (this.f13784q == 1) {
            m15183s(i8, i9, i10, i11);
        } else {
            m15182r(i8, i9, i10, i11);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i8, int i9) {
        if (this.f13784q == 1) {
            m15187w(i8, i9);
        } else {
            m15185u(i8, i9);
        }
    }

    /* JADX INFO: renamed from: p */
    View m15180p(int i8) {
        return getChildAt(i8);
    }

    /* JADX INFO: renamed from: q */
    protected boolean m15181q(int i8) {
        if (i8 == 0) {
            return (this.f13779A & 1) != 0;
        }
        if (i8 == getChildCount()) {
            return (this.f13779A & 4) != 0;
        }
        if ((this.f13779A & 2) != 0) {
            for (int i9 = i8 - 1; i9 >= 0; i9--) {
                if (getChildAt(i9).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00df  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:47:0x0100  */
    /* JADX WARN: Code duplicated, block: B:48:0x0105  */
    /* JADX INFO: renamed from: r */
    void m15182r(int i8, int i9, int i10, int i11) {
        int paddingLeft;
        int i12;
        int i13;
        char c9;
        char c10;
        int i14;
        int iM15177m;
        int i15;
        int baseline;
        int i16;
        int i17;
        int i18;
        int measuredHeight;
        int i19;
        boolean zM15435a = AbstractC3412i0.m15435a(this);
        int paddingTop = getPaddingTop();
        int i20 = i11 - i9;
        int paddingBottom = i20 - getPaddingBottom();
        int paddingBottom2 = (i20 - paddingTop) - getPaddingBottom();
        int virtualChildCount = getVirtualChildCount();
        int i21 = this.f13785r;
        int i22 = i21 & 112;
        boolean z8 = this.f13781n;
        int[] iArr = this.f13789v;
        int[] iArr2 = this.f13790w;
        int iM9242b = AbstractC1928v.m9242b(8388615 & i21, getLayoutDirection());
        char c11 = 2;
        char c12 = 1;
        if (iM9242b != 1) {
            paddingLeft = iM9242b != 5 ? getPaddingLeft() : ((getPaddingLeft() + i10) - i8) - this.f13786s;
        } else {
            paddingLeft = getPaddingLeft() + (((i10 - i8) - this.f13786s) / 2);
        }
        if (zM15435a) {
            i12 = virtualChildCount - 1;
            i13 = -1;
        } else {
            i12 = 0;
            i13 = 1;
        }
        int i23 = 0;
        while (i23 < virtualChildCount) {
            int i24 = i12 + (i13 * i23);
            int i25 = i23;
            View viewM15180p = m15180p(i24);
            if (viewM15180p == null) {
                paddingLeft += m15186v(i24);
                iM15177m = i25;
                i14 = paddingTop;
                c9 = c11;
                c10 = c12;
            } else {
                c9 = c11;
                c10 = c12;
                if (viewM15180p.getVisibility() != 8) {
                    int measuredWidth = viewM15180p.getMeasuredWidth();
                    int measuredHeight2 = viewM15180p.getMeasuredHeight();
                    a aVar = (a) viewM15180p.getLayoutParams();
                    int i26 = paddingLeft;
                    if (z8) {
                        i15 = measuredHeight2;
                        baseline = ((LinearLayout.LayoutParams) aVar).height != -1 ? viewM15180p.getBaseline() : -1;
                        i16 = ((LinearLayout.LayoutParams) aVar).gravity;
                        if (i16 < 0) {
                            i16 = i22;
                        }
                        i17 = i16 & 112;
                        i14 = paddingTop;
                        if (i17 != 16) {
                            if (i17 != 48) {
                                i18 = i14 + ((LinearLayout.LayoutParams) aVar).topMargin;
                                if (baseline != -1) {
                                    i18 += iArr[c10] - baseline;
                                }
                            } else if (i17 != 80) {
                                i18 = i14;
                            } else {
                                i18 = (paddingBottom - i15) - ((LinearLayout.LayoutParams) aVar).bottomMargin;
                                if (baseline != -1) {
                                    measuredHeight = iArr2[c9] - (viewM15180p.getMeasuredHeight() - baseline);
                                }
                            }
                            if (m15181q(i24)) {
                                i19 = i26 + this.f13792y;
                            } else {
                                i19 = i26;
                            }
                            int i27 = ((LinearLayout.LayoutParams) aVar).leftMargin + i19;
                            m15172x(viewM15180p, m15178n(viewM15180p) + i27, i18, measuredWidth, i15);
                            int iM15179o = i27 + ((LinearLayout.LayoutParams) aVar).rightMargin + measuredWidth + m15179o(viewM15180p);
                            iM15177m = m15177m(viewM15180p, i24) + i25;
                            paddingLeft = iM15179o;
                        } else {
                            i18 = i14 + ((paddingBottom2 - i15) / 2) + ((LinearLayout.LayoutParams) aVar).topMargin;
                            measuredHeight = ((LinearLayout.LayoutParams) aVar).bottomMargin;
                        }
                        i18 -= measuredHeight;
                        if (m15181q(i24)) {
                            i19 = i26 + this.f13792y;
                        } else {
                            i19 = i26;
                        }
                        int i28 = ((LinearLayout.LayoutParams) aVar).leftMargin + i19;
                        m15172x(viewM15180p, m15178n(viewM15180p) + i28, i18, measuredWidth, i15);
                        int iM15179o2 = i28 + ((LinearLayout.LayoutParams) aVar).rightMargin + measuredWidth + m15179o(viewM15180p);
                        iM15177m = m15177m(viewM15180p, i24) + i25;
                        paddingLeft = iM15179o2;
                    } else {
                        i15 = measuredHeight2;
                    }
                    i16 = ((LinearLayout.LayoutParams) aVar).gravity;
                    if (i16 < 0) {
                        i16 = i22;
                    }
                    i17 = i16 & 112;
                    i14 = paddingTop;
                    if (i17 != 16) {
                        if (i17 != 48) {
                            i18 = i14 + ((LinearLayout.LayoutParams) aVar).topMargin;
                            if (baseline != -1) {
                                i18 += iArr[c10] - baseline;
                            }
                        } else if (i17 != 80) {
                            i18 = i14;
                        } else {
                            i18 = (paddingBottom - i15) - ((LinearLayout.LayoutParams) aVar).bottomMargin;
                            if (baseline != -1) {
                                measuredHeight = iArr2[c9] - (viewM15180p.getMeasuredHeight() - baseline);
                            }
                        }
                        if (m15181q(i24)) {
                            i19 = i26 + this.f13792y;
                        } else {
                            i19 = i26;
                        }
                        int i29 = ((LinearLayout.LayoutParams) aVar).leftMargin + i19;
                        m15172x(viewM15180p, m15178n(viewM15180p) + i29, i18, measuredWidth, i15);
                        int iM15179o3 = i29 + ((LinearLayout.LayoutParams) aVar).rightMargin + measuredWidth + m15179o(viewM15180p);
                        iM15177m = m15177m(viewM15180p, i24) + i25;
                        paddingLeft = iM15179o3;
                    } else {
                        i18 = i14 + ((paddingBottom2 - i15) / 2) + ((LinearLayout.LayoutParams) aVar).topMargin;
                        measuredHeight = ((LinearLayout.LayoutParams) aVar).bottomMargin;
                    }
                    i18 -= measuredHeight;
                    if (m15181q(i24)) {
                        i19 = i26 + this.f13792y;
                    } else {
                        i19 = i26;
                    }
                    int i210 = ((LinearLayout.LayoutParams) aVar).leftMargin + i19;
                    m15172x(viewM15180p, m15178n(viewM15180p) + i210, i18, measuredWidth, i15);
                    int iM15179o4 = i210 + ((LinearLayout.LayoutParams) aVar).rightMargin + measuredWidth + m15179o(viewM15180p);
                    iM15177m = m15177m(viewM15180p, i24) + i25;
                    paddingLeft = iM15179o4;
                } else {
                    i14 = paddingTop;
                    iM15177m = i25;
                }
            }
            i23 = iM15177m + 1;
            c11 = c9;
            c12 = c10;
            paddingTop = i14;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0099  */
    /* JADX INFO: renamed from: s */
    void m15183s(int i8, int i9, int i10, int i11) {
        int paddingTop;
        int i12;
        int i13;
        int i14;
        int paddingLeft = getPaddingLeft();
        int i15 = i10 - i8;
        int paddingRight = i15 - getPaddingRight();
        int paddingRight2 = (i15 - paddingLeft) - getPaddingRight();
        int virtualChildCount = getVirtualChildCount();
        int i16 = this.f13785r;
        int i17 = i16 & 112;
        int i18 = i16 & 8388615;
        if (i17 != 16) {
            paddingTop = i17 != 80 ? getPaddingTop() : ((getPaddingTop() + i11) - i9) - this.f13786s;
        } else {
            paddingTop = getPaddingTop() + (((i11 - i9) - this.f13786s) / 2);
        }
        int iM15177m = 0;
        while (iM15177m < virtualChildCount) {
            View viewM15180p = m15180p(iM15177m);
            if (viewM15180p == null) {
                paddingTop += m15186v(iM15177m);
            } else {
                if (viewM15180p.getVisibility() != 8) {
                    int measuredWidth = viewM15180p.getMeasuredWidth();
                    int measuredHeight = viewM15180p.getMeasuredHeight();
                    a aVar = (a) viewM15180p.getLayoutParams();
                    int i19 = ((LinearLayout.LayoutParams) aVar).gravity;
                    if (i19 < 0) {
                        i19 = i18;
                    }
                    int iM9242b = AbstractC1928v.m9242b(i19, getLayoutDirection()) & 7;
                    if (iM9242b != 1) {
                        if (iM9242b != 5) {
                            i14 = ((LinearLayout.LayoutParams) aVar).leftMargin + paddingLeft;
                        } else {
                            i12 = paddingRight - measuredWidth;
                            i13 = ((LinearLayout.LayoutParams) aVar).rightMargin;
                        }
                        int i20 = i14;
                        if (m15181q(iM15177m)) {
                            paddingTop += this.f13793z;
                        }
                        int i21 = paddingTop + ((LinearLayout.LayoutParams) aVar).topMargin;
                        m15172x(viewM15180p, i20, i21 + m15178n(viewM15180p), measuredWidth, measuredHeight);
                        paddingTop = i21 + measuredHeight + ((LinearLayout.LayoutParams) aVar).bottomMargin + m15179o(viewM15180p);
                        iM15177m += m15177m(viewM15180p, iM15177m);
                    } else {
                        i12 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((LinearLayout.LayoutParams) aVar).leftMargin;
                        i13 = ((LinearLayout.LayoutParams) aVar).rightMargin;
                    }
                    i14 = i12 - i13;
                    int i22 = i14;
                    if (m15181q(iM15177m)) {
                        paddingTop += this.f13793z;
                    }
                    int i23 = paddingTop + ((LinearLayout.LayoutParams) aVar).topMargin;
                    m15172x(viewM15180p, i22, i23 + m15178n(viewM15180p), measuredWidth, measuredHeight);
                    paddingTop = i23 + measuredHeight + ((LinearLayout.LayoutParams) aVar).bottomMargin + m15179o(viewM15180p);
                    iM15177m += m15177m(viewM15180p, iM15177m);
                }
                iM15177m++;
            }
            iM15177m++;
        }
    }

    public void setBaselineAligned(boolean z8) {
        this.f13781n = z8;
    }

    public void setBaselineAlignedChildIndex(int i8) {
        if (i8 >= 0 && i8 < getChildCount()) {
            this.f13782o = i8;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f13791x) {
            return;
        }
        this.f13791x = drawable;
        if (drawable != null) {
            this.f13792y = drawable.getIntrinsicWidth();
            this.f13793z = drawable.getIntrinsicHeight();
        } else {
            this.f13792y = 0;
            this.f13793z = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i8) {
        this.f13780B = i8;
    }

    public void setGravity(int i8) {
        if (this.f13785r != i8) {
            if ((8388615 & i8) == 0) {
                i8 |= 8388611;
            }
            if ((i8 & 112) == 0) {
                i8 |= 48;
            }
            this.f13785r = i8;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i8) {
        int i9 = i8 & 8388615;
        int i10 = this.f13785r;
        if ((8388615 & i10) != i9) {
            this.f13785r = i9 | ((-8388616) & i10);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z8) {
        this.f13788u = z8;
    }

    public void setOrientation(int i8) {
        if (this.f13784q != i8) {
            this.f13784q = i8;
            requestLayout();
        }
    }

    public void setShowDividers(int i8) {
        if (i8 != this.f13779A) {
            requestLayout();
        }
        this.f13779A = i8;
    }

    public void setVerticalGravity(int i8) {
        int i9 = i8 & 112;
        int i10 = this.f13785r;
        if ((i10 & 112) != i9) {
            this.f13785r = i9 | (i10 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f9) {
        this.f13787t = Math.max(0.0f, f9);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX INFO: renamed from: t */
    void m15184t(View view, int i8, int i9, int i10, int i11, int i12) {
        measureChildWithMargins(view, i9, i10, i11, i12);
    }

    /* JADX WARN: Code duplicated, block: B:203:0x0461  */
    /* JADX INFO: renamed from: u */
    void m15185u(int i8, int i9) {
        int i10;
        int i11;
        float f9;
        int i12;
        int i13;
        int i14;
        int i15;
        int iMax;
        int i16;
        int baseline;
        int i17;
        int i18;
        byte b9;
        int i19;
        int i20;
        int i21;
        boolean z8;
        View view;
        boolean z9;
        int baseline2;
        this.f13786s = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i8);
        int mode2 = View.MeasureSpec.getMode(i9);
        if (this.f13789v == null || this.f13790w == null) {
            this.f13789v = new int[4];
            this.f13790w = new int[4];
        }
        int[] iArr = this.f13789v;
        int[] iArr2 = this.f13790w;
        iArr[3] = -1;
        iArr[2] = -1;
        iArr[1] = -1;
        iArr[0] = -1;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        boolean z10 = this.f13781n;
        boolean z11 = this.f13788u;
        int i22 = 1073741824;
        boolean z12 = mode == 1073741824;
        boolean z13 = z11;
        int iM15177m = 0;
        int i23 = 0;
        int iMax2 = 0;
        boolean z14 = false;
        int iCombineMeasuredStates = 0;
        boolean z15 = false;
        boolean z16 = true;
        float f10 = 0.0f;
        int iMax3 = 0;
        int iMax4 = 0;
        while (true) {
            i10 = i23;
            if (iM15177m >= virtualChildCount) {
                break;
            }
            boolean z17 = z10;
            View viewM15180p = m15180p(iM15177m);
            if (viewM15180p == null) {
                this.f13786s += m15186v(iM15177m);
            } else {
                if (viewM15180p.getVisibility() == 8) {
                    iM15177m += m15177m(viewM15180p, iM15177m);
                } else {
                    if (m15181q(iM15177m)) {
                        this.f13786s += this.f13792y;
                    }
                    a aVar = (a) viewM15180p.getLayoutParams();
                    float f11 = ((LinearLayout.LayoutParams) aVar).weight;
                    float f12 = f10 + f11;
                    if (mode == i22 && ((LinearLayout.LayoutParams) aVar).width == 0 && f11 > 0.0f) {
                        if (z12) {
                            this.f13786s += ((LinearLayout.LayoutParams) aVar).leftMargin + ((LinearLayout.LayoutParams) aVar).rightMargin;
                        } else {
                            int i24 = this.f13786s;
                            this.f13786s = Math.max(i24, ((LinearLayout.LayoutParams) aVar).leftMargin + i24 + ((LinearLayout.LayoutParams) aVar).rightMargin);
                        }
                        if (z17) {
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                            viewM15180p.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        } else {
                            z14 = true;
                        }
                        i20 = i10;
                        i21 = 1073741824;
                        z8 = z13;
                        view = viewM15180p;
                    } else {
                        if (((LinearLayout.LayoutParams) aVar).width != 0 || f11 <= 0.0f) {
                            b9 = -2;
                            i19 = Integer.MIN_VALUE;
                        } else {
                            b9 = -2;
                            ((LinearLayout.LayoutParams) aVar).width = -2;
                            i19 = 0;
                        }
                        virtualChildCount = virtualChildCount;
                        mode = mode;
                        iArr = iArr;
                        i20 = i10;
                        i21 = 1073741824;
                        z8 = z13;
                        iArr2 = iArr2;
                        int i25 = i19;
                        m15184t(viewM15180p, iM15177m, i8, f12 == 0.0f ? this.f13786s : 0, i9, 0);
                        view = viewM15180p;
                        if (i25 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) aVar).width = i25;
                        }
                        int measuredWidth = view.getMeasuredWidth();
                        if (z12) {
                            this.f13786s += ((LinearLayout.LayoutParams) aVar).leftMargin + measuredWidth + ((LinearLayout.LayoutParams) aVar).rightMargin + m15179o(view);
                        } else {
                            int i26 = this.f13786s;
                            this.f13786s = Math.max(i26, i26 + measuredWidth + ((LinearLayout.LayoutParams) aVar).leftMargin + ((LinearLayout.LayoutParams) aVar).rightMargin + m15179o(view));
                        }
                        if (z8) {
                            iMax2 = Math.max(measuredWidth, iMax2);
                        }
                    }
                    if (mode2 == i21 || ((LinearLayout.LayoutParams) aVar).height != -1) {
                        z9 = false;
                    } else {
                        z9 = true;
                        z15 = true;
                    }
                    int i27 = ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin;
                    int measuredHeight = view.getMeasuredHeight() + i27;
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    if (z17 && (baseline2 = view.getBaseline()) != -1) {
                        int i28 = ((LinearLayout.LayoutParams) aVar).gravity;
                        if (i28 < 0) {
                            i28 = this.f13785r;
                        }
                        int i29 = (((i28 & 112) >> 4) & (-2)) >> 1;
                        iArr[i29] = Math.max(iArr[i29], baseline2);
                        iArr2[i29] = Math.max(iArr2[i29], measuredHeight - baseline2);
                    }
                    int iMax5 = Math.max(i20, measuredHeight);
                    z16 = z16 && ((LinearLayout.LayoutParams) aVar).height == -1;
                    if (((LinearLayout.LayoutParams) aVar).weight > 0.0f) {
                        if (!z9) {
                            i27 = measuredHeight;
                        }
                        iMax4 = Math.max(iMax4, i27);
                    } else {
                        if (z9 == 0) {
                            i27 = measuredHeight;
                        }
                        iMax3 = Math.max(iMax3, i27);
                    }
                    iM15177m += m15177m(view, iM15177m);
                    i23 = iMax5;
                    f10 = f12;
                }
                iM15177m++;
                z13 = z8;
                iArr2 = iArr2;
                z10 = z17;
                mode = mode;
                iArr = iArr;
                virtualChildCount = virtualChildCount;
                i22 = 1073741824;
            }
            virtualChildCount = virtualChildCount;
            mode = mode;
            iArr = iArr;
            iArr2 = iArr2;
            i23 = i10;
            z8 = z13;
            iM15177m++;
            z13 = z8;
            iArr2 = iArr2;
            z10 = z17;
            mode = mode;
            iArr = iArr;
            virtualChildCount = virtualChildCount;
            i22 = 1073741824;
        }
        boolean z18 = z10;
        int i30 = virtualChildCount;
        int i31 = mode;
        int[] iArr3 = iArr;
        int[] iArr4 = iArr2;
        int i32 = iCombineMeasuredStates;
        boolean z19 = z13;
        if (this.f13786s > 0) {
            i11 = i30;
            if (m15181q(i11)) {
                this.f13786s += this.f13792y;
            }
        } else {
            i11 = i30;
        }
        int i33 = iArr3[1];
        int iMax6 = (i33 == -1 && iArr3[0] == -1 && iArr3[2] == -1 && iArr3[3] == -1) ? i10 : Math.max(i10, Math.max(iArr3[3], Math.max(iArr3[0], Math.max(i33, iArr3[2]))) + Math.max(iArr4[3], Math.max(iArr4[0], Math.max(iArr4[1], iArr4[2]))));
        if (z19) {
            i12 = i31;
            if (i12 == Integer.MIN_VALUE || i12 == 0) {
                this.f13786s = 0;
                int iM15177m2 = 0;
                while (iM15177m2 < i11) {
                    View viewM15180p2 = m15180p(iM15177m2);
                    if (viewM15180p2 == null) {
                        this.f13786s += m15186v(iM15177m2);
                    } else {
                        if (viewM15180p2.getVisibility() == 8) {
                            iM15177m2 += m15177m(viewM15180p2, iM15177m2);
                        } else {
                            a aVar2 = (a) viewM15180p2.getLayoutParams();
                            if (z12) {
                                this.f13786s += ((LinearLayout.LayoutParams) aVar2).leftMargin + iMax2 + ((LinearLayout.LayoutParams) aVar2).rightMargin + m15179o(viewM15180p2);
                            } else {
                                f10 = f10;
                                int i34 = this.f13786s;
                                this.f13786s = Math.max(i34, i34 + iMax2 + ((LinearLayout.LayoutParams) aVar2).leftMargin + ((LinearLayout.LayoutParams) aVar2).rightMargin + m15179o(viewM15180p2));
                            }
                        }
                        iM15177m2++;
                        f10 = f10;
                        iMax6 = iMax6;
                    }
                    iM15177m2++;
                    f10 = f10;
                    iMax6 = iMax6;
                }
            }
            f9 = f10;
        } else {
            f9 = f10;
            i12 = i31;
        }
        int iMax7 = iMax6;
        int paddingLeft = this.f13786s + getPaddingLeft() + getPaddingRight();
        this.f13786s = paddingLeft;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i8, 0);
        int i35 = (16777215 & iResolveSizeAndState) - this.f13786s;
        if (z14 || (i35 != 0 && f9 > 0.0f)) {
            float f13 = this.f13787t;
            if (f13 > 0.0f) {
                f9 = f13;
            }
            iArr3[3] = -1;
            iArr3[2] = -1;
            iArr3[1] = -1;
            iArr3[0] = -1;
            iArr4[3] = -1;
            iArr4[2] = -1;
            iArr4[1] = -1;
            iArr4[0] = -1;
            this.f13786s = 0;
            int iCombineMeasuredStates2 = i32;
            int iMax8 = -1;
            int i36 = 0;
            while (i36 < i11) {
                View viewM15180p3 = m15180p(i36);
                if (viewM15180p3 == null || viewM15180p3.getVisibility() == 8) {
                    iResolveSizeAndState = iResolveSizeAndState;
                } else {
                    a aVar3 = (a) viewM15180p3.getLayoutParams();
                    float f14 = ((LinearLayout.LayoutParams) aVar3).weight;
                    if (f14 > 0.0f) {
                        int i37 = (int) ((i35 * f14) / f9);
                        f9 -= f14;
                        i35 -= i37;
                        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i9, getPaddingTop() + getPaddingBottom() + ((LinearLayout.LayoutParams) aVar3).topMargin + ((LinearLayout.LayoutParams) aVar3).bottomMargin, ((LinearLayout.LayoutParams) aVar3).height);
                        if (((LinearLayout.LayoutParams) aVar3).width == 0) {
                            i18 = 1073741824;
                            if (i12 == 1073741824) {
                                if (i37 <= 0) {
                                    i37 = 0;
                                }
                                viewM15180p3.measure(View.MeasureSpec.makeMeasureSpec(i37, 1073741824), childMeasureSpec);
                            }
                            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, viewM15180p3.getMeasuredState() & (-16777216));
                        } else {
                            i18 = 1073741824;
                        }
                        int measuredWidth2 = viewM15180p3.getMeasuredWidth() + i37;
                        if (measuredWidth2 < 0) {
                            measuredWidth2 = 0;
                        }
                        viewM15180p3.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2, i18), childMeasureSpec);
                        iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, viewM15180p3.getMeasuredState() & (-16777216));
                    }
                    if (z12) {
                        this.f13786s += viewM15180p3.getMeasuredWidth() + ((LinearLayout.LayoutParams) aVar3).leftMargin + ((LinearLayout.LayoutParams) aVar3).rightMargin + m15179o(viewM15180p3);
                    } else {
                        int i38 = this.f13786s;
                        this.f13786s = Math.max(i38, viewM15180p3.getMeasuredWidth() + i38 + ((LinearLayout.LayoutParams) aVar3).leftMargin + ((LinearLayout.LayoutParams) aVar3).rightMargin + m15179o(viewM15180p3));
                    }
                    boolean z20 = mode2 != 1073741824 && ((LinearLayout.LayoutParams) aVar3).height == -1;
                    int i39 = ((LinearLayout.LayoutParams) aVar3).topMargin + ((LinearLayout.LayoutParams) aVar3).bottomMargin;
                    int measuredHeight2 = viewM15180p3.getMeasuredHeight() + i39;
                    iMax8 = Math.max(iMax8, measuredHeight2);
                    if (!z20) {
                        i39 = measuredHeight2;
                    }
                    int iMax9 = Math.max(iMax3, i39);
                    if (z16) {
                        i16 = -1;
                        boolean z21 = ((LinearLayout.LayoutParams) aVar3).height == -1;
                        if (z18 && (baseline = viewM15180p3.getBaseline()) != i16) {
                            i17 = ((LinearLayout.LayoutParams) aVar3).gravity;
                            if (i17 < 0) {
                                i17 = this.f13785r;
                            }
                            int i40 = (((i17 & 112) >> 4) & (-2)) >> 1;
                            iArr3[i40] = Math.max(iArr3[i40], baseline);
                            iArr4[i40] = Math.max(iArr4[i40], measuredHeight2 - baseline);
                        }
                        iMax3 = iMax9;
                        z16 = z21;
                    } else {
                        i16 = -1;
                    }
                    if (z18) {
                        i17 = ((LinearLayout.LayoutParams) aVar3).gravity;
                        if (i17 < 0) {
                            i17 = this.f13785r;
                        }
                        int i41 = (((i17 & 112) >> 4) & (-2)) >> 1;
                        iArr3[i41] = Math.max(iArr3[i41], baseline);
                        iArr4[i41] = Math.max(iArr4[i41], measuredHeight2 - baseline);
                    }
                    iMax3 = iMax9;
                    z16 = z21;
                }
                i36++;
                iResolveSizeAndState = iResolveSizeAndState;
            }
            i13 = iResolveSizeAndState;
            i14 = -16777216;
            this.f13786s += getPaddingLeft() + getPaddingRight();
            int i42 = iArr3[1];
            iMax7 = (i42 == -1 && iArr3[0] == -1 && iArr3[2] == -1 && iArr3[3] == -1) ? iMax8 : Math.max(iMax8, Math.max(iArr3[3], Math.max(iArr3[0], Math.max(i42, iArr3[2]))) + Math.max(iArr4[3], Math.max(iArr4[0], Math.max(iArr4[1], iArr4[2]))));
            i15 = iCombineMeasuredStates2;
            iMax = iMax3;
        } else {
            iMax = Math.max(iMax3, iMax4);
            if (z19 && i12 != 1073741824) {
                for (int i43 = 0; i43 < i11; i43++) {
                    View viewM15180p4 = m15180p(i43);
                    if (viewM15180p4 != null && viewM15180p4.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((a) viewM15180p4.getLayoutParams())).weight > 0.0f) {
                        viewM15180p4.measure(View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824), View.MeasureSpec.makeMeasureSpec(viewM15180p4.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i13 = iResolveSizeAndState;
            i15 = i32;
            i14 = -16777216;
        }
        if (z16 || mode2 == 1073741824) {
            iMax = iMax7;
        }
        setMeasuredDimension(i13 | (i15 & i14), View.resolveSizeAndState(Math.max(iMax + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i9, i15 << 16));
        if (z15) {
            m15170h(i11, i8);
        }
    }

    /* JADX INFO: renamed from: v */
    int m15186v(int i8) {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0156 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0159  */
    /* JADX WARN: Code duplicated, block: B:68:0x0160 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0163  */
    /* JADX INFO: renamed from: w */
    void m15187w(int i8, int i9) {
        int i10;
        int iMax;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        View view;
        boolean z8;
        int iMax2;
        boolean z9;
        int iMax3;
        int i20;
        this.f13786s = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i8);
        int mode2 = View.MeasureSpec.getMode(i9);
        int i21 = this.f13782o;
        boolean z10 = this.f13788u;
        int iM15177m = 0;
        int i22 = 0;
        int iMax4 = 0;
        int i23 = 0;
        int i24 = 0;
        int iMax5 = 0;
        boolean z11 = false;
        boolean z12 = false;
        float f9 = 0.0f;
        boolean z13 = true;
        while (true) {
            int i25 = 8;
            if (iM15177m >= virtualChildCount) {
                float f10 = f9;
                int i26 = i22;
                int i27 = virtualChildCount;
                int i28 = mode2;
                boolean z14 = z10;
                int i29 = iMax4;
                int iMax6 = i23;
                int iCombineMeasuredStates = i24;
                if (this.f13786s > 0) {
                    i10 = i27;
                    if (m15181q(i10)) {
                        this.f13786s += this.f13793z;
                    }
                } else {
                    i10 = i27;
                }
                int i30 = i28;
                if (z14 && (i30 == Integer.MIN_VALUE || i30 == 0)) {
                    this.f13786s = 0;
                    int iM15177m2 = 0;
                    while (iM15177m2 < i10) {
                        View viewM15180p = m15180p(iM15177m2);
                        if (viewM15180p == null) {
                            this.f13786s += m15186v(iM15177m2);
                        } else if (viewM15180p.getVisibility() == i25) {
                            iM15177m2 += m15177m(viewM15180p, iM15177m2);
                        } else {
                            a aVar = (a) viewM15180p.getLayoutParams();
                            int i31 = this.f13786s;
                            this.f13786s = Math.max(i31, i31 + i29 + ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin + m15179o(viewM15180p));
                        }
                        iM15177m2++;
                        i25 = 8;
                    }
                }
                int paddingTop = this.f13786s + getPaddingTop() + getPaddingBottom();
                this.f13786s = paddingTop;
                int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i9, 0);
                int i32 = (16777215 & iResolveSizeAndState) - this.f13786s;
                if (z11 || (i32 != 0 && f10 > 0.0f)) {
                    float f11 = this.f13787t;
                    if (f11 <= 0.0f) {
                        f11 = f10;
                    }
                    this.f13786s = 0;
                    float f12 = f11;
                    int i33 = i32;
                    int i34 = 0;
                    while (i34 < i10) {
                        View viewM15180p2 = m15180p(i34);
                        if (viewM15180p2.getVisibility() == 8) {
                            i30 = i30;
                            i34 = i34;
                        } else {
                            a aVar2 = (a) viewM15180p2.getLayoutParams();
                            float f13 = ((LinearLayout.LayoutParams) aVar2).weight;
                            if (f13 > 0.0f) {
                                int i35 = (int) ((i33 * f13) / f12);
                                f12 -= f13;
                                i33 -= i35;
                                int childMeasureSpec = ViewGroup.getChildMeasureSpec(i8, getPaddingLeft() + getPaddingRight() + ((LinearLayout.LayoutParams) aVar2).leftMargin + ((LinearLayout.LayoutParams) aVar2).rightMargin, ((LinearLayout.LayoutParams) aVar2).width);
                                if (((LinearLayout.LayoutParams) aVar2).height == 0) {
                                    i12 = 1073741824;
                                    if (i30 == 1073741824) {
                                        viewM15180p2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i35 > 0 ? i35 : 0, 1073741824));
                                    }
                                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewM15180p2.getMeasuredState() & (-256));
                                } else {
                                    i12 = 1073741824;
                                }
                                int measuredHeight = viewM15180p2.getMeasuredHeight() + i35;
                                if (measuredHeight < 0) {
                                    measuredHeight = 0;
                                }
                                viewM15180p2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight, i12));
                                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewM15180p2.getMeasuredState() & (-256));
                            } else {
                                i30 = i30;
                            }
                            int i36 = ((LinearLayout.LayoutParams) aVar2).leftMargin + ((LinearLayout.LayoutParams) aVar2).rightMargin;
                            int measuredWidth = viewM15180p2.getMeasuredWidth() + i36;
                            iMax6 = Math.max(iMax6, measuredWidth);
                            if (mode != 1073741824) {
                                i11 = -1;
                                if (((LinearLayout.LayoutParams) aVar2).width == -1) {
                                    measuredWidth = i36;
                                }
                            } else {
                                i11 = -1;
                            }
                            int iMax7 = Math.max(iMax5, measuredWidth);
                            boolean z15 = z13 && ((LinearLayout.LayoutParams) aVar2).width == i11;
                            int i37 = this.f13786s;
                            this.f13786s = Math.max(i37, i37 + viewM15180p2.getMeasuredHeight() + ((LinearLayout.LayoutParams) aVar2).topMargin + ((LinearLayout.LayoutParams) aVar2).bottomMargin + m15179o(viewM15180p2));
                            iMax5 = iMax7;
                            z13 = z15;
                        }
                        i34++;
                        i30 = i30;
                    }
                    this.f13786s += getPaddingTop() + getPaddingBottom();
                    iMax = iMax5;
                } else {
                    iMax = Math.max(iMax5, i26);
                    if (z14 && i30 != 1073741824) {
                        for (int i38 = 0; i38 < i10; i38++) {
                            View viewM15180p3 = m15180p(i38);
                            if (viewM15180p3 != null && viewM15180p3.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((a) viewM15180p3.getLayoutParams())).weight > 0.0f) {
                                viewM15180p3.measure(View.MeasureSpec.makeMeasureSpec(viewM15180p3.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i29, 1073741824));
                            }
                        }
                    }
                }
                if (!z13 && mode != 1073741824) {
                    iMax6 = iMax;
                }
                setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax6 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i8, iCombineMeasuredStates), iResolveSizeAndState);
                if (z12) {
                    m15171i(i10, i9);
                    return;
                }
                return;
            }
            float f14 = f9;
            View viewM15180p4 = m15180p(iM15177m);
            if (viewM15180p4 == null) {
                this.f13786s += m15186v(iM15177m);
            } else {
                if (viewM15180p4.getVisibility() == 8) {
                    iM15177m += m15177m(viewM15180p4, iM15177m);
                } else {
                    if (m15181q(iM15177m)) {
                        this.f13786s += this.f13793z;
                    }
                    a aVar3 = (a) viewM15180p4.getLayoutParams();
                    float f15 = ((LinearLayout.LayoutParams) aVar3).weight;
                    float f16 = f14 + f15;
                    if (mode2 == 1073741824 && ((LinearLayout.LayoutParams) aVar3).height == 0 && f15 > 0.0f) {
                        int i39 = this.f13786s;
                        this.f13786s = Math.max(i39, ((LinearLayout.LayoutParams) aVar3).topMargin + i39 + ((LinearLayout.LayoutParams) aVar3).bottomMargin);
                        iMax2 = i22;
                        i16 = virtualChildCount;
                        i17 = mode2;
                        z11 = true;
                        i19 = i23;
                        i18 = i24;
                        z8 = z10;
                    } else {
                        if (((LinearLayout.LayoutParams) aVar3).height != 0 || f15 <= 0.0f) {
                            i13 = Integer.MIN_VALUE;
                        } else {
                            ((LinearLayout.LayoutParams) aVar3).height = -2;
                            i13 = 0;
                        }
                        if (f16 == 0.0f) {
                            int i40 = i24;
                            i15 = this.f13786s;
                            i14 = i40;
                        } else {
                            i14 = i24;
                            i15 = 0;
                        }
                        int i41 = iMax4;
                        i16 = virtualChildCount;
                        i17 = mode2;
                        i18 = i14;
                        i19 = i23;
                        view = viewM15180p4;
                        z8 = z10;
                        iMax2 = i22;
                        m15184t(view, iM15177m, i8, 0, i9, i15);
                        if (i13 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) aVar3).height = i13;
                        }
                        int measuredHeight2 = view.getMeasuredHeight();
                        int i42 = this.f13786s;
                        this.f13786s = Math.max(i42, i42 + measuredHeight2 + ((LinearLayout.LayoutParams) aVar3).topMargin + ((LinearLayout.LayoutParams) aVar3).bottomMargin + m15179o(view));
                        iMax4 = z8 ? Math.max(measuredHeight2, i41) : i41;
                    }
                    if (i21 >= 0 && i21 == iM15177m + 1) {
                        view = viewM15180p4;
                        this.f13783p = this.f13786s;
                    }
                    if (iM15177m < i21 && ((LinearLayout.LayoutParams) aVar3).weight > 0.0f) {
                        throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    }
                    if (mode == 1073741824 || ((LinearLayout.LayoutParams) aVar3).width != -1) {
                        z9 = false;
                    } else {
                        z9 = true;
                        z12 = true;
                    }
                    int i43 = ((LinearLayout.LayoutParams) aVar3).leftMargin + ((LinearLayout.LayoutParams) aVar3).rightMargin;
                    int measuredWidth2 = view.getMeasuredWidth() + i43;
                    iMax3 = Math.max(i19, measuredWidth2);
                    int i44 = iMax4;
                    int iCombineMeasuredStates2 = View.combineMeasuredStates(i18, view.getMeasuredState());
                    if (z13) {
                        i20 = iCombineMeasuredStates2;
                        z13 = ((LinearLayout.LayoutParams) aVar3).width == -1;
                        if (((LinearLayout.LayoutParams) aVar3).weight > 0.0f) {
                            if (!z9) {
                                i43 = measuredWidth2;
                            }
                            iMax2 = Math.max(iMax2, i43);
                        } else {
                            if (!z9) {
                                i43 = measuredWidth2;
                            }
                            iMax5 = Math.max(iMax5, i43);
                        }
                        iM15177m += m15177m(view, iM15177m);
                        f9 = f16;
                        iMax4 = i44;
                        i24 = i20;
                    } else {
                        i20 = iCombineMeasuredStates2;
                    }
                    if (((LinearLayout.LayoutParams) aVar3).weight > 0.0f) {
                        if (!z9) {
                            i43 = measuredWidth2;
                        }
                        iMax2 = Math.max(iMax2, i43);
                    } else {
                        if (!z9) {
                            i43 = measuredWidth2;
                        }
                        iMax5 = Math.max(iMax5, i43);
                    }
                    iM15177m += m15177m(view, iM15177m);
                    f9 = f16;
                    iMax4 = i44;
                    i24 = i20;
                }
                iM15177m++;
                i23 = iMax3;
                i22 = iMax2;
                z10 = z8;
                mode2 = i17;
                virtualChildCount = i16;
            }
            iMax2 = i22;
            i16 = virtualChildCount;
            i17 = mode2;
            z8 = z10;
            f9 = f14;
            iMax3 = i23;
            iM15177m++;
            i23 = iMax3;
            i22 = iMax2;
            z10 = z8;
            mode2 = i17;
            virtualChildCount = i16;
        }
    }

    public AbstractC3370N(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f13781n = true;
        this.f13782o = -1;
        this.f13783p = 0;
        this.f13785r = 8388659;
        C3393Y c3393yM15340u = C3393Y.m15340u(context, attributeSet, AbstractC6160i.f27706z0, i8, 0);
        AbstractC1883a0.m8987b0(this, context, AbstractC6160i.f27706z0, attributeSet, c3393yM15340u.m15357q(), i8, 0);
        int iM15351k = c3393yM15340u.m15351k(AbstractC6160i.f27507B0, -1);
        if (iM15351k >= 0) {
            setOrientation(iM15351k);
        }
        int iM15351k2 = c3393yM15340u.m15351k(AbstractC6160i.f27503A0, -1);
        if (iM15351k2 >= 0) {
            setGravity(iM15351k2);
        }
        boolean zM15341a = c3393yM15340u.m15341a(AbstractC6160i.f27511C0, true);
        if (!zM15341a) {
            setBaselineAligned(zM15341a);
        }
        this.f13787t = c3393yM15340u.m15349i(AbstractC6160i.f27519E0, -1.0f);
        this.f13782o = c3393yM15340u.m15351k(AbstractC6160i.f27515D0, -1);
        this.f13788u = c3393yM15340u.m15341a(AbstractC6160i.f27531H0, false);
        setDividerDrawable(c3393yM15340u.m15347g(AbstractC6160i.f27523F0));
        this.f13779A = c3393yM15340u.m15351k(AbstractC6160i.f27535I0, 0);
        this.f13780B = c3393yM15340u.m15346f(AbstractC6160i.f27527G0, 0);
        c3393yM15340u.m15360w();
    }
}
