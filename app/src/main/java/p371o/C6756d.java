package p371o;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: o.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6756d extends AbstractC6757e {

    /* JADX INFO: renamed from: a */
    private final Object f29576a = new Object();

    /* JADX INFO: renamed from: b */
    private final ExecutorService f29577b = Executors.newFixedThreadPool(4, new a());

    /* JADX INFO: renamed from: c */
    private volatile Handler f29578c;

    /* JADX INFO: renamed from: o.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        private final AtomicInteger f29579a = new AtomicInteger(0);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("arch_disk_io_" + this.f29579a.getAndIncrement());
            return thread;
        }
    }

    /* JADX INFO: renamed from: o.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b {
        /* JADX INFO: renamed from: a */
        public static Handler m32399a(Looper looper) {
            return Handler.createAsync(looper);
        }
    }

    /* JADX INFO: renamed from: d */
    private static Handler m32398d(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return b.m32399a(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }

    @Override // p371o.AbstractC6757e
    /* JADX INFO: renamed from: a */
    public void mo32395a(Runnable runnable) {
        this.f29577b.execute(runnable);
    }

    @Override // p371o.AbstractC6757e
    /* JADX INFO: renamed from: b */
    public boolean mo32396b() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    @Override // p371o.AbstractC6757e
    /* JADX INFO: renamed from: c */
    public void mo32397c(Runnable runnable) {
        if (this.f29578c == null) {
            synchronized (this.f29576a) {
                try {
                    if (this.f29578c == null) {
                        this.f29578c = m32398d(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f29578c.post(runnable);
    }
}
