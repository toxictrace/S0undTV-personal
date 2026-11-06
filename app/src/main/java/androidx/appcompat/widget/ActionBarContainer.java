package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import p297g.AbstractC6156e;
import p297g.AbstractC6160i;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: n */
    private boolean f13631n;

    /* JADX INFO: renamed from: o */
    private View f13632o;

    /* JADX INFO: renamed from: p */
    private View f13633p;

    /* JADX INFO: renamed from: q */
    private View f13634q;

    /* JADX INFO: renamed from: r */
    Drawable f13635r;

    /* JADX INFO: renamed from: s */
    Drawable f13636s;

    /* JADX INFO: renamed from: t */
    Drawable f13637t;

    /* JADX INFO: renamed from: u */
    boolean f13638u;

    /* JADX INFO: renamed from: v */
    boolean f13639v;

    /* JADX INFO: renamed from: w */
    private int f13640w;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new C3397b(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6160i.f27605a);
        this.f13635r = typedArrayObtainStyledAttributes.getDrawable(AbstractC6160i.f27609b);
        this.f13636s = typedArrayObtainStyledAttributes.getDrawable(AbstractC6160i.f27617d);
        this.f13640w = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC6160i.f27637i, -1);
        boolean z8 = true;
        if (getId() == AbstractC6156e.f27471o) {
            this.f13638u = true;
            this.f13637t = typedArrayObtainStyledAttributes.getDrawable(AbstractC6160i.f27613c);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f13638u ? this.f13635r != null || this.f13636s != null : this.f13637t != null) {
            z8 = false;
        }
        setWillNotDraw(z8);
    }

    /* JADX INFO: renamed from: a */
    private int m15055a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    /* JADX INFO: renamed from: b */
    private boolean m15056b(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f13635r;
        if (drawable != null && drawable.isStateful()) {
            this.f13635r.setState(getDrawableState());
        }
        Drawable drawable2 = this.f13636s;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f13636s.setState(getDrawableState());
        }
        Drawable drawable3 = this.f13637t;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f13637t.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f13632o;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f13635r;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f13636s;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f13637t;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f13633p = findViewById(AbstractC6156e.f27457a);
        this.f13634q = findViewById(AbstractC6156e.f27462f);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f13631n || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0048 A[PHI: r1
      0x0048: PHI (r1v4 boolean) = (r1v1 boolean), (r1v1 boolean), (r1v0 boolean) binds: [B:31:0x0077, B:33:0x007b, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        Drawable drawable;
        View view;
        super.onLayout(z8, i8, i9, i10, i11);
        View view2 = this.f13632o;
        boolean z9 = true;
        boolean z10 = false;
        boolean z11 = (view2 == null || view2.getVisibility() == 8) ? false : true;
        if (view2 != null && view2.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view2.getLayoutParams();
            int measuredHeight2 = measuredHeight - view2.getMeasuredHeight();
            int i12 = layoutParams.bottomMargin;
            view2.layout(i8, measuredHeight2 - i12, i10, measuredHeight - i12);
        }
        if (this.f13638u) {
            Drawable drawable2 = this.f13637t;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z9 = z10;
            }
        } else {
            if (this.f13635r != null) {
                if (this.f13633p.getVisibility() == 0 || ((view = this.f13634q) != null && view.getVisibility() == 0)) {
                    this.f13635r.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                } else {
                    this.f13635r.setBounds(0, 0, 0, 0);
                }
                z10 = true;
            }
            this.f13639v = z11;
            if (!z11 || (drawable = this.f13636s) == null) {
                z9 = z10;
            } else {
                drawable.setBounds(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            }
        }
        if (z9) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i8, int i9) {
        int iM15055a;
        int i10;
        if (this.f13633p == null && View.MeasureSpec.getMode(i9) == Integer.MIN_VALUE && (i10 = this.f13640w) >= 0) {
            i9 = View.MeasureSpec.makeMeasureSpec(Math.min(i10, View.MeasureSpec.getSize(i9)), Integer.MIN_VALUE);
        }
        super.onMeasure(i8, i9);
        if (this.f13633p == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i9);
        View view = this.f13632o;
        if (view == null || view.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (m15056b(this.f13633p)) {
            iM15055a = !m15056b(this.f13634q) ? m15055a(this.f13634q) : 0;
        } else {
            iM15055a = m15055a(this.f13633p);
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min(paddingTop + iM15055a + m15055a(this.f13632o), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i9) : Integer.MAX_VALUE));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f13635r;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f13635r);
        }
        this.f13635r = drawable;
        boolean z8 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f13633p != null) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f13638u ? !(this.f13635r != null || this.f13636s != null) : this.f13637t == null) {
            z8 = true;
        }
        setWillNotDraw(z8);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f13637t;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f13637t);
        }
        this.f13637t = drawable;
        boolean z8 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f13638u && (drawable2 = this.f13637t) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f13638u ? !(this.f13635r != null || this.f13636s != null) : this.f13637t == null) {
            z8 = true;
        }
        setWillNotDraw(z8);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f13636s;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f13636s);
        }
        this.f13636s = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f13639v && (drawable2 = this.f13636s) != null) {
                drawable2.setBounds(this.f13632o.getLeft(), this.f13632o.getTop(), this.f13632o.getRight(), this.f13632o.getBottom());
            }
        }
        boolean z8 = false;
        if (!this.f13638u ? !(this.f13635r != null || this.f13636s != null) : this.f13637t == null) {
            z8 = true;
        }
        setWillNotDraw(z8);
        invalidate();
        invalidateOutline();
    }

    public void setTabContainer(AbstractC3389V abstractC3389V) {
        View view = this.f13632o;
        if (view != null) {
            removeView(view);
        }
        this.f13632o = abstractC3389V;
    }

    public void setTransitioning(boolean z8) {
        this.f13631n = z8;
        setDescendantFocusability(z8 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i8) {
        super.setVisibility(i8);
        boolean z8 = i8 == 0;
        Drawable drawable = this.f13635r;
        if (drawable != null) {
            drawable.setVisible(z8, false);
        }
        Drawable drawable2 = this.f13636s;
        if (drawable2 != null) {
            drawable2.setVisible(z8, false);
        }
        Drawable drawable3 = this.f13637t;
        if (drawable3 != null) {
            drawable3.setVisible(z8, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        if (drawable == this.f13635r && !this.f13638u) {
            return true;
        }
        if (drawable == this.f13636s && this.f13639v) {
            return true;
        }
        return (drawable == this.f13637t && this.f13638u) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i8) {
        if (i8 != 0) {
            return super.startActionModeForChild(view, callback, i8);
        }
        return null;
    }
}
