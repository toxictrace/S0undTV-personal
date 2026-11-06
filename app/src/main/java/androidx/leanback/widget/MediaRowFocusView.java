package androidx.leanback.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import p354m0.AbstractC6592c;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class MediaRowFocusView extends View {

    /* JADX INFO: renamed from: n */
    private final Paint f16622n;

    /* JADX INFO: renamed from: o */
    private final RectF f16623o;

    /* JADX INFO: renamed from: p */
    private int f16624p;

    public MediaRowFocusView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16623o = new RectF();
        this.f16622n = m18376a(context);
    }

    /* JADX INFO: renamed from: a */
    private Paint m18376a(Context context) {
        Paint paint = new Paint();
        paint.setColor(context.getResources().getColor(AbstractC6592c.f28995h));
        return paint;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        this.f16624p = height;
        int height2 = ((height * 2) - getHeight()) / 2;
        this.f16623o.set(0.0f, -height2, getWidth(), getHeight() + height2);
        RectF rectF = this.f16623o;
        int i8 = this.f16624p;
        canvas.drawRoundRect(rectF, i8, i8, this.f16622n);
    }
}
