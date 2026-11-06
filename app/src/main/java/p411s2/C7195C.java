package p411s2;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import p420t2.InterfaceExecutorC7328a;

/* JADX INFO: renamed from: s2.C */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7195C implements InterfaceExecutorC7328a {

    /* JADX INFO: renamed from: o */
    private final Executor f31323o;

    /* JADX INFO: renamed from: p */
    private Runnable f31324p;

    /* JADX INFO: renamed from: n */
    private final ArrayDeque f31322n = new ArrayDeque();

    /* JADX INFO: renamed from: q */
    final Object f31325q = new Object();

    /* JADX INFO: renamed from: s2.C$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a implements Runnable {

        /* JADX INFO: renamed from: n */
        final C7195C f31326n;

        /* JADX INFO: renamed from: o */
        final Runnable f31327o;

        a(C7195C c7195c, Runnable runnable) {
            this.f31326n = c7195c;
            this.f31327o = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f31327o.run();
                synchronized (this.f31326n.f31325q) {
                    this.f31326n.m33955a();
                }
            } catch (Throwable th) {
                synchronized (this.f31326n.f31325q) {
                    this.f31326n.m33955a();
                    throw th;
                }
            }
        }
    }

    public C7195C(Executor executor) {
        this.f31323o = executor;
    }

    /* JADX INFO: renamed from: a */
    void m33955a() {
        Runnable runnable = (Runnable) this.f31322n.poll();
        this.f31324p = runnable;
        if (runnable != null) {
            this.f31323o.execute(runnable);
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        synchronized (this.f31325q) {
            try {
                this.f31322n.add(new a(this, runnable));
                if (this.f31324p == null) {
                    m33955a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p420t2.InterfaceExecutorC7328a
    /* JADX INFO: renamed from: n0 */
    public boolean mo33956n0() {
        boolean z8;
        synchronized (this.f31325q) {
            z8 = !this.f31322n.isEmpty();
        }
        return z8;
    }
}
