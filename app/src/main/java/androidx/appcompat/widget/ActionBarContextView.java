package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import p135P.AbstractC1883a0;
import p297g.AbstractC6152a;
import p297g.AbstractC6156e;
import p297g.AbstractC6157f;
import p297g.AbstractC6160i;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends AbstractC3395a {

    /* JADX INFO: renamed from: A */
    private TextView f13641A;

    /* JADX INFO: renamed from: B */
    private int f13642B;

    /* JADX INFO: renamed from: C */
    private int f13643C;

    /* JADX INFO: renamed from: D */
    private boolean f13644D;

    /* JADX INFO: renamed from: E */
    private int f13645E;

    /* JADX INFO: renamed from: F */
    private int f13646F;

    /* JADX INFO: renamed from: G */
    private int f13647G;

    /* JADX INFO: renamed from: H */
    private int f13648H;

    /* JADX INFO: renamed from: I */
    private int f13649I;

    /* JADX INFO: renamed from: J */
    private int f13650J;

    /* JADX INFO: renamed from: K */
    private int f13651K;

    /* JADX INFO: renamed from: L */
    private int f13652L;

    /* JADX INFO: renamed from: M */
    private int f13653M;

    /* JADX INFO: renamed from: u */
    private CharSequence f13654u;

    /* JADX INFO: renamed from: v */
    private CharSequence f13655v;

    /* JADX INFO: renamed from: w */
    private View f13656w;

    /* JADX INFO: renamed from: x */
    private View f13657x;

    /* JADX INFO: renamed from: y */
    private LinearLayout f13658y;

    /* JADX INFO: renamed from: z */
    private TextView f13659z;

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6152a.f27377d);
    }

    /* JADX INFO: renamed from: d */
    private void m15057d() {
        if (this.f13658y == null) {
            LayoutInflater.from(getContext()).inflate(AbstractC6157f.f27475a, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f13658y = linearLayout;
            this.f13659z = (TextView) linearLayout.findViewById(AbstractC6156e.f27461e);
            this.f13641A = (TextView) this.f13658y.findViewById(AbstractC6156e.f27460d);
            if (this.f13642B != 0) {
                this.f13659z.setTextAppearance(getContext(), this.f13642B);
            }
            if (this.f13643C != 0) {
                this.f13641A.setTextAppearance(getContext(), this.f13643C);
            }
        }
        this.f13659z.setText(this.f13654u);
        this.f13641A.setText(this.f13655v);
        boolean zIsEmpty = TextUtils.isEmpty(this.f13654u);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f13655v);
        this.f13641A.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f13658y.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f13658y.getParent() == null) {
            addView(this.f13658y);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m15058e() {
        super.setPadding(this.f13646F + this.f13650J, this.f13647G + this.f13651K, this.f13648H + this.f13652L, this.f13649I + this.f13653M);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.AbstractC3395a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.AbstractC3395a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f13655v;
    }

    public CharSequence getTitle() {
        return this.f13654u;
    }

    @Override // androidx.appcompat.widget.AbstractC3395a, android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, AbstractC6160i.f27693w, AbstractC6152a.f27377d, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(AbstractC6160i.f27705z, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C3399c c3399c = this.f13997q;
        if (c3399c != null) {
            c3399c.m15382z();
            this.f13997q.m15372A();
        }
    }

    @Override // androidx.appcompat.widget.AbstractC3395a, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        boolean zM15435a = AbstractC3412i0.m15435a(this);
        int paddingRight = zM15435a ? (i10 - i8) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i11 - i9) - getPaddingTop()) - getPaddingBottom();
        View view = this.f13656w;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f13656w.getLayoutParams();
            int i12 = zM15435a ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i13 = zM15435a ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int iM15361b = AbstractC3395a.m15361b(paddingRight, i12, zM15435a);
            paddingRight = AbstractC3395a.m15361b(iM15361b + m15363c(this.f13656w, iM15361b, paddingTop, paddingTop2, zM15435a), i13, zM15435a);
        }
        int iM15363c = paddingRight;
        LinearLayout linearLayout = this.f13658y;
        if (linearLayout != null && this.f13657x == null && linearLayout.getVisibility() != 8) {
            iM15363c += m15363c(this.f13658y, iM15363c, paddingTop, paddingTop2, zM15435a);
        }
        View view2 = this.f13657x;
        if (view2 != null) {
            m15363c(view2, iM15363c, paddingTop, paddingTop2, zM15435a);
        }
        int paddingLeft = zM15435a ? getPaddingLeft() : (i10 - i8) - getPaddingRight();
        ActionMenuView actionMenuView = this.f13996p;
        if (actionMenuView != null) {
            m15363c(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zM15435a);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i8, int i9) {
        if (View.MeasureSpec.getMode(i8) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i9) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i8);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int i10 = this.f13998r;
        int size2 = i10 > 0 ? i10 + this.f13647G + this.f13649I : View.MeasureSpec.getSize(i9);
        int iMin = size2 - paddingTop;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f13656w;
        if (view != null) {
            int iM15362a = m15362a(view, paddingLeft, iMakeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f13656w.getLayoutParams();
            paddingLeft = iM15362a - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f13996p;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = m15362a(this.f13996p, paddingLeft, iMakeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.f13658y;
        if (linearLayout != null && this.f13657x == null) {
            if (this.f13644D) {
                this.f13658y.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f13658y.getMeasuredWidth();
                boolean z8 = measuredWidth <= paddingLeft;
                if (z8) {
                    paddingLeft -= measuredWidth;
                }
                this.f13658y.setVisibility(z8 ? 0 : 8);
            } else {
                paddingLeft = m15362a(linearLayout, paddingLeft, iMakeMeasureSpec, 0);
            }
        }
        View view2 = this.f13657x;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i11 = layoutParams.width;
            int i12 = i11 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i11 >= 0) {
                paddingLeft = Math.min(i11, paddingLeft);
            }
            int i13 = layoutParams.height;
            int i14 = i13 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i13 >= 0) {
                iMin = Math.min(i13, iMin);
            }
            this.f13657x.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i12), View.MeasureSpec.makeMeasureSpec(iMin, i14));
        }
        if (this.f13998r > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i15 = 0;
        for (int i16 = 0; i16 < childCount; i16++) {
            int measuredHeight = getChildAt(i16).getMeasuredHeight() + paddingTop;
            if (measuredHeight > i15) {
                i15 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i15);
    }

    @Override // androidx.appcompat.widget.AbstractC3395a, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AbstractC3395a
    public void setContentHeight(int i8) {
        this.f13998r = i8;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f13657x;
        if (view2 != null) {
            removeView(view2);
        }
        this.f13657x = view;
        if (view != null && (linearLayout = this.f13658y) != null) {
            removeView(linearLayout);
            this.f13658y = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    @Override // android.view.View
    public void setPadding(int i8, int i9, int i10, int i11) {
        this.f13650J = i8;
        this.f13651K = i9;
        this.f13652L = i10;
        this.f13653M = i11;
        m15058e();
    }

    @Override // android.view.View
    public void setPaddingRelative(int i8, int i9, int i10, int i11) {
        if (getLayoutDirection() != 1) {
            this.f13650J = i8;
            this.f13652L = i10;
        } else {
            this.f13650J = i10;
            this.f13652L = i8;
        }
        this.f13651K = i9;
        this.f13653M = i11;
        m15058e();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f13655v = charSequence;
        m15057d();
    }

    public void setTitle(CharSequence charSequence) {
        this.f13654u = charSequence;
        m15057d();
        AbstractC1883a0.m8995f0(this, charSequence);
    }

    public void setTitleOptional(boolean z8) {
        if (z8 != this.f13644D) {
            requestLayout();
        }
        this.f13644D = z8;
    }

    @Override // androidx.appcompat.widget.AbstractC3395a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i8) {
        super.setVisibility(i8);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        C3393Y c3393yM15340u = C3393Y.m15340u(context, attributeSet, AbstractC6160i.f27693w, i8, 0);
        setBackground(c3393yM15340u.m15347g(AbstractC6160i.f27697x));
        this.f13642B = c3393yM15340u.m15354n(AbstractC6160i.f27506B, 0);
        this.f13643C = c3393yM15340u.m15354n(AbstractC6160i.f27502A, 0);
        this.f13998r = c3393yM15340u.m15353m(AbstractC6160i.f27705z, 0);
        this.f13645E = c3393yM15340u.m15354n(AbstractC6160i.f27701y, AbstractC6157f.f27478d);
        c3393yM15340u.m15360w();
        this.f13650J = getPaddingLeft();
        this.f13651K = getPaddingTop();
        this.f13652L = getPaddingRight();
        this.f13653M = getPaddingBottom();
    }
}
