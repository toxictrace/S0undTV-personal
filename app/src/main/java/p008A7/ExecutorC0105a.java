package p008A7;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: A7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class ExecutorC0105a implements Executor {

    /* JADX INFO: renamed from: n */
    public static final ExecutorC0105a f278n = new ExecutorC0105a();

    private ExecutorC0105a() {
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
