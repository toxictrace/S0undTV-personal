package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: androidx.cardview.widget.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C3434d extends Drawable {

    /* JADX INFO: renamed from: a */
    private float f14188a;

    /* JADX INFO: renamed from: c */
    private final RectF f14190c;

    /* JADX INFO: renamed from: d */
    private final Rect f14191d;

    /* JADX INFO: renamed from: e */
    private float f14192e;

    /* JADX INFO: renamed from: h */
    private ColorStateList f14195h;

    /* JADX INFO: renamed from: i */
    private PorterDuffColorFilter f14196i;

    /* JADX INFO: renamed from: j */
    private ColorStateList f14197j;

    /* JADX INFO: renamed from: f */
    private boolean f14193f = false;

    /* JADX INFO: renamed from: g */
    private boolean f14194g = true;

    /* JADX INFO: renamed from: k */
    private PorterDuff.Mode f14198k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b */
    private final Paint f14189b = new Paint(5);

    C3434d(ColorStateList colorStateList, float f9) {
        this.f14188a = f9;
        m15577e(colorStateList);
        this.f14190c = new RectF();
        this.f14191d = new Rect();
    }

    /* JADX INFO: renamed from: a */
    private PorterDuffColorFilter m15576a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    /* JADX INFO: renamed from: e */
    private void m15577e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f14195h = colorStateList;
        this.f14189b.setColor(colorStateList.getColorForState(getState(), this.f14195h.getDefaultColor()));
    }

    /* JADX INFO: renamed from: i */
    private void m15578i(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f14190c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f14191d.set(rect);
        if (this.f14193f) {
            this.f14191d.inset((int) Math.ceil(AbstractC3435e.m15585a(this.f14192e, this.f14188a, this.f14194g)), (int) Math.ceil(AbstractC3435e.m15586b(this.f14192e, this.f14188a, this.f14194g)));
            this.f14190c.set(this.f14191d);
        }
    }

    /* JADX INFO: renamed from: b */
    public ColorStateList m15579b() {
        return this.f14195h;
    }

    /* JADX INFO: renamed from: c */
    float m15580c() {
        return this.f14192e;
    }

    /* JADX INFO: renamed from: d */
    public float m15581d() {
        return this.f14188a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z8;
        Paint paint = this.f14189b;
        if (this.f14196i == null || paint.getColorFilter() != null) {
            z8 = false;
        } else {
            paint.setColorFilter(this.f14196i);
            z8 = true;
        }
        RectF rectF = this.f14190c;
        float f9 = this.f14188a;
        canvas.drawRoundRect(rectF, f9, f9, paint);
        if (z8) {
            paint.setColorFilter(null);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m15582f(ColorStateList colorStateList) {
        m15577e(colorStateList);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: g */
    void m15583g(float f9, boolean z8, boolean z9) {
        if (f9 == this.f14192e && this.f14193f == z8 && this.f14194g == z9) {
            return;
        }
        this.f14192e = f9;
        this.f14193f = z8;
        this.f14194g = z9;
        m15578i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f14191d, this.f14188a);
    }

    /* JADX INFO: renamed from: h */
    void m15584h(float f9) {
        if (f9 == this.f14188a) {
            return;
        }
        this.f14188a = f9;
        m15578i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f14197j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f14195h;
        return (colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m15578i(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f14195h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z8 = colorForState != this.f14189b.getColor();
        if (z8) {
            this.f14189b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f14197j;
        if (colorStateList2 == null || (mode = this.f14198k) == null) {
            return z8;
        }
        this.f14196i = m15576a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i8) {
        this.f14189b.setAlpha(i8);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f14189b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f14197j = colorStateList;
        this.f14196i = m15576a(colorStateList, this.f14198k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f14198k = mode;
        this.f14196i = m15576a(this.f14197j, mode);
        invalidateSelf();
    }
}
