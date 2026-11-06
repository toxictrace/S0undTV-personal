package p089J7;

import java.util.List;
import p098K7.AbstractC1482c;
import p098K7.AbstractC1489j;
import p098K7.C1480a;
import p160R6.C2282n;
import p161R7.C2300f;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: J7.F */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1334F {

    /* JADX INFO: renamed from: a */
    private final C1329A f5326a;

    /* JADX INFO: renamed from: b */
    private final String f5327b;

    /* JADX INFO: renamed from: c */
    private final C1368z f5328c;

    /* JADX INFO: renamed from: d */
    private final AbstractC1335G f5329d;

    /* JADX INFO: renamed from: e */
    private final C1329A f5330e;

    /* JADX INFO: renamed from: f */
    private final AbstractC1482c f5331f;

    /* JADX INFO: renamed from: g */
    private C1346d f5332g;

    public C1334F(a aVar) {
        AbstractC6232n.m31003e(aVar, "builder");
        C1329A c1329aM5887l = aVar.m5887l();
        if (c1329aM5887l == null) {
            throw new IllegalStateException("url == null");
        }
        this.f5326a = c1329aM5887l;
        this.f5327b = aVar.m5885j();
        this.f5328c = aVar.m5884i().m6186d();
        this.f5329d = aVar.m5882g();
        this.f5330e = aVar.m5883h();
        this.f5331f = aVar.m5886k();
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC1335G m5865a() {
        return this.f5329d;
    }

    /* JADX INFO: renamed from: b */
    public final C1346d m5866b() {
        C1346d c1346d = this.f5332g;
        if (c1346d != null) {
            return c1346d;
        }
        C1346d c1346dM6045a = C1346d.f5448n.m6045a(this.f5328c);
        this.f5332g = c1346dM6045a;
        return c1346dM6045a;
    }

    /* JADX INFO: renamed from: c */
    public final C1329A m5867c() {
        return this.f5330e;
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC1482c m5868d() {
        return this.f5331f;
    }

    /* JADX INFO: renamed from: e */
    public final String m5869e(String str) {
        AbstractC6232n.m31003e(str, "name");
        return this.f5328c.m6176b(str);
    }

    /* JADX INFO: renamed from: f */
    public final C1368z m5870f() {
        return this.f5328c;
    }

    /* JADX INFO: renamed from: g */
    public final List m5871g(String str) {
        AbstractC6232n.m31003e(str, "name");
        return this.f5328c.m6182n(str);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m5872h() {
        return this.f5326a.m5716h();
    }

    /* JADX INFO: renamed from: i */
    public final String m5873i() {
        return this.f5327b;
    }

    /* JADX INFO: renamed from: j */
    public final a m5874j() {
        return new a(this);
    }

    /* JADX INFO: renamed from: k */
    public final C1329A m5875k() {
        return this.f5326a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append("Request{method=");
        sb.append(this.f5327b);
        sb.append(", url=");
        sb.append(this.f5326a);
        if (this.f5328c.size() != 0) {
            sb.append(", headers=[");
            int i8 = 0;
            for (Object obj : this.f5328c) {
                int i9 = i8 + 1;
                if (i8 < 0) {
                    AbstractC2370p.m11046t();
                }
                C2282n c2282n = (C2282n) obj;
                String str = (String) c2282n.m10689a();
                String str2 = (String) c2282n.m10690b();
                if (i8 > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                if (AbstractC1489j.m6944y(str)) {
                    str2 = "██";
                }
                sb.append(str2);
                i8 = i9;
            }
            sb.append(']');
        }
        if (!AbstractC6232n.m30999a(this.f5331f, C1480a.f6139a)) {
            sb.append(", tags=");
            sb.append(this.f5331f);
        }
        sb.append('}');
        return sb.toString();
    }

    /* JADX INFO: renamed from: J7.F$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {

        /* JADX INFO: renamed from: a */
        private C1329A f5333a;

        /* JADX INFO: renamed from: b */
        private String f5334b;

        /* JADX INFO: renamed from: c */
        private C1368z.a f5335c;

        /* JADX INFO: renamed from: d */
        private AbstractC1335G f5336d;

        /* JADX INFO: renamed from: e */
        private C1329A f5337e;

        /* JADX INFO: renamed from: f */
        private AbstractC1482c f5338f;

        public a() {
            this.f5338f = C1480a.f6139a;
            this.f5334b = "GET";
            this.f5335c = new C1368z.a();
        }

        /* JADX INFO: renamed from: e */
        private final String m5876e(String str) {
            if (AbstractC6817n.m32631L(str, "ws:", true)) {
                StringBuilder sb = new StringBuilder();
                sb.append("http:");
                String strSubstring = str.substring(3);
                AbstractC6232n.m31002d(strSubstring, "substring(...)");
                sb.append(strSubstring);
                return sb.toString();
            }
            if (!AbstractC6817n.m32631L(str, "wss:", true)) {
                return str;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("https:");
            String strSubstring2 = str.substring(4);
            AbstractC6232n.m31002d(strSubstring2, "substring(...)");
            sb2.append(strSubstring2);
            return sb2.toString();
        }

        /* JADX INFO: renamed from: a */
        public a m5877a(String str, String str2) {
            AbstractC6232n.m31003e(str, "name");
            AbstractC6232n.m31003e(str2, "value");
            this.f5335c.m6183a(str, str2);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public C1334F m5878b() {
            return new C1334F(this);
        }

        /* JADX INFO: renamed from: c */
        public a m5879c(C1346d c1346d) {
            AbstractC6232n.m31003e(c1346d, "cacheControl");
            String string = c1346d.toString();
            return string.length() == 0 ? m5892q("Cache-Control") : m5888m("Cache-Control", string);
        }

        /* JADX INFO: renamed from: d */
        public final a m5880d(C1329A c1329a) {
            this.f5337e = c1329a;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public a m5881f() {
            return m5890o("GET", null);
        }

        /* JADX INFO: renamed from: g */
        public final AbstractC1335G m5882g() {
            return this.f5336d;
        }

        /* JADX INFO: renamed from: h */
        public final C1329A m5883h() {
            return this.f5337e;
        }

        /* JADX INFO: renamed from: i */
        public final C1368z.a m5884i() {
            return this.f5335c;
        }

        /* JADX INFO: renamed from: j */
        public final String m5885j() {
            return this.f5334b;
        }

        /* JADX INFO: renamed from: k */
        public final AbstractC1482c m5886k() {
            return this.f5338f;
        }

        /* JADX INFO: renamed from: l */
        public final C1329A m5887l() {
            return this.f5333a;
        }

        /* JADX INFO: renamed from: m */
        public a m5888m(String str, String str2) {
            AbstractC6232n.m31003e(str, "name");
            AbstractC6232n.m31003e(str2, "value");
            this.f5335c.m6190h(str, str2);
            return this;
        }

        /* JADX INFO: renamed from: n */
        public a m5889n(C1368z c1368z) {
            AbstractC6232n.m31003e(c1368z, "headers");
            this.f5335c = c1368z.m6179f();
            return this;
        }

        /* JADX INFO: renamed from: o */
        public a m5890o(String str, AbstractC1335G abstractC1335G) {
            AbstractC6232n.m31003e(str, "method");
            if (str.length() <= 0) {
                throw new IllegalArgumentException("method.isEmpty() == true");
            }
            if (abstractC1335G == null) {
                if (C2300f.m10735e(str)) {
                    throw new IllegalArgumentException(("method " + str + " must have a request body.").toString());
                }
            } else if (!C2300f.m10734c(str)) {
                throw new IllegalArgumentException(("method " + str + " must not have a request body.").toString());
            }
            this.f5334b = str;
            this.f5336d = abstractC1335G;
            return this;
        }

        /* JADX INFO: renamed from: p */
        public a m5891p(AbstractC1335G abstractC1335G) {
            AbstractC6232n.m31003e(abstractC1335G, "body");
            return m5890o("POST", abstractC1335G);
        }

        /* JADX INFO: renamed from: q */
        public a m5892q(String str) {
            AbstractC6232n.m31003e(str, "name");
            this.f5335c.m6189g(str);
            return this;
        }

        /* JADX INFO: renamed from: r */
        public a m5893r(C1329A c1329a) {
            AbstractC6232n.m31003e(c1329a, "url");
            this.f5333a = c1329a;
            return this;
        }

        /* JADX INFO: renamed from: s */
        public a m5894s(String str) {
            AbstractC6232n.m31003e(str, "url");
            return m5893r(C1329A.f5221j.m5757c(m5876e(str)));
        }

        public a(C1334F c1334f) {
            AbstractC6232n.m31003e(c1334f, "request");
            this.f5338f = C1480a.f6139a;
            this.f5333a = c1334f.m5875k();
            this.f5334b = c1334f.m5873i();
            this.f5336d = c1334f.m5865a();
            this.f5338f = c1334f.m5868d();
            this.f5335c = c1334f.m5870f().m6179f();
            this.f5337e = c1334f.m5867c();
        }
    }

    public /* synthetic */ C1334F(C1329A c1329a, C1368z c1368z, String str, AbstractC1335G abstractC1335G, int i8, AbstractC6226h abstractC6226h) {
        this(c1329a, (i8 & 2) != 0 ? C1368z.f5673o.m6191a(new String[0]) : c1368z, (i8 & 4) != 0 ? "\u0000" : str, (i8 & 8) != 0 ? null : abstractC1335G);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1334F(C1329A c1329a, C1368z c1368z, String str, AbstractC1335G abstractC1335G) {
        AbstractC6232n.m31003e(c1329a, "url");
        AbstractC6232n.m31003e(c1368z, "headers");
        AbstractC6232n.m31003e(str, "method");
        a aVarM5889n = new a().m5893r(c1329a).m5889n(c1368z);
        if (AbstractC6232n.m30999a(str, "\u0000")) {
            if (abstractC1335G != null) {
                str = "POST";
            } else {
                str = "GET";
            }
        }
        this(aVarM5889n.m5890o(str, abstractC1335G));
    }
}
