package p176T4;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: T4.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class ExecutorC2460d implements Executor {

    /* JADX INFO: renamed from: n */
    static final /* synthetic */ ExecutorC2460d f10407n = new ExecutorC2460d();

    private /* synthetic */ ExecutorC2460d() {
    }

    @Override // java.util.concurrent.Executor
    public final /* synthetic */ void execute(Runnable runnable) {
        runnable.run();
    }
}
