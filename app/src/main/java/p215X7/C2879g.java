package p215X7;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import p243a8.AbstractC3289c;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: X7.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2879g extends AbstractC3289c {

    /* JADX INFO: renamed from: d */
    public static final a f11937d = new a(null);

    /* JADX INFO: renamed from: b */
    private final X509TrustManager f11938b;

    /* JADX INFO: renamed from: c */
    private final X509TrustManagerExtensions f11939c;

    /* JADX INFO: renamed from: X7.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C2879g m13436a(X509TrustManager x509TrustManager) {
            X509TrustManagerExtensions x509TrustManagerExtensions;
            AbstractC6232n.m31003e(x509TrustManager, "trustManager");
            try {
                x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
            } catch (IllegalArgumentException unused) {
                x509TrustManagerExtensions = null;
            }
            if (x509TrustManagerExtensions != null) {
                return new C2879g(x509TrustManager, x509TrustManagerExtensions);
            }
            return null;
        }

        private a() {
        }
    }

    public C2879g(X509TrustManager x509TrustManager, X509TrustManagerExtensions x509TrustManagerExtensions) {
        AbstractC6232n.m31003e(x509TrustManager, "trustManager");
        AbstractC6232n.m31003e(x509TrustManagerExtensions, "x509TrustManagerExtensions");
        this.f11938b = x509TrustManager;
        this.f11939c = x509TrustManagerExtensions;
    }

    @Override // p243a8.AbstractC3289c
    /* JADX INFO: renamed from: a */
    public List mo13435a(List list, String str) throws SSLPeerUnverifiedException {
        AbstractC6232n.m31003e(list, "chain");
        AbstractC6232n.m31003e(str, "hostname");
        try {
            List<X509Certificate> listCheckServerTrusted = this.f11939c.checkServerTrusted((X509Certificate[]) list.toArray(new X509Certificate[0]), "RSA", str);
            AbstractC6232n.m31002d(listCheckServerTrusted, "checkServerTrusted(...)");
            return listCheckServerTrusted;
        } catch (CertificateException e9) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e9.getMessage());
            sSLPeerUnverifiedException.initCause(e9);
            throw sSLPeerUnverifiedException;
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof C2879g) && ((C2879g) obj).f11938b == this.f11938b;
    }

    public int hashCode() {
        return System.identityHashCode(this.f11938b);
    }
}
