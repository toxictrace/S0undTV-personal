package p034D6;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import com.s0und.s0undtv.AbstractC5844p;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.Minutes;
import org.joda.time.Period;
import org.joda.time.PeriodType;
import org.joda.time.Seconds;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.PeriodFormatter;
import org.joda.time.format.PeriodFormatterBuilder;
import p115M6.AbstractC1640c;
import p115M6.AbstractC1641d;
import p115M6.AbstractC1642e;

/* JADX INFO: renamed from: D6.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C0358h implements Serializable {

    /* JADX INFO: renamed from: A */
    private long f1328A;

    /* JADX INFO: renamed from: B */
    private DateTime f1329B;

    /* JADX INFO: renamed from: C */
    private DateTime f1330C;

    /* JADX INFO: renamed from: E */
    private String f1332E;

    /* JADX INFO: renamed from: F */
    private String f1333F;

    /* JADX INFO: renamed from: G */
    private boolean f1334G;

    /* JADX INFO: renamed from: H */
    private String f1335H;

    /* JADX INFO: renamed from: I */
    private int f1336I;

    /* JADX INFO: renamed from: J */
    private String f1337J;

    /* JADX INFO: renamed from: K */
    private AbstractC1641d.b f1338K;

    /* JADX INFO: renamed from: L */
    private long f1339L;

    /* JADX INFO: renamed from: M */
    private int f1340M;

    /* JADX INFO: renamed from: N */
    private String f1341N;

    /* JADX INFO: renamed from: O */
    private int f1342O;

    /* JADX INFO: renamed from: P */
    private String f1343P;

    /* JADX INFO: renamed from: Q */
    private DateTime f1344Q;

    /* JADX INFO: renamed from: R */
    private int f1345R;

    /* JADX INFO: renamed from: S */
    private String f1346S;

    /* JADX INFO: renamed from: T */
    private int f1347T;

    /* JADX INFO: renamed from: U */
    private String f1348U;

    /* JADX INFO: renamed from: W */
    private String f1350W;

    /* JADX INFO: renamed from: X */
    private boolean f1351X;

    /* JADX INFO: renamed from: Y */
    private DateTime f1352Y;

    /* JADX INFO: renamed from: a0 */
    private String f1354a0;

    /* JADX INFO: renamed from: b0 */
    private DateTime f1355b0;

    /* JADX INFO: renamed from: c0 */
    private String f1356c0;

    /* JADX INFO: renamed from: d0 */
    private int f1357d0;

    /* JADX INFO: renamed from: e0 */
    private int f1358e0;

    /* JADX INFO: renamed from: g0 */
    private boolean f1360g0;

    /* JADX INFO: renamed from: h0 */
    private DateTime f1361h0;

    /* JADX INFO: renamed from: n */
    private int f1362n;

    /* JADX INFO: renamed from: o */
    private String f1363o;

    /* JADX INFO: renamed from: p */
    private String f1364p;

    /* JADX INFO: renamed from: q */
    private String f1365q;

    /* JADX INFO: renamed from: r */
    private String f1366r;

    /* JADX INFO: renamed from: s */
    private AbstractC1641d.n f1367s;

    /* JADX INFO: renamed from: t */
    private String f1368t;

    /* JADX INFO: renamed from: u */
    private int f1369u;

    /* JADX INFO: renamed from: v */
    private String f1370v;

    /* JADX INFO: renamed from: x */
    private String f1372x;

    /* JADX INFO: renamed from: w */
    private String f1371w = "";

    /* JADX INFO: renamed from: y */
    private String f1373y = "";

    /* JADX INFO: renamed from: z */
    private String f1374z = "";

    /* JADX INFO: renamed from: D */
    private ArrayList f1331D = new ArrayList();

    /* JADX INFO: renamed from: V */
    private String f1349V = "";

    /* JADX INFO: renamed from: Z */
    private long f1353Z = -1;

    /* JADX INFO: renamed from: f0 */
    private String f1359f0 = "";

    /* JADX INFO: renamed from: D6.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f1375a;

        static {
            int[] iArr = new int[AbstractC1641d.b.values().length];
            f1375a = iArr;
            try {
                iArr[AbstractC1641d.b.STREAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1375a[AbstractC1641d.b.GAME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1375a[AbstractC1641d.b.CHANNEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1375a[AbstractC1641d.b.VOD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1375a[AbstractC1641d.b.CLIP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: A */
    public String m1470A() {
        if (!this.f1334G) {
            return this.f1349V;
        }
        return new String(Character.toChars(AbstractC1640c.f7074X)) + " " + this.f1349V;
    }

    /* JADX INFO: renamed from: A0 */
    public void m1471A0(String str) {
        try {
            this.f1329B = DateTimeFormat.forPattern("yyyy-MM-dd'T'HH:mm:ss'Z'").withZoneUTC().parseDateTime(str);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: B */
    public DateTime m1472B() {
        DateTime dateTime = this.f1355b0;
        if (dateTime == null) {
            return null;
        }
        return dateTime;
    }

    /* JADX INFO: renamed from: B0 */
    public void m1473B0(DateTime dateTime) {
        this.f1329B = dateTime;
    }

    /* JADX INFO: renamed from: C */
    public String m1474C() {
        int i8 = a.f1375a[this.f1338K.ordinal()];
        if (i8 == 1) {
            return m1533k();
        }
        if (i8 != 4) {
            if (i8 != 5) {
                return null;
            }
            return this.f1341N;
        }
        return m1521e() + "";
    }

    /* JADX INFO: renamed from: C0 */
    public void m1475C0(String str) {
        this.f1371w = str;
    }

    /* JADX INFO: renamed from: D */
    public String m1476D() {
        return this.f1343P;
    }

    /* JADX INFO: renamed from: D0 */
    public void m1477D0() {
        if (this.f1361h0 == null) {
            this.f1361h0 = DateTime.now();
        }
    }

    /* JADX INFO: renamed from: E */
    public DateTime m1478E() {
        return this.f1344Q;
    }

    /* JADX INFO: renamed from: E0 */
    public void m1479E0(String str) {
        this.f1363o = str.replace("\n", "");
    }

    /* JADX INFO: renamed from: F */
    public DateTime m1480F() {
        return this.f1329B;
    }

    /* JADX INFO: renamed from: F0 */
    public void m1481F0(String str) {
        this.f1337J = str;
    }

    /* JADX INFO: renamed from: G */
    public String m1482G() {
        return this.f1371w;
    }

    /* JADX INFO: renamed from: G0 */
    public void m1483G0(String str) {
        this.f1365q = str.replace("%{width}", "800").replace("%{height}", "450");
    }

    /* JADX INFO: renamed from: H */
    public String m1484H() {
        PeriodFormatter formatter;
        try {
            if (this.f1361h0 != null) {
                DateTime dateTimeNow = DateTime.now();
                Period periodNormalizedStandard = new Period(this.f1361h0, dateTimeNow).normalizedStandard(PeriodType.time());
                if (Minutes.minutesBetween(this.f1361h0, dateTimeNow).getMinutes() >= 1 && (formatter = new PeriodFormatterBuilder().printZeroAlways().minimumPrintedDigits(2).appendHours().appendSeparator(":").printZeroAlways().minimumPrintedDigits(2).appendMinutes().toFormatter()) != null) {
                    return " (" + formatter.print(periodNormalizedStandard) + ")";
                }
            }
            return "";
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            return "";
        }
    }

    /* JADX INFO: renamed from: H0 */
    public void m1485H0(int i8) {
        this.f1345R = i8;
        m1491K0();
    }

    /* JADX INFO: renamed from: I */
    public CharSequence m1486I(Context context) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (m1531j() != null && !m1531j().isEmpty()) {
            spannableStringBuilder.append((CharSequence) m1531j());
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(22), 0, spannableStringBuilder.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) (" " + context.getString(AbstractC5844p.f26176x1) + " "));
            spannableStringBuilder2.setSpan(new AbsoluteSizeSpan(15), 0, spannableStringBuilder2.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) m1551t());
            spannableStringBuilder3.setSpan(new AbsoluteSizeSpan(18), 0, spannableStringBuilder3.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableStringBuilder3);
        }
        return spannableStringBuilder;
    }

    /* JADX INFO: renamed from: I0 */
    public void m1487I0(int i8) {
        this.f1336I = i8;
    }

    /* JADX INFO: renamed from: J */
    public String m1488J() {
        return this.f1363o;
    }

    /* JADX INFO: renamed from: J0 */
    public void m1489J0(String str) {
        this.f1346S = str;
    }

    /* JADX INFO: renamed from: K */
    public String m1490K() {
        return this.f1337J;
    }

    /* JADX INFO: renamed from: K0 */
    public void m1491K0() {
        Period period = new Period(Seconds.seconds(this.f1345R));
        PeriodFormatter formatter = new PeriodFormatterBuilder().printZeroAlways().minimumPrintedDigits(2).appendHours().appendSeparator(":").printZeroAlways().minimumPrintedDigits(2).appendMinutes().appendSeparator(":").printZeroAlways().minimumPrintedDigits(2).appendSeconds().toFormatter();
        if (formatter != null) {
            this.f1335H = formatter.print(period.normalizedStandard());
        } else {
            this.f1335H = "";
        }
    }

    /* JADX INFO: renamed from: L */
    public String m1492L() {
        if (this.f1329B == null) {
            return "";
        }
        try {
            Period periodNormalizedStandard = new Period(this.f1329B, new DateTime(DateTimeZone.UTC)).normalizedStandard(PeriodType.time());
            PeriodFormatter formatter = new PeriodFormatterBuilder().printZeroAlways().minimumPrintedDigits(2).appendHours().appendSeparator(":").printZeroAlways().minimumPrintedDigits(2).appendMinutes().toFormatter();
            if (formatter == null) {
                return "";
            }
            return new String(Character.toChars(128343)) + " " + formatter.print(periodNormalizedStandard);
        } catch (Exception e9) {
            e9.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: L0 */
    public void m1493L0(ArrayList arrayList) {
        this.f1331D = arrayList;
    }

    /* JADX INFO: renamed from: M */
    public int m1494M() {
        return this.f1345R;
    }

    /* JADX INFO: renamed from: M0 */
    public void m1495M0(String str) {
        this.f1366r = str;
    }

    /* JADX INFO: renamed from: N */
    public int m1496N() {
        int i8;
        try {
            int i9 = this.f1336I;
            if (i9 <= 0 || (i8 = this.f1345R) <= 0) {
                return 0;
            }
            return (i9 * 100) / i8;
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            return 0;
        }
    }

    /* JADX INFO: renamed from: N0 */
    public void m1497N0(String str) {
        if (str == null || str.isEmpty()) {
            this.f1368t = "";
        } else {
            try {
                this.f1368t = String.format(Locale.getDefault(), "%,d", Integer.valueOf(Integer.parseInt(str)));
            } catch (NumberFormatException e9) {
                e9.printStackTrace();
                this.f1368t = "N/A";
            }
        }
        m1499O0(str);
    }

    /* JADX INFO: renamed from: O */
    public String m1498O() {
        return this.f1346S;
    }

    /* JADX INFO: renamed from: O0 */
    public void m1499O0(String str) {
        if (str == null || str.isEmpty()) {
            this.f1369u = 0;
            return;
        }
        try {
            this.f1369u = Integer.parseInt(str);
        } catch (NumberFormatException e9) {
            e9.printStackTrace();
            this.f1369u = 0;
        }
    }

    /* JADX INFO: renamed from: P */
    public String m1500P() {
        return this.f1335H;
    }

    /* JADX INFO: renamed from: P0 */
    public void m1501P0(int i8) {
        this.f1340M = i8;
    }

    /* JADX INFO: renamed from: Q */
    public ArrayList m1502Q() {
        return this.f1331D;
    }

    /* JADX INFO: renamed from: Q0 */
    public void m1503Q0(int i8) {
        this.f1357d0 = i8;
    }

    /* JADX INFO: renamed from: R */
    public String m1504R() {
        return this.f1368t;
    }

    /* JADX INFO: renamed from: S */
    public int m1505S() {
        return this.f1369u;
    }

    /* JADX INFO: renamed from: T */
    public int m1506T() {
        return this.f1340M;
    }

    /* JADX INFO: renamed from: U */
    public int m1507U() {
        return this.f1357d0;
    }

    /* JADX INFO: renamed from: V */
    public boolean m1508V() {
        return this.f1334G;
    }

    /* JADX INFO: renamed from: W */
    public boolean m1509W() {
        return this.f1351X;
    }

    /* JADX INFO: renamed from: X */
    public void m1510X() {
        this.f1361h0 = null;
    }

    /* JADX INFO: renamed from: Y */
    public void m1511Y(String str) {
        this.f1372x = str;
    }

    /* JADX INFO: renamed from: Z */
    public void m1512Z(String str) {
        this.f1348U = str;
    }

    /* JADX INFO: renamed from: a */
    public void m1513a(C0358h c0358h) {
        this.f1331D = c0358h.m1502Q();
        this.f1337J = c0358h.m1490K();
        this.f1350W = c0358h.f1350W;
        this.f1352Y = c0358h.f1352Y;
        this.f1353Z = c0358h.f1353Z;
    }

    /* JADX INFO: renamed from: a0 */
    public void m1514a0(String str) {
        Matcher matcher = Pattern.compile("\\d+").matcher(str);
        while (matcher.find()) {
            try {
                this.f1339L = Long.parseLong(matcher.group());
                return;
            } catch (Exception e9) {
                e9.printStackTrace();
            }
        }
        try {
            this.f1339L = Long.parseLong(str);
        } catch (Exception e10) {
            e10.printStackTrace();
            this.f1339L = 0L;
        }
    }

    /* JADX INFO: renamed from: b */
    public String m1515b() {
        return this.f1374z.replace("+", "%2B").replace(" ", "+").replace("&", "%26");
    }

    /* JADX INFO: renamed from: b0 */
    public void m1516b0(String str) {
        this.f1365q = str.replace("{width}", "800").replace("{height}", "450");
    }

    /* JADX INFO: renamed from: c */
    public String m1517c() {
        return this.f1372x;
    }

    /* JADX INFO: renamed from: c0 */
    public void m1518c0(String str) {
        if (this.f1367s == AbstractC1641d.n.SEARCH_GAME) {
            this.f1356c0 = str.replace("52x72", "272x380").replace("{width}", "272").replace("{height}", "380");
        } else {
            this.f1356c0 = str.replace("{width}", "272").replace("{height}", "380");
        }
    }

    /* JADX INFO: renamed from: d */
    public String m1519d() {
        return this.f1348U;
    }

    /* JADX INFO: renamed from: d0 */
    public void m1520d0(AbstractC1641d.b bVar) {
        this.f1338K = bVar;
    }

    /* JADX INFO: renamed from: e */
    public long m1521e() {
        return this.f1339L;
    }

    /* JADX INFO: renamed from: e0 */
    public void m1522e0(AbstractC1641d.n nVar) {
        this.f1367s = nVar;
    }

    /* JADX INFO: renamed from: f */
    public String m1523f() {
        String str;
        String str2 = this.f1365q;
        return (str2 != null || (str = this.f1356c0) == null) ? str2 : str;
    }

    /* JADX INFO: renamed from: f0 */
    public void m1524f0(String str) {
        this.f1373y = str;
    }

    /* JADX INFO: renamed from: g */
    public String m1525g() {
        return this.f1356c0;
    }

    /* JADX INFO: renamed from: g0 */
    public void m1526g0(String str) {
        this.f1364p = str;
    }

    /* JADX INFO: renamed from: h */
    public AbstractC1641d.b m1527h() {
        return this.f1338K;
    }

    /* JADX INFO: renamed from: h0 */
    public void m1528h0(String str) {
        this.f1341N = str;
    }

    /* JADX INFO: renamed from: i */
    public AbstractC1641d.n m1529i() {
        return this.f1367s;
    }

    /* JADX INFO: renamed from: i0 */
    public void m1530i0(int i8) {
        this.f1342O = i8;
    }

    /* JADX INFO: renamed from: j */
    public String m1531j() {
        return this.f1373y;
    }

    /* JADX INFO: renamed from: j0 */
    public void m1532j0(String str) {
        this.f1332E = str;
    }

    /* JADX INFO: renamed from: k */
    public String m1533k() {
        return this.f1364p;
    }

    /* JADX INFO: renamed from: k0 */
    public void m1534k0(String str) {
        this.f1333F = str;
    }

    /* JADX INFO: renamed from: l */
    public String m1535l() {
        return "https://www.twitch.tv/" + this.f1364p + "/chat";
    }

    /* JADX INFO: renamed from: l0 */
    public void m1536l0(boolean z8) {
        this.f1334G = z8;
    }

    /* JADX INFO: renamed from: m */
    public String m1537m() {
        return this.f1341N;
    }

    /* JADX INFO: renamed from: m0 */
    public void m1538m0(String str) {
        try {
            this.f1330C = DateTimeFormat.forPattern("yyyy-MM-dd'T'HH:mm:ss'Z'").withZoneUTC().parseDateTime(str);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: n */
    public int m1539n() {
        return this.f1342O;
    }

    /* JADX INFO: renamed from: n0 */
    public void m1540n0(int i8) {
        this.f1347T = i8;
    }

    /* JADX INFO: renamed from: o */
    public String m1541o() {
        return this.f1332E;
    }

    /* JADX INFO: renamed from: o0 */
    public void m1542o0(String str) {
        this.f1374z = str;
    }

    /* JADX INFO: renamed from: p */
    public String m1543p() {
        return this.f1333F;
    }

    /* JADX INFO: renamed from: p0 */
    public void m1544p0(long j8) {
        this.f1328A = j8;
    }

    /* JADX INFO: renamed from: q */
    public String m1545q() {
        if (this.f1338K != AbstractC1641d.b.GAME) {
            return "https://www.twitch.tv/" + this.f1364p;
        }
        try {
            return "https://www.twitch.tv/directory/game/" + URLEncoder.encode(this.f1374z, StandardCharsets.UTF_8.toString()).replace("+", "%20");
        } catch (UnsupportedEncodingException e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: q0 */
    public void m1546q0(boolean z8) {
        this.f1351X = z8;
    }

    /* JADX INFO: renamed from: r */
    public int m1547r() {
        return this.f1347T;
    }

    /* JADX INFO: renamed from: r0 */
    public void m1548r0(String str) {
        m1550s0(str, -1L);
    }

    /* JADX INFO: renamed from: s */
    public String m1549s() {
        try {
            return String.format(Locale.getDefault(), "%,d", Integer.valueOf(m1547r()));
        } catch (Exception e9) {
            e9.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: s0 */
    public void m1550s0(String str, long j8) {
        this.f1350W = str;
        this.f1352Y = new DateTime(DateTimeZone.UTC);
        this.f1353Z = j8;
    }

    /* JADX INFO: renamed from: t */
    public String m1551t() {
        return this.f1374z;
    }

    /* JADX INFO: renamed from: t0 */
    public void m1552t0(int i8) {
        this.f1362n = i8;
    }

    /* JADX INFO: renamed from: u */
    public long m1553u() {
        return this.f1328A;
    }

    /* JADX INFO: renamed from: u0 */
    public void m1554u0(int i8) {
        this.f1358e0 = i8;
    }

    /* JADX INFO: renamed from: v */
    public long m1555v() {
        return this.f1353Z;
    }

    /* JADX INFO: renamed from: v0 */
    public void m1556v0(String str) {
        HashMap map;
        if (str == null || (map = AbstractC1640c.f7063M) == null) {
            return;
        }
        try {
            if (!map.isEmpty() && !str.isEmpty() && AbstractC1640c.f7063M.containsKey(str)) {
                Integer[] numArr = (Integer[]) AbstractC1640c.f7063M.get(str);
                String str2 = "";
                if (numArr.length > 0) {
                    for (Integer num : numArr) {
                        str2 = str2 + new String(Character.toChars(num.intValue()));
                    }
                    this.f1349V = str2;
                    this.f1370v = str.toUpperCase();
                    return;
                }
            }
            if (str.isEmpty()) {
                this.f1370v = "N/A";
            } else {
                this.f1370v = str.toUpperCase();
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            this.f1370v = "N/A";
        }
    }

    /* JADX INFO: renamed from: w */
    public AbstractC1641d.g m1557w() {
        int i8 = a.f1375a[this.f1338K.ordinal()];
        if (i8 == 1) {
            return AbstractC1641d.g.LIVE;
        }
        if (i8 == 4) {
            return AbstractC1641d.g.VOD;
        }
        if (i8 != 5) {
            return null;
        }
        return AbstractC1641d.g.CLIP;
    }

    /* JADX INFO: renamed from: w0 */
    public void m1558w0(String str) {
        try {
            this.f1355b0 = DateTimeFormat.forPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZ").parseDateTime(str);
            this.f1354a0 = str;
        } catch (IllegalArgumentException e9) {
            e9.getStackTrace();
            this.f1354a0 = "";
            this.f1355b0 = null;
        }
    }

    /* JADX INFO: renamed from: x */
    public String m1559x() {
        boolean zM1451g;
        if (this.f1352Y == null) {
            return null;
        }
        long j8 = this.f1353Z;
        if (j8 != -1) {
            zM1451g = C0354d.m1451g(j8);
        } else {
            zM1451g = Minutes.minutesBetween(this.f1352Y, new DateTime(DateTimeZone.UTC)).getMinutes() >= 15;
        }
        if (!zM1451g) {
            return this.f1350W;
        }
        this.f1350W = null;
        m1546q0(false);
        return null;
    }

    /* JADX INFO: renamed from: x0 */
    public void m1560x0(boolean z8) {
        this.f1360g0 = z8;
    }

    /* JADX INFO: renamed from: y */
    public int m1561y() {
        return this.f1362n;
    }

    /* JADX INFO: renamed from: y0 */
    public void m1562y0(String str) {
        this.f1343P = str;
    }

    /* JADX INFO: renamed from: z */
    public int m1563z() {
        return this.f1358e0;
    }

    /* JADX INFO: renamed from: z0 */
    public void m1564z0(String str) {
        try {
            DateTime dateTime = DateTimeFormat.forPattern("yyyy-MM-dd'T'HH:mm:ss'Z'").withZoneUTC().parseDateTime(str);
            this.f1344Q = dateTime;
            this.f1343P = DateTimeFormat.forPattern("MMM dd, yyyy").print(dateTime);
        } catch (IllegalArgumentException e9) {
            e9.getStackTrace();
            this.f1343P = "";
        }
    }
}
