package p238a3;

import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.MediaDataSource;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p045F.AbstractC0440e;
import p156R2.C2255h;
import p156R2.C2256i;
import p156R2.InterfaceC2258k;
import p174T2.InterfaceC2453x;
import p183U2.InterfaceC2531d;

/* JADX INFO: renamed from: a3.i0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3192i0 implements InterfaceC2258k {

    /* JADX INFO: renamed from: d */
    public static final C2255h f13021d = C2255h.m10631a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new a());

    /* JADX INFO: renamed from: e */
    public static final C2255h f13022e = C2255h.m10631a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new b());

    /* JADX INFO: renamed from: f */
    private static final f f13023f = new f();

    /* JADX INFO: renamed from: g */
    private static final List f13024g = Collections.unmodifiableList(Arrays.asList("TP1A", "TD1A.220804.031"));

    /* JADX INFO: renamed from: a */
    private final e f13025a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2531d f13026b;

    /* JADX INFO: renamed from: c */
    private final f f13027c;

    /* JADX INFO: renamed from: a3.i0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements C2255h.b {

        /* JADX INFO: renamed from: a */
        private final ByteBuffer f13028a = ByteBuffer.allocate(8);

        a() {
        }

        @Override // p156R2.C2255h.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo10638a(byte[] bArr, Long l8, MessageDigest messageDigest) {
            messageDigest.update(bArr);
            synchronized (this.f13028a) {
                this.f13028a.position(0);
                messageDigest.update(this.f13028a.putLong(l8.longValue()).array());
            }
        }
    }

    /* JADX INFO: renamed from: a3.i0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements C2255h.b {

        /* JADX INFO: renamed from: a */
        private final ByteBuffer f13029a = ByteBuffer.allocate(4);

        b() {
        }

        @Override // p156R2.C2255h.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo10638a(byte[] bArr, Integer num, MessageDigest messageDigest) {
            if (num == null) {
                return;
            }
            messageDigest.update(bArr);
            synchronized (this.f13029a) {
                this.f13029a.position(0);
                messageDigest.update(this.f13029a.putInt(num.intValue()).array());
            }
        }
    }

    /* JADX INFO: renamed from: a3.i0$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c implements e {
        private c() {
        }

        @Override // p238a3.C3192i0.e
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo14410a(MediaExtractor mediaExtractor, AssetFileDescriptor assetFileDescriptor) throws IOException {
            mediaExtractor.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }

        @Override // p238a3.C3192i0.e
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo14411b(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) {
            mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: a3.i0$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface e {
        /* JADX INFO: renamed from: a */
        void mo14410a(MediaExtractor mediaExtractor, Object obj);

        /* JADX INFO: renamed from: b */
        void mo14411b(MediaMetadataRetriever mediaMetadataRetriever, Object obj);
    }

    /* JADX INFO: renamed from: a3.i0$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class f {
        f() {
        }

        /* JADX INFO: renamed from: a */
        public MediaMetadataRetriever m14417a() {
            return new MediaMetadataRetriever();
        }
    }

    /* JADX INFO: renamed from: a3.i0$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class g implements e {
        g() {
        }

        @Override // p238a3.C3192i0.e
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo14410a(MediaExtractor mediaExtractor, ParcelFileDescriptor parcelFileDescriptor) throws IOException {
            mediaExtractor.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }

        @Override // p238a3.C3192i0.e
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo14411b(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    /* JADX INFO: renamed from: a3.i0$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class h extends RuntimeException {
        h() {
            super("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
        }
    }

    C3192i0(InterfaceC2531d interfaceC2531d, e eVar) {
        this(interfaceC2531d, eVar, f13023f);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC2258k m14397c(InterfaceC2531d interfaceC2531d) {
        return new C3192i0(interfaceC2531d, new c(null));
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC2258k m14398d(InterfaceC2531d interfaceC2531d) {
        return new C3192i0(interfaceC2531d, new d());
    }

    /* JADX INFO: renamed from: e */
    private static Bitmap m14399e(MediaMetadataRetriever mediaMetadataRetriever, Bitmap bitmap) {
        if (m14404j()) {
            try {
                if (m14403i(mediaMetadataRetriever)) {
                    if (Math.abs(Integer.parseInt(mediaMetadataRetriever.extractMetadata(24))) != 180) {
                        return bitmap;
                    }
                    if (Log.isLoggable("VideoDecoder", 3)) {
                        Log.d("VideoDecoder", "Applying HDR 180 deg thumbnail correction");
                    }
                    Matrix matrix = new Matrix();
                    matrix.postRotate(180.0f, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
                    return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                }
            } catch (NumberFormatException unused) {
                if (!Log.isLoggable("VideoDecoder", 3)) {
                    return bitmap;
                }
                Log.d("VideoDecoder", "Exception trying to extract HDR transfer function or rotation");
                return bitmap;
            }
        }
        return bitmap;
    }

    /* JADX INFO: renamed from: f */
    private Bitmap m14400f(Object obj, MediaMetadataRetriever mediaMetadataRetriever, long j8, int i8, int i9, int i10, AbstractC3199p abstractC3199p) {
        if (m14406l(obj, mediaMetadataRetriever)) {
            throw new IllegalStateException("Cannot decode VP8 video on CrOS.");
        }
        Bitmap bitmapM14402h = (Build.VERSION.SDK_INT < 27 || i9 == Integer.MIN_VALUE || i10 == Integer.MIN_VALUE || abstractC3199p == AbstractC3199p.f13047f) ? null : m14402h(mediaMetadataRetriever, j8, i8, i9, i10, abstractC3199p);
        if (bitmapM14402h == null) {
            bitmapM14402h = m14401g(mediaMetadataRetriever, j8, i8);
        }
        Bitmap bitmapM14399e = m14399e(mediaMetadataRetriever, bitmapM14402h);
        if (bitmapM14399e != null) {
            return bitmapM14399e;
        }
        throw new h();
    }

    /* JADX INFO: renamed from: g */
    private static Bitmap m14401g(MediaMetadataRetriever mediaMetadataRetriever, long j8, int i8) {
        return mediaMetadataRetriever.getFrameAtTime(j8, i8);
    }

    /* JADX INFO: renamed from: h */
    private static Bitmap m14402h(MediaMetadataRetriever mediaMetadataRetriever, long j8, int i8, int i9, int i10, AbstractC3199p abstractC3199p) {
        try {
            int i11 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            int i12 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            int i13 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (i13 == 90 || i13 == 270) {
                i12 = i11;
                i11 = i12;
            }
            float fMo14453b = abstractC3199p.mo14453b(i11, i12, i9, i10);
            return mediaMetadataRetriever.getScaledFrameAtTime(j8, i8, Math.round(i11 * fMo14453b), Math.round(fMo14453b * i12));
        } catch (Throwable th) {
            if (!Log.isLoggable("VideoDecoder", 3)) {
                return null;
            }
            Log.d("VideoDecoder", "Exception trying to decode a scaled frame on oreo+, falling back to a fullsize frame", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    private static boolean m14403i(MediaMetadataRetriever mediaMetadataRetriever) {
        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(36);
        String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(35);
        int i8 = Integer.parseInt(strExtractMetadata);
        return (i8 == 7 || i8 == 6) && Integer.parseInt(strExtractMetadata2) == 6;
    }

    /* JADX INFO: renamed from: j */
    static boolean m14404j() {
        if (Build.MODEL.startsWith("Pixel") && Build.VERSION.SDK_INT == 33) {
            return m14405k();
        }
        int i8 = Build.VERSION.SDK_INT;
        return i8 >= 30 && i8 < 33;
    }

    /* JADX INFO: renamed from: k */
    private static boolean m14405k() {
        Iterator it = f13024g.iterator();
        while (it.hasNext()) {
            if (Build.ID.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0059 A[Catch: all -> 0x005f, TRY_LEAVE, TryCatch #2 {all -> 0x005f, blocks: (B:23:0x0053, B:25:0x0059), top: B:40:0x0053 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0063 A[DONT_GENERATE] */
    /* JADX INFO: renamed from: l */
    private boolean m14406l(Object obj, MediaMetadataRetriever mediaMetadataRetriever) {
        String str = Build.DEVICE;
        if (str == null || !str.matches(".+_cheets|cheets_.+")) {
            return false;
        }
        MediaExtractor mediaExtractor = null;
        try {
            try {
                if (!"video/webm".equals(mediaMetadataRetriever.extractMetadata(12))) {
                    return false;
                }
                MediaExtractor mediaExtractor2 = new MediaExtractor();
                try {
                    this.f13025a.mo14410a(mediaExtractor2, obj);
                    int trackCount = mediaExtractor2.getTrackCount();
                    for (int i8 = 0; i8 < trackCount; i8++) {
                        if ("video/x-vnd.on2.vp8".equals(mediaExtractor2.getTrackFormat(i8).getString("mime"))) {
                            mediaExtractor2.release();
                            return true;
                        }
                    }
                    mediaExtractor2.release();
                } catch (Throwable th) {
                    th = th;
                    mediaExtractor = mediaExtractor2;
                    if (Log.isLoggable("VideoDecoder", 3)) {
                        Log.d("VideoDecoder", "Exception trying to extract track info for a webm video on CrOS.", th);
                    }
                }
                return false;
                if (Log.isLoggable("VideoDecoder", 3)) {
                    Log.d("VideoDecoder", "Exception trying to extract track info for a webm video on CrOS.", th);
                }
                return false;
            } finally {
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: m */
    public static InterfaceC2258k m14407m(InterfaceC2531d interfaceC2531d) {
        return new C3192i0(interfaceC2531d, new g());
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: a */
    public boolean mo10066a(Object obj, C2256i c2256i) {
        return true;
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: b */
    public InterfaceC2453x mo10067b(Object obj, int i8, int i9, C2256i c2256i) throws Exception {
        long jLongValue = ((Long) c2256i.m10640c(f13021d)).longValue();
        if (jLongValue < 0 && jLongValue != -1) {
            throw new IllegalArgumentException("Requested frame must be non-negative, or DEFAULT_FRAME, given: " + jLongValue);
        }
        Integer num = (Integer) c2256i.m10640c(f13022e);
        if (num == null) {
            num = 2;
        }
        AbstractC3199p abstractC3199p = (AbstractC3199p) c2256i.m10640c(AbstractC3199p.f13049h);
        if (abstractC3199p == null) {
            abstractC3199p = AbstractC3199p.f13048g;
        }
        AbstractC3199p abstractC3199p2 = abstractC3199p;
        MediaMetadataRetriever mediaMetadataRetrieverM14417a = this.f13027c.m14417a();
        try {
            this.f13025a.mo14411b(mediaMetadataRetrieverM14417a, obj);
            try {
                Bitmap bitmapM14400f = m14400f(obj, mediaMetadataRetrieverM14417a, jLongValue, num.intValue(), i8, i9, abstractC3199p2);
                if (Build.VERSION.SDK_INT >= 29) {
                    AbstractC0440e.m2031a(mediaMetadataRetrieverM14417a);
                } else {
                    mediaMetadataRetrieverM14417a.release();
                }
                return C3187g.m14389f(bitmapM14400f, this.f13026b);
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                if (Build.VERSION.SDK_INT >= 29) {
                    AbstractC0440e.m2031a(mediaMetadataRetrieverM14417a);
                    throw th2;
                }
                mediaMetadataRetrieverM14417a.release();
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    C3192i0(InterfaceC2531d interfaceC2531d, e eVar, f fVar) {
        this.f13026b = interfaceC2531d;
        this.f13025a = eVar;
        this.f13027c = fVar;
    }

    /* JADX INFO: renamed from: a3.i0$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class d implements e {
        d() {
        }

        /* JADX INFO: renamed from: c */
        private MediaDataSource m14414c(ByteBuffer byteBuffer) {
            return new a(byteBuffer);
        }

        @Override // p238a3.C3192i0.e
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo14410a(MediaExtractor mediaExtractor, ByteBuffer byteBuffer) throws IOException {
            mediaExtractor.setDataSource(m14414c(byteBuffer));
        }

        @Override // p238a3.C3192i0.e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo14411b(MediaMetadataRetriever mediaMetadataRetriever, ByteBuffer byteBuffer) {
            mediaMetadataRetriever.setDataSource(m14414c(byteBuffer));
        }

        /* JADX INFO: renamed from: a3.i0$d$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a extends MediaDataSource {

            /* JADX INFO: renamed from: n */
            final /* synthetic */ ByteBuffer f13030n;

            a(ByteBuffer byteBuffer) {
                this.f13030n = byteBuffer;
            }

            @Override // android.media.MediaDataSource
            public long getSize() {
                return this.f13030n.limit();
            }

            @Override // android.media.MediaDataSource
            public int readAt(long j8, byte[] bArr, int i8, int i9) {
                if (j8 >= this.f13030n.limit()) {
                    return -1;
                }
                this.f13030n.position((int) j8);
                int iMin = Math.min(i9, this.f13030n.remaining());
                this.f13030n.get(bArr, i8, iMin);
                return iMin;
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }
        }
    }
}
