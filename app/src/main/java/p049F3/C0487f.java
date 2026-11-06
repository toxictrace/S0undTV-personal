package p049F3;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import org.joda.time.DateTimeConstants;
import p305g7.AbstractC6232n;
import p315h7.AbstractC6281a;
import p466y3.C7916c;
import p466y3.InterfaceC7920g;

/* JADX INFO: renamed from: F3.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0487f {

    /* JADX INFO: renamed from: b */
    private static DisplayMetrics f2094b;

    /* JADX INFO: renamed from: a */
    public static final C0487f f2093a = new C0487f();

    /* JADX INFO: renamed from: c */
    private static int f2095c = 50;

    /* JADX INFO: renamed from: d */
    private static int f2096d = 8000;

    /* JADX INFO: renamed from: e */
    private static final Rect f2097e = new Rect();

    /* JADX INFO: renamed from: f */
    private static final Paint.FontMetrics f2098f = new Paint.FontMetrics();

    /* JADX INFO: renamed from: g */
    private static final Rect f2099g = new Rect();

    /* JADX INFO: renamed from: h */
    private static final int[] f2100h = {1, 10, 100, DateTimeConstants.MILLIS_PER_SECOND, 10000, 100000, 1000000, 10000000, 100000000, 1000000000};

    /* JADX INFO: renamed from: i */
    private static final InterfaceC7920g f2101i = new C7916c(1);

    /* JADX INFO: renamed from: j */
    private static final Rect f2102j = new Rect();

    /* JADX INFO: renamed from: k */
    private static final Rect f2103k = new Rect();

    /* JADX INFO: renamed from: l */
    private static final Paint.FontMetrics f2104l = new Paint.FontMetrics();

    private C0487f() {
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ float m2372l(C0487f c0487f, Paint paint, Paint.FontMetrics fontMetrics, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            fontMetrics = f2098f;
        }
        return c0487f.m2384k(paint, fontMetrics);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ float m2373n(C0487f c0487f, Paint paint, Paint.FontMetrics fontMetrics, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            fontMetrics = f2098f;
        }
        return c0487f.m2385m(paint, fontMetrics);
    }

    /* JADX INFO: renamed from: a */
    public final int m2374a(Paint paint, String str) {
        AbstractC6232n.m31003e(paint, "paint");
        AbstractC6232n.m31003e(str, "demoText");
        Rect rect = f2097e;
        rect.set(0, 0, 0, 0);
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.height();
    }

    /* JADX INFO: renamed from: b */
    public final C0482a m2375b(Paint paint, String str) {
        AbstractC6232n.m31003e(paint, "paint");
        AbstractC6232n.m31003e(str, "demoText");
        C0482a c0482aM2340a = C0482a.f2064r.m2340a(0.0f, 0.0f);
        m2376c(paint, str, c0482aM2340a);
        return c0482aM2340a;
    }

    /* JADX INFO: renamed from: c */
    public final void m2376c(Paint paint, String str, C0482a c0482a) {
        AbstractC6232n.m31003e(paint, "paint");
        AbstractC6232n.m31003e(str, "demoText");
        AbstractC6232n.m31003e(c0482a, "outputFSize");
        Rect rect = f2099g;
        rect.set(0, 0, 0, 0);
        paint.getTextBounds(str, 0, str.length(), rect);
        c0482a.f2066p = rect.width();
        c0482a.f2067q = rect.height();
    }

    /* JADX INFO: renamed from: d */
    public final int m2377d(Paint paint, String str) {
        AbstractC6232n.m31003e(paint, "paint");
        AbstractC6232n.m31003e(str, "demoText");
        return (int) paint.measureText(str);
    }

    /* JADX INFO: renamed from: e */
    public final float m2378e(float f9) {
        DisplayMetrics displayMetrics = f2094b;
        if (displayMetrics != null) {
            return f9 * displayMetrics.density;
        }
        Log.e("MPChartLib-Utils", "Utils NOT INITIALIZED. You need to call Utils.init(...) at least once before calling Utils.convertDpToPixel(...). Otherwise conversion does not take place.");
        return f9;
    }

    /* JADX INFO: renamed from: f */
    public final float m2379f(float f9) {
        DisplayMetrics displayMetrics = f2094b;
        if (displayMetrics != null) {
            return f9 / displayMetrics.density;
        }
        Log.e("MPChartLib-Utils", "Utils NOT INITIALIZED. You need to call Utils.init(...) at least once before calling Utils.convertPixelsToDp(...). Otherwise conversion does not take place.");
        return f9;
    }

    /* JADX INFO: renamed from: g */
    public final void m2380g(Canvas canvas, Drawable drawable, int i8, int i9, int i10, int i11) {
        AbstractC6232n.m31003e(canvas, "canvas");
        AbstractC6232n.m31003e(drawable, "drawable");
        C0484c c0484cM2346a = C0484c.f2072r.m2346a();
        c0484cM2346a.f2074p = i8 - (i10 / 2);
        c0484cM2346a.f2075q = i9 - (i11 / 2);
        Rect rect = f2102j;
        drawable.copyBounds(rect);
        int i12 = rect.left;
        int i13 = rect.top;
        drawable.setBounds(i12, i13, i10 + i12, i11 + i13);
        int iSave = canvas.save();
        canvas.translate(c0484cM2346a.f2074p, c0484cM2346a.f2075q);
        drawable.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    /* JADX INFO: renamed from: h */
    public final void m2381h(Canvas canvas, String str, float f9, float f10, Paint paint, C0484c c0484c, float f11) {
        AbstractC6232n.m31003e(canvas, "c");
        AbstractC6232n.m31003e(str, "text");
        AbstractC6232n.m31003e(paint, "paint");
        AbstractC6232n.m31003e(c0484c, "anchor");
        Paint.FontMetrics fontMetrics = f2104l;
        float fontMetrics2 = paint.getFontMetrics(fontMetrics);
        int length = str.length();
        Rect rect = f2103k;
        paint.getTextBounds(str, 0, length, rect);
        float fWidth = 0.0f - rect.left;
        float f12 = (-fontMetrics.ascent) + 0.0f;
        Paint.Align textAlign = paint.getTextAlign();
        paint.setTextAlign(Paint.Align.LEFT);
        if (f11 == 0.0f) {
            if (c0484c.f2074p != 0.0f || c0484c.f2075q != 0.0f) {
                fWidth -= rect.width() * c0484c.f2074p;
                f12 -= fontMetrics2 * c0484c.f2075q;
            }
            canvas.drawText(str, fWidth + f9, f12 + f10, paint);
        } else {
            float fWidth2 = fWidth - (rect.width() * 0.5f);
            float f13 = f12 - (fontMetrics2 * 0.5f);
            if (c0484c.f2074p != 0.5f || c0484c.f2075q != 0.5f) {
                C0482a c0482aM2388q = m2388q(rect.width(), fontMetrics2, f11);
                f9 -= c0482aM2388q.f2066p * (c0484c.f2074p - 0.5f);
                f10 -= c0482aM2388q.f2067q * (c0484c.f2075q - 0.5f);
                C0482a.f2064r.m2341b(c0482aM2388q);
            }
            canvas.save();
            canvas.translate(f9, f10);
            canvas.rotate(f11);
            canvas.drawText(str, fWidth2, f13, paint);
            canvas.restore();
        }
        paint.setTextAlign(textAlign);
    }

    /* JADX INFO: renamed from: i */
    public final int m2382i(float f9) {
        if (f9 == 0.0f) {
            return 0;
        }
        float fM2393v = m2393v(f9);
        if (fM2393v == 0.0f || Float.isInfinite(fM2393v)) {
            return 0;
        }
        return ((int) Math.ceil(-((float) Math.log10(fM2393v)))) + 2;
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceC7920g m2383j() {
        return f2101i;
    }

    /* JADX INFO: renamed from: k */
    public final float m2384k(Paint paint, Paint.FontMetrics fontMetrics) {
        AbstractC6232n.m31003e(paint, "paint");
        AbstractC6232n.m31003e(fontMetrics, "fontMetrics");
        paint.getFontMetrics(fontMetrics);
        return fontMetrics.descent - fontMetrics.ascent;
    }

    /* JADX INFO: renamed from: m */
    public final float m2385m(Paint paint, Paint.FontMetrics fontMetrics) {
        AbstractC6232n.m31003e(paint, "paint");
        AbstractC6232n.m31003e(fontMetrics, "fontMetrics");
        paint.getFontMetrics(fontMetrics);
        return (fontMetrics.ascent - fontMetrics.top) + fontMetrics.bottom;
    }

    /* JADX INFO: renamed from: o */
    public final int m2386o() {
        return f2096d;
    }

    /* JADX INFO: renamed from: p */
    public final int m2387p() {
        return f2095c;
    }

    /* JADX INFO: renamed from: q */
    public final C0482a m2388q(float f9, float f10, float f11) {
        return m2389r(f9, f10, f11 * 0.017453292f);
    }

    /* JADX INFO: renamed from: r */
    public final C0482a m2389r(float f9, float f10, float f11) {
        double d9 = f11;
        return C0482a.f2064r.m2340a(Math.abs(((float) Math.cos(d9)) * f9) + Math.abs(((float) Math.sin(d9)) * f10), Math.abs(f9 * ((float) Math.sin(d9))) + Math.abs(f10 * ((float) Math.cos(d9))));
    }

    /* JADX INFO: renamed from: s */
    public final void m2390s(Context context) {
        AbstractC6232n.m31003e(context, "context");
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        f2095c = viewConfiguration.getScaledMinimumFlingVelocity();
        f2096d = viewConfiguration.getScaledMaximumFlingVelocity();
        f2094b = context.getResources().getDisplayMetrics();
    }

    /* JADX INFO: renamed from: t */
    public final double m2391t(double d9) {
        if (d9 == Double.POSITIVE_INFINITY) {
            return d9;
        }
        double d10 = d9 + 0.0d;
        return Double.longBitsToDouble(Double.doubleToRawLongBits(d10) + (d10 >= 0.0d ? 1L : -1L));
    }

    /* JADX INFO: renamed from: u */
    public final void m2392u(View view) {
        AbstractC6232n.m31003e(view, "view");
        view.postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: v */
    public final float m2393v(double d9) {
        if (Double.isInfinite(d9) || Double.isNaN(d9) || d9 == 0.0d) {
            return 0.0f;
        }
        float fPow = (float) Math.pow(10.0d, 1 - ((int) Math.ceil((float) Math.log10(d9 < 0.0d ? -d9 : d9))));
        return AbstractC6281a.m31208c(d9 * ((double) fPow)) / fPow;
    }

    /* JADX INFO: renamed from: w */
    public final void m2394w(MotionEvent motionEvent, VelocityTracker velocityTracker) {
        AbstractC6232n.m31003e(motionEvent, "ev");
        AbstractC6232n.m31003e(velocityTracker, "tracker");
        velocityTracker.computeCurrentVelocity(DateTimeConstants.MILLIS_PER_SECOND, f2096d);
        int actionIndex = motionEvent.getActionIndex();
        int pointerId = motionEvent.getPointerId(actionIndex);
        float xVelocity = velocityTracker.getXVelocity(pointerId);
        float yVelocity = velocityTracker.getYVelocity(pointerId);
        int pointerCount = motionEvent.getPointerCount();
        for (int i8 = 0; i8 < pointerCount; i8++) {
            if (i8 != actionIndex) {
                int pointerId2 = motionEvent.getPointerId(i8);
                if ((velocityTracker.getXVelocity(pointerId2) * xVelocity) + (velocityTracker.getYVelocity(pointerId2) * yVelocity) < 0.0f) {
                    velocityTracker.clear();
                    return;
                }
            }
        }
    }
}
