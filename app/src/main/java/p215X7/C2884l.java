package p215X7;

import java.util.List;
import javax.net.ssl.SSLSocket;
import okhttp3.internal.platform.AbstractC6832c;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;
import p276d8.C5926h;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: X7.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2884l implements InterfaceC2887o {

    /* JADX INFO: renamed from: a */
    public static final b f11952a;

    /* JADX INFO: renamed from: b */
    private static final C2886n.a f11953b;

    /* JADX INFO: renamed from: c */
    private static final boolean f11954c;

    /* JADX INFO: renamed from: X7.l$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements C2886n.a {
        a() {
        }

        @Override // p215X7.C2886n.a
        /* JADX INFO: renamed from: a */
        public boolean mo13448a(SSLSocket sSLSocket) {
            AbstractC6232n.m31003e(sSLSocket, "sslSocket");
            C2884l.f11952a.m13453b();
            return false;
        }

        @Override // p215X7.C2886n.a
        /* JADX INFO: renamed from: b */
        public InterfaceC2887o mo13449b(SSLSocket sSLSocket) {
            AbstractC6232n.m31003e(sSLSocket, "sslSocket");
            return new C2884l();
        }
    }

    /* JADX INFO: renamed from: X7.l$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C2886n.a m13452a() {
            return C2884l.f11953b;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m13453b() {
            return C2884l.f11954c;
        }

        private b() {
        }
    }

    static {
        b bVar = new b(null);
        f11952a = bVar;
        f11953b = new a();
        boolean z8 = false;
        try {
            Class.forName("org.bouncycastle.jsse.provider.BouncyCastleJsseProvider", false, bVar.getClass().getClassLoader());
            z8 = true;
        } catch (ClassNotFoundException unused) {
        }
        f11954c = z8;
    }

    @Override // p215X7.InterfaceC2887o
    /* JADX INFO: renamed from: a */
    public boolean mo13427a(SSLSocket sSLSocket) {
        AbstractC6232n.m31003e(sSLSocket, "sslSocket");
        return false;
    }

    @Override // p215X7.InterfaceC2887o
    /* JADX INFO: renamed from: b */
    public boolean mo13428b() {
        return f11954c;
    }

    @Override // p215X7.InterfaceC2887o
    /* JADX INFO: renamed from: c */
    public String mo13429c(SSLSocket sSLSocket) {
        AbstractC6232n.m31003e(sSLSocket, "sslSocket");
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null || AbstractC6232n.m30999a(applicationProtocol, "")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // p215X7.InterfaceC2887o
    /* JADX INFO: renamed from: d */
    public void mo13430d(SSLSocket sSLSocket, String str, List list, C5926h c5926h) {
        AbstractC6232n.m31003e(sSLSocket, "sslSocket");
        AbstractC6232n.m31003e(list, "protocols");
        if (mo13427a(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            parameters.setApplicationProtocols((String[]) AbstractC6832c.f29722a.m32667b(list).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }
}
