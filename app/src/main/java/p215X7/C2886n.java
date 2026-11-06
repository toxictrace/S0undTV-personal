package p215X7;

import java.util.List;
import javax.net.ssl.SSLSocket;
import p276d8.C5926h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: X7.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2886n implements InterfaceC2887o {

    /* JADX INFO: renamed from: a */
    private final a f11958a;

    /* JADX INFO: renamed from: b */
    private InterfaceC2887o f11959b;

    /* JADX INFO: renamed from: X7.n$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo13448a(SSLSocket sSLSocket);

        /* JADX INFO: renamed from: b */
        InterfaceC2887o mo13449b(SSLSocket sSLSocket);
    }

    public C2886n(a aVar) {
        AbstractC6232n.m31003e(aVar, "socketAdapterFactory");
        this.f11958a = aVar;
    }

    /* JADX INFO: renamed from: e */
    private final synchronized InterfaceC2887o m13459e(SSLSocket sSLSocket) {
        try {
            if (this.f11959b == null && this.f11958a.mo13448a(sSLSocket)) {
                this.f11959b = this.f11958a.mo13449b(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f11959b;
    }

    @Override // p215X7.InterfaceC2887o
    /* JADX INFO: renamed from: a */
    public boolean mo13427a(SSLSocket sSLSocket) {
        AbstractC6232n.m31003e(sSLSocket, "sslSocket");
        return this.f11958a.mo13448a(sSLSocket);
    }

    @Override // p215X7.InterfaceC2887o
    /* JADX INFO: renamed from: b */
    public boolean mo13428b() {
        return true;
    }

    @Override // p215X7.InterfaceC2887o
    /* JADX INFO: renamed from: c */
    public String mo13429c(SSLSocket sSLSocket) {
        AbstractC6232n.m31003e(sSLSocket, "sslSocket");
        InterfaceC2887o interfaceC2887oM13459e = m13459e(sSLSocket);
        if (interfaceC2887oM13459e != null) {
            return interfaceC2887oM13459e.mo13429c(sSLSocket);
        }
        return null;
    }

    @Override // p215X7.InterfaceC2887o
    /* JADX INFO: renamed from: d */
    public void mo13430d(SSLSocket sSLSocket, String str, List list, C5926h c5926h) {
        AbstractC6232n.m31003e(sSLSocket, "sslSocket");
        AbstractC6232n.m31003e(list, "protocols");
        InterfaceC2887o interfaceC2887oM13459e = m13459e(sSLSocket);
        if (interfaceC2887oM13459e != null) {
            interfaceC2887oM13459e.mo13430d(sSLSocket, str, list, c5926h);
        }
    }
}
