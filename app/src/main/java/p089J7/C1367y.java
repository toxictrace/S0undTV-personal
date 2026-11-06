package p089J7;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import p098K7.AbstractC1492m;
import p160R6.AbstractC2276h;
import p160R6.InterfaceC2275g;
import p169S6.AbstractC2370p;
import p295f7.InterfaceC6112a;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: J7.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1367y {

    /* JADX INFO: renamed from: e */
    public static final a f5668e = new a(null);

    /* JADX INFO: renamed from: a */
    private final EnumC1339K f5669a;

    /* JADX INFO: renamed from: b */
    private final C1352j f5670b;

    /* JADX INFO: renamed from: c */
    private final List f5671c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC2275g f5672d;

    /* JADX INFO: renamed from: J7.y$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: c */
        public final C1367y m6174c(EnumC1339K enumC1339K, C1352j c1352j, List list, List list2) {
            AbstractC6232n.m31003e(enumC1339K, "tlsVersion");
            AbstractC6232n.m31003e(c1352j, "cipherSuite");
            AbstractC6232n.m31003e(list, "peerCertificates");
            AbstractC6232n.m31003e(list2, "localCertificates");
            final List listM6970y = AbstractC1492m.m6970y(list);
            return new C1367y(enumC1339K, c1352j, AbstractC1492m.m6970y(list2), new InterfaceC6112a() { // from class: J7.w
                @Override // p295f7.InterfaceC6112a
                /* JADX INFO: renamed from: c */
                public final Object mo1354c() {
                    return C1367y.a.m6172e(listM6970y);
                }
            });
        }

        /* JADX INFO: renamed from: d */
        public final C1367y m6175d(SSLSession sSLSession) throws IOException {
            final List listJ;
            AbstractC6232n.m31003e(sSLSession, "<this>");
            String cipherSuite = sSLSession.getCipherSuite();
            if (cipherSuite == null) {
                throw new IllegalStateException("cipherSuite == null");
            }
            if (AbstractC6232n.m30999a(cipherSuite, "TLS_NULL_WITH_NULL_NULL") || AbstractC6232n.m30999a(cipherSuite, "SSL_NULL_WITH_NULL_NULL")) {
                throw new IOException("cipherSuite == " + cipherSuite);
            }
            C1352j c1352jM6068b = C1352j.f5536b.m6068b(cipherSuite);
            String protocol = sSLSession.getProtocol();
            if (protocol == null) {
                throw new IllegalStateException("tlsVersion == null");
            }
            if (AbstractC6232n.m30999a("NONE", protocol)) {
                throw new IOException("tlsVersion == NONE");
            }
            EnumC1339K enumC1339KM5966a = EnumC1339K.f5389o.m5966a(protocol);
            try {
                listJ = AbstractC1492m.m6971z(sSLSession.getPeerCertificates());
            } catch (SSLPeerUnverifiedException unused) {
                listJ = AbstractC2370p.m11036j();
            }
            return new C1367y(enumC1339KM5966a, c1352jM6068b, AbstractC1492m.m6971z(sSLSession.getLocalCertificates()), new InterfaceC6112a() { // from class: J7.x
                @Override // p295f7.InterfaceC6112a
                /* JADX INFO: renamed from: c */
                public final Object mo1354c() {
                    return C1367y.a.m6173f(listJ);
                }
            });
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public static final List m6172e(List list) {
            return list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public static final List m6173f(List list) {
            return list;
        }
    }

    public C1367y(EnumC1339K enumC1339K, C1352j c1352j, List list, final InterfaceC6112a interfaceC6112a) {
        AbstractC6232n.m31003e(enumC1339K, "tlsVersion");
        AbstractC6232n.m31003e(c1352j, "cipherSuite");
        AbstractC6232n.m31003e(list, "localCertificates");
        AbstractC6232n.m31003e(interfaceC6112a, "peerCertificatesFn");
        this.f5669a = enumC1339K;
        this.f5670b = c1352j;
        this.f5671c = list;
        this.f5672d = AbstractC2276h.m10687b(new InterfaceC6112a() { // from class: J7.v
            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: c */
            public final Object mo1354c() {
                return C1367y.m6165f(interfaceC6112a);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    private final String m6164c(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return ((X509Certificate) certificate).getSubjectDN().toString();
        }
        String type = certificate.getType();
        AbstractC6232n.m31002d(type, "getType(...)");
        return type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final List m6165f(InterfaceC6112a interfaceC6112a) {
        try {
            return (List) interfaceC6112a.mo1354c();
        } catch (SSLPeerUnverifiedException unused) {
            return AbstractC2370p.m11036j();
        }
    }

    /* JADX INFO: renamed from: b */
    public final C1352j m6166b() {
        return this.f5670b;
    }

    /* JADX INFO: renamed from: d */
    public final List m6167d() {
        return this.f5671c;
    }

    /* JADX INFO: renamed from: e */
    public final List m6168e() {
        return (List) this.f5672d.getValue();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1367y)) {
            return false;
        }
        C1367y c1367y = (C1367y) obj;
        return c1367y.f5669a == this.f5669a && AbstractC6232n.m30999a(c1367y.f5670b, this.f5670b) && AbstractC6232n.m30999a(c1367y.m6168e(), m6168e()) && AbstractC6232n.m30999a(c1367y.f5671c, this.f5671c);
    }

    /* JADX INFO: renamed from: g */
    public final EnumC1339K m6169g() {
        return this.f5669a;
    }

    public int hashCode() {
        return ((((((527 + this.f5669a.hashCode()) * 31) + this.f5670b.hashCode()) * 31) + m6168e().hashCode()) * 31) + this.f5671c.hashCode();
    }

    public String toString() {
        List listM6168e = m6168e();
        ArrayList arrayList = new ArrayList(AbstractC2370p.m11047u(listM6168e, 10));
        Iterator it = listM6168e.iterator();
        while (it.hasNext()) {
            arrayList.add(m6164c((Certificate) it.next()));
        }
        String string = arrayList.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("Handshake{tlsVersion=");
        sb.append(this.f5669a);
        sb.append(" cipherSuite=");
        sb.append(this.f5670b);
        sb.append(" peerCertificates=");
        sb.append(string);
        sb.append(" localCertificates=");
        List list = this.f5671c;
        ArrayList arrayList2 = new ArrayList(AbstractC2370p.m11047u(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(m6164c((Certificate) it2.next()));
        }
        sb.append(arrayList2);
        sb.append('}');
        return sb.toString();
    }
}
