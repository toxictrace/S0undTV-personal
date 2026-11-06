package p076I3;

import java.util.concurrent.Executor;
import p112M3.AbstractC1604a;

/* JADX INFO: renamed from: I3.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class ExecutorC1127n implements Executor {

    /* JADX INFO: renamed from: n */
    private final Executor f4501n;

    /* JADX INFO: renamed from: I3.n$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a implements Runnable {

        /* JADX INFO: renamed from: n */
        private final Runnable f4502n;

        a(Runnable runnable) {
            this.f4502n = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f4502n.run();
            } catch (Exception e9) {
                AbstractC1604a.m7516d("Executor", "Background execution failure.", e9);
            }
        }
    }

    ExecutorC1127n(Executor executor) {
        this.f4501n = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f4501n.execute(new a(runnable));
    }
}
