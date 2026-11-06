package p089J7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import p098K7.AbstractC1481b;
import p098K7.AbstractC1489j;
import p169S6.AbstractC2370p;
import p196V6.AbstractC2639a;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: J7.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1355m {

    /* JADX INFO: renamed from: e */
    public static final b f5606e = new b(null);

    /* JADX INFO: renamed from: f */
    private static final List f5607f;

    /* JADX INFO: renamed from: g */
    private static final List f5608g;

    /* JADX INFO: renamed from: h */
    public static final C1355m f5609h;

    /* JADX INFO: renamed from: i */
    public static final C1355m f5610i;

    /* JADX INFO: renamed from: j */
    public static final C1355m f5611j;

    /* JADX INFO: renamed from: k */
    public static final C1355m f5612k;

    /* JADX INFO: renamed from: a */
    private final boolean f5613a;

    /* JADX INFO: renamed from: b */
    private final boolean f5614b;

    /* JADX INFO: renamed from: c */
    private final String[] f5615c;

    /* JADX INFO: renamed from: d */
    private final String[] f5616d;

    /* JADX INFO: renamed from: J7.m$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }

        private b() {
        }
    }

    static {
        C1352j c1352j = C1352j.f5577o1;
        C1352j c1352j2 = C1352j.f5580p1;
        C1352j c1352j3 = C1352j.f5583q1;
        C1352j c1352j4 = C1352j.f5535a1;
        C1352j c1352j5 = C1352j.f5547e1;
        C1352j c1352j6 = C1352j.f5538b1;
        C1352j c1352j7 = C1352j.f5550f1;
        C1352j c1352j8 = C1352j.f5568l1;
        C1352j c1352j9 = C1352j.f5565k1;
        List listM = AbstractC2370p.m11039m(c1352j, c1352j2, c1352j3, c1352j4, c1352j5, c1352j6, c1352j7, c1352j8, c1352j9);
        f5607f = listM;
        List listM2 = AbstractC2370p.m11039m(c1352j, c1352j2, c1352j3, c1352j4, c1352j5, c1352j6, c1352j7, c1352j8, c1352j9, C1352j.f5505L0, C1352j.f5507M0, C1352j.f5561j0, C1352j.f5564k0, C1352j.f5496H, C1352j.f5504L, C1352j.f5566l);
        f5608g = listM2;
        a aVar = new a(true);
        C1352j[] c1352jArr = (C1352j[]) listM.toArray(new C1352j[0]);
        a aVarM6081b = aVar.m6081b((C1352j[]) Arrays.copyOf(c1352jArr, c1352jArr.length));
        EnumC1339K enumC1339K = EnumC1339K.TLS_1_3;
        EnumC1339K enumC1339K2 = EnumC1339K.TLS_1_2;
        f5609h = aVarM6081b.m6084e(enumC1339K, enumC1339K2).m6083d(true).m6080a();
        a aVar2 = new a(true);
        C1352j[] c1352jArr2 = (C1352j[]) listM2.toArray(new C1352j[0]);
        f5610i = aVar2.m6081b((C1352j[]) Arrays.copyOf(c1352jArr2, c1352jArr2.length)).m6084e(enumC1339K, enumC1339K2).m6083d(true).m6080a();
        a aVar3 = new a(true);
        C1352j[] c1352jArr3 = (C1352j[]) listM2.toArray(new C1352j[0]);
        f5611j = aVar3.m6081b((C1352j[]) Arrays.copyOf(c1352jArr3, c1352jArr3.length)).m6084e(enumC1339K, enumC1339K2, EnumC1339K.TLS_1_1, EnumC1339K.TLS_1_0).m6083d(true).m6080a();
        f5612k = new a(false).m6080a();
    }

    public C1355m(boolean z8, boolean z9, String[] strArr, String[] strArr2) {
        this.f5613a = z8;
        this.f5614b = z9;
        this.f5615c = strArr;
        this.f5616d = strArr2;
    }

    /* JADX INFO: renamed from: g */
    private final C1355m m6072g(SSLSocket sSLSocket, boolean z8) {
        String[] enabledProtocols;
        String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        AbstractC6232n.m31000b(enabledCipherSuites);
        String[] strArrM6868c = AbstractC1481b.m6868c(this, enabledCipherSuites);
        if (this.f5616d != null) {
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            AbstractC6232n.m31002d(enabledProtocols2, "getEnabledProtocols(...)");
            enabledProtocols = AbstractC1489j.m6942w(enabledProtocols2, this.f5616d, AbstractC2639a.m12417b());
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        AbstractC6232n.m31000b(supportedCipherSuites);
        int iM6934o = AbstractC1489j.m6934o(supportedCipherSuites, "TLS_FALLBACK_SCSV", C1352j.f5536b.m6069c());
        if (z8 && iM6934o != -1) {
            String str = supportedCipherSuites[iM6934o];
            AbstractC6232n.m31002d(str, "get(...)");
            strArrM6868c = AbstractC1489j.m6926g(strArrM6868c, str);
        }
        return new a(this).m6082c((String[]) Arrays.copyOf(strArrM6868c, strArrM6868c.length)).m6085f((String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length)).m6080a();
    }

    /* JADX INFO: renamed from: b */
    public final void m6073b(SSLSocket sSLSocket, boolean z8) {
        AbstractC6232n.m31003e(sSLSocket, "sslSocket");
        C1355m c1355mM6072g = m6072g(sSLSocket, z8);
        if (c1355mM6072g.m6079i() != null) {
            sSLSocket.setEnabledProtocols(c1355mM6072g.f5616d);
        }
        if (c1355mM6072g.m6074c() != null) {
            sSLSocket.setEnabledCipherSuites(c1355mM6072g.f5615c);
        }
    }

    /* JADX INFO: renamed from: c */
    public final List m6074c() {
        String[] strArr = this.f5615c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(C1352j.f5536b.m6068b(str));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final String[] m6075d() {
        return this.f5615c;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m6076e(SSLSocket sSLSocket) {
        AbstractC6232n.m31003e(sSLSocket, "socket");
        if (!this.f5613a) {
            return false;
        }
        String[] strArr = this.f5616d;
        if (strArr != null && !AbstractC1489j.m6933n(strArr, sSLSocket.getEnabledProtocols(), AbstractC2639a.m12417b())) {
            return false;
        }
        String[] strArr2 = this.f5615c;
        return strArr2 == null || AbstractC1489j.m6933n(strArr2, sSLSocket.getEnabledCipherSuites(), C1352j.f5536b.m6069c());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1355m)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        boolean z8 = this.f5613a;
        C1355m c1355m = (C1355m) obj;
        if (z8 != c1355m.f5613a) {
            return false;
        }
        return !z8 || (Arrays.equals(this.f5615c, c1355m.f5615c) && Arrays.equals(this.f5616d, c1355m.f5616d) && this.f5614b == c1355m.f5614b);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m6077f() {
        return this.f5613a;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m6078h() {
        return this.f5614b;
    }

    public int hashCode() {
        if (!this.f5613a) {
            return 17;
        }
        String[] strArr = this.f5615c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.f5616d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f5614b ? 1 : 0);
    }

    /* JADX INFO: renamed from: i */
    public final List m6079i() {
        String[] strArr = this.f5616d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(EnumC1339K.f5389o.m5966a(str));
        }
        return arrayList;
    }

    public String toString() {
        if (!this.f5613a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(m6074c(), "[all enabled]") + ", tlsVersions=" + Objects.toString(m6079i(), "[all enabled]") + ", supportsTlsExtensions=" + this.f5614b + ')';
    }

    /* JADX INFO: renamed from: J7.m$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private boolean f5617a;

        /* JADX INFO: renamed from: b */
        private String[] f5618b;

        /* JADX INFO: renamed from: c */
        private String[] f5619c;

        /* JADX INFO: renamed from: d */
        private boolean f5620d;

        public a(boolean z8) {
            this.f5617a = z8;
        }

        /* JADX INFO: renamed from: a */
        public final C1355m m6080a() {
            return new C1355m(this.f5617a, this.f5620d, this.f5618b, this.f5619c);
        }

        /* JADX INFO: renamed from: b */
        public final a m6081b(C1352j... c1352jArr) {
            AbstractC6232n.m31003e(c1352jArr, "cipherSuites");
            if (!this.f5617a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections");
            }
            ArrayList arrayList = new ArrayList(c1352jArr.length);
            for (C1352j c1352j : c1352jArr) {
                arrayList.add(c1352j.m6063c());
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            return m6082c((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        /* JADX INFO: renamed from: c */
        public final a m6082c(String... strArr) {
            AbstractC6232n.m31003e(strArr, "cipherSuites");
            if (!this.f5617a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
            AbstractC6232n.m31002d(objArrCopyOf, "copyOf(...)");
            this.f5618b = (String[]) objArrCopyOf;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public final a m6083d(boolean z8) {
            if (!this.f5617a) {
                throw new IllegalArgumentException("no TLS extensions for cleartext connections");
            }
            this.f5620d = z8;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public final a m6084e(EnumC1339K... enumC1339KArr) {
            AbstractC6232n.m31003e(enumC1339KArr, "tlsVersions");
            if (!this.f5617a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections");
            }
            ArrayList arrayList = new ArrayList(enumC1339KArr.length);
            for (EnumC1339K enumC1339K : enumC1339KArr) {
                arrayList.add(enumC1339K.m5965f());
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            return m6085f((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        /* JADX INFO: renamed from: f */
        public final a m6085f(String... strArr) {
            AbstractC6232n.m31003e(strArr, "tlsVersions");
            if (!this.f5617a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
            AbstractC6232n.m31002d(objArrCopyOf, "copyOf(...)");
            this.f5619c = (String[]) objArrCopyOf;
            return this;
        }

        public a(C1355m c1355m) {
            AbstractC6232n.m31003e(c1355m, "connectionSpec");
            this.f5617a = c1355m.m6077f();
            this.f5618b = c1355m.m6075d();
            this.f5619c = c1355m.f5616d;
            this.f5620d = c1355m.m6078h();
        }
    }
}
