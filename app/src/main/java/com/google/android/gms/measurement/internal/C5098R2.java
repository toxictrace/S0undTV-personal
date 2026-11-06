package com.google.android.gms.measurement.internal;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.R2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5098R2 extends FutureTask implements Comparable {

    /* JADX INFO: renamed from: n */
    private final long f22038n;

    /* JADX INFO: renamed from: o */
    final boolean f22039o;

    /* JADX INFO: renamed from: p */
    private final String f22040p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ C5112T2 f22041q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C5098R2(C5112T2 c5112t2, Runnable runnable, boolean z8, String str) {
        super(runnable, null);
        Objects.requireNonNull(c5112t2);
        this.f22041q = c5112t2;
        AbstractC3261n.m14643j(str);
        long andIncrement = C5112T2.f22076k.getAndIncrement();
        this.f22038n = andIncrement;
        this.f22040p = str;
        this.f22039o = z8;
        if (andIncrement == Long.MAX_VALUE) {
            c5112t2.f21719a.mo25154a().m25587o().m25570a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        C5098R2 c5098r2 = (C5098R2) obj;
        boolean z8 = c5098r2.f22039o;
        boolean z9 = this.f22039o;
        if (z9 != z8) {
            return !z9 ? 1 : -1;
        }
        long j8 = this.f22038n;
        long j9 = c5098r2.f22038n;
        if (j8 < j9) {
            return -1;
        }
        if (j8 > j9) {
            return 1;
        }
        this.f22041q.f21719a.mo25154a().m25588p().m25571b("Two tasks share the same index. index", Long.valueOf(j8));
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    protected final void setException(Throwable th) {
        this.f22041q.f21719a.mo25154a().m25587o().m25571b(this.f22040p, th);
        super.setException(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C5098R2(C5112T2 c5112t2, Callable callable, boolean z8, String str) {
        super(callable);
        Objects.requireNonNull(c5112t2);
        this.f22041q = c5112t2;
        AbstractC3261n.m14643j("Task exception on worker thread");
        long andIncrement = C5112T2.f22076k.getAndIncrement();
        this.f22038n = andIncrement;
        this.f22040p = "Task exception on worker thread";
        this.f22039o = z8;
        if (andIncrement == Long.MAX_VALUE) {
            c5112t2.f21719a.mo25154a().m25587o().m25570a("Tasks index overflow");
        }
    }
}
