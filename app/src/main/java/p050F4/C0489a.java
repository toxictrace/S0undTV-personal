package p050F4;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import p054G.AbstractC0577c;

/* JADX INFO: renamed from: F4.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0489a {

    /* JADX INFO: renamed from: i */
    private static final int[] f2122i = new int[3];

    /* JADX INFO: renamed from: j */
    private static final float[] f2123j = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k */
    private static final int[] f2124k = new int[4];

    /* JADX INFO: renamed from: l */
    private static final float[] f2125l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a */
    private final Paint f2126a;

    /* JADX INFO: renamed from: b */
    private final Paint f2127b;

    /* JADX INFO: renamed from: c */
    private final Paint f2128c;

    /* JADX INFO: renamed from: d */
    private int f2129d;

    /* JADX INFO: renamed from: e */
    private int f2130e;

    /* JADX INFO: renamed from: f */
    private int f2131f;

    /* JADX INFO: renamed from: g */
    private final Path f2132g;

    /* JADX INFO: renamed from: h */
    private final Paint f2133h;

    public C0489a() {
        this(-16777216);
    }

    /* JADX INFO: renamed from: a */
    public void m2443a(Canvas canvas, Matrix matrix, RectF rectF, int i8, float f9, float f10) {
        float f11;
        boolean z8 = f10 < 0.0f;
        Path path = this.f2132g;
        if (z8) {
            int[] iArr = f2124k;
            iArr[0] = 0;
            iArr[1] = this.f2131f;
            iArr[2] = this.f2130e;
            iArr[3] = this.f2129d;
            f11 = f9;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            f11 = f9;
            path.arcTo(rectF, f11, f10);
            path.close();
            float f12 = -i8;
            rectF.inset(f12, f12);
            int[] iArr2 = f2124k;
            iArr2[0] = 0;
            iArr2[1] = this.f2129d;
            iArr2[2] = this.f2130e;
            iArr2[3] = this.f2131f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f13 = 1.0f - (i8 / fWidth);
        float[] fArr = f2125l;
        fArr[1] = f13;
        fArr[2] = ((1.0f - f13) / 2.0f) + f13;
        this.f2127b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, f2124k, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z8) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.f2133h);
        }
        canvas.drawArc(rectF, f11, f10, true, this.f2127b);
        canvas.restore();
    }

    /* JADX INFO: renamed from: b */
    public void m2444b(Canvas canvas, Matrix matrix, RectF rectF, int i8) {
        rectF.bottom += i8;
        rectF.offset(0.0f, -i8);
        int[] iArr = f2122i;
        iArr[0] = this.f2131f;
        iArr[1] = this.f2130e;
        iArr[2] = this.f2129d;
        Paint paint = this.f2128c;
        float f9 = rectF.left;
        paint.setShader(new LinearGradient(f9, rectF.top, f9, rectF.bottom, iArr, f2123j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f2128c);
        canvas.restore();
    }

    /* JADX INFO: renamed from: c */
    public Paint m2445c() {
        return this.f2126a;
    }

    /* JADX INFO: renamed from: d */
    public void m2446d(int i8) {
        this.f2129d = AbstractC0577c.m2717p(i8, 68);
        this.f2130e = AbstractC0577c.m2717p(i8, 20);
        this.f2131f = AbstractC0577c.m2717p(i8, 0);
        this.f2126a.setColor(this.f2129d);
    }

    public C0489a(int i8) {
        this.f2132g = new Path();
        Paint paint = new Paint();
        this.f2133h = paint;
        this.f2126a = new Paint();
        m2446d(i8);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f2127b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f2128c = new Paint(paint2);
    }
}
