package p243a8;

import java.security.GeneralSecurityException;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: a8.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3287a extends AbstractC3289c {

    /* JADX INFO: renamed from: c */
    public static final a f13282c = new a(null);

    /* JADX INFO: renamed from: b */
    private final InterfaceC3291e f13283b;

    /* JADX INFO: renamed from: a8.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    public C3287a(InterfaceC3291e interfaceC3291e) {
        AbstractC6232n.m31003e(interfaceC3291e, "trustRootIndex");
        this.f13283b = interfaceC3291e;
    }

    /* JADX INFO: renamed from: b */
    private final boolean m14720b(X509Certificate x509Certificate, X509Certificate x509Certificate2, int i8) {
        if (!AbstractC6232n.m30999a(x509Certificate.getIssuerDN(), x509Certificate2.getSubjectDN()) || x509Certificate2.getBasicConstraints() < i8) {
            return false;
        }
        try {
            x509Certificate.verify(x509Certificate2.getPublicKey());
            return true;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    @Override // p243a8.AbstractC3289c
    /* JADX INFO: renamed from: a */
    public List mo13435a(List list, String str) throws SSLPeerUnverifiedException {
        X509Certificate x509Certificate;
        AbstractC6232n.m31003e(list, "chain");
        AbstractC6232n.m31003e(str, "hostname");
        ArrayDeque arrayDeque = new ArrayDeque(list);
        ArrayList arrayList = new ArrayList();
        Object objRemoveFirst = arrayDeque.removeFirst();
        AbstractC6232n.m31002d(objRemoveFirst, "removeFirst(...)");
        arrayList.add(objRemoveFirst);
        boolean z8 = false;
        for (int i8 = 0; i8 < 9; i8++) {
            Object obj = arrayList.get(arrayList.size() - 1);
            AbstractC6232n.m31001c(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            X509Certificate x509Certificate2 = (X509Certificate) obj;
            X509Certificate x509CertificateMo14721a = this.f13283b.mo14721a(x509Certificate2);
            if (x509CertificateMo14721a != null) {
                if (arrayList.size() > 1 || !AbstractC6232n.m30999a(x509Certificate2, x509CertificateMo14721a)) {
                    arrayList.add(x509CertificateMo14721a);
                }
                if (m14720b(x509CertificateMo14721a, x509CertificateMo14721a, arrayList.size() - 2)) {
                    return arrayList;
                }
                z8 = true;
            } else {
                Iterator it = arrayDeque.iterator();
                AbstractC6232n.m31002d(it, "iterator(...)");
                do {
                    if (!it.hasNext()) {
                        if (!z8) {
                            throw new SSLPeerUnverifiedException("Failed to find a trusted cert that signed " + x509Certificate2);
                        }
                        return arrayList;
                    }
                    Object next = it.next();
                    AbstractC6232n.m31001c(next, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    x509Certificate = (X509Certificate) next;
                } while (!m14720b(x509Certificate2, x509Certificate, arrayList.size() - 1));
                it.remove();
                arrayList.add(x509Certificate);
            }
        }
        throw new SSLPeerUnverifiedException("Certificate chain too long: " + arrayList);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof C3287a) && AbstractC6232n.m30999a(((C3287a) obj).f13283b, this.f13283b);
    }

    public int hashCode() {
        return this.f13283b.hashCode();
    }
}
