package p147Q2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.LruCache;
import com.bumptech.glide.integration.webp.C4426a;
import com.bumptech.glide.integration.webp.WebpFrame;
import com.bumptech.glide.integration.webp.WebpImage;
import java.nio.ByteBuffer;
import p129O2.C1779c;
import p129O2.InterfaceC1777a;

/* JADX INFO: renamed from: Q2.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2116j implements InterfaceC1777a {

    /* JADX INFO: renamed from: a */
    private ByteBuffer f9086a;

    /* JADX INFO: renamed from: b */
    private WebpImage f9087b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1777a.a f9088c;

    /* JADX INFO: renamed from: d */
    private int f9089d;

    /* JADX INFO: renamed from: e */
    private final int[] f9090e;

    /* JADX INFO: renamed from: f */
    private final C4426a[] f9091f;

    /* JADX INFO: renamed from: g */
    private int f9092g;

    /* JADX INFO: renamed from: h */
    private int f9093h;

    /* JADX INFO: renamed from: i */
    private int f9094i;

    /* JADX INFO: renamed from: j */
    private final Paint f9095j;

    /* JADX INFO: renamed from: k */
    private C2122p f9096k;

    /* JADX INFO: renamed from: l */
    private Bitmap.Config f9097l;

    /* JADX INFO: renamed from: m */
    private final LruCache f9098m;

    /* JADX INFO: renamed from: Q2.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends LruCache {
        a(int i8) {
            super(i8);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void entryRemoved(boolean z8, Integer num, Bitmap bitmap, Bitmap bitmap2) {
            if (bitmap != null) {
                C2116j.this.f9088c.mo8476c(bitmap);
            }
        }
    }

    public C2116j(InterfaceC1777a.a aVar, WebpImage webpImage, ByteBuffer byteBuffer, int i8) {
        this(aVar, webpImage, byteBuffer, i8, C2122p.f9121c);
    }

    /* JADX INFO: renamed from: j */
    private void m10084j(int i8, Bitmap bitmap) {
        this.f9098m.remove(Integer.valueOf(i8));
        Bitmap bitmapMo8474a = this.f9088c.mo8474a(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        bitmapMo8474a.eraseColor(0);
        bitmapMo8474a.setDensity(bitmap.getDensity());
        Canvas canvas = new Canvas(bitmapMo8474a);
        canvas.drawColor(0, PorterDuff.Mode.SRC);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        this.f9098m.put(Integer.valueOf(i8), bitmapMo8474a);
    }

    /* JADX INFO: renamed from: k */
    private void m10085k(Canvas canvas, C4426a c4426a) {
        int i8 = c4426a.f20613b;
        int i9 = this.f9092g;
        int i10 = c4426a.f20614c;
        canvas.drawRect(i8 / i9, i10 / i9, (i8 + c4426a.f20615d) / i9, (i10 + c4426a.f20616e) / i9, this.f9095j);
    }

    /* JADX INFO: renamed from: o */
    private boolean m10086o(C4426a c4426a) {
        return c4426a.f20613b == 0 && c4426a.f20614c == 0 && c4426a.f20615d == this.f9087b.getWidth() && c4426a.f20616e == this.f9087b.getHeight();
    }

    /* JADX INFO: renamed from: p */
    private boolean m10087p(int i8) {
        if (i8 == 0) {
            return true;
        }
        C4426a[] c4426aArr = this.f9091f;
        C4426a c4426a = c4426aArr[i8];
        C4426a c4426a2 = c4426aArr[i8 - 1];
        if (c4426a.f20618g || !m10086o(c4426a)) {
            return c4426a2.f20619h && m10086o(c4426a2);
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    private int m10088q(int i8, Canvas canvas) {
        while (i8 >= 0) {
            C4426a c4426a = this.f9091f[i8];
            if (c4426a.f20619h && m10086o(c4426a)) {
                return i8 + 1;
            }
            Bitmap bitmap = (Bitmap) this.f9098m.get(Integer.valueOf(i8));
            if (bitmap != null && !bitmap.isRecycled()) {
                bitmap.setDensity(canvas.getDensity());
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                if (c4426a.f20619h) {
                    m10085k(canvas, c4426a);
                }
                return i8 + 1;
            }
            if (m10087p(i8)) {
                return i8;
            }
            i8--;
        }
        return 0;
    }

    /* JADX INFO: renamed from: r */
    private void m10089r(int i8, Canvas canvas) {
        C4426a c4426a = this.f9091f[i8];
        int i9 = c4426a.f20615d;
        int i10 = this.f9092g;
        int i11 = i9 / i10;
        int i12 = c4426a.f20616e / i10;
        int i13 = c4426a.f20613b / i10;
        int i14 = c4426a.f20614c / i10;
        if (i11 == 0 || i12 == 0) {
            return;
        }
        WebpFrame frame = this.f9087b.getFrame(i8);
        try {
            Bitmap bitmapMo8474a = this.f9088c.mo8474a(i11, i12, this.f9097l);
            bitmapMo8474a.eraseColor(0);
            bitmapMo8474a.setDensity(canvas.getDensity());
            frame.renderFrame(i11, i12, bitmapMo8474a);
            canvas.drawBitmap(bitmapMo8474a, i13, i14, (Paint) null);
            this.f9088c.mo8476c(bitmapMo8474a);
        } catch (IllegalArgumentException | IllegalStateException unused) {
            Log.e("WebpDecoder", "Rendering of frame failed. Frame number: " + i8);
        } finally {
            frame.dispose();
        }
    }

    @Override // p129O2.InterfaceC1777a
    /* JADX INFO: renamed from: a */
    public Bitmap mo8466a() {
        Bitmap bitmap;
        int iMo8472g = mo8472g();
        Bitmap bitmapMo8474a = this.f9088c.mo8474a(this.f9094i, this.f9093h, Bitmap.Config.ARGB_8888);
        bitmapMo8474a.eraseColor(0);
        if (Build.VERSION.SDK_INT >= 24) {
            bitmapMo8474a.setDensity(DisplayMetrics.DENSITY_DEVICE_STABLE);
        }
        Canvas canvas = new Canvas(bitmapMo8474a);
        canvas.drawColor(0, PorterDuff.Mode.SRC);
        if (!this.f9096k.m10144c() && (bitmap = (Bitmap) this.f9098m.get(Integer.valueOf(iMo8472g))) != null) {
            if (Log.isLoggable("WebpDecoder", 3)) {
                Log.d("WebpDecoder", "hit frame bitmap from memory cache, frameNumber=" + iMo8472g);
            }
            bitmap.setDensity(canvas.getDensity());
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            return bitmapMo8474a;
        }
        int iM10088q = !m10087p(iMo8472g) ? m10088q(iMo8472g - 1, canvas) : iMo8472g;
        if (Log.isLoggable("WebpDecoder", 3)) {
            Log.d("WebpDecoder", "frameNumber=" + iMo8472g + ", nextIndex=" + iM10088q);
        }
        while (iM10088q < iMo8472g) {
            C4426a c4426a = this.f9091f[iM10088q];
            if (!c4426a.f20618g) {
                m10085k(canvas, c4426a);
            }
            m10089r(iM10088q, canvas);
            if (Log.isLoggable("WebpDecoder", 3)) {
                Log.d("WebpDecoder", "renderFrame, index=" + iM10088q + ", blend=" + c4426a.f20618g + ", dispose=" + c4426a.f20619h);
            }
            if (c4426a.f20619h) {
                m10085k(canvas, c4426a);
            }
            iM10088q++;
        }
        C4426a c4426a2 = this.f9091f[iMo8472g];
        if (!c4426a2.f20618g) {
            m10085k(canvas, c4426a2);
        }
        m10089r(iMo8472g, canvas);
        if (Log.isLoggable("WebpDecoder", 3)) {
            Log.d("WebpDecoder", "renderFrame, index=" + iMo8472g + ", blend=" + c4426a2.f20618g + ", dispose=" + c4426a2.f20619h);
        }
        m10084j(iMo8472g, bitmapMo8474a);
        return bitmapMo8474a;
    }

    @Override // p129O2.InterfaceC1777a
    /* JADX INFO: renamed from: b */
    public void mo8467b() {
        this.f9089d = (this.f9089d + 1) % this.f9087b.getFrameCount();
    }

    @Override // p129O2.InterfaceC1777a
    /* JADX INFO: renamed from: c */
    public int mo8468c() {
        return this.f9087b.getFrameCount();
    }

    @Override // p129O2.InterfaceC1777a
    public void clear() {
        this.f9087b.dispose();
        this.f9087b = null;
        this.f9098m.evictAll();
        this.f9086a = null;
    }

    @Override // p129O2.InterfaceC1777a
    /* JADX INFO: renamed from: d */
    public int mo8469d() {
        int i8;
        if (this.f9090e.length == 0 || (i8 = this.f9089d) < 0) {
            return 0;
        }
        return m10091m(i8);
    }

    @Override // p129O2.InterfaceC1777a
    /* JADX INFO: renamed from: e */
    public void mo8470e(Bitmap.Config config) {
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        if (config == config2) {
            this.f9097l = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config2);
    }

    @Override // p129O2.InterfaceC1777a
    /* JADX INFO: renamed from: f */
    public void mo8471f() {
        this.f9089d = -1;
    }

    @Override // p129O2.InterfaceC1777a
    /* JADX INFO: renamed from: g */
    public int mo8472g() {
        return this.f9089d;
    }

    @Override // p129O2.InterfaceC1777a
    public ByteBuffer getData() {
        return this.f9086a;
    }

    @Override // p129O2.InterfaceC1777a
    /* JADX INFO: renamed from: h */
    public int mo8473h() {
        return this.f9087b.getSizeInBytes();
    }

    /* JADX INFO: renamed from: l */
    public C2122p m10090l() {
        return this.f9096k;
    }

    /* JADX INFO: renamed from: m */
    public int m10091m(int i8) {
        if (i8 < 0) {
            return -1;
        }
        int[] iArr = this.f9090e;
        if (i8 < iArr.length) {
            return iArr[i8];
        }
        return -1;
    }

    /* JADX INFO: renamed from: n */
    public int m10092n() {
        if (this.f9087b.getLoopCount() == 0) {
            return 0;
        }
        return this.f9087b.getLoopCount();
    }

    /* JADX INFO: renamed from: s */
    public void m10093s(C1779c c1779c, ByteBuffer byteBuffer, int i8) {
        if (i8 <= 0) {
            throw new IllegalArgumentException("Sample size must be >=0, not: " + i8);
        }
        int iHighestOneBit = Integer.highestOneBit(i8);
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f9086a = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f9092g = iHighestOneBit;
        this.f9094i = this.f9087b.getWidth() / iHighestOneBit;
        this.f9093h = this.f9087b.getHeight() / iHighestOneBit;
    }

    public C2116j(InterfaceC1777a.a aVar, WebpImage webpImage, ByteBuffer byteBuffer, int i8, C2122p c2122p) {
        this.f9089d = -1;
        this.f9097l = Bitmap.Config.ARGB_8888;
        this.f9088c = aVar;
        this.f9087b = webpImage;
        this.f9090e = webpImage.getFrameDurations();
        this.f9091f = new C4426a[webpImage.getFrameCount()];
        for (int i9 = 0; i9 < this.f9087b.getFrameCount(); i9++) {
            this.f9091f[i9] = this.f9087b.getFrameInfo(i9);
            if (Log.isLoggable("WebpDecoder", 3)) {
                Log.d("WebpDecoder", "mFrameInfos: " + this.f9091f[i9].toString());
            }
        }
        this.f9096k = c2122p;
        Paint paint = new Paint();
        this.f9095j = paint;
        paint.setColor(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.f9098m = new a(this.f9096k.m10142a() ? webpImage.getFrameCount() : Math.max(5, this.f9096k.m10143b()));
        m10093s(new C1779c(), byteBuffer, i8);
    }
}
