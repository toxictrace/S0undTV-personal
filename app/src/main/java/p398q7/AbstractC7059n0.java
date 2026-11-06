package p398q7;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: q7.n0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7059n0 extends AbstractC7055l0 {
    /* JADX INFO: renamed from: v1 */
    protected abstract Thread mo33215v1();

    /* JADX INFO: renamed from: w1 */
    protected void mo33216w1(long j8, AbstractC7057m0.c cVar) {
        RunnableC7012U.f30707v.m33324K1(j8, cVar);
    }

    /* JADX INFO: renamed from: x1 */
    protected final void m33340x1() {
        Thread threadMo33215v1 = mo33215v1();
        if (Thread.currentThread() != threadMo33215v1) {
            AbstractC7030c.m33249a();
            LockSupport.unpark(threadMo33215v1);
        }
    }
}
