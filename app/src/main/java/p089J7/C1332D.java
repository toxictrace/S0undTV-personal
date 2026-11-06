package p089J7;

import androidx.activity.AbstractC3325r;
import java.net.Proxy;
import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.internal.platform.AbstractC6832c;
import org.joda.time.DateTimeConstants;
import p098K7.AbstractC1492m;
import p125N7.C1762d;
import p134O7.C1820m;
import p134O7.C1826s;
import p160R6.C2267A;
import p169S6.AbstractC2370p;
import p224Y7.C2983a;
import p243a8.AbstractC3289c;
import p243a8.C3290d;
import p265c8.C4391h;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: J7.D */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C1332D implements InterfaceC1347e.a {

    /* JADX INFO: renamed from: H */
    public static final b f5246H = new b(null);

    /* JADX INFO: renamed from: I */
    private static final List f5247I = AbstractC1492m.m6957l(EnumC1333E.HTTP_2, EnumC1333E.HTTP_1_1);

    /* JADX INFO: renamed from: J */
    private static final List f5248J = AbstractC1492m.m6957l(C1355m.f5610i, C1355m.f5612k);

    /* JADX INFO: renamed from: A */
    private final int f5249A;

    /* JADX INFO: renamed from: B */
    private final int f5250B;

    /* JADX INFO: renamed from: C */
    private final int f5251C;

    /* JADX INFO: renamed from: D */
    private final long f5252D;

    /* JADX INFO: renamed from: E */
    private final C1826s f5253E;

    /* JADX INFO: renamed from: F */
    private final C1762d f5254F;

    /* JADX INFO: renamed from: G */
    private final C1354l f5255G;

    /* JADX INFO: renamed from: a */
    private final C1359q f5256a;

    /* JADX INFO: renamed from: b */
    private final List f5257b;

    /* JADX INFO: renamed from: c */
    private final List f5258c;

    /* JADX INFO: renamed from: d */
    private final AbstractC1362t.c f5259d;

    /* JADX INFO: renamed from: e */
    private final boolean f5260e;

    /* JADX INFO: renamed from: f */
    private final boolean f5261f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC1344b f5262g;

    /* JADX INFO: renamed from: h */
    private final boolean f5263h;

    /* JADX INFO: renamed from: i */
    private final boolean f5264i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC1357o f5265j;

    /* JADX INFO: renamed from: k */
    private final C1345c f5266k;

    /* JADX INFO: renamed from: l */
    private final InterfaceC1361s f5267l;

    /* JADX INFO: renamed from: m */
    private final Proxy f5268m;

    /* JADX INFO: renamed from: n */
    private final ProxySelector f5269n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC1344b f5270o;

    /* JADX INFO: renamed from: p */
    private final SocketFactory f5271p;

    /* JADX INFO: renamed from: q */
    private final SSLSocketFactory f5272q;

    /* JADX INFO: renamed from: r */
    private final X509TrustManager f5273r;

    /* JADX INFO: renamed from: s */
    private final List f5274s;

    /* JADX INFO: renamed from: t */
    private final List f5275t;

    /* JADX INFO: renamed from: u */
    private final HostnameVerifier f5276u;

    /* JADX INFO: renamed from: v */
    private final C1350h f5277v;

    /* JADX INFO: renamed from: w */
    private final AbstractC3289c f5278w;

    /* JADX INFO: renamed from: x */
    private final int f5279x;

    /* JADX INFO: renamed from: y */
    private final int f5280y;

    /* JADX INFO: renamed from: z */
    private final int f5281z;

    /* JADX INFO: renamed from: J7.D$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List m5860a() {
            return C1332D.f5248J;
        }

        /* JADX INFO: renamed from: b */
        public final List m5861b() {
            return C1332D.f5247I;
        }

        private b() {
        }
    }

    public C1332D(a aVar) throws NoSuchAlgorithmException, KeyStoreException {
        ProxySelector proxySelectorM5818B;
        AbstractC6232n.m31003e(aVar, "builder");
        this.f5256a = aVar.m5847n();
        this.f5257b = AbstractC1492m.m6970y(aVar.m5854u());
        this.f5258c = AbstractC1492m.m6970y(aVar.m5856w());
        this.f5259d = aVar.m5849p();
        this.f5260e = aVar.m5820D();
        this.f5261f = aVar.m5850q();
        this.f5262g = aVar.m5838e();
        this.f5263h = aVar.m5851r();
        this.f5264i = aVar.m5852s();
        this.f5265j = aVar.m5846m();
        this.f5266k = aVar.m5839f();
        this.f5267l = aVar.m5848o();
        this.f5268m = aVar.m5859z();
        if (aVar.m5859z() != null) {
            proxySelectorM5818B = C2983a.f12469a;
        } else {
            proxySelectorM5818B = aVar.m5818B();
            if (proxySelectorM5818B == null && (proxySelectorM5818B = ProxySelector.getDefault()) == null) {
                proxySelectorM5818B = C2983a.f12469a;
            }
        }
        this.f5269n = proxySelectorM5818B;
        this.f5270o = aVar.m5817A();
        this.f5271p = aVar.m5822F();
        List listM5845l = aVar.m5845l();
        this.f5274s = listM5845l;
        this.f5275t = aVar.m5858y();
        this.f5276u = aVar.m5853t();
        this.f5279x = aVar.m5840g();
        this.f5280y = aVar.m5843j();
        this.f5281z = aVar.m5819C();
        this.f5249A = aVar.m5826J();
        this.f5250B = aVar.m5857x();
        this.f5251C = aVar.m5825I();
        this.f5252D = aVar.m5855v();
        C1826s c1826sM5821E = aVar.m5821E();
        this.f5253E = c1826sM5821E == null ? new C1826s() : c1826sM5821E;
        C1762d c1762dM5824H = aVar.m5824H();
        this.f5254F = c1762dM5824H == null ? C1762d.f7795m : c1762dM5824H;
        C1354l c1354lM5844k = aVar.m5844k();
        if (c1354lM5844k == null) {
            c1354lM5844k = new C1354l();
            aVar.m5832P(c1354lM5844k);
        }
        this.f5255G = c1354lM5844k;
        if (AbstractC3325r.m14835a(listM5845l) && listM5845l.isEmpty()) {
            this.f5272q = null;
            this.f5278w = null;
            this.f5273r = null;
            this.f5277v = C1350h.f5476d;
        } else {
            Iterator it = listM5845l.iterator();
            while (it.hasNext()) {
                if (((C1355m) it.next()).m6077f()) {
                    if (aVar.m5823G() != null) {
                        this.f5272q = aVar.m5823G();
                        AbstractC3289c abstractC3289cM5841h = aVar.m5841h();
                        AbstractC6232n.m31000b(abstractC3289cM5841h);
                        this.f5278w = abstractC3289cM5841h;
                        X509TrustManager x509TrustManagerM5827K = aVar.m5827K();
                        AbstractC6232n.m31000b(x509TrustManagerM5827K);
                        this.f5273r = x509TrustManagerM5827K;
                        this.f5277v = aVar.m5842i().m6054g(abstractC3289cM5841h);
                    } else {
                        AbstractC6832c.a aVar2 = AbstractC6832c.f29722a;
                        X509TrustManager x509TrustManagerM32664t = aVar2.m32669e().m32664t();
                        this.f5273r = x509TrustManagerM32664t;
                        this.f5272q = aVar2.m32669e().m32663s(x509TrustManagerM32664t);
                        AbstractC3289c abstractC3289cM14722a = AbstractC3289c.f13285a.m14722a(x509TrustManagerM32664t);
                        this.f5278w = abstractC3289cM14722a;
                        this.f5277v = aVar.m5842i().m6054g(abstractC3289cM14722a);
                    }
                }
            }
            this.f5272q = null;
            this.f5278w = null;
            this.f5273r = null;
            this.f5277v = C1350h.f5476d;
        }
        m5778J();
    }

    /* JADX INFO: renamed from: J */
    private final void m5778J() {
        List list = this.f5257b;
        AbstractC6232n.m31001c(list, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (list.contains(null)) {
            throw new IllegalStateException(("Null interceptor: " + this.f5257b).toString());
        }
        List list2 = this.f5258c;
        AbstractC6232n.m31001c(list2, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (list2.contains(null)) {
            throw new IllegalStateException(("Null network interceptor: " + this.f5258c).toString());
        }
        List list3 = this.f5274s;
        if (!AbstractC3325r.m14835a(list3) || !list3.isEmpty()) {
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                if (((C1355m) it.next()).m6077f()) {
                    if (this.f5272q == null) {
                        throw new IllegalStateException("sslSocketFactory == null");
                    }
                    if (this.f5278w == null) {
                        throw new IllegalStateException("certificateChainCleaner == null");
                    }
                    if (this.f5273r == null) {
                        throw new IllegalStateException("x509TrustManager == null");
                    }
                    return;
                }
            }
        }
        if (this.f5272q != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.f5278w != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.f5273r != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (!AbstractC6232n.m30999a(this.f5277v, C1350h.f5476d)) {
            throw new IllegalStateException("Check failed.");
        }
        C2267A c2267a = C2267A.f9604a;
    }

    /* JADX INFO: renamed from: A */
    public InterfaceC1341M m5781A(C1334F c1334f, AbstractC1342N abstractC1342N) {
        AbstractC6232n.m31003e(c1334f, "request");
        AbstractC6232n.m31003e(abstractC1342N, "listener");
        C4391h c4391h = new C4391h(this.f5254F, c1334f, abstractC1342N, new Random(), this.f5250B, null, this.f5252D, this.f5251C);
        c4391h.m22989r(this);
        return c4391h;
    }

    /* JADX INFO: renamed from: B */
    public final int m5782B() {
        return this.f5250B;
    }

    /* JADX INFO: renamed from: C */
    public final List m5783C() {
        return this.f5275t;
    }

    /* JADX INFO: renamed from: D */
    public final Proxy m5784D() {
        return this.f5268m;
    }

    /* JADX INFO: renamed from: E */
    public final InterfaceC1344b m5785E() {
        return this.f5270o;
    }

    /* JADX INFO: renamed from: F */
    public final ProxySelector m5786F() {
        return this.f5269n;
    }

    /* JADX INFO: renamed from: G */
    public final int m5787G() {
        return this.f5281z;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m5788H() {
        return this.f5260e;
    }

    /* JADX INFO: renamed from: I */
    public final SocketFactory m5789I() {
        return this.f5271p;
    }

    /* JADX INFO: renamed from: K */
    public final int m5790K() {
        return this.f5251C;
    }

    /* JADX INFO: renamed from: L */
    public final int m5791L() {
        return this.f5249A;
    }

    /* JADX INFO: renamed from: M */
    public final X509TrustManager m5792M() {
        return this.f5273r;
    }

    @Override // p089J7.InterfaceC1347e.a
    /* JADX INFO: renamed from: a */
    public InterfaceC1347e mo5793a(C1334F c1334f) {
        AbstractC6232n.m31003e(c1334f, "request");
        return new C1820m(this, c1334f, false);
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC1344b m5794d() {
        return this.f5262g;
    }

    /* JADX INFO: renamed from: e */
    public final C1345c m5795e() {
        return this.f5266k;
    }

    /* JADX INFO: renamed from: f */
    public final int m5796f() {
        return this.f5279x;
    }

    /* JADX INFO: renamed from: g */
    public final AbstractC3289c m5797g() {
        return this.f5278w;
    }

    /* JADX INFO: renamed from: h */
    public final C1350h m5798h() {
        return this.f5277v;
    }

    /* JADX INFO: renamed from: i */
    public final int m5799i() {
        return this.f5280y;
    }

    /* JADX INFO: renamed from: j */
    public final C1354l m5800j() {
        return this.f5255G;
    }

    /* JADX INFO: renamed from: k */
    public final List m5801k() {
        return this.f5274s;
    }

    /* JADX INFO: renamed from: l */
    public final InterfaceC1357o m5802l() {
        return this.f5265j;
    }

    /* JADX INFO: renamed from: m */
    public final C1359q m5803m() {
        return this.f5256a;
    }

    /* JADX INFO: renamed from: n */
    public final InterfaceC1361s m5804n() {
        return this.f5267l;
    }

    /* JADX INFO: renamed from: o */
    public final AbstractC1362t.c m5805o() {
        return this.f5259d;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m5806p() {
        return this.f5261f;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m5807q() {
        return this.f5263h;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m5808r() {
        return this.f5264i;
    }

    /* JADX INFO: renamed from: s */
    public final C1826s m5809s() {
        return this.f5253E;
    }

    /* JADX INFO: renamed from: t */
    public final SSLSocketFactory m5810t() {
        return this.f5272q;
    }

    /* JADX INFO: renamed from: u */
    public final C1762d m5811u() {
        return this.f5254F;
    }

    /* JADX INFO: renamed from: v */
    public final HostnameVerifier m5812v() {
        return this.f5276u;
    }

    /* JADX INFO: renamed from: w */
    public final List m5813w() {
        return this.f5257b;
    }

    /* JADX INFO: renamed from: x */
    public final long m5814x() {
        return this.f5252D;
    }

    /* JADX INFO: renamed from: y */
    public final List m5815y() {
        return this.f5258c;
    }

    /* JADX INFO: renamed from: z */
    public a m5816z() {
        return new a(this);
    }

    /* JADX INFO: renamed from: J7.D$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: A */
        private int f5282A;

        /* JADX INFO: renamed from: B */
        private int f5283B;

        /* JADX INFO: renamed from: C */
        private int f5284C;

        /* JADX INFO: renamed from: D */
        private int f5285D;

        /* JADX INFO: renamed from: E */
        private long f5286E;

        /* JADX INFO: renamed from: F */
        private C1826s f5287F;

        /* JADX INFO: renamed from: G */
        private C1762d f5288G;

        /* JADX INFO: renamed from: a */
        private C1359q f5289a;

        /* JADX INFO: renamed from: b */
        private C1354l f5290b;

        /* JADX INFO: renamed from: c */
        private final List f5291c;

        /* JADX INFO: renamed from: d */
        private final List f5292d;

        /* JADX INFO: renamed from: e */
        private AbstractC1362t.c f5293e;

        /* JADX INFO: renamed from: f */
        private boolean f5294f;

        /* JADX INFO: renamed from: g */
        private boolean f5295g;

        /* JADX INFO: renamed from: h */
        private InterfaceC1344b f5296h;

        /* JADX INFO: renamed from: i */
        private boolean f5297i;

        /* JADX INFO: renamed from: j */
        private boolean f5298j;

        /* JADX INFO: renamed from: k */
        private InterfaceC1357o f5299k;

        /* JADX INFO: renamed from: l */
        private C1345c f5300l;

        /* JADX INFO: renamed from: m */
        private InterfaceC1361s f5301m;

        /* JADX INFO: renamed from: n */
        private Proxy f5302n;

        /* JADX INFO: renamed from: o */
        private ProxySelector f5303o;

        /* JADX INFO: renamed from: p */
        private InterfaceC1344b f5304p;

        /* JADX INFO: renamed from: q */
        private SocketFactory f5305q;

        /* JADX INFO: renamed from: r */
        private SSLSocketFactory f5306r;

        /* JADX INFO: renamed from: s */
        private X509TrustManager f5307s;

        /* JADX INFO: renamed from: t */
        private List f5308t;

        /* JADX INFO: renamed from: u */
        private List f5309u;

        /* JADX INFO: renamed from: v */
        private HostnameVerifier f5310v;

        /* JADX INFO: renamed from: w */
        private C1350h f5311w;

        /* JADX INFO: renamed from: x */
        private AbstractC3289c f5312x;

        /* JADX INFO: renamed from: y */
        private int f5313y;

        /* JADX INFO: renamed from: z */
        private int f5314z;

        public a() {
            this.f5289a = new C1359q();
            this.f5291c = new ArrayList();
            this.f5292d = new ArrayList();
            this.f5293e = AbstractC1492m.m6948c(AbstractC1362t.f5657b);
            this.f5294f = true;
            this.f5295g = true;
            InterfaceC1344b interfaceC1344b = InterfaceC1344b.f5413b;
            this.f5296h = interfaceC1344b;
            this.f5297i = true;
            this.f5298j = true;
            this.f5299k = InterfaceC1357o.f5637b;
            this.f5301m = InterfaceC1361s.f5650b;
            this.f5304p = interfaceC1344b;
            this.f5305q = AbstractC6832c.f29722a.m32669e().m32661l();
            b bVar = C1332D.f5246H;
            this.f5308t = bVar.m5860a();
            this.f5309u = bVar.m5861b();
            this.f5310v = C3290d.f13286a;
            this.f5311w = C1350h.f5476d;
            this.f5314z = 10000;
            this.f5282A = 10000;
            this.f5283B = 10000;
            this.f5285D = DateTimeConstants.MILLIS_PER_MINUTE;
            this.f5286E = 1024L;
        }

        /* JADX INFO: renamed from: A */
        public final InterfaceC1344b m5817A() {
            return this.f5304p;
        }

        /* JADX INFO: renamed from: B */
        public final ProxySelector m5818B() {
            return this.f5303o;
        }

        /* JADX INFO: renamed from: C */
        public final int m5819C() {
            return this.f5282A;
        }

        /* JADX INFO: renamed from: D */
        public final boolean m5820D() {
            return this.f5294f;
        }

        /* JADX INFO: renamed from: E */
        public final C1826s m5821E() {
            return this.f5287F;
        }

        /* JADX INFO: renamed from: F */
        public final SocketFactory m5822F() {
            return this.f5305q;
        }

        /* JADX INFO: renamed from: G */
        public final SSLSocketFactory m5823G() {
            return this.f5306r;
        }

        /* JADX INFO: renamed from: H */
        public final C1762d m5824H() {
            return this.f5288G;
        }

        /* JADX INFO: renamed from: I */
        public final int m5825I() {
            return this.f5285D;
        }

        /* JADX INFO: renamed from: J */
        public final int m5826J() {
            return this.f5283B;
        }

        /* JADX INFO: renamed from: K */
        public final X509TrustManager m5827K() {
            return this.f5307s;
        }

        /* JADX INFO: renamed from: L */
        public final a m5828L(List list) {
            AbstractC6232n.m31003e(list, "protocols");
            List listM0 = AbstractC2370p.m11091m0(list);
            EnumC1333E enumC1333E = EnumC1333E.H2_PRIOR_KNOWLEDGE;
            if (!listM0.contains(enumC1333E) && !listM0.contains(EnumC1333E.HTTP_1_1)) {
                throw new IllegalArgumentException(("protocols must contain h2_prior_knowledge or http/1.1: " + listM0).toString());
            }
            if (listM0.contains(enumC1333E) && listM0.size() > 1) {
                throw new IllegalArgumentException(("protocols containing h2_prior_knowledge cannot use other protocols: " + listM0).toString());
            }
            if (listM0.contains(EnumC1333E.HTTP_1_0)) {
                throw new IllegalArgumentException(("protocols must not contain http/1.0: " + listM0).toString());
            }
            AbstractC6232n.m31001c(listM0, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Protocol?>");
            if (listM0.contains(null)) {
                throw new IllegalArgumentException("protocols must not contain null");
            }
            listM0.remove(EnumC1333E.SPDY_3);
            if (!AbstractC6232n.m30999a(listM0, this.f5309u)) {
                this.f5287F = null;
            }
            List listUnmodifiableList = Collections.unmodifiableList(listM0);
            AbstractC6232n.m31002d(listUnmodifiableList, "unmodifiableList(...)");
            this.f5309u = listUnmodifiableList;
            return this;
        }

        /* JADX INFO: renamed from: M */
        public final a m5829M(Proxy proxy) {
            if (!AbstractC6232n.m30999a(proxy, this.f5302n)) {
                this.f5287F = null;
            }
            this.f5302n = proxy;
            return this;
        }

        /* JADX INFO: renamed from: N */
        public final a m5830N(InterfaceC1344b interfaceC1344b) {
            AbstractC6232n.m31003e(interfaceC1344b, "proxyAuthenticator");
            if (!AbstractC6232n.m30999a(interfaceC1344b, this.f5304p)) {
                this.f5287F = null;
            }
            this.f5304p = interfaceC1344b;
            return this;
        }

        /* JADX INFO: renamed from: O */
        public final a m5831O(long j8, TimeUnit timeUnit) {
            AbstractC6232n.m31003e(timeUnit, "unit");
            this.f5282A = AbstractC1492m.m6952g("timeout", j8, timeUnit);
            return this;
        }

        /* JADX INFO: renamed from: P */
        public final void m5832P(C1354l c1354l) {
            this.f5290b = c1354l;
        }

        /* JADX INFO: renamed from: Q */
        public final a m5833Q(long j8, TimeUnit timeUnit) {
            AbstractC6232n.m31003e(timeUnit, "unit");
            this.f5283B = AbstractC1492m.m6952g("timeout", j8, timeUnit);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C1332D m5834a() {
            return new C1332D(this);
        }

        /* JADX INFO: renamed from: b */
        public final a m5835b(C1345c c1345c) {
            this.f5300l = c1345c;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final a m5836c(long j8, TimeUnit timeUnit) {
            AbstractC6232n.m31003e(timeUnit, "unit");
            this.f5314z = AbstractC1492m.m6952g("timeout", j8, timeUnit);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public final a m5837d(AbstractC1362t abstractC1362t) {
            AbstractC6232n.m31003e(abstractC1362t, "eventListener");
            this.f5293e = AbstractC1492m.m6948c(abstractC1362t);
            return this;
        }

        /* JADX INFO: renamed from: e */
        public final InterfaceC1344b m5838e() {
            return this.f5296h;
        }

        /* JADX INFO: renamed from: f */
        public final C1345c m5839f() {
            return this.f5300l;
        }

        /* JADX INFO: renamed from: g */
        public final int m5840g() {
            return this.f5313y;
        }

        /* JADX INFO: renamed from: h */
        public final AbstractC3289c m5841h() {
            return this.f5312x;
        }

        /* JADX INFO: renamed from: i */
        public final C1350h m5842i() {
            return this.f5311w;
        }

        /* JADX INFO: renamed from: j */
        public final int m5843j() {
            return this.f5314z;
        }

        /* JADX INFO: renamed from: k */
        public final C1354l m5844k() {
            return this.f5290b;
        }

        /* JADX INFO: renamed from: l */
        public final List m5845l() {
            return this.f5308t;
        }

        /* JADX INFO: renamed from: m */
        public final InterfaceC1357o m5846m() {
            return this.f5299k;
        }

        /* JADX INFO: renamed from: n */
        public final C1359q m5847n() {
            return this.f5289a;
        }

        /* JADX INFO: renamed from: o */
        public final InterfaceC1361s m5848o() {
            return this.f5301m;
        }

        /* JADX INFO: renamed from: p */
        public final AbstractC1362t.c m5849p() {
            return this.f5293e;
        }

        /* JADX INFO: renamed from: q */
        public final boolean m5850q() {
            return this.f5295g;
        }

        /* JADX INFO: renamed from: r */
        public final boolean m5851r() {
            return this.f5297i;
        }

        /* JADX INFO: renamed from: s */
        public final boolean m5852s() {
            return this.f5298j;
        }

        /* JADX INFO: renamed from: t */
        public final HostnameVerifier m5853t() {
            return this.f5310v;
        }

        /* JADX INFO: renamed from: u */
        public final List m5854u() {
            return this.f5291c;
        }

        /* JADX INFO: renamed from: v */
        public final long m5855v() {
            return this.f5286E;
        }

        /* JADX INFO: renamed from: w */
        public final List m5856w() {
            return this.f5292d;
        }

        /* JADX INFO: renamed from: x */
        public final int m5857x() {
            return this.f5284C;
        }

        /* JADX INFO: renamed from: y */
        public final List m5858y() {
            return this.f5309u;
        }

        /* JADX INFO: renamed from: z */
        public final Proxy m5859z() {
            return this.f5302n;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(C1332D c1332d) {
            this();
            AbstractC6232n.m31003e(c1332d, "okHttpClient");
            this.f5289a = c1332d.m5803m();
            this.f5290b = c1332d.m5800j();
            AbstractC2370p.m11056y(this.f5291c, c1332d.m5813w());
            AbstractC2370p.m11056y(this.f5292d, c1332d.m5815y());
            this.f5293e = c1332d.m5805o();
            this.f5294f = c1332d.m5788H();
            this.f5295g = c1332d.m5806p();
            this.f5296h = c1332d.m5794d();
            this.f5297i = c1332d.m5807q();
            this.f5298j = c1332d.m5808r();
            this.f5299k = c1332d.m5802l();
            this.f5300l = c1332d.m5795e();
            this.f5301m = c1332d.m5804n();
            this.f5302n = c1332d.m5784D();
            this.f5303o = c1332d.m5786F();
            this.f5304p = c1332d.m5785E();
            this.f5305q = c1332d.m5789I();
            this.f5306r = c1332d.m5810t();
            this.f5307s = c1332d.m5792M();
            this.f5308t = c1332d.m5801k();
            this.f5309u = c1332d.m5783C();
            this.f5310v = c1332d.m5812v();
            this.f5311w = c1332d.m5798h();
            this.f5312x = c1332d.m5797g();
            this.f5313y = c1332d.m5796f();
            this.f5314z = c1332d.m5799i();
            this.f5282A = c1332d.m5787G();
            this.f5283B = c1332d.m5791L();
            this.f5284C = c1332d.m5782B();
            this.f5285D = c1332d.m5790K();
            this.f5286E = c1332d.m5814x();
            this.f5287F = c1332d.m5809s();
            this.f5288G = c1332d.m5811u();
        }
    }

    public C1332D() {
        this(new a());
    }
}
