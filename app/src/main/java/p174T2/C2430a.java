package p174T2;

import android.os.Process;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import p156R2.InterfaceC2253f;
import p366n3.AbstractC6725k;

/* JADX INFO: renamed from: T2.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2430a {

    /* JADX INFO: renamed from: a */
    private final boolean f10159a;

    /* JADX INFO: renamed from: b */
    private final Executor f10160b;

    /* JADX INFO: renamed from: c */
    final Map f10161c;

    /* JADX INFO: renamed from: d */
    private final ReferenceQueue f10162d;

    /* JADX INFO: renamed from: e */
    private C2447r.a f10163e;

    /* JADX INFO: renamed from: f */
    private volatile boolean f10164f;

    /* JADX INFO: renamed from: T2.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: T2.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class RunnableC8057a implements Runnable {

            /* JADX INFO: renamed from: n */
            final /* synthetic */ Runnable f10165n;

            RunnableC8057a(Runnable runnable) {
                this.f10165n = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.f10165n.run();
            }
        }

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC8057a(runnable), "glide-active-resources");
        }
    }

    /* JADX INFO: renamed from: T2.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C2430a.this.m11395b();
        }
    }

    /* JADX INFO: renamed from: T2.a$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c extends WeakReference {

        /* JADX INFO: renamed from: a */
        final InterfaceC2253f f10168a;

        /* JADX INFO: renamed from: b */
        final boolean f10169b;

        /* JADX INFO: renamed from: c */
        InterfaceC2453x f10170c;

        c(InterfaceC2253f interfaceC2253f, C2447r c2447r, ReferenceQueue referenceQueue, boolean z8) {
            super(c2447r, referenceQueue);
            this.f10168a = (InterfaceC2253f) AbstractC6725k.m32302e(interfaceC2253f);
            this.f10170c = (c2447r.m11523f() && z8) ? (InterfaceC2453x) AbstractC6725k.m32302e(c2447r.m11522e()) : null;
            this.f10169b = c2447r.m11523f();
        }

        /* JADX INFO: renamed from: a */
        void m11400a() {
            this.f10170c = null;
            clear();
        }
    }

    C2430a(boolean z8) {
        this(z8, Executors.newSingleThreadExecutor(new a()));
    }

    /* JADX INFO: renamed from: a */
    synchronized void m11394a(InterfaceC2253f interfaceC2253f, C2447r c2447r) {
        c cVar = (c) this.f10161c.put(interfaceC2253f, new c(interfaceC2253f, c2447r, this.f10162d, this.f10159a));
        if (cVar != null) {
            cVar.m11400a();
        }
    }

    /* JADX INFO: renamed from: b */
    void m11395b() {
        while (!this.f10164f) {
            try {
                m11396c((c) this.f10162d.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    void m11396c(c cVar) {
        InterfaceC2453x interfaceC2453x;
        synchronized (this) {
            this.f10161c.remove(cVar.f10168a);
            if (cVar.f10169b && (interfaceC2453x = cVar.f10170c) != null) {
                this.f10163e.mo11487a(cVar.f10168a, new C2447r(interfaceC2453x, true, false, cVar.f10168a, this.f10163e));
            }
        }
    }

    /* JADX INFO: renamed from: d */
    synchronized void m11397d(InterfaceC2253f interfaceC2253f) {
        c cVar = (c) this.f10161c.remove(interfaceC2253f);
        if (cVar != null) {
            cVar.m11400a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    synchronized C2447r m11398e(InterfaceC2253f interfaceC2253f) {
        c cVar = (c) this.f10161c.get(interfaceC2253f);
        if (cVar == null) {
            return null;
        }
        C2447r c2447r = (C2447r) cVar.get();
        if (c2447r == null) {
            m11396c(cVar);
        }
        return c2447r;
    }

    /* JADX INFO: renamed from: f */
    void m11399f(C2447r.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.f10163e = aVar;
            }
        }
    }

    C2430a(boolean z8, Executor executor) {
        this.f10161c = new HashMap();
        this.f10162d = new ReferenceQueue();
        this.f10159a = z8;
        this.f10160b = executor;
        executor.execute(new b());
    }
}
