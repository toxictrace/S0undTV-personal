package p134O7;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import okhttp3.internal.platform.AbstractC6832c;
import p089J7.AbstractC1362t;
import p089J7.C1332D;
import p089J7.C1334F;
import p089J7.C1336H;
import p089J7.InterfaceC1347e;
import p089J7.InterfaceC1348f;
import p098K7.AbstractC1489j;
import p098K7.AbstractC1492m;
import p116M7.C1664a;
import p160R6.C2267A;
import p161R7.C2295a;
import p161R7.C2296b;
import p161R7.C2301g;
import p161R7.C2304j;
import p169S6.AbstractC2370p;
import p276d8.C5916c;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: O7.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1820m implements InterfaceC1347e, Cloneable {

    /* JADX INFO: renamed from: I */
    private static final c f8038I = new c(null);

    /* JADX INFO: renamed from: J */
    private static final AtomicReferenceFieldUpdater f8039J;

    /* JADX INFO: renamed from: A */
    private boolean f8040A;

    /* JADX INFO: renamed from: B */
    private boolean f8041B;

    /* JADX INFO: renamed from: C */
    private boolean f8042C;

    /* JADX INFO: renamed from: D */
    private boolean f8043D;

    /* JADX INFO: renamed from: E */
    private volatile boolean f8044E;

    /* JADX INFO: renamed from: F */
    private volatile C1815h f8045F;

    /* JADX INFO: renamed from: G */
    private final CopyOnWriteArrayList f8046G;

    /* JADX INFO: renamed from: H */
    private final AtomicReference f8047H;

    /* JADX INFO: renamed from: n */
    private final C1332D f8048n;

    /* JADX INFO: renamed from: o */
    private final C1334F f8049o;

    /* JADX INFO: renamed from: p */
    private final boolean f8050p;

    /* JADX INFO: renamed from: q */
    private final C1822o f8051q;

    /* JADX INFO: renamed from: r */
    private volatile AbstractC1362t f8052r;

    /* JADX INFO: renamed from: s */
    private final d f8053s;

    /* JADX INFO: renamed from: t */
    private final AtomicBoolean f8054t;

    /* JADX INFO: renamed from: u */
    private Object f8055u;

    /* JADX INFO: renamed from: v */
    private InterfaceC1816i f8056v;

    /* JADX INFO: renamed from: w */
    private C1821n f8057w;

    /* JADX INFO: renamed from: x */
    private boolean f8058x;

    /* JADX INFO: renamed from: y */
    private C1815h f8059y;

    /* JADX INFO: renamed from: z */
    private boolean f8060z;

    /* JADX INFO: renamed from: O7.m$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public final class a implements Runnable {

        /* JADX INFO: renamed from: n */
        private final InterfaceC1348f f8061n;

        /* JADX INFO: renamed from: o */
        private volatile AtomicInteger f8062o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ C1820m f8063p;

        public a(C1820m c1820m, InterfaceC1348f interfaceC1348f) {
            AbstractC6232n.m31003e(interfaceC1348f, "responseCallback");
            this.f8063p = c1820m;
            this.f8061n = interfaceC1348f;
            this.f8062o = new AtomicInteger(0);
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m8758c(a aVar, RejectedExecutionException rejectedExecutionException, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                rejectedExecutionException = null;
            }
            aVar.m8760b(rejectedExecutionException);
        }

        /* JADX INFO: renamed from: a */
        public final void m8759a(ExecutorService executorService) {
            AbstractC6232n.m31003e(executorService, "executorService");
            AbstractC1492m.m6950e(this.f8063p.m8747j().m5803m());
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e9) {
                    m8760b(e9);
                    this.f8063p.m8747j().m5803m().m6112e(this);
                }
            } catch (Throwable th) {
                this.f8063p.m8747j().m5803m().m6112e(this);
                throw th;
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m8760b(RejectedExecutionException rejectedExecutionException) {
            InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
            interruptedIOException.initCause(rejectedExecutionException);
            this.f8063p.m8737A(interruptedIOException);
            this.f8061n.mo1647b(this.f8063p, interruptedIOException);
        }

        /* JADX INFO: renamed from: d */
        public final C1820m m8761d() {
            return this.f8063p;
        }

        /* JADX INFO: renamed from: e */
        public final AtomicInteger m8762e() {
            return this.f8062o;
        }

        /* JADX INFO: renamed from: f */
        public final String m8763f() {
            return this.f8063p.m8752s().m5875k().m5715g();
        }

        /* JADX INFO: renamed from: g */
        public final void m8764g(a aVar) {
            AbstractC6232n.m31003e(aVar, "other");
            this.f8062o = aVar.f8062o;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z8;
            Throwable th;
            IOException e9;
            C1332D c1332dM8747j;
            String str = "OkHttp " + this.f8063p.m8738B();
            C1820m c1820m = this.f8063p;
            Thread threadCurrentThread = Thread.currentThread();
            String name = threadCurrentThread.getName();
            threadCurrentThread.setName(str);
            try {
                c1820m.f8053s.m29706s();
                try {
                    try {
                        z8 = true;
                        try {
                            this.f8061n.mo1646a(c1820m, c1820m.m8754u());
                            c1332dM8747j = c1820m.m8747j();
                        } catch (IOException e10) {
                            e9 = e10;
                            if (z8) {
                                AbstractC6832c.f29722a.m32669e().mo32647p("Callback failure for " + c1820m.m8731G(), 4, e9);
                            } else {
                                this.f8061n.mo1647b(c1820m, e9);
                            }
                            c1332dM8747j = c1820m.m8747j();
                        } catch (Throwable th2) {
                            th = th2;
                            c1820m.cancel();
                            if (!z8) {
                                IOException iOException = new IOException("canceled due to " + th);
                                iOException.initCause(th);
                                this.f8061n.mo1647b(c1820m, iOException);
                            }
                            if (!(th instanceof InterruptedException)) {
                                throw th;
                            }
                            Thread.currentThread().interrupt();
                            c1332dM8747j = c1820m.m8747j();
                        }
                    } catch (Throwable th3) {
                        c1820m.m8747j().m5803m().m6112e(this);
                        throw th3;
                    }
                } catch (IOException e11) {
                    z8 = false;
                    e9 = e11;
                } catch (Throwable th4) {
                    z8 = false;
                    th = th4;
                }
                c1332dM8747j.m5803m().m6112e(this);
                threadCurrentThread.setName(name);
            } catch (Throwable th5) {
                threadCurrentThread.setName(name);
                throw th5;
            }
        }
    }

    /* JADX INFO: renamed from: O7.m$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b extends WeakReference {

        /* JADX INFO: renamed from: a */
        private final Object f8064a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C1820m c1820m, Object obj) {
            super(c1820m);
            AbstractC6232n.m31003e(c1820m, "referent");
            this.f8064a = obj;
        }

        /* JADX INFO: renamed from: a */
        public final Object m8765a() {
            return this.f8064a;
        }
    }

    /* JADX INFO: renamed from: O7.m$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c {
        public /* synthetic */ c(AbstractC6226h abstractC6226h) {
            this();
        }

        private c() {
        }
    }

    /* JADX INFO: renamed from: O7.m$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class d extends C5916c {
        d() {
        }

        @Override // p276d8.C5916c
        /* JADX INFO: renamed from: z */
        protected void mo8766z() {
            C1820m.this.cancel();
        }
    }

    static {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdaterNewUpdater = AtomicReferenceFieldUpdater.newUpdater(C1820m.class, AbstractC1362t.class, "r");
        AbstractC6232n.m31002d(atomicReferenceFieldUpdaterNewUpdater, "newUpdater(...)");
        f8039J = atomicReferenceFieldUpdaterNewUpdater;
    }

    public C1820m(C1332D c1332d, C1334F c1334f, boolean z8) {
        AbstractC6232n.m31003e(c1332d, "client");
        AbstractC6232n.m31003e(c1334f, "originalRequest");
        this.f8048n = c1332d;
        this.f8049o = c1334f;
        this.f8050p = z8;
        this.f8051q = c1332d.m5800j().m6070a();
        this.f8052r = c1332d.m5805o().mo6159a(this);
        d dVar = new d();
        dVar.mo29770g(c1332d.m5796f(), TimeUnit.MILLISECONDS);
        this.f8053s = dVar;
        this.f8054t = new AtomicBoolean();
        this.f8043D = true;
        this.f8046G = new CopyOnWriteArrayList();
        this.f8047H = new AtomicReference(c1334f.m5868d());
    }

    /* JADX INFO: renamed from: F */
    private final IOException m8730F(IOException iOException) {
        if (this.f8058x || !this.f8053s.m29707t()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public final String m8731G() {
        StringBuilder sb = new StringBuilder();
        sb.append(m8756x() ? "canceled " : "");
        sb.append(this.f8050p ? "web socket" : "call");
        sb.append(" to ");
        sb.append(m8738B());
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    private final IOException m8734d(IOException iOException) {
        Socket socketM8739C;
        boolean z8 = AbstractC1492m.f6149b;
        if (z8 && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        C1821n c1821n = this.f8057w;
        if (c1821n != null) {
            if (z8 && Thread.holdsLock(c1821n)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + c1821n);
            }
            synchronized (c1821n) {
                socketM8739C = m8739C();
            }
            if (this.f8057w == null) {
                if (socketM8739C != null) {
                    AbstractC1492m.m6953h(socketM8739C);
                }
                this.f8052r.m6144l(this, c1821n);
                c1821n.m8776i().m8688g(c1821n, this);
                if (socketM8739C != null) {
                    c1821n.m8776i().m8687f(c1821n);
                }
            } else if (socketM8739C != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        IOException iOExceptionM8730F = m8730F(iOException);
        if (iOException == null) {
            this.f8052r.m6136d(this);
            return iOExceptionM8730F;
        }
        AbstractC1362t abstractC1362t = this.f8052r;
        AbstractC6232n.m31000b(iOExceptionM8730F);
        abstractC1362t.m6137e(this, iOExceptionM8730F);
        return iOExceptionM8730F;
    }

    /* JADX INFO: renamed from: e */
    private final void m8735e() {
        this.f8055u = AbstractC6832c.f29722a.m32669e().mo32645m("response.body().close()");
        this.f8052r.m6138f(this);
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ IOException m8736z(C1820m c1820m, C1815h c1815h, boolean z8, boolean z9, boolean z10, boolean z11, IOException iOException, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            z8 = false;
        }
        if ((i8 & 4) != 0) {
            z9 = false;
        }
        if ((i8 & 8) != 0) {
            z10 = false;
        }
        if ((i8 & 16) != 0) {
            z11 = false;
        }
        return c1820m.m8757y(c1815h, z8, z9, z10, z11, iOException);
    }

    /* JADX INFO: renamed from: A */
    public final IOException m8737A(IOException iOException) {
        boolean z8;
        synchronized (this) {
            try {
                z8 = false;
                if (this.f8043D) {
                    this.f8043D = false;
                    if (!this.f8060z && !this.f8040A && !this.f8041B && !this.f8042C) {
                        z8 = true;
                    }
                }
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z8 ? m8734d(iOException) : iOException;
    }

    /* JADX INFO: renamed from: B */
    public final String m8738B() {
        return this.f8049o.m5875k().m5721n();
    }

    /* JADX INFO: renamed from: C */
    public final Socket m8739C() {
        C1821n c1821n = this.f8057w;
        AbstractC6232n.m31000b(c1821n);
        if (AbstractC1492m.f6149b && !Thread.holdsLock(c1821n)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + c1821n);
        }
        List listM8775h = c1821n.m8775h();
        Iterator it = listM8775h.iterator();
        int i8 = 0;
        while (true) {
            if (!it.hasNext()) {
                i8 = -1;
                break;
            }
            if (AbstractC6232n.m30999a(((Reference) it.next()).get(), this)) {
                break;
            }
            i8++;
        }
        if (i8 == -1) {
            throw new IllegalStateException("Check failed.");
        }
        listM8775h.remove(i8);
        this.f8057w = null;
        if (listM8775h.isEmpty()) {
            c1821n.m8788v(System.nanoTime());
            if (this.f8051q.m8795c(c1821n)) {
                return c1821n.m8790x();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m8740D() {
        C1815h c1815h = this.f8045F;
        if (c1815h == null || !c1815h.m8703l()) {
            return false;
        }
        InterfaceC1816i interfaceC1816i = this.f8056v;
        AbstractC6232n.m31000b(interfaceC1816i);
        InterfaceC1828u interfaceC1828uMo8719b = interfaceC1816i.mo8719b();
        C1815h c1815h2 = this.f8045F;
        return interfaceC1828uMo8719b.mo8809f(c1815h2 != null ? c1815h2.m8701j() : null);
    }

    /* JADX INFO: renamed from: E */
    public final void m8741E() {
        if (this.f8058x) {
            throw new IllegalStateException("Check failed.");
        }
        this.f8058x = true;
        this.f8053s.m29707t();
    }

    /* JADX INFO: renamed from: H */
    public final void m8742H() {
        m8741E();
        synchronized (this) {
            if (this.f8045F == null) {
                throw new IllegalStateException("Check failed.");
            }
            if (this.f8041B || this.f8042C) {
                throw new IllegalStateException("Check failed.");
            }
            if (this.f8060z) {
                throw new IllegalStateException("Check failed.");
            }
            if (!this.f8040A) {
                throw new IllegalStateException("Check failed.");
            }
            this.f8040A = false;
            this.f8041B = true;
            this.f8042C = true;
            C2267A c2267a = C2267A.f9604a;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m8743c(C1821n c1821n) {
        AbstractC6232n.m31003e(c1821n, "connection");
        if (!AbstractC1492m.f6149b || Thread.holdsLock(c1821n)) {
            if (this.f8057w != null) {
                throw new IllegalStateException("Check failed.");
            }
            this.f8057w = c1821n;
            c1821n.m8775h().add(new b(this, this.f8055u));
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + c1821n);
    }

    @Override // p089J7.InterfaceC1347e
    public void cancel() {
        if (this.f8044E) {
            return;
        }
        this.f8044E = true;
        C1815h c1815h = this.f8045F;
        if (c1815h != null) {
            c1815h.m8695d();
        }
        Iterator it = this.f8046G.iterator();
        AbstractC6232n.m31002d(it, "iterator(...)");
        while (it.hasNext()) {
            ((InterfaceC1828u.b) it.next()).cancel();
        }
        this.f8052r.m6139g(this);
    }

    @Override // p089J7.InterfaceC1347e
    /* JADX INFO: renamed from: f */
    public C1336H mo6046f() {
        if (!this.f8054t.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        this.f8053s.m29706s();
        m8735e();
        try {
            this.f8048n.m5803m().m6110b(this);
            return m8754u();
        } finally {
            this.f8048n.m5803m().m6113f(this);
        }
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public InterfaceC1347e clone() {
        return new C1820m(this.f8048n, this.f8049o, this.f8050p);
    }

    /* JADX INFO: renamed from: h */
    public final void m8745h(C1334F c1334f, boolean z8, C2301g c2301g) {
        AbstractC6232n.m31003e(c1334f, "request");
        AbstractC6232n.m31003e(c2301g, "chain");
        if (this.f8059y != null) {
            throw new IllegalStateException("Check failed.");
        }
        synchronized (this) {
            if (this.f8040A) {
                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
            }
            if (this.f8060z || this.f8042C || this.f8041B) {
                throw new IllegalStateException("Check failed.");
            }
            C2267A c2267a = C2267A.f9604a;
        }
        if (z8) {
            C1823p c1823p = new C1823p(this.f8048n.m5811u(), c2301g.m10747q().m6070a(), c2301g.m10753w(), c2301g.m10739A(), c2301g.m10746p(), c2301g.m10753w(), this.f8048n.m5782B(), c2301g.mo5760a(), this.f8048n.m5806p(), c2301g.m10742k(c1334f.m5875k()), this.f8048n.m5809s(), this, c1334f);
            this.f8056v = this.f8048n.m5806p() ? new C1818k(c1823p, this.f8048n.m5811u()) : new C1830w(c1823p);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m8746i(boolean z8) {
        C1815h c1815h;
        synchronized (this) {
            if (!this.f8043D) {
                throw new IllegalStateException("released");
            }
            C2267A c2267a = C2267A.f9604a;
        }
        if (z8 && (c1815h = this.f8045F) != null) {
            c1815h.m8697f();
        }
        this.f8059y = null;
    }

    /* JADX INFO: renamed from: j */
    public final C1332D m8747j() {
        return this.f8048n;
    }

    @Override // p089J7.InterfaceC1347e
    /* JADX INFO: renamed from: k */
    public void mo6047k(InterfaceC1348f interfaceC1348f) {
        AbstractC6232n.m31003e(interfaceC1348f, "responseCallback");
        if (!this.f8054t.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        m8735e();
        this.f8048n.m5803m().m6109a(new a(this, interfaceC1348f));
    }

    /* JADX INFO: renamed from: l */
    public final C1821n m8748l() {
        return this.f8057w;
    }

    /* JADX INFO: renamed from: o */
    public final AbstractC1362t m8749o() {
        return this.f8052r;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m8750p() {
        return this.f8050p;
    }

    /* JADX INFO: renamed from: q */
    public final C1815h m8751q() {
        return this.f8059y;
    }

    /* JADX INFO: renamed from: s */
    public final C1334F m8752s() {
        return this.f8049o;
    }

    /* JADX INFO: renamed from: t */
    public final CopyOnWriteArrayList m8753t() {
        return this.f8046G;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0078  */
    /* JADX INFO: renamed from: u */
    public final C1336H m8754u() {
        ArrayList arrayList = new ArrayList();
        AbstractC2370p.m11056y(arrayList, this.f8048n.m5813w());
        arrayList.add(new C2304j());
        arrayList.add(new C2295a());
        arrayList.add(new C1664a());
        arrayList.add(C1810c.f7973a);
        if (!this.f8050p) {
            AbstractC2370p.m11056y(arrayList, this.f8048n.m5815y());
        }
        arrayList.add(C2296b.f9635a);
        boolean z8 = false;
        try {
            try {
                C1336H c1336hMo5762c = new C2301g(this, arrayList, 0, null, this.f8049o, null, 32, null).mo5762c(this.f8049o);
                if (m8756x()) {
                    AbstractC1489j.m6925f(c1336hMo5762c);
                    throw new IOException("Canceled");
                }
                m8737A(null);
                return c1336hMo5762c;
            } catch (IOException e9) {
                z8 = true;
                IOException iOExceptionM8737A = m8737A(e9);
                AbstractC6232n.m31001c(iOExceptionM8737A, "null cannot be cast to non-null type kotlin.Throwable");
                throw iOExceptionM8737A;
            }
        } catch (Throwable th) {
            if (!z8) {
                m8737A(null);
            }
            throw th;
        }
        if (!z8) {
            m8737A(null);
        }
        throw th;
    }

    /* JADX INFO: renamed from: w */
    public final C1815h m8755w(C2301g c2301g) throws IOException {
        AbstractC6232n.m31003e(c2301g, "chain");
        synchronized (this) {
            if (!this.f8043D) {
                throw new IllegalStateException("released");
            }
            if (this.f8040A || this.f8060z || this.f8042C || this.f8041B) {
                throw new IllegalStateException("Check failed.");
            }
            C2267A c2267a = C2267A.f9604a;
        }
        InterfaceC1816i interfaceC1816i = this.f8056v;
        AbstractC6232n.m31000b(interfaceC1816i);
        C1815h c1815h = new C1815h(this, interfaceC1816i, interfaceC1816i.mo8718a().m8785r(this.f8048n, c2301g));
        this.f8059y = c1815h;
        this.f8045F = c1815h;
        synchronized (this) {
            this.f8060z = true;
            this.f8040A = true;
        }
        if (this.f8044E) {
            throw new IOException("Canceled");
        }
        return c1815h;
    }

    /* JADX INFO: renamed from: x */
    public boolean m8756x() {
        return this.f8044E;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x002d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x002f A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:8:0x0013, B:23:0x002f, B:25:0x0033, B:27:0x0037, B:29:0x003b, B:30:0x003d, B:32:0x0042, B:34:0x0046, B:36:0x004a, B:41:0x0053, B:46:0x005d, B:14:0x001d, B:17:0x0023, B:20:0x0029), top: B:58:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0033 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:8:0x0013, B:23:0x002f, B:25:0x0033, B:27:0x0037, B:29:0x003b, B:30:0x003d, B:32:0x0042, B:34:0x0046, B:36:0x004a, B:41:0x0053, B:46:0x005d, B:14:0x001d, B:17:0x0023, B:20:0x0029), top: B:58:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0037 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:8:0x0013, B:23:0x002f, B:25:0x0033, B:27:0x0037, B:29:0x003b, B:30:0x003d, B:32:0x0042, B:34:0x0046, B:36:0x004a, B:41:0x0053, B:46:0x005d, B:14:0x001d, B:17:0x0023, B:20:0x0029), top: B:58:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x003b A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:8:0x0013, B:23:0x002f, B:25:0x0033, B:27:0x0037, B:29:0x003b, B:30:0x003d, B:32:0x0042, B:34:0x0046, B:36:0x004a, B:41:0x0053, B:46:0x005d, B:14:0x001d, B:17:0x0023, B:20:0x0029), top: B:58:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0050  */
    /* JADX INFO: renamed from: y */
    public final IOException m8757y(C1815h c1815h, boolean z8, boolean z9, boolean z10, boolean z11, IOException iOException) {
        boolean z12;
        boolean z13;
        boolean z14;
        AbstractC6232n.m31003e(c1815h, "exchange");
        if (AbstractC6232n.m30999a(c1815h, this.f8045F)) {
            synchronized (this) {
                z12 = false;
                if (z8) {
                    try {
                        if (this.f8060z) {
                            if (z8) {
                                this.f8060z = false;
                            }
                            if (z9) {
                                this.f8040A = false;
                            }
                            if (z11) {
                                this.f8041B = false;
                            }
                            if (z10) {
                                this.f8042C = false;
                            }
                            if (this.f8060z) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            if (z14) {
                                z12 = true;
                            }
                            boolean z15 = z14;
                            z13 = z12;
                            z12 = z15;
                        } else if ((!z9 && this.f8040A) || ((z11 && this.f8041B) || (z10 && this.f8042C))) {
                            if (z8) {
                                this.f8060z = false;
                            }
                            if (z9) {
                                this.f8040A = false;
                            }
                            if (z11) {
                                this.f8041B = false;
                            }
                            if (z10) {
                                this.f8042C = false;
                            }
                            if (this.f8060z || this.f8040A || this.f8041B || this.f8042C) {
                                z14 = false;
                            } else {
                                z14 = true;
                            }
                            if (z14 && !this.f8043D) {
                                z12 = true;
                            }
                            boolean z16 = z14;
                            z13 = z12;
                            z12 = z16;
                        }
                        C2267A c2267a = C2267A.f9604a;
                    } catch (Throwable th) {
                        throw th;
                    }
                } else {
                    z13 = !z9 ? false : false;
                    C2267A c2267a2 = C2267A.f9604a;
                }
            }
            if (z12) {
                this.f8045F = null;
                C1821n c1821n = this.f8057w;
                if (c1821n != null) {
                    c1821n.m8781n();
                }
            }
            if (z13) {
                return m8734d(iOException);
            }
        }
        return iOException;
    }
}
