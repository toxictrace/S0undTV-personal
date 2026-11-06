package p116M7;

import java.util.Date;
import java.util.concurrent.TimeUnit;
import p089J7.C1334F;
import p089J7.C1336H;
import p089J7.C1346d;
import p089J7.C1368z;
import p098K7.AbstractC1489j;
import p161R7.AbstractC2297c;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: M7.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1667d {

    /* JADX INFO: renamed from: c */
    public static final a f7279c = new a(null);

    /* JADX INFO: renamed from: a */
    private final C1334F f7280a;

    /* JADX INFO: renamed from: b */
    private final C1336H f7281b;

    /* JADX INFO: renamed from: M7.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:24:0x003b  */
        /* JADX INFO: renamed from: a */
        public final boolean m7873a(C1336H c1336h, C1334F c1334f) {
            AbstractC6232n.m31003e(c1336h, "response");
            AbstractC6232n.m31003e(c1334f, "request");
            int iM5925n = c1336h.m5925n();
            if (iM5925n != 200 && iM5925n != 410 && iM5925n != 414 && iM5925n != 501 && iM5925n != 203 && iM5925n != 204) {
                if (iM5925n == 307) {
                    if (C1336H.m5908V(c1336h, "Expires", null, 2, null) == null && c1336h.m5919c().m6021e() == -1 && !c1336h.m5919c().m6020d() && !c1336h.m5919c().m6019c()) {
                        return false;
                    }
                } else if (iM5925n != 308 && iM5925n != 404 && iM5925n != 405) {
                    switch (iM5925n) {
                        case 300:
                        case 301:
                            break;
                        case 302:
                            if (C1336H.m5908V(c1336h, "Expires", null, 2, null) == null) {
                                return false;
                            }
                            break;
                        default:
                            return false;
                    }
                }
            }
            return (c1336h.m5919c().m6026j() || c1334f.m5866b().m6026j()) ? false : true;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: M7.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final long f7282a;

        /* JADX INFO: renamed from: b */
        private final C1334F f7283b;

        /* JADX INFO: renamed from: c */
        private final C1336H f7284c;

        /* JADX INFO: renamed from: d */
        private Date f7285d;

        /* JADX INFO: renamed from: e */
        private String f7286e;

        /* JADX INFO: renamed from: f */
        private Date f7287f;

        /* JADX INFO: renamed from: g */
        private String f7288g;

        /* JADX INFO: renamed from: h */
        private Date f7289h;

        /* JADX INFO: renamed from: i */
        private long f7290i;

        /* JADX INFO: renamed from: j */
        private long f7291j;

        /* JADX INFO: renamed from: k */
        private String f7292k;

        /* JADX INFO: renamed from: l */
        private int f7293l;

        public b(long j8, C1334F c1334f, C1336H c1336h) {
            AbstractC6232n.m31003e(c1334f, "request");
            this.f7282a = j8;
            this.f7283b = c1334f;
            this.f7284c = c1336h;
            this.f7293l = -1;
            if (c1336h != null) {
                this.f7290i = c1336h.m5910A0();
                this.f7291j = c1336h.m5926n0();
                C1368z c1368zM5915X = c1336h.m5915X();
                int size = c1368zM5915X.size();
                for (int i8 = 0; i8 < size; i8++) {
                    String strM6178e = c1368zM5915X.m6178e(i8);
                    String strM6181m = c1368zM5915X.m6181m(i8);
                    if (AbstractC6817n.m32622C(strM6178e, "Date", true)) {
                        this.f7285d = AbstractC2297c.m10712a(strM6181m);
                        this.f7286e = strM6181m;
                    } else if (AbstractC6817n.m32622C(strM6178e, "Expires", true)) {
                        this.f7289h = AbstractC2297c.m10712a(strM6181m);
                    } else if (AbstractC6817n.m32622C(strM6178e, "Last-Modified", true)) {
                        this.f7287f = AbstractC2297c.m10712a(strM6181m);
                        this.f7288g = strM6181m;
                    } else if (AbstractC6817n.m32622C(strM6178e, "ETag", true)) {
                        this.f7292k = strM6181m;
                    } else if (AbstractC6817n.m32622C(strM6178e, "Age", true)) {
                        this.f7293l = AbstractC1489j.m6915D(strM6181m, -1);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: a */
        private final long m7874a() {
            Date date = this.f7285d;
            long jMax = date != null ? Math.max(0L, this.f7291j - date.getTime()) : 0L;
            int i8 = this.f7293l;
            if (i8 != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i8));
            }
            return jMax + Math.max(0L, this.f7291j - this.f7290i) + Math.max(0L, this.f7282a - this.f7291j);
        }

        /* JADX INFO: renamed from: c */
        private final C1667d m7875c() {
            String str;
            if (this.f7284c == null) {
                return new C1667d(this.f7283b, null);
            }
            if (this.f7283b.m5872h() && this.f7284c.m5928v() == null) {
                return new C1667d(this.f7283b, null);
            }
            if (!C1667d.f7279c.m7873a(this.f7284c, this.f7283b)) {
                return new C1667d(this.f7283b, null);
            }
            C1346d c1346dM5866b = this.f7283b.m5866b();
            if (c1346dM5866b.m6025i() || m7877e(this.f7283b)) {
                return new C1667d(this.f7283b, null);
            }
            C1346d c1346dM5919c = this.f7284c.m5919c();
            long jM7874a = m7874a();
            long jM7876d = m7876d();
            if (c1346dM5866b.m6021e() != -1) {
                jM7876d = Math.min(jM7876d, TimeUnit.SECONDS.toMillis(c1346dM5866b.m6021e()));
            }
            long millis = 0;
            long millis2 = c1346dM5866b.m6023g() != -1 ? TimeUnit.SECONDS.toMillis(c1346dM5866b.m6023g()) : 0L;
            if (!c1346dM5919c.m6024h() && c1346dM5866b.m6022f() != -1) {
                millis = TimeUnit.SECONDS.toMillis(c1346dM5866b.m6022f());
            }
            if (!c1346dM5919c.m6025i()) {
                long j8 = millis2 + jM7874a;
                if (j8 < millis + jM7876d) {
                    C1336H.a aVarM5920c0 = this.f7284c.m5920c0();
                    if (j8 >= jM7876d) {
                        aVarM5920c0.m5931a("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (jM7874a > 86400000 && m7878f()) {
                        aVarM5920c0.m5931a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new C1667d(null, aVarM5920c0.m5933c());
                }
            }
            String str2 = this.f7292k;
            if (str2 != null) {
                str = "If-None-Match";
            } else {
                if (this.f7287f != null) {
                    str2 = this.f7288g;
                } else {
                    if (this.f7285d == null) {
                        return new C1667d(this.f7283b, null);
                    }
                    str2 = this.f7286e;
                }
                str = "If-Modified-Since";
            }
            C1368z.a aVarM6179f = this.f7283b.m5870f().m6179f();
            AbstractC6232n.m31000b(str2);
            aVarM6179f.m6185c(str, str2);
            return new C1667d(this.f7283b.m5874j().m5889n(aVarM6179f.m6186d()).m5878b(), this.f7284c);
        }

        /* JADX INFO: renamed from: d */
        private final long m7876d() {
            C1336H c1336h = this.f7284c;
            AbstractC6232n.m31000b(c1336h);
            C1346d c1346dM5919c = c1336h.m5919c();
            if (c1346dM5919c.m6021e() != -1) {
                return TimeUnit.SECONDS.toMillis(c1346dM5919c.m6021e());
            }
            Date date = this.f7289h;
            if (date != null) {
                Date date2 = this.f7285d;
                long time = date.getTime() - (date2 != null ? date2.getTime() : this.f7291j);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f7287f != null && this.f7284c.m5929y0().m5875k().m5720m() == null) {
                Date date3 = this.f7285d;
                long time2 = date3 != null ? date3.getTime() : this.f7290i;
                Date date4 = this.f7287f;
                AbstractC6232n.m31000b(date4);
                long time3 = time2 - date4.getTime();
                if (time3 > 0) {
                    return time3 / ((long) 10);
                }
            }
            return 0L;
        }

        /* JADX INFO: renamed from: e */
        private final boolean m7877e(C1334F c1334f) {
            return (c1334f.m5869e("If-Modified-Since") == null && c1334f.m5869e("If-None-Match") == null) ? false : true;
        }

        /* JADX INFO: renamed from: f */
        private final boolean m7878f() {
            C1336H c1336h = this.f7284c;
            AbstractC6232n.m31000b(c1336h);
            return c1336h.m5919c().m6021e() == -1 && this.f7289h == null;
        }

        /* JADX INFO: renamed from: b */
        public final C1667d m7879b() {
            C1667d c1667dM7875c = m7875c();
            return (c1667dM7875c.m7872b() == null || !this.f7283b.m5866b().m6028l()) ? c1667dM7875c : new C1667d(null, null);
        }
    }

    public C1667d(C1334F c1334f, C1336H c1336h) {
        this.f7280a = c1334f;
        this.f7281b = c1336h;
    }

    /* JADX INFO: renamed from: a */
    public final C1336H m7871a() {
        return this.f7281b;
    }

    /* JADX INFO: renamed from: b */
    public final C1334F m7872b() {
        return this.f7280a;
    }
}
