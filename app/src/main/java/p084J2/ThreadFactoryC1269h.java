package p084J2;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: J2.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class ThreadFactoryC1269h implements ThreadFactory {

    /* JADX INFO: renamed from: d */
    private static final AtomicInteger f5060d = new AtomicInteger(1);

    /* JADX INFO: renamed from: a */
    private final ThreadGroup f5061a;

    /* JADX INFO: renamed from: b */
    private final AtomicInteger f5062b = new AtomicInteger(1);

    /* JADX INFO: renamed from: c */
    private final String f5063c;

    public ThreadFactoryC1269h() {
        SecurityManager securityManager = System.getSecurityManager();
        this.f5061a = securityManager == null ? Thread.currentThread().getThreadGroup() : securityManager.getThreadGroup();
        this.f5063c = "lottie-" + f5060d.getAndIncrement() + "-thread-";
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.f5061a, runnable, this.f5063c + this.f5062b.getAndIncrement(), 0L);
        thread.setDaemon(false);
        thread.setPriority(10);
        return thread;
    }
}
