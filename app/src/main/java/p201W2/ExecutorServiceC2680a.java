package p201W2;

import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import p045F.AbstractC0441f;

/* JADX INFO: renamed from: W2.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorServiceC2680a implements ExecutorService, AutoCloseable {

    /* JADX INFO: renamed from: o */
    private static final long f11268o = TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: p */
    private static volatile int f11269p;

    /* JADX INFO: renamed from: n */
    private final ExecutorService f11270n;

    /* JADX INFO: renamed from: W2.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final boolean f11271a;

        /* JADX INFO: renamed from: b */
        private int f11272b;

        /* JADX INFO: renamed from: c */
        private int f11273c;

        /* JADX INFO: renamed from: d */
        private ThreadFactory f11274d = new c();

        /* JADX INFO: renamed from: e */
        private e f11275e = e.f11291d;

        /* JADX INFO: renamed from: f */
        private String f11276f;

        /* JADX INFO: renamed from: g */
        private long f11277g;

        /* JADX INFO: renamed from: h */
        Function f11278h;

        /* JADX INFO: renamed from: W2.a$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a extends ThreadPoolExecutor implements AutoCloseable {
            a(int i8, int i9, long j8, TimeUnit timeUnit, BlockingQueue blockingQueue, ThreadFactory threadFactory) {
                super(i8, i9, j8, timeUnit, (BlockingQueue<Runnable>) blockingQueue, threadFactory);
            }

            @Override // java.lang.AutoCloseable
            public /* synthetic */ void close() {
                AbstractC0441f.m2032a(this);
            }

            @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                super.execute((Runnable) b.this.f11278h.apply(runnable));
            }
        }

        b(boolean z8) {
            this.f11271a = z8;
        }

        /* JADX INFO: renamed from: a */
        public ExecutorServiceC2680a m12658a() {
            b bVar;
            ThreadPoolExecutor threadPoolExecutor;
            if (TextUtils.isEmpty(this.f11276f)) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f11276f);
            }
            d dVar = new d(this.f11274d, this.f11276f, this.f11275e, this.f11271a);
            if (this.f11278h != null) {
                threadPoolExecutor = new a(this.f11272b, this.f11273c, this.f11277g, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), dVar);
                bVar = this;
            } else {
                bVar = this;
                threadPoolExecutor = new ThreadPoolExecutor(bVar.f11272b, bVar.f11273c, bVar.f11277g, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), dVar);
            }
            if (bVar.f11277g != 0) {
                threadPoolExecutor.allowCoreThreadTimeOut(true);
            }
            return new ExecutorServiceC2680a(threadPoolExecutor);
        }

        /* JADX INFO: renamed from: b */
        public b m12659b(String str) {
            this.f11276f = str;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m12660c(int i8) {
            this.f11272b = i8;
            this.f11273c = i8;
            return this;
        }
    }

    /* JADX INFO: renamed from: W2.a$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c implements ThreadFactory {

        /* JADX INFO: renamed from: W2.a$c$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a extends Thread {
            a(Runnable runnable) {
                super(runnable);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(9);
                super.run();
            }
        }

        private c() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new a(runnable);
        }
    }

    /* JADX INFO: renamed from: W2.a$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class d implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        private final ThreadFactory f11281a;

        /* JADX INFO: renamed from: b */
        private final String f11282b;

        /* JADX INFO: renamed from: c */
        final e f11283c;

        /* JADX INFO: renamed from: d */
        final boolean f11284d;

        /* JADX INFO: renamed from: e */
        private final AtomicInteger f11285e = new AtomicInteger();

        /* JADX INFO: renamed from: W2.a$d$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements Runnable {

            /* JADX INFO: renamed from: n */
            final /* synthetic */ Runnable f11286n;

            a(Runnable runnable) {
                this.f11286n = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (d.this.f11284d) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    this.f11286n.run();
                } catch (Throwable th) {
                    d.this.f11283c.mo12661a(th);
                }
            }
        }

        d(ThreadFactory threadFactory, String str, e eVar, boolean z8) {
            this.f11281a = threadFactory;
            this.f11282b = str;
            this.f11283c = eVar;
            this.f11284d = z8;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = this.f11281a.newThread(new a(runnable));
            threadNewThread.setName("glide-" + this.f11282b + "-thread-" + this.f11285e.getAndIncrement());
            return threadNewThread;
        }
    }

    ExecutorServiceC2680a(ExecutorService executorService) {
        this.f11270n = executorService;
    }

    /* JADX INFO: renamed from: J */
    public static b m12649J() {
        return new b(false).m12660c(m12653c()).m12659b("source");
    }

    /* JADX INFO: renamed from: O */
    public static ExecutorServiceC2680a m12650O() {
        return m12649J().m12658a();
    }

    /* JADX INFO: renamed from: V */
    public static ExecutorServiceC2680a m12651V() {
        return new ExecutorServiceC2680a(new ThreadPoolExecutor(0, Integer.MAX_VALUE, f11268o, TimeUnit.MILLISECONDS, new SynchronousQueue(), new d(new c(), "source-unlimited", e.f11291d, false)));
    }

    /* JADX INFO: renamed from: a */
    static int m12652a() {
        return m12653c() >= 4 ? 2 : 1;
    }

    /* JADX INFO: renamed from: c */
    public static int m12653c() {
        if (f11269p == 0) {
            f11269p = Math.min(4, AbstractC2682c.m12663a());
        }
        return f11269p;
    }

    /* JADX INFO: renamed from: k */
    public static b m12654k() {
        return new b(true).m12660c(m12652a()).m12659b("animation");
    }

    /* JADX INFO: renamed from: m */
    public static ExecutorServiceC2680a m12655m() {
        return m12654k().m12658a();
    }

    /* JADX INFO: renamed from: r */
    public static b m12656r() {
        return new b(true).m12660c(1).m12659b("disk-cache");
    }

    /* JADX INFO: renamed from: v */
    public static ExecutorServiceC2680a m12657v() {
        return m12656r().m12658a();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j8, TimeUnit timeUnit) {
        return this.f11270n.awaitTermination(j8, timeUnit);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        AbstractC0441f.m2032a(this);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f11270n.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection) {
        return this.f11270n.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection) {
        return this.f11270n.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f11270n.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f11270n.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f11270n.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        return this.f11270n.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable) {
        return this.f11270n.submit(runnable);
    }

    public String toString() {
        return this.f11270n.toString();
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection, long j8, TimeUnit timeUnit) {
        return this.f11270n.invokeAll(collection, j8, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection, long j8, TimeUnit timeUnit) {
        return this.f11270n.invokeAny(collection, j8, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable, Object obj) {
        return this.f11270n.submit(runnable, obj);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Callable callable) {
        return this.f11270n.submit(callable);
    }

    /* JADX INFO: renamed from: W2.a$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface e {

        /* JADX INFO: renamed from: a */
        public static final e f11288a = new a();

        /* JADX INFO: renamed from: b */
        public static final e f11289b;

        /* JADX INFO: renamed from: c */
        public static final e f11290c;

        /* JADX INFO: renamed from: d */
        public static final e f11291d;

        /* JADX INFO: renamed from: W2.a$e$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class b implements e {
            b() {
            }

            @Override // p201W2.ExecutorServiceC2680a.e
            /* JADX INFO: renamed from: a */
            public void mo12661a(Throwable th) {
                if (th == null || !Log.isLoggable("GlideExecutor", 6)) {
                    return;
                }
                Log.e("GlideExecutor", "Request threw uncaught throwable", th);
            }
        }

        /* JADX INFO: renamed from: W2.a$e$c */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class c implements e {
            c() {
            }

            @Override // p201W2.ExecutorServiceC2680a.e
            /* JADX INFO: renamed from: a */
            public void mo12661a(Throwable th) {
                if (th != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th);
                }
            }
        }

        static {
            b bVar = new b();
            f11289b = bVar;
            f11290c = new c();
            f11291d = bVar;
        }

        /* JADX INFO: renamed from: a */
        void mo12661a(Throwable th);

        /* JADX INFO: renamed from: W2.a$e$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements e {
            a() {
            }

            @Override // p201W2.ExecutorServiceC2680a.e
            /* JADX INFO: renamed from: a */
            public void mo12661a(Throwable th) {
            }
        }
    }
}
