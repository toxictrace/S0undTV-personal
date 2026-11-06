package p238a3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Gainmap;
import android.graphics.Paint;
import android.os.Build;
import android.util.Log;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p366n3.AbstractC6715a;
import p366n3.AbstractC6720f;
import p366n3.AbstractC6725k;

/* JADX INFO: renamed from: a3.T */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3168T {

    /* JADX INFO: renamed from: a3.T$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private static final ColorMatrixColorFilter f12962a = new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 255.0f});

        /* JADX INFO: renamed from: a */
        public static Gainmap m14328a(Gainmap gainmap) {
            Bitmap gainmapContents = gainmap.getGainmapContents();
            if (gainmapContents.getConfig() != Bitmap.Config.ALPHA_8) {
                return gainmap;
            }
            Gainmap gainmapM14304a = AbstractC3153D.m14304a(m14329b(gainmapContents));
            float[] ratioMin = gainmap.getRatioMin();
            gainmapM14304a.setRatioMin(ratioMin[0], ratioMin[1], ratioMin[2]);
            float[] ratioMax = gainmap.getRatioMax();
            gainmapM14304a.setRatioMax(ratioMax[0], ratioMax[1], ratioMax[2]);
            float[] gamma = gainmap.getGamma();
            gainmapM14304a.setGamma(gamma[0], gamma[1], gamma[2]);
            float[] epsilonSdr = gainmap.getEpsilonSdr();
            gainmapM14304a.setEpsilonSdr(epsilonSdr[0], epsilonSdr[1], epsilonSdr[2]);
            float[] epsilonHdr = gainmap.getEpsilonHdr();
            gainmapM14304a.setEpsilonHdr(epsilonHdr[0], epsilonHdr[1], epsilonHdr[2]);
            gainmapM14304a.setDisplayRatioForFullHdr(gainmap.getDisplayRatioForFullHdr());
            gainmapM14304a.setMinDisplayRatioForHdrTransition(gainmap.getMinDisplayRatioForHdrTransition());
            return gainmapM14304a;
        }

        /* JADX INFO: renamed from: b */
        private static Bitmap m14329b(Bitmap bitmap) {
            AbstractC6725k.m32298a(bitmap.getConfig() == Bitmap.Config.ALPHA_8);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Paint paint = new Paint();
            paint.setColorFilter(f12962a);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
            canvas.setBitmap(null);
            return bitmapCreateBitmap;
        }
    }

    /* JADX INFO: renamed from: a3.T$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private static final AbstractC6720f.b f12963a = AbstractC6720f.m32284a(new AbstractC6720f.b() { // from class: a3.U
            @Override // p366n3.AbstractC6720f.b
            public final Object get() {
                return Boolean.valueOf(AbstractC3168T.b.m14332c());
            }
        });

        /* JADX INFO: renamed from: c */
        private static boolean m14332c() {
            if (Build.VERSION.SDK_INT != 34) {
                return false;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ALPHA_8);
            Bitmap bitmapCopy = bitmapCreateBitmap.copy(Bitmap.Config.HARDWARE, false);
            bitmapCreateBitmap.recycle();
            boolean z8 = bitmapCopy == null;
            if (Log.isLoggable("GainmapWorkaroundCalc", 2)) {
                Log.v("GainmapWorkaroundCalc", "calculateNeedsGainmapDecodeWorkaround=" + z8);
            }
            if (bitmapCopy != null) {
                bitmapCopy.recycle();
            }
            return z8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static boolean m14333d(BitmapFactory.Options options) {
            if (Build.VERSION.SDK_INT == 34 && options.inPreferredConfig == Bitmap.Config.HARDWARE) {
                return ((Boolean) f12963a.get()).booleanValue();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m14319a(byte[] bArr, int i8, int i9, BitmapFactory.Options options, InterfaceC3171W interfaceC3171W) {
        return (Build.VERSION.SDK_INT == 34 && b.m14333d(options) && m14323e(interfaceC3171W)) ? m14326h(bArr, i8, i9, options) : BitmapFactory.decodeByteArray(bArr, i8, i9, options);
    }

    /* JADX INFO: renamed from: b */
    public static Bitmap m14320b(ByteBuffer byteBuffer, BitmapFactory.Options options, InterfaceC3171W interfaceC3171W) {
        AbstractC6715a.m32269f(byteBuffer);
        if (byteBuffer.hasArray() && !byteBuffer.isReadOnly()) {
            return m14319a(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), options, interfaceC3171W);
        }
        byte[] bArrM32270g = AbstractC6715a.m32270g(byteBuffer);
        return m14319a(bArrM32270g, 0, bArrM32270g.length, options, interfaceC3171W);
    }

    /* JADX INFO: renamed from: c */
    public static Bitmap m14321c(FileDescriptor fileDescriptor, BitmapFactory.Options options, InterfaceC3171W interfaceC3171W) {
        return (Build.VERSION.SDK_INT == 34 && b.m14333d(options) && m14323e(interfaceC3171W)) ? m14324f(fileDescriptor, options) : BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
    }

    /* JADX INFO: renamed from: d */
    public static Bitmap m14322d(InputStream inputStream, BitmapFactory.Options options, InterfaceC3171W interfaceC3171W) {
        return (Build.VERSION.SDK_INT == 34 && b.m14333d(options) && m14323e(interfaceC3171W)) ? m14325g(inputStream, options) : BitmapFactory.decodeStream(inputStream, null, options);
    }

    /* JADX INFO: renamed from: e */
    private static boolean m14323e(InterfaceC3171W interfaceC3171W) {
        try {
            boolean zMo14344c = interfaceC3171W.mo14344c();
            if (!Log.isLoggable("GlideBitmapFactory", 2)) {
                return zMo14344c;
            }
            Log.v("GlideBitmapFactory", "isLikelyToContainGainmap=" + zMo14344c);
            return zMo14344c;
        } catch (IOException e9) {
            if (!Log.isLoggable("GlideBitmapFactory", 2)) {
                return false;
            }
            Log.v("GlideBitmapFactory", "isLikelyToContainGainmap failed", e9);
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    private static Bitmap m14324f(FileDescriptor fileDescriptor, BitmapFactory.Options options) throws Throwable {
        Throwable th;
        Bitmap bitmapDecodeFileDescriptor;
        AbstractC6725k.m32298a(options.inPreferredConfig == Bitmap.Config.HARDWARE);
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        Bitmap bitmapM14327i = null;
        try {
            bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
            if (bitmapDecodeFileDescriptor == null) {
                if (bitmapDecodeFileDescriptor != null) {
                }
                options.inPreferredConfig = Bitmap.Config.HARDWARE;
                return bitmapM14327i;
            }
            try {
                bitmapM14327i = m14327i(bitmapDecodeFileDescriptor);
            } catch (Throwable th2) {
                th = th2;
                if (bitmapDecodeFileDescriptor != null) {
                    bitmapDecodeFileDescriptor.recycle();
                }
                options.inPreferredConfig = Bitmap.Config.HARDWARE;
                throw th;
            }
            bitmapDecodeFileDescriptor.recycle();
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            return bitmapM14327i;
        } catch (Throwable th3) {
            th = th3;
            bitmapDecodeFileDescriptor = null;
        }
    }

    /* JADX INFO: renamed from: g */
    private static Bitmap m14325g(InputStream inputStream, BitmapFactory.Options options) throws Throwable {
        Throwable th;
        Bitmap bitmapDecodeStream;
        AbstractC6725k.m32298a(options.inPreferredConfig == Bitmap.Config.HARDWARE);
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        Bitmap bitmapM14327i = null;
        try {
            bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, options);
            if (bitmapDecodeStream == null) {
                if (bitmapDecodeStream != null) {
                }
                options.inPreferredConfig = Bitmap.Config.HARDWARE;
                return bitmapM14327i;
            }
            try {
                bitmapM14327i = m14327i(bitmapDecodeStream);
            } catch (Throwable th2) {
                th = th2;
                if (bitmapDecodeStream != null) {
                    bitmapDecodeStream.recycle();
                }
                options.inPreferredConfig = Bitmap.Config.HARDWARE;
                throw th;
            }
            bitmapDecodeStream.recycle();
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            return bitmapM14327i;
        } catch (Throwable th3) {
            th = th3;
            bitmapDecodeStream = null;
        }
    }

    /* JADX INFO: renamed from: h */
    private static Bitmap m14326h(byte[] bArr, int i8, int i9, BitmapFactory.Options options) throws Throwable {
        AbstractC6725k.m32298a(options.inPreferredConfig == Bitmap.Config.HARDWARE);
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        Bitmap bitmap = null;
        try {
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, i8, i9, options);
            if (bitmapDecodeByteArray == null) {
                if (bitmapDecodeByteArray != null) {
                    bitmapDecodeByteArray.recycle();
                }
                options.inPreferredConfig = Bitmap.Config.HARDWARE;
                return null;
            }
            try {
                Bitmap bitmapM14327i = m14327i(bitmapDecodeByteArray);
                bitmapDecodeByteArray.recycle();
                options.inPreferredConfig = Bitmap.Config.HARDWARE;
                return bitmapM14327i;
            } catch (Throwable th) {
                th = th;
                bitmap = bitmapDecodeByteArray;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                options.inPreferredConfig = Bitmap.Config.HARDWARE;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: i */
    private static Bitmap m14327i(Bitmap bitmap) {
        Gainmap gainmap = bitmap.getGainmap();
        if (gainmap != null && gainmap.getGainmapContents().getConfig() == Bitmap.Config.ALPHA_8) {
            bitmap.setGainmap(a.m14328a(gainmap));
        }
        return bitmap.copy(Bitmap.Config.HARDWARE, false);
    }
}
