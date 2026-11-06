package p398q7;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: q7.u0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7073u0 {
    /* JADX INFO: renamed from: a */
    public static final Executor m33389a(AbstractC6993K abstractC6993K) {
        Executor executorMo33384j1;
        AbstractC7069s0 abstractC7069s0 = abstractC6993K instanceof AbstractC7069s0 ? (AbstractC7069s0) abstractC6993K : null;
        return (abstractC7069s0 == null || (executorMo33384j1 = abstractC7069s0.mo33384j1()) == null) ? new ExecutorC7037e0(abstractC6993K) : executorMo33384j1;
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC6993K m33390b(Executor executor) {
        AbstractC6993K abstractC6993K;
        ExecutorC7037e0 executorC7037e0 = executor instanceof ExecutorC7037e0 ? (ExecutorC7037e0) executor : null;
        return (executorC7037e0 == null || (abstractC6993K = executorC7037e0.f30730n) == null) ? new C7071t0(executor) : abstractC6993K;
    }
}
