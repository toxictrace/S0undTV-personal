package p155R1;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import p160R6.C2267A;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: R1.M */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC2214M implements Executor {

    /* JADX INFO: renamed from: n */
    private final Executor f9339n;

    /* JADX INFO: renamed from: o */
    private final ArrayDeque f9340o;

    /* JADX INFO: renamed from: p */
    private Runnable f9341p;

    /* JADX INFO: renamed from: q */
    private final Object f9342q;

    public ExecutorC2214M(Executor executor) {
        AbstractC6232n.m31003e(executor, "executor");
        this.f9339n = executor;
        this.f9340o = new ArrayDeque();
        this.f9342q = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m10421c(Runnable runnable, ExecutorC2214M executorC2214M) {
        try {
            runnable.run();
        } finally {
            executorC2214M.m10422d();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m10422d() {
        synchronized (this.f9342q) {
            try {
                Object objPoll = this.f9340o.poll();
                Runnable runnable = (Runnable) objPoll;
                this.f9341p = runnable;
                if (objPoll != null) {
                    this.f9339n.execute(runnable);
                }
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(final Runnable runnable) {
        AbstractC6232n.m31003e(runnable, "command");
        synchronized (this.f9342q) {
            try {
                this.f9340o.offer(new Runnable() { // from class: R1.L
                    @Override // java.lang.Runnable
                    public final void run() {
                        ExecutorC2214M.m10421c(runnable, this);
                    }
                });
                if (this.f9341p == null) {
                    m10422d();
                }
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
