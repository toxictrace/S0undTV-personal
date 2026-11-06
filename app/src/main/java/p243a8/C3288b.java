package p243a8;

import java.security.cert.X509Certificate;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: a8.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3288b implements InterfaceC3291e {

    /* JADX INFO: renamed from: a */
    private final Map f13284a;

    public C3288b(X509Certificate... x509CertificateArr) {
        AbstractC6232n.m31003e(x509CertificateArr, "caCerts");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (X509Certificate x509Certificate : x509CertificateArr) {
            X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
            Object linkedHashSet = linkedHashMap.get(subjectX500Principal);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet();
                linkedHashMap.put(subjectX500Principal, linkedHashSet);
            }
            ((Set) linkedHashSet).add(x509Certificate);
        }
        this.f13284a = linkedHashMap;
    }

    @Override // p243a8.InterfaceC3291e
    /* JADX INFO: renamed from: a */
    public X509Certificate mo14721a(X509Certificate x509Certificate) {
        AbstractC6232n.m31003e(x509Certificate, "cert");
        Set set = (Set) this.f13284a.get(x509Certificate.getIssuerX500Principal());
        Object obj = null;
        if (set == null) {
            return null;
        }
        for (Object obj2 : set) {
            try {
                x509Certificate.verify(((X509Certificate) obj2).getPublicKey());
                obj = obj2;
                break;
            } catch (Exception unused) {
            }
        }
        return (X509Certificate) obj;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof C3288b) && AbstractC6232n.m30999a(((C3288b) obj).f13284a, this.f13284a);
        }
        return true;
    }

    public int hashCode() {
        return this.f13284a.hashCode();
    }
}
