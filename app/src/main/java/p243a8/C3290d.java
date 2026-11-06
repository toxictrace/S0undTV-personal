package p243a8;

import androidx.activity.AbstractC3325r;
import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import p098K7.AbstractC1487h;
import p169S6.AbstractC2370p;
import p276d8.AbstractC5925g0;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: a8.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3290d implements HostnameVerifier {

    /* JADX INFO: renamed from: a */
    public static final C3290d f13286a = new C3290d();

    private C3290d() {
    }

    /* JADX INFO: renamed from: b */
    private final String m14723b(String str) {
        if (!m14725d(str)) {
            return str;
        }
        Locale locale = Locale.US;
        AbstractC6232n.m31002d(locale, "US");
        String lowerCase = str.toLowerCase(locale);
        AbstractC6232n.m31002d(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    /* JADX INFO: renamed from: c */
    private final List m14724c(X509Certificate x509Certificate, int i8) {
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return AbstractC2370p.m11036j();
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && AbstractC6232n.m30999a(list.get(0), Integer.valueOf(i8)) && (obj = list.get(1)) != null) {
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return AbstractC2370p.m11036j();
        }
    }

    /* JADX INFO: renamed from: d */
    private final boolean m14725d(String str) {
        return str.length() == ((int) AbstractC5925g0.m29773b(str, 0, 0, 3, null));
    }

    /* JADX INFO: renamed from: f */
    private final boolean m14726f(String str, String str2) {
        if (str != null && str.length() != 0 && !AbstractC6817n.m32633N(str, ".", false, 2, null) && !AbstractC6817n.m32621B(str, "..", false, 2, null) && str2 != null && str2.length() != 0 && !AbstractC6817n.m32633N(str2, ".", false, 2, null) && !AbstractC6817n.m32621B(str2, "..", false, 2, null)) {
            if (!AbstractC6817n.m32621B(str, ".", false, 2, null)) {
                str = str + '.';
            }
            String str3 = str;
            if (!AbstractC6817n.m32621B(str2, ".", false, 2, null)) {
                str2 = str2 + '.';
            }
            String strM14723b = m14723b(str2);
            if (!AbstractC6817n.m32523T(strM14723b, "*", false, 2, null)) {
                return AbstractC6232n.m30999a(str3, strM14723b);
            }
            if (!AbstractC6817n.m32633N(strM14723b, "*.", false, 2, null) || AbstractC6817n.m32539e0(strM14723b, '*', 1, false, 4, null) != -1 || str3.length() < strM14723b.length() || AbstractC6232n.m30999a("*.", strM14723b)) {
                return false;
            }
            String strSubstring = strM14723b.substring(1);
            AbstractC6232n.m31002d(strSubstring, "substring(...)");
            if (!AbstractC6817n.m32621B(str3, strSubstring, false, 2, null)) {
                return false;
            }
            int length = str3.length() - strSubstring.length();
            return length <= 0 || AbstractC6817n.m32545k0(str3, '.', length + (-1), false, 4, null) == -1;
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    private final boolean m14727g(String str, X509Certificate x509Certificate) {
        String strM14723b = m14723b(str);
        List listM14724c = m14724c(x509Certificate, 2);
        if (AbstractC3325r.m14835a(listM14724c) && listM14724c.isEmpty()) {
            return false;
        }
        Iterator it = listM14724c.iterator();
        while (it.hasNext()) {
            if (f13286a.m14726f(strM14723b, (String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    private final boolean m14728h(String str, X509Certificate x509Certificate) {
        String strM6910k = AbstractC1487h.m6910k(str);
        if (strM6910k == null) {
            return false;
        }
        List listM14724c = m14724c(x509Certificate, 7);
        if (AbstractC3325r.m14835a(listM14724c) && listM14724c.isEmpty()) {
            return false;
        }
        Iterator it = listM14724c.iterator();
        while (it.hasNext()) {
            if (AbstractC6232n.m30999a(strM6910k, AbstractC1487h.m6910k((String) it.next()))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final List m14729a(X509Certificate x509Certificate) {
        AbstractC6232n.m31003e(x509Certificate, "certificate");
        return AbstractC2370p.m11079a0(m14724c(x509Certificate, 7), m14724c(x509Certificate, 2));
    }

    /* JADX INFO: renamed from: e */
    public final boolean m14730e(String str, X509Certificate x509Certificate) {
        AbstractC6232n.m31003e(str, "host");
        AbstractC6232n.m31003e(x509Certificate, "certificate");
        return AbstractC1487h.m6900a(str) ? m14728h(str, x509Certificate) : m14727g(str, x509Certificate);
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        AbstractC6232n.m31003e(str, "host");
        AbstractC6232n.m31003e(sSLSession, "session");
        if (!m14725d(str)) {
            return false;
        }
        try {
            Certificate certificate = sSLSession.getPeerCertificates()[0];
            AbstractC6232n.m31001c(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            return m14730e(str, (X509Certificate) certificate);
        } catch (SSLException unused) {
            return false;
        }
    }
}
