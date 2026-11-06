package p147Q2;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.integration.webp.AbstractC4428c;
import com.bumptech.glide.load.AbstractC4433a;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;
import p156R2.C2255h;
import p156R2.C2256i;
import p156R2.EnumC2249b;
import p174T2.InterfaceC2453x;
import p183U2.InterfaceC2529b;
import p183U2.InterfaceC2531d;
import p238a3.AbstractC3182d0;
import p238a3.AbstractC3199p;
import p238a3.C3187g;
import p238a3.C3205v;
import p366n3.AbstractC6721g;
import p366n3.AbstractC6725k;
import p366n3.AbstractC6726l;

/* JADX INFO: renamed from: Q2.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2118l {

    /* JADX INFO: renamed from: e */
    public static final C2255h f9100e = C2255h.m10635f("com.bumptech.glide.integration.webp.decoder.WebpDownsampler.DisableDecoder", Boolean.FALSE);

    /* JADX INFO: renamed from: f */
    public static final C2255h f9101f = C2255h.m10635f("com.bumptech.glide.integration.webp.decoder.WebpDownsampler.SystemDecoder", Boolean.TRUE);

    /* JADX INFO: renamed from: g */
    private static final C3205v.b f9102g = new a();

    /* JADX INFO: renamed from: h */
    private static final Queue f9103h = AbstractC6726l.m32310g(0);

    /* JADX INFO: renamed from: a */
    private final InterfaceC2531d f9104a;

    /* JADX INFO: renamed from: b */
    private final DisplayMetrics f9105b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC2529b f9106c;

    /* JADX INFO: renamed from: d */
    private final List f9107d;

    public C2118l(List list, DisplayMetrics displayMetrics, InterfaceC2531d interfaceC2531d, InterfaceC2529b interfaceC2529b) {
        this.f9107d = list;
        this.f9105b = (DisplayMetrics) AbstractC6725k.m32302e(displayMetrics);
        this.f9104a = (InterfaceC2531d) AbstractC6725k.m32302e(interfaceC2531d);
        this.f9106c = (InterfaceC2529b) AbstractC6725k.m32302e(interfaceC2529b);
    }

    /* JADX INFO: renamed from: a */
    private static int m10096a(double d9) {
        int iM10110s = m10110s(1.0E9d * d9);
        return m10110s((d9 / ((double) (iM10110s / 1.0E9f))) * ((double) iM10110s));
    }

    /* JADX INFO: renamed from: b */
    private void m10097b(InputStream inputStream, EnumC2249b enumC2249b, boolean z8, boolean z9, BitmapFactory.Options options, int i8, int i9) {
        boolean zHasAlpha;
        if (enumC2249b == EnumC2249b.PREFER_ARGB_8888) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        try {
            zHasAlpha = AbstractC4433a.m23261f(this.f9107d, inputStream, this.f9106c).hasAlpha();
        } catch (IOException e9) {
            if (Log.isLoggable("WebpDownsampler", 3)) {
                Log.d("WebpDownsampler", "Cannot determine whether the image has alpha or not from header, format " + enumC2249b, e9);
            }
            zHasAlpha = false;
        }
        Bitmap.Config config = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        options.inPreferredConfig = config;
        if (config == Bitmap.Config.RGB_565 || config == Bitmap.Config.ARGB_4444 || config == Bitmap.Config.ALPHA_8) {
            options.inDither = true;
        }
    }

    /* JADX INFO: renamed from: c */
    static void m10098c(ImageHeaderParser.ImageType imageType, InputStream inputStream, C3205v.b bVar, InterfaceC2531d interfaceC2531d, AbstractC3199p abstractC3199p, int i8, int i9, int i10, int i11, int i12, BitmapFactory.Options options) throws IOException {
        boolean z8;
        int i13;
        int iFloor;
        double dFloor;
        int iRound;
        if (i9 <= 0 || i10 <= 0) {
            return;
        }
        float fMo14453b = (i8 == 90 || i8 == 270) ? abstractC3199p.mo14453b(i10, i9, i11, i12) : abstractC3199p.mo14453b(i9, i10, i11, i12);
        if (fMo14453b <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + fMo14453b + " from: " + abstractC3199p + ", source: [" + i9 + "x" + i10 + "], target: [" + i11 + "x" + i12 + "]");
        }
        AbstractC3199p.g gVarMo14452a = abstractC3199p.mo14452a(i9, i10, i11, i12);
        if (gVarMo14452a == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f9 = i9;
        float f10 = i10;
        int iM10110s = i9 / m10110s(fMo14453b * f9);
        int iM10110s2 = i10 / m10110s(fMo14453b * f10);
        AbstractC3199p.g gVar = AbstractC3199p.g.MEMORY;
        int iMax = Math.max(1, Integer.highestOneBit(gVarMo14452a == gVar ? Math.max(iM10110s, iM10110s2) : Math.min(iM10110s, iM10110s2)));
        if (gVarMo14452a == gVar && iMax < 1.0f / fMo14453b) {
            iMax <<= 1;
        }
        options.inSampleSize = iMax;
        if (imageType == ImageHeaderParser.ImageType.JPEG) {
            float fMin = Math.min(iMax, 8);
            z8 = true;
            i13 = 0;
            iFloor = (int) Math.ceil(f9 / fMin);
            iRound = (int) Math.ceil(f10 / fMin);
            int i14 = iMax / 8;
            if (i14 > 0) {
                iFloor /= i14;
                iRound /= i14;
            }
        } else {
            z8 = true;
            i13 = 0;
            if (imageType == ImageHeaderParser.ImageType.PNG || imageType == ImageHeaderParser.ImageType.PNG_A) {
                float f11 = iMax;
                iFloor = (int) Math.floor(f9 / f11);
                dFloor = Math.floor(f10 / f11);
            } else if (imageType == ImageHeaderParser.ImageType.WEBP || imageType == ImageHeaderParser.ImageType.WEBP_A) {
                if (Build.VERSION.SDK_INT >= 24) {
                    float f12 = iMax;
                    iFloor = Math.round(f9 / f12);
                    iRound = Math.round(f10 / f12);
                } else {
                    float f13 = iMax;
                    iFloor = (int) Math.floor(f9 / f13);
                    dFloor = Math.floor(f10 / f13);
                }
            } else if (i9 % iMax == 0 && i10 % iMax == 0) {
                iFloor = i9 / iMax;
                iRound = i10 / iMax;
            } else {
                int[] iArrM10103j = m10103j(inputStream, options, bVar, interfaceC2531d);
                iFloor = iArrM10103j[0];
                iRound = iArrM10103j[1];
            }
            iRound = (int) dFloor;
        }
        double dMo14453b = abstractC3199p.mo14453b(iFloor, iRound, i11, i12);
        options.inTargetDensity = m10096a(dMo14453b);
        options.inDensity = 1000000000;
        if (m10105n(options)) {
            options.inScaled = z8;
        } else {
            options.inTargetDensity = i13;
            options.inDensity = i13;
        }
        if (Log.isLoggable("WebpDownsampler", 2)) {
            Log.v("WebpDownsampler", "Calculate scaling, source: [" + i9 + "x" + i10 + "], target: [" + i11 + "x" + i12 + "], power of two scaled: [" + iFloor + "x" + iRound + "], exact scale factor: " + fMo14453b + ", power of 2 sample size: " + iMax + ", adjusted scale factor: " + dMo14453b + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
        }
    }

    /* JADX INFO: renamed from: f */
    private Bitmap m10099f(InputStream inputStream, BitmapFactory.Options options, AbstractC3199p abstractC3199p, EnumC2249b enumC2249b, boolean z8, int i8, int i9, boolean z9, C3205v.b bVar) throws IOException {
        int i10;
        int i11;
        BitmapFactory.Options options2;
        Bitmap bitmap;
        long jM32286b = AbstractC6721g.m32286b();
        int[] iArrM10103j = m10103j(inputStream, options, bVar, this.f9104a);
        int i12 = iArrM10103j[0];
        int i13 = iArrM10103j[1];
        String str = options.outMimeType;
        boolean z10 = (i12 == -1 || i13 == -1) ? false : z8;
        int iM23257b = AbstractC4433a.m23257b(this.f9107d, inputStream, this.f9106c);
        int iM14376j = AbstractC3182d0.m14376j(iM23257b);
        boolean zM14379m = AbstractC3182d0.m14379m(iM23257b);
        int i14 = i8 == Integer.MIN_VALUE ? i12 : i8;
        if (i9 == Integer.MIN_VALUE) {
            i11 = i14;
            i10 = i13;
        } else {
            int i15 = i14;
            i10 = i9;
            i11 = i15;
        }
        ImageHeaderParser.ImageType imageTypeM23261f = AbstractC4433a.m23261f(this.f9107d, inputStream, this.f9106c);
        m10098c(imageTypeM23261f, inputStream, bVar, this.f9104a, abstractC3199p, iM14376j, i12, i13, i11, i10, options);
        int i16 = i11;
        int i17 = i10;
        m10097b(inputStream, enumC2249b, z10, zM14379m, options, i16, i17);
        if (m10112u(imageTypeM23261f)) {
            if (z9) {
                options2 = options;
            } else {
                float f9 = m10105n(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                int i18 = options.inSampleSize;
                float f10 = i12;
                float f11 = i18;
                int iCeil = (int) Math.ceil(f10 / f11);
                int iCeil2 = (int) Math.ceil(i13 / f11);
                int iRound = Math.round(iCeil * f9);
                int iRound2 = Math.round(iCeil2 * f9);
                if (Log.isLoggable("WebpDownsampler", 2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Calculated target [");
                    sb.append(iRound);
                    sb.append("x");
                    sb.append(iRound2);
                    sb.append("] for source [");
                    sb.append(i12);
                    sb.append("x");
                    sb.append(i13);
                    sb.append("], sampleSize: ");
                    sb.append(i18);
                    sb.append(", targetDensity: ");
                    options2 = options;
                    sb.append(options2.inTargetDensity);
                    sb.append(", density: ");
                    sb.append(options2.inDensity);
                    sb.append(", density multiplier: ");
                    sb.append(f9);
                    Log.v("WebpDownsampler", sb.toString());
                } else {
                    options2 = options;
                }
                i16 = iRound;
                i17 = iRound2;
            }
            if (i16 > 0 && i17 > 0) {
                m10111t(options2, this.f9104a, i16, i17);
            }
        } else {
            options2 = options;
        }
        Bitmap bitmapM10100g = m10100g(inputStream, options2, bVar, this.f9104a);
        bVar.mo10117a(this.f9104a, bitmapM10100g);
        if (Log.isLoggable("WebpDownsampler", 2)) {
            bitmap = bitmapM10100g;
            m10106o(i12, i13, str, options2, bitmap, i8, i9, jM32286b);
        } else {
            bitmap = bitmapM10100g;
        }
        if (bitmap == null) {
            return null;
        }
        bitmap.setDensity(this.f9105b.densityDpi);
        Bitmap bitmapM14380n = AbstractC3182d0.m14380n(this.f9104a, bitmap, iM23257b);
        if (!bitmap.equals(bitmapM14380n)) {
            this.f9104a.mo12062d(bitmap);
        }
        return bitmapM14380n;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
    
        throw r1;
     */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.graphics.Bitmap m10100g(java.io.InputStream r6, android.graphics.BitmapFactory.Options r7, p238a3.C3205v.b r8, p183U2.InterfaceC2531d r9) throws java.io.IOException {
        /*
            java.lang.String r0 = "WebpDownsampler"
            boolean r1 = r7.inJustDecodeBounds
            if (r1 == 0) goto Lc
            r1 = 10485760(0xa00000, float:1.469368E-38)
            r6.mark(r1)
            goto Lf
        Lc:
            r8.mo10118b()
        Lf:
            int r1 = r7.outWidth
            int r2 = r7.outHeight
            java.lang.String r3 = r7.outMimeType
            java.util.concurrent.locks.Lock r4 = p238a3.AbstractC3182d0.m14375i()
            r4.lock()
            r4 = 0
            android.graphics.Bitmap r8 = com.bumptech.glide.integration.webp.WebpBitmapFactory.decodeStream(r6, r4, r7)     // Catch: java.lang.IllegalArgumentException -> L30 java.lang.Throwable -> L5d
            java.util.concurrent.locks.Lock r9 = p238a3.AbstractC3182d0.m14375i()
            r9.unlock()
            boolean r7 = r7.inJustDecodeBounds
            if (r7 == 0) goto L2f
            r6.reset()
        L2f:
            return r8
        L30:
            r5 = move-exception
            java.io.IOException r1 = m10107p(r5, r1, r2, r3, r7)     // Catch: java.lang.Throwable -> L5d
            r2 = 3
            boolean r2 = android.util.Log.isLoggable(r0, r2)     // Catch: java.lang.Throwable -> L5d
            if (r2 == 0) goto L41
            java.lang.String r2 = "Failed to decode with inBitmap, trying again without Bitmap re-use"
            android.util.Log.d(r0, r2, r1)     // Catch: java.lang.Throwable -> L5d
        L41:
            android.graphics.Bitmap r0 = r7.inBitmap     // Catch: java.lang.Throwable -> L5d
            if (r0 == 0) goto L5c
            r6.reset()     // Catch: java.io.IOException -> L5b java.lang.Throwable -> L5d
            android.graphics.Bitmap r0 = r7.inBitmap     // Catch: java.io.IOException -> L5b java.lang.Throwable -> L5d
            r9.mo12062d(r0)     // Catch: java.io.IOException -> L5b java.lang.Throwable -> L5d
            r7.inBitmap = r4     // Catch: java.io.IOException -> L5b java.lang.Throwable -> L5d
            android.graphics.Bitmap r6 = m10100g(r6, r7, r8, r9)     // Catch: java.io.IOException -> L5b java.lang.Throwable -> L5d
            java.util.concurrent.locks.Lock r7 = p238a3.AbstractC3182d0.m14375i()
            r7.unlock()
            return r6
        L5b:
            throw r1     // Catch: java.lang.Throwable -> L5d
        L5c:
            throw r1     // Catch: java.lang.Throwable -> L5d
        L5d:
            r6 = move-exception
            java.util.concurrent.locks.Lock r7 = p238a3.AbstractC3182d0.m14375i()
            r7.unlock()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p147Q2.C2118l.m10100g(java.io.InputStream, android.graphics.BitmapFactory$Options, a3.v$b, U2.d):android.graphics.Bitmap");
    }

    /* JADX INFO: renamed from: h */
    private static String m10101h(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    /* JADX INFO: renamed from: i */
    private static synchronized BitmapFactory.Options m10102i() {
        BitmapFactory.Options options;
        Queue queue = f9103h;
        synchronized (queue) {
            options = (BitmapFactory.Options) queue.poll();
        }
        if (options == null) {
            options = new BitmapFactory.Options();
            m10109r(options);
        }
        return options;
    }

    /* JADX INFO: renamed from: j */
    private static int[] m10103j(InputStream inputStream, BitmapFactory.Options options, C3205v.b bVar, InterfaceC2531d interfaceC2531d) throws IOException {
        options.inJustDecodeBounds = true;
        m10100g(inputStream, options, bVar, interfaceC2531d);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    /* JADX INFO: renamed from: k */
    private static String m10104k(BitmapFactory.Options options) {
        return m10101h(options.inBitmap);
    }

    /* JADX INFO: renamed from: n */
    private static boolean m10105n(BitmapFactory.Options options) {
        int i8;
        int i9 = options.inTargetDensity;
        return i9 > 0 && (i8 = options.inDensity) > 0 && i9 != i8;
    }

    /* JADX INFO: renamed from: o */
    private static void m10106o(int i8, int i9, String str, BitmapFactory.Options options, Bitmap bitmap, int i10, int i11, long j8) {
        Log.v("WebpDownsampler", "Decoded " + m10101h(bitmap) + " from [" + i8 + "x" + i9 + "] " + str + " with inBitmap " + m10104k(options) + " for [" + i10 + "x" + i11 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + AbstractC6721g.m32285a(j8));
    }

    /* JADX INFO: renamed from: p */
    private static IOException m10107p(IllegalArgumentException illegalArgumentException, int i8, int i9, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i8 + ", outHeight: " + i9 + ", outMimeType: " + str + ", inBitmap: " + m10104k(options), illegalArgumentException);
    }

    /* JADX INFO: renamed from: q */
    private static void m10108q(BitmapFactory.Options options) {
        m10109r(options);
        Queue queue = f9103h;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    /* JADX INFO: renamed from: r */
    private static void m10109r(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    /* JADX INFO: renamed from: s */
    private static int m10110s(double d9) {
        return (int) (d9 + 0.5d);
    }

    /* JADX INFO: renamed from: t */
    private static void m10111t(BitmapFactory.Options options, InterfaceC2531d interfaceC2531d, int i8, int i9) {
        if (Build.VERSION.SDK_INT < 26 || options.inPreferredConfig != Bitmap.Config.HARDWARE) {
            options.inBitmap = interfaceC2531d.mo12064f(i8, i9, options.inPreferredConfig);
        }
    }

    /* JADX INFO: renamed from: u */
    private boolean m10112u(ImageHeaderParser.ImageType imageType) {
        return true;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC2453x m10113d(InputStream inputStream, int i8, int i9, C2256i c2256i) {
        return m10114e(inputStream, i8, i9, c2256i, f9102g);
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC2453x m10114e(InputStream inputStream, int i8, int i9, C2256i c2256i, C3205v.b bVar) {
        AbstractC6725k.m32299b(inputStream.markSupported(), "You must provide an InputStream that supports mark()");
        byte[] bArr = (byte[]) this.f9106c.mo12055e(65536, byte[].class);
        BitmapFactory.Options optionsM10102i = m10102i();
        optionsM10102i.inTempStorage = bArr;
        EnumC2249b enumC2249b = (EnumC2249b) c2256i.m10640c(C3205v.f13054f);
        AbstractC3199p abstractC3199p = (AbstractC3199p) c2256i.m10640c(C3205v.f13056h);
        boolean zBooleanValue = ((Boolean) c2256i.m10640c(C3205v.f13057i)).booleanValue();
        C2255h c2255h = C3205v.f13058j;
        try {
            return C3187g.m14389f(m10099f(inputStream, optionsM10102i, abstractC3199p, enumC2249b, c2256i.m10640c(c2255h) != null && ((Boolean) c2256i.m10640c(c2255h)).booleanValue(), i8, i9, zBooleanValue, bVar), this.f9104a);
        } finally {
            m10108q(optionsM10102i);
            this.f9106c.mo12054d(bArr, byte[].class);
        }
    }

    /* JADX INFO: renamed from: l */
    public boolean m10115l(InputStream inputStream, C2256i c2256i) throws IOException {
        if (((Boolean) c2256i.m10640c(f9100e)).booleanValue()) {
            return false;
        }
        if (!((Boolean) c2256i.m10640c(f9101f)).booleanValue()) {
            return AbstractC4428c.m23229g(AbstractC4428c.m23224b(inputStream, this.f9106c));
        }
        if (AbstractC4428c.f20620a) {
            return false;
        }
        AbstractC4428c.e eVarM23224b = AbstractC4428c.m23224b(inputStream, this.f9106c);
        return AbstractC4428c.m23229g(eVarM23224b) && eVarM23224b != AbstractC4428c.e.WEBP_SIMPLE;
    }

    /* JADX INFO: renamed from: m */
    public boolean m10116m(ByteBuffer byteBuffer, C2256i c2256i) {
        if (((Boolean) c2256i.m10640c(f9100e)).booleanValue()) {
            return false;
        }
        if (!((Boolean) c2256i.m10640c(f9101f)).booleanValue()) {
            return AbstractC4428c.m23229g(AbstractC4428c.m23225c(byteBuffer));
        }
        if (AbstractC4428c.f20620a) {
            return false;
        }
        AbstractC4428c.e eVarM23225c = AbstractC4428c.m23225c(byteBuffer);
        return AbstractC4428c.m23229g(eVarM23225c) && eVarM23225c != AbstractC4428c.e.WEBP_SIMPLE;
    }

    /* JADX INFO: renamed from: Q2.l$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a implements C3205v.b {
        a() {
        }

        @Override // p238a3.C3205v.b
        /* JADX INFO: renamed from: b */
        public void mo10118b() {
        }

        @Override // p238a3.C3205v.b
        /* JADX INFO: renamed from: a */
        public void mo10117a(InterfaceC2531d interfaceC2531d, Bitmap bitmap) {
        }
    }
}
