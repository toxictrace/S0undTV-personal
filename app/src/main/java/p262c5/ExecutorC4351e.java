package p262c5;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p386p4.AbstractC6895l;
import p386p4.AbstractC6898o;
import p386p4.InterfaceC6886c;

/* JADX INFO: renamed from: c5.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class ExecutorC4351e implements Executor {

    /* JADX INFO: renamed from: n */
    private final ExecutorService f20247n;

    /* JADX INFO: renamed from: o */
    private final Object f20248o = new Object();

    /* JADX INFO: renamed from: p */
    private AbstractC6895l f20249p = AbstractC6898o.m32791e(null);

    ExecutorC4351e(ExecutorService executorService) {
        this.f20247n = executorService;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ AbstractC6895l m22774a(Runnable runnable, AbstractC6895l abstractC6895l) {
        runnable.run();
        return AbstractC6898o.m32791e(null);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ AbstractC6895l m22775c(Callable callable, AbstractC6895l abstractC6895l) {
        return (AbstractC6895l) callable.call();
    }

    /* JADX INFO: renamed from: d */
    public ExecutorService m22776d() {
        return this.f20247n;
    }

    /* JADX INFO: renamed from: e */
    public AbstractC6895l m22777e(final Runnable runnable) {
        AbstractC6895l abstractC6895lMo32765h;
        synchronized (this.f20248o) {
            abstractC6895lMo32765h = this.f20249p.mo32765h(this.f20247n, new InterfaceC6886c() { // from class: c5.d
                @Override // p386p4.InterfaceC6886c
                /* JADX INFO: renamed from: a */
                public final Object mo736a(AbstractC6895l abstractC6895l) {
                    return ExecutorC4351e.m22774a(runnable, abstractC6895l);
                }
            });
            this.f20249p = abstractC6895lMo32765h;
        }
        return abstractC6895lMo32765h;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f20247n.execute(runnable);
    }

    /* JADX INFO: renamed from: f */
    public AbstractC6895l m22778f(final Callable callable) {
        AbstractC6895l abstractC6895lMo32765h;
        synchronized (this.f20248o) {
            abstractC6895lMo32765h = this.f20249p.mo32765h(this.f20247n, new InterfaceC6886c() { // from class: c5.c
                @Override // p386p4.InterfaceC6886c
                /* JADX INFO: renamed from: a */
                public final Object mo736a(AbstractC6895l abstractC6895l) {
                    return ExecutorC4351e.m22775c(callable, abstractC6895l);
                }
            });
            this.f20249p = abstractC6895lMo32765h;
        }
        return abstractC6895lMo32765h;
    }
}
