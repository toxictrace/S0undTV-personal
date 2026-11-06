package p134O7;

import androidx.activity.AbstractC3325r;
import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLPeerUnverifiedException;
import p089J7.C1329A;
import p089J7.C1332D;
import p089J7.C1338J;
import p089J7.C1343a;
import p089J7.C1350h;
import p089J7.C1367y;
import p089J7.EnumC1333E;
import p089J7.InterfaceC1353k;
import p098K7.AbstractC1492m;
import p125N7.C1762d;
import p160R6.C2267A;
import p161R7.C2301g;
import p161R7.InterfaceC2298d;
import p170S7.C2382b;
import p179T7.C2476A;
import p179T7.C2477a;
import p179T7.C2491o;
import p179T7.C2496t;
import p179T7.C2498v;
import p179T7.C2502z;
import p179T7.EnumC2478b;
import p179T7.InterfaceC2479c;
import p243a8.C3290d;
import p276d8.C5923f0;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: O7.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1821n extends C2491o.c implements InterfaceC1353k, InterfaceC2298d.a {

    /* JADX INFO: renamed from: v */
    public static final a f8066v = new a(null);

    /* JADX INFO: renamed from: c */
    private final C1762d f8067c;

    /* JADX INFO: renamed from: d */
    private final C1822o f8068d;

    /* JADX INFO: renamed from: e */
    private final C1338J f8069e;

    /* JADX INFO: renamed from: f */
    private final Socket f8070f;

    /* JADX INFO: renamed from: g */
    private final Socket f8071g;

    /* JADX INFO: renamed from: h */
    private final C1367y f8072h;

    /* JADX INFO: renamed from: i */
    private final EnumC1333E f8073i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC1808a f8074j;

    /* JADX INFO: renamed from: k */
    private final int f8075k;

    /* JADX INFO: renamed from: l */
    private final AbstractC1814g f8076l;

    /* JADX INFO: renamed from: m */
    private C2491o f8077m;

    /* JADX INFO: renamed from: n */
    private boolean f8078n;

    /* JADX INFO: renamed from: o */
    private boolean f8079o;

    /* JADX INFO: renamed from: p */
    private int f8080p;

    /* JADX INFO: renamed from: q */
    private int f8081q;

    /* JADX INFO: renamed from: r */
    private int f8082r;

    /* JADX INFO: renamed from: s */
    private int f8083s;

    /* JADX INFO: renamed from: t */
    private final List f8084t;

    /* JADX INFO: renamed from: u */
    private long f8085u;

    /* JADX INFO: renamed from: O7.n$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    public C1821n(C1762d c1762d, C1822o c1822o, C1338J c1338j, Socket socket, Socket socket2, C1367y c1367y, EnumC1333E enumC1333E, InterfaceC1808a interfaceC1808a, int i8, AbstractC1814g abstractC1814g) {
        AbstractC6232n.m31003e(c1762d, "taskRunner");
        AbstractC6232n.m31003e(c1822o, "connectionPool");
        AbstractC6232n.m31003e(c1338j, "route");
        AbstractC6232n.m31003e(socket, "rawSocket");
        AbstractC6232n.m31003e(socket2, "javaNetSocket");
        AbstractC6232n.m31003e(enumC1333E, "protocol");
        AbstractC6232n.m31003e(interfaceC1808a, "socket");
        AbstractC6232n.m31003e(abstractC1814g, "connectionListener");
        this.f8067c = c1762d;
        this.f8068d = c1822o;
        this.f8069e = c1338j;
        this.f8070f = socket;
        this.f8071g = socket2;
        this.f8072h = c1367y;
        this.f8073i = enumC1333E;
        this.f8074j = interfaceC1808a;
        this.f8075k = i8;
        this.f8076l = abstractC1814g;
        this.f8083s = 1;
        this.f8084t = new ArrayList();
        this.f8085u = Long.MAX_VALUE;
    }

    /* JADX INFO: renamed from: A */
    private final boolean m8767A(C1329A c1329a) {
        C1367y c1367y;
        if (!AbstractC1492m.f6149b || Thread.holdsLock(this)) {
            C1329A c1329aM5986l = mo8671c().m5959a().m5986l();
            if (c1329a.m5719l() != c1329aM5986l.m5719l()) {
                return false;
            }
            if (AbstractC6232n.m30999a(c1329a.m5715g(), c1329aM5986l.m5715g())) {
                return true;
            }
            return (this.f8079o || (c1367y = this.f8072h) == null || !m8768f(c1329a, c1367y)) ? false : true;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
    }

    /* JADX INFO: renamed from: f */
    private final boolean m8768f(C1329A c1329a, C1367y c1367y) {
        List listM6168e = c1367y.m6168e();
        if (!listM6168e.isEmpty()) {
            C3290d c3290d = C3290d.f13286a;
            String strM5715g = c1329a.m5715g();
            Object obj = listM6168e.get(0);
            AbstractC6232n.m31001c(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            if (c3290d.m14730e(strM5715g, (X509Certificate) obj)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: u */
    private final boolean m8769u(List list) {
        if (AbstractC3325r.m14835a(list) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1338J c1338j = (C1338J) it.next();
            Proxy.Type type = c1338j.m5961c().type();
            Proxy.Type type2 = Proxy.Type.DIRECT;
            if (type == type2 && mo8671c().m5961c().type() == type2 && AbstractC6232n.m30999a(mo8671c().m5963e(), c1338j.m5963e())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: z */
    private final void m8770z() throws SocketException {
        this.f8071g.setSoTimeout(0);
        Object obj = this.f8076l;
        InterfaceC2479c interfaceC2479c = obj instanceof InterfaceC2479c ? (InterfaceC2479c) obj : null;
        if (interfaceC2479c == null) {
            interfaceC2479c = InterfaceC2479c.a.f10498a;
        }
        C2491o c2491oM11818a = new C2491o.a(true, this.f8067c).m11832o(this.f8074j, mo8671c().m5959a().m5986l().m5715g()).m11828k(this).m11829l(this.f8075k).m11819b(interfaceC2479c).m11818a();
        this.f8077m = c2491oM11818a;
        this.f8083s = C2491o.f10560P.m11833a().m11949d();
        C2491o.m11755F1(c2491oM11818a, false, 1, null);
    }

    /* JADX INFO: renamed from: B */
    public final void m8771B() throws SocketException {
        this.f8071g.setSoTimeout(0);
        mo8670b();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    @Override // p161R7.InterfaceC2298d.a
    /* JADX INFO: renamed from: a */
    public void mo8669a(C1820m c1820m, IOException iOException) {
        boolean z8;
        AbstractC6232n.m31003e(c1820m, "call");
        synchronized (this) {
            try {
                if (iOException instanceof C2476A) {
                    if (((C2476A) iOException).f10479n == EnumC2478b.REFUSED_STREAM) {
                        int i8 = this.f8082r + 1;
                        this.f8082r = i8;
                        if (i8 > 1) {
                            z8 = !this.f8078n;
                            this.f8078n = true;
                            this.f8080p++;
                        } else {
                            z8 = false;
                        }
                    } else if (((C2476A) iOException).f10479n == EnumC2478b.CANCEL && c1820m.m8756x()) {
                        z8 = false;
                    } else {
                        z8 = !this.f8078n;
                        this.f8078n = true;
                        this.f8080p++;
                    }
                } else if (!m8784q() || (iOException instanceof C2477a)) {
                    boolean z9 = !this.f8078n;
                    this.f8078n = true;
                    if (this.f8081q == 0) {
                        if (iOException != null) {
                            m8774g(c1820m.m8747j(), mo8671c(), iOException);
                        }
                        this.f8080p++;
                    }
                    z8 = z9;
                } else {
                    z8 = false;
                }
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z8) {
            this.f8076l.m8689h(this);
        }
    }

    @Override // p161R7.InterfaceC2298d.a
    /* JADX INFO: renamed from: b */
    public void mo8670b() {
        synchronized (this) {
            this.f8078n = true;
            C2267A c2267a = C2267A.f9604a;
        }
        this.f8076l.m8689h(this);
    }

    @Override // p161R7.InterfaceC2298d.a
    /* JADX INFO: renamed from: c */
    public C1338J mo8671c() {
        return this.f8069e;
    }

    @Override // p161R7.InterfaceC2298d.a
    public void cancel() {
        AbstractC1492m.m6953h(this.f8070f);
    }

    @Override // p179T7.C2491o.c
    /* JADX INFO: renamed from: d */
    public void mo8772d(C2491o c2491o, C2502z c2502z) {
        AbstractC6232n.m31003e(c2491o, "connection");
        AbstractC6232n.m31003e(c2502z, "settings");
        synchronized (this) {
            this.f8083s = c2502z.m11949d();
            C2267A c2267a = C2267A.f9604a;
        }
    }

    @Override // p179T7.C2491o.c
    /* JADX INFO: renamed from: e */
    public void mo8773e(C2498v c2498v) {
        AbstractC6232n.m31003e(c2498v, "stream");
        c2498v.m11891g(EnumC2478b.REFUSED_STREAM, null);
    }

    /* JADX INFO: renamed from: g */
    public final void m8774g(C1332D c1332d, C1338J c1338j, IOException iOException) {
        AbstractC6232n.m31003e(c1332d, "client");
        AbstractC6232n.m31003e(c1338j, "failedRoute");
        AbstractC6232n.m31003e(iOException, "failure");
        if (c1338j.m5961c().type() != Proxy.Type.DIRECT) {
            C1343a c1343aM5959a = c1338j.m5959a();
            c1343aM5959a.m5983i().connectFailed(c1343aM5959a.m5986l().m5724q(), c1338j.m5961c().address(), iOException);
        }
        c1332d.m5809s().m8821b(c1338j);
    }

    /* JADX INFO: renamed from: h */
    public final List m8775h() {
        return this.f8084t;
    }

    /* JADX INFO: renamed from: i */
    public final AbstractC1814g m8776i() {
        return this.f8076l;
    }

    /* JADX INFO: renamed from: j */
    public final long m8777j() {
        return this.f8085u;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m8778k() {
        return this.f8078n;
    }

    /* JADX INFO: renamed from: l */
    public final int m8779l() {
        return this.f8080p;
    }

    /* JADX INFO: renamed from: m */
    public C1367y m8780m() {
        return this.f8072h;
    }

    /* JADX INFO: renamed from: n */
    public final void m8781n() {
        synchronized (this) {
            this.f8081q++;
        }
    }

    /* JADX INFO: renamed from: o */
    public final boolean m8782o(C1343a c1343a, List list) {
        AbstractC6232n.m31003e(c1343a, "address");
        if (AbstractC1492m.f6149b && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        if (this.f8084t.size() >= this.f8083s || this.f8078n || !mo8671c().m5959a().m5978d(c1343a)) {
            return false;
        }
        if (AbstractC6232n.m30999a(c1343a.m5986l().m5715g(), m8787t().m5959a().m5986l().m5715g())) {
            return true;
        }
        if (this.f8077m == null || list == null || !m8769u(list) || c1343a.m5979e() != C3290d.f13286a || !m8767A(c1343a.m5986l())) {
            return false;
        }
        try {
            C1350h c1350hM5975a = c1343a.m5975a();
            AbstractC6232n.m31000b(c1350hM5975a);
            String strM5715g = c1343a.m5986l().m5715g();
            C1367y c1367yM8780m = m8780m();
            AbstractC6232n.m31000b(c1367yM8780m);
            c1350hM5975a.m6050b(strM5715g, c1367yM8780m.m6168e());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m8783p(boolean z8) {
        long j8;
        if (AbstractC1492m.f6149b && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        long jNanoTime = System.nanoTime();
        if (this.f8070f.isClosed() || this.f8071g.isClosed() || this.f8071g.isInputShutdown() || this.f8071g.isOutputShutdown()) {
            return false;
        }
        C2491o c2491o = this.f8077m;
        if (c2491o != null) {
            return c2491o.m11810m1(jNanoTime);
        }
        synchronized (this) {
            j8 = jNanoTime - this.f8085u;
        }
        if (j8 < 10000000000L || !z8) {
            return true;
        }
        return AbstractC1492m.m6958m(this.f8071g, this.f8074j.mo8655a());
    }

    /* JADX INFO: renamed from: q */
    public final boolean m8784q() {
        return this.f8077m != null;
    }

    /* JADX INFO: renamed from: r */
    public final InterfaceC2298d m8785r(C1332D c1332d, C2301g c2301g) throws SocketException {
        AbstractC6232n.m31003e(c1332d, "client");
        AbstractC6232n.m31003e(c2301g, "chain");
        InterfaceC1808a interfaceC1808a = this.f8074j;
        C2491o c2491o = this.f8077m;
        if (c2491o != null) {
            return new C2496t(c1332d, this, c2301g, c2491o);
        }
        this.f8071g.setSoTimeout(c2301g.m10741C());
        C5923f0 c5923f0Mo6869e = interfaceC1808a.mo8655a().mo6869e();
        long jM10753w = c2301g.m10753w();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c5923f0Mo6869e.mo29770g(jM10753w, timeUnit);
        interfaceC1808a.mo8656b().mo11118e().mo29770g(c2301g.m10739A(), timeUnit);
        return new C2382b(c1332d, this, interfaceC1808a);
    }

    /* JADX INFO: renamed from: s */
    public final void m8786s() {
        synchronized (this) {
            this.f8079o = true;
            C2267A c2267a = C2267A.f9604a;
        }
    }

    /* JADX INFO: renamed from: t */
    public C1338J m8787t() {
        return mo8671c();
    }

    public String toString() {
        Object objM6166b;
        StringBuilder sb = new StringBuilder();
        sb.append("Connection{");
        sb.append(mo8671c().m5959a().m5986l().m5715g());
        sb.append(':');
        sb.append(mo8671c().m5959a().m5986l().m5719l());
        sb.append(", proxy=");
        sb.append(mo8671c().m5961c());
        sb.append(" hostAddress=");
        sb.append(mo8671c().m5963e());
        sb.append(" cipherSuite=");
        C1367y c1367y = this.f8072h;
        if (c1367y == null || (objM6166b = c1367y.m6166b()) == null) {
            objM6166b = "none";
        }
        sb.append(objM6166b);
        sb.append(" protocol=");
        sb.append(this.f8073i);
        sb.append('}');
        return sb.toString();
    }

    /* JADX INFO: renamed from: v */
    public final void m8788v(long j8) {
        this.f8085u = j8;
    }

    /* JADX INFO: renamed from: w */
    public final void m8789w(boolean z8) {
        this.f8078n = z8;
    }

    /* JADX INFO: renamed from: x */
    public Socket m8790x() {
        return this.f8071g;
    }

    /* JADX INFO: renamed from: y */
    public final void m8791y() throws SocketException {
        this.f8085u = System.nanoTime();
        EnumC1333E enumC1333E = this.f8073i;
        if (enumC1333E == EnumC1333E.HTTP_2 || enumC1333E == EnumC1333E.H2_PRIOR_KNOWLEDGE) {
            m8770z();
        }
    }
}
