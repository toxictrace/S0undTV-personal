package p174T2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p126O.InterfaceC1767e;
import p156R2.EnumC2248a;
import p156R2.InterfaceC2253f;
import p201W2.ExecutorServiceC2680a;
import p330j3.InterfaceC6472i;
import p366n3.AbstractC6719e;
import p366n3.AbstractC6725k;
import p375o3.AbstractC6774a;
import p375o3.AbstractC6776c;

/* JADX INFO: renamed from: T2.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C2443n implements RunnableC2439j.b, AbstractC6774a.f {

    /* JADX INFO: renamed from: M */
    private static final c f10296M = new c();

    /* JADX INFO: renamed from: A */
    private boolean f10297A;

    /* JADX INFO: renamed from: B */
    private boolean f10298B;

    /* JADX INFO: renamed from: C */
    private boolean f10299C;

    /* JADX INFO: renamed from: D */
    private InterfaceC2453x f10300D;

    /* JADX INFO: renamed from: E */
    EnumC2248a f10301E;

    /* JADX INFO: renamed from: F */
    private boolean f10302F;

    /* JADX INFO: renamed from: G */
    C2448s f10303G;

    /* JADX INFO: renamed from: H */
    private boolean f10304H;

    /* JADX INFO: renamed from: I */
    C2447r f10305I;

    /* JADX INFO: renamed from: J */
    private RunnableC2439j f10306J;

    /* JADX INFO: renamed from: K */
    private volatile boolean f10307K;

    /* JADX INFO: renamed from: L */
    private boolean f10308L;

    /* JADX INFO: renamed from: n */
    final e f10309n;

    /* JADX INFO: renamed from: o */
    private final AbstractC6776c f10310o;

    /* JADX INFO: renamed from: p */
    private final C2447r.a f10311p;

    /* JADX INFO: renamed from: q */
    private final InterfaceC1767e f10312q;

    /* JADX INFO: renamed from: r */
    private final c f10313r;

    /* JADX INFO: renamed from: s */
    private final InterfaceC2444o f10314s;

    /* JADX INFO: renamed from: t */
    private final ExecutorServiceC2680a f10315t;

    /* JADX INFO: renamed from: u */
    private final ExecutorServiceC2680a f10316u;

    /* JADX INFO: renamed from: v */
    private final ExecutorServiceC2680a f10317v;

    /* JADX INFO: renamed from: w */
    private final ExecutorServiceC2680a f10318w;

    /* JADX INFO: renamed from: x */
    private final AtomicInteger f10319x;

    /* JADX INFO: renamed from: y */
    private InterfaceC2253f f10320y;

    /* JADX INFO: renamed from: z */
    private boolean f10321z;

    /* JADX INFO: renamed from: T2.n$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class a implements Runnable {

        /* JADX INFO: renamed from: n */
        private final InterfaceC6472i f10322n;

        a(InterfaceC6472i interfaceC6472i) {
            this.f10322n = interfaceC6472i;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f10322n.mo31740g()) {
                synchronized (C2443n.this) {
                    try {
                        if (C2443n.this.f10309n.m11517d(this.f10322n)) {
                            C2443n.this.m11503e(this.f10322n);
                        }
                        C2443n.this.m11506h();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: T2.n$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class b implements Runnable {

        /* JADX INFO: renamed from: n */
        private final InterfaceC6472i f10324n;

        b(InterfaceC6472i interfaceC6472i) {
            this.f10324n = interfaceC6472i;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f10324n.mo31740g()) {
                synchronized (C2443n.this) {
                    try {
                        if (C2443n.this.f10309n.m11517d(this.f10324n)) {
                            C2443n.this.f10305I.m11521a();
                            C2443n.this.m11504f(this.f10324n);
                            C2443n.this.m11512r(this.f10324n);
                        }
                        C2443n.this.m11506h();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: T2.n$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class c {
        c() {
        }

        /* JADX INFO: renamed from: a */
        public C2447r m11514a(InterfaceC2453x interfaceC2453x, boolean z8, InterfaceC2253f interfaceC2253f, C2447r.a aVar) {
            return new C2447r(interfaceC2453x, z8, true, interfaceC2253f, aVar);
        }
    }

    /* JADX INFO: renamed from: T2.n$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class d {

        /* JADX INFO: renamed from: a */
        final InterfaceC6472i f10326a;

        /* JADX INFO: renamed from: b */
        final Executor f10327b;

        d(InterfaceC6472i interfaceC6472i, Executor executor) {
            this.f10326a = interfaceC6472i;
            this.f10327b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f10326a.equals(((d) obj).f10326a);
            }
            return false;
        }

        public int hashCode() {
            return this.f10326a.hashCode();
        }
    }

    /* JADX INFO: renamed from: T2.n$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class e implements Iterable {

        /* JADX INFO: renamed from: n */
        private final List f10328n;

        e() {
            this(new ArrayList(2));
        }

        /* JADX INFO: renamed from: f */
        private static d m11515f(InterfaceC6472i interfaceC6472i) {
            return new d(interfaceC6472i, AbstractC6719e.m32282a());
        }

        /* JADX INFO: renamed from: b */
        void m11516b(InterfaceC6472i interfaceC6472i, Executor executor) {
            this.f10328n.add(new d(interfaceC6472i, executor));
        }

        void clear() {
            this.f10328n.clear();
        }

        /* JADX INFO: renamed from: d */
        boolean m11517d(InterfaceC6472i interfaceC6472i) {
            return this.f10328n.contains(m11515f(interfaceC6472i));
        }

        /* JADX INFO: renamed from: e */
        e m11518e() {
            return new e(new ArrayList(this.f10328n));
        }

        boolean isEmpty() {
            return this.f10328n.isEmpty();
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.f10328n.iterator();
        }

        /* JADX INFO: renamed from: l */
        void m11519l(InterfaceC6472i interfaceC6472i) {
            this.f10328n.remove(m11515f(interfaceC6472i));
        }

        int size() {
            return this.f10328n.size();
        }

        e(List list) {
            this.f10328n = list;
        }
    }

    C2443n(ExecutorServiceC2680a executorServiceC2680a, ExecutorServiceC2680a executorServiceC2680a2, ExecutorServiceC2680a executorServiceC2680a3, ExecutorServiceC2680a executorServiceC2680a4, InterfaceC2444o interfaceC2444o, C2447r.a aVar, InterfaceC1767e interfaceC1767e) {
        this(executorServiceC2680a, executorServiceC2680a2, executorServiceC2680a3, executorServiceC2680a4, interfaceC2444o, aVar, interfaceC1767e, f10296M);
    }

    /* JADX INFO: renamed from: i */
    private ExecutorServiceC2680a m11499i() {
        if (this.f10297A) {
            return this.f10317v;
        }
        return this.f10298B ? this.f10318w : this.f10316u;
    }

    /* JADX INFO: renamed from: m */
    private boolean m11500m() {
        return this.f10304H || this.f10302F || this.f10307K;
    }

    /* JADX INFO: renamed from: q */
    private synchronized void m11501q() {
        if (this.f10320y == null) {
            throw new IllegalArgumentException();
        }
        this.f10309n.clear();
        this.f10320y = null;
        this.f10305I = null;
        this.f10300D = null;
        this.f10304H = false;
        this.f10307K = false;
        this.f10302F = false;
        this.f10308L = false;
        this.f10306J.m11451C(false);
        this.f10306J = null;
        this.f10303G = null;
        this.f10301E = null;
        this.f10312q.mo8434a(this);
    }

    /* JADX INFO: renamed from: a */
    synchronized void m11502a(InterfaceC6472i interfaceC6472i, Executor executor) {
        try {
            this.f10310o.mo32475c();
            this.f10309n.m11516b(interfaceC6472i, executor);
            if (this.f10302F) {
                m11507k(1);
                executor.execute(new b(interfaceC6472i));
            } else if (this.f10304H) {
                m11507k(1);
                executor.execute(new a(interfaceC6472i));
            } else {
                AbstractC6725k.m32299b(!this.f10307K, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p174T2.RunnableC2439j.b
    /* JADX INFO: renamed from: b */
    public void mo11457b(InterfaceC2453x interfaceC2453x, EnumC2248a enumC2248a, boolean z8) {
        synchronized (this) {
            this.f10300D = interfaceC2453x;
            this.f10301E = enumC2248a;
            this.f10308L = z8;
        }
        m11510o();
    }

    @Override // p174T2.RunnableC2439j.b
    /* JADX INFO: renamed from: c */
    public void mo11458c(C2448s c2448s) {
        synchronized (this) {
            this.f10303G = c2448s;
        }
        m11509n();
    }

    @Override // p174T2.RunnableC2439j.b
    /* JADX INFO: renamed from: d */
    public void mo11459d(RunnableC2439j runnableC2439j) {
        m11499i().execute(runnableC2439j);
    }

    /* JADX INFO: renamed from: e */
    void m11503e(InterfaceC6472i interfaceC6472i) {
        try {
            interfaceC6472i.mo31739c(this.f10303G);
        } catch (Throwable th) {
            throw new C2431b(th);
        }
    }

    /* JADX INFO: renamed from: f */
    void m11504f(InterfaceC6472i interfaceC6472i) {
        try {
            interfaceC6472i.mo31738b(this.f10305I, this.f10301E, this.f10308L);
        } catch (Throwable th) {
            throw new C2431b(th);
        }
    }

    /* JADX INFO: renamed from: g */
    void m11505g() {
        if (m11500m()) {
            return;
        }
        this.f10307K = true;
        this.f10306J.m11454k();
        this.f10314s.mo11490d(this, this.f10320y);
    }

    /* JADX INFO: renamed from: h */
    void m11506h() {
        C2447r c2447r;
        synchronized (this) {
            try {
                this.f10310o.mo32475c();
                AbstractC6725k.m32299b(m11500m(), "Not yet complete!");
                int iDecrementAndGet = this.f10319x.decrementAndGet();
                AbstractC6725k.m32299b(iDecrementAndGet >= 0, "Can't decrement below 0");
                if (iDecrementAndGet == 0) {
                    c2447r = this.f10305I;
                    m11501q();
                } else {
                    c2447r = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c2447r != null) {
            c2447r.m11524g();
        }
    }

    @Override // p375o3.AbstractC6774a.f
    /* JADX INFO: renamed from: j */
    public AbstractC6776c mo11453j() {
        return this.f10310o;
    }

    /* JADX INFO: renamed from: k */
    synchronized void m11507k(int i8) {
        C2447r c2447r;
        AbstractC6725k.m32299b(m11500m(), "Not yet complete!");
        if (this.f10319x.getAndAdd(i8) == 0 && (c2447r = this.f10305I) != null) {
            c2447r.m11521a();
        }
    }

    /* JADX INFO: renamed from: l */
    synchronized C2443n m11508l(InterfaceC2253f interfaceC2253f, boolean z8, boolean z9, boolean z10, boolean z11) {
        this.f10320y = interfaceC2253f;
        this.f10321z = z8;
        this.f10297A = z9;
        this.f10298B = z10;
        this.f10299C = z11;
        return this;
    }

    /* JADX INFO: renamed from: n */
    void m11509n() {
        synchronized (this) {
            try {
                this.f10310o.mo32475c();
                if (this.f10307K) {
                    m11501q();
                    return;
                }
                if (this.f10309n.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (this.f10304H) {
                    throw new IllegalStateException("Already failed once");
                }
                this.f10304H = true;
                InterfaceC2253f interfaceC2253f = this.f10320y;
                e<d> eVarM11518e = this.f10309n.m11518e();
                m11507k(eVarM11518e.size() + 1);
                this.f10314s.mo11489c(this, interfaceC2253f, null);
                for (d dVar : eVarM11518e) {
                    dVar.f10327b.execute(new a(dVar.f10326a));
                }
                m11506h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    void m11510o() {
        synchronized (this) {
            try {
                this.f10310o.mo32475c();
                if (this.f10307K) {
                    this.f10300D.mo10139b();
                    m11501q();
                    return;
                }
                if (this.f10309n.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (this.f10302F) {
                    throw new IllegalStateException("Already have resource");
                }
                this.f10305I = this.f10313r.m11514a(this.f10300D, this.f10321z, this.f10320y, this.f10311p);
                this.f10302F = true;
                e<d> eVarM11518e = this.f10309n.m11518e();
                m11507k(eVarM11518e.size() + 1);
                this.f10314s.mo11489c(this, this.f10320y, this.f10305I);
                for (d dVar : eVarM11518e) {
                    dVar.f10327b.execute(new b(dVar.f10326a));
                }
                m11506h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    boolean m11511p() {
        return this.f10299C;
    }

    /* JADX INFO: renamed from: r */
    synchronized void m11512r(InterfaceC6472i interfaceC6472i) {
        try {
            this.f10310o.mo32475c();
            this.f10309n.m11519l(interfaceC6472i);
            if (this.f10309n.isEmpty()) {
                m11505g();
                if (this.f10302F || this.f10304H) {
                    if (this.f10319x.get() == 0) {
                        m11501q();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: s */
    public synchronized void m11513s(RunnableC2439j runnableC2439j) {
        try {
            this.f10306J = runnableC2439j;
            (runnableC2439j.m11452K() ? this.f10315t : m11499i()).execute(runnableC2439j);
        } catch (Throwable th) {
            throw th;
        }
    }

    C2443n(ExecutorServiceC2680a executorServiceC2680a, ExecutorServiceC2680a executorServiceC2680a2, ExecutorServiceC2680a executorServiceC2680a3, ExecutorServiceC2680a executorServiceC2680a4, InterfaceC2444o interfaceC2444o, C2447r.a aVar, InterfaceC1767e interfaceC1767e, c cVar) {
        this.f10309n = new e();
        this.f10310o = AbstractC6776c.m32473a();
        this.f10319x = new AtomicInteger();
        this.f10315t = executorServiceC2680a;
        this.f10316u = executorServiceC2680a2;
        this.f10317v = executorServiceC2680a3;
        this.f10318w = executorServiceC2680a4;
        this.f10314s = interfaceC2444o;
        this.f10311p = aVar;
        this.f10312q = interfaceC1767e;
        this.f10313r = cVar;
    }
}
