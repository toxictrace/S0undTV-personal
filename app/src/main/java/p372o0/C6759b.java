package p372o0;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Paint;
import p354m0.AbstractC6592c;
import p354m0.AbstractC6595f;
import p354m0.AbstractC6602m;

/* JADX INFO: renamed from: o0.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6759b {

    /* JADX INFO: renamed from: a */
    private final float f29587a;

    /* JADX INFO: renamed from: b */
    private final float f29588b;

    /* JADX INFO: renamed from: c */
    private final Paint f29589c;

    /* JADX INFO: renamed from: d */
    private int f29590d;

    /* JADX INFO: renamed from: e */
    private float f29591e;

    private C6759b(int i8, float f9, float f10) {
        f9 = f9 > 1.0f ? 1.0f : f9;
        f9 = f9 < 0.0f ? 0.0f : f9;
        f10 = f10 > 1.0f ? 1.0f : f10;
        float f11 = f10 >= 0.0f ? f10 : 0.0f;
        Paint paint = new Paint();
        this.f29589c = paint;
        paint.setColor(Color.rgb(Color.red(i8), Color.green(i8), Color.blue(i8)));
        this.f29587a = f9;
        this.f29588b = f11;
        m32410c(1.0f);
    }

    /* JADX INFO: renamed from: a */
    public static C6759b m32408a(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(AbstractC6602m.f29249d);
        int color = typedArrayObtainStyledAttributes.getColor(AbstractC6602m.f29258j, context.getResources().getColor(AbstractC6592c.f29004q));
        float fraction = typedArrayObtainStyledAttributes.getFraction(AbstractC6602m.f29256h, 1, 1, context.getResources().getFraction(AbstractC6595f.f29070i, 1, 0));
        float fraction2 = typedArrayObtainStyledAttributes.getFraction(AbstractC6602m.f29257i, 1, 1, context.getResources().getFraction(AbstractC6595f.f29071j, 1, 1));
        typedArrayObtainStyledAttributes.recycle();
        return new C6759b(color, fraction, fraction2);
    }

    /* JADX INFO: renamed from: b */
    public Paint m32409b() {
        return this.f29589c;
    }

    /* JADX INFO: renamed from: c */
    public void m32410c(float f9) {
        float f10 = this.f29588b;
        float f11 = f10 + (f9 * (this.f29587a - f10));
        this.f29591e = f11;
        int i8 = (int) (f11 * 255.0f);
        this.f29590d = i8;
        this.f29589c.setAlpha(i8);
    }
}
