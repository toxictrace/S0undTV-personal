package androidx.leanback.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import p354m0.AbstractC6593d;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class SeekBar extends View {

    /* JADX INFO: renamed from: A */
    private int f16786A;

    /* JADX INFO: renamed from: n */
    private final RectF f16787n;

    /* JADX INFO: renamed from: o */
    private final RectF f16788o;

    /* JADX INFO: renamed from: p */
    private final RectF f16789p;

    /* JADX INFO: renamed from: q */
    private final Paint f16790q;

    /* JADX INFO: renamed from: r */
    private final Paint f16791r;

    /* JADX INFO: renamed from: s */
    private final Paint f16792s;

    /* JADX INFO: renamed from: t */
    private final Paint f16793t;

    /* JADX INFO: renamed from: u */
    private int f16794u;

    /* JADX INFO: renamed from: v */
    private int f16795v;

    /* JADX INFO: renamed from: w */
    private int f16796w;

    /* JADX INFO: renamed from: x */
    private int f16797x;

    /* JADX INFO: renamed from: y */
    private int f16798y;

    /* JADX INFO: renamed from: z */
    private int f16799z;

    /* JADX INFO: renamed from: androidx.leanback.widget.SeekBar$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class AbstractC3711a {
    }

    public SeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16787n = new RectF();
        this.f16788o = new RectF();
        this.f16789p = new RectF();
        Paint paint = new Paint(1);
        this.f16790q = paint;
        Paint paint2 = new Paint(1);
        this.f16791r = paint2;
        Paint paint3 = new Paint(1);
        this.f16792s = paint3;
        Paint paint4 = new Paint(1);
        this.f16793t = paint4;
        setWillNotDraw(false);
        paint3.setColor(-7829368);
        paint.setColor(-3355444);
        paint2.setColor(-65536);
        paint4.setColor(-1);
        this.f16799z = context.getResources().getDimensionPixelSize(AbstractC6593d.f29019O);
        this.f16786A = context.getResources().getDimensionPixelSize(AbstractC6593d.f29017M);
        this.f16798y = context.getResources().getDimensionPixelSize(AbstractC6593d.f29018N);
    }

    /* JADX INFO: renamed from: a */
    private void m18472a() {
        int i8 = isFocused() ? this.f16786A : this.f16799z;
        int width = getWidth();
        int height = getHeight();
        int i9 = (height - i8) / 2;
        RectF rectF = this.f16789p;
        int i10 = this.f16799z;
        float f9 = i9;
        float f10 = height - i9;
        rectF.set(i10 / 2, f9, width - (i10 / 2), f10);
        int i11 = isFocused() ? this.f16798y : this.f16799z / 2;
        float f11 = width - (i11 * 2);
        float f12 = (this.f16794u / this.f16796w) * f11;
        RectF rectF2 = this.f16787n;
        int i12 = this.f16799z;
        rectF2.set(i12 / 2, f9, (i12 / 2) + f12, f10);
        this.f16788o.set(this.f16787n.right, f9, (this.f16799z / 2) + ((this.f16795v / this.f16796w) * f11), f10);
        this.f16797x = i11 + ((int) f12);
        invalidate();
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return android.widget.SeekBar.class.getName();
    }

    public int getMax() {
        return this.f16796w;
    }

    public int getProgress() {
        return this.f16794u;
    }

    public int getSecondProgress() {
        return this.f16795v;
    }

    public int getSecondaryProgressColor() {
        return this.f16790q.getColor();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f9 = isFocused() ? this.f16798y : this.f16799z / 2;
        canvas.drawRoundRect(this.f16789p, f9, f9, this.f16792s);
        RectF rectF = this.f16788o;
        if (rectF.right > rectF.left) {
            canvas.drawRoundRect(rectF, f9, f9, this.f16790q);
        }
        canvas.drawRoundRect(this.f16787n, f9, f9, this.f16791r);
        canvas.drawCircle(this.f16797x, getHeight() / 2, f9, this.f16793t);
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z8, int i8, Rect rect) {
        super.onFocusChanged(z8, i8, rect);
        m18472a();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i8, int i9, int i10, int i11) {
        super.onSizeChanged(i8, i9, i10, i11);
        m18472a();
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i8, Bundle bundle) {
        return super.performAccessibilityAction(i8, bundle);
    }

    public void setActiveBarHeight(int i8) {
        this.f16786A = i8;
        m18472a();
    }

    public void setActiveRadius(int i8) {
        this.f16798y = i8;
        m18472a();
    }

    public void setBarHeight(int i8) {
        this.f16799z = i8;
        m18472a();
    }

    public void setMax(int i8) {
        this.f16796w = i8;
        m18472a();
    }

    public void setProgress(int i8) {
        int i9 = this.f16796w;
        if (i8 > i9) {
            i8 = i9;
        } else if (i8 < 0) {
            i8 = 0;
        }
        this.f16794u = i8;
        m18472a();
    }

    public void setProgressColor(int i8) {
        this.f16791r.setColor(i8);
    }

    public void setSecondaryProgress(int i8) {
        int i9 = this.f16796w;
        if (i8 > i9) {
            i8 = i9;
        } else if (i8 < 0) {
            i8 = 0;
        }
        this.f16795v = i8;
        m18472a();
    }

    public void setSecondaryProgressColor(int i8) {
        this.f16790q.setColor(i8);
    }

    public void setAccessibilitySeekListener(AbstractC3711a abstractC3711a) {
    }
}
