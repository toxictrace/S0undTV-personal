package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.C3337d;
import androidx.appcompat.view.menu.C3338e;
import androidx.appcompat.view.menu.InterfaceC3341h;
import androidx.appcompat.view.menu.InterfaceC3342i;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends AbstractC3370N implements C3337d.b, InterfaceC3342i {

    /* JADX INFO: renamed from: C */
    private C3337d f13696C;

    /* JADX INFO: renamed from: D */
    private Context f13697D;

    /* JADX INFO: renamed from: E */
    private int f13698E;

    /* JADX INFO: renamed from: F */
    private boolean f13699F;

    /* JADX INFO: renamed from: G */
    private C3399c f13700G;

    /* JADX INFO: renamed from: H */
    private InterfaceC3341h.a f13701H;

    /* JADX INFO: renamed from: I */
    C3337d.a f13702I;

    /* JADX INFO: renamed from: J */
    private boolean f13703J;

    /* JADX INFO: renamed from: K */
    private int f13704K;

    /* JADX INFO: renamed from: L */
    private int f13705L;

    /* JADX INFO: renamed from: M */
    private int f13706M;

    /* JADX INFO: renamed from: N */
    InterfaceC3356e f13707N;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC3352a {
        /* JADX INFO: renamed from: a */
        boolean mo14869a();

        /* JADX INFO: renamed from: b */
        boolean mo14870b();
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class C3354c extends AbstractC3370N.a {

        /* JADX INFO: renamed from: a */
        public boolean f13708a;

        /* JADX INFO: renamed from: b */
        public int f13709b;

        /* JADX INFO: renamed from: c */
        public int f13710c;

        /* JADX INFO: renamed from: d */
        public boolean f13711d;

        /* JADX INFO: renamed from: e */
        public boolean f13712e;

        /* JADX INFO: renamed from: f */
        boolean f13713f;

        public C3354c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C3354c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public C3354c(C3354c c3354c) {
            super((ViewGroup.LayoutParams) c3354c);
            this.f13708a = c3354c.f13708a;
        }

        public C3354c(int i8, int i9) {
            super(i8, i9);
            this.f13708a = false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class C3355d implements C3337d.a {
        C3355d() {
        }

        @Override // androidx.appcompat.view.menu.C3337d.a
        /* JADX INFO: renamed from: a */
        public boolean mo14974a(C3337d c3337d, MenuItem menuItem) {
            InterfaceC3356e interfaceC3356e = ActionMenuView.this.f13707N;
            return interfaceC3356e != null && interfaceC3356e.onMenuItemClick(menuItem);
        }

        @Override // androidx.appcompat.view.menu.C3337d.a
        /* JADX INFO: renamed from: b */
        public void mo14975b(C3337d c3337d) {
            C3337d.a aVar = ActionMenuView.this.f13702I;
            if (aVar != null) {
                aVar.mo14975b(c3337d);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC3356e {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    /* JADX INFO: renamed from: G */
    static int m15072G(View view, int i8, int i9, int i10, int i11) {
        int i12;
        C3354c c3354c = (C3354c) view.getLayoutParams();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i10) - i11, View.MeasureSpec.getMode(i10));
        ActionMenuItemView actionMenuItemView = view instanceof ActionMenuItemView ? (ActionMenuItemView) view : null;
        boolean z8 = false;
        boolean z9 = actionMenuItemView != null && actionMenuItemView.m14873u();
        if (i9 > 0) {
            i12 = 2;
            if (!z9 || i9 >= 2) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i9 * i8, Integer.MIN_VALUE), iMakeMeasureSpec);
                int measuredWidth = view.getMeasuredWidth();
                int i13 = measuredWidth / i8;
                if (measuredWidth % i8 != 0) {
                    i13++;
                }
                if (!z9 || i13 >= 2) {
                    i12 = i13;
                }
            } else {
                i12 = 0;
            }
        } else {
            i12 = 0;
        }
        if (!c3354c.f13708a && z9) {
            z8 = true;
        }
        c3354c.f13711d = z8;
        c3354c.f13709b = i12;
        view.measure(View.MeasureSpec.makeMeasureSpec(i8 * i12, 1073741824), iMakeMeasureSpec);
        return i12;
    }

    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX INFO: renamed from: H */
    private void m15073H(int i8, int i9) {
        long j8;
        int i10;
        boolean z8;
        int r8;
        int i11;
        int mode = View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i8);
        int size2 = View.MeasureSpec.getSize(i9);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i9, paddingTop, -2);
        int i12 = size - paddingLeft;
        int i13 = this.f13705L;
        int i14 = i12 / i13;
        int i15 = i12 % i13;
        if (i14 == 0) {
            setMeasuredDimension(i12, 0);
            return;
        }
        int i16 = i13 + (i15 / i14);
        int childCount = getChildCount();
        int iMax = 0;
        int i17 = 0;
        boolean z9 = false;
        int i18 = 0;
        int iMax2 = 0;
        int i19 = 0;
        long j9 = 0;
        while (i17 < childCount) {
            View childAt = getChildAt(i17);
            int i20 = size2;
            if (childAt.getVisibility() == 8) {
                i11 = i16;
            } else {
                boolean z10 = childAt instanceof ActionMenuItemView;
                i18++;
                if (z10) {
                    int i21 = this.f13706M;
                    r8 = 0;
                    childAt.setPadding(i21, 0, i21, 0);
                } else {
                    r8 = 0;
                }
                C3354c c3354c = (C3354c) childAt.getLayoutParams();
                c3354c.f13713f = r8;
                c3354c.f13710c = r8;
                c3354c.f13709b = r8;
                c3354c.f13711d = r8;
                ((LinearLayout.LayoutParams) c3354c).leftMargin = r8;
                ((LinearLayout.LayoutParams) c3354c).rightMargin = r8;
                c3354c.f13712e = z10 && ((ActionMenuItemView) childAt).m14873u();
                int iM15072G = m15072G(childAt, i16, c3354c.f13708a ? 1 : i14, childMeasureSpec, paddingTop);
                iMax2 = Math.max(iMax2, iM15072G);
                i11 = i16;
                if (c3354c.f13711d) {
                    i19++;
                }
                if (c3354c.f13708a) {
                    z9 = true;
                }
                i14 -= iM15072G;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (iM15072G == 1) {
                    j9 |= (long) (1 << i17);
                }
            }
            i17++;
            size2 = i20;
            i16 = i11;
        }
        int i22 = size2;
        int i23 = i16;
        char c9 = 2;
        boolean z11 = z9 && i18 == 2;
        boolean z12 = false;
        while (true) {
            if (i19 <= 0 || i14 <= 0) {
                j8 = 1;
                break;
            }
            int i24 = Integer.MAX_VALUE;
            long j10 = 0;
            char c10 = c9;
            int i25 = 0;
            int i26 = 0;
            j8 = 1;
            while (i26 < childCount) {
                C3354c c3354c2 = (C3354c) getChildAt(i26).getLayoutParams();
                boolean z13 = z11;
                if (c3354c2.f13711d) {
                    int i27 = c3354c2.f13709b;
                    if (i27 < i24) {
                        j10 = 1 << i26;
                        i24 = i27;
                        i25 = 1;
                    } else if (i27 == i24) {
                        j10 |= 1 << i26;
                        i25++;
                    }
                }
                i26++;
                z11 = z13;
            }
            boolean z14 = z11;
            j9 |= j10;
            if (i25 > i14) {
                break;
            }
            int i28 = i24 + 1;
            int i29 = 0;
            while (i29 < childCount) {
                View childAt2 = getChildAt(i29);
                C3354c c3354c3 = (C3354c) childAt2.getLayoutParams();
                long j11 = 1 << i29;
                if ((j10 & j11) == 0) {
                    if (c3354c3.f13709b == i28) {
                        j9 |= j11;
                    }
                    i29 = i29;
                } else {
                    if (!z14 || !c3354c3.f13712e) {
                        z8 = true;
                    } else if (i14 == 1) {
                        int i30 = this.f13706M;
                        z8 = true;
                        childAt2.setPadding(i30 + i23, 0, i30, 0);
                    } else {
                        z8 = true;
                    }
                    c3354c3.f13709b++;
                    c3354c3.f13713f = z8;
                    i14--;
                }
                i29++;
            }
            c9 = c10;
            z11 = z14;
            z12 = true;
        }
        boolean z15 = !z9 && i18 == 1;
        if (i14 <= 0 || j9 == 0 || (i14 >= i18 - 1 && !z15 && iMax2 <= 1)) {
            i10 = 0;
        } else {
            float fBitCount = Long.bitCount(j9);
            if (z15) {
                i10 = 0;
            } else {
                if ((j9 & j8) != 0) {
                    i10 = 0;
                    if (!((C3354c) getChildAt(0).getLayoutParams()).f13712e) {
                        fBitCount -= 0.5f;
                    }
                } else {
                    i10 = 0;
                }
                int i31 = childCount - 1;
                if ((j9 & ((long) (1 << i31))) != 0 && !((C3354c) getChildAt(i31).getLayoutParams()).f13712e) {
                    fBitCount -= 0.5f;
                }
            }
            int i32 = fBitCount > 0.0f ? (int) ((i14 * i23) / fBitCount) : i10;
            boolean z16 = z12;
            for (int i33 = i10; i33 < childCount; i33++) {
                if ((j9 & ((long) (1 << i33))) != 0) {
                    View childAt3 = getChildAt(i33);
                    C3354c c3354c4 = (C3354c) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        c3354c4.f13710c = i32;
                        c3354c4.f13713f = true;
                        if (i33 == 0 && !c3354c4.f13712e) {
                            ((LinearLayout.LayoutParams) c3354c4).leftMargin = (-i32) / 2;
                        }
                        z16 = true;
                    } else if (c3354c4.f13708a) {
                        c3354c4.f13710c = i32;
                        c3354c4.f13713f = true;
                        ((LinearLayout.LayoutParams) c3354c4).rightMargin = (-i32) / 2;
                        z16 = true;
                    } else {
                        if (i33 != 0) {
                            ((LinearLayout.LayoutParams) c3354c4).leftMargin = i32 / 2;
                        }
                        if (i33 != childCount - 1) {
                            ((LinearLayout.LayoutParams) c3354c4).rightMargin = i32 / 2;
                        }
                    }
                }
            }
            z12 = z16;
        }
        if (z12) {
            for (int i34 = i10; i34 < childCount; i34++) {
                View childAt4 = getChildAt(i34);
                C3354c c3354c5 = (C3354c) childAt4.getLayoutParams();
                if (c3354c5.f13713f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((c3354c5.f13709b * i23) + c3354c5.f13710c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i12, mode != 1073741824 ? iMax : i22);
    }

    @Override // androidx.appcompat.widget.AbstractC3370N
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public C3354c generateLayoutParams(AttributeSet attributeSet) {
        return new C3354c(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.AbstractC3370N
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public C3354c generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return generateDefaultLayoutParams();
        }
        C3354c c3354c = layoutParams instanceof C3354c ? new C3354c((C3354c) layoutParams) : new C3354c(layoutParams);
        if (((LinearLayout.LayoutParams) c3354c).gravity <= 0) {
            ((LinearLayout.LayoutParams) c3354c).gravity = 16;
        }
        return c3354c;
    }

    /* JADX INFO: renamed from: C */
    public C3354c m15076C() {
        C3354c c3354cGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        c3354cGenerateDefaultLayoutParams.f13708a = true;
        return c3354cGenerateDefaultLayoutParams;
    }

    /* JADX INFO: renamed from: D */
    protected boolean m15077D(int i8) {
        boolean zMo14869a = false;
        if (i8 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i8 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i8);
        if (i8 < getChildCount() && (childAt instanceof InterfaceC3352a)) {
            zMo14869a = ((InterfaceC3352a) childAt).mo14869a();
        }
        return (i8 <= 0 || !(childAt2 instanceof InterfaceC3352a)) ? zMo14869a : ((InterfaceC3352a) childAt2).mo14870b() | zMo14869a;
    }

    /* JADX INFO: renamed from: E */
    public void m15078E(C3337d c3337d) {
        this.f13696C = c3337d;
    }

    /* JADX INFO: renamed from: F */
    public boolean m15079F() {
        C3399c c3399c = this.f13700G;
        return c3399c != null && c3399c.m15373B();
    }

    /* JADX INFO: renamed from: I */
    public C3337d m15080I() {
        return this.f13696C;
    }

    /* JADX INFO: renamed from: J */
    public void m15081J(InterfaceC3341h.a aVar, C3337d.a aVar2) {
        this.f13701H = aVar;
        this.f13702I = aVar2;
    }

    /* JADX INFO: renamed from: K */
    public boolean m15082K() {
        C3399c c3399c = this.f13700G;
        return c3399c != null && c3399c.m15379H();
    }

    @Override // androidx.appcompat.view.menu.C3337d.b
    /* JADX INFO: renamed from: a */
    public boolean mo14877a(C3338e c3338e) {
        return this.f13696C.m14941I(c3338e, 0);
    }

    @Override // androidx.appcompat.widget.AbstractC3370N, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C3354c;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public Menu getMenu() {
        if (this.f13696C == null) {
            Context context = getContext();
            C3337d c3337d = new C3337d(context);
            this.f13696C = c3337d;
            c3337d.mo14944M(new C3355d());
            C3399c c3399c = new C3399c(context);
            this.f13700G = c3399c;
            c3399c.m15378G(true);
            C3399c c3399c2 = this.f13700G;
            InterfaceC3341h.a c3353b = this.f13701H;
            if (c3353b == null) {
                c3353b = new C3353b();
            }
            c3399c2.mo14889g(c3353b);
            this.f13696C.m14954b(this.f13700G, this.f13697D);
            this.f13700G.m15376E(this);
        }
        return this.f13696C;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        return this.f13700G.m15381y();
    }

    public int getPopupTheme() {
        return this.f13698E;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C3399c c3399c = this.f13700G;
        if (c3399c != null) {
            c3399c.mo14885b(false);
            if (this.f13700G.m15373B()) {
                this.f13700G.m15382z();
                this.f13700G.m15379H();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m15086y();
    }

    @Override // androidx.appcompat.widget.AbstractC3370N, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        int width;
        int paddingLeft;
        if (!this.f13703J) {
            super.onLayout(z8, i8, i9, i10, i11);
            return;
        }
        int childCount = getChildCount();
        int i12 = (i11 - i9) / 2;
        int dividerWidth = getDividerWidth();
        int i13 = i10 - i8;
        int paddingRight = (i13 - getPaddingRight()) - getPaddingLeft();
        boolean zM15435a = AbstractC3412i0.m15435a(this);
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                C3354c c3354c = (C3354c) childAt.getLayoutParams();
                if (c3354c.f13708a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (m15077D(i16)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zM15435a) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) c3354c).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) c3354c).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i17 = i12 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i17, width, measuredHeight + i17);
                    paddingRight -= measuredWidth;
                    i14 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) c3354c).leftMargin) + ((LinearLayout.LayoutParams) c3354c).rightMargin;
                    m15077D(i16);
                    i15++;
                }
            }
        }
        if (childCount == 1 && i14 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i18 = (i13 / 2) - (measuredWidth2 / 2);
            int i19 = i12 - (measuredHeight2 / 2);
            childAt2.layout(i18, i19, measuredWidth2 + i18, measuredHeight2 + i19);
            return;
        }
        int i20 = i15 - (i14 ^ 1);
        int iMax = Math.max(0, i20 > 0 ? paddingRight / i20 : 0);
        if (zM15435a) {
            int width2 = getWidth() - getPaddingRight();
            for (int i21 = 0; i21 < childCount; i21++) {
                View childAt3 = getChildAt(i21);
                C3354c c3354c2 = (C3354c) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c3354c2.f13708a) {
                    int i22 = width2 - ((LinearLayout.LayoutParams) c3354c2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i23 = i12 - (measuredHeight3 / 2);
                    childAt3.layout(i22 - measuredWidth3, i23, i22, measuredHeight3 + i23);
                    width2 = i22 - ((measuredWidth3 + ((LinearLayout.LayoutParams) c3354c2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i24 = 0; i24 < childCount; i24++) {
            View childAt4 = getChildAt(i24);
            C3354c c3354c3 = (C3354c) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c3354c3.f13708a) {
                int i25 = paddingLeft2 + ((LinearLayout.LayoutParams) c3354c3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i26 = i12 - (measuredHeight4 / 2);
                childAt4.layout(i25, i26, i25 + measuredWidth4, measuredHeight4 + i26);
                paddingLeft2 = i25 + measuredWidth4 + ((LinearLayout.LayoutParams) c3354c3).rightMargin + iMax;
            }
        }
    }

    @Override // androidx.appcompat.widget.AbstractC3370N, android.view.View
    protected void onMeasure(int i8, int i9) {
        C3337d c3337d;
        boolean z8 = this.f13703J;
        boolean z9 = View.MeasureSpec.getMode(i8) == 1073741824;
        this.f13703J = z9;
        if (z8 != z9) {
            this.f13704K = 0;
        }
        int size = View.MeasureSpec.getSize(i8);
        if (this.f13703J && (c3337d = this.f13696C) != null && size != this.f13704K) {
            this.f13704K = size;
            c3337d.m14940H(true);
        }
        int childCount = getChildCount();
        if (this.f13703J && childCount > 0) {
            m15073H(i8, i9);
            return;
        }
        for (int i10 = 0; i10 < childCount; i10++) {
            C3354c c3354c = (C3354c) getChildAt(i10).getLayoutParams();
            ((LinearLayout.LayoutParams) c3354c).rightMargin = 0;
            ((LinearLayout.LayoutParams) c3354c).leftMargin = 0;
        }
        super.onMeasure(i8, i9);
    }

    public void setExpandedActionViewsExclusive(boolean z8) {
        this.f13700G.m15375D(z8);
    }

    public void setOnMenuItemClickListener(InterfaceC3356e interfaceC3356e) {
        this.f13707N = interfaceC3356e;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        this.f13700G.m15377F(drawable);
    }

    public void setOverflowReserved(boolean z8) {
        this.f13699F = z8;
    }

    public void setPopupTheme(int i8) {
        if (this.f13698E != i8) {
            this.f13698E = i8;
            if (i8 == 0) {
                this.f13697D = getContext();
            } else {
                this.f13697D = new ContextThemeWrapper(getContext(), i8);
            }
        }
    }

    public void setPresenter(C3399c c3399c) {
        this.f13700G = c3399c;
        c3399c.m15376E(this);
    }

    /* JADX INFO: renamed from: y */
    public void m15086y() {
        C3399c c3399c = this.f13700G;
        if (c3399c != null) {
            c3399c.m15380w();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.AbstractC3370N
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public C3354c generateDefaultLayoutParams() {
        C3354c c3354c = new C3354c(-2, -2);
        ((LinearLayout.LayoutParams) c3354c).gravity = 16;
        return c3354c;
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f9 = context.getResources().getDisplayMetrics().density;
        this.f13705L = (int) (56.0f * f9);
        this.f13706M = (int) (f9 * 4.0f);
        this.f13697D = context;
        this.f13698E = 0;
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class C3353b implements InterfaceC3341h.a {
        C3353b() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC3341h.a
        /* JADX INFO: renamed from: b */
        public boolean mo15023b(C3337d c3337d) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC3341h.a
        /* JADX INFO: renamed from: a */
        public void mo15022a(C3337d c3337d, boolean z8) {
        }
    }
}
