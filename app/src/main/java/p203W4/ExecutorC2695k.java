package p203W4;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Logger;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: W4.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class ExecutorC2695k implements Executor {

    /* JADX INFO: renamed from: s */
    private static final Logger f11310s = Logger.getLogger(ExecutorC2695k.class.getName());

    /* JADX INFO: renamed from: n */
    private final Executor f11311n;

    /* JADX INFO: renamed from: o */
    private final Deque f11312o = new ArrayDeque();

    /* JADX INFO: renamed from: p */
    private c f11313p = c.IDLE;

    /* JADX INFO: renamed from: q */
    private long f11314q = 0;

    /* JADX INFO: renamed from: r */
    private final b f11315r = new b(this, null);

    /* JADX INFO: renamed from: W4.k$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Runnable {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Runnable f11316n;

        a(Runnable runnable) {
            this.f11316n = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11316n.run();
        }

        public String toString() {
            return this.f11316n.toString();
        }
    }

    /* JADX INFO: renamed from: W4.k$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class b implements Runnable {

        /* JADX INFO: renamed from: n */
        Runnable f11318n;

        private b() {
        }

        /* JADX WARN: Code duplicated, block: B:46:0x003d A[SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
        
            if (r1 == false) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x004e, code lost:
        
            r1 = r1 | java.lang.Thread.interrupted();
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0050, code lost:
        
            r8.f11318n.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x005c, code lost:
        
            r3 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x005d, code lost:
        
            p203W4.ExecutorC2695k.f11310s.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + r8.f11318n, (java.lang.Throwable) r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x007a, code lost:
        
            r8.f11318n = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x007c, code lost:
        
            throw r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:?, code lost:
        
            return;
         */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void m12673a() {
            /*
                r8 = this;
                r0 = 0
                r1 = r0
            L2:
                W4.k r2 = p203W4.ExecutorC2695k.this     // Catch: java.lang.Throwable -> L58
                java.util.Deque r2 = p203W4.ExecutorC2695k.m12668a(r2)     // Catch: java.lang.Throwable -> L58
                monitor-enter(r2)     // Catch: java.lang.Throwable -> L58
                if (r0 != 0) goto L2d
                W4.k r0 = p203W4.ExecutorC2695k.this     // Catch: java.lang.Throwable -> L20
                W4.k$c r0 = p203W4.ExecutorC2695k.m12669c(r0)     // Catch: java.lang.Throwable -> L20
                W4.k$c r3 = p203W4.ExecutorC2695k.c.RUNNING     // Catch: java.lang.Throwable -> L20
                if (r0 != r3) goto L22
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
                if (r1 == 0) goto L48
            L18:
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                r0.interrupt()
                goto L48
            L20:
                r0 = move-exception
                goto L7d
            L22:
                W4.k r0 = p203W4.ExecutorC2695k.this     // Catch: java.lang.Throwable -> L20
                p203W4.ExecutorC2695k.m12671e(r0)     // Catch: java.lang.Throwable -> L20
                W4.k r0 = p203W4.ExecutorC2695k.this     // Catch: java.lang.Throwable -> L20
                p203W4.ExecutorC2695k.m12670d(r0, r3)     // Catch: java.lang.Throwable -> L20
                r0 = 1
            L2d:
                W4.k r3 = p203W4.ExecutorC2695k.this     // Catch: java.lang.Throwable -> L20
                java.util.Deque r3 = p203W4.ExecutorC2695k.m12668a(r3)     // Catch: java.lang.Throwable -> L20
                java.lang.Object r3 = r3.poll()     // Catch: java.lang.Throwable -> L20
                java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.Throwable -> L20
                r8.f11318n = r3     // Catch: java.lang.Throwable -> L20
                if (r3 != 0) goto L49
                W4.k r0 = p203W4.ExecutorC2695k.this     // Catch: java.lang.Throwable -> L20
                W4.k$c r3 = p203W4.ExecutorC2695k.c.IDLE     // Catch: java.lang.Throwable -> L20
                p203W4.ExecutorC2695k.m12670d(r0, r3)     // Catch: java.lang.Throwable -> L20
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
                if (r1 == 0) goto L48
                goto L18
            L48:
                return
            L49:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
                boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L58
                r1 = r1 | r2
                r2 = 0
                java.lang.Runnable r3 = r8.f11318n     // Catch: java.lang.Throwable -> L5a java.lang.RuntimeException -> L5c
                r3.run()     // Catch: java.lang.Throwable -> L5a java.lang.RuntimeException -> L5c
            L55:
                r8.f11318n = r2     // Catch: java.lang.Throwable -> L58
                goto L2
            L58:
                r0 = move-exception
                goto L7f
            L5a:
                r0 = move-exception
                goto L7a
            L5c:
                r3 = move-exception
                java.util.logging.Logger r4 = p203W4.ExecutorC2695k.m12672f()     // Catch: java.lang.Throwable -> L5a
                java.util.logging.Level r5 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L5a
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5a
                r6.<init>()     // Catch: java.lang.Throwable -> L5a
                java.lang.String r7 = "Exception while executing runnable "
                r6.append(r7)     // Catch: java.lang.Throwable -> L5a
                java.lang.Runnable r7 = r8.f11318n     // Catch: java.lang.Throwable -> L5a
                r6.append(r7)     // Catch: java.lang.Throwable -> L5a
                java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L5a
                r4.log(r5, r6, r3)     // Catch: java.lang.Throwable -> L5a
                goto L55
            L7a:
                r8.f11318n = r2     // Catch: java.lang.Throwable -> L58
                throw r0     // Catch: java.lang.Throwable -> L58
            L7d:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
                throw r0     // Catch: java.lang.Throwable -> L58
            L7f:
                if (r1 == 0) goto L88
                java.lang.Thread r1 = java.lang.Thread.currentThread()
                r1.interrupt()
            L88:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: p203W4.ExecutorC2695k.b.m12673a():void");
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                m12673a();
            } catch (Error e9) {
                synchronized (ExecutorC2695k.this.f11312o) {
                    ExecutorC2695k.this.f11313p = c.IDLE;
                    throw e9;
                }
            }
        }

        public String toString() {
            Runnable runnable = this.f11318n;
            if (runnable != null) {
                return "SequentialExecutorWorker{running=" + runnable + "}";
            }
            return "SequentialExecutorWorker{state=" + ExecutorC2695k.this.f11313p + "}";
        }

        /* synthetic */ b(ExecutorC2695k executorC2695k, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: W4.k$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    enum c {
        IDLE,
        QUEUING,
        QUEUED,
        RUNNING
    }

    ExecutorC2695k(Executor executor) {
        this.f11311n = (Executor) AbstractC3261n.m14643j(executor);
    }

    /* JADX INFO: renamed from: e */
    static /* synthetic */ long m12671e(ExecutorC2695k executorC2695k) {
        long j8 = executorC2695k.f11314q;
        executorC2695k.f11314q = 1 + j8;
        return j8;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0061  */
    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        c cVar;
        boolean z8;
        AbstractC3261n.m14643j(runnable);
        synchronized (this.f11312o) {
            c cVar2 = this.f11313p;
            if (cVar2 != c.RUNNING && cVar2 != (cVar = c.QUEUED)) {
                long j8 = this.f11314q;
                a aVar = new a(runnable);
                this.f11312o.add(aVar);
                c cVar3 = c.QUEUING;
                this.f11313p = cVar3;
                try {
                    this.f11311n.execute(this.f11315r);
                    if (this.f11313p != cVar3) {
                        return;
                    }
                    synchronized (this.f11312o) {
                        try {
                            if (this.f11314q == j8 && this.f11313p == cVar3) {
                                this.f11313p = cVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                } catch (Error | RuntimeException e9) {
                    synchronized (this.f11312o) {
                        try {
                            c cVar4 = this.f11313p;
                            if (cVar4 != c.IDLE && cVar4 != c.QUEUING) {
                                z8 = false;
                            } else if (this.f11312o.removeLastOccurrence(aVar)) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (!(e9 instanceof RejectedExecutionException) || z8) {
                                throw e9;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return;
                }
            }
            this.f11312o.add(runnable);
        }
    }

    public String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.f11311n + "}";
    }
}
