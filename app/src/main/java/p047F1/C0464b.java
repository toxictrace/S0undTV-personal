package p047F1;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0153j;
import p010B0.AbstractC0172u;
import p010B0.C0118I;
import p086J4.AbstractC1303c;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: F1.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0464b {

    /* JADX INFO: renamed from: c */
    private static final Pattern f1871c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* JADX INFO: renamed from: d */
    private static final Pattern f1872d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: a */
    private final C0118I f1873a = new C0118I();

    /* JADX INFO: renamed from: b */
    private final StringBuilder f1874b = new StringBuilder();

    /* JADX INFO: renamed from: a */
    private void m2160a(C0465c c0465c, String str) {
        if (str.isEmpty()) {
            return;
        }
        int iIndexOf = str.indexOf(91);
        if (iIndexOf != -1) {
            Matcher matcher = f1871c.matcher(str.substring(iIndexOf));
            if (matcher.matches()) {
                c0465c.m2201z((String) AbstractC1315o.m5662p(matcher.group(1)));
            }
            str = str.substring(0, iIndexOf);
        }
        String[] strArrM428s1 = AbstractC0144e0.m428s1(str, "\\.");
        String str2 = strArrM428s1[0];
        int iIndexOf2 = str2.indexOf(35);
        if (iIndexOf2 != -1) {
            c0465c.m2200y(str2.substring(0, iIndexOf2));
            c0465c.m2199x(str2.substring(iIndexOf2 + 1));
        } else {
            c0465c.m2200y(str2);
        }
        if (strArrM428s1.length > 1) {
            c0465c.m2198w((String[]) AbstractC0144e0.m386e1(strArrM428s1, 1, strArrM428s1.length));
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m2161b(C0118I c0118i) {
        int iM177h = c0118i.m177h();
        int iM182l = c0118i.m182l();
        byte[] bArrM175g = c0118i.m175g();
        if (iM177h + 2 > iM182l) {
            return false;
        }
        int i8 = iM177h + 1;
        if (bArrM175g[iM177h] != 47) {
            return false;
        }
        int i9 = iM177h + 2;
        if (bArrM175g[i8] != 42) {
            return false;
        }
        while (true) {
            int i10 = i9 + 1;
            if (i10 >= iM182l) {
                c0118i.m180j0(iM182l - c0118i.m177h());
                return true;
            }
            if (((char) bArrM175g[i9]) == '*' && ((char) bArrM175g[i10]) == '/') {
                i9 += 2;
                iM182l = i9;
            } else {
                i9 = i10;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static boolean m2162c(C0118I c0118i) {
        char cM2169k = m2169k(c0118i, c0118i.m177h());
        if (cM2169k != '\t' && cM2169k != '\n' && cM2169k != '\f' && cM2169k != '\r' && cM2169k != ' ') {
            return false;
        }
        c0118i.m180j0(1);
        return true;
    }

    /* JADX INFO: renamed from: e */
    private static void m2163e(String str, C0465c c0465c) {
        Matcher matcher = f1872d.matcher(AbstractC1303c.m5596f(str));
        if (!matcher.matches()) {
            AbstractC0172u.m613h("WebvttCssParser", "Invalid font-size: '" + str + "'.");
            return;
        }
        String str2 = (String) AbstractC1315o.m5662p(matcher.group(2));
        str2.getClass();
        switch (str2) {
            case "%":
                c0465c.m2195t(3);
                break;
            case "em":
                c0465c.m2195t(2);
                break;
            case "px":
                c0465c.m2195t(1);
                break;
            default:
                throw new IllegalStateException();
        }
        c0465c.m2194s(Float.parseFloat((String) AbstractC1315o.m5662p(matcher.group(1))));
    }

    /* JADX INFO: renamed from: f */
    private static String m2164f(C0118I c0118i, StringBuilder sb) {
        boolean z8 = false;
        sb.setLength(0);
        int iM177h = c0118i.m177h();
        int iM182l = c0118i.m182l();
        while (iM177h < iM182l && !z8) {
            char c9 = (char) c0118i.m175g()[iM177h];
            if ((c9 < 'A' || c9 > 'Z') && ((c9 < 'a' || c9 > 'z') && !((c9 >= '0' && c9 <= '9') || c9 == '#' || c9 == '-' || c9 == '.' || c9 == '_'))) {
                z8 = true;
            } else {
                iM177h++;
                sb.append(c9);
            }
        }
        c0118i.m180j0(iM177h - c0118i.m177h());
        return sb.toString();
    }

    /* JADX INFO: renamed from: g */
    static String m2165g(C0118I c0118i, StringBuilder sb) {
        m2172n(c0118i);
        if (c0118i.m167b() == 0) {
            return null;
        }
        String strM2164f = m2164f(c0118i, sb);
        if (!strM2164f.isEmpty()) {
            return strM2164f;
        }
        return "" + ((char) c0118i.m159T());
    }

    /* JADX INFO: renamed from: h */
    private static String m2166h(C0118I c0118i, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z8 = false;
        while (!z8) {
            int iM177h = c0118i.m177h();
            String strM2165g = m2165g(c0118i, sb);
            if (strM2165g == null) {
                return null;
            }
            if ("}".equals(strM2165g) || ";".equals(strM2165g)) {
                c0118i.m179i0(iM177h);
                z8 = true;
            } else {
                sb2.append(strM2165g);
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: i */
    private static String m2167i(C0118I c0118i, StringBuilder sb) {
        m2172n(c0118i);
        if (c0118i.m167b() < 5 || !"::cue".equals(c0118i.m156Q(5))) {
            return null;
        }
        int iM177h = c0118i.m177h();
        String strM2165g = m2165g(c0118i, sb);
        if (strM2165g == null) {
            return null;
        }
        if ("{".equals(strM2165g)) {
            c0118i.m179i0(iM177h);
            return "";
        }
        String strM2170l = "(".equals(strM2165g) ? m2170l(c0118i) : null;
        if (")".equals(m2165g(c0118i, sb))) {
            return strM2170l;
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    private static void m2168j(C0118I c0118i, C0465c c0465c, StringBuilder sb) {
        m2172n(c0118i);
        String strM2164f = m2164f(c0118i, sb);
        if (!strM2164f.isEmpty() && ":".equals(m2165g(c0118i, sb))) {
            m2172n(c0118i);
            String strM2166h = m2166h(c0118i, sb);
            if (strM2166h == null || strM2166h.isEmpty()) {
                return;
            }
            int iM177h = c0118i.m177h();
            String strM2165g = m2165g(c0118i, sb);
            if (!";".equals(strM2165g)) {
                if (!"}".equals(strM2165g)) {
                    return;
                } else {
                    c0118i.m179i0(iM177h);
                }
            }
            if ("color".equals(strM2164f)) {
                c0465c.m2192q(AbstractC0153j.m503b(strM2166h));
                return;
            }
            if ("background-color".equals(strM2164f)) {
                c0465c.m2189n(AbstractC0153j.m503b(strM2166h));
                return;
            }
            boolean z8 = true;
            if ("ruby-position".equals(strM2164f)) {
                if ("over".equals(strM2166h)) {
                    c0465c.m2197v(1);
                    return;
                } else {
                    if ("under".equals(strM2166h)) {
                        c0465c.m2197v(2);
                        return;
                    }
                    return;
                }
            }
            if ("text-combine-upright".equals(strM2164f)) {
                if (!"all".equals(strM2166h) && !strM2166h.startsWith("digits")) {
                    z8 = false;
                }
                c0465c.m2191p(z8);
                return;
            }
            if ("text-decoration".equals(strM2164f)) {
                if ("underline".equals(strM2166h)) {
                    c0465c.m2175A(true);
                    return;
                }
                return;
            }
            if ("font-family".equals(strM2164f)) {
                c0465c.m2193r(strM2166h);
                return;
            }
            if ("font-weight".equals(strM2164f)) {
                if ("bold".equals(strM2166h)) {
                    c0465c.m2190o(true);
                }
            } else if ("font-style".equals(strM2164f)) {
                if ("italic".equals(strM2166h)) {
                    c0465c.m2196u(true);
                }
            } else if ("font-size".equals(strM2164f)) {
                m2163e(strM2166h, c0465c);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private static char m2169k(C0118I c0118i, int i8) {
        return (char) c0118i.m175g()[i8];
    }

    /* JADX INFO: renamed from: l */
    private static String m2170l(C0118I c0118i) {
        int iM177h = c0118i.m177h();
        int iM182l = c0118i.m182l();
        boolean z8 = false;
        while (iM177h < iM182l && !z8) {
            int i8 = iM177h + 1;
            z8 = ((char) c0118i.m175g()[iM177h]) == ')';
            iM177h = i8;
        }
        return c0118i.m156Q((iM177h - 1) - c0118i.m177h()).trim();
    }

    /* JADX INFO: renamed from: m */
    static void m2171m(C0118I c0118i) {
        while (!TextUtils.isEmpty(c0118i.m144E())) {
        }
    }

    /* JADX INFO: renamed from: n */
    static void m2172n(C0118I c0118i) {
        while (true) {
            for (boolean z8 = true; c0118i.m167b() > 0 && z8; z8 = false) {
                if (!m2162c(c0118i) && !m2161b(c0118i)) {
                }
            }
            return;
        }
    }

    /* JADX INFO: renamed from: d */
    public List m2173d(C0118I c0118i) {
        this.f1874b.setLength(0);
        int iM177h = c0118i.m177h();
        m2171m(c0118i);
        this.f1873a.m176g0(c0118i.m175g(), c0118i.m177h());
        this.f1873a.m179i0(iM177h);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strM2167i = m2167i(this.f1873a, this.f1874b);
            if (strM2167i == null || !"{".equals(m2165g(this.f1873a, this.f1874b))) {
                break;
            }
            C0465c c0465c = new C0465c();
            m2160a(c0465c, strM2167i);
            String str = null;
            boolean z8 = false;
            while (!z8) {
                int iM177h2 = this.f1873a.m177h();
                String strM2165g = m2165g(this.f1873a, this.f1874b);
                boolean z9 = strM2165g == null || "}".equals(strM2165g);
                if (!z9) {
                    this.f1873a.m179i0(iM177h2);
                    m2168j(this.f1873a, c0465c, this.f1874b);
                }
                str = strM2165g;
                z8 = z9;
            }
            if ("}".equals(str)) {
                arrayList.add(c0465c);
            }
        }
        return arrayList;
    }
}
