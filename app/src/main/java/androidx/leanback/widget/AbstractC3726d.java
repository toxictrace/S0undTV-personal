package androidx.leanback.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.FrameLayout;
import java.util.ArrayList;
import p354m0.AbstractC6597h;
import p354m0.AbstractC6602m;

/* JADX INFO: renamed from: androidx.leanback.widget.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3726d extends FrameLayout {

    /* JADX INFO: renamed from: E */
    private static final int[] f16858E = {R.attr.state_pressed};

    /* JADX INFO: renamed from: A */
    float f16859A;

    /* JADX INFO: renamed from: B */
    float f16860B;

    /* JADX INFO: renamed from: C */
    private Animation f16861C;

    /* JADX INFO: renamed from: D */
    private final Runnable f16862D;

    /* JADX INFO: renamed from: n */
    private int f16863n;

    /* JADX INFO: renamed from: o */
    private int f16864o;

    /* JADX INFO: renamed from: p */
    private int f16865p;

    /* JADX INFO: renamed from: q */
    private ArrayList f16866q;

    /* JADX INFO: renamed from: r */
    ArrayList f16867r;

    /* JADX INFO: renamed from: s */
    ArrayList f16868s;

    /* JADX INFO: renamed from: t */
    private int f16869t;

    /* JADX INFO: renamed from: u */
    private int f16870u;

    /* JADX INFO: renamed from: v */
    private boolean f16871v;

    /* JADX INFO: renamed from: w */
    private int f16872w;

    /* JADX INFO: renamed from: x */
    private final int f16873x;

    /* JADX INFO: renamed from: y */
    private final int f16874y;

    /* JADX INFO: renamed from: z */
    float f16875z;

    /* JADX INFO: renamed from: androidx.leanback.widget.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC3726d.this.m18563c(true);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.d$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class e extends Animation {
        e() {
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.d$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    final class f extends e {

        /* JADX INFO: renamed from: o */
        private float f16881o;

        /* JADX INFO: renamed from: p */
        private float f16882p;

        public f(float f9, float f10) {
            super();
            this.f16881o = f9;
            this.f16882p = f10 - f9;
        }

        @Override // android.view.animation.Animation
        protected void applyTransformation(float f9, Transformation transformation) {
            AbstractC3726d.this.f16860B = this.f16881o + (f9 * this.f16882p);
            for (int i8 = 0; i8 < AbstractC3726d.this.f16867r.size(); i8++) {
                ((View) AbstractC3726d.this.f16867r.get(i8)).setAlpha(AbstractC3726d.this.f16860B);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.d$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    final class g extends e {

        /* JADX INFO: renamed from: o */
        private float f16884o;

        /* JADX INFO: renamed from: p */
        private float f16885p;

        public g(float f9, float f10) {
            super();
            this.f16884o = f9;
            this.f16885p = f10 - f9;
        }

        @Override // android.view.animation.Animation
        protected void applyTransformation(float f9, Transformation transformation) {
            AbstractC3726d abstractC3726d = AbstractC3726d.this;
            abstractC3726d.f16859A = this.f16884o + (f9 * this.f16885p);
            abstractC3726d.requestLayout();
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.d$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    final class h extends e {

        /* JADX INFO: renamed from: o */
        private float f16887o;

        /* JADX INFO: renamed from: p */
        private float f16888p;

        public h(float f9, float f10) {
            super();
            this.f16887o = f9;
            this.f16888p = f10 - f9;
        }

        @Override // android.view.animation.Animation
        protected void applyTransformation(float f9, Transformation transformation) {
            AbstractC3726d abstractC3726d = AbstractC3726d.this;
            abstractC3726d.f16875z = this.f16887o + (f9 * this.f16888p);
            abstractC3726d.requestLayout();
        }
    }

    public AbstractC3726d(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f16862D = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6602m.f29267s, i8, 0);
        try {
            this.f16863n = typedArrayObtainStyledAttributes.getInteger(AbstractC6602m.f29271w, 0);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(AbstractC6602m.f29270v);
            if (drawable != null) {
                setForeground(drawable);
            }
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(AbstractC6602m.f29269u);
            if (drawable2 != null) {
                setBackground(drawable2);
            }
            this.f16864o = typedArrayObtainStyledAttributes.getInteger(AbstractC6602m.f29273y, 1);
            int integer = typedArrayObtainStyledAttributes.getInteger(AbstractC6602m.f29272x, 2);
            this.f16865p = integer;
            int i9 = this.f16864o;
            if (integer < i9) {
                this.f16865p = i9;
            }
            this.f16872w = typedArrayObtainStyledAttributes.getInteger(AbstractC6602m.f29274z, getResources().getInteger(AbstractC6597h.f29159c));
            this.f16874y = typedArrayObtainStyledAttributes.getInteger(AbstractC6602m.f29217A, getResources().getInteger(AbstractC6597h.f29160d));
            this.f16873x = typedArrayObtainStyledAttributes.getInteger(AbstractC6602m.f29268t, getResources().getInteger(AbstractC6597h.f29158b));
            typedArrayObtainStyledAttributes.recycle();
            this.f16871v = true;
            this.f16866q = new ArrayList();
            this.f16867r = new ArrayList();
            this.f16868s = new ArrayList();
            this.f16875z = 0.0f;
            this.f16859A = getFinalInfoVisFraction();
            this.f16860B = getFinalInfoAlpha();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m18554a(boolean z8) {
        m18564f();
        if (z8) {
            for (int i8 = 0; i8 < this.f16867r.size(); i8++) {
                ((View) this.f16867r.get(i8)).setVisibility(0);
            }
        }
        if ((z8 ? 1.0f : 0.0f) == this.f16860B) {
            return;
        }
        f fVar = new f(this.f16860B, z8 ? 1.0f : 0.0f);
        this.f16861C = fVar;
        fVar.setDuration(this.f16873x);
        this.f16861C.setInterpolator(new DecelerateInterpolator());
        this.f16861C.setAnimationListener(new d());
        startAnimation(this.f16861C);
    }

    /* JADX INFO: renamed from: b */
    private void m18555b(boolean z8) {
        m18564f();
        if (z8) {
            for (int i8 = 0; i8 < this.f16867r.size(); i8++) {
                ((View) this.f16867r.get(i8)).setVisibility(0);
            }
        }
        float f9 = z8 ? 1.0f : 0.0f;
        if (this.f16859A == f9) {
            return;
        }
        g gVar = new g(this.f16859A, f9);
        this.f16861C = gVar;
        gVar.setDuration(this.f16874y);
        this.f16861C.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f16861C.setAnimationListener(new c());
        startAnimation(this.f16861C);
    }

    /* JADX INFO: renamed from: d */
    private void m18556d() {
        int i8;
        if (m18560l() && (i8 = this.f16864o) == 1) {
            setInfoViewVisibility(m18562n(i8));
        }
    }

    /* JADX INFO: renamed from: e */
    private void m18557e(boolean z8) {
        removeCallbacks(this.f16862D);
        if (this.f16863n != 3) {
            if (this.f16864o == 2) {
                setInfoViewVisibility(z8);
            }
        } else if (!z8) {
            m18563c(false);
        } else if (this.f16871v) {
            postDelayed(this.f16862D, this.f16872w);
        } else {
            post(this.f16862D);
            this.f16871v = true;
        }
    }

    /* JADX INFO: renamed from: g */
    private void m18558g() {
        this.f16866q.clear();
        this.f16867r.clear();
        this.f16868s.clear();
        int childCount = getChildCount();
        boolean z8 = m18560l() && m18561m(this.f16864o);
        boolean z9 = m18559k() && this.f16875z > 0.0f;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt != null) {
                int i9 = ((i) childAt.getLayoutParams()).f16890a;
                if (i9 == 1) {
                    childAt.setAlpha(this.f16860B);
                    this.f16867r.add(childAt);
                    childAt.setVisibility(z8 ? 0 : 8);
                } else if (i9 == 2) {
                    this.f16868s.add(childAt);
                    childAt.setVisibility(z9 ? 0 : 8);
                } else {
                    this.f16866q.add(childAt);
                    childAt.setVisibility(0);
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private boolean m18559k() {
        return this.f16863n == 3;
    }

    /* JADX INFO: renamed from: l */
    private boolean m18560l() {
        return this.f16863n != 0;
    }

    /* JADX INFO: renamed from: m */
    private boolean m18561m(int i8) {
        if (i8 == 0) {
            return true;
        }
        if (i8 == 1) {
            return isActivated();
        }
        if (i8 != 2) {
            return false;
        }
        if (this.f16863n == 2) {
            return this.f16859A > 0.0f;
        }
        return isSelected();
    }

    /* JADX INFO: renamed from: n */
    private boolean m18562n(int i8) {
        if (i8 == 0) {
            return true;
        }
        if (i8 == 1) {
            return isActivated();
        }
        if (i8 != 2) {
            return false;
        }
        return isSelected();
    }

    private void setInfoViewVisibility(boolean z8) {
        int i8 = this.f16863n;
        if (i8 != 3) {
            if (i8 != 2) {
                if (i8 == 1) {
                    m18554a(z8);
                    return;
                }
                return;
            } else {
                if (this.f16864o == 2) {
                    m18555b(z8);
                    return;
                }
                for (int i9 = 0; i9 < this.f16867r.size(); i9++) {
                    ((View) this.f16867r.get(i9)).setVisibility(z8 ? 0 : 8);
                }
                return;
            }
        }
        if (z8) {
            for (int i10 = 0; i10 < this.f16867r.size(); i10++) {
                ((View) this.f16867r.get(i10)).setVisibility(0);
            }
            return;
        }
        for (int i11 = 0; i11 < this.f16867r.size(); i11++) {
            ((View) this.f16867r.get(i11)).setVisibility(8);
        }
        for (int i12 = 0; i12 < this.f16868s.size(); i12++) {
            ((View) this.f16868s.get(i12)).setVisibility(8);
        }
        this.f16875z = 0.0f;
    }

    /* JADX INFO: renamed from: c */
    void m18563c(boolean z8) {
        m18564f();
        int i8 = 0;
        if (z8) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f16869t, 1073741824);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            int iMax = 0;
            for (int i9 = 0; i9 < this.f16868s.size(); i9++) {
                View view = (View) this.f16868s.get(i9);
                view.setVisibility(0);
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                iMax = Math.max(iMax, view.getMeasuredHeight());
            }
            i8 = iMax;
        }
        h hVar = new h(this.f16875z, z8 ? i8 : 0.0f);
        this.f16861C = hVar;
        hVar.setDuration(this.f16874y);
        this.f16861C.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f16861C.setAnimationListener(new b());
        startAnimation(this.f16861C);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof i;
    }

    /* JADX INFO: renamed from: f */
    void m18564f() {
        Animation animation = this.f16861C;
        if (animation != null) {
            animation.cancel();
            this.f16861C = null;
            clearAnimation();
        }
    }

    public int getCardType() {
        return this.f16863n;
    }

    @Deprecated
    public int getExtraVisibility() {
        return this.f16865p;
    }

    final float getFinalInfoAlpha() {
        return (this.f16863n == 1 && this.f16864o == 2 && !isSelected()) ? 0.0f : 1.0f;
    }

    final float getFinalInfoVisFraction() {
        return (this.f16863n == 2 && this.f16864o == 2 && !isSelected()) ? 0.0f : 1.0f;
    }

    public int getInfoVisibility() {
        return this.f16864o;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public i generateDefaultLayoutParams() {
        return new i(-2, -2);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public i generateLayoutParams(AttributeSet attributeSet) {
        return new i(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public i generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof i ? new i((i) layoutParams) : new i(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i8) {
        boolean z8 = false;
        boolean z9 = false;
        for (int i9 : super.onCreateDrawableState(i8)) {
            if (i9 == 16842919) {
                z8 = true;
            }
            if (i9 == 16842910) {
                z9 = true;
            }
        }
        if (z8 && z9) {
            return View.PRESSED_ENABLED_STATE_SET;
        }
        if (z8) {
            return f16858E;
        }
        return z9 ? View.ENABLED_STATE_SET : View.EMPTY_STATE_SET;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f16862D);
        m18564f();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        float paddingTop = getPaddingTop();
        for (int i12 = 0; i12 < this.f16866q.size(); i12++) {
            View view = (View) this.f16866q.get(i12);
            if (view.getVisibility() != 8) {
                view.layout(getPaddingLeft(), (int) paddingTop, this.f16869t + getPaddingLeft(), (int) (view.getMeasuredHeight() + paddingTop));
                paddingTop += view.getMeasuredHeight();
            }
        }
        if (m18560l()) {
            float measuredHeight = 0.0f;
            for (int i13 = 0; i13 < this.f16867r.size(); i13++) {
                measuredHeight += ((View) this.f16867r.get(i13)).getMeasuredHeight();
            }
            int i14 = this.f16863n;
            if (i14 == 1) {
                paddingTop -= measuredHeight;
                if (paddingTop < 0.0f) {
                    paddingTop = 0.0f;
                }
            } else if (i14 != 2) {
                paddingTop -= this.f16875z;
            } else if (this.f16864o == 2) {
                measuredHeight *= this.f16859A;
            }
            for (int i15 = 0; i15 < this.f16867r.size(); i15++) {
                View view2 = (View) this.f16867r.get(i15);
                if (view2.getVisibility() != 8) {
                    int measuredHeight2 = view2.getMeasuredHeight();
                    if (measuredHeight2 > measuredHeight) {
                        measuredHeight2 = (int) measuredHeight;
                    }
                    float f9 = measuredHeight2;
                    paddingTop += f9;
                    view2.layout(getPaddingLeft(), (int) paddingTop, this.f16869t + getPaddingLeft(), (int) paddingTop);
                    measuredHeight -= f9;
                    if (measuredHeight <= 0.0f) {
                        break;
                    }
                }
            }
            if (m18559k()) {
                for (int i16 = 0; i16 < this.f16868s.size(); i16++) {
                    View view3 = (View) this.f16868s.get(i16);
                    if (view3.getVisibility() != 8) {
                        view3.layout(getPaddingLeft(), (int) paddingTop, this.f16869t + getPaddingLeft(), (int) (view3.getMeasuredHeight() + paddingTop));
                        paddingTop += view3.getMeasuredHeight();
                    }
                }
            }
        }
        onSizeChanged(0, 0, i10 - i8, i11 - i9);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i8, int i9) {
        int measuredHeight;
        int measuredHeight2;
        boolean z8 = false;
        this.f16869t = 0;
        this.f16870u = 0;
        m18558g();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int measuredHeight3 = 0;
        int iCombineMeasuredStates = 0;
        for (int i10 = 0; i10 < this.f16866q.size(); i10++) {
            View view = (View) this.f16866q.get(i10);
            if (view.getVisibility() != 8) {
                measureChild(view, iMakeMeasureSpec, iMakeMeasureSpec);
                this.f16869t = Math.max(this.f16869t, view.getMeasuredWidth());
                measuredHeight3 += view.getMeasuredHeight();
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
            }
        }
        setPivotX(this.f16869t / 2);
        setPivotY(measuredHeight3 / 2);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.f16869t, 1073741824);
        if (m18560l()) {
            measuredHeight = 0;
            for (int i11 = 0; i11 < this.f16867r.size(); i11++) {
                View view2 = (View) this.f16867r.get(i11);
                if (view2.getVisibility() != 8) {
                    measureChild(view2, iMakeMeasureSpec2, iMakeMeasureSpec);
                    if (this.f16863n != 1) {
                        measuredHeight += view2.getMeasuredHeight();
                    }
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view2.getMeasuredState());
                }
            }
            if (m18559k()) {
                measuredHeight2 = 0;
                for (int i12 = 0; i12 < this.f16868s.size(); i12++) {
                    View view3 = (View) this.f16868s.get(i12);
                    if (view3.getVisibility() != 8) {
                        measureChild(view3, iMakeMeasureSpec2, iMakeMeasureSpec);
                        measuredHeight2 += view3.getMeasuredHeight();
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view3.getMeasuredState());
                    }
                }
            } else {
                measuredHeight2 = 0;
            }
        } else {
            measuredHeight = 0;
            measuredHeight2 = 0;
        }
        if (m18560l() && this.f16864o == 2) {
            z8 = true;
        }
        float f9 = measuredHeight3;
        float f10 = measuredHeight;
        if (z8) {
            f10 *= this.f16859A;
        }
        this.f16870u = (int) (((f9 + f10) + measuredHeight2) - (z8 ? 0.0f : this.f16875z));
        setMeasuredDimension(View.resolveSizeAndState(this.f16869t + getPaddingLeft() + getPaddingRight(), i8, iCombineMeasuredStates), View.resolveSizeAndState(this.f16870u + getPaddingTop() + getPaddingBottom(), i9, iCombineMeasuredStates << 16));
    }

    @Override // android.view.View
    public void setActivated(boolean z8) {
        if (z8 != isActivated()) {
            super.setActivated(z8);
            m18556d();
        }
    }

    public void setCardType(int i8) {
        if (this.f16863n != i8) {
            if (i8 < 0 || i8 >= 4) {
                Log.e("BaseCardView", "Invalid card type specified: " + i8 + ". Defaulting to type CARD_TYPE_MAIN_ONLY.");
                this.f16863n = 0;
            } else {
                this.f16863n = i8;
            }
            requestLayout();
        }
    }

    @Deprecated
    public void setExtraVisibility(int i8) {
        if (this.f16865p != i8) {
            this.f16865p = i8;
        }
    }

    public void setInfoVisibility(int i8) {
        if (this.f16864o != i8) {
            m18564f();
            this.f16864o = i8;
            this.f16859A = getFinalInfoVisFraction();
            requestLayout();
            float finalInfoAlpha = getFinalInfoAlpha();
            if (finalInfoAlpha != this.f16860B) {
                this.f16860B = finalInfoAlpha;
                for (int i9 = 0; i9 < this.f16867r.size(); i9++) {
                    ((View) this.f16867r.get(i9)).setAlpha(this.f16860B);
                }
            }
        }
    }

    @Override // android.view.View
    public void setSelected(boolean z8) {
        if (z8 != isSelected()) {
            super.setSelected(z8);
            m18557e(isSelected());
        }
    }

    public void setSelectedAnimationDelayed(boolean z8) {
        this.f16871v = z8;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.View
    public String toString() {
        return super.toString();
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.d$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class i extends FrameLayout.LayoutParams {

        /* JADX INFO: renamed from: a */
        public int f16890a;

        public i(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f16890a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6602m.f29218B);
            this.f16890a = typedArrayObtainStyledAttributes.getInt(AbstractC6602m.f29219C, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public i(int i8, int i9) {
            super(i8, i9);
            this.f16890a = 0;
        }

        public i(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f16890a = 0;
        }

        public i(i iVar) {
            super((ViewGroup.MarginLayoutParams) iVar);
            this.f16890a = 0;
            this.f16890a = iVar.f16890a;
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements Animation.AnimationListener {
        b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            if (AbstractC3726d.this.f16875z == 0.0f) {
                for (int i8 = 0; i8 < AbstractC3726d.this.f16868s.size(); i8++) {
                    ((View) AbstractC3726d.this.f16868s.get(i8)).setVisibility(8);
                }
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.d$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c implements Animation.AnimationListener {
        c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            if (AbstractC3726d.this.f16859A == 0.0f) {
                for (int i8 = 0; i8 < AbstractC3726d.this.f16867r.size(); i8++) {
                    ((View) AbstractC3726d.this.f16867r.get(i8)).setVisibility(8);
                }
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.d$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class d implements Animation.AnimationListener {
        d() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            if (AbstractC3726d.this.f16860B == 0.0d) {
                for (int i8 = 0; i8 < AbstractC3726d.this.f16867r.size(); i8++) {
                    ((View) AbstractC3726d.this.f16867r.get(i8)).setVisibility(8);
                }
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }
}
