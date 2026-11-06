package p215X7;

import java.util.List;
import javax.net.ssl.SSLSocket;
import okhttp3.internal.platform.AbstractC6832c;
import org.conscrypt.Conscrypt;
import p276d8.C5926h;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: X7.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2885m implements InterfaceC2887o {

    /* JADX INFO: renamed from: a */
    public static final b f11955a;

    /* JADX INFO: renamed from: b */
    private static final C2886n.a f11956b;

    /* JADX INFO: renamed from: c */
    private static final boolean f11957c;

    /* JADX INFO: renamed from: X7.m$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements C2886n.a {
        a() {
        }

        @Override // p215X7.C2886n.a
        /* JADX INFO: renamed from: a */
        public boolean mo13448a(SSLSocket sSLSocket) {
            AbstractC6232n.m31003e(sSLSocket, "sslSocket");
            return C2885m.f11955a.m13458c() && Conscrypt.isConscrypt(sSLSocket);
        }

        @Override // p215X7.C2886n.a
        /* JADX INFO: renamed from: b */
        public InterfaceC2887o mo13449b(SSLSocket sSLSocket) {
            AbstractC6232n.m31003e(sSLSocket, "sslSocket");
            return new C2885m();
        }
    }

    /* JADX INFO: renamed from: X7.m$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m13456a(int i8, int i9, int i10) {
            Conscrypt.Version version = Conscrypt.version();
            if (version == null) {
                return false;
            }
            if (version.major() != i8) {
                return version.major() > i8;
            }
            if (version.minor() != i9) {
                return version.minor() > i9;
            }
            return version.patch() >= i10;
        }

        /* JADX INFO: renamed from: b */
        public final C2886n.a m13457b() {
            return C2885m.f11956b;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m13458c() {
            return C2885m.f11957c;
        }

        private b() {
        }
    }

    static {
        b bVar = new b(null);
        f11955a = bVar;
        f11956b = new a();
        boolean z8 = false;
        try {
            Class.forName("org.conscrypt.Conscrypt$Version", false, bVar.getClass().getClassLoader());
            if (Conscrypt.isAvailable() && bVar.m13456a(2, 1, 0)) {
                z8 = true;
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        f11957c = z8;
    }

    @Override // p215X7.InterfaceC2887o
    /* JADX INFO: renamed from: a */
    public boolean mo13427a(SSLSocket sSLSocket) {
        AbstractC6232n.m31003e(sSLSocket, "sslSocket");
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // p215X7.InterfaceC2887o
    /* JADX INFO: renamed from: b */
    public boolean mo13428b() {
        return f11957c;
    }

    @Override // p215X7.InterfaceC2887o
    /* JADX INFO: renamed from: c */
    public String mo13429c(SSLSocket sSLSocket) {
        AbstractC6232n.m31003e(sSLSocket, "sslSocket");
        if (mo13427a(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // p215X7.InterfaceC2887o
    /* JADX INFO: renamed from: d */
    public void mo13430d(SSLSocket sSLSocket, String str, List list, C5926h c5926h) {
        AbstractC6232n.m31003e(sSLSocket, "sslSocket");
        AbstractC6232n.m31003e(list, "protocols");
        if (mo13427a(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) AbstractC6832c.f29722a.m32667b(list).toArray(new String[0]));
        }
    }
}
