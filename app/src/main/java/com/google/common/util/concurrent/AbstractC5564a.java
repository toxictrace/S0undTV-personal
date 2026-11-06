package com.google.common.util.concurrent;

import androidx.concurrent.futures.AbstractC3437b;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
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
import p086J4.AbstractC1315o;
import p086J4.AbstractC1320t;
import p140P4.AbstractC1972a;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.common.util.concurrent.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5564a extends AbstractC1972a implements InterfaceFutureC5571h {

    /* JADX INFO: renamed from: q */
    static final boolean f24126q;

    /* JADX INFO: renamed from: r */
    static final C5570g f24127r;

    /* JADX INFO: renamed from: s */
    private static final b f24128s;

    /* JADX INFO: renamed from: t */
    private static final Object f24129t;

    /* JADX INFO: renamed from: n */
    private volatile Object f24130n;

    /* JADX INFO: renamed from: o */
    private volatile e f24131o;

    /* JADX INFO: renamed from: p */
    private volatile k f24132p;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static abstract class b {
        private b() {
        }

        /* JADX INFO: renamed from: a */
        abstract boolean mo27752a(AbstractC5564a abstractC5564a, e eVar, e eVar2);

        /* JADX INFO: renamed from: b */
        abstract boolean mo27753b(AbstractC5564a abstractC5564a, Object obj, Object obj2);

        /* JADX INFO: renamed from: c */
        abstract boolean mo27754c(AbstractC5564a abstractC5564a, k kVar, k kVar2);

        /* JADX INFO: renamed from: d */
        abstract e mo27755d(AbstractC5564a abstractC5564a, e eVar);

        /* JADX INFO: renamed from: e */
        abstract k mo27756e(AbstractC5564a abstractC5564a, k kVar);

        /* JADX INFO: renamed from: f */
        abstract void mo27757f(k kVar, k kVar2);

        /* JADX INFO: renamed from: g */
        abstract void mo27758g(k kVar, Thread thread);
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.a$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c {

        /* JADX INFO: renamed from: c */
        static final c f24133c;

        /* JADX INFO: renamed from: d */
        static final c f24134d;

        /* JADX INFO: renamed from: a */
        final boolean f24135a;

        /* JADX INFO: renamed from: b */
        final Throwable f24136b;

        static {
            if (AbstractC5564a.f24126q) {
                f24134d = null;
                f24133c = null;
            } else {
                f24134d = new c(false, null);
                f24133c = new c(true, null);
            }
        }

        c(boolean z8, Throwable th) {
            this.f24135a = z8;
            this.f24136b = th;
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.a$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class d {

        /* JADX INFO: renamed from: b */
        static final d f24137b = new d(new a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a */
        final Throwable f24138a;

        /* JADX INFO: renamed from: com.google.common.util.concurrent.a$d$a */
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
            this.f24138a = (Throwable) AbstractC1315o.m5662p(th);
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.a$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class f extends b {

        /* JADX INFO: renamed from: a */
        final AtomicReferenceFieldUpdater f24143a;

        /* JADX INFO: renamed from: b */
        final AtomicReferenceFieldUpdater f24144b;

        /* JADX INFO: renamed from: c */
        final AtomicReferenceFieldUpdater f24145c;

        /* JADX INFO: renamed from: d */
        final AtomicReferenceFieldUpdater f24146d;

        /* JADX INFO: renamed from: e */
        final AtomicReferenceFieldUpdater f24147e;

        f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f24143a = atomicReferenceFieldUpdater;
            this.f24144b = atomicReferenceFieldUpdater2;
            this.f24145c = atomicReferenceFieldUpdater3;
            this.f24146d = atomicReferenceFieldUpdater4;
            this.f24147e = atomicReferenceFieldUpdater5;
        }

        @Override // com.google.common.util.concurrent.AbstractC5564a.b
        /* JADX INFO: renamed from: a */
        boolean mo27752a(AbstractC5564a abstractC5564a, e eVar, e eVar2) {
            return AbstractC3437b.m15612a(this.f24146d, abstractC5564a, eVar, eVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractC5564a.b
        /* JADX INFO: renamed from: b */
        boolean mo27753b(AbstractC5564a abstractC5564a, Object obj, Object obj2) {
            return AbstractC3437b.m15612a(this.f24147e, abstractC5564a, obj, obj2);
        }

        @Override // com.google.common.util.concurrent.AbstractC5564a.b
        /* JADX INFO: renamed from: c */
        boolean mo27754c(AbstractC5564a abstractC5564a, k kVar, k kVar2) {
            return AbstractC3437b.m15612a(this.f24145c, abstractC5564a, kVar, kVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractC5564a.b
        /* JADX INFO: renamed from: d */
        e mo27755d(AbstractC5564a abstractC5564a, e eVar) {
            return (e) this.f24146d.getAndSet(abstractC5564a, eVar);
        }

        @Override // com.google.common.util.concurrent.AbstractC5564a.b
        /* JADX INFO: renamed from: e */
        k mo27756e(AbstractC5564a abstractC5564a, k kVar) {
            return (k) this.f24145c.getAndSet(abstractC5564a, kVar);
        }

        @Override // com.google.common.util.concurrent.AbstractC5564a.b
        /* JADX INFO: renamed from: f */
        void mo27757f(k kVar, k kVar2) {
            this.f24144b.lazySet(kVar, kVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractC5564a.b
        /* JADX INFO: renamed from: g */
        void mo27758g(k kVar, Thread thread) {
            this.f24143a.lazySet(kVar, thread);
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.a$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class g extends b {
        private g() {
            super();
        }

        @Override // com.google.common.util.concurrent.AbstractC5564a.b
        /* JADX INFO: renamed from: a */
        boolean mo27752a(AbstractC5564a abstractC5564a, e eVar, e eVar2) {
            synchronized (abstractC5564a) {
                try {
                    if (abstractC5564a.f24131o != eVar) {
                        return false;
                    }
                    abstractC5564a.f24131o = eVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractC5564a.b
        /* JADX INFO: renamed from: b */
        boolean mo27753b(AbstractC5564a abstractC5564a, Object obj, Object obj2) {
            synchronized (abstractC5564a) {
                try {
                    if (abstractC5564a.f24130n != obj) {
                        return false;
                    }
                    abstractC5564a.f24130n = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractC5564a.b
        /* JADX INFO: renamed from: c */
        boolean mo27754c(AbstractC5564a abstractC5564a, k kVar, k kVar2) {
            synchronized (abstractC5564a) {
                try {
                    if (abstractC5564a.f24132p != kVar) {
                        return false;
                    }
                    abstractC5564a.f24132p = kVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractC5564a.b
        /* JADX INFO: renamed from: d */
        e mo27755d(AbstractC5564a abstractC5564a, e eVar) {
            e eVar2;
            synchronized (abstractC5564a) {
                try {
                    eVar2 = abstractC5564a.f24131o;
                    if (eVar2 != eVar) {
                        abstractC5564a.f24131o = eVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return eVar2;
        }

        @Override // com.google.common.util.concurrent.AbstractC5564a.b
        /* JADX INFO: renamed from: e */
        k mo27756e(AbstractC5564a abstractC5564a, k kVar) {
            k kVar2;
            synchronized (abstractC5564a) {
                try {
                    kVar2 = abstractC5564a.f24132p;
                    if (kVar2 != kVar) {
                        abstractC5564a.f24132p = kVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return kVar2;
        }

        @Override // com.google.common.util.concurrent.AbstractC5564a.b
        /* JADX INFO: renamed from: f */
        void mo27757f(k kVar, k kVar2) {
            kVar.f24156b = kVar2;
        }

        @Override // com.google.common.util.concurrent.AbstractC5564a.b
        /* JADX INFO: renamed from: g */
        void mo27758g(k kVar, Thread thread) {
            kVar.f24155a = thread;
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.a$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface h extends InterfaceFutureC5571h {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.google.common.util.concurrent.a$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class i extends AbstractC5564a implements h {
        i() {
        }

        @Override // com.google.common.util.concurrent.AbstractC5564a, java.util.concurrent.Future
        public final boolean cancel(boolean z8) {
            return super.cancel(z8);
        }

        @Override // com.google.common.util.concurrent.AbstractC5564a, com.google.common.util.concurrent.InterfaceFutureC5571h
        /* JADX INFO: renamed from: f */
        public final void mo15598f(Runnable runnable, Executor executor) {
            super.mo15598f(runnable, executor);
        }

        @Override // com.google.common.util.concurrent.AbstractC5564a, java.util.concurrent.Future
        public Object get() {
            return super.get();
        }

        @Override // com.google.common.util.concurrent.AbstractC5564a, java.util.concurrent.Future
        public final boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // com.google.common.util.concurrent.AbstractC5564a, java.util.concurrent.Future
        public final boolean isDone() {
            return super.isDone();
        }

        @Override // com.google.common.util.concurrent.AbstractC5564a, java.util.concurrent.Future
        public final Object get(long j8, TimeUnit timeUnit) {
            return super.get(j8, timeUnit);
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.a$j */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class j extends b {

        /* JADX INFO: renamed from: a */
        static final Unsafe f24148a;

        /* JADX INFO: renamed from: b */
        static final long f24149b;

        /* JADX INFO: renamed from: c */
        static final long f24150c;

        /* JADX INFO: renamed from: d */
        static final long f24151d;

        /* JADX INFO: renamed from: e */
        static final long f24152e;

        /* JADX INFO: renamed from: f */
        static final long f24153f;

        /* JADX INFO: renamed from: com.google.common.util.concurrent.a$j$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements PrivilegedExceptionAction {
            a() {
            }

            @Override // java.security.PrivilegedExceptionAction
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Unsafe run() throws IllegalAccessException {
                for (Field field : Unsafe.class.getDeclaredFields()) {
                    field.setAccessible(true);
                    Object obj = field.get(null);
                    if (Unsafe.class.isInstance(obj)) {
                        return (Unsafe) Unsafe.class.cast(obj);
                    }
                }
                throw new NoSuchFieldError("the Unsafe");
            }
        }

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (PrivilegedActionException e9) {
                    throw new RuntimeException("Could not initialize intrinsics", e9.getCause());
                }
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new a());
            }
            try {
                f24150c = unsafe.objectFieldOffset(AbstractC5564a.class.getDeclaredField("p"));
                f24149b = unsafe.objectFieldOffset(AbstractC5564a.class.getDeclaredField("o"));
                f24151d = unsafe.objectFieldOffset(AbstractC5564a.class.getDeclaredField("n"));
                f24152e = unsafe.objectFieldOffset(k.class.getDeclaredField("a"));
                f24153f = unsafe.objectFieldOffset(k.class.getDeclaredField("b"));
                f24148a = unsafe;
            } catch (NoSuchFieldException e10) {
                throw new RuntimeException(e10);
            }
        }

        private j() {
            super();
        }

        @Override // com.google.common.util.concurrent.AbstractC5564a.b
        /* JADX INFO: renamed from: a */
        boolean mo27752a(AbstractC5564a abstractC5564a, e eVar, e eVar2) {
            return AbstractC5565b.m27762a(f24148a, abstractC5564a, f24149b, eVar, eVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractC5564a.b
        /* JADX INFO: renamed from: b */
        boolean mo27753b(AbstractC5564a abstractC5564a, Object obj, Object obj2) {
            return AbstractC5565b.m27762a(f24148a, abstractC5564a, f24151d, obj, obj2);
        }

        @Override // com.google.common.util.concurrent.AbstractC5564a.b
        /* JADX INFO: renamed from: c */
        boolean mo27754c(AbstractC5564a abstractC5564a, k kVar, k kVar2) {
            return AbstractC5565b.m27762a(f24148a, abstractC5564a, f24150c, kVar, kVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractC5564a.b
        /* JADX INFO: renamed from: d */
        e mo27755d(AbstractC5564a abstractC5564a, e eVar) {
            e eVar2;
            do {
                eVar2 = abstractC5564a.f24131o;
                if (eVar == eVar2) {
                    break;
                }
            } while (!mo27752a(abstractC5564a, eVar2, eVar));
            return eVar2;
        }

        @Override // com.google.common.util.concurrent.AbstractC5564a.b
        /* JADX INFO: renamed from: e */
        k mo27756e(AbstractC5564a abstractC5564a, k kVar) {
            k kVar2;
            do {
                kVar2 = abstractC5564a.f24132p;
                if (kVar == kVar2) {
                    break;
                }
            } while (!mo27754c(abstractC5564a, kVar2, kVar));
            return kVar2;
        }

        @Override // com.google.common.util.concurrent.AbstractC5564a.b
        /* JADX INFO: renamed from: f */
        void mo27757f(k kVar, k kVar2) {
            f24148a.putObject(kVar, f24153f, kVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractC5564a.b
        /* JADX INFO: renamed from: g */
        void mo27758g(k kVar, Thread thread) {
            f24148a.putObject(kVar, f24152e, thread);
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.a$k */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class k {

        /* JADX INFO: renamed from: c */
        static final k f24154c = new k(false);

        /* JADX INFO: renamed from: a */
        volatile Thread f24155a;

        /* JADX INFO: renamed from: b */
        volatile k f24156b;

        k(boolean z8) {
        }

        /* JADX INFO: renamed from: a */
        void m27760a(k kVar) {
            AbstractC5564a.f24128s.mo27757f(this, kVar);
        }

        /* JADX INFO: renamed from: b */
        void m27761b() {
            Thread thread = this.f24155a;
            if (thread != null) {
                this.f24155a = null;
                LockSupport.unpark(thread);
            }
        }

        k() {
            AbstractC5564a.f24128s.mo27758g(this, Thread.currentThread());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.util.logging.Logger] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.google.common.util.concurrent.a$a] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v3 */
    static {
        boolean z8;
        Throwable th;
        b fVar;
        try {
            z8 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z8 = false;
        }
        f24126q = z8;
        f24127r = new C5570g(AbstractC5564a.class);
        Throwable r8 = null;
        r8 = null;
        try {
            fVar = new j();
            th = null;
        } catch (Error | Exception e9) {
            th = e9;
            try {
                fVar = new f(AtomicReferenceFieldUpdater.newUpdater(k.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(k.class, k.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC5564a.class, k.class, "p"), AtomicReferenceFieldUpdater.newUpdater(AbstractC5564a.class, e.class, "o"), AtomicReferenceFieldUpdater.newUpdater(AbstractC5564a.class, Object.class, "n"));
            } catch (Error | Exception e10) {
                g gVar = new g();
                r8 = e10;
                fVar = gVar;
            }
        }
        f24128s = fVar;
        if (r8 != null) {
            C5570g c5570g = f24127r;
            Logger loggerM27766a = c5570g.m27766a();
            Level level = Level.SEVERE;
            loggerM27766a.log(level, "UnsafeAtomicHelper is broken!", th);
            c5570g.m27766a().log(level, "SafeAtomicHelper is broken!", r8);
        }
        f24129t = new Object();
    }

    protected AbstractC5564a() {
    }

    /* JADX INFO: renamed from: j */
    private void m27736j(StringBuilder sb) {
        try {
            Object objM27744s = m27744s(this);
            sb.append("SUCCESS, result=[");
            m27738m(sb, objM27744s);
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (ExecutionException e9) {
            sb.append("FAILURE, cause=[");
            sb.append(e9.getCause());
            sb.append("]");
        } catch (Exception e10) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e10.getClass());
            sb.append(" thrown from get()]");
        }
    }

    /* JADX INFO: renamed from: k */
    private void m27737k(StringBuilder sb) {
        String strM5694a;
        int length = sb.length();
        sb.append("PENDING");
        try {
            strM5694a = AbstractC1320t.m5694a(m27749u());
        } catch (Exception | StackOverflowError e9) {
            strM5694a = "Exception thrown from implementation: " + e9.getClass();
        }
        if (strM5694a != null) {
            sb.append(", info=[");
            sb.append(strM5694a);
            sb.append("]");
        }
        if (isDone()) {
            sb.delete(length, sb.length());
            m27736j(sb);
        }
    }

    /* JADX INFO: renamed from: m */
    private void m27738m(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append("null");
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    /* JADX INFO: renamed from: n */
    private static CancellationException m27739n(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    /* JADX INFO: renamed from: o */
    private e m27740o(e eVar) {
        e eVar2 = eVar;
        e eVarMo27755d = f24128s.mo27755d(this, e.f24139d);
        while (eVarMo27755d != null) {
            e eVar3 = eVarMo27755d.f24142c;
            eVarMo27755d.f24142c = eVar2;
            eVar2 = eVarMo27755d;
            eVarMo27755d = eVar3;
        }
        return eVar2;
    }

    /* JADX INFO: renamed from: p */
    private static void m27741p(AbstractC5564a abstractC5564a, boolean z8) {
        abstractC5564a.m27745v();
        if (z8) {
            abstractC5564a.m27748t();
        }
        abstractC5564a.m27747l();
        e eVarM27740o = abstractC5564a.m27740o(null);
        while (eVarM27740o != null) {
            e eVar = eVarM27740o.f24142c;
            Runnable runnable = eVarM27740o.f24140a;
            Objects.requireNonNull(runnable);
            Executor executor = eVarM27740o.f24141b;
            Objects.requireNonNull(executor);
            m27742q(runnable, executor);
            eVarM27740o = eVar;
        }
    }

    /* JADX INFO: renamed from: q */
    private static void m27742q(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e9) {
            f24127r.m27766a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e9);
        }
    }

    /* JADX INFO: renamed from: r */
    private Object m27743r(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw m27739n("Task was cancelled.", ((c) obj).f24136b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f24138a);
        }
        return obj == f24129t ? AbstractC5573j.m27768a() : obj;
    }

    /* JADX INFO: renamed from: s */
    private static Object m27744s(Future future) {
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

    /* JADX INFO: renamed from: v */
    private void m27745v() {
        for (k kVarMo27756e = f24128s.mo27756e(this, k.f24154c); kVarMo27756e != null; kVarMo27756e = kVarMo27756e.f24156b) {
            kVarMo27756e.m27761b();
        }
    }

    /* JADX INFO: renamed from: w */
    private void m27746w(k kVar) {
        kVar.f24155a = null;
        while (true) {
            k kVar2 = this.f24132p;
            if (kVar2 == k.f24154c) {
                return;
            }
            k kVar3 = null;
            while (kVar2 != null) {
                k kVar4 = kVar2.f24156b;
                if (kVar2.f24155a != null) {
                    kVar3 = kVar2;
                } else if (kVar3 != null) {
                    kVar3.f24156b = kVar4;
                    if (kVar3.f24155a == null) {
                    }
                } else if (!f24128s.mo27754c(this, kVar2, kVar4)) {
                }
                kVar2 = kVar4;
            }
            return;
        }
    }

    @Override // p140P4.AbstractC1972a
    /* JADX INFO: renamed from: a */
    protected final Throwable mo9402a() {
        if (!(this instanceof h)) {
            return null;
        }
        Object obj = this.f24130n;
        if (obj instanceof d) {
            return ((d) obj).f24138a;
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z8) {
        c cVar;
        Object obj = this.f24130n;
        if (obj == null) {
            if (f24126q) {
                cVar = new c(z8, new CancellationException("Future.cancel() was called."));
            } else {
                cVar = z8 ? c.f24133c : c.f24134d;
                Objects.requireNonNull(cVar);
            }
            if (f24128s.mo27753b(this, obj, cVar)) {
                m27741p(this, z8);
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.util.concurrent.InterfaceFutureC5571h
    /* JADX INFO: renamed from: f */
    public void mo15598f(Runnable runnable, Executor executor) {
        e eVar;
        AbstractC1315o.m5663q(runnable, "Runnable was null.");
        AbstractC1315o.m5663q(executor, "Executor was null.");
        if (!isDone() && (eVar = this.f24131o) != e.f24139d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f24142c = eVar;
                if (f24128s.mo27752a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f24131o;
                }
            } while (eVar != e.f24139d);
        }
        m27742q(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public Object get(long j8, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j8);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f24130n;
        if (obj != null) {
            return m27743r(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            k kVar = this.f24132p;
            if (kVar != k.f24154c) {
                k kVar2 = new k();
                while (true) {
                    kVar2.m27760a(kVar);
                    if (f24128s.mo27754c(this, kVar, kVar2)) {
                        do {
                            AbstractC5574k.m27769a(this, nanos);
                            if (Thread.interrupted()) {
                                m27746w(kVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f24130n;
                            if (obj2 != null) {
                                return m27743r(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m27746w(kVar2);
                        break;
                    }
                    kVar = this.f24132p;
                    if (kVar == k.f24154c) {
                    }
                }
            }
            Object obj3 = this.f24130n;
            Objects.requireNonNull(obj3);
            return m27743r(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.f24130n;
            if (obj4 != null) {
                return m27743r(obj4);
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
    public boolean isCancelled() {
        return this.f24130n instanceof c;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f24130n != null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m27736j(sb);
        } else {
            m27737k(sb);
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: u */
    protected String m27749u() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* JADX INFO: renamed from: x */
    protected boolean mo27750x(Object obj) {
        if (obj == null) {
            obj = f24129t;
        }
        if (!f24128s.mo27753b(this, null, obj)) {
            return false;
        }
        m27741p(this, false);
        return true;
    }

    /* JADX INFO: renamed from: y */
    protected boolean mo27751y(Throwable th) {
        if (!f24128s.mo27753b(this, null, new d((Throwable) AbstractC1315o.m5662p(th)))) {
            return false;
        }
        m27741p(this, false);
        return true;
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.a$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class e {

        /* JADX INFO: renamed from: d */
        static final e f24139d = new e();

        /* JADX INFO: renamed from: a */
        final Runnable f24140a;

        /* JADX INFO: renamed from: b */
        final Executor f24141b;

        /* JADX INFO: renamed from: c */
        e f24142c;

        e(Runnable runnable, Executor executor) {
            this.f24140a = runnable;
            this.f24141b = executor;
        }

        e() {
            this.f24140a = null;
            this.f24141b = null;
        }
    }

    /* JADX INFO: renamed from: l */
    protected void m27747l() {
    }

    /* JADX INFO: renamed from: t */
    protected void m27748t() {
    }

    @Override // java.util.concurrent.Future
    public Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f24130n;
            if (obj2 != null) {
                return m27743r(obj2);
            }
            k kVar = this.f24132p;
            if (kVar != k.f24154c) {
                k kVar2 = new k();
                do {
                    kVar2.m27760a(kVar);
                    if (f24128s.mo27754c(this, kVar, kVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f24130n;
                            } else {
                                m27746w(kVar2);
                                throw new InterruptedException();
                            }
                        } while (!(obj != null));
                        return m27743r(obj);
                    }
                    kVar = this.f24132p;
                } while (kVar != k.f24154c);
            }
            Object obj3 = this.f24130n;
            Objects.requireNonNull(obj3);
            return m27743r(obj3);
        }
        throw new InterruptedException();
    }
}
