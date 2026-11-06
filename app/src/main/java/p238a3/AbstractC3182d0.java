package p238a3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p183U2.InterfaceC2531d;
import p366n3.AbstractC6726l;

/* JADX INFO: renamed from: a3.d0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3182d0 {

    /* JADX INFO: renamed from: a */
    private static final Paint f13009a = new Paint(6);

    /* JADX INFO: renamed from: b */
    private static final Paint f13010b = new Paint(7);

    /* JADX INFO: renamed from: c */
    private static final Paint f13011c;

    /* JADX INFO: renamed from: d */
    private static final Set f13012d;

    /* JADX INFO: renamed from: e */
    private static final Lock f13013e;

    /* JADX INFO: renamed from: a3.d0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a implements Lock {
        a() {
        }

        @Override // java.util.concurrent.locks.Lock
        public Condition newCondition() {
            throw new UnsupportedOperationException("Should not be called");
        }

        @Override // java.util.concurrent.locks.Lock
        public boolean tryLock() {
            return true;
        }

        @Override // java.util.concurrent.locks.Lock
        public boolean tryLock(long j8, TimeUnit timeUnit) {
            return true;
        }

        @Override // java.util.concurrent.locks.Lock
        public void lock() {
        }

        @Override // java.util.concurrent.locks.Lock
        public void lockInterruptibly() {
        }

        @Override // java.util.concurrent.locks.Lock
        public void unlock() {
        }
    }

    static {
        HashSet hashSet = new HashSet(Arrays.asList("XT1085", "XT1092", "XT1093", "XT1094", "XT1095", "XT1096", "XT1097", "XT1098", "XT1031", "XT1028", "XT937C", "XT1032", "XT1008", "XT1033", "XT1035", "XT1034", "XT939G", "XT1039", "XT1040", "XT1042", "XT1045", "XT1063", "XT1064", "XT1068", "XT1069", "XT1072", "XT1077", "XT1078", "XT1079"));
        f13012d = hashSet;
        f13013e = hashSet.contains(Build.MODEL) ? new ReentrantLock() : new a();
        Paint paint = new Paint(7);
        f13011c = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    /* JADX INFO: renamed from: a */
    private static void m14367a(Bitmap bitmap, Bitmap bitmap2, Matrix matrix) {
        f13013e.lock();
        try {
            Canvas canvas = new Canvas(bitmap2);
            canvas.drawBitmap(bitmap, matrix, f13009a);
            m14371e(canvas);
        } finally {
            f13013e.unlock();
        }
    }

    /* JADX INFO: renamed from: b */
    public static Bitmap m14368b(InterfaceC2531d interfaceC2531d, Bitmap bitmap, int i8, int i9) {
        float width;
        float height;
        if (bitmap.getWidth() == i8 && bitmap.getHeight() == i9) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float width2 = 0.0f;
        if (bitmap.getWidth() * i9 > bitmap.getHeight() * i8) {
            width = i9 / bitmap.getHeight();
            width2 = (i8 - (bitmap.getWidth() * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = i8 / bitmap.getWidth();
            height = (i9 - (bitmap.getHeight() * width)) * 0.5f;
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (width2 + 0.5f), (int) (height + 0.5f));
        Bitmap bitmapMo12063e = interfaceC2531d.mo12063e(i8, i9, m14377k(bitmap));
        m14381o(bitmap, bitmapMo12063e);
        m14367a(bitmap, bitmapMo12063e, matrix);
        if (bitmapMo12063e != null && !bitmapMo12063e.equals(bitmap) && ((bitmapMo12063e.getWidth() != bitmap.getWidth() || bitmapMo12063e.getHeight() != bitmap.getHeight()) && Log.isLoggable("GlideMemoryTracking", 3))) {
            AbstractC6726l.m32325v("GlideMemoryTracking", "TransformationUtils [centerCrop]", null, bitmapMo12063e, bitmap.getWidth(), bitmap.getHeight());
        }
        return bitmapMo12063e;
    }

    /* JADX INFO: renamed from: c */
    public static Bitmap m14369c(InterfaceC2531d interfaceC2531d, Bitmap bitmap, int i8, int i9) {
        if (bitmap.getWidth() > i8 || bitmap.getHeight() > i9) {
            if (Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "requested target size too big for input, fit centering instead");
            }
            return m14372f(interfaceC2531d, bitmap, i8, i9);
        }
        if (Log.isLoggable("TransformationUtils", 2)) {
            Log.v("TransformationUtils", "requested target size larger or equal to input, returning input");
        }
        return bitmap;
    }

    /* JADX INFO: renamed from: d */
    public static Bitmap m14370d(InterfaceC2531d interfaceC2531d, Bitmap bitmap, int i8, int i9) {
        int iMin = Math.min(i8, i9);
        float f9 = iMin;
        float f10 = f9 / 2.0f;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float fMax = Math.max(f9 / width, f9 / height);
        float f11 = width * fMax;
        float f12 = fMax * height;
        float f13 = (f9 - f11) / 2.0f;
        float f14 = (f9 - f12) / 2.0f;
        RectF rectF = new RectF(f13, f14, f11 + f13, f12 + f14);
        Bitmap bitmapM14373g = m14373g(interfaceC2531d, bitmap);
        Bitmap bitmapMo12063e = interfaceC2531d.mo12063e(iMin, iMin, m14374h(bitmap));
        bitmapMo12063e.setHasAlpha(true);
        Lock lock = f13013e;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapMo12063e);
            canvas.drawCircle(f10, f10, f10, f13010b);
            canvas.drawBitmap(bitmapM14373g, (Rect) null, rectF, f13011c);
            m14371e(canvas);
            lock.unlock();
            if (!bitmapM14373g.equals(bitmap)) {
                interfaceC2531d.mo12062d(bitmapM14373g);
            }
            return bitmapMo12063e;
        } catch (Throwable th) {
            f13013e.unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m14371e(Canvas canvas) {
        canvas.setBitmap(null);
    }

    /* JADX INFO: renamed from: f */
    public static Bitmap m14372f(InterfaceC2531d interfaceC2531d, Bitmap bitmap, int i8, int i9) {
        if (bitmap.getWidth() != i8 || bitmap.getHeight() != i9) {
            float fMin = Math.min(i8 / bitmap.getWidth(), i9 / bitmap.getHeight());
            int iRound = Math.round(bitmap.getWidth() * fMin);
            int iRound2 = Math.round(bitmap.getHeight() * fMin);
            if (bitmap.getWidth() != iRound || bitmap.getHeight() != iRound2) {
                Bitmap bitmapMo12063e = interfaceC2531d.mo12063e((int) (bitmap.getWidth() * fMin), (int) (bitmap.getHeight() * fMin), m14377k(bitmap));
                m14381o(bitmap, bitmapMo12063e);
                if (Log.isLoggable("TransformationUtils", 2)) {
                    Log.v("TransformationUtils", "request: " + i8 + "x" + i9);
                    Log.v("TransformationUtils", "toFit:   " + bitmap.getWidth() + "x" + bitmap.getHeight());
                    Log.v("TransformationUtils", "toReuse: " + bitmapMo12063e.getWidth() + "x" + bitmapMo12063e.getHeight());
                    StringBuilder sb = new StringBuilder();
                    sb.append("minPct:   ");
                    sb.append(fMin);
                    Log.v("TransformationUtils", sb.toString());
                }
                Matrix matrix = new Matrix();
                matrix.setScale(fMin, fMin);
                m14367a(bitmap, bitmapMo12063e, matrix);
                if (bitmapMo12063e != null && !bitmapMo12063e.equals(bitmap) && ((bitmapMo12063e.getWidth() != bitmap.getWidth() || bitmapMo12063e.getHeight() != bitmap.getHeight()) && Log.isLoggable("GlideMemoryTracking", 3))) {
                    AbstractC6726l.m32325v("GlideMemoryTracking", "TransformationUtils [fitCenter]", null, bitmapMo12063e, bitmap.getWidth(), bitmap.getHeight());
                }
                return bitmapMo12063e;
            }
            if (Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "adjusted target size matches input, returning input");
            }
        } else if (Log.isLoggable("TransformationUtils", 2)) {
            Log.v("TransformationUtils", "requested target size matches input, returning input");
            return bitmap;
        }
        return bitmap;
    }

    /* JADX INFO: renamed from: g */
    private static Bitmap m14373g(InterfaceC2531d interfaceC2531d, Bitmap bitmap) {
        Bitmap.Config configM14374h = m14374h(bitmap);
        if (configM14374h.equals(bitmap.getConfig())) {
            return bitmap;
        }
        Bitmap bitmapMo12063e = interfaceC2531d.mo12063e(bitmap.getWidth(), bitmap.getHeight(), configM14374h);
        new Canvas(bitmapMo12063e).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return bitmapMo12063e;
    }

    /* JADX INFO: renamed from: h */
    private static Bitmap.Config m14374h(Bitmap bitmap) {
        return (Build.VERSION.SDK_INT < 26 || !Bitmap.Config.RGBA_F16.equals(bitmap.getConfig())) ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGBA_F16;
    }

    /* JADX INFO: renamed from: i */
    public static Lock m14375i() {
        return f13013e;
    }

    /* JADX INFO: renamed from: j */
    public static int m14376j(int i8) {
        switch (i8) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 6:
                return 90;
            case 7:
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: k */
    private static Bitmap.Config m14377k(Bitmap bitmap) {
        return bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888;
    }

    /* JADX INFO: renamed from: l */
    static void m14378l(int i8, Matrix matrix) {
        switch (i8) {
            case 2:
                matrix.setScale(-1.0f, 1.0f);
                break;
            case 3:
                matrix.setRotate(180.0f);
                break;
            case 4:
                matrix.setRotate(180.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 5:
                matrix.setRotate(90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 6:
                matrix.setRotate(90.0f);
                break;
            case 7:
                matrix.setRotate(-90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 8:
                matrix.setRotate(-90.0f);
                break;
        }
    }

    /* JADX INFO: renamed from: m */
    public static boolean m14379m(int i8) {
        switch (i8) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: n */
    public static Bitmap m14380n(InterfaceC2531d interfaceC2531d, Bitmap bitmap, int i8) {
        if (!m14379m(i8)) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        m14378l(i8, matrix);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    /* JADX INFO: renamed from: o */
    public static void m14381o(Bitmap bitmap, Bitmap bitmap2) {
        bitmap2.setHasAlpha(bitmap.hasAlpha());
    }
}
