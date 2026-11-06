package okhttp3.internal.platform;

import android.content.Context;
import android.os.Build;
import android.os.StrictMode;
import android.security.NetworkSecurityPolicy;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import p169S6.AbstractC2370p;
import p206W7.InterfaceC2728f;
import p215X7.C2879g;
import p215X7.C2883k;
import p215X7.C2884l;
import p215X7.C2885m;
import p215X7.C2886n;
import p215X7.C2888p;
import p215X7.InterfaceC2887o;
import p243a8.AbstractC3289c;
import p243a8.InterfaceC3291e;
import p276d8.C5926h;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: okhttp3.internal.platform.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6831b extends AbstractC6832c implements InterfaceC2728f {

    /* JADX INFO: renamed from: f */
    public static final a f29715f = new a(null);

    /* JADX INFO: renamed from: g */
    private static final String f29716g = "OkHttp";

    /* JADX INFO: renamed from: h */
    private static final boolean f29717h;

    /* JADX INFO: renamed from: d */
    private Context f29718d;

    /* JADX INFO: renamed from: e */
    private final List f29719e;

    /* JADX INFO: renamed from: okhttp3.internal.platform.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC6832c m32655a() {
            if (m32657c()) {
                return new C6831b();
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public final String m32656b() {
            return C6831b.f29716g;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m32657c() {
            return C6831b.f29717h;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.platform.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b implements InterfaceC3291e {

        /* JADX INFO: renamed from: a */
        private final X509TrustManager f29720a;

        /* JADX INFO: renamed from: b */
        private final Method f29721b;

        public b(X509TrustManager x509TrustManager, Method method) {
            AbstractC6232n.m31003e(x509TrustManager, "trustManager");
            AbstractC6232n.m31003e(method, "findByIssuerAndSignatureMethod");
            this.f29720a = x509TrustManager;
            this.f29721b = method;
        }

        @Override // p243a8.InterfaceC3291e
        /* JADX INFO: renamed from: a */
        public X509Certificate mo14721a(X509Certificate x509Certificate) {
            AbstractC6232n.m31003e(x509Certificate, "cert");
            try {
                Object objInvoke = this.f29721b.invoke(this.f29720a, x509Certificate);
                AbstractC6232n.m31001c(objInvoke, "null cannot be cast to non-null type java.security.cert.TrustAnchor");
                return ((TrustAnchor) objInvoke).getTrustedCert();
            } catch (IllegalAccessException e9) {
                throw new AssertionError("unable to get issues and signature", e9);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return AbstractC6232n.m30999a(this.f29720a, bVar.f29720a) && AbstractC6232n.m30999a(this.f29721b, bVar.f29721b);
        }

        public int hashCode() {
            return (this.f29720a.hashCode() * 31) + this.f29721b.hashCode();
        }

        public String toString() {
            return "CustomTrustRootIndex(trustManager=" + this.f29720a + ", findByIssuerAndSignatureMethod=" + this.f29721b + ')';
        }
    }

    static {
        f29717h = AbstractC6832c.f29722a.m32670f() && Build.VERSION.SDK_INT < 29;
    }

    public C6831b() {
        List listO = AbstractC2370p.m11041o(C2888p.a.m13460b(C2888p.f11960j, null, 1, null), new C2886n(C2883k.f11944f.m13447d()), new C2886n(C2885m.f11955a.m13457b()), new C2886n(C2884l.f11952a.m13452a()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listO) {
            if (((InterfaceC2887o) obj).mo13428b()) {
                arrayList.add(obj);
            }
        }
        this.f29719e = arrayList;
    }

    @Override // p206W7.InterfaceC2728f
    /* JADX INFO: renamed from: a */
    public void mo12812a(Context context) {
        this.f29718d = context;
    }

    @Override // p206W7.InterfaceC2728f
    /* JADX INFO: renamed from: b */
    public Context mo12813b() {
        return this.f29718d;
    }

    @Override // okhttp3.internal.platform.AbstractC6832c
    /* JADX INFO: renamed from: e */
    public AbstractC3289c mo32640e(X509TrustManager x509TrustManager) {
        AbstractC6232n.m31003e(x509TrustManager, "trustManager");
        C2879g c2879gM13436a = C2879g.f11937d.m13436a(x509TrustManager);
        return c2879gM13436a != null ? c2879gM13436a : super.mo32640e(x509TrustManager);
    }

    @Override // okhttp3.internal.platform.AbstractC6832c
    /* JADX INFO: renamed from: f */
    public InterfaceC3291e mo32641f(X509TrustManager x509TrustManager) {
        AbstractC6232n.m31003e(x509TrustManager, "trustManager");
        try {
            StrictMode.noteSlowCall("buildTrustRootIndex");
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            AbstractC6232n.m31000b(declaredMethod);
            return new b(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.mo32641f(x509TrustManager);
        }
    }

    @Override // okhttp3.internal.platform.AbstractC6832c
    /* JADX INFO: renamed from: g */
    public void mo32642g(SSLSocket sSLSocket, String str, List list, C5926h c5926h) {
        Object next;
        AbstractC6232n.m31003e(sSLSocket, "sslSocket");
        AbstractC6232n.m31003e(list, "protocols");
        Iterator it = this.f29719e.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((InterfaceC2887o) next).mo13427a(sSLSocket));
        InterfaceC2887o interfaceC2887o = (InterfaceC2887o) next;
        if (interfaceC2887o != null) {
            interfaceC2887o.mo13430d(sSLSocket, str, list, c5926h);
        }
    }

    @Override // okhttp3.internal.platform.AbstractC6832c
    /* JADX INFO: renamed from: h */
    public void mo32654h(Socket socket, InetSocketAddress inetSocketAddress, int i8) throws IOException {
        AbstractC6232n.m31003e(socket, "socket");
        AbstractC6232n.m31003e(inetSocketAddress, "address");
        try {
            socket.connect(inetSocketAddress, i8);
        } catch (ClassCastException e9) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e9;
            }
            throw new IOException("Exception in connect", e9);
        }
    }

    @Override // okhttp3.internal.platform.AbstractC6832c
    /* JADX INFO: renamed from: k */
    public String mo32644k(SSLSocket sSLSocket) {
        Object next;
        AbstractC6232n.m31003e(sSLSocket, "sslSocket");
        Iterator it = this.f29719e.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((InterfaceC2887o) next).mo13427a(sSLSocket));
        InterfaceC2887o interfaceC2887o = (InterfaceC2887o) next;
        if (interfaceC2887o != null) {
            return interfaceC2887o.mo13429c(sSLSocket);
        }
        return null;
    }

    @Override // okhttp3.internal.platform.AbstractC6832c
    /* JADX INFO: renamed from: o */
    public boolean mo32646o(String str) {
        AbstractC6232n.m31003e(str, "hostname");
        return Build.VERSION.SDK_INT >= 24 ? NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str) : NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
    }

    @Override // okhttp3.internal.platform.AbstractC6832c
    /* JADX INFO: renamed from: p */
    public void mo32647p(String str, int i8, Throwable th) {
        AbstractC6232n.m31003e(str, "message");
        if (i8 == 5) {
            Log.w(f29716g, str, th);
        } else {
            Log.i(f29716g, str, th);
        }
    }

    @Override // okhttp3.internal.platform.AbstractC6832c
    /* JADX INFO: renamed from: r */
    public SSLContext mo32649r() {
        StrictMode.noteSlowCall("newSSLContext");
        return super.mo32649r();
    }
}
