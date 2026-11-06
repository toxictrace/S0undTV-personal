package androidx.leanback.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import p135P.AbstractC1883a0;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class HorizontalGridView extends AbstractC3728e {

    /* JADX INFO: renamed from: l1 */
    private boolean f16574l1;

    /* JADX INFO: renamed from: m1 */
    private boolean f16575m1;

    /* JADX INFO: renamed from: n1 */
    private Paint f16576n1;

    /* JADX INFO: renamed from: o1 */
    private Bitmap f16577o1;

    /* JADX INFO: renamed from: p1 */
    private LinearGradient f16578p1;

    /* JADX INFO: renamed from: q1 */
    private int f16579q1;

    /* JADX INFO: renamed from: r1 */
    private int f16580r1;

    /* JADX INFO: renamed from: s1 */
    private Bitmap f16581s1;

    /* JADX INFO: renamed from: t1 */
    private LinearGradient f16582t1;

    /* JADX INFO: renamed from: u1 */
    private int f16583u1;

    /* JADX INFO: renamed from: v1 */
    private int f16584v1;

    /* JADX INFO: renamed from: w1 */
    private final Rect f16585w1;

    public HorizontalGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: Z1 */
    private boolean m18322Z1() {
        if (!this.f16575m1) {
            return false;
        }
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (this.f16894c1.m18122C2(getChildAt(childCount)) > (getWidth() - getPaddingRight()) + this.f16584v1) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a2 */
    private boolean m18323a2() {
        if (!this.f16574l1) {
            return false;
        }
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            if (this.f16894c1.m18121B2(getChildAt(i8)) < getPaddingLeft() - this.f16580r1) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b2 */
    private void m18324b2() {
        if (this.f16574l1 || this.f16575m1) {
            setLayerType(2, null);
            setWillNotDraw(false);
        } else {
            setLayerType(0, null);
            setWillNotDraw(true);
        }
    }

    private Bitmap getTempBitmapHigh() {
        Bitmap bitmap = this.f16581s1;
        if (bitmap == null || bitmap.getWidth() != this.f16583u1 || this.f16581s1.getHeight() != getHeight()) {
            this.f16581s1 = Bitmap.createBitmap(this.f16583u1, getHeight(), Bitmap.Config.ARGB_8888);
        }
        return this.f16581s1;
    }

    private Bitmap getTempBitmapLow() {
        Bitmap bitmap = this.f16577o1;
        if (bitmap == null || bitmap.getWidth() != this.f16579q1 || this.f16577o1.getHeight() != getHeight()) {
            this.f16577o1 = Bitmap.createBitmap(this.f16579q1, getHeight(), Bitmap.Config.ARGB_8888);
        }
        return this.f16577o1;
    }

    /* JADX INFO: renamed from: Y1 */
    protected void m18325Y1(Context context, AttributeSet attributeSet) {
        m18579U1(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3733g0.f16921k);
        AbstractC1883a0.m8987b0(this, context, AbstractC3733g0.f16921k, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        setRowHeight(typedArrayObtainStyledAttributes);
        setNumRows(typedArrayObtainStyledAttributes.getInt(AbstractC3733g0.f16922l, 1));
        typedArrayObtainStyledAttributes.recycle();
        m18324b2();
        Paint paint = new Paint();
        this.f16576n1 = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void draw(Canvas canvas) {
        boolean zM18323a2 = m18323a2();
        boolean zM18322Z1 = m18322Z1();
        if (!zM18323a2) {
            this.f16577o1 = null;
        }
        if (!zM18322Z1) {
            this.f16581s1 = null;
        }
        if (!zM18323a2 && !zM18322Z1) {
            super.draw(canvas);
            return;
        }
        int paddingLeft = this.f16574l1 ? (getPaddingLeft() - this.f16580r1) - this.f16579q1 : 0;
        int width = this.f16575m1 ? (getWidth() - getPaddingRight()) + this.f16584v1 + this.f16583u1 : getWidth();
        int iSave = canvas.save();
        canvas.clipRect((this.f16574l1 ? this.f16579q1 : 0) + paddingLeft, 0, width - (this.f16575m1 ? this.f16583u1 : 0), getHeight());
        super.draw(canvas);
        canvas.restoreToCount(iSave);
        Canvas canvas2 = new Canvas();
        Rect rect = this.f16585w1;
        rect.top = 0;
        rect.bottom = getHeight();
        if (zM18323a2 && this.f16579q1 > 0) {
            Bitmap tempBitmapLow = getTempBitmapLow();
            tempBitmapLow.eraseColor(0);
            canvas2.setBitmap(tempBitmapLow);
            int iSave2 = canvas2.save();
            canvas2.clipRect(0, 0, this.f16579q1, getHeight());
            float f9 = -paddingLeft;
            canvas2.translate(f9, 0.0f);
            super.draw(canvas2);
            canvas2.restoreToCount(iSave2);
            this.f16576n1.setShader(this.f16578p1);
            canvas2.drawRect(0.0f, 0.0f, this.f16579q1, getHeight(), this.f16576n1);
            Rect rect2 = this.f16585w1;
            rect2.left = 0;
            rect2.right = this.f16579q1;
            canvas.translate(paddingLeft, 0.0f);
            Rect rect3 = this.f16585w1;
            canvas.drawBitmap(tempBitmapLow, rect3, rect3, (Paint) null);
            canvas.translate(f9, 0.0f);
        }
        if (!zM18322Z1 || this.f16583u1 <= 0) {
            return;
        }
        Bitmap tempBitmapHigh = getTempBitmapHigh();
        tempBitmapHigh.eraseColor(0);
        canvas2.setBitmap(tempBitmapHigh);
        int iSave3 = canvas2.save();
        canvas2.clipRect(0, 0, this.f16583u1, getHeight());
        canvas2.translate(-(width - this.f16583u1), 0.0f);
        super.draw(canvas2);
        canvas2.restoreToCount(iSave3);
        this.f16576n1.setShader(this.f16582t1);
        canvas2.drawRect(0.0f, 0.0f, this.f16583u1, getHeight(), this.f16576n1);
        Rect rect4 = this.f16585w1;
        rect4.left = 0;
        int i8 = this.f16583u1;
        rect4.right = i8;
        canvas.translate(width - i8, 0.0f);
        Rect rect5 = this.f16585w1;
        canvas.drawBitmap(tempBitmapHigh, rect5, rect5, (Paint) null);
        canvas.translate(-(width - this.f16583u1), 0.0f);
    }

    @SuppressLint({"GetterSetterNames"})
    public final boolean getFadingLeftEdge() {
        return this.f16574l1;
    }

    public final int getFadingLeftEdgeLength() {
        return this.f16579q1;
    }

    public final int getFadingLeftEdgeOffset() {
        return this.f16580r1;
    }

    @SuppressLint({"GetterSetterNames"})
    public final boolean getFadingRightEdge() {
        return this.f16575m1;
    }

    public final int getFadingRightEdgeLength() {
        return this.f16583u1;
    }

    public final int getFadingRightEdgeOffset() {
        return this.f16584v1;
    }

    public final void setFadingLeftEdge(boolean z8) {
        if (this.f16574l1 != z8) {
            this.f16574l1 = z8;
            if (!z8) {
                this.f16577o1 = null;
            }
            invalidate();
            m18324b2();
        }
    }

    public final void setFadingLeftEdgeLength(int i8) {
        if (this.f16579q1 != i8) {
            this.f16579q1 = i8;
            if (i8 != 0) {
                this.f16578p1 = new LinearGradient(0.0f, 0.0f, this.f16579q1, 0.0f, 0, -16777216, Shader.TileMode.CLAMP);
            } else {
                this.f16578p1 = null;
            }
            invalidate();
        }
    }

    public final void setFadingLeftEdgeOffset(int i8) {
        if (this.f16580r1 != i8) {
            this.f16580r1 = i8;
            invalidate();
        }
    }

    public final void setFadingRightEdge(boolean z8) {
        if (this.f16575m1 != z8) {
            this.f16575m1 = z8;
            if (!z8) {
                this.f16581s1 = null;
            }
            invalidate();
            m18324b2();
        }
    }

    public final void setFadingRightEdgeLength(int i8) {
        if (this.f16583u1 != i8) {
            this.f16583u1 = i8;
            if (i8 != 0) {
                this.f16582t1 = new LinearGradient(0.0f, 0.0f, this.f16583u1, 0.0f, -16777216, 0, Shader.TileMode.CLAMP);
            } else {
                this.f16582t1 = null;
            }
            invalidate();
        }
    }

    public final void setFadingRightEdgeOffset(int i8) {
        if (this.f16584v1 != i8) {
            this.f16584v1 = i8;
            invalidate();
        }
    }

    public void setNumRows(int i8) {
        this.f16894c1.m18189d4(i8);
        requestLayout();
    }

    void setRowHeight(TypedArray typedArray) {
        if (typedArray.peekValue(AbstractC3733g0.f16923m) != null) {
            setRowHeight(typedArray.getLayoutDimension(AbstractC3733g0.f16923m, 0));
        }
    }

    public HorizontalGridView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f16576n1 = new Paint();
        this.f16585w1 = new Rect();
        this.f16894c1.m18203h4(0);
        m18325Y1(context, attributeSet);
    }

    public void setRowHeight(int i8) {
        this.f16894c1.m18208j4(i8);
        requestLayout();
    }
}
