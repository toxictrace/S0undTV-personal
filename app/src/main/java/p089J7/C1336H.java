package p089J7;

import java.io.Closeable;
import java.util.List;
import p134O7.C1815h;
import p161R7.AbstractC2299e;
import p169S6.AbstractC2370p;
import p276d8.InterfaceC5919d0;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: J7.H */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1336H implements Closeable {

    /* JADX INFO: renamed from: A */
    private final C1815h f5347A;

    /* JADX INFO: renamed from: B */
    private InterfaceC1340L f5348B;

    /* JADX INFO: renamed from: C */
    private C1346d f5349C;

    /* JADX INFO: renamed from: D */
    private final boolean f5350D;

    /* JADX INFO: renamed from: E */
    private final boolean f5351E;

    /* JADX INFO: renamed from: n */
    private final C1334F f5352n;

    /* JADX INFO: renamed from: o */
    private final EnumC1333E f5353o;

    /* JADX INFO: renamed from: p */
    private final String f5354p;

    /* JADX INFO: renamed from: q */
    private final int f5355q;

    /* JADX INFO: renamed from: r */
    private final C1367y f5356r;

    /* JADX INFO: renamed from: s */
    private final C1368z f5357s;

    /* JADX INFO: renamed from: t */
    private final AbstractC1337I f5358t;

    /* JADX INFO: renamed from: u */
    private final InterfaceC5919d0 f5359u;

    /* JADX INFO: renamed from: v */
    private final C1336H f5360v;

    /* JADX INFO: renamed from: w */
    private final C1336H f5361w;

    /* JADX INFO: renamed from: x */
    private final C1336H f5362x;

    /* JADX INFO: renamed from: y */
    private final long f5363y;

    /* JADX INFO: renamed from: z */
    private final long f5364z;

    public C1336H(C1334F c1334f, EnumC1333E enumC1333E, String str, int i8, C1367y c1367y, C1368z c1368z, AbstractC1337I abstractC1337I, InterfaceC5919d0 interfaceC5919d0, C1336H c1336h, C1336H c1336h2, C1336H c1336h3, long j8, long j9, C1815h c1815h, InterfaceC1340L interfaceC1340L) {
        AbstractC6232n.m31003e(c1334f, "request");
        AbstractC6232n.m31003e(enumC1333E, "protocol");
        AbstractC6232n.m31003e(str, "message");
        AbstractC6232n.m31003e(c1368z, "headers");
        AbstractC6232n.m31003e(abstractC1337I, "body");
        AbstractC6232n.m31003e(interfaceC1340L, "trailersSource");
        this.f5352n = c1334f;
        this.f5353o = enumC1333E;
        this.f5354p = str;
        this.f5355q = i8;
        this.f5356r = c1367y;
        this.f5357s = c1368z;
        this.f5358t = abstractC1337I;
        this.f5359u = interfaceC5919d0;
        this.f5360v = c1336h;
        this.f5361w = c1336h2;
        this.f5362x = c1336h3;
        this.f5363y = j8;
        this.f5364z = j9;
        this.f5347A = c1815h;
        this.f5348B = interfaceC1340L;
        boolean z8 = true;
        this.f5350D = 200 <= i8 && i8 < 300;
        if (i8 != 307 && i8 != 308) {
            switch (i8) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    z8 = false;
                    break;
            }
        }
        this.f5351E = z8;
    }

    /* JADX INFO: renamed from: V */
    public static /* synthetic */ String m5908V(C1336H c1336h, String str, String str2, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            str2 = null;
        }
        return c1336h.m5914O(str, str2);
    }

    /* JADX INFO: renamed from: A0 */
    public final long m5910A0() {
        return this.f5363y;
    }

    /* JADX INFO: renamed from: D0 */
    public final InterfaceC5919d0 m5911D0() {
        return this.f5359u;
    }

    /* JADX INFO: renamed from: J */
    public final String m5912J(String str) {
        AbstractC6232n.m31003e(str, "name");
        return m5908V(this, str, null, 2, null);
    }

    /* JADX INFO: renamed from: J0 */
    public final boolean m5913J0() {
        return this.f5350D;
    }

    /* JADX INFO: renamed from: O */
    public final String m5914O(String str, String str2) {
        AbstractC6232n.m31003e(str, "name");
        String strM6176b = this.f5357s.m6176b(str);
        return strM6176b == null ? str2 : strM6176b;
    }

    /* JADX INFO: renamed from: X */
    public final C1368z m5915X() {
        return this.f5357s;
    }

    /* JADX INFO: renamed from: Y */
    public final String m5916Y() {
        return this.f5354p;
    }

    /* JADX INFO: renamed from: Z */
    public final C1336H m5917Z() {
        return this.f5360v;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC1337I m5918b() {
        return this.f5358t;
    }

    /* JADX INFO: renamed from: c */
    public final C1346d m5919c() {
        C1346d c1346d = this.f5349C;
        if (c1346d != null) {
            return c1346d;
        }
        C1346d c1346dM6045a = C1346d.f5448n.m6045a(this.f5357s);
        this.f5349C = c1346dM6045a;
        return c1346dM6045a;
    }

    /* JADX INFO: renamed from: c0 */
    public final a m5920c0() {
        return new a(this);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f5358t.close();
    }

    /* JADX INFO: renamed from: d0 */
    public final C1336H m5921d0() {
        return this.f5362x;
    }

    /* JADX INFO: renamed from: k */
    public final C1336H m5922k() {
        return this.f5361w;
    }

    /* JADX INFO: renamed from: k0 */
    public final EnumC1333E m5923k0() {
        return this.f5353o;
    }

    /* JADX INFO: renamed from: m */
    public final List m5924m() {
        String str;
        C1368z c1368z = this.f5357s;
        int i8 = this.f5355q;
        if (i8 == 401) {
            str = "WWW-Authenticate";
        } else {
            if (i8 != 407) {
                return AbstractC2370p.m11036j();
            }
            str = "Proxy-Authenticate";
        }
        return AbstractC2299e.m10725a(c1368z, str);
    }

    /* JADX INFO: renamed from: n */
    public final int m5925n() {
        return this.f5355q;
    }

    /* JADX INFO: renamed from: n0 */
    public final long m5926n0() {
        return this.f5364z;
    }

    /* JADX INFO: renamed from: r */
    public final C1815h m5927r() {
        return this.f5347A;
    }

    public String toString() {
        return "Response{protocol=" + this.f5353o + ", code=" + this.f5355q + ", message=" + this.f5354p + ", url=" + this.f5352n.m5875k() + '}';
    }

    /* JADX INFO: renamed from: v */
    public final C1367y m5928v() {
        return this.f5356r;
    }

    /* JADX INFO: renamed from: y0 */
    public final C1334F m5929y0() {
        return this.f5352n;
    }

    /* JADX INFO: renamed from: J7.H$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {

        /* JADX INFO: renamed from: a */
        private C1334F f5365a;

        /* JADX INFO: renamed from: b */
        private EnumC1333E f5366b;

        /* JADX INFO: renamed from: c */
        private int f5367c;

        /* JADX INFO: renamed from: d */
        private String f5368d;

        /* JADX INFO: renamed from: e */
        private C1367y f5369e;

        /* JADX INFO: renamed from: f */
        private C1368z.a f5370f;

        /* JADX INFO: renamed from: g */
        private AbstractC1337I f5371g;

        /* JADX INFO: renamed from: h */
        private InterfaceC5919d0 f5372h;

        /* JADX INFO: renamed from: i */
        private C1336H f5373i;

        /* JADX INFO: renamed from: j */
        private C1336H f5374j;

        /* JADX INFO: renamed from: k */
        private C1336H f5375k;

        /* JADX INFO: renamed from: l */
        private long f5376l;

        /* JADX INFO: renamed from: m */
        private long f5377m;

        /* JADX INFO: renamed from: n */
        private C1815h f5378n;

        /* JADX INFO: renamed from: o */
        private InterfaceC1340L f5379o;

        public a() {
            this.f5367c = -1;
            this.f5371g = AbstractC1337I.f5381o;
            this.f5379o = InterfaceC1340L.f5399b;
            this.f5370f = new C1368z.a();
        }

        /* JADX INFO: renamed from: e */
        private final void m5930e(String str, C1336H c1336h) {
            if (c1336h != null) {
                if (c1336h.m5917Z() != null) {
                    throw new IllegalArgumentException((str + ".networkResponse != null").toString());
                }
                if (c1336h.m5922k() != null) {
                    throw new IllegalArgumentException((str + ".cacheResponse != null").toString());
                }
                if (c1336h.m5921d0() == null) {
                    return;
                }
                throw new IllegalArgumentException((str + ".priorResponse != null").toString());
            }
        }

        /* JADX INFO: renamed from: a */
        public a m5931a(String str, String str2) {
            AbstractC6232n.m31003e(str, "name");
            AbstractC6232n.m31003e(str2, "value");
            this.f5370f.m6183a(str, str2);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public a m5932b(AbstractC1337I abstractC1337I) {
            AbstractC6232n.m31003e(abstractC1337I, "body");
            this.f5371g = abstractC1337I;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public C1336H m5933c() {
            int i8 = this.f5367c;
            if (i8 < 0) {
                throw new IllegalStateException(("code < 0: " + this.f5367c).toString());
            }
            C1334F c1334f = this.f5365a;
            if (c1334f == null) {
                throw new IllegalStateException("request == null");
            }
            EnumC1333E enumC1333E = this.f5366b;
            if (enumC1333E == null) {
                throw new IllegalStateException("protocol == null");
            }
            String str = this.f5368d;
            if (str != null) {
                return new C1336H(c1334f, enumC1333E, str, i8, this.f5369e, this.f5370f.m6186d(), this.f5371g, this.f5372h, this.f5373i, this.f5374j, this.f5375k, this.f5376l, this.f5377m, this.f5378n, this.f5379o);
            }
            throw new IllegalStateException("message == null");
        }

        /* JADX INFO: renamed from: d */
        public a m5934d(C1336H c1336h) {
            m5930e("cacheResponse", c1336h);
            this.f5374j = c1336h;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public a m5935f(int i8) {
            this.f5367c = i8;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public final int m5936g() {
            return this.f5367c;
        }

        /* JADX INFO: renamed from: h */
        public a m5937h(C1367y c1367y) {
            this.f5369e = c1367y;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public a m5938i(String str, String str2) {
            AbstractC6232n.m31003e(str, "name");
            AbstractC6232n.m31003e(str2, "value");
            this.f5370f.m6190h(str, str2);
            return this;
        }

        /* JADX INFO: renamed from: j */
        public a m5939j(C1368z c1368z) {
            AbstractC6232n.m31003e(c1368z, "headers");
            this.f5370f = c1368z.m6179f();
            return this;
        }

        /* JADX INFO: renamed from: k */
        public final void m5940k(C1815h c1815h) {
            AbstractC6232n.m31003e(c1815h, "exchange");
            this.f5378n = c1815h;
        }

        /* JADX INFO: renamed from: l */
        public a m5941l(String str) {
            AbstractC6232n.m31003e(str, "message");
            this.f5368d = str;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public a m5942m(C1336H c1336h) {
            m5930e("networkResponse", c1336h);
            this.f5373i = c1336h;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public a m5943n(C1336H c1336h) {
            this.f5375k = c1336h;
            return this;
        }

        /* JADX INFO: renamed from: o */
        public a m5944o(EnumC1333E enumC1333E) {
            AbstractC6232n.m31003e(enumC1333E, "protocol");
            this.f5366b = enumC1333E;
            return this;
        }

        /* JADX INFO: renamed from: p */
        public a m5945p(long j8) {
            this.f5377m = j8;
            return this;
        }

        /* JADX INFO: renamed from: q */
        public a m5946q(C1334F c1334f) {
            AbstractC6232n.m31003e(c1334f, "request");
            this.f5365a = c1334f;
            return this;
        }

        /* JADX INFO: renamed from: r */
        public a m5947r(long j8) {
            this.f5376l = j8;
            return this;
        }

        /* JADX INFO: renamed from: s */
        public a m5948s(InterfaceC5919d0 interfaceC5919d0) {
            AbstractC6232n.m31003e(interfaceC5919d0, "socket");
            this.f5372h = interfaceC5919d0;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public a m5949t(InterfaceC1340L interfaceC1340L) {
            AbstractC6232n.m31003e(interfaceC1340L, "trailersSource");
            this.f5379o = interfaceC1340L;
            return this;
        }

        public a(C1336H c1336h) {
            AbstractC6232n.m31003e(c1336h, "response");
            this.f5367c = -1;
            this.f5371g = AbstractC1337I.f5381o;
            this.f5379o = InterfaceC1340L.f5399b;
            this.f5365a = c1336h.m5929y0();
            this.f5366b = c1336h.m5923k0();
            this.f5367c = c1336h.m5925n();
            this.f5368d = c1336h.m5916Y();
            this.f5369e = c1336h.m5928v();
            this.f5370f = c1336h.m5915X().m6179f();
            this.f5371g = c1336h.m5918b();
            this.f5372h = c1336h.m5911D0();
            this.f5373i = c1336h.m5917Z();
            this.f5374j = c1336h.m5922k();
            this.f5375k = c1336h.m5921d0();
            this.f5376l = c1336h.m5910A0();
            this.f5377m = c1336h.m5926n0();
            this.f5378n = c1336h.m5927r();
            this.f5379o = c1336h.f5348B;
        }
    }
}
