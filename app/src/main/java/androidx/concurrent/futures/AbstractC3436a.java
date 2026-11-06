package androidx.concurrent.futures;

import com.google.common.util.concurrent.InterfaceFutureC5571h;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: androidx.concurrent.futures.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3436a implements InterfaceFutureC5571h {

    /* JADX INFO: renamed from: q */
    static final boolean f14200q = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: r */
    private static final Logger f14201r = Logger.getLogger(AbstractC3436a.class.getName());

    /* JADX INFO: renamed from: s */
    static final b f14202s;

    /* JADX INFO: renamed from: t */
    private static final Object f14203t;

    /* JADX INFO: renamed from: n */
    volatile Object f14204n;

    /* JADX INFO: renamed from: o */
    volatile e f14205o;

    /* JADX INFO: renamed from: p */
    volatile h f14206p;

    /* JADX INFO: renamed from: androidx.concurrent.futures.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static abstract class b {
        private b() {
        }

        /* JADX INFO: renamed from: a */
        abstract boolean mo15605a(AbstractC3436a abstractC3436a, e eVar, e eVar2);

        /* JADX INFO: renamed from: b */
        abstract boolean mo15606b(AbstractC3436a abstractC3436a, Object obj, Object obj2);

        /* JADX INFO: renamed from: c */
        abstract boolean mo15607c(AbstractC3436a abstractC3436a, h hVar, h hVar2);

        /* JADX INFO: renamed from: d */
        abstract void mo15608d(h hVar, h hVar2);

        /* JADX INFO: renamed from: e */
        abstract void mo15609e(h hVar, Thread thread);
    }

    /* JADX INFO: renamed from: androidx.concurrent.futures.a$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c {

        /* JADX INFO: renamed from: c */
        static final c f14207c;

        /* JADX INFO: renamed from: d */
        static final c f14208d;

        /* JADX INFO: renamed from: a */
        final boolean f14209a;

        /* JADX INFO: renamed from: b */
        final Throwable f14210b;

        static {
            if (AbstractC3436a.f14200q) {
                f14208d = null;
                f14207c = null;
            } else {
                f14208d = new c(false, null);
                f14207c = new c(true, null);
            }
        }

        c(boolean z8, Throwable th) {
            this.f14209a = z8;
            this.f14210b = th;
        }
    }

    /* JADX INFO: renamed from: androidx.concurrent.futures.a$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class d {

        /* JADX INFO: renamed from: b */
        static final d f14211b = new d(new a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a */
        final Throwable f14212a;

        /* JADX INFO: renamed from: androidx.concurrent.futures.a$d$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a extends Throwable {
            a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        d(Throwable th) {
            this.f14212a = (Throwable) AbstractC3436a.m15589k(th);
        }
    }

    /* JADX INFO: renamed from: androidx.concurrent.futures.a$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class e {

        /* JADX INFO: renamed from: d */
        static final e f14213d = new e(null, null);

        /* JADX INFO: renamed from: a */
        final Runnable f14214a;

        /* JADX INFO: renamed from: b */
        final Executor f14215b;

        /* JADX INFO: renamed from: c */
        e f14216c;

        e(Runnable runnable, Executor executor) {
            this.f14214a = runnable;
            this.f14215b = executor;
        }
    }

    /* JADX INFO: renamed from: androidx.concurrent.futures.a$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class f extends b {

        /* JADX INFO: renamed from: a */
        final AtomicReferenceFieldUpdater f14217a;

        /* JADX INFO: renamed from: b */
        final AtomicReferenceFieldUpdater f14218b;

        /* JADX INFO: renamed from: c */
        final AtomicReferenceFieldUpdater f14219c;

        /* JADX INFO: renamed from: d */
        final AtomicReferenceFieldUpdater f14220d;

        /* JADX INFO: renamed from: e */
        final AtomicReferenceFieldUpdater f14221e;

        f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f14217a = atomicReferenceFieldUpdater;
            this.f14218b = atomicReferenceFieldUpdater2;
            this.f14219c = atomicReferenceFieldUpdater3;
            this.f14220d = atomicReferenceFieldUpdater4;
            this.f14221e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.concurrent.futures.AbstractC3436a.b
        /* JADX INFO: renamed from: a */
        boolean mo15605a(AbstractC3436a abstractC3436a, e eVar, e eVar2) {
            return AbstractC3437b.m15612a(this.f14220d, abstractC3436a, eVar, eVar2);
        }

        @Override // androidx.concurrent.futures.AbstractC3436a.b
        /* JADX INFO: renamed from: b */
        boolean mo15606b(AbstractC3436a abstractC3436a, Object obj, Object obj2) {
            return AbstractC3437b.m15612a(this.f14221e, abstractC3436a, obj, obj2);
        }

        @Override // androidx.concurrent.futures.AbstractC3436a.b
        /* JADX INFO: renamed from: c */
        boolean mo15607c(AbstractC3436a abstractC3436a, h hVar, h hVar2) {
            return AbstractC3437b.m15612a(this.f14219c, abstractC3436a, hVar, hVar2);
        }

        @Override // androidx.concurrent.futures.AbstractC3436a.b
        /* JADX INFO: renamed from: d */
        void mo15608d(h hVar, h hVar2) {
            this.f14218b.lazySet(hVar, hVar2);
        }

        @Override // androidx.concurrent.futures.AbstractC3436a.b
        /* JADX INFO: renamed from: e */
        void mo15609e(h hVar, Thread thread) {
            this.f14217a.lazySet(hVar, thread);
        }
    }

    /* JADX INFO: renamed from: androidx.concurrent.futures.a$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class g extends b {
        g() {
            super();
        }

        @Override // androidx.concurrent.futures.AbstractC3436a.b
        /* JADX INFO: renamed from: a */
        boolean mo15605a(AbstractC3436a abstractC3436a, e eVar, e eVar2) {
            synchronized (abstractC3436a) {
                try {
                    if (abstractC3436a.f14205o != eVar) {
                        return false;
                    }
                    abstractC3436a.f14205o = eVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.AbstractC3436a.b
        /* JADX INFO: renamed from: b */
        boolean mo15606b(AbstractC3436a abstractC3436a, Object obj, Object obj2) {
            synchronized (abstractC3436a) {
                try {
                    if (abstractC3436a.f14204n != obj) {
                        return false;
                    }
                    abstractC3436a.f14204n = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.AbstractC3436a.b
        /* JADX INFO: renamed from: c */
        boolean mo15607c(AbstractC3436a abstractC3436a, h hVar, h hVar2) {
            synchronized (abstractC3436a) {
                try {
                    if (abstractC3436a.f14206p != hVar) {
                        return false;
                    }
                    abstractC3436a.f14206p = hVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.AbstractC3436a.b
        /* JADX INFO: renamed from: d */
        void mo15608d(h hVar, h hVar2) {
            hVar.f14224b = hVar2;
        }

        @Override // androidx.concurrent.futures.AbstractC3436a.b
        /* JADX INFO: renamed from: e */
        void mo15609e(h hVar, Thread thread) {
            hVar.f14223a = thread;
        }
    }

    /* JADX INFO: renamed from: androidx.concurrent.futures.a$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class h {

        /* JADX INFO: renamed from: c */
        static final h f14222c = new h(false);

        /* JADX INFO: renamed from: a */
        volatile Thread f14223a;

        /* JADX INFO: renamed from: b */
        volatile h f14224b;

        h(boolean z8) {
        }

        /* JADX INFO: renamed from: a */
        void m15610a(h hVar) {
            AbstractC3436a.f14202s.mo15608d(this, hVar);
        }

        /* JADX INFO: renamed from: b */
        void m15611b() {
            Thread thread = this.f14223a;
            if (thread != null) {
                this.f14223a = null;
                LockSupport.unpark(thread);
            }
        }

        h() {
            AbstractC3436a.f14202s.mo15609e(this, Thread.currentThread());
        }
    }

    static {
        b gVar;
        try {
            gVar = new f(AtomicReferenceFieldUpdater.newUpdater(h.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(h.class, h.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC3436a.class, h.class, "p"), AtomicReferenceFieldUpdater.newUpdater(AbstractC3436a.class, e.class, "o"), AtomicReferenceFieldUpdater.newUpdater(AbstractC3436a.class, Object.class, "n"));
            th = null;
        } catch (Throwable th) {
            th = th;
            gVar = new g();
        }
        f14202s = gVar;
        if (th != null) {
            f14201r.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f14203t = new Object();
    }

    protected AbstractC3436a() {
    }

    /* JADX INFO: renamed from: b */
    private void m15587b(StringBuilder sb) {
        try {
            Object objM15594q = m15594q(this);
            sb.append("SUCCESS, result=[");
            sb.append(m15597x(objM15594q));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e9) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e9.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e10) {
            sb.append("FAILURE, cause=[");
            sb.append(e10.getCause());
            sb.append("]");
        }
    }

    /* JADX INFO: renamed from: j */
    private static CancellationException m15588j(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    /* JADX INFO: renamed from: k */
    static Object m15589k(Object obj) {
        obj.getClass();
        return obj;
    }

    /* JADX INFO: renamed from: m */
    private e m15590m(e eVar) {
        e eVar2;
        do {
            eVar2 = this.f14205o;
        } while (!f14202s.mo15605a(this, eVar2, e.f14213d));
        e eVar3 = eVar;
        e eVar4 = eVar2;
        while (eVar4 != null) {
            e eVar5 = eVar4.f14216c;
            eVar4.f14216c = eVar3;
            eVar3 = eVar4;
            eVar4 = eVar5;
        }
        return eVar3;
    }

    /* JADX INFO: renamed from: n */
    static void m15591n(AbstractC3436a abstractC3436a) {
        abstractC3436a.m15595t();
        abstractC3436a.mo15599i();
        e eVarM15590m = abstractC3436a.m15590m(null);
        while (eVarM15590m != null) {
            e eVar = eVarM15590m.f14216c;
            m15592o(eVarM15590m.f14214a, eVarM15590m.f14215b);
            eVarM15590m = eVar;
        }
    }

    /* JADX INFO: renamed from: o */
    private static void m15592o(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e9) {
            f14201r.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e9);
        }
    }

    /* JADX INFO: renamed from: p */
    private Object m15593p(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw m15588j("Task was cancelled.", ((c) obj).f14210b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f14212a);
        }
        if (obj == f14203t) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: q */
    static Object m15594q(Future future) {
        Object obj;
        boolean z8 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z8 = true;
            } catch (Throwable th) {
                if (z8) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z8) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    /* JADX INFO: renamed from: t */
    private void m15595t() {
        h hVar;
        do {
            hVar = this.f14206p;
        } while (!f14202s.mo15607c(this, hVar, h.f14222c));
        while (hVar != null) {
            hVar.m15611b();
            hVar = hVar.f14224b;
        }
    }

    /* JADX INFO: renamed from: u */
    private void m15596u(h hVar) {
        hVar.f14223a = null;
        while (true) {
            h hVar2 = this.f14206p;
            if (hVar2 == h.f14222c) {
                return;
            }
            h hVar3 = null;
            while (hVar2 != null) {
                h hVar4 = hVar2.f14224b;
                if (hVar2.f14223a != null) {
                    hVar3 = hVar2;
                } else if (hVar3 != null) {
                    hVar3.f14224b = hVar4;
                    if (hVar3.f14223a == null) {
                    }
                } else if (!f14202s.mo15607c(this, hVar2, hVar4)) {
                }
                hVar2 = hVar4;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: x */
    private String m15597x(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z8) {
        c cVar;
        Object obj = this.f14204n;
        if (obj == null) {
            if (f14200q) {
                cVar = new c(z8, new CancellationException("Future.cancel() was called."));
            } else {
                cVar = z8 ? c.f14207c : c.f14208d;
            }
            if (f14202s.mo15606b(this, obj, cVar)) {
                if (z8) {
                    m15600r();
                }
                m15591n(this);
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.util.concurrent.InterfaceFutureC5571h
    /* JADX INFO: renamed from: f */
    public final void mo15598f(Runnable runnable, Executor executor) {
        m15589k(runnable);
        m15589k(executor);
        e eVar = this.f14205o;
        if (eVar != e.f14213d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f14216c = eVar;
                if (f14202s.mo15605a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f14205o;
                }
            } while (eVar != e.f14213d);
        }
        m15592o(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j8, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j8);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f14204n;
        if (obj != null) {
            return m15593p(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            h hVar = this.f14206p;
            if (hVar != h.f14222c) {
                h hVar2 = new h();
                while (true) {
                    hVar2.m15610a(hVar);
                    if (f14202s.mo15607c(this, hVar, hVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                m15596u(hVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f14204n;
                            if (obj2 != null) {
                                return m15593p(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m15596u(hVar2);
                        break;
                    }
                    hVar = this.f14206p;
                    if (hVar == h.f14222c) {
                    }
                }
            }
            return m15593p(this.f14204n);
        }
        while (nanos > 0) {
            Object obj3 = this.f14204n;
            if (obj3 != null) {
                return m15593p(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String str = "Waited " + j8 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j9 = -nanos;
            long jConvert = timeUnit.convert(j9, TimeUnit.NANOSECONDS);
            long nanos2 = j9 - timeUnit.toNanos(jConvert);
            boolean z8 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + " " + lowerCase;
                if (z8) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z8) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + string);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f14204n instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f14204n != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: s */
    protected String mo15601s() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public String toString() {
        String strMo15601s;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m15587b(sb);
        } else {
            try {
                strMo15601s = mo15601s();
            } catch (RuntimeException e9) {
                strMo15601s = "Exception thrown from implementation: " + e9.getClass();
            }
            if (strMo15601s != null && !strMo15601s.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strMo15601s);
                sb.append("]");
            } else if (isDone()) {
                m15587b(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: v */
    protected boolean mo15602v(Object obj) {
        if (obj == null) {
            obj = f14203t;
        }
        if (!f14202s.mo15606b(this, null, obj)) {
            return false;
        }
        m15591n(this);
        return true;
    }

    /* JADX INFO: renamed from: w */
    protected boolean mo15603w(Throwable th) {
        if (!f14202s.mo15606b(this, null, new d((Throwable) m15589k(th)))) {
            return false;
        }
        m15591n(this);
        return true;
    }

    /* JADX INFO: renamed from: y */
    protected final boolean m15604y() {
        Object obj = this.f14204n;
        return (obj instanceof c) && ((c) obj).f14209a;
    }

    /* JADX INFO: renamed from: i */
    protected void mo15599i() {
    }

    /* JADX INFO: renamed from: r */
    protected void m15600r() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f14204n;
            if (obj2 != null) {
                return m15593p(obj2);
            }
            h hVar = this.f14206p;
            if (hVar != h.f14222c) {
                h hVar2 = new h();
                do {
                    hVar2.m15610a(hVar);
                    if (f14202s.mo15607c(this, hVar, hVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f14204n;
                            } else {
                                m15596u(hVar2);
                                throw new InterruptedException();
                            }
                        } while (!(obj != null));
                        return m15593p(obj);
                    }
                    hVar = this.f14206p;
                } while (hVar != h.f14222c);
            }
            return m15593p(this.f14204n);
        }
        throw new InterruptedException();
    }
}
