package p089J7;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import p098K7.AbstractC1492m;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: J7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1343a {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1361s f5401a;

    /* JADX INFO: renamed from: b */
    private final SocketFactory f5402b;

    /* JADX INFO: renamed from: c */
    private final SSLSocketFactory f5403c;

    /* JADX INFO: renamed from: d */
    private final HostnameVerifier f5404d;

    /* JADX INFO: renamed from: e */
    private final C1350h f5405e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC1344b f5406f;

    /* JADX INFO: renamed from: g */
    private final Proxy f5407g;

    /* JADX INFO: renamed from: h */
    private final ProxySelector f5408h;

    /* JADX INFO: renamed from: i */
    private final C1329A f5409i;

    /* JADX INFO: renamed from: j */
    private final List f5410j;

    /* JADX INFO: renamed from: k */
    private final List f5411k;

    public C1343a(String str, int i8, InterfaceC1361s interfaceC1361s, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, C1350h c1350h, InterfaceC1344b interfaceC1344b, Proxy proxy, List list, List list2, ProxySelector proxySelector) {
        AbstractC6232n.m31003e(str, "uriHost");
        AbstractC6232n.m31003e(interfaceC1361s, "dns");
        AbstractC6232n.m31003e(socketFactory, "socketFactory");
        AbstractC6232n.m31003e(interfaceC1344b, "proxyAuthenticator");
        AbstractC6232n.m31003e(list, "protocols");
        AbstractC6232n.m31003e(list2, "connectionSpecs");
        AbstractC6232n.m31003e(proxySelector, "proxySelector");
        this.f5401a = interfaceC1361s;
        this.f5402b = socketFactory;
        this.f5403c = sSLSocketFactory;
        this.f5404d = hostnameVerifier;
        this.f5405e = c1350h;
        this.f5406f = interfaceC1344b;
        this.f5407g = proxy;
        this.f5408h = proxySelector;
        this.f5409i = new C1329A.a().m5747q(sSLSocketFactory != null ? "https" : "http").m5742e(str).m5745l(i8).m5739a();
        this.f5410j = AbstractC1492m.m6970y(list);
        this.f5411k = AbstractC1492m.m6970y(list2);
    }

    /* JADX INFO: renamed from: a */
    public final C1350h m5975a() {
        return this.f5405e;
    }

    /* JADX INFO: renamed from: b */
    public final List m5976b() {
        return this.f5411k;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC1361s m5977c() {
        return this.f5401a;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m5978d(C1343a c1343a) {
        AbstractC6232n.m31003e(c1343a, "that");
        return AbstractC6232n.m30999a(this.f5401a, c1343a.f5401a) && AbstractC6232n.m30999a(this.f5406f, c1343a.f5406f) && AbstractC6232n.m30999a(this.f5410j, c1343a.f5410j) && AbstractC6232n.m30999a(this.f5411k, c1343a.f5411k) && AbstractC6232n.m30999a(this.f5408h, c1343a.f5408h) && AbstractC6232n.m30999a(this.f5407g, c1343a.f5407g) && AbstractC6232n.m30999a(this.f5403c, c1343a.f5403c) && AbstractC6232n.m30999a(this.f5404d, c1343a.f5404d) && AbstractC6232n.m30999a(this.f5405e, c1343a.f5405e) && this.f5409i.m5719l() == c1343a.f5409i.m5719l();
    }

    /* JADX INFO: renamed from: e */
    public final HostnameVerifier m5979e() {
        return this.f5404d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1343a)) {
            return false;
        }
        C1343a c1343a = (C1343a) obj;
        return AbstractC6232n.m30999a(this.f5409i, c1343a.f5409i) && m5978d(c1343a);
    }

    /* JADX INFO: renamed from: f */
    public final List m5980f() {
        return this.f5410j;
    }

    /* JADX INFO: renamed from: g */
    public final Proxy m5981g() {
        return this.f5407g;
    }

    /* JADX INFO: renamed from: h */
    public final InterfaceC1344b m5982h() {
        return this.f5406f;
    }

    public int hashCode() {
        return ((((((((((((((((((527 + this.f5409i.hashCode()) * 31) + this.f5401a.hashCode()) * 31) + this.f5406f.hashCode()) * 31) + this.f5410j.hashCode()) * 31) + this.f5411k.hashCode()) * 31) + this.f5408h.hashCode()) * 31) + Objects.hashCode(this.f5407g)) * 31) + Objects.hashCode(this.f5403c)) * 31) + Objects.hashCode(this.f5404d)) * 31) + Objects.hashCode(this.f5405e);
    }

    /* JADX INFO: renamed from: i */
    public final ProxySelector m5983i() {
        return this.f5408h;
    }

    /* JADX INFO: renamed from: j */
    public final SocketFactory m5984j() {
        return this.f5402b;
    }

    /* JADX INFO: renamed from: k */
    public final SSLSocketFactory m5985k() {
        return this.f5403c;
    }

    /* JADX INFO: renamed from: l */
    public final C1329A m5986l() {
        return this.f5409i;
    }

    public String toString() {
        StringBuilder sb;
        Object obj;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Address{");
        sb2.append(this.f5409i.m5715g());
        sb2.append(':');
        sb2.append(this.f5409i.m5719l());
        sb2.append(", ");
        if (this.f5407g != null) {
            sb = new StringBuilder();
            sb.append("proxy=");
            obj = this.f5407g;
        } else {
            sb = new StringBuilder();
            sb.append("proxySelector=");
            obj = this.f5408h;
        }
        sb.append(obj);
        sb2.append(sb.toString());
        sb2.append('}');
        return sb2.toString();
    }
}
