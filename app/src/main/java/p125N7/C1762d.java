package p125N7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import p098K7.AbstractC1489j;
import p098K7.AbstractC1492m;
import p160R6.C2267A;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: N7.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1762d {

    /* JADX INFO: renamed from: k */
    public static final b f7793k = new b(null);

    /* JADX INFO: renamed from: l */
    private static final Logger f7794l;

    /* JADX INFO: renamed from: m */
    public static final C1762d f7795m;

    /* JADX INFO: renamed from: a */
    private final a f7796a;

    /* JADX INFO: renamed from: b */
    private final Logger f7797b;

    /* JADX INFO: renamed from: c */
    private int f7798c;

    /* JADX INFO: renamed from: d */
    private boolean f7799d;

    /* JADX INFO: renamed from: e */
    private long f7800e;

    /* JADX INFO: renamed from: f */
    private int f7801f;

    /* JADX INFO: renamed from: g */
    private int f7802g;

    /* JADX INFO: renamed from: h */
    private final List f7803h;

    /* JADX INFO: renamed from: i */
    private final List f7804i;

    /* JADX INFO: renamed from: j */
    private final Runnable f7805j;

    /* JADX INFO: renamed from: N7.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo8424a(C1762d c1762d, long j8);

        /* JADX INFO: renamed from: b */
        long mo8425b();

        /* JADX INFO: renamed from: c */
        BlockingQueue mo8426c(BlockingQueue blockingQueue);

        /* JADX INFO: renamed from: d */
        void mo8427d(C1762d c1762d, Runnable runnable);

        /* JADX INFO: renamed from: e */
        void mo8428e(C1762d c1762d);
    }

    /* JADX INFO: renamed from: N7.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: N7.d$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c implements a {

        /* JADX INFO: renamed from: a */
        private final ThreadPoolExecutor f7806a;

        public c(ThreadFactory threadFactory) {
            AbstractC6232n.m31003e(threadFactory, "threadFactory");
            this.f7806a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
        }

        @Override // p125N7.C1762d.a
        /* JADX INFO: renamed from: a */
        public void mo8424a(C1762d c1762d, long j8) throws InterruptedException {
            AbstractC6232n.m31003e(c1762d, "taskRunner");
            if (AbstractC1492m.f6149b && !Thread.holdsLock(c1762d)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + c1762d);
            }
            if (j8 > 0) {
                long j9 = j8 / 1000000;
                long j10 = j8 - (1000000 * j9);
                if (j9 > 0 || j8 > 0) {
                    c1762d.wait(j9, (int) j10);
                }
            }
        }

        @Override // p125N7.C1762d.a
        /* JADX INFO: renamed from: b */
        public long mo8425b() {
            return System.nanoTime();
        }

        @Override // p125N7.C1762d.a
        /* JADX INFO: renamed from: c */
        public BlockingQueue mo8426c(BlockingQueue blockingQueue) {
            AbstractC6232n.m31003e(blockingQueue, "queue");
            return blockingQueue;
        }

        @Override // p125N7.C1762d.a
        /* JADX INFO: renamed from: d */
        public void mo8427d(C1762d c1762d, Runnable runnable) {
            AbstractC6232n.m31003e(c1762d, "taskRunner");
            AbstractC6232n.m31003e(runnable, "runnable");
            this.f7806a.execute(runnable);
        }

        @Override // p125N7.C1762d.a
        /* JADX INFO: renamed from: e */
        public void mo8428e(C1762d c1762d) {
            AbstractC6232n.m31003e(c1762d, "taskRunner");
            c1762d.notify();
        }
    }

    /* JADX INFO: renamed from: N7.d$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC1759a abstractC1759aM8418e;
            long jMo8425b;
            AbstractC1759a abstractC1759aM8418e2;
            C1762d c1762d = C1762d.this;
            synchronized (c1762d) {
                c1762d.f7802g++;
                abstractC1759aM8418e = c1762d.m8418e();
            }
            if (abstractC1759aM8418e == null) {
                return;
            }
            Thread threadCurrentThread = Thread.currentThread();
            String name = threadCurrentThread.getName();
            while (true) {
                try {
                    threadCurrentThread.setName(abstractC1759aM8418e.m8387d());
                    Logger loggerM8421i = C1762d.this.m8421i();
                    C1761c c1761cM8389f = abstractC1759aM8418e.m8389f();
                    AbstractC6232n.m31000b(c1761cM8389f);
                    boolean zIsLoggable = loggerM8421i.isLoggable(Level.FINE);
                    if (zIsLoggable) {
                        jMo8425b = c1761cM8389f.m8405j().m8420h().mo8425b();
                        AbstractC1760b.m8394c(loggerM8421i, abstractC1759aM8418e, c1761cM8389f, "starting");
                    } else {
                        jMo8425b = -1;
                    }
                    try {
                        long jMo7941h = abstractC1759aM8418e.mo7941h();
                        if (zIsLoggable) {
                            AbstractC1760b.m8394c(loggerM8421i, abstractC1759aM8418e, c1761cM8389f, "finished run in " + AbstractC1760b.m8393b(c1761cM8389f.m8405j().m8420h().mo8425b() - jMo8425b));
                        }
                        C1762d c1762d2 = C1762d.this;
                        synchronized (c1762d2) {
                            c1762d2.m8415d(abstractC1759aM8418e, jMo7941h, true);
                            abstractC1759aM8418e2 = c1762d2.m8418e();
                        }
                        if (abstractC1759aM8418e2 == null) {
                            threadCurrentThread.setName(name);
                            return;
                        }
                        abstractC1759aM8418e = abstractC1759aM8418e2;
                    } catch (Throwable th) {
                        if (zIsLoggable) {
                            AbstractC1760b.m8394c(loggerM8421i, abstractC1759aM8418e, c1761cM8389f, "failed a run in " + AbstractC1760b.m8393b(c1761cM8389f.m8405j().m8420h().mo8425b() - jMo8425b));
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    try {
                        C1762d c1762d3 = C1762d.this;
                        synchronized (c1762d3) {
                            c1762d3.m8415d(abstractC1759aM8418e, -1L, false);
                            C2267A c2267a = C2267A.f9604a;
                            if (!(th2 instanceof InterruptedException)) {
                                throw th2;
                            }
                            Thread.currentThread().interrupt();
                            threadCurrentThread.setName(name);
                            return;
                        }
                    } catch (Throwable th3) {
                        threadCurrentThread.setName(name);
                        throw th3;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Logger logger = Logger.getLogger(C1762d.class.getName());
        AbstractC6232n.m31002d(logger, "getLogger(...)");
        f7794l = logger;
        f7795m = new C1762d(new c(AbstractC1492m.m6962q(AbstractC1492m.f6150c + " TaskRunner", true)), 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0);
    }

    public C1762d(a aVar, Logger logger) {
        AbstractC6232n.m31003e(aVar, "backend");
        AbstractC6232n.m31003e(logger, "logger");
        this.f7796a = aVar;
        this.f7797b = logger;
        this.f7798c = 10000;
        this.f7803h = new ArrayList();
        this.f7804i = new ArrayList();
        this.f7805j = new d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final void m8415d(AbstractC1759a abstractC1759a, long j8, boolean z8) {
        if (AbstractC1492m.f6149b && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        C1761c c1761cM8389f = abstractC1759a.m8389f();
        AbstractC6232n.m31000b(c1761cM8389f);
        if (c1761cM8389f.m8400e() != abstractC1759a) {
            throw new IllegalStateException("Check failed.");
        }
        boolean zM8401f = c1761cM8389f.m8401f();
        c1761cM8389f.m8410p(false);
        c1761cM8389f.m8409o(null);
        this.f7803h.remove(c1761cM8389f);
        if (j8 != -1 && !zM8401f && !c1761cM8389f.m8404i()) {
            c1761cM8389f.m8408n(abstractC1759a, j8, true);
        }
        if (c1761cM8389f.m8402g().isEmpty()) {
            return;
        }
        this.f7804i.add(c1761cM8389f);
        if (z8) {
            return;
        }
        m8417l();
    }

    /* JADX INFO: renamed from: f */
    private final void m8416f(AbstractC1759a abstractC1759a) {
        if (AbstractC1492m.f6149b && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        abstractC1759a.m8391i(-1L);
        C1761c c1761cM8389f = abstractC1759a.m8389f();
        AbstractC6232n.m31000b(c1761cM8389f);
        c1761cM8389f.m8402g().remove(abstractC1759a);
        this.f7804i.remove(c1761cM8389f);
        c1761cM8389f.m8409o(abstractC1759a);
        this.f7803h.add(c1761cM8389f);
    }

    /* JADX INFO: renamed from: l */
    private final void m8417l() {
        if (!AbstractC1492m.f6149b || Thread.holdsLock(this)) {
            int i8 = this.f7801f;
            if (i8 > this.f7802g) {
                return;
            }
            this.f7801f = i8 + 1;
            this.f7796a.mo8427d(this, this.f7805j);
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC1759a m8418e() {
        boolean z8;
        if (AbstractC1492m.f6149b && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        while (!this.f7804i.isEmpty()) {
            long jMo8425b = this.f7796a.mo8425b();
            Iterator it = this.f7804i.iterator();
            long jMin = Long.MAX_VALUE;
            AbstractC1759a abstractC1759a = null;
            while (true) {
                if (!it.hasNext()) {
                    z8 = false;
                    break;
                }
                AbstractC1759a abstractC1759a2 = (AbstractC1759a) ((C1761c) it.next()).m8402g().get(0);
                long jMax = Math.max(0L, abstractC1759a2.m8388e() - jMo8425b);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (abstractC1759a != null) {
                        z8 = true;
                        break;
                    }
                    abstractC1759a = abstractC1759a2;
                }
            }
            if (abstractC1759a != null) {
                m8416f(abstractC1759a);
                if (z8 || (!this.f7799d && !this.f7804i.isEmpty())) {
                    m8417l();
                }
                return abstractC1759a;
            }
            if (this.f7799d) {
                if (jMin < this.f7800e - jMo8425b) {
                    this.f7796a.mo8428e(this);
                }
                return null;
            }
            this.f7799d = true;
            this.f7800e = jMo8425b + jMin;
            try {
                try {
                    this.f7796a.mo8424a(this, jMin);
                } catch (InterruptedException unused) {
                    m8419g();
                }
                this.f7799d = false;
            } catch (Throwable th) {
                this.f7799d = false;
                throw th;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final void m8419g() {
        if (AbstractC1492m.f6149b && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        int size = this.f7803h.size();
        while (true) {
            size--;
            if (-1 >= size) {
                break;
            } else {
                ((C1761c) this.f7803h.get(size)).m8398b();
            }
        }
        for (int size2 = this.f7804i.size() - 1; -1 < size2; size2--) {
            C1761c c1761c = (C1761c) this.f7804i.get(size2);
            c1761c.m8398b();
            if (c1761c.m8402g().isEmpty()) {
                this.f7804i.remove(size2);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final a m8420h() {
        return this.f7796a;
    }

    /* JADX INFO: renamed from: i */
    public final Logger m8421i() {
        return this.f7797b;
    }

    /* JADX INFO: renamed from: j */
    public final void m8422j(C1761c c1761c) {
        AbstractC6232n.m31003e(c1761c, "taskQueue");
        if (AbstractC1492m.f6149b && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        if (c1761c.m8400e() == null) {
            if (c1761c.m8402g().isEmpty()) {
                this.f7804i.remove(c1761c);
            } else {
                AbstractC1489j.m6920a(this.f7804i, c1761c);
            }
        }
        if (this.f7799d) {
            this.f7796a.mo8428e(this);
        } else {
            m8417l();
        }
    }

    /* JADX INFO: renamed from: k */
    public final C1761c m8423k() {
        int i8;
        synchronized (this) {
            i8 = this.f7798c;
            this.f7798c = i8 + 1;
        }
        StringBuilder sb = new StringBuilder();
        sb.append('Q');
        sb.append(i8);
        return new C1761c(this, sb.toString());
    }

    public /* synthetic */ C1762d(a aVar, Logger logger, int i8, AbstractC6226h abstractC6226h) {
        this(aVar, (i8 & 2) != 0 ? f7794l : logger);
    }
}
