package p366n3;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: n3.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6719e {

    /* JADX INFO: renamed from: a */
    private static final Executor f29489a = new a();

    /* JADX INFO: renamed from: b */
    private static final Executor f29490b = new b();

    /* JADX INFO: renamed from: c */
    private static final Executor f29491c = new c();

    /* JADX INFO: renamed from: n3.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Executor {
        a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            AbstractC6726l.m32327x(runnable);
        }
    }

    /* JADX INFO: renamed from: n3.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements Executor {
        b() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            AbstractC6726l.m32326w(runnable);
        }
    }

    /* JADX INFO: renamed from: n3.e$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c implements Executor {
        c() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: a */
    public static Executor m32282a() {
        return f29491c;
    }

    /* JADX INFO: renamed from: b */
    public static Executor m32283b() {
        return f29489a;
    }
}
