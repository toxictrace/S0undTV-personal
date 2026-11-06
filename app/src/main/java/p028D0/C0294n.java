package p028D0;

import android.net.TrafficStats;
import android.net.Uri;
import android.os.Build;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p086J4.InterfaceC1316p;
import p095K4.AbstractC1427d0;
import p095K4.AbstractC1445q;
import p095K4.AbstractC1453y;
import p104L4.AbstractC1549b;

/* JADX INFO: renamed from: D0.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0294n extends AbstractC0282b implements InterfaceC0287g {

    /* JADX INFO: renamed from: e */
    private final boolean f1126e;

    /* JADX INFO: renamed from: f */
    private final boolean f1127f;

    /* JADX INFO: renamed from: g */
    private final int f1128g;

    /* JADX INFO: renamed from: h */
    private final int f1129h;

    /* JADX INFO: renamed from: i */
    private final String f1130i;

    /* JADX INFO: renamed from: j */
    private final C0303w f1131j;

    /* JADX INFO: renamed from: k */
    private final C0303w f1132k;

    /* JADX INFO: renamed from: l */
    private final InterfaceC1316p f1133l;

    /* JADX INFO: renamed from: m */
    private final boolean f1134m;

    /* JADX INFO: renamed from: n */
    private C0291k f1135n;

    /* JADX INFO: renamed from: o */
    private HttpURLConnection f1136o;

    /* JADX INFO: renamed from: p */
    private InputStream f1137p;

    /* JADX INFO: renamed from: q */
    private boolean f1138q;

    /* JADX INFO: renamed from: r */
    private int f1139r;

    /* JADX INFO: renamed from: s */
    private long f1140s;

    /* JADX INFO: renamed from: t */
    private long f1141t;

    /* JADX INFO: renamed from: D0.n$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b implements InterfaceC0299s {

        /* JADX INFO: renamed from: b */
        private InterfaceC0279A f1143b;

        /* JADX INFO: renamed from: c */
        private InterfaceC1316p f1144c;

        /* JADX INFO: renamed from: d */
        private String f1145d;

        /* JADX INFO: renamed from: g */
        private boolean f1148g;

        /* JADX INFO: renamed from: h */
        private boolean f1149h;

        /* JADX INFO: renamed from: i */
        private boolean f1150i;

        /* JADX INFO: renamed from: a */
        private final C0303w f1142a = new C0303w();

        /* JADX INFO: renamed from: e */
        private int f1146e = 8000;

        /* JADX INFO: renamed from: f */
        private int f1147f = 8000;

        @Override // p028D0.InterfaceC0287g.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C0294n mo1230a() {
            C0294n c0294n = new C0294n(this.f1145d, this.f1146e, this.f1147f, this.f1148g, this.f1149h, this.f1142a, this.f1144c, this.f1150i);
            InterfaceC0279A interfaceC0279A = this.f1143b;
            if (interfaceC0279A != null) {
                c0294n.mo1223n(interfaceC0279A);
            }
            return c0294n;
        }

        /* JADX INFO: renamed from: c */
        public b m1271c(Map map) {
            this.f1142a.m1281a(map);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m1272d(String str) {
            this.f1145d = str;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D0.n$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class c extends AbstractC1445q {

        /* JADX INFO: renamed from: n */
        private final Map f1151n;

        public c(Map map) {
            this.f1151n = map;
        }

        /* JADX INFO: renamed from: f */
        public static /* synthetic */ boolean m1273f(Map.Entry entry) {
            return entry.getKey() != null;
        }

        /* JADX INFO: renamed from: g */
        public static /* synthetic */ boolean m1274g(String str) {
            return str != null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p095K4.AbstractC1446r
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map mo1275a() {
            return this.f1151n;
        }

        @Override // p095K4.AbstractC1445q, java.util.Map
        public boolean containsKey(Object obj) {
            return obj != null && super.containsKey(obj);
        }

        @Override // java.util.Map
        public boolean containsValue(Object obj) {
            return super.m6702c(obj);
        }

        @Override // p095K4.AbstractC1445q, java.util.Map
        public Set entrySet() {
            return AbstractC1427d0.m6602b(super.entrySet(), new InterfaceC1316p() { // from class: D0.o
                @Override // p086J4.InterfaceC1316p
                public final boolean apply(Object obj) {
                    return C0294n.c.m1273f((Map.Entry) obj);
                }
            });
        }

        @Override // java.util.Map
        public boolean equals(Object obj) {
            return obj != null && super.m6703d(obj);
        }

        @Override // p095K4.AbstractC1445q, java.util.Map
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public List get(Object obj) {
            if (obj == null) {
                return null;
            }
            return (List) super.get(obj);
        }

        @Override // java.util.Map
        public int hashCode() {
            return super.m6704e();
        }

        @Override // p095K4.AbstractC1445q, java.util.Map
        public boolean isEmpty() {
            return super.isEmpty() || (super.size() == 1 && super.containsKey(null));
        }

        @Override // p095K4.AbstractC1445q, java.util.Map
        public Set keySet() {
            return AbstractC1427d0.m6602b(super.keySet(), new InterfaceC1316p() { // from class: D0.p
                @Override // p086J4.InterfaceC1316p
                public final boolean apply(Object obj) {
                    return C0294n.c.m1274g((String) obj);
                }
            });
        }

        @Override // p095K4.AbstractC1445q, java.util.Map
        public int size() {
            return super.size() - (super.containsKey(null) ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: B */
    private int m1261B(byte[] bArr, int i8, int i9) throws IOException {
        if (i9 == 0) {
            return 0;
        }
        long j8 = this.f1140s;
        if (j8 != -1) {
            long j9 = j8 - this.f1141t;
            if (j9 == 0) {
                return -1;
            }
            i9 = (int) Math.min(i9, j9);
        }
        int i10 = ((InputStream) AbstractC0144e0.m396i(this.f1137p)).read(bArr, i8, i9);
        if (i10 == -1) {
            return -1;
        }
        this.f1141t += (long) i10;
        m1224q(i10);
        return i10;
    }

    /* JADX INFO: renamed from: C */
    private void m1262C(long j8, C0291k c0291k) throws IOException {
        if (j8 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j8 > 0) {
            int i8 = ((InputStream) AbstractC0144e0.m396i(this.f1137p)).read(bArr, 0, (int) Math.min(j8, 4096));
            if (Thread.currentThread().isInterrupted()) {
                throw new C0300t(new InterruptedIOException(), c0291k, 2000, 1);
            }
            if (i8 == -1) {
                throw new C0300t(c0291k, 2008, 1);
            }
            j8 -= (long) i8;
            m1224q(i8);
        }
    }

    /* JADX INFO: renamed from: u */
    private void m1263u() {
        HttpURLConnection httpURLConnection = this.f1136o;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e9) {
                AbstractC0172u.m609d("DefaultHttpDataSource", "Unexpected error while disconnecting", e9);
            }
        }
    }

    /* JADX INFO: renamed from: v */
    private static long m1264v() {
        Thread threadCurrentThread = Thread.currentThread();
        return Build.VERSION.SDK_INT < 36 ? threadCurrentThread.getId() : threadCurrentThread.threadId();
    }

    /* JADX INFO: renamed from: w */
    private URL m1265w(URL url, String str, C0291k c0291k) throws C0300t {
        if (str == null) {
            throw new C0300t("Null location redirect", c0291k, 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                throw new C0300t("Unsupported protocol redirect: " + protocol, c0291k, 2001, 1);
            }
            if (this.f1126e || protocol.equals(url.getProtocol())) {
                return url2;
            }
            if (this.f1127f) {
                try {
                    return new URL(url2.toString().replaceFirst(protocol, url.getProtocol()));
                } catch (MalformedURLException e9) {
                    throw new C0300t(e9, c0291k, 2001, 1);
                }
            }
            throw new C0300t("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", c0291k, 2001, 1);
        } catch (MalformedURLException e10) {
            throw new C0300t(e10, c0291k, 2001, 1);
        }
    }

    /* JADX INFO: renamed from: x */
    private static boolean m1266x(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    /* JADX INFO: renamed from: y */
    private HttpURLConnection m1267y(C0291k c0291k) throws IOException {
        URL url = new URL(c0291k.f1091a.toString());
        int i8 = c0291k.f1093c;
        byte[] bArr = c0291k.f1094d;
        long j8 = c0291k.f1097g;
        long j9 = c0291k.f1098h;
        int i9 = 1;
        boolean zM1237d = c0291k.m1237d(1);
        if (!this.f1126e && !this.f1127f && !this.f1134m) {
            return m1268z(url, i8, bArr, j8, j9, zM1237d, true, c0291k.f1095e);
        }
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            if (i10 > 20) {
                throw new C0300t(new NoRouteToHostException("Too many redirects: " + i11), c0291k, 2001, 1);
            }
            HttpURLConnection httpURLConnectionM1268z = m1268z(url, i8, bArr, j8, j9, zM1237d, false, c0291k.f1095e);
            int responseCode = httpURLConnectionM1268z.getResponseCode();
            String headerField = httpURLConnectionM1268z.getHeaderField("Location");
            if ((i8 == i9 || i8 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionM1268z.disconnect();
                url = m1265w(url, headerField, c0291k);
            } else {
                if (i8 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    return httpURLConnectionM1268z;
                }
                httpURLConnectionM1268z.disconnect();
                if (!this.f1134m || responseCode != 302) {
                    bArr = null;
                    i8 = 1;
                }
                url = m1265w(url, headerField, c0291k);
            }
            i10 = i11;
            i9 = 1;
        }
    }

    /* JADX INFO: renamed from: z */
    private HttpURLConnection m1268z(URL url, int i8, byte[] bArr, long j8, long j9, boolean z8, boolean z9, Map map) throws IOException {
        HttpURLConnection httpURLConnectionM1269A = m1269A(url);
        httpURLConnectionM1269A.setConnectTimeout(this.f1128g);
        httpURLConnectionM1269A.setReadTimeout(this.f1129h);
        HashMap map2 = new HashMap();
        C0303w c0303w = this.f1131j;
        if (c0303w != null) {
            map2.putAll(c0303w.m1282b());
        }
        map2.putAll(this.f1132k.m1282b());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnectionM1269A.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strM1283a = AbstractC0304x.m1283a(j8, j9);
        if (strM1283a != null) {
            httpURLConnectionM1269A.setRequestProperty("Range", strM1283a);
        }
        String str = this.f1130i;
        if (str != null) {
            httpURLConnectionM1269A.setRequestProperty("User-Agent", str);
        }
        httpURLConnectionM1269A.setRequestProperty("Accept-Encoding", z8 ? "gzip" : "identity");
        httpURLConnectionM1269A.setInstanceFollowRedirects(z9);
        httpURLConnectionM1269A.setDoOutput(bArr != null);
        httpURLConnectionM1269A.setRequestMethod(C0291k.m1234c(i8));
        if (bArr == null) {
            httpURLConnectionM1269A.connect();
            return httpURLConnectionM1269A;
        }
        httpURLConnectionM1269A.setFixedLengthStreamingMode(bArr.length);
        httpURLConnectionM1269A.connect();
        OutputStream outputStream = httpURLConnectionM1269A.getOutputStream();
        outputStream.write(bArr);
        outputStream.close();
        return httpURLConnectionM1269A;
    }

    /* JADX INFO: renamed from: A */
    HttpURLConnection m1269A(URL url) {
        return (HttpURLConnection) url.openConnection();
    }

    @Override // p028D0.InterfaceC0287g
    public void close() {
        try {
            InputStream inputStream = this.f1137p;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e9) {
                    throw new C0300t(e9, (C0291k) AbstractC0144e0.m396i(this.f1135n), 2000, 3);
                }
            }
            this.f1137p = null;
            m1263u();
            if (this.f1138q) {
                this.f1138q = false;
                m1225r();
            }
            this.f1136o = null;
            this.f1135n = null;
            TrafficStats.clearThreadStatsTag();
        } catch (Throwable th) {
            this.f1137p = null;
            m1263u();
            if (this.f1138q) {
                this.f1138q = false;
                m1225r();
            }
            this.f1136o = null;
            this.f1135n = null;
            TrafficStats.clearThreadStatsTag();
            throw th;
        }
    }

    @Override // p028D0.AbstractC0282b, p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: i */
    public Map mo1222i() {
        HttpURLConnection httpURLConnection = this.f1136o;
        return httpURLConnection == null ? AbstractC1453y.m6750j() : new c(httpURLConnection.getHeaderFields());
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: m */
    public Uri mo1220m() {
        HttpURLConnection httpURLConnection = this.f1136o;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        C0291k c0291k = this.f1135n;
        if (c0291k != null) {
            return c0291k.f1091a;
        }
        return null;
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: o */
    public long mo1221o(C0291k c0291k) throws C0300t {
        byte[] bArrM7293b;
        this.f1135n = c0291k;
        long j8 = 0;
        this.f1141t = 0L;
        this.f1140s = 0L;
        m1226s(c0291k);
        try {
            TrafficStats.setThreadStatsTag((int) m1264v());
            HttpURLConnection httpURLConnectionM1267y = m1267y(c0291k);
            this.f1136o = httpURLConnectionM1267y;
            this.f1139r = httpURLConnectionM1267y.getResponseCode();
            String responseMessage = httpURLConnectionM1267y.getResponseMessage();
            int i8 = this.f1139r;
            if (i8 < 200 || i8 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionM1267y.getHeaderFields();
                if (this.f1139r == 416) {
                    if (c0291k.f1097g == AbstractC0304x.m1285c(httpURLConnectionM1267y.getHeaderField("Content-Range"))) {
                        this.f1138q = true;
                        m1227t(c0291k);
                        long j9 = c0291k.f1098h;
                        if (j9 != -1) {
                            return j9;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionM1267y.getErrorStream();
                try {
                    bArrM7293b = errorStream != null ? AbstractC1549b.m7293b(errorStream) : AbstractC0144e0.f474f;
                } catch (IOException unused) {
                    bArrM7293b = AbstractC0144e0.f474f;
                }
                byte[] bArr = bArrM7293b;
                m1263u();
                throw new C0302v(this.f1139r, responseMessage, this.f1139r == 416 ? new C0288h(2008) : null, headerFields, c0291k, bArr);
            }
            String contentType = httpURLConnectionM1267y.getContentType();
            InterfaceC1316p interfaceC1316p = this.f1133l;
            if (interfaceC1316p != null && !interfaceC1316p.apply(contentType)) {
                m1263u();
                throw new C0301u(contentType, c0291k);
            }
            if (this.f1139r == 200) {
                long j10 = c0291k.f1097g;
                if (j10 != 0) {
                    j8 = j10;
                }
            }
            boolean zM1266x = m1266x(httpURLConnectionM1267y);
            if (zM1266x) {
                this.f1140s = c0291k.f1098h;
            } else {
                long j11 = c0291k.f1098h;
                if (j11 != -1) {
                    this.f1140s = j11;
                } else {
                    long jM1284b = AbstractC0304x.m1284b(httpURLConnectionM1267y.getHeaderField("Content-Length"), httpURLConnectionM1267y.getHeaderField("Content-Range"));
                    this.f1140s = jM1284b != -1 ? jM1284b - j8 : -1L;
                }
            }
            try {
                this.f1137p = httpURLConnectionM1267y.getInputStream();
                if (zM1266x) {
                    this.f1137p = new GZIPInputStream(this.f1137p);
                }
                this.f1138q = true;
                m1227t(c0291k);
                try {
                    m1262C(j8, c0291k);
                    return this.f1140s;
                } catch (IOException e9) {
                    m1263u();
                    if (e9 instanceof C0300t) {
                        throw ((C0300t) e9);
                    }
                    throw new C0300t(e9, c0291k, 2000, 1);
                }
            } catch (IOException e10) {
                m1263u();
                throw new C0300t(e10, c0291k, 2000, 1);
            }
        } catch (IOException e11) {
            m1263u();
            throw C0300t.m1280b(e11, c0291k, 1);
        }
    }

    @Override // p463y0.InterfaceC7880o
    public int read(byte[] bArr, int i8, int i9) throws C0300t {
        try {
            return m1261B(bArr, i8, i9);
        } catch (IOException e9) {
            throw C0300t.m1280b(e9, (C0291k) AbstractC0144e0.m396i(this.f1135n), 2);
        }
    }

    private C0294n(String str, int i8, int i9, boolean z8, boolean z9, C0303w c0303w, InterfaceC1316p interfaceC1316p, boolean z10) {
        super(true);
        this.f1130i = str;
        this.f1128g = i8;
        this.f1129h = i9;
        this.f1126e = z8;
        this.f1127f = z9;
        if (z8 && z9) {
            throw new IllegalArgumentException("crossProtocolRedirectsForceOriginal should not be set if allowCrossProtocolRedirects is true");
        }
        this.f1131j = c0303w;
        this.f1133l = interfaceC1316p;
        this.f1132k = new C0303w();
        this.f1134m = z10;
    }
}
