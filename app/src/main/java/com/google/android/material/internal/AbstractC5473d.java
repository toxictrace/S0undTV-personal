package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.appcompat.widget.AbstractC3370N;
import p395q4.AbstractC6960j;

/* JADX INFO: renamed from: com.google.android.material.internal.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5473d extends AbstractC3370N {

    /* JADX INFO: renamed from: C */
    private Drawable f23726C;

    /* JADX INFO: renamed from: D */
    private final Rect f23727D;

    /* JADX INFO: renamed from: E */
    private final Rect f23728E;

    /* JADX INFO: renamed from: F */
    private int f23729F;

    /* JADX INFO: renamed from: G */
    protected boolean f23730G;

    /* JADX INFO: renamed from: H */
    boolean f23731H;

    public AbstractC5473d(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f23727D = new Rect();
        this.f23728E = new Rect();
        this.f23729F = 119;
        this.f23730G = true;
        this.f23731H = false;
        TypedArray typedArrayM27233h = AbstractC5480k.m27233h(context, attributeSet, AbstractC6960j.f30477g1, i8, 0, new int[0]);
        this.f23729F = typedArrayM27233h.getInt(AbstractC6960j.f30491i1, this.f23729F);
        Drawable drawable = typedArrayM27233h.getDrawable(AbstractC6960j.f30484h1);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f23730G = typedArrayM27233h.getBoolean(AbstractC6960j.f30498j1, true);
        typedArrayM27233h.recycle();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f23726C;
        if (drawable != null) {
            if (this.f23731H) {
                this.f23731H = false;
                Rect rect = this.f23727D;
                Rect rect2 = this.f23728E;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                if (this.f23730G) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                Gravity.apply(this.f23729F, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float f9, float f10) {
        super.drawableHotspotChanged(f9, f10);
        Drawable drawable = this.f23726C;
        if (drawable != null) {
            drawable.setHotspot(f9, f10);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f23726C;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f23726C.setState(getDrawableState());
    }

    @Override // android.view.View
    public Drawable getForeground() {
        return this.f23726C;
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f23729F;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f23726C;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // androidx.appcompat.widget.AbstractC3370N, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        super.onLayout(z8, i8, i9, i10, i11);
        this.f23731H = z8 | this.f23731H;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i8, int i9, int i10, int i11) {
        super.onSizeChanged(i8, i9, i10, i11);
        this.f23731H = true;
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.f23726C;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f23726C);
            }
            this.f23726C = drawable;
            this.f23731H = true;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f23729F == 119) {
                    drawable.getPadding(new Rect());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setForegroundGravity(int i8) {
        if (this.f23729F != i8) {
            if ((8388615 & i8) == 0) {
                i8 |= 8388611;
            }
            if ((i8 & 112) == 0) {
                i8 |= 48;
            }
            this.f23729F = i8;
            if (i8 == 119 && this.f23726C != null) {
                this.f23726C.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f23726C;
    }
}
