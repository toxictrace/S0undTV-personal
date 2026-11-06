package p134O7;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.security.cert.CertificateException;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import p152Q7.C2195b;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: O7.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1824q {
    /* JADX INFO: renamed from: a */
    public static final boolean m8813a(IOException iOException) {
        AbstractC6232n.m31003e(iOException, "e");
        return !(iOException instanceof C2195b);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m8814b(IOException iOException) {
        AbstractC6232n.m31003e(iOException, "e");
        if ((iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) {
            return false;
        }
        return (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException) || !(iOException instanceof SSLException)) ? false : true;
    }
}
