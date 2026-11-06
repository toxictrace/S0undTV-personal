package p089J7;

import android.support.v4.media.session.AbstractC3307b;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import p169S6.AbstractC2370p;
import p243a8.AbstractC3289c;
import p276d8.C5926h;
import p295f7.InterfaceC6112a;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: J7.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1350h {

    /* JADX INFO: renamed from: c */
    public static final b f5475c = new b(null);

    /* JADX INFO: renamed from: d */
    public static final C1350h f5476d = new a().m6055a();

    /* JADX INFO: renamed from: a */
    private final Set f5477a;

    /* JADX INFO: renamed from: b */
    private final AbstractC3289c f5478b;

    /* JADX INFO: renamed from: J7.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final List f5479a = new ArrayList();

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final C1350h m6055a() {
            return new C1350h(AbstractC2370p.m11093o0(this.f5479a), null, 2, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: J7.h$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m6056a(Certificate certificate) {
            AbstractC6232n.m31003e(certificate, "certificate");
            if (!(certificate instanceof X509Certificate)) {
                throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
            }
            return "sha256/" + C5926h.m29776f(m6057b((X509Certificate) certificate), false, 1, null);
        }

        /* JADX INFO: renamed from: b */
        public final C5926h m6057b(X509Certificate x509Certificate) {
            AbstractC6232n.m31003e(x509Certificate, "<this>");
            C5926h.a aVar = C5926h.f26436q;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            AbstractC6232n.m31002d(encoded, "getEncoded(...)");
            return C5926h.a.m29794g(aVar, encoded, 0, 0, 3, null).m29783H();
        }

        private b() {
        }
    }

    public C1350h(Set set, AbstractC3289c abstractC3289c) {
        AbstractC6232n.m31003e(set, "pins");
        this.f5477a = set;
        this.f5478b = abstractC3289c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final List m6049c(C1350h c1350h, List list, String str) {
        List listMo13435a;
        AbstractC3289c abstractC3289c = c1350h.f5478b;
        if (abstractC3289c != null && (listMo13435a = abstractC3289c.mo13435a(list, str)) != null) {
            list = listMo13435a;
        }
        ArrayList arrayList = new ArrayList(AbstractC2370p.m11047u(list, 10));
        for (Certificate certificate : list) {
            AbstractC6232n.m31001c(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            arrayList.add((X509Certificate) certificate);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final void m6050b(final String str, final List list) {
        AbstractC6232n.m31003e(str, "hostname");
        AbstractC6232n.m31003e(list, "peerCertificates");
        m6051d(str, new InterfaceC6112a() { // from class: J7.g
            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: c */
            public final Object mo1354c() {
                return C1350h.m6049c(this.f5472n, list, str);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final void m6051d(String str, InterfaceC6112a interfaceC6112a) throws SSLPeerUnverifiedException {
        AbstractC6232n.m31003e(str, "hostname");
        AbstractC6232n.m31003e(interfaceC6112a, "cleanedPeerCertificatesFn");
        List listM6052e = m6052e(str);
        if (listM6052e.isEmpty()) {
            return;
        }
        List<X509Certificate> list = (List) interfaceC6112a.mo1354c();
        for (X509Certificate x509Certificate : list) {
            Iterator it = listM6052e.iterator();
            if (it.hasNext()) {
                AbstractC3307b.m14783a(it.next());
                throw null;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Certificate pinning failure!");
        sb.append("\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : list) {
            sb.append("\n    ");
            sb.append(f5475c.m6056a(x509Certificate2));
            sb.append(": ");
            sb.append(x509Certificate2.getSubjectDN().getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(str);
        sb.append(":");
        Iterator it2 = listM6052e.iterator();
        while (it2.hasNext()) {
            AbstractC3307b.m14783a(it2.next());
            sb.append("\n    ");
            sb.append((Object) null);
        }
        throw new SSLPeerUnverifiedException(sb.toString());
    }

    /* JADX INFO: renamed from: e */
    public final List m6052e(String str) {
        AbstractC6232n.m31003e(str, "hostname");
        Set set = this.f5477a;
        List listJ = AbstractC2370p.m11036j();
        Iterator it = set.iterator();
        if (!it.hasNext()) {
            return listJ;
        }
        AbstractC3307b.m14783a(it.next());
        throw null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1350h)) {
            return false;
        }
        C1350h c1350h = (C1350h) obj;
        return AbstractC6232n.m30999a(c1350h.f5477a, this.f5477a) && AbstractC6232n.m30999a(c1350h.f5478b, this.f5478b);
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC3289c m6053f() {
        return this.f5478b;
    }

    /* JADX INFO: renamed from: g */
    public final C1350h m6054g(AbstractC3289c abstractC3289c) {
        AbstractC6232n.m31003e(abstractC3289c, "certificateChainCleaner");
        return AbstractC6232n.m30999a(this.f5478b, abstractC3289c) ? this : new C1350h(this.f5477a, abstractC3289c);
    }

    public int hashCode() {
        int iHashCode = (1517 + this.f5477a.hashCode()) * 41;
        AbstractC3289c abstractC3289c = this.f5478b;
        return iHashCode + (abstractC3289c != null ? abstractC3289c.hashCode() : 0);
    }

    public /* synthetic */ C1350h(Set set, AbstractC3289c abstractC3289c, int i8, AbstractC6226h abstractC6226h) {
        this(set, (i8 & 2) != 0 ? null : abstractC3289c);
    }
}
