package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import p297g.AbstractC6152a;
import p297g.AbstractC6160i;

/* JADX INFO: renamed from: androidx.appcompat.widget.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3395a extends ViewGroup {

    /* JADX INFO: renamed from: n */
    protected final a f13994n;

    /* JADX INFO: renamed from: o */
    protected final Context f13995o;

    /* JADX INFO: renamed from: p */
    protected ActionMenuView f13996p;

    /* JADX INFO: renamed from: q */
    protected C3399c f13997q;

    /* JADX INFO: renamed from: r */
    protected int f13998r;

    /* JADX INFO: renamed from: s */
    private boolean f13999s;

    /* JADX INFO: renamed from: t */
    private boolean f14000t;

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    protected class a {

        /* JADX INFO: renamed from: a */
        private boolean f14001a = false;

        protected a() {
        }
    }

    AbstractC3395a(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f13994n = new a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(AbstractC6152a.f27374a, typedValue, true) || typedValue.resourceId == 0) {
            this.f13995o = context;
        } else {
            this.f13995o = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    /* JADX INFO: renamed from: b */
    protected static int m15361b(int i8, int i9, boolean z8) {
        return z8 ? i8 - i9 : i8 + i9;
    }

    /* JADX INFO: renamed from: a */
    protected int m15362a(View view, int i8, int i9, int i10) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE), i9);
        return Math.max(0, (i8 - view.getMeasuredWidth()) - i10);
    }

    /* JADX INFO: renamed from: c */
    protected int m15363c(View view, int i8, int i9, int i10, boolean z8) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i11 = i9 + ((i10 - measuredHeight) / 2);
        if (z8) {
            view.layout(i8 - measuredWidth, i11, i8, measuredHeight + i11);
        } else {
            view.layout(i8, i11, i8 + measuredWidth, measuredHeight + i11);
        }
        return z8 ? -measuredWidth : measuredWidth;
    }

    public int getAnimatedVisibility() {
        return getVisibility();
    }

    public int getContentHeight() {
        return this.f13998r;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, AbstractC6160i.f27605a, AbstractC6152a.f27376c, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(AbstractC6160i.f27637i, 0));
        typedArrayObtainStyledAttributes.recycle();
        C3399c c3399c = this.f13997q;
        if (c3399c != null) {
            c3399c.m15374C(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f14000t = false;
        }
        if (!this.f14000t) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f14000t = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f14000t = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f13999s = false;
        }
        if (!this.f13999s) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f13999s = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f13999s = false;
        }
        return true;
    }

    public abstract void setContentHeight(int i8);

    @Override // android.view.View
    public void setVisibility(int i8) {
        if (i8 != getVisibility()) {
            super.setVisibility(i8);
        }
    }
}
