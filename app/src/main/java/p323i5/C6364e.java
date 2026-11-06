package p323i5;

import android.os.SystemClock;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p058G3.AbstractC0703c;
import p058G3.EnumC0705e;
import p058G3.InterfaceC0708h;
import p058G3.InterfaceC0710j;
import p076I3.AbstractC1125l;
import p221Y4.C2969g;
import p252b5.AbstractC4258D;
import p252b5.AbstractC4291f0;
import p252b5.C4271Q;
import p332j5.C6486d;
import p386p4.C6896m;

/* JADX INFO: renamed from: i5.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6364e {

    /* JADX INFO: renamed from: a */
    private final double f28223a;

    /* JADX INFO: renamed from: b */
    private final double f28224b;

    /* JADX INFO: renamed from: c */
    private final long f28225c;

    /* JADX INFO: renamed from: d */
    private final long f28226d;

    /* JADX INFO: renamed from: e */
    private final int f28227e;

    /* JADX INFO: renamed from: f */
    private final BlockingQueue f28228f;

    /* JADX INFO: renamed from: g */
    private final ThreadPoolExecutor f28229g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC0708h f28230h;

    /* JADX INFO: renamed from: i */
    private final C4271Q f28231i;

    /* JADX INFO: renamed from: j */
    private int f28232j;

    /* JADX INFO: renamed from: k */
    private long f28233k;

    /* JADX INFO: renamed from: i5.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class b implements Runnable {

        /* JADX INFO: renamed from: n */
        private final AbstractC4258D f28234n;

        /* JADX INFO: renamed from: o */
        private final C6896m f28235o;

        @Override // java.lang.Runnable
        public void run() {
            C6364e.this.m31395n(this.f28234n, this.f28235o);
            C6364e.this.f28231i.m22452c();
            double dM31390g = C6364e.this.m31390g();
            C2969g.m13753f().m13754b("Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(dM31390g / 1000.0d)) + " s for report: " + this.f28234n.mo22398d());
            C6364e.m31396o(dM31390g);
        }

        private b(AbstractC4258D abstractC4258D, C6896m c6896m) {
            this.f28234n = abstractC4258D;
            this.f28235o = c6896m;
        }
    }

    C6364e(InterfaceC0708h interfaceC0708h, C6486d c6486d, C4271Q c4271q) {
        this(c6486d.f28631f, c6486d.f28632g, ((long) c6486d.f28633h) * 1000, interfaceC0708h, c4271q);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m31384a(C6364e c6364e, C6896m c6896m, boolean z8, AbstractC4258D abstractC4258D, Exception exc) {
        c6364e.getClass();
        if (exc != null) {
            c6896m.m32785c(exc);
            return;
        }
        if (z8) {
            c6364e.m31398j();
        }
        c6896m.m32786d(abstractC4258D);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m31385b(C6364e c6364e, CountDownLatch countDownLatch) {
        c6364e.getClass();
        try {
            AbstractC1125l.m5061a(c6364e.f28230h, EnumC0705e.HIGHEST);
        } catch (Exception unused) {
        }
        countDownLatch.countDown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public double m31390g() {
        return Math.min(3600000.0d, (60000.0d / this.f28223a) * Math.pow(this.f28224b, m31391h()));
    }

    /* JADX INFO: renamed from: h */
    private int m31391h() {
        if (this.f28233k == 0) {
            this.f28233k = m31394m();
        }
        int iM31394m = (int) ((m31394m() - this.f28233k) / this.f28225c);
        int iMin = m31393l() ? Math.min(100, this.f28232j + iM31394m) : Math.max(0, this.f28232j - iM31394m);
        if (this.f28232j != iMin) {
            this.f28232j = iMin;
            this.f28233k = m31394m();
        }
        return iMin;
    }

    /* JADX INFO: renamed from: k */
    private boolean m31392k() {
        return this.f28228f.size() < this.f28227e;
    }

    /* JADX INFO: renamed from: l */
    private boolean m31393l() {
        return this.f28228f.size() == this.f28227e;
    }

    /* JADX INFO: renamed from: m */
    private long m31394m() {
        return System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public void m31395n(final AbstractC4258D abstractC4258D, final C6896m c6896m) {
        C2969g.m13753f().m13754b("Sending report through Google DataTransport: " + abstractC4258D.mo22398d());
        final boolean z8 = SystemClock.elapsedRealtime() - this.f28226d < 2000;
        this.f28230h.mo3175b(AbstractC0703c.m3173g(abstractC4258D.mo22396b()), new InterfaceC0710j() { // from class: i5.c
            @Override // p058G3.InterfaceC0710j
            /* JADX INFO: renamed from: a */
            public final void mo3177a(Exception exc) {
                C6364e.m31384a(this.f28217a, c6896m, z8, abstractC4258D, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static void m31396o(double d9) {
        try {
            Thread.sleep((long) d9);
        } catch (InterruptedException unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    C6896m m31397i(AbstractC4258D abstractC4258D, boolean z8) {
        synchronized (this.f28228f) {
            try {
                C6896m c6896m = new C6896m();
                if (!z8) {
                    m31395n(abstractC4258D, c6896m);
                    return c6896m;
                }
                this.f28231i.m22451b();
                if (!m31392k()) {
                    m31391h();
                    C2969g.m13753f().m13754b("Dropping report due to queue being full: " + abstractC4258D.mo22398d());
                    this.f28231i.m22450a();
                    c6896m.m32786d(abstractC4258D);
                    return c6896m;
                }
                C2969g.m13753f().m13754b("Enqueueing report: " + abstractC4258D.mo22398d());
                C2969g.m13753f().m13754b("Queue size: " + this.f28228f.size());
                this.f28229g.execute(new b(abstractC4258D, c6896m));
                C2969g.m13753f().m13754b("Closing task for report: " + abstractC4258D.mo22398d());
                c6896m.m32786d(abstractC4258D);
                return c6896m;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public void m31398j() {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        new Thread(new Runnable() { // from class: i5.d
            @Override // java.lang.Runnable
            public final void run() {
                C6364e.m31385b(this.f28221n, countDownLatch);
            }
        }).start();
        AbstractC4291f0.m22496c(countDownLatch, 2L, TimeUnit.SECONDS);
    }

    C6364e(double d9, double d10, long j8, InterfaceC0708h interfaceC0708h, C4271Q c4271q) {
        this.f28223a = d9;
        this.f28224b = d10;
        this.f28225c = j8;
        this.f28230h = interfaceC0708h;
        this.f28231i = c4271q;
        this.f28226d = SystemClock.elapsedRealtime();
        int i8 = (int) d9;
        this.f28227e = i8;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i8);
        this.f28228f = arrayBlockingQueue;
        this.f28229g = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, arrayBlockingQueue);
        this.f28232j = 0;
        this.f28233k = 0L;
    }
}
