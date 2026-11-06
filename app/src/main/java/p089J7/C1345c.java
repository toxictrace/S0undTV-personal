package p089J7;

import androidx.activity.AbstractC3325r;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import okhttp3.internal.platform.AbstractC6832c;
import p098K7.AbstractC1489j;
import p116M7.C1667d;
import p116M7.C1669f;
import p116M7.InterfaceC1666c;
import p125N7.C1762d;
import p160R6.C2267A;
import p161R7.C2300f;
import p161R7.C2305k;
import p169S6.AbstractC2351M;
import p169S6.AbstractC2370p;
import p264c7.AbstractC4373c;
import p276d8.AbstractC5900N;
import p276d8.AbstractC5932l;
import p276d8.AbstractC5934n;
import p276d8.AbstractC5935o;
import p276d8.C5906U;
import p276d8.C5920e;
import p276d8.C5926h;
import p276d8.InterfaceC5917c0;
import p276d8.InterfaceC5921e0;
import p276d8.InterfaceC5922f;
import p276d8.InterfaceC5924g;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p305g7.C6217E;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: J7.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1345c implements Closeable, Flushable {

    /* JADX INFO: renamed from: t */
    public static final b f5416t = new b(null);

    /* JADX INFO: renamed from: n */
    private final C1669f f5417n;

    /* JADX INFO: renamed from: o */
    private int f5418o;

    /* JADX INFO: renamed from: p */
    private int f5419p;

    /* JADX INFO: renamed from: q */
    private int f5420q;

    /* JADX INFO: renamed from: r */
    private int f5421r;

    /* JADX INFO: renamed from: s */
    private int f5422s;

    /* JADX INFO: renamed from: J7.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a extends AbstractC1337I {

        /* JADX INFO: renamed from: p */
        private final C1669f.d f5423p;

        /* JADX INFO: renamed from: q */
        private final String f5424q;

        /* JADX INFO: renamed from: r */
        private final String f5425r;

        /* JADX INFO: renamed from: s */
        private final InterfaceC5924g f5426s;

        /* JADX INFO: renamed from: J7.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class C8035a extends AbstractC5935o {

            /* JADX INFO: renamed from: o */
            final /* synthetic */ a f5427o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C8035a(InterfaceC5921e0 interfaceC5921e0, a aVar) {
                super(interfaceC5921e0);
                this.f5427o = aVar;
            }

            @Override // p276d8.AbstractC5935o, p276d8.InterfaceC5921e0, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                this.f5427o.m5999r().close();
                super.close();
            }
        }

        public a(C1669f.d dVar, String str, String str2) {
            AbstractC6232n.m31003e(dVar, "snapshot");
            this.f5423p = dVar;
            this.f5424q = str;
            this.f5425r = str2;
            this.f5426s = AbstractC5900N.m29563c(new C8035a(dVar.m7940b(1), this));
        }

        @Override // p089J7.AbstractC1337I
        /* JADX INFO: renamed from: c */
        public long mo5952c() {
            String str = this.f5425r;
            if (str != null) {
                return AbstractC1489j.m6914C(str, -1L);
            }
            return -1L;
        }

        @Override // p089J7.AbstractC1337I
        /* JADX INFO: renamed from: k */
        public C1331C mo5953k() {
            String str = this.f5424q;
            if (str != null) {
                return C1331C.f5239e.m5777b(str);
            }
            return null;
        }

        @Override // p089J7.AbstractC1337I
        /* JADX INFO: renamed from: m */
        public InterfaceC5924g mo5954m() {
            return this.f5426s;
        }

        /* JADX INFO: renamed from: r */
        public final C1669f.d m5999r() {
            return this.f5423p;
        }
    }

    /* JADX INFO: renamed from: J7.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: d */
        private final Set m6000d(C1368z c1368z) {
            int size = c1368z.size();
            TreeSet treeSet = null;
            for (int i8 = 0; i8 < size; i8++) {
                if (AbstractC6817n.m32622C("Vary", c1368z.m6178e(i8), true)) {
                    String strM6181m = c1368z.m6181m(i8);
                    if (treeSet == null) {
                        treeSet = new TreeSet(AbstractC6817n.m32623D(C6217E.f27852a));
                    }
                    Iterator it = AbstractC6817n.m32505G0(strM6181m, new char[]{','}, false, 0, 6, null).iterator();
                    while (it.hasNext()) {
                        treeSet.add(AbstractC6817n.m32532X0((String) it.next()).toString());
                    }
                }
            }
            return treeSet == null ? AbstractC2351M.m10940d() : treeSet;
        }

        /* JADX INFO: renamed from: e */
        private final C1368z m6001e(C1368z c1368z, C1368z c1368z2) {
            Set setM6000d = m6000d(c1368z2);
            if (setM6000d.isEmpty()) {
                return C1368z.f5674p;
            }
            C1368z.a aVar = new C1368z.a();
            int size = c1368z.size();
            for (int i8 = 0; i8 < size; i8++) {
                String strM6178e = c1368z.m6178e(i8);
                if (setM6000d.contains(strM6178e)) {
                    aVar.m6183a(strM6178e, c1368z.m6181m(i8));
                }
            }
            return aVar.m6186d();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m6002a(C1336H c1336h) {
            AbstractC6232n.m31003e(c1336h, "<this>");
            return m6000d(c1336h.m5915X()).contains("*");
        }

        /* JADX INFO: renamed from: b */
        public final String m6003b(C1329A c1329a) {
            AbstractC6232n.m31003e(c1329a, "url");
            return C5926h.f26436q.m29798d(c1329a.toString()).m29779B().mo29690s();
        }

        /* JADX INFO: renamed from: c */
        public final int m6004c(InterfaceC5924g interfaceC5924g) throws IOException {
            AbstractC6232n.m31003e(interfaceC5924g, "source");
            try {
                long jMo29642U = interfaceC5924g.mo29642U();
                String strMo29635E0 = interfaceC5924g.mo29635E0();
                if (jMo29642U >= 0 && jMo29642U <= 2147483647L && strMo29635E0.length() <= 0) {
                    return (int) jMo29642U;
                }
                throw new IOException("expected an int but was \"" + jMo29642U + strMo29635E0 + '\"');
            } catch (NumberFormatException e9) {
                throw new IOException(e9.getMessage());
            }
        }

        /* JADX INFO: renamed from: f */
        public final C1368z m6005f(C1336H c1336h) {
            AbstractC6232n.m31003e(c1336h, "<this>");
            C1336H c1336hM5917Z = c1336h.m5917Z();
            AbstractC6232n.m31000b(c1336hM5917Z);
            return m6001e(c1336hM5917Z.m5929y0().m5870f(), c1336h.m5915X());
        }

        /* JADX INFO: renamed from: g */
        public final boolean m6006g(C1336H c1336h, C1368z c1368z, C1334F c1334f) {
            AbstractC6232n.m31003e(c1336h, "cachedResponse");
            AbstractC6232n.m31003e(c1368z, "cachedRequest");
            AbstractC6232n.m31003e(c1334f, "newRequest");
            Set<String> setM6000d = m6000d(c1336h.m5915X());
            if (AbstractC3325r.m14835a(setM6000d) && setM6000d.isEmpty()) {
                return true;
            }
            for (String str : setM6000d) {
                if (!AbstractC6232n.m30999a(c1368z.m6182n(str), c1334f.m5871g(str))) {
                    return false;
                }
            }
            return true;
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: J7.c$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class d implements InterfaceC1666c {

        /* JADX INFO: renamed from: a */
        private final C1669f.b f5441a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC5917c0 f5442b;

        /* JADX INFO: renamed from: c */
        private final InterfaceC5917c0 f5443c;

        /* JADX INFO: renamed from: d */
        private boolean f5444d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ C1345c f5445e;

        /* JADX INFO: renamed from: J7.c$d$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class a extends AbstractC5934n {

            /* JADX INFO: renamed from: o */
            final /* synthetic */ C1345c f5446o;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ d f5447p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C1345c c1345c, d dVar, InterfaceC5917c0 interfaceC5917c0) {
                super(interfaceC5917c0);
                this.f5446o = c1345c;
                this.f5447p = dVar;
            }

            @Override // p276d8.AbstractC5934n, p276d8.InterfaceC5917c0, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                C1345c c1345c = this.f5446o;
                d dVar = this.f5447p;
                synchronized (c1345c) {
                    if (dVar.m6015d()) {
                        return;
                    }
                    dVar.m6016e(true);
                    c1345c.m5998v(c1345c.m5994k() + 1);
                    super.close();
                    this.f5447p.f5441a.m7915c();
                }
            }
        }

        public d(C1345c c1345c, C1669f.b bVar) {
            AbstractC6232n.m31003e(bVar, "editor");
            this.f5445e = c1345c;
            this.f5441a = bVar;
            InterfaceC5917c0 interfaceC5917c0M7919g = bVar.m7919g(1);
            this.f5442b = interfaceC5917c0M7919g;
            this.f5443c = new a(c1345c, this, interfaceC5917c0M7919g);
        }

        @Override // p116M7.InterfaceC1666c
        /* JADX INFO: renamed from: a */
        public void mo6013a() {
            C1345c c1345c = this.f5445e;
            synchronized (c1345c) {
                if (this.f5444d) {
                    return;
                }
                this.f5444d = true;
                c1345c.m5997r(c1345c.m5993c() + 1);
                AbstractC1489j.m6925f(this.f5442b);
                try {
                    this.f5441a.m7914b();
                } catch (IOException unused) {
                }
            }
        }

        @Override // p116M7.InterfaceC1666c
        /* JADX INFO: renamed from: b */
        public InterfaceC5917c0 mo6014b() {
            return this.f5443c;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m6015d() {
            return this.f5444d;
        }

        /* JADX INFO: renamed from: e */
        public final void m6016e(boolean z8) {
            this.f5444d = z8;
        }
    }

    public C1345c(C5906U c5906u, long j8, AbstractC5932l abstractC5932l, C1762d c1762d) {
        AbstractC6232n.m31003e(c5906u, "directory");
        AbstractC6232n.m31003e(abstractC5932l, "fileSystem");
        AbstractC6232n.m31003e(c1762d, "taskRunner");
        this.f5417n = new C1669f(abstractC5932l, c5906u, 201105, 2, j8, c1762d);
    }

    /* JADX INFO: renamed from: a */
    private final void m5988a(C1669f.b bVar) {
        if (bVar != null) {
            try {
                bVar.m7914b();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public final synchronized void m5989J() {
        this.f5421r++;
    }

    /* JADX INFO: renamed from: O */
    public final synchronized void m5990O(C1667d c1667d) {
        try {
            AbstractC6232n.m31003e(c1667d, "cacheStrategy");
            this.f5422s++;
            if (c1667d.m7872b() != null) {
                this.f5420q++;
            } else if (c1667d.m7871a() != null) {
                this.f5421r++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m5991V(C1336H c1336h, C1336H c1336h2) {
        C1669f.b bVarM7939a;
        AbstractC6232n.m31003e(c1336h, "cached");
        AbstractC6232n.m31003e(c1336h2, "network");
        c cVar = new c(c1336h2);
        AbstractC1337I abstractC1337IM5918b = c1336h.m5918b();
        AbstractC6232n.m31001c(abstractC1337IM5918b, "null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
        try {
            bVarM7939a = ((a) abstractC1337IM5918b).m5999r().m7939a();
            if (bVarM7939a == null) {
                return;
            }
            try {
                cVar.m6011e(bVarM7939a);
                bVarM7939a.m7915c();
            } catch (IOException unused) {
                m5988a(bVarM7939a);
            }
        } catch (IOException unused2) {
            bVarM7939a = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final C1336H m5992b(C1334F c1334f) {
        AbstractC6232n.m31003e(c1334f, "request");
        try {
            C1669f.d dVarM7905c0 = this.f5417n.m7905c0(f5416t.m6003b(c1334f.m5875k()));
            if (dVarM7905c0 == null) {
                return null;
            }
            try {
                c cVar = new c(dVarM7905c0.m7940b(0));
                C1336H c1336hM6010c = cVar.m6010c(dVarM7905c0);
                if (cVar.m6009a(c1334f, c1336hM6010c)) {
                    return c1336hM6010c;
                }
                AbstractC1489j.m6925f(c1336hM6010c.m5918b());
                return null;
            } catch (IOException unused) {
                AbstractC1489j.m6925f(dVarM7905c0);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m5993c() {
        return this.f5419p;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f5417n.close();
    }

    @Override // java.io.Flushable
    public void flush() {
        this.f5417n.flush();
    }

    /* JADX INFO: renamed from: k */
    public final int m5994k() {
        return this.f5418o;
    }

    /* JADX INFO: renamed from: m */
    public final InterfaceC1666c m5995m(C1336H c1336h) {
        C1669f.b bVarM7888Z;
        AbstractC6232n.m31003e(c1336h, "response");
        String strM5873i = c1336h.m5929y0().m5873i();
        if (C2300f.m10733a(c1336h.m5929y0().m5873i())) {
            try {
                m5996n(c1336h.m5929y0());
            } catch (IOException unused) {
            }
            return null;
        }
        if (!AbstractC6232n.m30999a(strM5873i, "GET")) {
            return null;
        }
        b bVar = f5416t;
        if (bVar.m6002a(c1336h)) {
            return null;
        }
        c cVar = new c(c1336h);
        try {
            bVarM7888Z = C1669f.m7888Z(this.f5417n, bVar.m6003b(c1336h.m5929y0().m5875k()), 0L, 2, null);
            if (bVarM7888Z == null) {
                return null;
            }
            try {
                cVar.m6011e(bVarM7888Z);
                return new d(this, bVarM7888Z);
            } catch (IOException unused2) {
                m5988a(bVarM7888Z);
                return null;
            }
        } catch (IOException unused3) {
            bVarM7888Z = null;
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m5996n(C1334F c1334f) {
        AbstractC6232n.m31003e(c1334f, "request");
        this.f5417n.m7902W0(f5416t.m6003b(c1334f.m5875k()));
    }

    /* JADX INFO: renamed from: r */
    public final void m5997r(int i8) {
        this.f5419p = i8;
    }

    /* JADX INFO: renamed from: v */
    public final void m5998v(int i8) {
        this.f5418o = i8;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1345c(AbstractC5932l abstractC5932l, C5906U c5906u, long j8) {
        this(c5906u, j8, abstractC5932l, C1762d.f7795m);
        AbstractC6232n.m31003e(abstractC5932l, "fileSystem");
        AbstractC6232n.m31003e(c5906u, "directory");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1345c(File file, long j8) {
        this(AbstractC5932l.f26469o, C5906U.a.m29611d(C5906U.f26374o, file, false, 1, null), j8);
        AbstractC6232n.m31003e(file, "directory");
    }

    /* JADX INFO: renamed from: J7.c$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c {

        /* JADX INFO: renamed from: k */
        public static final a f5428k = new a(null);

        /* JADX INFO: renamed from: l */
        private static final String f5429l;

        /* JADX INFO: renamed from: m */
        private static final String f5430m;

        /* JADX INFO: renamed from: a */
        private final C1329A f5431a;

        /* JADX INFO: renamed from: b */
        private final C1368z f5432b;

        /* JADX INFO: renamed from: c */
        private final String f5433c;

        /* JADX INFO: renamed from: d */
        private final EnumC1333E f5434d;

        /* JADX INFO: renamed from: e */
        private final int f5435e;

        /* JADX INFO: renamed from: f */
        private final String f5436f;

        /* JADX INFO: renamed from: g */
        private final C1368z f5437g;

        /* JADX INFO: renamed from: h */
        private final C1367y f5438h;

        /* JADX INFO: renamed from: i */
        private final long f5439i;

        /* JADX INFO: renamed from: j */
        private final long f5440j;

        /* JADX INFO: renamed from: J7.c$c$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class a {
            public /* synthetic */ a(AbstractC6226h abstractC6226h) {
                this();
            }

            private a() {
            }
        }

        static {
            StringBuilder sb = new StringBuilder();
            AbstractC6832c.a aVar = AbstractC6832c.f29722a;
            sb.append(aVar.m32669e().m32660j());
            sb.append("-Sent-Millis");
            f5429l = sb.toString();
            f5430m = aVar.m32669e().m32660j() + "-Received-Millis";
        }

        public c(InterfaceC5921e0 interfaceC5921e0) throws IOException {
            AbstractC6232n.m31003e(interfaceC5921e0, "rawSource");
            try {
                InterfaceC5924g interfaceC5924gM29563c = AbstractC5900N.m29563c(interfaceC5921e0);
                String strMo29635E0 = interfaceC5924gM29563c.mo29635E0();
                C1329A c1329aM5758d = C1329A.f5221j.m5758d(strMo29635E0);
                if (c1329aM5758d == null) {
                    IOException iOException = new IOException("Cache corruption for " + strMo29635E0);
                    AbstractC6832c.f29722a.m32669e().mo32647p("cache corruption", 5, iOException);
                    throw iOException;
                }
                this.f5431a = c1329aM5758d;
                this.f5433c = interfaceC5924gM29563c.mo29635E0();
                C1368z.a aVar = new C1368z.a();
                int iM6004c = C1345c.f5416t.m6004c(interfaceC5924gM29563c);
                for (int i8 = 0; i8 < iM6004c; i8++) {
                    aVar.m6184b(interfaceC5924gM29563c.mo29635E0());
                }
                this.f5432b = aVar.m6186d();
                C2305k c2305kM10766a = C2305k.f9673d.m10766a(interfaceC5924gM29563c.mo29635E0());
                this.f5434d = c2305kM10766a.f9674a;
                this.f5435e = c2305kM10766a.f9675b;
                this.f5436f = c2305kM10766a.f9676c;
                C1368z.a aVar2 = new C1368z.a();
                int iM6004c2 = C1345c.f5416t.m6004c(interfaceC5924gM29563c);
                for (int i9 = 0; i9 < iM6004c2; i9++) {
                    aVar2.m6184b(interfaceC5924gM29563c.mo29635E0());
                }
                String str = f5429l;
                String strM6187e = aVar2.m6187e(str);
                String str2 = f5430m;
                String strM6187e2 = aVar2.m6187e(str2);
                aVar2.m6189g(str);
                aVar2.m6189g(str2);
                this.f5439i = strM6187e != null ? Long.parseLong(strM6187e) : 0L;
                this.f5440j = strM6187e2 != null ? Long.parseLong(strM6187e2) : 0L;
                this.f5437g = aVar2.m6186d();
                if (this.f5431a.m5716h()) {
                    String strMo29635E1 = interfaceC5924gM29563c.mo29635E0();
                    if (strMo29635E1.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + strMo29635E1 + '\"');
                    }
                    this.f5438h = C1367y.f5668e.m6174c(!interfaceC5924gM29563c.mo29638M() ? EnumC1339K.f5389o.m5966a(interfaceC5924gM29563c.mo29635E0()) : EnumC1339K.SSL_3_0, C1352j.f5536b.m6068b(interfaceC5924gM29563c.mo29635E0()), m6007b(interfaceC5924gM29563c), m6007b(interfaceC5924gM29563c));
                } else {
                    this.f5438h = null;
                }
                C2267A c2267a = C2267A.f9604a;
                AbstractC4373c.m22937a(interfaceC5921e0, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC4373c.m22937a(interfaceC5921e0, th);
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        private final List m6007b(InterfaceC5924g interfaceC5924g) throws IOException {
            int iM6004c = C1345c.f5416t.m6004c(interfaceC5924g);
            if (iM6004c == -1) {
                return AbstractC2370p.m11036j();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(iM6004c);
                for (int i8 = 0; i8 < iM6004c; i8++) {
                    String strMo29635E0 = interfaceC5924g.mo29635E0();
                    C5920e c5920e = new C5920e();
                    C5926h c5926hM29795a = C5926h.f26436q.m29795a(strMo29635E0);
                    if (c5926hM29795a == null) {
                        throw new IOException("Corrupt certificate in cache entry");
                    }
                    c5920e.mo29623N(c5926hM29795a);
                    arrayList.add(certificateFactory.generateCertificate(c5920e.mo29649c1()));
                }
                return arrayList;
            } catch (CertificateException e9) {
                throw new IOException(e9.getMessage());
            }
        }

        /* JADX INFO: renamed from: d */
        private final void m6008d(InterfaceC5922f interfaceC5922f, List list) throws IOException {
            try {
                interfaceC5922f.mo29626X0(list.size()).writeByte(10);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    byte[] encoded = ((Certificate) it.next()).getEncoded();
                    C5926h.a aVar = C5926h.f26436q;
                    AbstractC6232n.m31000b(encoded);
                    interfaceC5922f.mo29629m0(C5926h.m29776f(C5926h.a.m29794g(aVar, encoded, 0, 0, 3, null), false, 1, null)).writeByte(10);
                }
            } catch (CertificateEncodingException e9) {
                throw new IOException(e9.getMessage());
            }
        }

        /* JADX INFO: renamed from: a */
        public final boolean m6009a(C1334F c1334f, C1336H c1336h) {
            AbstractC6232n.m31003e(c1334f, "request");
            AbstractC6232n.m31003e(c1336h, "response");
            return AbstractC6232n.m30999a(this.f5431a, c1334f.m5875k()) && AbstractC6232n.m30999a(this.f5433c, c1334f.m5873i()) && C1345c.f5416t.m6006g(c1336h, this.f5432b, c1334f);
        }

        /* JADX INFO: renamed from: c */
        public final C1336H m6010c(C1669f.d dVar) {
            AbstractC6232n.m31003e(dVar, "snapshot");
            String strM6176b = this.f5437g.m6176b("Content-Type");
            String strM6176b2 = this.f5437g.m6176b("Content-Length");
            return new C1336H.a().m5946q(new C1334F(this.f5431a, this.f5432b, this.f5433c, null, 8, null)).m5944o(this.f5434d).m5935f(this.f5435e).m5941l(this.f5436f).m5939j(this.f5437g).m5932b(new a(dVar, strM6176b, strM6176b2)).m5937h(this.f5438h).m5947r(this.f5439i).m5945p(this.f5440j).m5933c();
        }

        /* JADX INFO: renamed from: e */
        public final void m6011e(C1669f.b bVar) throws IOException {
            AbstractC6232n.m31003e(bVar, "editor");
            InterfaceC5922f interfaceC5922fM29562b = AbstractC5900N.m29562b(bVar.m7919g(0));
            try {
                interfaceC5922fM29562b.mo29629m0(this.f5431a.toString()).writeByte(10);
                interfaceC5922fM29562b.mo29629m0(this.f5433c).writeByte(10);
                interfaceC5922fM29562b.mo29626X0(this.f5432b.size()).writeByte(10);
                int size = this.f5432b.size();
                for (int i8 = 0; i8 < size; i8++) {
                    interfaceC5922fM29562b.mo29629m0(this.f5432b.m6178e(i8)).mo29629m0(": ").mo29629m0(this.f5432b.m6181m(i8)).writeByte(10);
                }
                interfaceC5922fM29562b.mo29629m0(new C2305k(this.f5434d, this.f5435e, this.f5436f).toString()).writeByte(10);
                interfaceC5922fM29562b.mo29626X0(this.f5437g.size() + 2).writeByte(10);
                int size2 = this.f5437g.size();
                for (int i9 = 0; i9 < size2; i9++) {
                    interfaceC5922fM29562b.mo29629m0(this.f5437g.m6178e(i9)).mo29629m0(": ").mo29629m0(this.f5437g.m6181m(i9)).writeByte(10);
                }
                interfaceC5922fM29562b.mo29629m0(f5429l).mo29629m0(": ").mo29626X0(this.f5439i).writeByte(10);
                interfaceC5922fM29562b.mo29629m0(f5430m).mo29629m0(": ").mo29626X0(this.f5440j).writeByte(10);
                if (this.f5431a.m5716h() && this.f5438h != null) {
                    interfaceC5922fM29562b.writeByte(10);
                    interfaceC5922fM29562b.mo29629m0(this.f5438h.m6166b().m6063c()).writeByte(10);
                    m6008d(interfaceC5922fM29562b, this.f5438h.m6168e());
                    m6008d(interfaceC5922fM29562b, this.f5438h.m6167d());
                    interfaceC5922fM29562b.mo29629m0(this.f5438h.m6169g().m5965f()).writeByte(10);
                }
                C2267A c2267a = C2267A.f9604a;
                AbstractC4373c.m22937a(interfaceC5922fM29562b, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC4373c.m22937a(interfaceC5922fM29562b, th);
                    throw th2;
                }
            }
        }

        public c(C1336H c1336h) {
            AbstractC6232n.m31003e(c1336h, "response");
            this.f5431a = c1336h.m5929y0().m5875k();
            this.f5432b = C1345c.f5416t.m6005f(c1336h);
            this.f5433c = c1336h.m5929y0().m5873i();
            this.f5434d = c1336h.m5923k0();
            this.f5435e = c1336h.m5925n();
            this.f5436f = c1336h.m5916Y();
            this.f5437g = c1336h.m5915X();
            this.f5438h = c1336h.m5928v();
            this.f5439i = c1336h.m5910A0();
            this.f5440j = c1336h.m5926n0();
        }
    }
}
