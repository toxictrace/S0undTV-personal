package androidx.concurrent.futures;

import com.google.common.util.concurrent.InterfaceFutureC5571h;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: androidx.concurrent.futures.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3438c {

    /* JADX INFO: renamed from: androidx.concurrent.futures.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        Object f14225a;

        /* JADX INFO: renamed from: b */
        d f14226b;

        /* JADX INFO: renamed from: c */
        private C3441f f14227c = C3441f.m15627z();

        /* JADX INFO: renamed from: d */
        private boolean f14228d;

        a() {
        }

        /* JADX INFO: renamed from: e */
        private void m15614e() {
            this.f14225a = null;
            this.f14226b = null;
            this.f14227c = null;
        }

        /* JADX INFO: renamed from: a */
        public void m15615a(Runnable runnable, Executor executor) {
            C3441f c3441f = this.f14227c;
            if (c3441f != null) {
                c3441f.mo15598f(runnable, executor);
            }
        }

        /* JADX INFO: renamed from: b */
        void m15616b() {
            this.f14225a = null;
            this.f14226b = null;
            this.f14227c.mo15602v(null);
        }

        /* JADX INFO: renamed from: c */
        public boolean m15617c(Object obj) {
            this.f14228d = true;
            d dVar = this.f14226b;
            boolean z8 = dVar != null && dVar.m15621b(obj);
            if (z8) {
                m15614e();
            }
            return z8;
        }

        /* JADX INFO: renamed from: d */
        public boolean m15618d() {
            this.f14228d = true;
            d dVar = this.f14226b;
            boolean z8 = dVar != null && dVar.m15620a(true);
            if (z8) {
                m15614e();
            }
            return z8;
        }

        /* JADX INFO: renamed from: f */
        public boolean m15619f(Throwable th) {
            this.f14228d = true;
            d dVar = this.f14226b;
            boolean z8 = dVar != null && dVar.m15622c(th);
            if (z8) {
                m15614e();
            }
            return z8;
        }

        protected void finalize() {
            C3441f c3441f;
            d dVar = this.f14226b;
            if (dVar != null && !dVar.isDone()) {
                dVar.m15622c(new b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f14225a));
            }
            if (this.f14228d || (c3441f = this.f14227c) == null) {
                return;
            }
            c3441f.mo15602v(null);
        }
    }

    /* JADX INFO: renamed from: androidx.concurrent.futures.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends Throwable {
        b(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* JADX INFO: renamed from: androidx.concurrent.futures.c$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface c {
        /* JADX INFO: renamed from: a */
        Object mo8290a(a aVar);
    }

    /* JADX INFO: renamed from: androidx.concurrent.futures.c$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class d implements InterfaceFutureC5571h {

        /* JADX INFO: renamed from: n */
        final WeakReference f14229n;

        /* JADX INFO: renamed from: o */
        private final AbstractC3436a f14230o = new a();

        /* JADX INFO: renamed from: androidx.concurrent.futures.c$d$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a extends AbstractC3436a {
            a() {
            }

            @Override // androidx.concurrent.futures.AbstractC3436a
            /* JADX INFO: renamed from: s */
            protected String mo15601s() {
                a aVar = (a) d.this.f14229n.get();
                if (aVar == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + aVar.f14225a + "]";
            }
        }

        d(a aVar) {
            this.f14229n = new WeakReference(aVar);
        }

        /* JADX INFO: renamed from: a */
        boolean m15620a(boolean z8) {
            return this.f14230o.cancel(z8);
        }

        /* JADX INFO: renamed from: b */
        boolean m15621b(Object obj) {
            return this.f14230o.mo15602v(obj);
        }

        /* JADX INFO: renamed from: c */
        boolean m15622c(Throwable th) {
            return this.f14230o.mo15603w(th);
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z8) {
            a aVar = (a) this.f14229n.get();
            boolean zCancel = this.f14230o.cancel(z8);
            if (zCancel && aVar != null) {
                aVar.m15616b();
            }
            return zCancel;
        }

        @Override // com.google.common.util.concurrent.InterfaceFutureC5571h
        /* JADX INFO: renamed from: f */
        public void mo15598f(Runnable runnable, Executor executor) {
            this.f14230o.mo15598f(runnable, executor);
        }

        @Override // java.util.concurrent.Future
        public Object get() {
            return this.f14230o.get();
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f14230o.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f14230o.isDone();
        }

        public String toString() {
            return this.f14230o.toString();
        }

        @Override // java.util.concurrent.Future
        public Object get(long j8, TimeUnit timeUnit) {
            return this.f14230o.get(j8, timeUnit);
        }
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceFutureC5571h m15613a(c cVar) {
        a aVar = new a();
        d dVar = new d(aVar);
        aVar.f14226b = dVar;
        aVar.f14225a = cVar.getClass();
        try {
            Object objMo8290a = cVar.mo8290a(aVar);
            if (objMo8290a == null) {
                return dVar;
            }
            aVar.f14225a = objMo8290a;
            return dVar;
        } catch (Exception e9) {
            dVar.m15622c(e9);
            return dVar;
        }
    }
}
