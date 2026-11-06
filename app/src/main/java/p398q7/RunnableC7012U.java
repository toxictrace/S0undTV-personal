package p398q7;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import p205W6.InterfaceC2721i;
import p305g7.AbstractC6232n;
import p352l7.AbstractC6584d;

/* JADX INFO: renamed from: q7.U */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC7012U extends AbstractC7057m0 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: v */
    public static final RunnableC7012U f30707v;

    /* JADX INFO: renamed from: w */
    private static final long f30708w;

    static {
        Long l8;
        RunnableC7012U runnableC7012U = new RunnableC7012U();
        f30707v = runnableC7012U;
        AbstractC7055l0.m33299p1(runnableC7012U, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l8 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l8 = 1000L;
        }
        f30708w = timeUnit.toNanos(l8.longValue());
    }

    private RunnableC7012U() {
    }

    /* JADX INFO: renamed from: P1 */
    private final synchronized void m33207P1() {
        if (m33210S1()) {
            debugStatus = 3;
            m33323J1();
            AbstractC6232n.m31001c(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    /* JADX INFO: renamed from: Q1 */
    private final synchronized Thread m33208Q1() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setContextClassLoader(f30707v.getClass().getClassLoader());
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    /* JADX INFO: renamed from: R1 */
    private final boolean m33209R1() {
        return debugStatus == 4;
    }

    /* JADX INFO: renamed from: S1 */
    private final boolean m33210S1() {
        int i8 = debugStatus;
        return i8 == 2 || i8 == 3;
    }

    /* JADX INFO: renamed from: T1 */
    private final synchronized boolean m33211T1() {
        if (m33210S1()) {
            return false;
        }
        debugStatus = 1;
        AbstractC6232n.m31001c(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return true;
    }

    /* JADX INFO: renamed from: U1 */
    private final void m33212U1() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // p398q7.AbstractC7057m0
    /* JADX INFO: renamed from: B1 */
    public void mo33213B1(Runnable runnable) {
        if (m33209R1()) {
            m33212U1();
        }
        super.mo33213B1(runnable);
    }

    @Override // p398q7.AbstractC7057m0, p398q7.InterfaceC7020Y
    /* JADX INFO: renamed from: Z */
    public InterfaceC7046h0 mo33214Z(long j8, Runnable runnable, InterfaceC2721i interfaceC2721i) {
        return m33325M1(j8, runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zM33322H1;
        C7021Y0.f30711a.m33233d(this);
        AbstractC7030c.m33249a();
        try {
            if (!m33211T1()) {
                if (zM33322H1) {
                    return;
                } else {
                    return;
                }
            }
            long j8 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jMo33306s1 = mo33306s1();
                if (jMo33306s1 == Long.MAX_VALUE) {
                    AbstractC7030c.m33249a();
                    long jNanoTime = System.nanoTime();
                    if (j8 == Long.MAX_VALUE) {
                        j8 = f30708w + jNanoTime;
                    }
                    long j9 = j8 - jNanoTime;
                    if (j9 <= 0) {
                        if (zM33322H1) {
                            return;
                        } else {
                            return;
                        }
                    }
                    jMo33306s1 = AbstractC6584d.m32091e(jMo33306s1, j9);
                } else {
                    j8 = Long.MAX_VALUE;
                }
                if (jMo33306s1 > 0) {
                    if (m33210S1()) {
                        if (zM33322H1) {
                            return;
                        } else {
                            return;
                        }
                    } else {
                        AbstractC7030c.m33249a();
                        LockSupport.parkNanos(this, jMo33306s1);
                    }
                }
            }
        } finally {
            _thread = null;
            m33207P1();
            AbstractC7030c.m33249a();
            if (!m33322H1()) {
                mo33215v1();
            }
        }
    }

    @Override // p398q7.AbstractC7057m0, p398q7.AbstractC7055l0
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // p398q7.AbstractC6993K
    public String toString() {
        return "DefaultExecutor";
    }

    @Override // p398q7.AbstractC7059n0
    /* JADX INFO: renamed from: v1 */
    protected Thread mo33215v1() {
        Thread thread = _thread;
        return thread == null ? m33208Q1() : thread;
    }

    @Override // p398q7.AbstractC7059n0
    /* JADX INFO: renamed from: w1 */
    protected void mo33216w1(long j8, AbstractC7057m0.c cVar) {
        m33212U1();
    }
}
