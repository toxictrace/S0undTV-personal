package p208X0;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Handler;
import android.view.Choreographer;
import android.view.Choreographer$VsyncCallback;
import android.view.Display;
import android.view.Surface;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;

/* JADX INFO: renamed from: X0.C */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2732C {

    /* JADX INFO: renamed from: a */
    private final Context f11444a;

    /* JADX INFO: renamed from: b */
    private boolean f11445b;

    /* JADX INFO: renamed from: c */
    private c f11446c;

    /* JADX INFO: renamed from: d */
    private boolean f11447d;

    /* JADX INFO: renamed from: e */
    private Surface f11448e;

    /* JADX INFO: renamed from: f */
    private float f11449f;

    /* JADX INFO: renamed from: g */
    private float f11450g;

    /* JADX INFO: renamed from: h */
    private float f11451h = 1.0f;

    /* JADX INFO: renamed from: i */
    private int f11452i = 0;

    /* JADX INFO: renamed from: j */
    private long f11453j;

    /* JADX INFO: renamed from: k */
    private long f11454k;

    /* JADX INFO: renamed from: l */
    private long f11455l;

    /* JADX INFO: renamed from: m */
    private long f11456m;

    /* JADX INFO: renamed from: n */
    private long f11457n;

    /* JADX INFO: renamed from: o */
    private long f11458o;

    /* JADX INFO: renamed from: p */
    private long f11459p;

    /* JADX INFO: renamed from: q */
    private long f11460q;

    /* JADX INFO: renamed from: X0.C$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b {
        /* JADX INFO: renamed from: a */
        public static void m12864a(Surface surface, float f9) {
            try {
                surface.setFrameRate(f9, f9 == 0.0f ? 0 : 1);
            } catch (IllegalStateException e9) {
                AbstractC0172u.m609d("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e9);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X0.C$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static abstract class c implements DisplayManager.DisplayListener {

        /* JADX INFO: renamed from: n */
        final Choreographer f11461n;

        /* JADX INFO: renamed from: o */
        final DisplayManager f11462o;

        /* JADX INFO: renamed from: p */
        volatile long f11463p;

        /* JADX INFO: renamed from: q */
        volatile long f11464q;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static c m12866b(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            if (displayManager == null) {
                return null;
            }
            try {
                Choreographer choreographer = Choreographer.getInstance();
                return Build.VERSION.SDK_INT >= 33 ? new e(choreographer, displayManager) : new d(choreographer, displayManager);
            } catch (RuntimeException e9) {
                AbstractC0172u.m614i("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e9);
                return null;
            }
        }

        /* JADX INFO: renamed from: c */
        void mo12867c() {
            this.f11462o.registerDisplayListener(this, AbstractC0144e0.m318A());
        }

        /* JADX INFO: renamed from: d */
        void mo12868d() {
            this.f11462o.unregisterDisplayListener(this);
        }

        private c(Choreographer choreographer, DisplayManager displayManager) {
            this.f11461n = choreographer;
            this.f11462o = displayManager;
            this.f11463p = -9223372036854775807L;
            this.f11464q = -9223372036854775807L;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i8) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i8) {
        }
    }

    /* JADX INFO: renamed from: X0.C$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class d extends c implements Choreographer.FrameCallback {
        /* JADX INFO: renamed from: e */
        private static long m12869e(DisplayManager displayManager) {
            Display display = displayManager.getDisplay(0);
            if (display != null) {
                return (long) (1.0E9d / ((double) display.getRefreshRate()));
            }
            AbstractC0172u.m613h("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            return -9223372036854775807L;
        }

        @Override // p208X0.C2732C.c
        /* JADX INFO: renamed from: c */
        void mo12867c() {
            super.mo12867c();
            this.f11461n.removeFrameCallback(this);
            this.f11461n.postFrameCallback(this);
            this.f11464q = m12869e(this.f11462o);
        }

        @Override // p208X0.C2732C.c
        /* JADX INFO: renamed from: d */
        void mo12868d() {
            super.mo12868d();
            this.f11461n.removeFrameCallback(this);
            this.f11463p = -9223372036854775807L;
            this.f11464q = -9223372036854775807L;
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j8) {
            this.f11463p = j8;
            this.f11461n.removeFrameCallback(this);
            this.f11461n.postFrameCallbackDelayed(this, 500L);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i8) {
            if (i8 == 0) {
                this.f11461n.removeFrameCallback(this);
                this.f11461n.postFrameCallback(this);
                this.f11464q = m12869e(this.f11462o);
            }
        }

        private d(Choreographer choreographer, DisplayManager displayManager) {
            super(choreographer, displayManager);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X0.C$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class e extends c implements Choreographer$VsyncCallback {

        /* JADX INFO: renamed from: r */
        private final Handler f11465r;

        @Override // p208X0.C2732C.c
        /* JADX INFO: renamed from: c */
        void mo12867c() {
            super.mo12867c();
            this.f11461n.removeVsyncCallback(this);
            this.f11461n.postVsyncCallback(this);
        }

        @Override // p208X0.C2732C.c
        /* JADX INFO: renamed from: d */
        void mo12868d() {
            super.mo12868d();
            this.f11465r.removeCallbacksAndMessages(null);
            this.f11461n.removeVsyncCallback(this);
            this.f11463p = -9223372036854775807L;
            this.f11464q = -9223372036854775807L;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i8) {
            if (i8 == 0) {
                this.f11465r.removeCallbacksAndMessages(null);
                this.f11461n.removeVsyncCallback(this);
                this.f11461n.postVsyncCallback(this);
            }
        }

        public void onVsync(Choreographer.FrameData frameData) {
            this.f11463p = frameData.getFrameTimeNanos();
            Choreographer.FrameTimeline[] frameTimelines = frameData.getFrameTimelines();
            if (frameTimelines.length >= 2) {
                long expectedPresentationTimeNanos = frameTimelines[1].getExpectedPresentationTimeNanos() - frameTimelines[0].getExpectedPresentationTimeNanos();
                this.f11464q = expectedPresentationTimeNanos != 0 ? expectedPresentationTimeNanos : -9223372036854775807L;
            } else {
                this.f11464q = -9223372036854775807L;
            }
            this.f11465r.removeCallbacksAndMessages(null);
            this.f11465r.postDelayed(new Runnable() { // from class: X0.J
                @Override // java.lang.Runnable
                public final void run() {
                    C2732C.e eVar = this.f11466n;
                    eVar.f11461n.postVsyncCallback(eVar);
                }
            }, 500L);
        }

        private e(Choreographer choreographer, DisplayManager displayManager) {
            super(choreographer, displayManager);
            this.f11465r = AbstractC0144e0.m318A();
        }
    }

    public C2732C(Context context) {
        this.f11444a = context;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m12851b(long j8, long j9) {
        return Math.abs(j8 - j9) <= 20000000;
    }

    /* JADX INFO: renamed from: c */
    private void m12852c() {
        Surface surface;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.f11448e) == null || this.f11452i == Integer.MIN_VALUE || this.f11450g == 0.0f || !surface.isValid()) {
            return;
        }
        this.f11450g = 0.0f;
        b.m12864a(this.f11448e, 0.0f);
    }

    /* JADX INFO: renamed from: d */
    private long m12853d(long j8, long j9, long j10) {
        long j11;
        long j12 = j9 + (((j8 - j9) / j10) * j10);
        if (j8 <= j12) {
            j11 = j12 - j10;
        } else {
            j11 = j12;
            j12 += j10;
        }
        long j13 = j12 - j8;
        long j14 = j8 - j11;
        long jAbs = Math.abs(j13 - j14);
        if (jAbs < j10 / 2) {
            long j15 = j10 / 4;
            if (jAbs < j15) {
                long j16 = this.f11453j;
                if (j16 != 0) {
                    this.f11454k = j16;
                } else {
                    if (j13 < j14) {
                        j15 = -j15;
                    }
                    this.f11454k = j15;
                }
            } else {
                this.f11454k = 0L;
            }
        } else {
            this.f11454k = this.f11453j;
        }
        return j13 + this.f11454k < j14 ? j12 : j11;
    }

    /* JADX INFO: renamed from: j */
    private void m12854j() {
        this.f11458o = -1L;
        this.f11455l = -1L;
        this.f11457n = -9223372036854775807L;
        this.f11453j = 0L;
        this.f11454k = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0027  */
    /* JADX INFO: renamed from: m */
    private void m12855m(boolean z8) {
        Surface surface;
        float f9;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.f11448e) == null || this.f11452i == Integer.MIN_VALUE || !surface.isValid()) {
            return;
        }
        if (this.f11447d) {
            float f10 = this.f11449f;
            if (f10 != -1.0f) {
                f9 = f10 * this.f11451h;
            } else {
                f9 = 0.0f;
            }
        } else {
            f9 = 0.0f;
        }
        if (z8 || this.f11450g != f9) {
            this.f11450g = f9;
            b.m12864a(this.f11448e, f9);
        }
    }

    /* JADX INFO: renamed from: a */
    public long m12856a(long j8, long j9, long j10, long j11) {
        float f9;
        float f10;
        long j12 = this.f11457n;
        if (j9 != j12) {
            this.f11458o = this.f11455l;
            this.f11459p = this.f11456m;
            this.f11460q = j12;
            this.f11453j = this.f11454k;
        }
        long j13 = this.f11458o;
        if (j13 != -1) {
            if (j10 != -9223372036854775807L) {
                f9 = (j11 - j13) * j10;
                f10 = this.f11451h;
            } else {
                f9 = (j9 - this.f11460q) * 1000;
                f10 = this.f11451h;
            }
            long j14 = this.f11459p + ((long) (f9 / f10));
            if (m12851b(j8, j14)) {
                j8 = j14;
            } else {
                m12854j();
            }
        }
        this.f11455l = j11;
        this.f11456m = j8;
        this.f11457n = j9;
        c cVar = this.f11446c;
        if (cVar != null) {
            long j15 = cVar.f11463p;
            long j16 = this.f11446c.f11464q;
            if (j15 != -9223372036854775807L && j16 != -9223372036854775807L) {
                return m12853d(j8, j15, j16) - ((80 * j16) / 100);
            }
        }
        return j8;
    }

    /* JADX INFO: renamed from: e */
    public void m12857e(float f9) {
        this.f11451h = f9;
        m12855m(false);
    }

    /* JADX INFO: renamed from: f */
    public void m12858f() {
        m12854j();
    }

    /* JADX INFO: renamed from: g */
    public void m12859g() {
        this.f11447d = true;
        m12854j();
        if (!this.f11445b) {
            c cVarM12866b = c.m12866b(this.f11444a);
            this.f11446c = cVarM12866b;
            if (cVarM12866b != null) {
                cVarM12866b.getClass();
            }
            this.f11445b = true;
        }
        c cVar = this.f11446c;
        if (cVar != null) {
            cVar.mo12867c();
        }
        m12855m(false);
    }

    /* JADX INFO: renamed from: h */
    public void m12860h() {
        this.f11447d = false;
        c cVar = this.f11446c;
        if (cVar != null) {
            cVar.mo12868d();
        }
        m12852c();
    }

    /* JADX INFO: renamed from: i */
    public void m12861i(Surface surface) {
        if (this.f11448e == surface) {
            return;
        }
        m12852c();
        this.f11448e = surface;
        m12855m(true);
    }

    /* JADX INFO: renamed from: k */
    public void m12862k(int i8) {
        if (this.f11452i == i8) {
            return;
        }
        this.f11452i = i8;
        m12855m(true);
    }

    /* JADX INFO: renamed from: l */
    public void m12863l(float f9) {
        if (this.f11449f == f9) {
            return;
        }
        this.f11449f = f9;
        m12855m(false);
    }
}
