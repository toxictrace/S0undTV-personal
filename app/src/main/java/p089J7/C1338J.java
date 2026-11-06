package p089J7;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import p098K7.AbstractC1487h;
import p276d8.C5926h;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: J7.J */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1338J {

    /* JADX INFO: renamed from: a */
    private final C1343a f5385a;

    /* JADX INFO: renamed from: b */
    private final Proxy f5386b;

    /* JADX INFO: renamed from: c */
    private final InetSocketAddress f5387c;

    /* JADX INFO: renamed from: d */
    private final C5926h f5388d;

    public C1338J(C1343a c1343a, Proxy proxy, InetSocketAddress inetSocketAddress, C5926h c5926h) {
        AbstractC6232n.m31003e(c1343a, "address");
        AbstractC6232n.m31003e(proxy, "proxy");
        AbstractC6232n.m31003e(inetSocketAddress, "socketAddress");
        this.f5385a = c1343a;
        this.f5386b = proxy;
        this.f5387c = inetSocketAddress;
        this.f5388d = c5926h;
    }

    /* JADX INFO: renamed from: a */
    public final C1343a m5959a() {
        return this.f5385a;
    }

    /* JADX INFO: renamed from: b */
    public final C5926h m5960b() {
        return this.f5388d;
    }

    /* JADX INFO: renamed from: c */
    public final Proxy m5961c() {
        return this.f5386b;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m5962d() {
        if (this.f5386b.type() != Proxy.Type.HTTP) {
            return false;
        }
        return this.f5385a.m5985k() != null || this.f5385a.m5980f().contains(EnumC1333E.H2_PRIOR_KNOWLEDGE);
    }

    /* JADX INFO: renamed from: e */
    public final InetSocketAddress m5963e() {
        return this.f5387c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1338J)) {
            return false;
        }
        C1338J c1338j = (C1338J) obj;
        return AbstractC6232n.m30999a(c1338j.f5385a, this.f5385a) && AbstractC6232n.m30999a(c1338j.f5386b, this.f5386b) && AbstractC6232n.m30999a(c1338j.f5387c, this.f5387c) && AbstractC6232n.m30999a(c1338j.f5388d, this.f5388d);
    }

    public int hashCode() {
        int iHashCode = (((((527 + this.f5385a.hashCode()) * 31) + this.f5386b.hashCode()) * 31) + this.f5387c.hashCode()) * 31;
        C5926h c5926h = this.f5388d;
        return iHashCode + (c5926h != null ? c5926h.hashCode() : 0);
    }

    public String toString() {
        String hostAddress;
        StringBuilder sb = new StringBuilder();
        String strM5715g = this.f5385a.m5986l().m5715g();
        InetAddress address = this.f5387c.getAddress();
        String strM6910k = (address == null || (hostAddress = address.getHostAddress()) == null) ? null : AbstractC1487h.m6910k(hostAddress);
        if (AbstractC6817n.m32521S(strM5715g, ':', false, 2, null)) {
            sb.append("[");
            sb.append(strM5715g);
            sb.append("]");
        } else {
            sb.append(strM5715g);
        }
        if (this.f5385a.m5986l().m5719l() != this.f5387c.getPort() || AbstractC6232n.m30999a(strM5715g, strM6910k)) {
            sb.append(":");
            sb.append(this.f5385a.m5986l().m5719l());
        }
        if (!AbstractC6232n.m30999a(strM5715g, strM6910k)) {
            if (AbstractC6232n.m30999a(this.f5386b, Proxy.NO_PROXY)) {
                sb.append(" at ");
            } else {
                sb.append(" via proxy ");
            }
            if (strM6910k == null) {
                sb.append("<unresolved>");
            } else if (AbstractC6817n.m32521S(strM6910k, ':', false, 2, null)) {
                sb.append("[");
                sb.append(strM6910k);
                sb.append("]");
            } else {
                sb.append(strM6910k);
            }
            sb.append(":");
            sb.append(this.f5387c.getPort());
        }
        if (this.f5388d != null) {
            sb.append(" with ECH");
        }
        return sb.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1338J(C1343a c1343a, Proxy proxy, InetSocketAddress inetSocketAddress) {
        this(c1343a, proxy, inetSocketAddress, null);
        AbstractC6232n.m31003e(c1343a, "address");
        AbstractC6232n.m31003e(proxy, "proxy");
        AbstractC6232n.m31003e(inetSocketAddress, "socketAddress");
    }
}
