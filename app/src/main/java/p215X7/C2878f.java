package p215X7;

import android.net.ssl.EchConfigList;
import android.net.ssl.InvalidEchDataException;
import android.net.ssl.SSLSockets;
import android.os.Build;
import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import okhttp3.internal.platform.AbstractC6832c;
import p276d8.C5926h;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: X7.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2878f implements InterfaceC2887o {

    /* JADX INFO: renamed from: a */
    public static final a f11936a = new a(null);

    /* JADX INFO: renamed from: X7.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC2887o m13433a() {
            if (m13434b()) {
                return new C2878f();
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m13434b() {
            return AbstractC6832c.f29722a.m32670f() && Build.VERSION.SDK_INT >= 37;
        }

        private a() {
        }
    }

    @Override // p215X7.InterfaceC2887o
    /* JADX INFO: renamed from: a */
    public boolean mo13427a(SSLSocket sSLSocket) {
        AbstractC6232n.m31003e(sSLSocket, "sslSocket");
        return SSLSockets.isSupportedSocket(sSLSocket);
    }

    @Override // p215X7.InterfaceC2887o
    /* JADX INFO: renamed from: b */
    public boolean mo13428b() {
        return f11936a.m13434b();
    }

    @Override // p215X7.InterfaceC2887o
    /* JADX INFO: renamed from: c */
    public String mo13429c(SSLSocket sSLSocket) {
        AbstractC6232n.m31003e(sSLSocket, "sslSocket");
        String applicationProtocol = sSLSocket.getApplicationProtocol();
        if (applicationProtocol == null || AbstractC6232n.m30999a(applicationProtocol, "")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // p215X7.InterfaceC2887o
    /* JADX INFO: renamed from: d */
    public void mo13430d(SSLSocket sSLSocket, String str, List list, C5926h c5926h) throws IOException {
        EchConfigList echConfigListFromBytes;
        AbstractC6232n.m31003e(sSLSocket, "sslSocket");
        AbstractC6232n.m31003e(list, "protocols");
        SSLSockets.setUseSessionTickets(sSLSocket, true);
        try {
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            sSLParameters.setApplicationProtocols((String[]) AbstractC6832c.f29722a.m32667b(list).toArray(new String[0]));
            sSLSocket.setSSLParameters(sSLParameters);
            if (str == null || c5926h == null) {
                return;
            }
            try {
                echConfigListFromBytes = EchConfigList.fromBytes(c5926h.mo29683N());
            } catch (InvalidEchDataException unused) {
                echConfigListFromBytes = null;
            }
            if (echConfigListFromBytes != null) {
                SSLSockets.setEchConfigList(sSLSocket, echConfigListFromBytes);
            }
        } catch (IllegalArgumentException e9) {
            throw new IOException("Android internal error", e9);
        }
    }
}
