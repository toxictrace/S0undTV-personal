package p386p4;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: p4.N */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class ExecutorC6880N implements Executor {
    ExecutorC6880N() {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
