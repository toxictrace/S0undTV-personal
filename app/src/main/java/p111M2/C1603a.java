package p111M2;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: M2.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1603a {

    /* JADX INFO: renamed from: a */
    private final Handler.Callback f6917a;

    /* JADX INFO: renamed from: b */
    private final b f6918b;

    /* JADX INFO: renamed from: c */
    private Lock f6919c;

    /* JADX INFO: renamed from: d */
    final a f6920d;

    /* JADX INFO: renamed from: M2.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {

        /* JADX INFO: renamed from: a */
        a f6921a;

        /* JADX INFO: renamed from: b */
        a f6922b;

        /* JADX INFO: renamed from: c */
        final Runnable f6923c;

        /* JADX INFO: renamed from: d */
        final c f6924d;

        /* JADX INFO: renamed from: e */
        Lock f6925e;

        public a(Lock lock, Runnable runnable) {
            this.f6923c = runnable;
            this.f6925e = lock;
            this.f6924d = new c(new WeakReference(runnable), new WeakReference(this));
        }

        /* JADX INFO: renamed from: a */
        public void m7511a(a aVar) {
            this.f6925e.lock();
            try {
                a aVar2 = this.f6921a;
                if (aVar2 != null) {
                    aVar2.f6922b = aVar;
                }
                aVar.f6921a = aVar2;
                this.f6921a = aVar;
                aVar.f6922b = this;
            } finally {
                this.f6925e.unlock();
            }
        }

        /* JADX INFO: renamed from: b */
        public c m7512b() {
            this.f6925e.lock();
            try {
                a aVar = this.f6922b;
                if (aVar != null) {
                    aVar.f6921a = this.f6921a;
                }
                a aVar2 = this.f6921a;
                if (aVar2 != null) {
                    aVar2.f6922b = aVar;
                }
                this.f6922b = null;
                this.f6921a = null;
                return this.f6924d;
            } finally {
                this.f6925e.unlock();
            }
        }
    }

    /* JADX INFO: renamed from: M2.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b extends Handler {

        /* JADX INFO: renamed from: a */
        private final WeakReference f6926a = null;

        b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Handler.Callback callback;
            WeakReference weakReference = this.f6926a;
            if (weakReference == null || (callback = (Handler.Callback) weakReference.get()) == null) {
                return;
            }
            callback.handleMessage(message);
        }
    }

    /* JADX INFO: renamed from: M2.a$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class c implements Runnable {

        /* JADX INFO: renamed from: n */
        private final WeakReference f6927n;

        /* JADX INFO: renamed from: o */
        private final WeakReference f6928o;

        c(WeakReference weakReference, WeakReference weakReference2) {
            this.f6927n = weakReference;
            this.f6928o = weakReference2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = (Runnable) this.f6927n.get();
            a aVar = (a) this.f6928o.get();
            if (aVar != null) {
                aVar.m7512b();
            }
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public C1603a() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f6919c = reentrantLock;
        this.f6920d = new a(reentrantLock, null);
        this.f6917a = null;
        this.f6918b = new b();
    }

    /* JADX INFO: renamed from: d */
    private c m7507d(Runnable runnable) {
        if (runnable == null) {
            throw new NullPointerException("Runnable can't be null");
        }
        a aVar = new a(this.f6919c, runnable);
        this.f6920d.m7511a(aVar);
        return aVar.f6924d;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m7508a(Runnable runnable) {
        return this.f6918b.post(m7507d(runnable));
    }

    /* JADX INFO: renamed from: b */
    public final boolean m7509b(Runnable runnable, long j8) {
        return this.f6918b.postDelayed(m7507d(runnable), j8);
    }

    /* JADX INFO: renamed from: c */
    public final void m7510c(Object obj) {
        this.f6918b.removeCallbacksAndMessages(obj);
    }
}
