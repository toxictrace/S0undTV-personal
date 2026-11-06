package okhttp3.internal.platform;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.SocketFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import p089J7.C1332D;
import p089J7.EnumC1333E;
import p089J7.InterfaceC1361s;
import p143P7.C1999a;
import p152Q7.C2194a;
import p169S6.AbstractC2370p;
import p243a8.AbstractC3289c;
import p243a8.C3287a;
import p243a8.C3288b;
import p243a8.InterfaceC3291e;
import p276d8.C5920e;
import p276d8.C5926h;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: okhttp3.internal.platform.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6832c {

    /* JADX INFO: renamed from: a */
    public static final a f29722a;

    /* JADX INFO: renamed from: b */
    private static volatile AbstractC6832c f29723b;

    /* JADX INFO: renamed from: c */
    private static final Logger f29724c;

    /* JADX INFO: renamed from: okhttp3.internal.platform.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public final AbstractC6832c m32666d() {
            return C6833d.f29725a.m32671a();
        }

        /* JADX INFO: renamed from: b */
        public final List m32667b(List list) {
            AbstractC6232n.m31003e(list, "protocols");
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((EnumC1333E) obj) != EnumC1333E.HTTP_1_0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(AbstractC2370p.m11047u(arrayList, 10));
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj2 = arrayList.get(i8);
                i8++;
                arrayList2.add(((EnumC1333E) obj2).toString());
            }
            return arrayList2;
        }

        /* JADX INFO: renamed from: c */
        public final byte[] m32668c(List list) {
            AbstractC6232n.m31003e(list, "protocols");
            C5920e c5920e = new C5920e();
            for (String str : m32667b(list)) {
                c5920e.writeByte(str.length());
                c5920e.mo29629m0(str);
            }
            return c5920e.m29721D0();
        }

        /* JADX INFO: renamed from: e */
        public final AbstractC6832c m32669e() {
            return AbstractC6832c.f29723b;
        }

        /* JADX INFO: renamed from: f */
        public final boolean m32670f() {
            return C6833d.f29725a.m32673c();
        }

        private a() {
        }
    }

    static {
        a aVar = new a(null);
        f29722a = aVar;
        f29723b = aVar.m32666d();
        f29724c = Logger.getLogger(C1332D.class.getName());
    }

    /* JADX INFO: renamed from: d */
    public void m32659d(SSLSocket sSLSocket) {
        AbstractC6232n.m31003e(sSLSocket, "sslSocket");
    }

    /* JADX INFO: renamed from: e */
    public AbstractC3289c mo32640e(X509TrustManager x509TrustManager) {
        AbstractC6232n.m31003e(x509TrustManager, "trustManager");
        return new C3287a(mo32641f(x509TrustManager));
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC3291e mo32641f(X509TrustManager x509TrustManager) {
        AbstractC6232n.m31003e(x509TrustManager, "trustManager");
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        return new C3288b((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo32642g(SSLSocket sSLSocket, String str, List list, C5926h c5926h);

    /* JADX INFO: renamed from: h */
    public void mo32654h(Socket socket, InetSocketAddress inetSocketAddress, int i8) throws IOException {
        AbstractC6232n.m31003e(socket, "socket");
        AbstractC6232n.m31003e(inetSocketAddress, "address");
        socket.connect(inetSocketAddress, i8);
    }

    /* JADX INFO: renamed from: i */
    public C2194a mo32643i(SSLException sSLException) {
        AbstractC6232n.m31003e(sSLException, "exception");
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final String m32660j() {
        return "OkHttp";
    }

    /* JADX INFO: renamed from: k */
    public abstract String mo32644k(SSLSocket sSLSocket);

    /* JADX INFO: renamed from: l */
    public SocketFactory m32661l() {
        SocketFactory socketFactory = SocketFactory.getDefault();
        AbstractC6232n.m31002d(socketFactory, "getDefault(...)");
        return socketFactory;
    }

    /* JADX INFO: renamed from: m */
    public Object mo32645m(String str) {
        AbstractC6232n.m31003e(str, "closer");
        if (f29724c.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public InterfaceC1361s m32662n() {
        return C1999a.f8515c;
    }

    /* JADX INFO: renamed from: o */
    public abstract boolean mo32646o(String str);

    /* JADX INFO: renamed from: p */
    public abstract void mo32647p(String str, int i8, Throwable th);

    /* JADX INFO: renamed from: q */
    public void mo32648q(String str, Object obj) {
        AbstractC6232n.m31003e(str, "message");
        if (obj == null) {
            str = str + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        mo32647p(str, 5, (Throwable) obj);
    }

    /* JADX INFO: renamed from: r */
    public SSLContext mo32649r() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        AbstractC6232n.m31002d(sSLContext, "getInstance(...)");
        return sSLContext;
    }

    /* JADX INFO: renamed from: s */
    public SSLSocketFactory m32663s(X509TrustManager x509TrustManager) {
        AbstractC6232n.m31003e(x509TrustManager, "trustManager");
        try {
            SSLContext sSLContextMo32649r = mo32649r();
            sSLContextMo32649r.init(null, new TrustManager[]{x509TrustManager}, null);
            SSLSocketFactory socketFactory = sSLContextMo32649r.getSocketFactory();
            AbstractC6232n.m31002d(socketFactory, "getSocketFactory(...)");
            return socketFactory;
        } catch (GeneralSecurityException e9) {
            throw new AssertionError("No System TLS: " + e9, e9);
        }
    }

    /* JADX INFO: renamed from: t */
    public X509TrustManager m32664t() throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        AbstractC6232n.m31000b(trustManagers);
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                AbstractC6232n.m31001c(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                return (X509TrustManager) trustManager;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unexpected default trust managers: ");
        String string = Arrays.toString(trustManagers);
        AbstractC6232n.m31002d(string, "toString(...)");
        sb.append(string);
        throw new IllegalStateException(sb.toString().toString());
    }

    public String toString() {
        String simpleName = getClass().getSimpleName();
        AbstractC6232n.m31002d(simpleName, "getSimpleName(...)");
        return simpleName;
    }
}
