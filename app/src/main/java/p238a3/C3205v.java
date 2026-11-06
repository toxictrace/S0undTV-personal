package p238a3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import p156R2.C2255h;
import p156R2.C2256i;
import p156R2.EnumC2249b;
import p156R2.EnumC2257j;
import p174T2.InterfaceC2453x;
import p183U2.InterfaceC2529b;
import p183U2.InterfaceC2531d;
import p366n3.AbstractC6721g;
import p366n3.AbstractC6725k;
import p366n3.AbstractC6726l;

/* JADX INFO: renamed from: a3.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3205v {

    /* JADX INFO: renamed from: f */
    public static final C2255h f13054f = C2255h.m10635f("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", EnumC2249b.f9558p);

    /* JADX INFO: renamed from: g */
    public static final C2255h f13055g = C2255h.m10634e("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");

    /* JADX INFO: renamed from: h */
    public static final C2255h f13056h = AbstractC3199p.f13049h;

    /* JADX INFO: renamed from: i */
    public static final C2255h f13057i;

    /* JADX INFO: renamed from: j */
    public static final C2255h f13058j;

    /* JADX INFO: renamed from: k */
    private static final Set f13059k;

    /* JADX INFO: renamed from: l */
    private static final b f13060l;

    /* JADX INFO: renamed from: m */
    private static final Set f13061m;

    /* JADX INFO: renamed from: n */
    private static final Queue f13062n;

    /* JADX INFO: renamed from: a */
    private final InterfaceC2531d f13063a;

    /* JADX INFO: renamed from: b */
    private final DisplayMetrics f13064b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC2529b f13065c;

    /* JADX INFO: renamed from: d */
    private final List f13066d;

    /* JADX INFO: renamed from: e */
    private final C3170V f13067e = C3170V.m14335b();

    /* JADX INFO: renamed from: a3.v$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo10117a(InterfaceC2531d interfaceC2531d, Bitmap bitmap);

        /* JADX INFO: renamed from: b */
        void mo10118b();
    }

    static {
        Boolean bool = Boolean.FALSE;
        f13057i = C2255h.m10635f("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        f13058j = C2255h.m10635f("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        f13059k = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        f13060l = new a();
        f13061m = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        f13062n = AbstractC6726l.m32310g(0);
    }

    public C3205v(List list, DisplayMetrics displayMetrics, InterfaceC2531d interfaceC2531d, InterfaceC2529b interfaceC2529b) {
        this.f13066d = list;
        this.f13064b = (DisplayMetrics) AbstractC6725k.m32302e(displayMetrics);
        this.f13063a = (InterfaceC2531d) AbstractC6725k.m32302e(interfaceC2531d);
        this.f13065c = (InterfaceC2529b) AbstractC6725k.m32302e(interfaceC2529b);
    }

    /* JADX INFO: renamed from: A */
    private boolean m14460A(ImageHeaderParser.ImageType imageType) {
        return true;
    }

    /* JADX INFO: renamed from: a */
    private static int m14461a(double d9) {
        int iM14469l = m14469l(d9);
        int iM14479y = m14479y(((double) iM14469l) * d9);
        return m14479y((d9 / ((double) (iM14479y / iM14469l))) * ((double) iM14479y));
    }

    /* JADX INFO: renamed from: b */
    private void m14462b(InterfaceC3171W interfaceC3171W, EnumC2249b enumC2249b, boolean z8, boolean z9, BitmapFactory.Options options, int i8, int i9) {
        boolean zHasAlpha;
        if (this.f13067e.m14340g(i8, i9, options, z8, z9)) {
            return;
        }
        if (enumC2249b == EnumC2249b.PREFER_ARGB_8888) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        try {
            zHasAlpha = interfaceC3171W.mo14346e().hasAlpha();
        } catch (IOException e9) {
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Cannot determine whether the image has alpha or not from header, format " + enumC2249b, e9);
            }
            zHasAlpha = false;
        }
        Bitmap.Config config = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        options.inPreferredConfig = config;
        if (config == Bitmap.Config.RGB_565) {
            options.inDither = true;
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m14463c(ImageHeaderParser.ImageType imageType, InterfaceC3171W interfaceC3171W, b bVar, InterfaceC2531d interfaceC2531d, AbstractC3199p abstractC3199p, int i8, int i9, int i10, int i11, int i12, BitmapFactory.Options options) {
        int i13;
        int i14;
        int i15;
        int i16;
        int iFloor;
        double dFloor;
        int iRound;
        if (i9 <= 0 || i10 <= 0) {
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Unable to determine dimensions for: " + imageType + " with target [" + i11 + "x" + i12 + "]");
                return;
            }
            return;
        }
        if (m14472r(i8)) {
            i14 = i9;
            i13 = i10;
        } else {
            i13 = i9;
            i14 = i10;
        }
        float fMo14453b = abstractC3199p.mo14453b(i13, i14, i11, i12);
        if (fMo14453b <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + fMo14453b + " from: " + abstractC3199p + ", source: [" + i9 + "x" + i10 + "], target: [" + i11 + "x" + i12 + "]");
        }
        AbstractC3199p.g gVarMo14452a = abstractC3199p.mo14452a(i13, i14, i11, i12);
        if (gVarMo14452a == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f9 = i13;
        float f10 = i14;
        int i17 = i13;
        int i18 = i14;
        int iM14479y = i17 / m14479y(fMo14453b * f9);
        int iM14479y2 = i18 / m14479y(fMo14453b * f10);
        AbstractC3199p.g gVar = AbstractC3199p.g.MEMORY;
        int iMax = gVarMo14452a == gVar ? Math.max(iM14479y, iM14479y2) : Math.min(iM14479y, iM14479y2);
        int i19 = Build.VERSION.SDK_INT;
        int i20 = iMax;
        if (i19 > 23 || !f13059k.contains(options.outMimeType)) {
            int iMax2 = Math.max(1, Integer.highestOneBit(i20));
            i15 = (gVarMo14452a != gVar || ((float) iMax2) >= 1.0f / fMo14453b) ? iMax2 : iMax2 << 1;
        } else {
            i15 = 1;
        }
        options.inSampleSize = i15;
        if (imageType == ImageHeaderParser.ImageType.JPEG) {
            float fMin = Math.min(i15, 8);
            i16 = 0;
            iFloor = (int) Math.ceil(f9 / fMin);
            iRound = (int) Math.ceil(f10 / fMin);
            int i21 = i15 / 8;
            if (i21 > 0) {
                iFloor /= i21;
                iRound /= i21;
            }
        } else {
            i16 = 0;
            if (imageType == ImageHeaderParser.ImageType.PNG || imageType == ImageHeaderParser.ImageType.PNG_A) {
                float f11 = i15;
                iFloor = (int) Math.floor(f9 / f11);
                dFloor = Math.floor(f10 / f11);
            } else if (imageType.isWebp()) {
                if (i19 >= 24) {
                    float f12 = i15;
                    iFloor = Math.round(f9 / f12);
                    iRound = Math.round(f10 / f12);
                } else {
                    float f13 = i15;
                    iFloor = (int) Math.floor(f9 / f13);
                    dFloor = Math.floor(f10 / f13);
                }
            } else if (i17 % i15 == 0 && i18 % i15 == 0) {
                iFloor = i17 / i15;
                iRound = i18 / i15;
            } else {
                int[] iArrM14470m = m14470m(interfaceC3171W, options, bVar, interfaceC2531d);
                iFloor = iArrM14470m[0];
                iRound = iArrM14470m[1];
            }
            iRound = (int) dFloor;
        }
        double dMo14453b = abstractC3199p.mo14453b(iFloor, iRound, i11, i12);
        options.inTargetDensity = m14461a(dMo14453b);
        options.inDensity = m14469l(dMo14453b);
        if (m14473s(options)) {
            options.inScaled = true;
        } else {
            options.inTargetDensity = i16;
            options.inDensity = i16;
        }
        if (Log.isLoggable("Downsampler", 2)) {
            Log.v("Downsampler", "Calculate scaling, source: [" + i9 + "x" + i10 + "], degreesToRotate: " + i8 + ", target: [" + i11 + "x" + i12 + "], power of two scaled: [" + iFloor + "x" + iRound + "], exact scale factor: " + fMo14453b + ", power of 2 sample size: " + i15 + ", adjusted scale factor: " + dMo14453b + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
        }
    }

    /* JADX INFO: renamed from: d */
    private InterfaceC2453x m14464d(InterfaceC3171W interfaceC3171W, int i8, int i9, C2256i c2256i, b bVar) {
        byte[] bArr = (byte[]) this.f13065c.mo12055e(65536, byte[].class);
        BitmapFactory.Options optionsM14468k = m14468k();
        optionsM14468k.inTempStorage = bArr;
        EnumC2249b enumC2249b = (EnumC2249b) c2256i.m10640c(f13054f);
        EnumC2257j enumC2257j = (EnumC2257j) c2256i.m10640c(f13055g);
        AbstractC3199p abstractC3199p = (AbstractC3199p) c2256i.m10640c(AbstractC3199p.f13049h);
        boolean zBooleanValue = ((Boolean) c2256i.m10640c(f13057i)).booleanValue();
        C2255h c2255h = f13058j;
        try {
            return C3187g.m14389f(m14465h(interfaceC3171W, optionsM14468k, abstractC3199p, enumC2249b, enumC2257j, c2256i.m10640c(c2255h) != null && ((Boolean) c2256i.m10640c(c2255h)).booleanValue(), i8, i9, zBooleanValue, bVar), this.f13063a);
        } finally {
            m14477w(optionsM14468k);
            this.f13065c.put(bArr);
        }
    }

    /* JADX INFO: renamed from: h */
    private Bitmap m14465h(InterfaceC3171W interfaceC3171W, BitmapFactory.Options options, AbstractC3199p abstractC3199p, EnumC2249b enumC2249b, EnumC2257j enumC2257j, boolean z8, int i8, int i9, boolean z9, b bVar) {
        String str;
        long jM32286b = AbstractC6721g.m32286b();
        int[] iArrM14470m = m14470m(interfaceC3171W, options, bVar, this.f13063a);
        int i10 = iArrM14470m[0];
        int i11 = iArrM14470m[1];
        String str2 = options.outMimeType;
        boolean z10 = (i10 == -1 || i11 == -1) ? false : z8;
        int iMo14342a = interfaceC3171W.mo14342a();
        int iM14376j = AbstractC3182d0.m14376j(iMo14342a);
        boolean zM14379m = AbstractC3182d0.m14379m(iMo14342a);
        int i12 = i8;
        if (i12 == Integer.MIN_VALUE) {
            i12 = m14472r(iM14376j) ? i11 : i10;
        }
        if (i9 == -2147483648) {
            i9 = m14472r(iM14376j) ? i10 : i11;
        }
        ImageHeaderParser.ImageType imageTypeMo14346e = interfaceC3171W.mo14346e();
        m14463c(imageTypeMo14346e, interfaceC3171W, bVar, this.f13063a, abstractC3199p, iM14376j, i10, i11, i12, i9, options);
        int i13 = i12;
        int i14 = i9;
        m14462b(interfaceC3171W, enumC2249b, z10, zM14379m, options, i13, i14);
        int i15 = Build.VERSION.SDK_INT;
        if (m14460A(imageTypeMo14346e)) {
            if (i10 < 0 || i11 < 0 || !z9) {
                float f9 = m14473s(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                int i16 = options.inSampleSize;
                float f10 = i16;
                int iCeil = (int) Math.ceil(i10 / f10);
                int iCeil2 = (int) Math.ceil(i11 / f10);
                int iRound = Math.round(iCeil * f9);
                int iRound2 = Math.round(iCeil2 * f9);
                str = "Downsampler";
                if (Log.isLoggable(str, 2)) {
                    Log.v(str, "Calculated target [" + iRound + "x" + iRound2 + "] for source [" + i10 + "x" + i11 + "], sampleSize: " + i16 + ", targetDensity: " + options.inTargetDensity + ", density: " + options.inDensity + ", density multiplier: " + f9);
                }
                i13 = iRound;
                i14 = iRound2;
            } else {
                str = "Downsampler";
            }
            if (i13 > 0 && i14 > 0) {
                m14480z(options, this.f13063a, i13, i14);
            }
        } else {
            str = "Downsampler";
        }
        if (enumC2257j != null) {
            if (i15 >= 28) {
                options.inPreferredColorSpace = ColorSpace.get((enumC2257j == EnumC2257j.DISPLAY_P3 && options.outColorSpace != null && options.outColorSpace.isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
            } else if (i15 >= 26) {
                options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
        }
        Bitmap bitmapM14466i = m14466i(interfaceC3171W, options, bVar, this.f13063a);
        bVar.mo10117a(this.f13063a, bitmapM14466i);
        if (bitmapM14466i != null && i10 > 0 && i11 > 0 && Log.isLoggable("GlideMemoryTracking", 3)) {
            m14475u(abstractC3199p, bitmapM14466i, i10, i11);
        }
        if (Log.isLoggable(str, 2)) {
            m14474t(i10, i11, str2, options, bitmapM14466i, i8, i9, jM32286b);
        }
        if (bitmapM14466i == null) {
            return null;
        }
        bitmapM14466i.setDensity(this.f13064b.densityDpi);
        Bitmap bitmapM14380n = AbstractC3182d0.m14380n(this.f13063a, bitmapM14466i, iMo14342a);
        if (!bitmapM14466i.equals(bitmapM14380n)) {
            this.f13063a.mo12062d(bitmapM14466i);
        }
        return bitmapM14380n;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        throw r1;
     */
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.graphics.Bitmap m14466i(p238a3.InterfaceC3171W r5, android.graphics.BitmapFactory.Options r6, p238a3.C3205v.b r7, p183U2.InterfaceC2531d r8) {
        /*
            java.lang.String r0 = "Downsampler"
            boolean r1 = r6.inJustDecodeBounds
            if (r1 != 0) goto Lc
            r7.mo10118b()
            r5.mo14345d()
        Lc:
            int r1 = r6.outWidth
            int r2 = r6.outHeight
            java.lang.String r3 = r6.outMimeType
            java.util.concurrent.locks.Lock r4 = p238a3.AbstractC3182d0.m14375i()
            r4.lock()
            android.graphics.Bitmap r5 = r5.mo14343b(r6)     // Catch: java.lang.IllegalArgumentException -> L25 java.lang.Throwable -> L47
        L1d:
            java.util.concurrent.locks.Lock r6 = p238a3.AbstractC3182d0.m14375i()
            r6.unlock()
            return r5
        L25:
            r4 = move-exception
            java.io.IOException r1 = m14476v(r4, r1, r2, r3, r6)     // Catch: java.lang.Throwable -> L47
            r2 = 3
            boolean r2 = android.util.Log.isLoggable(r0, r2)     // Catch: java.lang.Throwable -> L47
            if (r2 == 0) goto L36
            java.lang.String r2 = "Failed to decode with inBitmap, trying again without Bitmap re-use"
            android.util.Log.d(r0, r2, r1)     // Catch: java.lang.Throwable -> L47
        L36:
            android.graphics.Bitmap r0 = r6.inBitmap     // Catch: java.lang.Throwable -> L47
            if (r0 == 0) goto L46
            r8.mo12062d(r0)     // Catch: java.io.IOException -> L45 java.lang.Throwable -> L47
            r0 = 0
            r6.inBitmap = r0     // Catch: java.io.IOException -> L45 java.lang.Throwable -> L47
            android.graphics.Bitmap r5 = m14466i(r5, r6, r7, r8)     // Catch: java.io.IOException -> L45 java.lang.Throwable -> L47
            goto L1d
        L45:
            throw r1     // Catch: java.lang.Throwable -> L47
        L46:
            throw r1     // Catch: java.lang.Throwable -> L47
        L47:
            r5 = move-exception
            java.util.concurrent.locks.Lock r6 = p238a3.AbstractC3182d0.m14375i()
            r6.unlock()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p238a3.C3205v.m14466i(a3.W, android.graphics.BitmapFactory$Options, a3.v$b, U2.d):android.graphics.Bitmap");
    }

    /* JADX INFO: renamed from: j */
    private static String m14467j(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    /* JADX INFO: renamed from: k */
    private static synchronized BitmapFactory.Options m14468k() {
        BitmapFactory.Options options;
        Queue queue = f13062n;
        synchronized (queue) {
            options = (BitmapFactory.Options) queue.poll();
        }
        if (options == null) {
            options = new BitmapFactory.Options();
            m14478x(options);
        }
        return options;
    }

    /* JADX INFO: renamed from: l */
    private static int m14469l(double d9) {
        if (d9 > 1.0d) {
            d9 = 1.0d / d9;
        }
        return (int) Math.round(d9 * 2.147483647E9d);
    }

    /* JADX INFO: renamed from: m */
    private static int[] m14470m(InterfaceC3171W interfaceC3171W, BitmapFactory.Options options, b bVar, InterfaceC2531d interfaceC2531d) {
        options.inJustDecodeBounds = true;
        m14466i(interfaceC3171W, options, bVar, interfaceC2531d);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    /* JADX INFO: renamed from: n */
    private static String m14471n(BitmapFactory.Options options) {
        return m14467j(options.inBitmap);
    }

    /* JADX INFO: renamed from: r */
    private static boolean m14472r(int i8) {
        return i8 == 90 || i8 == 270;
    }

    /* JADX INFO: renamed from: s */
    private static boolean m14473s(BitmapFactory.Options options) {
        int i8;
        int i9 = options.inTargetDensity;
        return i9 > 0 && (i8 = options.inDensity) > 0 && i9 != i8;
    }

    /* JADX INFO: renamed from: t */
    private static void m14474t(int i8, int i9, String str, BitmapFactory.Options options, Bitmap bitmap, int i10, int i11, long j8) {
        Log.v("Downsampler", "Decoded " + m14467j(bitmap) + " from [" + i8 + "x" + i9 + "] " + str + " with inBitmap " + m14471n(options) + " for [" + i10 + "x" + i11 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + AbstractC6721g.m32285a(j8));
    }

    /* JADX INFO: renamed from: u */
    private static void m14475u(AbstractC3199p abstractC3199p, Bitmap bitmap, int i8, int i9) {
        AbstractC6726l.m32325v("GlideMemoryTracking", "Downsampler", abstractC3199p.getClass().getSimpleName(), bitmap, i8, i9);
    }

    /* JADX INFO: renamed from: v */
    private static IOException m14476v(IllegalArgumentException illegalArgumentException, int i8, int i9, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i8 + ", outHeight: " + i9 + ", outMimeType: " + str + ", inBitmap: " + m14471n(options), illegalArgumentException);
    }

    /* JADX INFO: renamed from: w */
    private static void m14477w(BitmapFactory.Options options) {
        m14478x(options);
        Queue queue = f13062n;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    /* JADX INFO: renamed from: x */
    private static void m14478x(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    /* JADX INFO: renamed from: y */
    private static int m14479y(double d9) {
        return (int) (d9 + 0.5d);
    }

    /* JADX INFO: renamed from: z */
    private static void m14480z(BitmapFactory.Options options, InterfaceC2531d interfaceC2531d, int i8, int i9) {
        Bitmap.Config config;
        if (Build.VERSION.SDK_INT < 26) {
            config = null;
        } else if (options.inPreferredConfig == Bitmap.Config.HARDWARE) {
            return;
        } else {
            config = options.outConfig;
        }
        if (config == null) {
            config = options.inPreferredConfig;
        }
        options.inBitmap = interfaceC2531d.mo12064f(i8, i9, config);
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC2453x m14481e(ParcelFileDescriptor parcelFileDescriptor, int i8, int i9, C2256i c2256i) {
        return m14464d(new InterfaceC3171W.c(parcelFileDescriptor, this.f13066d, this.f13065c), i8, i9, c2256i, f13060l);
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC2453x m14482f(InputStream inputStream, int i8, int i9, C2256i c2256i, b bVar) {
        return m14464d(new InterfaceC3171W.b(inputStream, this.f13066d, this.f13065c), i8, i9, c2256i, bVar);
    }

    /* JADX INFO: renamed from: g */
    public InterfaceC2453x m14483g(ByteBuffer byteBuffer, int i8, int i9, C2256i c2256i) {
        return m14464d(new InterfaceC3171W.a(byteBuffer, this.f13066d, this.f13065c, false), i8, i9, c2256i, f13060l);
    }

    /* JADX INFO: renamed from: o */
    public boolean m14484o(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.m23271c();
    }

    /* JADX INFO: renamed from: p */
    public boolean m14485p(InputStream inputStream) {
        return true;
    }

    /* JADX INFO: renamed from: q */
    public boolean m14486q(ByteBuffer byteBuffer) {
        return true;
    }

    /* JADX INFO: renamed from: a3.v$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements b {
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
