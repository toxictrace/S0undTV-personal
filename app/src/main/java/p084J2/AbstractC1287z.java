package p084J2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import android.provider.Settings;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;
import p447w2.AbstractC7694e;
import p465y2.C7913u;
import p474z2.C7980d;

/* JADX INFO: renamed from: J2.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1287z {

    /* JADX INFO: renamed from: a */
    public static final Matrix f5120a = new Matrix();

    /* JADX INFO: renamed from: b */
    private static final ThreadLocal f5121b = new a();

    /* JADX INFO: renamed from: c */
    private static final ThreadLocal f5122c = new b();

    /* JADX INFO: renamed from: d */
    private static final ThreadLocal f5123d = new c();

    /* JADX INFO: renamed from: e */
    private static final ThreadLocal f5124e = new d();

    /* JADX INFO: renamed from: f */
    private static final float f5125f = (float) (Math.sqrt(2.0d) / 2.0d);

    /* JADX INFO: renamed from: J2.z$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PathMeasure initialValue() {
            return new PathMeasure();
        }
    }

    /* JADX INFO: renamed from: J2.z$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends ThreadLocal {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    }

    /* JADX INFO: renamed from: J2.z$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c extends ThreadLocal {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    }

    /* JADX INFO: renamed from: J2.z$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class d extends ThreadLocal {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public float[] initialValue() {
            return new float[4];
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m5534a(Path path, float f9, float f10, float f11) {
        if (AbstractC7694e.m35377h()) {
            AbstractC7694e.m35371b("applyTrimPathIfNeeded");
        }
        PathMeasure pathMeasure = (PathMeasure) f5121b.get();
        Path path2 = (Path) f5122c.get();
        Path path3 = (Path) f5123d.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f9 == 1.0f && f10 == 0.0f) {
            if (AbstractC7694e.m35377h()) {
                AbstractC7694e.m35372c("applyTrimPathIfNeeded");
                return;
            }
            return;
        }
        if (length < 1.0f || Math.abs((f10 - f9) - 1.0f) < 0.01d) {
            if (AbstractC7694e.m35377h()) {
                AbstractC7694e.m35372c("applyTrimPathIfNeeded");
                return;
            }
            return;
        }
        float f12 = f9 * length;
        float f13 = f10 * length;
        float f14 = f11 * length;
        float fMin = Math.min(f12, f13) + f14;
        float fMax = Math.max(f12, f13) + f14;
        if (fMin >= length && fMax >= length) {
            fMin = AbstractC1273l.m5496f(fMin, length);
            fMax = AbstractC1273l.m5496f(fMax, length);
        }
        if (fMin < 0.0f) {
            fMin = AbstractC1273l.m5496f(fMin, length);
        }
        if (fMax < 0.0f) {
            fMax = AbstractC1273l.m5496f(fMax, length);
        }
        if (fMin == fMax) {
            path.reset();
            if (AbstractC7694e.m35377h()) {
                AbstractC7694e.m35372c("applyTrimPathIfNeeded");
                return;
            }
            return;
        }
        if (fMin >= fMax) {
            fMin -= length;
        }
        path2.reset();
        pathMeasure.getSegment(fMin, fMax, path2, true);
        if (fMax > length) {
            path3.reset();
            pathMeasure.getSegment(0.0f, fMax % length, path3, true);
            path2.addPath(path3);
        } else if (fMin < 0.0f) {
            path3.reset();
            pathMeasure.getSegment(fMin + length, length, path3, true);
            path2.addPath(path3);
        }
        path.set(path2);
        if (AbstractC7694e.m35377h()) {
            AbstractC7694e.m35372c("applyTrimPathIfNeeded");
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m5535b(Path path, C7913u c7913u) {
        if (c7913u == null || c7913u.m37196m()) {
            return;
        }
        m5534a(path, ((C7980d) c7913u.m37194k()).m37455r() / 100.0f, ((C7980d) c7913u.m37192g()).m37455r() / 100.0f, ((C7980d) c7913u.m37193j()).m37455r() / 360.0f);
    }

    /* JADX INFO: renamed from: c */
    public static void m5536c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e9) {
                throw e9;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static Path m5537d(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
            return path;
        }
        float f9 = pointF.x + pointF3.x;
        float f10 = pointF.y + pointF3.y;
        float f11 = pointF2.x;
        float f12 = f11 + pointF4.x;
        float f13 = pointF2.y;
        path.cubicTo(f9, f10, f12, f13 + pointF4.y, f11, f13);
        return path;
    }

    /* JADX INFO: renamed from: e */
    public static float m5538e() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: f */
    public static float m5539f(Context context) {
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    /* JADX INFO: renamed from: g */
    public static float m5540g(Matrix matrix) {
        float[] fArr = (float[]) f5124e.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f9 = f5125f;
        fArr[2] = f9;
        fArr[3] = f9;
        matrix.mapPoints(fArr);
        return (float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m5541h(Matrix matrix) {
        float[] fArr = (float[]) f5124e.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 37394.73f;
        fArr[3] = 39575.234f;
        matrix.mapPoints(fArr);
        return fArr[0] == fArr[2] || fArr[1] == fArr[3];
    }

    /* JADX INFO: renamed from: i */
    public static int m5542i(float f9, float f10, float f11, float f12) {
        int i8 = f9 != 0.0f ? (int) (527 * f9) : 17;
        if (f10 != 0.0f) {
            i8 = (int) (i8 * 31 * f10);
        }
        if (f11 != 0.0f) {
            i8 = (int) (i8 * 31 * f11);
        }
        return f12 != 0.0f ? (int) (i8 * 31 * f12) : i8;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m5543j(int i8, int i9, int i10, int i11, int i12, int i13) {
        if (i8 < i11) {
            return false;
        }
        if (i8 > i11) {
            return true;
        }
        if (i9 < i12) {
            return false;
        }
        return i9 > i12 || i10 >= i13;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m5544k(Throwable th) {
        return (th instanceof SocketException) || (th instanceof ClosedChannelException) || (th instanceof InterruptedIOException) || (th instanceof ProtocolException) || (th instanceof SSLException) || (th instanceof UnknownHostException) || (th instanceof UnknownServiceException);
    }

    /* JADX INFO: renamed from: l */
    public static int m5545l(int i8, int i9) {
        return (int) ((((i8 / 255.0f) * i9) / 255.0f) * 255.0f);
    }

    /* JADX INFO: renamed from: m */
    public static Bitmap m5546m(Bitmap bitmap, int i8, int i9) {
        if (bitmap.getWidth() == i8 && bitmap.getHeight() == i9) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i8, i9, true);
        bitmap.recycle();
        return bitmapCreateScaledBitmap;
    }

    /* JADX INFO: renamed from: n */
    public static void m5547n(Canvas canvas, RectF rectF, Paint paint) {
        m5548o(canvas, rectF, paint, 31);
    }

    /* JADX INFO: renamed from: o */
    public static void m5548o(Canvas canvas, RectF rectF, Paint paint, int i8) {
        if (AbstractC7694e.m35377h()) {
            AbstractC7694e.m35371b("Utils#saveLayer");
        }
        canvas.saveLayer(rectF, paint);
        if (AbstractC7694e.m35377h()) {
            AbstractC7694e.m35372c("Utils#saveLayer");
        }
    }
}
