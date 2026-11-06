package p107L7;

import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.util.List;
import p089J7.C1329A;
import p089J7.C1334F;
import p089J7.C1336H;
import p089J7.C1338J;
import p089J7.C1343a;
import p089J7.C1351i;
import p089J7.C1358p;
import p089J7.InterfaceC1344b;
import p089J7.InterfaceC1361s;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: L7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1582a implements InterfaceC1344b {

    /* JADX INFO: renamed from: d */
    private final InterfaceC1361s f6821d;

    /* JADX INFO: renamed from: L7.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f6822a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f6822a = iArr;
        }
    }

    public C1582a(InterfaceC1361s interfaceC1361s) {
        AbstractC6232n.m31003e(interfaceC1361s, "defaultDns");
        this.f6821d = interfaceC1361s;
    }

    /* JADX INFO: renamed from: b */
    private final InetAddress m7413b(Proxy proxy, C1329A c1329a, InterfaceC1361s interfaceC1361s) {
        Proxy.Type type = proxy.type();
        if ((type == null ? -1 : a.f6822a[type.ordinal()]) == 1) {
            return (InetAddress) AbstractC2370p.m11066N(interfaceC1361s.mo6117a(c1329a.m5715g()));
        }
        SocketAddress socketAddressAddress = proxy.address();
        AbstractC6232n.m31001c(socketAddressAddress, "null cannot be cast to non-null type java.net.InetSocketAddress");
        InetAddress address = ((InetSocketAddress) socketAddressAddress).getAddress();
        AbstractC6232n.m31002d(address, "getAddress(...)");
        return address;
    }

    @Override // p089J7.InterfaceC1344b
    /* JADX INFO: renamed from: a */
    public C1334F mo5987a(C1338J c1338j, C1336H c1336h) {
        Proxy proxyM5961c;
        InterfaceC1361s interfaceC1361sM5977c;
        PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication;
        C1343a c1343aM5959a;
        AbstractC6232n.m31003e(c1336h, "response");
        List<C1351i> listM5924m = c1336h.m5924m();
        C1334F c1334fM5929y0 = c1336h.m5929y0();
        C1329A c1329aM5875k = c1334fM5929y0.m5875k();
        boolean z8 = c1336h.m5925n() == 407;
        if (c1338j == null || (proxyM5961c = c1338j.m5961c()) == null) {
            proxyM5961c = Proxy.NO_PROXY;
        }
        for (C1351i c1351i : listM5924m) {
            if (AbstractC6817n.m32622C("Basic", c1351i.m6060c(), true)) {
                if (c1338j == null || (c1343aM5959a = c1338j.m5959a()) == null || (interfaceC1361sM5977c = c1343aM5959a.m5977c()) == null) {
                    interfaceC1361sM5977c = this.f6821d;
                }
                if (z8) {
                    SocketAddress socketAddressAddress = proxyM5961c.address();
                    AbstractC6232n.m31001c(socketAddressAddress, "null cannot be cast to non-null type java.net.InetSocketAddress");
                    InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                    String hostName = inetSocketAddress.getHostName();
                    AbstractC6232n.m31000b(proxyM5961c);
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(hostName, m7413b(proxyM5961c, c1329aM5875k, interfaceC1361sM5977c), inetSocketAddress.getPort(), c1329aM5875k.m5723p(), c1351i.m6059b(), c1351i.m6060c(), c1329aM5875k.m5725r(), Authenticator.RequestorType.PROXY);
                } else {
                    String strM5715g = c1329aM5875k.m5715g();
                    AbstractC6232n.m31000b(proxyM5961c);
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(strM5715g, m7413b(proxyM5961c, c1329aM5875k, interfaceC1361sM5977c), c1329aM5875k.m5719l(), c1329aM5875k.m5723p(), c1351i.m6059b(), c1351i.m6060c(), c1329aM5875k.m5725r(), Authenticator.RequestorType.SERVER);
                }
                if (passwordAuthenticationRequestPasswordAuthentication != null) {
                    String str = z8 ? "Proxy-Authorization" : "Authorization";
                    String userName = passwordAuthenticationRequestPasswordAuthentication.getUserName();
                    AbstractC6232n.m31002d(userName, "getUserName(...)");
                    char[] password = passwordAuthenticationRequestPasswordAuthentication.getPassword();
                    AbstractC6232n.m31002d(password, "getPassword(...)");
                    return c1334fM5929y0.m5874j().m5888m(str, C1358p.m6104b(userName, new String(password), c1351i.m6058a())).m5878b();
                }
            }
        }
        return null;
    }

    public /* synthetic */ C1582a(InterfaceC1361s interfaceC1361s, int i8, AbstractC6226h abstractC6226h) {
        this((i8 & 1) != 0 ? InterfaceC1361s.f5650b : interfaceC1361s);
    }
}
