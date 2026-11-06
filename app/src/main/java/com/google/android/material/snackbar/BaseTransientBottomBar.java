package com.google.android.material.snackbar;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.v4.media.session.AbstractC3307b;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.internal.AbstractC5483n;
import p032D4.AbstractC0342c;
import p059G4.C0718h;
import p059G4.C0723m;
import p063H.AbstractC0746a;
import p077I4.AbstractC1137a;
import p395q4.AbstractC6951a;
import p395q4.AbstractC6953c;
import p395q4.AbstractC6960j;
import p404r4.AbstractC7133a;
import p458x4.AbstractC7778a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class BaseTransientBottomBar {

    /* JADX INFO: renamed from: a */
    private static final TimeInterpolator f23803a = AbstractC7133a.f31092b;

    /* JADX INFO: renamed from: b */
    private static final TimeInterpolator f23804b = AbstractC7133a.f31091a;

    /* JADX INFO: renamed from: c */
    private static final TimeInterpolator f23805c = AbstractC7133a.f31094d;

    /* JADX INFO: renamed from: e */
    private static final int[] f23807e = {AbstractC6951a.f30067I};

    /* JADX INFO: renamed from: f */
    private static final String f23808f = BaseTransientBottomBar.class.getSimpleName();

    /* JADX INFO: renamed from: d */
    static final Handler f23806d = new Handler(Looper.getMainLooper(), new C5493a());

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class Behavior extends SwipeDismissBehavior<View> {

        /* JADX INFO: renamed from: k */
        private final C5494b f23809k = new C5494b(this);

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        /* JADX INFO: renamed from: F */
        public boolean mo26257F(View view) {
            return this.f23809k.m27333a(view);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
        /* JADX INFO: renamed from: k */
        public boolean mo15771k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            this.f23809k.m27334b(coordinatorLayout, view, motionEvent);
            return super.mo15771k(coordinatorLayout, view, motionEvent);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5493a implements Handler.Callback {
        C5493a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i8 = message.what;
            if (i8 == 0) {
                AbstractC3307b.m14783a(message.obj);
                throw null;
            }
            if (i8 != 1) {
                return false;
            }
            AbstractC3307b.m14783a(message.obj);
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class C5494b {
        public C5494b(SwipeDismissBehavior swipeDismissBehavior) {
            swipeDismissBehavior.m26259L(0.1f);
            swipeDismissBehavior.m26258K(0.6f);
            swipeDismissBehavior.m26260M(0);
        }

        /* JADX INFO: renamed from: a */
        public boolean m27333a(View view) {
            return view instanceof C5495c;
        }

        /* JADX INFO: renamed from: b */
        public void m27334b(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (coordinatorLayout.m15756z(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    C5496a.m27340b().m27343e(null);
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                C5496a.m27340b().m27344f(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static GradientDrawable m27331c(int i8, Resources resources) {
        float dimension = resources.getDimension(AbstractC6953c.f30127Z);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(i8);
        return gradientDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static C0718h m27332d(int i8, C0723m c0723m) {
        C0718h c0718h = new C0718h(c0723m);
        c0718h.m3241d0(ColorStateList.valueOf(i8));
        return c0718h;
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    protected static class C5495c extends FrameLayout {

        /* JADX INFO: renamed from: y */
        private static final View.OnTouchListener f23810y = new a();

        /* JADX INFO: renamed from: n */
        C0723m f23811n;

        /* JADX INFO: renamed from: o */
        private int f23812o;

        /* JADX INFO: renamed from: p */
        private final float f23813p;

        /* JADX INFO: renamed from: q */
        private final float f23814q;

        /* JADX INFO: renamed from: r */
        private final int f23815r;

        /* JADX INFO: renamed from: s */
        private final int f23816s;

        /* JADX INFO: renamed from: t */
        private ColorStateList f23817t;

        /* JADX INFO: renamed from: u */
        private PorterDuff.Mode f23818u;

        /* JADX INFO: renamed from: v */
        private Rect f23819v;

        /* JADX INFO: renamed from: w */
        private boolean f23820w;

        /* JADX INFO: renamed from: x */
        private final int f23821x;

        /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$c$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements View.OnTouchListener {
            a() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        protected C5495c(Context context, AttributeSet attributeSet) {
            super(AbstractC1137a.m5083d(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, AbstractC6960j.f30383R3);
            if (typedArrayObtainStyledAttributes.hasValue(AbstractC6960j.f30425Y3)) {
                setElevation(typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC6960j.f30425Y3, 0));
            }
            this.f23812o = typedArrayObtainStyledAttributes.getInt(AbstractC6960j.f30401U3, 0);
            if (typedArrayObtainStyledAttributes.hasValue(AbstractC6960j.f30438a4) || typedArrayObtainStyledAttributes.hasValue(AbstractC6960j.f30445b4)) {
                this.f23811n = C0723m.m3282j(context2, attributeSet, 0, 0).m3326m();
            }
            this.f23813p = typedArrayObtainStyledAttributes.getFloat(AbstractC6960j.f30407V3, 1.0f);
            setBackgroundTintList(AbstractC0342c.m1399a(context2, typedArrayObtainStyledAttributes, AbstractC6960j.f30413W3));
            setBackgroundTintMode(AbstractC5483n.m27248h(typedArrayObtainStyledAttributes.getInt(AbstractC6960j.f30419X3, -1), PorterDuff.Mode.SRC_IN));
            this.f23814q = typedArrayObtainStyledAttributes.getFloat(AbstractC6960j.f30395T3, 1.0f);
            this.f23815r = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC6960j.f30389S3, -1);
            this.f23816s = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC6960j.f30431Z3, -1);
            typedArrayObtainStyledAttributes.recycle();
            this.f23821x = getPaddingEnd();
            setOnTouchListener(f23810y);
            setFocusable(true);
            if (getBackground() == null) {
                setBackground(m27335a());
            }
        }

        /* JADX INFO: renamed from: a */
        private Drawable m27335a() {
            int iM36091k = AbstractC7778a.m36091k(this, AbstractC6951a.f30074e, AbstractC6951a.f30072c, getBackgroundOverlayColorAlpha());
            C0723m c0723m = this.f23811n;
            Drawable drawableM27332d = c0723m != null ? BaseTransientBottomBar.m27332d(iM36091k, c0723m) : BaseTransientBottomBar.m27331c(iM36091k, getResources());
            if (this.f23817t == null) {
                return AbstractC0746a.m3526r(drawableM27332d);
            }
            Drawable drawableM3526r = AbstractC0746a.m3526r(drawableM27332d);
            drawableM3526r.setTintList(this.f23817t);
            return drawableM3526r;
        }

        /* JADX INFO: renamed from: b */
        private void m27336b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.f23819v = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }

        float getActionTextColorAlpha() {
            return this.f23814q;
        }

        int getAnimationMode() {
            return this.f23812o;
        }

        float getBackgroundOverlayColorAlpha() {
            return this.f23813p;
        }

        int getMaxInlineActionWidth() {
            return this.f23816s;
        }

        int getMaxWidth() {
            return this.f23815r;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            requestApplyInsets();
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
            super.onLayout(z8, i8, i9, i10, i11);
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected void onMeasure(int i8, int i9) {
            super.onMeasure(i8, i9);
            if (this.f23815r > 0) {
                int measuredWidth = getMeasuredWidth();
                int i10 = this.f23815r;
                if (measuredWidth > i10) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i10, 1073741824), i9);
                }
            }
        }

        void setAnimationMode(int i8) {
            this.f23812o = i8;
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.f23817t != null) {
                drawable = AbstractC0746a.m3526r(drawable.mutate());
                drawable.setTintList(this.f23817t);
                drawable.setTintMode(this.f23818u);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.f23817t = colorStateList;
            if (getBackground() != null) {
                Drawable drawableM3526r = AbstractC0746a.m3526r(getBackground().mutate());
                drawableM3526r.setTintList(colorStateList);
                drawableM3526r.setTintMode(this.f23818u);
                if (drawableM3526r != getBackground()) {
                    super.setBackgroundDrawable(drawableM3526r);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.f23818u = mode;
            if (getBackground() != null) {
                Drawable drawableM3526r = AbstractC0746a.m3526r(getBackground().mutate());
                drawableM3526r.setTintMode(mode);
                if (drawableM3526r != getBackground()) {
                    super.setBackgroundDrawable(drawableM3526r);
                }
            }
        }

        @Override // android.view.View
        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (this.f23820w || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            m27336b((ViewGroup.MarginLayoutParams) layoutParams);
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f23810y);
            super.setOnClickListener(onClickListener);
        }

        private void setBaseTransientBottomBar(BaseTransientBottomBar baseTransientBottomBar) {
        }
    }
}
