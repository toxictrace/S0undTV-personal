package p134O7;

import java.lang.ref.Reference;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import okhttp3.internal.platform.AbstractC6832c;
import p089J7.C1343a;
import p098K7.AbstractC1492m;
import p125N7.AbstractC1759a;
import p125N7.C1761c;
import p125N7.C1762d;
import p160R6.C2267A;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: O7.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1822o {

    /* JADX INFO: renamed from: g */
    public static final a f8086g = new a(null);

    /* JADX INFO: renamed from: a */
    private final int f8087a;

    /* JADX INFO: renamed from: b */
    private final AbstractC1814g f8088b;

    /* JADX INFO: renamed from: c */
    private final long f8089c;

    /* JADX INFO: renamed from: d */
    private final C1761c f8090d;

    /* JADX INFO: renamed from: e */
    private final b f8091e;

    /* JADX INFO: renamed from: f */
    private final ConcurrentLinkedQueue f8092f;

    /* JADX INFO: renamed from: O7.o$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: O7.o$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b extends AbstractC1759a {
        b(String str) {
            super(str, false, 2, null);
        }

        @Override // p125N7.AbstractC1759a
        /* JADX INFO: renamed from: h */
        public long mo7941h() {
            return C1822o.this.m8794b(System.nanoTime());
        }
    }

    public C1822o(C1762d c1762d, int i8, long j8, TimeUnit timeUnit, AbstractC1814g abstractC1814g) {
        AbstractC6232n.m31003e(c1762d, "taskRunner");
        AbstractC6232n.m31003e(timeUnit, "timeUnit");
        AbstractC6232n.m31003e(abstractC1814g, "connectionListener");
        this.f8087a = i8;
        this.f8088b = abstractC1814g;
        this.f8089c = timeUnit.toNanos(j8);
        this.f8090d = c1762d.m8423k();
        this.f8091e = new b(AbstractC1492m.f6150c + " ConnectionPool connection closer");
        this.f8092f = new ConcurrentLinkedQueue();
        if (j8 > 0) {
            return;
        }
        throw new IllegalArgumentException(("keepAliveDuration <= 0: " + j8).toString());
    }

    /* JADX INFO: renamed from: e */
    private final int m8792e(C1821n c1821n, long j8) {
        if (AbstractC1492m.f6149b && !Thread.holdsLock(c1821n)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + c1821n);
        }
        List listM8775h = c1821n.m8775h();
        int i8 = 0;
        while (i8 < listM8775h.size()) {
            Reference reference = (Reference) listM8775h.get(i8);
            if (reference.get() != null) {
                i8++;
            } else {
                AbstractC6232n.m31001c(reference, "null cannot be cast to non-null type okhttp3.internal.connection.RealCall.CallReference");
                AbstractC6832c.f29722a.m32669e().mo32648q("A connection to " + c1821n.m8787t().m5959a().m5986l() + " was leaked. Did you forget to close a response body?", ((C1820m.b) reference).m8765a());
                listM8775h.remove(i8);
                if (listM8775h.isEmpty()) {
                    c1821n.m8788v(j8 - this.f8089c);
                    return 0;
                }
            }
        }
        return listM8775h.size();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0032 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:9:0x0029, B:14:0x0032, B:17:0x0039), top: B:38:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:17:0x0039 A[Catch: all -> 0x0030, TRY_LEAVE, TryCatch #0 {all -> 0x0030, blocks: (B:9:0x0029, B:14:0x0032, B:17:0x0039), top: B:38:0x0029 }] */
    /* JADX INFO: renamed from: a */
    public final C1821n m8793a(boolean z8, C1343a c1343a, C1820m c1820m, List list, boolean z9) {
        boolean z10;
        boolean zM8778k;
        Socket socketM8739C;
        AbstractC6232n.m31003e(c1343a, "address");
        AbstractC6232n.m31003e(c1820m, "call");
        Iterator it = this.f8092f.iterator();
        AbstractC6232n.m31002d(it, "iterator(...)");
        while (it.hasNext()) {
            C1821n c1821n = (C1821n) it.next();
            AbstractC6232n.m31000b(c1821n);
            synchronized (c1821n) {
                z10 = false;
                if (z9) {
                    try {
                        if (c1821n.m8784q()) {
                            if (!c1821n.m8782o(c1343a, list)) {
                                c1820m.m8743c(c1821n);
                                z10 = true;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } else if (!c1821n.m8782o(c1343a, list)) {
                    c1820m.m8743c(c1821n);
                    z10 = true;
                }
            }
            if (z10) {
                if (c1821n.m8783p(z8)) {
                    return c1821n;
                }
                synchronized (c1821n) {
                    zM8778k = c1821n.m8778k();
                    c1821n.m8789w(true);
                    socketM8739C = c1820m.m8739C();
                }
                if (socketM8739C != null) {
                    AbstractC1492m.m6953h(socketM8739C);
                    this.f8088b.m8687f(c1821n);
                } else if (!zM8778k) {
                    this.f8088b.m8689h(c1821n);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final long m8794b(long j8) {
        long j9 = (j8 - this.f8089c) + 1;
        Iterator it = this.f8092f.iterator();
        AbstractC6232n.m31002d(it, "iterator(...)");
        C1821n c1821n = null;
        long j10 = Long.MAX_VALUE;
        int i8 = 0;
        C1821n c1821n2 = null;
        C1821n c1821n3 = null;
        int i9 = 0;
        while (it.hasNext()) {
            C1821n c1821n4 = (C1821n) it.next();
            AbstractC6232n.m31000b(c1821n4);
            synchronized (c1821n4) {
                if (m8792e(c1821n4, j8) > 0) {
                    i9++;
                } else {
                    long jM8777j = c1821n4.m8777j();
                    if (jM8777j < j9) {
                        c1821n2 = c1821n4;
                        j9 = jM8777j;
                    }
                    i8++;
                    if (jM8777j < j10) {
                        c1821n3 = c1821n4;
                        j10 = jM8777j;
                    }
                }
                C2267A c2267a = C2267A.f9604a;
            }
        }
        if (c1821n2 != null) {
            c1821n = c1821n2;
        } else if (i8 > this.f8087a) {
            j9 = j10;
            c1821n = c1821n3;
        } else {
            j9 = -1;
        }
        if (c1821n == null) {
            if (c1821n3 != null) {
                return (j10 + this.f8089c) - j8;
            }
            if (i9 > 0) {
                return this.f8089c;
            }
            return -1L;
        }
        synchronized (c1821n) {
            if (!c1821n.m8775h().isEmpty()) {
                return 0L;
            }
            if (c1821n.m8777j() != j9) {
                return 0L;
            }
            c1821n.m8789w(true);
            this.f8092f.remove(c1821n);
            AbstractC1492m.m6953h(c1821n.m8790x());
            this.f8088b.m8687f(c1821n);
            if (this.f8092f.isEmpty()) {
                this.f8090d.m8397a();
            }
            return 0L;
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m8795c(C1821n c1821n) {
        AbstractC6232n.m31003e(c1821n, "connection");
        if (AbstractC1492m.f6149b && !Thread.holdsLock(c1821n)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + c1821n);
        }
        if (!c1821n.m8778k() && this.f8087a != 0) {
            m8798g();
            return false;
        }
        c1821n.m8789w(true);
        this.f8092f.remove(c1821n);
        if (this.f8092f.isEmpty()) {
            this.f8090d.m8397a();
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC1814g m8796d() {
        return this.f8088b;
    }

    /* JADX INFO: renamed from: f */
    public final void m8797f(C1821n c1821n) {
        AbstractC6232n.m31003e(c1821n, "connection");
        if (!AbstractC1492m.f6149b || Thread.holdsLock(c1821n)) {
            this.f8092f.add(c1821n);
            m8798g();
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + c1821n);
    }

    /* JADX INFO: renamed from: g */
    public final void m8798g() {
        C1761c.m8396m(this.f8090d, this.f8091e, 0L, 2, null);
    }
}
