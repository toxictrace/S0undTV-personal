package p252b5;

import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import p221Y4.C2969g;

/* JADX INFO: renamed from: b5.I */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4263I {

    /* JADX INFO: renamed from: b5.I$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f19987a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AtomicLong f19988b;

        /* JADX INFO: renamed from: b5.I$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class C8109a extends AbstractRunnableC4288e {

            /* JADX INFO: renamed from: n */
            final /* synthetic */ Runnable f19989n;

            C8109a(Runnable runnable) {
                this.f19989n = runnable;
            }

            @Override // p252b5.AbstractRunnableC4288e
            /* JADX INFO: renamed from: a */
            public void mo22420a() {
                this.f19989n.run();
            }
        }

        a(String str, AtomicLong atomicLong) {
            this.f19987a = str;
            this.f19988b = atomicLong;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(new C8109a(runnable));
            threadNewThread.setName(this.f19987a + this.f19988b.getAndIncrement());
            return threadNewThread;
        }
    }

    /* JADX INFO: renamed from: b5.I$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends AbstractRunnableC4288e {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ String f19991n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ ExecutorService f19992o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ long f19993p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ TimeUnit f19994q;

        b(String str, ExecutorService executorService, long j8, TimeUnit timeUnit) {
            this.f19991n = str;
            this.f19992o = executorService;
            this.f19993p = j8;
            this.f19994q = timeUnit;
        }

        @Override // p252b5.AbstractRunnableC4288e
        /* JADX INFO: renamed from: a */
        public void mo22420a() {
            try {
                C2969g.m13753f().m13754b("Executing shutdown hook for " + this.f19991n);
                this.f19992o.shutdown();
                if (this.f19992o.awaitTermination(this.f19993p, this.f19994q)) {
                    return;
                }
                C2969g.m13753f().m13754b(this.f19991n + " did not shut down in the allocated time. Requesting immediate shutdown.");
                this.f19992o.shutdownNow();
            } catch (InterruptedException unused) {
                C2969g.m13753f().m13754b(String.format(Locale.US, "Interrupted while waiting for %s to shut down. Requesting immediate shutdown.", this.f19991n));
                this.f19992o.shutdownNow();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m22415a(String str, ExecutorService executorService) {
        m22416b(str, executorService, 2L, TimeUnit.SECONDS);
    }

    /* JADX INFO: renamed from: b */
    private static void m22416b(String str, ExecutorService executorService, long j8, TimeUnit timeUnit) {
        Runtime.getRuntime().addShutdownHook(new Thread(new b(str, executorService, j8, timeUnit), "Crashlytics Shutdown Hook for " + str));
    }

    /* JADX INFO: renamed from: c */
    public static ExecutorService m22417c(String str) {
        ExecutorService executorServiceM22419e = m22419e(m22418d(str), new ThreadPoolExecutor.DiscardPolicy());
        m22415a(str, executorServiceM22419e);
        return executorServiceM22419e;
    }

    /* JADX INFO: renamed from: d */
    public static ThreadFactory m22418d(String str) {
        return new a(str, new AtomicLong(1L));
    }

    /* JADX INFO: renamed from: e */
    private static ExecutorService m22419e(ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        return Executors.unconfigurableExecutorService(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadFactory, rejectedExecutionHandler));
    }
}
