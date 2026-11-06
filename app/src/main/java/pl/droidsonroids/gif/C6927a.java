package pl.droidsonroids.gif;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.widget.MediaController;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: pl.droidsonroids.gif.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C6927a extends Drawable implements Animatable, MediaController.MediaPlayerControl {

    /* JADX INFO: renamed from: A */
    private final C6933g f29972A;

    /* JADX INFO: renamed from: B */
    private final Rect f29973B;

    /* JADX INFO: renamed from: C */
    ScheduledFuture f29974C;

    /* JADX INFO: renamed from: D */
    private int f29975D;

    /* JADX INFO: renamed from: E */
    private int f29976E;

    /* JADX INFO: renamed from: n */
    final ScheduledThreadPoolExecutor f29977n;

    /* JADX INFO: renamed from: o */
    volatile boolean f29978o;

    /* JADX INFO: renamed from: p */
    long f29979p;

    /* JADX INFO: renamed from: q */
    private final Rect f29980q;

    /* JADX INFO: renamed from: r */
    protected final Paint f29981r;

    /* JADX INFO: renamed from: s */
    final Bitmap f29982s;

    /* JADX INFO: renamed from: t */
    final GifInfoHandle f29983t;

    /* JADX INFO: renamed from: u */
    final ConcurrentLinkedQueue f29984u;

    /* JADX INFO: renamed from: v */
    private ColorStateList f29985v;

    /* JADX INFO: renamed from: w */
    private PorterDuffColorFilter f29986w;

    /* JADX INFO: renamed from: x */
    private PorterDuff.Mode f29987x;

    /* JADX INFO: renamed from: y */
    final boolean f29988y;

    /* JADX INFO: renamed from: z */
    final HandlerC6930d f29989z;

    /* JADX INFO: renamed from: pl.droidsonroids.gif.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractRunnableC6934h {
        a(C6927a c6927a) {
            super(c6927a);
        }

        @Override // pl.droidsonroids.gif.AbstractRunnableC6934h
        /* JADX INFO: renamed from: a */
        public void mo32942a() {
            if (C6927a.this.f29983t.m32926n()) {
                C6927a.this.start();
            }
        }
    }

    /* JADX INFO: renamed from: pl.droidsonroids.gif.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends AbstractRunnableC6934h {

        /* JADX INFO: renamed from: o */
        final /* synthetic */ int f29991o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(C6927a c6927a, int i8) {
            super(c6927a);
            this.f29991o = i8;
        }

        @Override // pl.droidsonroids.gif.AbstractRunnableC6934h
        /* JADX INFO: renamed from: a */
        public void mo32942a() {
            C6927a c6927a = C6927a.this;
            c6927a.f29983t.m32929q(this.f29991o, c6927a.f29982s);
            this.f30022n.f29989z.sendEmptyMessageAtTime(-1, 0L);
        }
    }

    public C6927a(byte[] bArr) {
        this(new GifInfoHandle(bArr), null, null, true);
    }

    /* JADX INFO: renamed from: a */
    private void m32931a() {
        ScheduledFuture scheduledFuture = this.f29974C;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f29989z.removeMessages(-1);
    }

    /* JADX INFO: renamed from: g */
    private void m32932g() {
        if (this.f29988y && this.f29978o) {
            long j8 = this.f29979p;
            if (j8 != Long.MIN_VALUE) {
                long jMax = Math.max(0L, j8 - SystemClock.uptimeMillis());
                this.f29979p = Long.MIN_VALUE;
                this.f29977n.remove(this.f29972A);
                this.f29974C = this.f29977n.schedule(this.f29972A, jMax, TimeUnit.MILLISECONDS);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private void m32933i() {
        this.f29978o = false;
        this.f29989z.removeMessages(-1);
        this.f29983t.m32924l();
    }

    /* JADX INFO: renamed from: k */
    private PorterDuffColorFilter m32934k(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    /* JADX INFO: renamed from: b */
    public int m32935b() {
        return this.f29983t.m32913a();
    }

    /* JADX INFO: renamed from: c */
    public int m32936c() {
        int iM32914b = this.f29983t.m32914b();
        return (iM32914b == 0 || iM32914b < this.f29983t.m32918f()) ? iM32914b : iM32914b - 1;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canPause() {
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekBackward() {
        return m32937d() > 1;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekForward() {
        return m32937d() > 1;
    }

    /* JADX INFO: renamed from: d */
    public int m32937d() {
        return this.f29983t.m32920h();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z8;
        if (this.f29986w == null || this.f29981r.getColorFilter() != null) {
            z8 = false;
        } else {
            this.f29981r.setColorFilter(this.f29986w);
            z8 = true;
        }
        canvas.drawBitmap(this.f29982s, this.f29973B, this.f29980q, this.f29981r);
        if (z8) {
            this.f29981r.setColorFilter(null);
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m32938e() {
        return this.f29983t.m32923k();
    }

    /* JADX INFO: renamed from: f */
    public void m32939f() {
        this.f29977n.execute(new a(this));
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f29981r.getAlpha();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getAudioSessionId() {
        return 0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getBufferPercentage() {
        return 100;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f29981r.getColorFilter();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getCurrentPosition() {
        return this.f29983t.m32915c();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getDuration() {
        return this.f29983t.m32916d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f29976E;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f29975D;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return (!this.f29983t.m32922j() || this.f29981r.getAlpha() < 255) ? -2 : -1;
    }

    /* JADX INFO: renamed from: h */
    public void m32940h(int i8) {
        this.f29983t.m32930r(i8);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        super.invalidateSelf();
        m32932g();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean isPlaying() {
        return this.f29978o;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f29978o;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f29985v;
        return colorStateList != null && colorStateList.isStateful();
    }

    /* JADX INFO: renamed from: j */
    void m32941j(long j8) {
        if (this.f29988y) {
            this.f29979p = 0L;
            this.f29989z.sendEmptyMessageAtTime(-1, 0L);
        } else {
            m32931a();
            this.f29974C = this.f29977n.schedule(this.f29972A, Math.max(j8, 0L), TimeUnit.MILLISECONDS);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f29980q.set(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f29985v;
        if (colorStateList == null || (mode = this.f29987x) == null) {
            return false;
        }
        this.f29986w = m32934k(colorStateList, mode);
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void pause() {
        stop();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void seekTo(int i8) {
        if (i8 < 0) {
            throw new IllegalArgumentException("Position is not positive");
        }
        this.f29977n.execute(new b(this, i8));
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i8) {
        this.f29981r.setAlpha(i8);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f29981r.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z8) {
        this.f29981r.setDither(z8);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z8) {
        this.f29981r.setFilterBitmap(z8);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f29985v = colorStateList;
        this.f29986w = m32934k(colorStateList, this.f29987x);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f29987x = mode;
        this.f29986w = m32934k(this.f29985v, mode);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z8, boolean z9) {
        boolean visible = super.setVisible(z8, z9);
        if (!this.f29988y) {
            if (z8) {
                if (z9) {
                    m32939f();
                }
                if (visible) {
                    start();
                    return visible;
                }
            } else if (visible) {
                stop();
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable, android.widget.MediaController.MediaPlayerControl
    public void start() {
        synchronized (this) {
            try {
                if (this.f29978o) {
                    return;
                }
                this.f29978o = true;
                m32941j(this.f29983t.m32927o());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        synchronized (this) {
            try {
                if (this.f29978o) {
                    this.f29978o = false;
                    m32931a();
                    this.f29983t.m32928p();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "GIF: size: %dx%d, frames: %d, error: %d", Integer.valueOf(this.f29983t.m32921i()), Integer.valueOf(this.f29983t.m32917e()), Integer.valueOf(this.f29983t.m32920h()), Integer.valueOf(this.f29983t.m32919g()));
    }

    C6927a(GifInfoHandle gifInfoHandle, C6927a c6927a, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, boolean z8) {
        this.f29978o = true;
        this.f29979p = Long.MIN_VALUE;
        this.f29980q = new Rect();
        this.f29981r = new Paint(6);
        this.f29984u = new ConcurrentLinkedQueue();
        C6933g c6933g = new C6933g(this);
        this.f29972A = c6933g;
        this.f29988y = z8;
        this.f29977n = scheduledThreadPoolExecutor == null ? C6929c.m32946a() : scheduledThreadPoolExecutor;
        this.f29983t = gifInfoHandle;
        Bitmap bitmap = null;
        if (c6927a != null) {
            synchronized (c6927a.f29983t) {
                try {
                    if (!c6927a.f29983t.m32923k() && c6927a.f29983t.m32917e() >= gifInfoHandle.m32917e() && c6927a.f29983t.m32921i() >= gifInfoHandle.m32921i()) {
                        c6927a.m32933i();
                        bitmap = c6927a.f29982s;
                        bitmap.eraseColor(0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (bitmap == null) {
            this.f29982s = Bitmap.createBitmap(gifInfoHandle.m32921i(), gifInfoHandle.m32917e(), Bitmap.Config.ARGB_8888);
        } else {
            this.f29982s = bitmap;
        }
        this.f29982s.setHasAlpha(!gifInfoHandle.m32922j());
        this.f29973B = new Rect(0, 0, gifInfoHandle.m32921i(), gifInfoHandle.m32917e());
        this.f29989z = new HandlerC6930d(this);
        c6933g.mo32942a();
        this.f29975D = gifInfoHandle.m32921i();
        this.f29976E = gifInfoHandle.m32917e();
    }
}
