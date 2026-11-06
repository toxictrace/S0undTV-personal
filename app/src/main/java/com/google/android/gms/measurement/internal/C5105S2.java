package com.google.android.gms.measurement.internal;

import android.os.Process;
import java.util.Objects;
import java.util.concurrent.BlockingQueue;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.S2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5105S2 extends Thread {

    /* JADX INFO: renamed from: n */
    private final Object f22058n;

    /* JADX INFO: renamed from: o */
    private final BlockingQueue f22059o;

    /* JADX INFO: renamed from: p */
    private boolean f22060p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ C5112T2 f22061q;

    public C5105S2(C5112T2 c5112t2, String str, BlockingQueue blockingQueue) {
        Objects.requireNonNull(c5112t2);
        this.f22061q = c5112t2;
        this.f22060p = false;
        AbstractC3261n.m14643j(str);
        AbstractC3261n.m14643j(blockingQueue);
        this.f22058n = new Object();
        this.f22059o = blockingQueue;
        setName(str);
    }

    /* JADX INFO: renamed from: b */
    private final void m25361b() {
        C5112T2 c5112t2 = this.f22061q;
        synchronized (c5112t2.m25367B()) {
            try {
                if (!this.f22060p) {
                    c5112t2.m25368C().release();
                    c5112t2.m25367B().notifyAll();
                    if (this == c5112t2.m25379x()) {
                        c5112t2.m25380y(null);
                    } else if (this == c5112t2.m25381z()) {
                        c5112t2.m25366A(null);
                    } else {
                        c5112t2.f21719a.mo25154a().m25587o().m25570a("Current scheduler thread is neither worker nor network");
                    }
                    this.f22060p = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m25362c(InterruptedException interruptedException) {
        this.f22061q.f21719a.mo25154a().m25590r().m25571b(String.valueOf(getName()).concat(" was interrupted"), interruptedException);
    }

    /* JADX INFO: renamed from: a */
    public final void m25363a() {
        Object obj = this.f22058n;
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z8 = false;
        while (!z8) {
            try {
                this.f22061q.m25368C().acquire();
                z8 = true;
            } catch (InterruptedException e9) {
                m25362c(e9);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                BlockingQueue blockingQueue = this.f22059o;
                C5098R2 c5098r2 = (C5098R2) blockingQueue.poll();
                if (c5098r2 != null) {
                    Process.setThreadPriority(true != c5098r2.f22039o ? 10 : threadPriority);
                    c5098r2.run();
                } else {
                    Object obj = this.f22058n;
                    synchronized (obj) {
                        if (blockingQueue.peek() == null) {
                            this.f22061q.m25369D();
                            try {
                                obj.wait(30000L);
                            } catch (InterruptedException e10) {
                                m25362c(e10);
                            }
                        }
                    }
                    synchronized (this.f22061q.m25367B()) {
                        if (this.f22059o.peek() == null) {
                            m25361b();
                            m25361b();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            m25361b();
            throw th;
        }
    }
}
