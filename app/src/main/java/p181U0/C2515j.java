package p181U0;

import android.content.Context;
import android.os.Handler;
import java.util.HashMap;
import java.util.Map;
import p010B0.AbstractC0135a;
import p010B0.AbstractC0144e0;
import p010B0.C0177z;
import p010B0.InterfaceC0149h;
import p028D0.C0291k;
import p028D0.InterfaceC0279A;
import p028D0.InterfaceC0287g;
import p086J4.AbstractC1315o;
import p086J4.AbstractC1320t;
import p095K4.AbstractC1451w;
import p095K4.AbstractC1453y;

/* JADX INFO: renamed from: U0.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2515j implements InterfaceC2509d, InterfaceC0279A {

    /* JADX INFO: renamed from: s */
    public static final AbstractC1451w f10704s = AbstractC1451w.m6719F(4300000L, 3200000L, 2400000L, 1700000L, 860000L);

    /* JADX INFO: renamed from: t */
    public static final AbstractC1451w f10705t = AbstractC1451w.m6719F(1500000L, 980000L, 750000L, 520000L, 290000L);

    /* JADX INFO: renamed from: u */
    public static final AbstractC1451w f10706u = AbstractC1451w.m6719F(2000000L, 1300000L, 1000000L, 860000L, 610000L);

    /* JADX INFO: renamed from: v */
    public static final AbstractC1451w f10707v = AbstractC1451w.m6719F(2500000L, 1700000L, 1200000L, 970000L, 680000L);

    /* JADX INFO: renamed from: w */
    public static final AbstractC1451w f10708w = AbstractC1451w.m6719F(4700000L, 2800000L, 2100000L, 1700000L, 980000L);

    /* JADX INFO: renamed from: x */
    public static final AbstractC1451w f10709x = AbstractC1451w.m6719F(2700000L, 2000000L, 1600000L, 1300000L, 1000000L);

    /* JADX INFO: renamed from: y */
    private static C2515j f10710y;

    /* JADX INFO: renamed from: b */
    private final Context f10711b;

    /* JADX INFO: renamed from: c */
    private final AbstractC1453y f10712c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC2509d.b.a f10713d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC0149h f10714e;

    /* JADX INFO: renamed from: f */
    private final boolean f10715f;

    /* JADX INFO: renamed from: g */
    private final C2525t f10716g;

    /* JADX INFO: renamed from: h */
    private int f10717h;

    /* JADX INFO: renamed from: i */
    private long f10718i;

    /* JADX INFO: renamed from: j */
    private long f10719j;

    /* JADX INFO: renamed from: k */
    private long f10720k;

    /* JADX INFO: renamed from: l */
    private long f10721l;

    /* JADX INFO: renamed from: m */
    private long f10722m;

    /* JADX INFO: renamed from: n */
    private long f10723n;

    /* JADX INFO: renamed from: o */
    private int f10724o;

    /* JADX INFO: renamed from: p */
    private boolean f10725p;

    /* JADX INFO: renamed from: q */
    private int f10726q;

    /* JADX INFO: renamed from: r */
    private String f10727r;

    /* JADX INFO: renamed from: U0.j$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final Context f10728a;

        /* JADX INFO: renamed from: b */
        private final Map f10729b;

        /* JADX INFO: renamed from: c */
        private int f10730c;

        /* JADX INFO: renamed from: d */
        private InterfaceC0149h f10731d;

        /* JADX INFO: renamed from: e */
        private boolean f10732e;

        public b(Context context) {
            this.f10728a = context == null ? null : context.getApplicationContext();
            this.f10730c = 2000;
            this.f10731d = InterfaceC0149h.f495a;
            this.f10732e = true;
            HashMap map = new HashMap(8);
            this.f10729b = map;
            map.put(0, 1000000L);
            map.put(2, -9223372036854775807L);
            map.put(3, -9223372036854775807L);
            map.put(4, -9223372036854775807L);
            map.put(5, -9223372036854775807L);
            map.put(10, -9223372036854775807L);
            map.put(9, -9223372036854775807L);
            map.put(7, -9223372036854775807L);
        }

        /* JADX INFO: renamed from: a */
        public C2515j m11993a() {
            return new C2515j(this.f10728a, this.f10729b, this.f10730c, this.f10731d, this.f10732e, null);
        }
    }

    /* JADX INFO: renamed from: U0.j$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface c {
    }

    /* JADX INFO: renamed from: k */
    private static int m11986k(String str) {
        str.getClass();
        switch (str) {
            case "AD":
            case "AI":
            case "BB":
            case "BQ":
            case "CW":
            case "DM":
            case "KN":
            case "KY":
            case "SX":
            case "VC":
                return 73745;
            case "AE":
                return 50849;
            case "AF":
            case "SZ":
                return 76004;
            case "AG":
            case "CI":
                return 76002;
            case "AL":
                return 74825;
            case "AM":
            case "PA":
                return 75418;
            case "AO":
                return 75555;
            case "AQ":
            case "ER":
            case "NU":
            case "SC":
            case "SH":
                return 74900;
            case "AR":
                return 70802;
            case "AS":
                return 75474;
            case "AT":
            case "EE":
            case "HU":
            case "IS":
            case "LV":
            case "MT":
            case "SE":
                return 65536;
            case "AU":
                return 12888;
            case "AW":
                return 75986;
            case "AX":
            case "CX":
            case "LI":
            case "MS":
            case "PM":
            case "SM":
            case "VA":
                return 74896;
            case "AZ":
            case "DJ":
            case "LY":
            case "SL":
                return 75476;
            case "BA":
            case "JO":
            case "TR":
                return 74313;
            case "BD":
                return 83146;
            case "BE":
                return 69696;
            case "BF":
            case "SD":
            case "SY":
            case "TD":
                return 76060;
            case "BG":
            case "PT":
            case "SI":
                return 69632;
            case "BH":
                return 83545;
            case "BI":
            case "GQ":
            case "HT":
            case "NE":
            case "VE":
            case "YE":
                return 76068;
            case "BJ":
                return 75428;
            case "BL":
            case "MP":
            case "PY":
                return 74897;
            case "BM":
                return 73744;
            case "BN":
                return 73747;
            case "BO":
                return 76049;
            case "BR":
                return 139849;
            case "BS":
                return 74323;
            case "BT":
                return 78987;
            case "BW":
                return 73811;
            case "BY":
                return 75473;
            case "BZ":
            case "CK":
                return 74386;
            case "CA":
            case "UA":
                return 111696;
            case "CD":
            case "ML":
                return 74907;
            case "CF":
                return 75028;
            case "CG":
            case "EG":
            case "MG":
                return 75491;
            case "CH":
                return 65544;
            case "CL":
            case "TH":
                return 74888;
            case "CM":
            case "MR":
                return 75996;
            case "CN":
                return 45634;
            case "CO":
                return 74970;
            case "CR":
            case "NI":
                return 76066;
            case "CU":
            case "KI":
            case "NR":
            case "TL":
                return 76052;
            case "CV":
                return 74266;
            case "CY":
                return 65601;
            case "CZ":
                return 69760;
            case "DE":
                return 42248;
            case "DK":
                return 65664;
            case "DO":
            case "LR":
                return 76067;
            case "DZ":
            case "TJ":
                return 76059;
            case "EC":
                return 74393;
            case "ES":
                return 4096;
            case "ET":
                return 84252;
            case "FI":
                return 66048;
            case "FJ":
                return 75411;
            case "FK":
            case "NF":
            case "SJ":
                return 74899;
            case "FM":
                return 74004;
            case "FO":
                return 73872;
            case "FR":
                return 66121;
            case "GA":
                return 73763;
            case "GB":
                return 74953;
            case "GD":
                return 73746;
            case "GE":
                return 74761;
            case "GF":
                return 75475;
            case "GG":
                return 74320;
            case "GH":
                return 74971;
            case "GI":
            case "IM":
            case "JE":
                return 74256;
            case "GL":
            case "MC":
                return 73873;
            case "GM":
            case "SS":
                return 75932;
            case "GN":
                return 75043;
            case "GP":
                return 75338;
            case "GR":
                return 69633;
            case "GT":
                return 74378;
            case "GU":
                return 79634;
            case "GW":
                return 74852;
            case "GY":
                return 75339;
            case "HK":
                return 4616;
            case "HR":
            case "KW":
                return 65537;
            case "ID":
                return 141003;
            case "IE":
                return 70217;
            case "IL":
                return 83601;
            case "IN":
                return 107721;
            case "IO":
                return 73875;
            case "IQ":
                return 74963;
            case "IR":
                return 116436;
            case "IT":
                return 70728;
            case "JM":
                return 74466;
            case "JP":
                return 83608;
            case "KE":
                return 70227;
            case "KG":
                return 74826;
            case "KH":
                return 75009;
            case "KM":
            case "VU":
                return 74972;
            case "KR":
                return 149648;
            case "KZ":
                return 78986;
            case "LA":
                return 75345;
            case "LB":
                return 74827;
            case "LC":
                return 74322;
            case "LK":
            case "MM":
                return 83667;
            case "LS":
            case "PG":
                return 75484;
            case "LT":
                return 66056;
            case "LU":
                return 103620;
            case "MA":
                return 74331;
            case "MD":
                return 73729;
            case "ME":
                return 78338;
            case "MF":
                return 75409;
            case "MH":
            case "TM":
            case "TV":
            case "WF":
                return 75924;
            case "MK":
                return 78337;
            case "MN":
                return 74882;
            case "MO":
                return 47376;
            case "MQ":
                return 75402;
            case "MU":
                return 74763;
            case "MV":
                return 83539;
            case "MW":
                return 74387;
            case "MX":
                return 80162;
            case "MY":
                return 4865;
            case "MZ":
            case "WS":
                return 74891;
            case "NA":
                return 74979;
            case "NC":
            case "YT":
                return 75994;
            case "NG":
                return 74403;
            case "NL":
                return 132874;
            case "NO":
                return 65728;
            case "NP":
                return 75538;
            case "NZ":
                return 83008;
            case "OM":
                return 83034;
            case "PE":
                return 80145;
            case "PF":
                return 74450;
            case "PH":
                return 42634;
            case "PK":
                return 75483;
            case "PL":
                return 148609;
            case "PR":
                return 8834;
            case "PS":
                return 75363;
            case "PW":
                return 74514;
            case "QA":
                return 84257;
            case "RE":
                return 71320;
            case "RO":
                return 78400;
            case "RS":
                return 74241;
            case "RU":
                return 111105;
            case "RW":
                return 73883;
            case "SA":
                return 9291;
            case "SB":
            case "ZW":
                return 75540;
            case "SG":
                return 38618;
            case "SK":
                return 74312;
            case "SN":
                return 74980;
            case "SO":
                return 84178;
            case "SR":
                return 74530;
            case "ST":
                return 74834;
            case "SV":
                return 74394;
            case "TC":
                return 74835;
            case "TG":
                return 73827;
            case "TN":
                return 74315;
            case "TO":
                return 75539;
            case "TT":
                return 73826;
            case "TW":
                return 0;
            case "TZ":
                return 78499;
            case "UG":
                return 83611;
            case "US":
                return 45842;
            case "UY":
                return 70730;
            case "UZ":
                return 80081;
            case "VG":
                return 139858;
            case "VI":
                return 74832;
            case "VN":
                return 74816;
            case "XK":
                return 74321;
            case "ZA":
                return 70306;
            case "ZM":
                return 75556;
            default:
                return 74898;
        }
    }

    /* JADX INFO: renamed from: l */
    private long m11987l(int i8) {
        Long lValueOf = (Long) this.f10712c.get(Integer.valueOf(i8));
        if (lValueOf == null) {
            lValueOf = (Long) this.f10712c.get(0);
        } else if (lValueOf.longValue() == -9223372036854775807L) {
            lValueOf = Long.valueOf(m11988m(this.f10727r, i8));
        }
        if (lValueOf == null) {
            lValueOf = 1000000L;
        }
        return lValueOf.longValue();
    }

    /* JADX INFO: renamed from: m */
    private static long m11988m(String str, int i8) {
        int iM11986k = m11986k(AbstractC1320t.m5697d(str));
        if (i8 != 2) {
            if (i8 == 3) {
                return ((Long) f10705t.get((iM11986k >> 3) & 7)).longValue();
            }
            if (i8 == 4) {
                return ((Long) f10706u.get((iM11986k >> 6) & 7)).longValue();
            }
            if (i8 == 5) {
                return ((Long) f10707v.get((iM11986k >> 9) & 7)).longValue();
            }
            if (i8 != 7) {
                if (i8 == 9) {
                    return ((Long) f10709x.get((iM11986k >> 15) & 7)).longValue();
                }
                if (i8 != 10) {
                    return 1000000L;
                }
                return ((Long) f10708w.get((iM11986k >> 12) & 7)).longValue();
            }
        }
        return ((Long) f10704s.get(iM11986k & 7)).longValue();
    }

    /* JADX INFO: renamed from: n */
    public static synchronized C2515j m11989n(Context context) {
        try {
            if (f10710y == null) {
                f10710y = new b(context).m11993a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f10710y;
    }

    /* JADX INFO: renamed from: o */
    private static boolean m11990o(C0291k c0291k, boolean z8) {
        return z8 && !c0291k.m1237d(8);
    }

    /* JADX INFO: renamed from: p */
    private void m11991p(int i8, long j8, long j9) {
        if (i8 == 0 && j8 == 0 && j9 == this.f10723n) {
            return;
        }
        this.f10723n = j9;
        this.f10713d.m11973c(i8, j8, j9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public synchronized void m11992q(int i8) throws Throwable {
        Throwable th;
        try {
            try {
                int i9 = this.f10724o;
                if (i9 != 0) {
                    try {
                        if (!this.f10715f) {
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                if (this.f10725p) {
                    i8 = this.f10726q;
                }
                if (i9 != i8 || this.f10727r == null) {
                    this.f10724o = i8;
                    if (i8 == 1 || i8 == 0 || i8 == 8) {
                        return;
                    }
                    if (this.f10727r == null) {
                        this.f10727r = AbstractC0144e0.m364W(this.f10711b);
                    }
                    this.f10722m = m11987l(i8);
                    long jMo245c = this.f10714e.mo245c();
                    m11991p(this.f10717h > 0 ? (int) (jMo245c - this.f10718i) : 0, this.f10719j, this.f10722m);
                    this.f10718i = jMo245c;
                    this.f10719j = 0L;
                    this.f10721l = 0L;
                    this.f10720k = 0L;
                    this.f10716g.m12044g();
                    return;
                }
                return;
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
        }
        throw th;
    }

    @Override // p181U0.InterfaceC2509d
    /* JADX INFO: renamed from: a */
    public void mo11966a(Handler handler, InterfaceC2509d.b bVar) {
        AbstractC1315o.m5662p(handler);
        AbstractC1315o.m5662p(bVar);
        this.f10713d.m11972b(handler, bVar);
    }

    @Override // p028D0.InterfaceC0279A
    /* JADX INFO: renamed from: b */
    public synchronized void mo1216b(InterfaceC0287g interfaceC0287g, C0291k c0291k, boolean z8, int i8) {
        if (m11990o(c0291k, z8)) {
            this.f10719j += (long) i8;
        }
    }

    @Override // p181U0.InterfaceC2509d
    /* JADX INFO: renamed from: c */
    public /* synthetic */ long mo11967c() {
        return AbstractC2508c.m11965a(this);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0055 A[Catch: all -> 0x0072, TRY_ENTER, TryCatch #1 {all -> 0x0072, blocks: (B:3:0x0001, B:7:0x0009, B:11:0x0011, B:13:0x002e, B:23:0x0060, B:22:0x0055), top: B:38:0x0001 }] */
    @Override // p028D0.InterfaceC0279A
    /* JADX INFO: renamed from: d */
    public synchronized void mo1217d(InterfaceC0287g interfaceC0287g, C0291k c0291k, boolean z8) throws Throwable {
        Throwable th;
        C2515j c2515j;
        try {
            try {
                if (m11990o(c0291k, z8)) {
                    AbstractC1315o.m5667u(this.f10717h > 0);
                    long jMo245c = this.f10714e.mo245c();
                    int i8 = (int) (jMo245c - this.f10718i);
                    this.f10720k += (long) i8;
                    long j8 = this.f10721l;
                    long j9 = this.f10719j;
                    this.f10721l = j8 + j9;
                    if (i8 > 0) {
                        this.f10716g.m12042c((int) Math.sqrt(j9), (j9 * 8000.0f) / i8);
                        if (this.f10720k < 2000) {
                            try {
                                if (this.f10721l >= 524288) {
                                    this.f10722m = (long) this.f10716g.m12043f(0.5f);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } else {
                            this.f10722m = (long) this.f10716g.m12043f(0.5f);
                        }
                        c2515j = this;
                        c2515j.m11991p(i8, this.f10719j, this.f10722m);
                        c2515j.f10718i = jMo245c;
                        c2515j.f10719j = 0L;
                    } else {
                        c2515j = this;
                    }
                    c2515j.f10717h--;
                    return;
                }
                return;
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        throw th;
    }

    @Override // p028D0.InterfaceC0279A
    /* JADX INFO: renamed from: g */
    public synchronized void mo1219g(InterfaceC0287g interfaceC0287g, C0291k c0291k, boolean z8) {
        try {
            if (m11990o(c0291k, z8)) {
                if (this.f10717h == 0) {
                    this.f10718i = this.f10714e.mo245c();
                }
                this.f10717h++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p181U0.InterfaceC2509d
    /* JADX INFO: renamed from: h */
    public synchronized long mo11969h() {
        return this.f10722m;
    }

    @Override // p181U0.InterfaceC2509d
    /* JADX INFO: renamed from: i */
    public void mo11970i(InterfaceC2509d.b bVar) {
        this.f10713d.m11974d(bVar);
    }

    private C2515j(Context context, Map map, int i8, InterfaceC0149h interfaceC0149h, boolean z8, c cVar) {
        this.f10711b = context == null ? null : context.getApplicationContext();
        this.f10712c = AbstractC1453y.m6749c(map);
        this.f10713d = new InterfaceC2509d.b.a();
        this.f10716g = new C2525t(i8);
        this.f10714e = interfaceC0149h;
        this.f10715f = z8;
        if (context == null) {
            this.f10724o = 0;
            this.f10722m = 1000000L;
            return;
        }
        C0177z c0177zM638e = C0177z.m638e(context);
        int iM645g = c0177zM638e.m645g();
        this.f10724o = iM645g;
        this.f10722m = m11987l(iM645g);
        c0177zM638e.m646k(new C0177z.c() { // from class: U0.i
            @Override // p010B0.C0177z.c
            /* JADX INFO: renamed from: a */
            public final void mo648a(int i9) throws Throwable {
                this.f10703a.m11992q(i9);
            }
        }, AbstractC0135a.m305a());
    }

    @Override // p181U0.InterfaceC2509d
    /* JADX INFO: renamed from: e */
    public InterfaceC0279A mo11968e() {
        return this;
    }

    @Override // p028D0.InterfaceC0279A
    /* JADX INFO: renamed from: f */
    public void mo1218f(InterfaceC0287g interfaceC0287g, C0291k c0291k, boolean z8) {
    }
}
