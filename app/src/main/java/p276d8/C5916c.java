package p276d8;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import p160R6.C2267A;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d8.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C5916c extends C5923f0 {

    /* JADX INFO: renamed from: i */
    private static final a f26410i = new a(null);

    /* JADX INFO: renamed from: j */
    private static final C5908W f26411j = new C5908W();

    /* JADX INFO: renamed from: k */
    private static C5916c f26412k;

    /* JADX INFO: renamed from: l */
    private static final ReentrantLock f26413l;

    /* JADX INFO: renamed from: m */
    private static final Condition f26414m;

    /* JADX INFO: renamed from: n */
    private static final long f26415n;

    /* JADX INFO: renamed from: o */
    private static final long f26416o;

    /* JADX INFO: renamed from: f */
    private int f26417f;

    /* JADX INFO: renamed from: g */
    public int f26418g = -1;

    /* JADX INFO: renamed from: h */
    private long f26419h;

    /* JADX INFO: renamed from: d8.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public final void m29712g(C5916c c5916c) {
            if (m29715d() == null) {
                m29718h(new C5916c());
                new b().start();
            }
            C5916c.m29704y(c5916c, 0L, 1, null);
            m29717f().m29619a(c5916c);
            if (c5916c.f26418g == 1) {
                m29714c().signal();
            }
        }

        /* JADX INFO: renamed from: b */
        public final C5916c m29713b() throws InterruptedException {
            C5916c c5916cM29620b = m29717f().m29620b();
            if (c5916cM29620b == null) {
                long jNanoTime = System.nanoTime();
                m29714c().await(C5916c.f26415n, TimeUnit.MILLISECONDS);
                if (m29717f().m29620b() != null || System.nanoTime() - jNanoTime < C5916c.f26416o) {
                    return null;
                }
                return m29715d();
            }
            long jM29709w = c5916cM29620b.m29709w(System.nanoTime());
            if (jM29709w > 0) {
                m29714c().await(jM29709w, TimeUnit.NANOSECONDS);
                return null;
            }
            m29717f().m29621e(c5916cM29620b);
            c5916cM29620b.f26417f = 2;
            return c5916cM29620b;
        }

        /* JADX INFO: renamed from: c */
        public final Condition m29714c() {
            return C5916c.f26414m;
        }

        /* JADX INFO: renamed from: d */
        public final C5916c m29715d() {
            return C5916c.f26412k;
        }

        /* JADX INFO: renamed from: e */
        public final ReentrantLock m29716e() {
            return C5916c.f26413l;
        }

        /* JADX INFO: renamed from: f */
        public final C5908W m29717f() {
            return C5916c.f26411j;
        }

        /* JADX INFO: renamed from: h */
        public final void m29718h(C5916c c5916c) {
            C5916c.f26412k = c5916c;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: d8.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b extends Thread {
        public b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    ReentrantLock reentrantLockM29716e = C5916c.f26410i.m29716e();
                    reentrantLockM29716e.lock();
                    try {
                        C5916c c5916cM29713b = C5916c.f26410i.m29713b();
                        if (c5916cM29713b == C5916c.f26410i.m29715d()) {
                            C5916c.f26410i.m29718h(null);
                            reentrantLockM29716e.unlock();
                            return;
                        } else {
                            C2267A c2267a = C2267A.f9604a;
                            reentrantLockM29716e.unlock();
                            if (c5916cM29713b != null) {
                                c5916cM29713b.mo8766z();
                            }
                        }
                    } catch (Throwable th) {
                        reentrantLockM29716e.unlock();
                        throw th;
                    }
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f26413l = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        AbstractC6232n.m31002d(conditionNewCondition, "newCondition(...)");
        f26414m = conditionNewCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f26415n = millis;
        f26416o = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m29704y(C5916c c5916c, long j8, int i8, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setTimeoutAt");
        }
        if ((i8 & 1) != 0) {
            j8 = System.nanoTime();
        }
        c5916c.m29710x(j8);
    }

    /* JADX INFO: renamed from: p */
    public final IOException m29705p(IOException iOException) {
        return mo11920v(iOException);
    }

    /* JADX INFO: renamed from: s */
    public final void m29706s() {
        long jMo29771h = mo29771h();
        boolean zMo29768e = mo29768e();
        if (jMo29771h != 0 || zMo29768e) {
            ReentrantLock reentrantLock = f26413l;
            reentrantLock.lock();
            try {
                if (this.f26417f != 0) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.f26417f = 1;
                f26410i.m29712g(this);
                C2267A c2267a = C2267A.f9604a;
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m29707t() {
        ReentrantLock reentrantLock = f26413l;
        reentrantLock.lock();
        try {
            int i8 = this.f26417f;
            this.f26417f = 0;
            if (i8 != 1) {
                return i8 == 2;
            }
            f26411j.m29621e(this);
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: u */
    public final long m29708u() {
        return this.f26419h;
    }

    /* JADX INFO: renamed from: v */
    protected IOException mo11920v(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* JADX INFO: renamed from: w */
    public final long m29709w(long j8) {
        return this.f26419h - j8;
    }

    /* JADX INFO: renamed from: x */
    public final void m29710x(long j8) {
        long jMo29771h = mo29771h();
        boolean zMo29768e = mo29768e();
        if (mo29771h() != 0 && mo29768e()) {
            this.f26419h = j8 + Math.min(jMo29771h, mo29766c() - j8);
        } else if (jMo29771h != 0) {
            this.f26419h = j8 + jMo29771h;
        } else {
            if (!zMo29768e) {
                throw new AssertionError();
            }
            this.f26419h = mo29766c();
        }
    }

    /* JADX INFO: renamed from: z */
    protected void mo8766z() {
    }
}
