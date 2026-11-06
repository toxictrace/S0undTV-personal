package p179T7;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p098K7.AbstractC1489j;
import p169S6.AbstractC2364j;
import p169S6.AbstractC2370p;
import p276d8.AbstractC5900N;
import p276d8.C5920e;
import p276d8.C5926h;
import p276d8.InterfaceC5921e0;
import p276d8.InterfaceC5924g;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: T7.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2481e {

    /* JADX INFO: renamed from: a */
    public static final C2481e f10509a;

    /* JADX INFO: renamed from: b */
    private static final C2480d[] f10510b;

    /* JADX INFO: renamed from: c */
    private static final Map f10511c;

    static {
        C2481e c2481e = new C2481e();
        f10509a = c2481e;
        C2480d c2480d = new C2480d(C2480d.f10505j, "");
        C5926h c5926h = C2480d.f10502g;
        C2480d c2480d2 = new C2480d(c5926h, "GET");
        C2480d c2480d3 = new C2480d(c5926h, "POST");
        C5926h c5926h2 = C2480d.f10503h;
        C2480d c2480d4 = new C2480d(c5926h2, "/");
        C2480d c2480d5 = new C2480d(c5926h2, "/index.html");
        C5926h c5926h3 = C2480d.f10504i;
        C2480d c2480d6 = new C2480d(c5926h3, "http");
        C2480d c2480d7 = new C2480d(c5926h3, "https");
        C5926h c5926h4 = C2480d.f10501f;
        f10510b = new C2480d[]{c2480d, c2480d2, c2480d3, c2480d4, c2480d5, c2480d6, c2480d7, new C2480d(c5926h4, "200"), new C2480d(c5926h4, "204"), new C2480d(c5926h4, "206"), new C2480d(c5926h4, "304"), new C2480d(c5926h4, "400"), new C2480d(c5926h4, "404"), new C2480d(c5926h4, "500"), new C2480d("accept-charset", ""), new C2480d("accept-encoding", "gzip, deflate"), new C2480d("accept-language", ""), new C2480d("accept-ranges", ""), new C2480d("accept", ""), new C2480d("access-control-allow-origin", ""), new C2480d("age", ""), new C2480d("allow", ""), new C2480d("authorization", ""), new C2480d("cache-control", ""), new C2480d("content-disposition", ""), new C2480d("content-encoding", ""), new C2480d("content-language", ""), new C2480d("content-length", ""), new C2480d("content-location", ""), new C2480d("content-range", ""), new C2480d("content-type", ""), new C2480d("cookie", ""), new C2480d("date", ""), new C2480d("etag", ""), new C2480d("expect", ""), new C2480d("expires", ""), new C2480d("from", ""), new C2480d("host", ""), new C2480d("if-match", ""), new C2480d("if-modified-since", ""), new C2480d("if-none-match", ""), new C2480d("if-range", ""), new C2480d("if-unmodified-since", ""), new C2480d("last-modified", ""), new C2480d("link", ""), new C2480d("location", ""), new C2480d("max-forwards", ""), new C2480d("proxy-authenticate", ""), new C2480d("proxy-authorization", ""), new C2480d("range", ""), new C2480d("referer", ""), new C2480d("refresh", ""), new C2480d("retry-after", ""), new C2480d("server", ""), new C2480d("set-cookie", ""), new C2480d("strict-transport-security", ""), new C2480d("transfer-encoding", ""), new C2480d("user-agent", ""), new C2480d("vary", ""), new C2480d("via", ""), new C2480d("www-authenticate", "")};
        f10511c = c2481e.m11718d();
    }

    private C2481e() {
    }

    /* JADX INFO: renamed from: d */
    private final Map m11718d() {
        C2480d[] c2480dArr = f10510b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(c2480dArr.length, 1.0f);
        int length = c2480dArr.length;
        for (int i8 = 0; i8 < length; i8++) {
            C2480d[] c2480dArr2 = f10510b;
            if (!linkedHashMap.containsKey(c2480dArr2[i8].f10506a)) {
                linkedHashMap.put(c2480dArr2[i8].f10506a, Integer.valueOf(i8));
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        AbstractC6232n.m31002d(mapUnmodifiableMap, "unmodifiableMap(...)");
        return mapUnmodifiableMap;
    }

    /* JADX INFO: renamed from: a */
    public final C5926h m11719a(C5926h c5926h) throws IOException {
        AbstractC6232n.m31003e(c5926h, "name");
        int size = c5926h.size();
        for (int i8 = 0; i8 < size; i8++) {
            byte bM29788n = c5926h.m29788n(i8);
            if (65 <= bM29788n && bM29788n < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + c5926h.m29785O());
            }
        }
        return c5926h;
    }

    /* JADX INFO: renamed from: b */
    public final Map m11720b() {
        return f10511c;
    }

    /* JADX INFO: renamed from: c */
    public final C2480d[] m11721c() {
        return f10510b;
    }

    /* JADX INFO: renamed from: T7.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final int f10512a;

        /* JADX INFO: renamed from: b */
        private int f10513b;

        /* JADX INFO: renamed from: c */
        private final List f10514c;

        /* JADX INFO: renamed from: d */
        private long f10515d;

        /* JADX INFO: renamed from: e */
        private final InterfaceC5924g f10516e;

        /* JADX INFO: renamed from: f */
        public C2480d[] f10517f;

        /* JADX INFO: renamed from: g */
        private int f10518g;

        /* JADX INFO: renamed from: h */
        public int f10519h;

        /* JADX INFO: renamed from: i */
        public int f10520i;

        public a(InterfaceC5921e0 interfaceC5921e0, int i8, int i9) {
            AbstractC6232n.m31003e(interfaceC5921e0, "source");
            this.f10512a = i8;
            this.f10513b = i9;
            this.f10514c = new ArrayList();
            this.f10516e = AbstractC5900N.m29563c(interfaceC5921e0);
            C2480d[] c2480dArr = new C2480d[8];
            this.f10517f = c2480dArr;
            this.f10518g = c2480dArr.length - 1;
        }

        /* JADX INFO: renamed from: a */
        private final void m11722a(C2480d c2480d) throws IOException {
            this.f10514c.add(c2480d);
            long size = this.f10515d + ((long) (c2480d.f10506a.size() + c2480d.f10507b.size()));
            this.f10515d = size;
            if (size > 262144) {
                throw new IOException("header byte count limit of 262144 exceeded");
            }
        }

        /* JADX INFO: renamed from: b */
        private final void m11723b() {
            int i8 = this.f10513b;
            int i9 = this.f10520i;
            if (i8 < i9) {
                if (i8 == 0) {
                    m11724c();
                } else {
                    m11726e(i9 - i8);
                }
            }
        }

        /* JADX INFO: renamed from: c */
        private final void m11724c() {
            AbstractC2364j.m10997t(this.f10517f, null, 0, 0, 6, null);
            this.f10518g = this.f10517f.length - 1;
            this.f10519h = 0;
            this.f10520i = 0;
        }

        /* JADX INFO: renamed from: d */
        private final int m11725d(int i8) {
            return this.f10518g + 1 + i8;
        }

        /* JADX INFO: renamed from: e */
        private final int m11726e(int i8) {
            int i9;
            int i10 = 0;
            if (i8 > 0) {
                int length = this.f10517f.length;
                while (true) {
                    length--;
                    i9 = this.f10518g;
                    if (length < i9 || i8 <= 0) {
                        break;
                    }
                    C2480d c2480d = this.f10517f[length];
                    AbstractC6232n.m31000b(c2480d);
                    int i11 = c2480d.f10508c;
                    i8 -= i11;
                    this.f10520i -= i11;
                    this.f10519h--;
                    i10++;
                }
                C2480d[] c2480dArr = this.f10517f;
                System.arraycopy(c2480dArr, i9 + 1, c2480dArr, i9 + 1 + i10, this.f10519h);
                this.f10518g += i10;
            }
            return i10;
        }

        /* JADX INFO: renamed from: g */
        private final C5926h m11727g(int i8) throws IOException {
            if (m11729i(i8)) {
                return C2481e.f10509a.m11721c()[i8].f10506a;
            }
            int iM11725d = m11725d(i8 - C2481e.f10509a.m11721c().length);
            if (iM11725d >= 0) {
                C2480d[] c2480dArr = this.f10517f;
                if (iM11725d < c2480dArr.length) {
                    C2480d c2480d = c2480dArr[iM11725d];
                    AbstractC6232n.m31000b(c2480d);
                    return c2480d.f10506a;
                }
            }
            throw new IOException("Header index too large " + (i8 + 1));
        }

        /* JADX INFO: renamed from: h */
        private final void m11728h(int i8, C2480d c2480d) throws IOException {
            m11722a(c2480d);
            int i9 = c2480d.f10508c;
            if (i8 != -1) {
                C2480d c2480d2 = this.f10517f[m11725d(i8)];
                AbstractC6232n.m31000b(c2480d2);
                i9 -= c2480d2.f10508c;
            }
            int i10 = this.f10513b;
            if (i9 > i10) {
                m11724c();
                return;
            }
            int iM11726e = m11726e((this.f10520i + i9) - i10);
            if (i8 == -1) {
                int i11 = this.f10519h + 1;
                C2480d[] c2480dArr = this.f10517f;
                if (i11 > c2480dArr.length) {
                    C2480d[] c2480dArr2 = new C2480d[c2480dArr.length * 2];
                    System.arraycopy(c2480dArr, 0, c2480dArr2, c2480dArr.length, c2480dArr.length);
                    this.f10518g = this.f10517f.length - 1;
                    this.f10517f = c2480dArr2;
                }
                int i12 = this.f10518g;
                this.f10518g = i12 - 1;
                this.f10517f[i12] = c2480d;
                this.f10519h++;
            } else {
                this.f10517f[i8 + m11725d(i8) + iM11726e] = c2480d;
            }
            this.f10520i += i9;
        }

        /* JADX INFO: renamed from: i */
        private final boolean m11729i(int i8) {
            return i8 >= 0 && i8 <= C2481e.f10509a.m11721c().length - 1;
        }

        /* JADX INFO: renamed from: j */
        private final int m11730j() {
            return AbstractC1489j.m6921b(this.f10516e.readByte(), 255);
        }

        /* JADX INFO: renamed from: m */
        private final void m11731m(int i8) throws IOException {
            if (m11729i(i8)) {
                m11722a(C2481e.f10509a.m11721c()[i8]);
                return;
            }
            int iM11725d = m11725d(i8 - C2481e.f10509a.m11721c().length);
            if (iM11725d >= 0) {
                C2480d[] c2480dArr = this.f10517f;
                if (iM11725d < c2480dArr.length) {
                    C2480d c2480d = c2480dArr[iM11725d];
                    AbstractC6232n.m31000b(c2480d);
                    m11722a(c2480d);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i8 + 1));
        }

        /* JADX INFO: renamed from: o */
        private final void m11732o(int i8) throws IOException {
            m11728h(-1, new C2480d(m11727g(i8), m11737k()));
        }

        /* JADX INFO: renamed from: p */
        private final void m11733p() throws IOException {
            m11728h(-1, new C2480d(C2481e.f10509a.m11719a(m11737k()), m11737k()));
        }

        /* JADX INFO: renamed from: q */
        private final void m11734q(int i8) throws IOException {
            m11722a(new C2480d(m11727g(i8), m11737k()));
        }

        /* JADX INFO: renamed from: r */
        private final void m11735r() throws IOException {
            m11722a(new C2480d(C2481e.f10509a.m11719a(m11737k()), m11737k()));
        }

        /* JADX INFO: renamed from: f */
        public final List m11736f() {
            List listK0 = AbstractC2370p.m11089k0(this.f10514c);
            this.f10514c.clear();
            this.f10515d = 0L;
            return listK0;
        }

        /* JADX INFO: renamed from: k */
        public final C5926h m11737k() throws IOException {
            int iM11730j = m11730j();
            boolean z8 = (iM11730j & 128) == 128;
            long jM11739n = m11739n(iM11730j, 127);
            if (this.f10515d + jM11739n > 262144) {
                throw new IOException("header byte count limit of 262144 exceeded");
            }
            if (!z8) {
                return this.f10516e.mo29656y(jM11739n);
            }
            C5920e c5920e = new C5920e();
            C2500x.f10667a.m11936b(this.f10516e, jM11739n, c5920e);
            return c5920e.m29723H0();
        }

        /* JADX INFO: renamed from: l */
        public final void m11738l() throws IOException {
            while (!this.f10516e.mo29638M()) {
                int iM6921b = AbstractC1489j.m6921b(this.f10516e.readByte(), 255);
                if (iM6921b == 128) {
                    throw new IOException("index == 0");
                }
                if ((iM6921b & 128) == 128) {
                    m11731m(m11739n(iM6921b, 127) - 1);
                } else if (iM6921b == 64) {
                    m11733p();
                } else if ((iM6921b & 64) == 64) {
                    m11732o(m11739n(iM6921b, 63) - 1);
                } else if ((iM6921b & 32) == 32) {
                    int iM11739n = m11739n(iM6921b, 31);
                    this.f10513b = iM11739n;
                    if (iM11739n < 0 || iM11739n > this.f10512a) {
                        throw new IOException("Invalid dynamic table size update " + this.f10513b);
                    }
                    m11723b();
                } else if (iM6921b == 16 || iM6921b == 0) {
                    m11735r();
                } else {
                    m11734q(m11739n(iM6921b, 15) - 1);
                }
            }
        }

        /* JADX INFO: renamed from: n */
        public final int m11739n(int i8, int i9) throws IOException {
            int i10 = i8 & i9;
            if (i10 < i9) {
                return i10;
            }
            long j8 = i9;
            int i11 = 0;
            int i12 = 0;
            while (i11 != 5) {
                int iM11730j = m11730j();
                i11++;
                long j9 = ((long) (iM11730j & 127)) << i12;
                if (j9 > 2147483647L - j8) {
                    throw new IOException("HPACK integer overflow");
                }
                j8 += j9;
                if ((iM11730j & 128) == 0) {
                    return (int) j8;
                }
                i12 += 7;
            }
            throw new IOException("HPACK integer overflow");
        }

        public /* synthetic */ a(InterfaceC5921e0 interfaceC5921e0, int i8, int i9, int i10, AbstractC6226h abstractC6226h) {
            this(interfaceC5921e0, i8, (i10 & 4) != 0 ? i8 : i9);
        }
    }

    /* JADX INFO: renamed from: T7.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public int f10521a;

        /* JADX INFO: renamed from: b */
        private final boolean f10522b;

        /* JADX INFO: renamed from: c */
        private final C5920e f10523c;

        /* JADX INFO: renamed from: d */
        private int f10524d;

        /* JADX INFO: renamed from: e */
        private boolean f10525e;

        /* JADX INFO: renamed from: f */
        public int f10526f;

        /* JADX INFO: renamed from: g */
        public C2480d[] f10527g;

        /* JADX INFO: renamed from: h */
        private int f10528h;

        /* JADX INFO: renamed from: i */
        public int f10529i;

        /* JADX INFO: renamed from: j */
        public int f10530j;

        public b(int i8, boolean z8, C5920e c5920e) {
            AbstractC6232n.m31003e(c5920e, "out");
            this.f10521a = i8;
            this.f10522b = z8;
            this.f10523c = c5920e;
            this.f10524d = Integer.MAX_VALUE;
            this.f10526f = i8;
            C2480d[] c2480dArr = new C2480d[8];
            this.f10527g = c2480dArr;
            this.f10528h = c2480dArr.length - 1;
        }

        /* JADX INFO: renamed from: a */
        private final void m11740a() {
            int i8 = this.f10526f;
            int i9 = this.f10530j;
            if (i8 < i9) {
                if (i8 == 0) {
                    m11741b();
                } else {
                    m11742c(i9 - i8);
                }
            }
        }

        /* JADX INFO: renamed from: b */
        private final void m11741b() {
            AbstractC2364j.m10997t(this.f10527g, null, 0, 0, 6, null);
            this.f10528h = this.f10527g.length - 1;
            this.f10529i = 0;
            this.f10530j = 0;
        }

        /* JADX INFO: renamed from: c */
        private final int m11742c(int i8) {
            int i9;
            int i10 = 0;
            if (i8 > 0) {
                int length = this.f10527g.length;
                while (true) {
                    length--;
                    i9 = this.f10528h;
                    if (length < i9 || i8 <= 0) {
                        break;
                    }
                    C2480d c2480d = this.f10527g[length];
                    AbstractC6232n.m31000b(c2480d);
                    i8 -= c2480d.f10508c;
                    int i11 = this.f10530j;
                    C2480d c2480d2 = this.f10527g[length];
                    AbstractC6232n.m31000b(c2480d2);
                    this.f10530j = i11 - c2480d2.f10508c;
                    this.f10529i--;
                    i10++;
                }
                C2480d[] c2480dArr = this.f10527g;
                System.arraycopy(c2480dArr, i9 + 1, c2480dArr, i9 + 1 + i10, this.f10529i);
                C2480d[] c2480dArr2 = this.f10527g;
                int i12 = this.f10528h;
                Arrays.fill(c2480dArr2, i12 + 1, i12 + 1 + i10, (Object) null);
                this.f10528h += i10;
            }
            return i10;
        }

        /* JADX INFO: renamed from: d */
        private final void m11743d(C2480d c2480d) {
            int i8 = c2480d.f10508c;
            int i9 = this.f10526f;
            if (i8 > i9) {
                m11741b();
                return;
            }
            m11742c((this.f10530j + i8) - i9);
            int i10 = this.f10529i + 1;
            C2480d[] c2480dArr = this.f10527g;
            if (i10 > c2480dArr.length) {
                C2480d[] c2480dArr2 = new C2480d[c2480dArr.length * 2];
                System.arraycopy(c2480dArr, 0, c2480dArr2, c2480dArr.length, c2480dArr.length);
                this.f10528h = this.f10527g.length - 1;
                this.f10527g = c2480dArr2;
            }
            int i11 = this.f10528h;
            this.f10528h = i11 - 1;
            this.f10527g[i11] = c2480d;
            this.f10529i++;
            this.f10530j += i8;
        }

        /* JADX INFO: renamed from: e */
        public final void m11744e(int i8) {
            this.f10521a = i8;
            int iMin = Math.min(i8, 16384);
            int i9 = this.f10526f;
            if (i9 == iMin) {
                return;
            }
            if (iMin < i9) {
                this.f10524d = Math.min(this.f10524d, iMin);
            }
            this.f10525e = true;
            this.f10526f = iMin;
            m11740a();
        }

        /* JADX INFO: renamed from: f */
        public final void m11745f(C5926h c5926h) {
            AbstractC6232n.m31003e(c5926h, "data");
            if (this.f10522b) {
                C2500x c2500x = C2500x.f10667a;
                if (c2500x.m11938d(c5926h) < c5926h.size()) {
                    C5920e c5920e = new C5920e();
                    c2500x.m11937c(c5926h, c5920e);
                    C5926h c5926hM29723H0 = c5920e.m29723H0();
                    m11747h(c5926hM29723H0.size(), 127, 128);
                    this.f10523c.mo29623N(c5926hM29723H0);
                    return;
                }
            }
            m11747h(c5926h.size(), 127, 0);
            this.f10523c.mo29623N(c5926h);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0077  */
        /* JADX INFO: renamed from: g */
        public final void m11746g(List list) {
            int length;
            int length2;
            AbstractC6232n.m31003e(list, "headerBlock");
            if (this.f10525e) {
                int i8 = this.f10524d;
                if (i8 < this.f10526f) {
                    m11747h(i8, 31, 32);
                }
                this.f10525e = false;
                this.f10524d = Integer.MAX_VALUE;
                m11747h(this.f10526f, 31, 32);
            }
            int size = list.size();
            for (int i9 = 0; i9 < size; i9++) {
                C2480d c2480d = (C2480d) list.get(i9);
                C5926h c5926hMo29682M = c2480d.f10506a.mo29682M();
                C5926h c5926h = c2480d.f10507b;
                C2481e c2481e = C2481e.f10509a;
                Integer num = (Integer) c2481e.m11720b().get(c5926hMo29682M);
                if (num != null) {
                    int iIntValue = num.intValue();
                    length2 = iIntValue + 1;
                    if (2 > length2 || length2 >= 8) {
                        length = length2;
                        length2 = -1;
                    } else if (AbstractC6232n.m30999a(c2481e.m11721c()[iIntValue].f10507b, c5926h)) {
                        length = length2;
                    } else if (AbstractC6232n.m30999a(c2481e.m11721c()[length2].f10507b, c5926h)) {
                        length = length2;
                        length2 = iIntValue + 2;
                    } else {
                        length = length2;
                        length2 = -1;
                    }
                } else {
                    length = -1;
                    length2 = -1;
                }
                if (length2 == -1) {
                    int length3 = this.f10527g.length;
                    for (int i10 = this.f10528h + 1; i10 < length3; i10++) {
                        C2480d c2480d2 = this.f10527g[i10];
                        AbstractC6232n.m31000b(c2480d2);
                        if (AbstractC6232n.m30999a(c2480d2.f10506a, c5926hMo29682M)) {
                            C2480d c2480d3 = this.f10527g[i10];
                            AbstractC6232n.m31000b(c2480d3);
                            if (AbstractC6232n.m30999a(c2480d3.f10507b, c5926h)) {
                                length2 = C2481e.f10509a.m11721c().length + (i10 - this.f10528h);
                                break;
                            } else if (length == -1) {
                                length = (i10 - this.f10528h) + C2481e.f10509a.m11721c().length;
                            }
                        }
                    }
                }
                if (length2 != -1) {
                    m11747h(length2, 127, 128);
                } else if (length == -1) {
                    this.f10523c.writeByte(64);
                    m11745f(c5926hMo29682M);
                    m11745f(c5926h);
                    m11743d(c2480d);
                } else if (!c5926hMo29682M.m29784I(C2480d.f10500e) || AbstractC6232n.m30999a(C2480d.f10505j, c5926hMo29682M)) {
                    m11747h(length, 63, 64);
                    m11745f(c5926h);
                    m11743d(c2480d);
                } else {
                    m11747h(length, 15, 0);
                    m11745f(c5926h);
                }
            }
        }

        /* JADX INFO: renamed from: h */
        public final void m11747h(int i8, int i9, int i10) {
            if (i8 < i9) {
                this.f10523c.writeByte(i8 | i10);
                return;
            }
            this.f10523c.writeByte(i10 | i9);
            int i11 = i8 - i9;
            while (i11 >= 128) {
                this.f10523c.writeByte(128 | (i11 & 127));
                i11 >>>= 7;
            }
            this.f10523c.writeByte(i11);
        }

        public /* synthetic */ b(int i8, boolean z8, C5920e c5920e, int i9, AbstractC6226h abstractC6226h) {
            this((i9 & 1) != 0 ? 4096 : i8, (i9 & 2) != 0 ? true : z8, c5920e);
        }
    }
}
