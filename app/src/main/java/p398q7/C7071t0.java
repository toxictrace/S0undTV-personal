package p398q7;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p205W6.InterfaceC2721i;
import p443v7.AbstractC7630a;

/* JADX INFO: renamed from: q7.t0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7071t0 extends AbstractC7069s0 implements InterfaceC7020Y {

    /* JADX INFO: renamed from: q */
    private final Executor f30770q;

    public C7071t0(Executor executor) {
        this.f30770q = executor;
        AbstractC7630a.m35225a(mo33384j1());
    }

    /* JADX INFO: renamed from: k1 */
    private final void m33387k1(InterfaceC2721i interfaceC2721i, RejectedExecutionException rejectedExecutionException) {
        AbstractC6982E0.m33069c(interfaceC2721i, AbstractC7065q0.m33378a("The task was rejected", rejectedExecutionException));
    }

    /* JADX INFO: renamed from: l1 */
    private final ScheduledFuture m33388l1(ScheduledExecutorService scheduledExecutorService, Runnable runnable, InterfaceC2721i interfaceC2721i, long j8) {
        try {
            return scheduledExecutorService.schedule(runnable, j8, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e9) {
            m33387k1(interfaceC2721i, e9);
            return null;
        }
    }

    @Override // p398q7.InterfaceC7020Y
    /* JADX INFO: renamed from: O */
    public void mo33228O(long j8, InterfaceC7058n interfaceC7058n) {
        long j9;
        Executor executorMo33384j1 = mo33384j1();
        ScheduledFuture scheduledFutureM33388l1 = null;
        ScheduledExecutorService scheduledExecutorService = executorMo33384j1 instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorMo33384j1 : null;
        if (scheduledExecutorService != null) {
            j9 = j8;
            scheduledFutureM33388l1 = m33388l1(scheduledExecutorService, new RunnableC7009S0(this, interfaceC7058n), interfaceC7058n.getContext(), j9);
        } else {
            j9 = j8;
        }
        if (scheduledFutureM33388l1 != null) {
            AbstractC7066r.m33381c(interfaceC7058n, new C7054l(scheduledFutureM33388l1));
        } else {
            RunnableC7012U.f30707v.mo33228O(j9, interfaceC7058n);
        }
    }

    @Override // p398q7.InterfaceC7020Y
    /* JADX INFO: renamed from: Z */
    public InterfaceC7046h0 mo33214Z(long j8, Runnable runnable, InterfaceC2721i interfaceC2721i) {
        long j9;
        Runnable runnable2;
        InterfaceC2721i interfaceC2721i2;
        Executor executorMo33384j1 = mo33384j1();
        ScheduledFuture scheduledFutureM33388l1 = null;
        ScheduledExecutorService scheduledExecutorService = executorMo33384j1 instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorMo33384j1 : null;
        if (scheduledExecutorService != null) {
            j9 = j8;
            runnable2 = runnable;
            interfaceC2721i2 = interfaceC2721i;
            scheduledFutureM33388l1 = m33388l1(scheduledExecutorService, runnable2, interfaceC2721i2, j9);
        } else {
            j9 = j8;
            runnable2 = runnable;
            interfaceC2721i2 = interfaceC2721i;
        }
        return scheduledFutureM33388l1 != null ? new C7043g0(scheduledFutureM33388l1) : RunnableC7012U.f30707v.mo33214Z(j9, runnable2, interfaceC2721i2);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Executor executorMo33384j1 = mo33384j1();
        ExecutorService executorService = executorMo33384j1 instanceof ExecutorService ? (ExecutorService) executorMo33384j1 : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // p398q7.AbstractC6993K
    /* JADX INFO: renamed from: d1 */
    public void mo21992d1(InterfaceC2721i interfaceC2721i, Runnable runnable) {
        try {
            Executor executorMo33384j1 = mo33384j1();
            AbstractC7030c.m33249a();
            executorMo33384j1.execute(runnable);
        } catch (RejectedExecutionException e9) {
            AbstractC7030c.m33249a();
            m33387k1(interfaceC2721i, e9);
            C7040f0.m33278b().mo21992d1(interfaceC2721i, runnable);
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof C7071t0) && ((C7071t0) obj).mo33384j1() == mo33384j1();
    }

    public int hashCode() {
        return System.identityHashCode(mo33384j1());
    }

    @Override // p398q7.AbstractC7069s0
    /* JADX INFO: renamed from: j1 */
    public Executor mo33384j1() {
        return this.f30770q;
    }

    @Override // p398q7.AbstractC6993K
    public String toString() {
        return mo33384j1().toString();
    }
}
