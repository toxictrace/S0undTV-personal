package p108M;

import android.os.Handler;
import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p126O.AbstractC1770h;
import p126O.InterfaceC1763a;

/* JADX INFO: renamed from: M.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1593k {

    /* JADX INFO: renamed from: M.k$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        private String f6870a;

        /* JADX INFO: renamed from: b */
        private int f6871b;

        /* JADX INFO: renamed from: M.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        private static class C8042a extends Thread {

            /* JADX INFO: renamed from: n */
            private final int f6872n;

            C8042a(Runnable runnable, String str, int i8) {
                super(runnable, str);
                this.f6872n = i8;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.f6872n);
                super.run();
            }
        }

        a(String str, int i8) {
            this.f6870a = str;
            this.f6871b = i8;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C8042a(runnable, this.f6870a, this.f6871b);
        }
    }

    /* JADX INFO: renamed from: M.k$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b implements Executor {

        /* JADX INFO: renamed from: n */
        private final Handler f6873n;

        b(Handler handler) {
            this.f6873n = (Handler) AbstractC1770h.m8443g(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.f6873n.post((Runnable) AbstractC1770h.m8443g(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f6873n + " is shutting down");
        }
    }

    /* JADX INFO: renamed from: M.k$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c implements Runnable {

        /* JADX INFO: renamed from: n */
        private Callable f6874n;

        /* JADX INFO: renamed from: o */
        private InterfaceC1763a f6875o;

        /* JADX INFO: renamed from: p */
        private Handler f6876p;

        /* JADX INFO: renamed from: M.k$c$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements Runnable {

            /* JADX INFO: renamed from: n */
            final /* synthetic */ InterfaceC1763a f6877n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ Object f6878o;

            a(InterfaceC1763a interfaceC1763a, Object obj) {
                this.f6877n = interfaceC1763a;
                this.f6878o = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f6877n.accept(this.f6878o);
            }
        }

        c(Handler handler, Callable callable, InterfaceC1763a interfaceC1763a) {
            this.f6874n = callable;
            this.f6875o = interfaceC1763a;
            this.f6876p = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object objCall;
            try {
                objCall = this.f6874n.call();
            } catch (Exception unused) {
                objCall = null;
            }
            this.f6876p.post(new a(this.f6875o, objCall));
        }
    }

    /* JADX INFO: renamed from: a */
    static ThreadPoolExecutor m7465a(String str, int i8, int i9) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i9, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i8));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    /* JADX INFO: renamed from: b */
    static Executor m7466b(Handler handler) {
        return new b(handler);
    }

    /* JADX INFO: renamed from: c */
    static void m7467c(Executor executor, Callable callable, InterfaceC1763a interfaceC1763a) {
        executor.execute(new c(AbstractC1584b.m7417a(), callable, interfaceC1763a));
    }

    /* JADX INFO: renamed from: d */
    static Object m7468d(ExecutorService executorService, Callable callable, int i8) throws InterruptedException {
        try {
            return executorService.submit(callable).get(i8, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e9) {
            throw e9;
        } catch (ExecutionException e10) {
            throw new RuntimeException(e10);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
