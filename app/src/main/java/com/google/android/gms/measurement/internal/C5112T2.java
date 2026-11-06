package com.google.android.gms.measurement.internal;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.T2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5112T2 extends AbstractC4979B3 {

    /* JADX INFO: renamed from: k */
    private static final AtomicLong f22076k = new AtomicLong(Long.MIN_VALUE);

    /* JADX INFO: renamed from: c */
    private C5105S2 f22077c;

    /* JADX INFO: renamed from: d */
    private C5105S2 f22078d;

    /* JADX INFO: renamed from: e */
    private final PriorityBlockingQueue f22079e;

    /* JADX INFO: renamed from: f */
    private final BlockingQueue f22080f;

    /* JADX INFO: renamed from: g */
    private final Thread.UncaughtExceptionHandler f22081g;

    /* JADX INFO: renamed from: h */
    private final Thread.UncaughtExceptionHandler f22082h;

    /* JADX INFO: renamed from: i */
    private final Object f22083i;

    /* JADX INFO: renamed from: j */
    private final Semaphore f22084j;

    C5112T2(C5140X2 c5140x2) {
        super(c5140x2);
        this.f22083i = new Object();
        this.f22084j = new Semaphore(2);
        this.f22079e = new PriorityBlockingQueue();
        this.f22080f = new LinkedBlockingQueue();
        this.f22081g = new C5092Q2(this, "Thread death: Uncaught exception on worker thread");
        this.f22082h = new C5092Q2(this, "Thread death: Uncaught exception on network thread");
    }

    /* JADX INFO: renamed from: F */
    private final void m25365F(C5098R2 c5098r2) {
        synchronized (this.f22083i) {
            try {
                PriorityBlockingQueue priorityBlockingQueue = this.f22079e;
                priorityBlockingQueue.add(c5098r2);
                C5105S2 c5105s2 = this.f22077c;
                if (c5105s2 == null) {
                    C5105S2 c5105s3 = new C5105S2(this, "Measurement Worker", priorityBlockingQueue);
                    this.f22077c = c5105s3;
                    c5105s3.setUncaughtExceptionHandler(this.f22081g);
                    this.f22077c.start();
                } else {
                    c5105s2.m25363a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: A */
    final /* synthetic */ void m25366A(C5105S2 c5105s2) {
        this.f22078d = null;
    }

    /* JADX INFO: renamed from: B */
    final /* synthetic */ Object m25367B() {
        return this.f22083i;
    }

    /* JADX INFO: renamed from: C */
    final /* synthetic */ Semaphore m25368C() {
        return this.f22084j;
    }

    /* JADX INFO: renamed from: D */
    final /* synthetic */ boolean m25369D() {
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4971A3
    /* JADX INFO: renamed from: g */
    public final void mo25159g() {
        if (Thread.currentThread() != this.f22078d) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4971A3
    /* JADX INFO: renamed from: h */
    public final void mo25160h() {
        if (Thread.currentThread() != this.f22077c) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4979B3
    /* JADX INFO: renamed from: i */
    protected final boolean mo25148i() {
        return false;
    }

    /* JADX INFO: renamed from: o */
    public final void m25370o() {
        if (Thread.currentThread() == this.f22077c) {
            throw new IllegalStateException("Call not expected from worker thread");
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m25371p() {
        return Thread.currentThread() == this.f22077c;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m25372q() {
        return Thread.currentThread() == this.f22078d;
    }

    /* JADX INFO: renamed from: r */
    public final Future m25373r(Callable callable) {
        m25171l();
        AbstractC3261n.m14643j(callable);
        C5098R2 c5098r2 = new C5098R2(this, callable, false, "Task exception on worker thread");
        if (Thread.currentThread() != this.f22077c) {
            m25365F(c5098r2);
            return c5098r2;
        }
        if (!this.f22079e.isEmpty()) {
            this.f21719a.mo25154a().m25590r().m25570a("Callable skipped the worker queue.");
        }
        c5098r2.run();
        return c5098r2;
    }

    /* JADX INFO: renamed from: s */
    public final Future m25374s(Callable callable) {
        m25171l();
        AbstractC3261n.m14643j(callable);
        C5098R2 c5098r2 = new C5098R2(this, callable, true, "Task exception on worker thread");
        if (Thread.currentThread() == this.f22077c) {
            c5098r2.run();
            return c5098r2;
        }
        m25365F(c5098r2);
        return c5098r2;
    }

    /* JADX INFO: renamed from: t */
    public final void m25375t(Runnable runnable) {
        m25171l();
        AbstractC3261n.m14643j(runnable);
        m25365F(new C5098R2(this, runnable, false, "Task exception on worker thread"));
    }

    /* JADX INFO: renamed from: u */
    final Object m25376u(AtomicReference atomicReference, long j8, String str, Runnable runnable) {
        synchronized (atomicReference) {
            this.f21719a.mo25155b().m25375t(runnable);
            try {
                atomicReference.wait(j8);
            } catch (InterruptedException unused) {
                C5273o2 c5273o2M25590r = this.f21719a.mo25154a().m25590r();
                StringBuilder sb = new StringBuilder(str.length() + 24);
                sb.append("Interrupted waiting for ");
                sb.append(str);
                c5273o2M25590r.m25570a(sb.toString());
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            this.f21719a.mo25154a().m25590r().m25570a("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    /* JADX INFO: renamed from: v */
    public final void m25377v(Runnable runnable) {
        m25171l();
        AbstractC3261n.m14643j(runnable);
        m25365F(new C5098R2(this, runnable, true, "Task exception on worker thread"));
    }

    /* JADX INFO: renamed from: w */
    public final void m25378w(Runnable runnable) {
        m25171l();
        AbstractC3261n.m14643j(runnable);
        C5098R2 c5098r2 = new C5098R2(this, runnable, false, "Task exception on network thread");
        synchronized (this.f22083i) {
            try {
                BlockingQueue blockingQueue = this.f22080f;
                blockingQueue.add(c5098r2);
                C5105S2 c5105s2 = this.f22078d;
                if (c5105s2 == null) {
                    C5105S2 c5105s3 = new C5105S2(this, "Measurement Network", blockingQueue);
                    this.f22078d = c5105s3;
                    c5105s3.setUncaughtExceptionHandler(this.f22082h);
                    this.f22078d.start();
                } else {
                    c5105s2.m25363a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    final /* synthetic */ C5105S2 m25379x() {
        return this.f22077c;
    }

    /* JADX INFO: renamed from: y */
    final /* synthetic */ void m25380y(C5105S2 c5105s2) {
        this.f22077c = null;
    }

    /* JADX INFO: renamed from: z */
    final /* synthetic */ C5105S2 m25381z() {
        return this.f22078d;
    }
}
