package com.google.firebase.concurrent;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p045F.AbstractC0441f;

/* JADX INFO: renamed from: com.google.firebase.concurrent.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class ScheduledExecutorServiceC5603o implements ScheduledExecutorService, AutoCloseable {

    /* JADX INFO: renamed from: n */
    private final ExecutorService f24240n;

    /* JADX INFO: renamed from: o */
    private final ScheduledExecutorService f24241o;

    ScheduledExecutorServiceC5603o(ExecutorService executorService, ScheduledExecutorService scheduledExecutorService) {
        this.f24240n = executorService;
        this.f24241o = scheduledExecutorService;
    }

    /* JADX INFO: renamed from: O */
    public static /* synthetic */ void m27809O(Runnable runnable, ScheduledFutureC5604p.b bVar) {
        try {
            runnable.run();
        } catch (Exception e9) {
            bVar.mo27823a(e9);
        }
    }

    /* JADX INFO: renamed from: X */
    public static /* synthetic */ void m27811X(Runnable runnable, ScheduledFutureC5604p.b bVar) {
        try {
            runnable.run();
            bVar.set(null);
        } catch (Exception e9) {
            bVar.mo27823a(e9);
        }
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m27817m(Callable callable, ScheduledFutureC5604p.b bVar) {
        try {
            bVar.set(callable.call());
        } catch (Exception e9) {
            bVar.mo27823a(e9);
        }
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m27818r(Runnable runnable, ScheduledFutureC5604p.b bVar) throws Exception {
        try {
            runnable.run();
        } catch (Exception e9) {
            bVar.mo27823a(e9);
            throw e9;
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j8, TimeUnit timeUnit) {
        return this.f24240n.awaitTermination(j8, timeUnit);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        AbstractC0441f.m2032a(this);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f24240n.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection) {
        return this.f24240n.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection) {
        return this.f24240n.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f24240n.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f24240n.isTerminated();
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(final Runnable runnable, final long j8, final TimeUnit timeUnit) {
        return new ScheduledFutureC5604p(new ScheduledFutureC5604p.c() { // from class: com.google.firebase.concurrent.c
            @Override // com.google.firebase.concurrent.ScheduledFutureC5604p.c
            /* JADX INFO: renamed from: a */
            public final ScheduledFuture mo27807a(ScheduledFutureC5604p.b bVar) {
                ScheduledExecutorServiceC5603o scheduledExecutorServiceC5603o = this.f24202a;
                return scheduledExecutorServiceC5603o.f24241o.schedule(new Runnable() { // from class: com.google.firebase.concurrent.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        scheduledExecutorServiceC5603o.f24240n.execute(new Runnable() { // from class: com.google.firebase.concurrent.m
                            @Override // java.lang.Runnable
                            public final void run() {
                                ScheduledExecutorServiceC5603o.m27811X(runnable, bVar);
                            }
                        });
                    }
                }, j8, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleAtFixedRate(final Runnable runnable, final long j8, final long j9, final TimeUnit timeUnit) {
        return new ScheduledFutureC5604p(new ScheduledFutureC5604p.c() { // from class: com.google.firebase.concurrent.f
            @Override // com.google.firebase.concurrent.ScheduledFutureC5604p.c
            /* JADX INFO: renamed from: a */
            public final ScheduledFuture mo27807a(ScheduledFutureC5604p.b bVar) {
                ScheduledExecutorServiceC5603o scheduledExecutorServiceC5603o = this.f24210a;
                return scheduledExecutorServiceC5603o.f24241o.scheduleAtFixedRate(new Runnable() { // from class: com.google.firebase.concurrent.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        scheduledExecutorServiceC5603o.f24240n.execute(new Runnable() { // from class: com.google.firebase.concurrent.d
                            @Override // java.lang.Runnable
                            public final void run() throws Exception {
                                ScheduledExecutorServiceC5603o.m27818r(runnable, bVar);
                            }
                        });
                    }
                }, j8, j9, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleWithFixedDelay(final Runnable runnable, final long j8, final long j9, final TimeUnit timeUnit) {
        return new ScheduledFutureC5604p(new ScheduledFutureC5604p.c() { // from class: com.google.firebase.concurrent.g
            @Override // com.google.firebase.concurrent.ScheduledFutureC5604p.c
            /* JADX INFO: renamed from: a */
            public final ScheduledFuture mo27807a(ScheduledFutureC5604p.b bVar) {
                ScheduledExecutorServiceC5603o scheduledExecutorServiceC5603o = this.f24215a;
                return scheduledExecutorServiceC5603o.f24241o.scheduleWithFixedDelay(new Runnable() { // from class: com.google.firebase.concurrent.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        scheduledExecutorServiceC5603o.f24240n.execute(new Runnable() { // from class: com.google.firebase.concurrent.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                ScheduledExecutorServiceC5603o.m27809O(runnable, bVar);
                            }
                        });
                    }
                }, j8, j9, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Callable callable) {
        return this.f24240n.submit(callable);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection, long j8, TimeUnit timeUnit) {
        return this.f24240n.invokeAll(collection, j8, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection, long j8, TimeUnit timeUnit) {
        return this.f24240n.invokeAny(collection, j8, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(final Callable callable, final long j8, final TimeUnit timeUnit) {
        return new ScheduledFutureC5604p(new ScheduledFutureC5604p.c() { // from class: com.google.firebase.concurrent.h
            @Override // com.google.firebase.concurrent.ScheduledFutureC5604p.c
            /* JADX INFO: renamed from: a */
            public final ScheduledFuture mo27807a(ScheduledFutureC5604p.b bVar) {
                ScheduledExecutorServiceC5603o scheduledExecutorServiceC5603o = this.f24220a;
                return scheduledExecutorServiceC5603o.f24241o.schedule(new Callable() { // from class: com.google.firebase.concurrent.k
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return scheduledExecutorServiceC5603o.f24240n.submit(new Runnable() { // from class: com.google.firebase.concurrent.n
                            @Override // java.lang.Runnable
                            public final void run() {
                                ScheduledExecutorServiceC5603o.m27817m(callable, bVar);
                            }
                        });
                    }
                }, j8, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable, Object obj) {
        return this.f24240n.submit(runnable, obj);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable) {
        return this.f24240n.submit(runnable);
    }
}
