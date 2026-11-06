package p203W4;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: W4.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2694j {

    /* JADX INFO: renamed from: W4.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private enum a implements Executor {
        INSTANCE;

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: a */
    public static Executor m12665a() {
        return a.INSTANCE;
    }

    /* JADX INFO: renamed from: b */
    public static Executor m12666b(Executor executor) {
        return new ExecutorC2695k(executor);
    }
}
