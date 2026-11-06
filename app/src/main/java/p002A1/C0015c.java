package p002A1;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.joda.time.DateTimeConstants;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p086J4.AbstractC1303c;
import p086J4.AbstractC1315o;
import p131O4.AbstractC1798h;

/* JADX INFO: renamed from: A1.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0015c {

    /* JADX INFO: renamed from: a */
    public final String f111a;

    /* JADX INFO: renamed from: b */
    public final int f112b;

    /* JADX INFO: renamed from: c */
    public final Integer f113c;

    /* JADX INFO: renamed from: d */
    public final Integer f114d;

    /* JADX INFO: renamed from: e */
    public final float f115e;

    /* JADX INFO: renamed from: f */
    public final boolean f116f;

    /* JADX INFO: renamed from: g */
    public final boolean f117g;

    /* JADX INFO: renamed from: h */
    public final boolean f118h;

    /* JADX INFO: renamed from: i */
    public final boolean f119i;

    /* JADX INFO: renamed from: j */
    public final int f120j;

    /* JADX INFO: renamed from: A1.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a {

        /* JADX INFO: renamed from: a */
        public final int f121a;

        /* JADX INFO: renamed from: b */
        public final int f122b;

        /* JADX INFO: renamed from: c */
        public final int f123c;

        /* JADX INFO: renamed from: d */
        public final int f124d;

        /* JADX INFO: renamed from: e */
        public final int f125e;

        /* JADX INFO: renamed from: f */
        public final int f126f;

        /* JADX INFO: renamed from: g */
        public final int f127g;

        /* JADX INFO: renamed from: h */
        public final int f128h;

        /* JADX INFO: renamed from: i */
        public final int f129i;

        /* JADX INFO: renamed from: j */
        public final int f130j;

        /* JADX INFO: renamed from: k */
        public final int f131k;

        private a(int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            this.f121a = i8;
            this.f122b = i9;
            this.f123c = i10;
            this.f124d = i11;
            this.f125e = i12;
            this.f126f = i13;
            this.f127g = i14;
            this.f128h = i15;
            this.f129i = i16;
            this.f130j = i17;
            this.f131k = i18;
        }

        /* JADX INFO: renamed from: a */
        public static a m63a(String str) {
            String[] strArrSplit = TextUtils.split(str.substring(7), ",");
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            for (int i18 = 0; i18 < strArrSplit.length; i18++) {
                String strM5596f = AbstractC1303c.m5596f(strArrSplit[i18].trim());
                strM5596f.getClass();
                switch (strM5596f) {
                    case "italic":
                        i14 = i18;
                        break;
                    case "underline":
                        i15 = i18;
                        break;
                    case "strikeout":
                        i16 = i18;
                        break;
                    case "primarycolour":
                        i10 = i18;
                        break;
                    case "bold":
                        i13 = i18;
                        break;
                    case "name":
                        i8 = i18;
                        break;
                    case "fontsize":
                        i12 = i18;
                        break;
                    case "borderstyle":
                        i17 = i18;
                        break;
                    case "alignment":
                        i9 = i18;
                        break;
                    case "outlinecolour":
                        i11 = i18;
                        break;
                }
            }
            if (i8 != -1) {
                return new a(i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, strArrSplit.length);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: A1.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b {

        /* JADX INFO: renamed from: c */
        private static final Pattern f132c = Pattern.compile("\\{([^}]*)\\}");

        /* JADX INFO: renamed from: d */
        private static final Pattern f133d = Pattern.compile(AbstractC0144e0.m332G("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: e */
        private static final Pattern f134e = Pattern.compile(AbstractC0144e0.m332G("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: f */
        private static final Pattern f135f = Pattern.compile("\\\\an(\\d+)");

        /* JADX INFO: renamed from: a */
        public final int f136a;

        /* JADX INFO: renamed from: b */
        public final PointF f137b;

        private b(int i8, PointF pointF) {
            this.f136a = i8;
            this.f137b = pointF;
        }

        /* JADX INFO: renamed from: a */
        private static int m64a(String str) {
            Matcher matcher = f135f.matcher(str);
            if (matcher.find()) {
                return C0015c.m58e((String) AbstractC1315o.m5662p(matcher.group(1)));
            }
            return -1;
        }

        /* JADX INFO: renamed from: b */
        public static b m65b(String str) {
            Matcher matcher = f132c.matcher(str);
            PointF pointF = null;
            int i8 = -1;
            while (matcher.find()) {
                String str2 = (String) AbstractC1315o.m5662p(matcher.group(1));
                try {
                    PointF pointFM66c = m66c(str2);
                    if (pointFM66c != null) {
                        pointF = pointFM66c;
                    }
                } catch (RuntimeException unused) {
                }
                try {
                    int iM64a = m64a(str2);
                    if (iM64a != -1) {
                        i8 = iM64a;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new b(i8, pointF);
        }

        /* JADX INFO: renamed from: c */
        private static PointF m66c(String str) {
            String strGroup;
            String strGroup2;
            Matcher matcher = f133d.matcher(str);
            Matcher matcher2 = f134e.matcher(str);
            boolean zFind = matcher.find();
            boolean zFind2 = matcher2.find();
            if (zFind) {
                if (zFind2) {
                    AbstractC0172u.m611f("SsaStyle.Overrides", "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + str + "'");
                }
                strGroup = matcher.group(1);
                strGroup2 = matcher.group(2);
            } else {
                if (!zFind2) {
                    return null;
                }
                strGroup = matcher2.group(1);
                strGroup2 = matcher2.group(2);
            }
            return new PointF(Float.parseFloat(((String) AbstractC1315o.m5662p(strGroup)).trim()), Float.parseFloat(((String) AbstractC1315o.m5662p(strGroup2)).trim()));
        }

        /* JADX INFO: renamed from: d */
        public static String m67d(String str) {
            return f132c.matcher(str).replaceAll("");
        }
    }

    private C0015c(String str, int i8, Integer num, Integer num2, float f9, boolean z8, boolean z9, boolean z10, boolean z11, int i9) {
        this.f111a = str;
        this.f112b = i8;
        this.f113c = num;
        this.f114d = num2;
        this.f115e = f9;
        this.f116f = z8;
        this.f117g = z9;
        this.f118h = z10;
        this.f119i = z11;
        this.f120j = i9;
    }

    /* JADX INFO: renamed from: b */
    public static C0015c m55b(String str, a aVar) {
        AbstractC1315o.m5650d(str.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(str.substring(6), ",");
        int length = strArrSplit.length;
        int i8 = aVar.f131k;
        if (length != i8) {
            AbstractC0172u.m613h("SsaStyle", AbstractC0144e0.m332G("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i8), Integer.valueOf(strArrSplit.length), str));
            return null;
        }
        try {
            String strTrim = strArrSplit[aVar.f121a].trim();
            int i9 = aVar.f122b;
            int iM58e = i9 != -1 ? m58e(strArrSplit[i9].trim()) : -1;
            int i10 = aVar.f123c;
            Integer numM61h = i10 != -1 ? m61h(strArrSplit[i10].trim()) : null;
            int i11 = aVar.f124d;
            Integer numM61h2 = i11 != -1 ? m61h(strArrSplit[i11].trim()) : null;
            int i12 = aVar.f125e;
            float fM62i = i12 != -1 ? m62i(strArrSplit[i12].trim()) : -3.4028235E38f;
            int i13 = aVar.f126f;
            boolean z8 = i13 != -1 && m59f(strArrSplit[i13].trim());
            int i14 = aVar.f127g;
            boolean z9 = i14 != -1 && m59f(strArrSplit[i14].trim());
            int i15 = aVar.f128h;
            boolean z10 = i15 != -1 && m59f(strArrSplit[i15].trim());
            int i16 = aVar.f129i;
            boolean z11 = i16 != -1 && m59f(strArrSplit[i16].trim());
            int i17 = aVar.f130j;
            return new C0015c(strTrim, iM58e, numM61h, numM61h2, fM62i, z8, z9, z10, z11, i17 != -1 ? m60g(strArrSplit[i17].trim()) : -1);
        } catch (RuntimeException e9) {
            AbstractC0172u.m614i("SsaStyle", "Skipping malformed 'Style:' line: '" + str + "'", e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private static boolean m56c(int i8) {
        switch (i8) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case DateTimeConstants.SEPTEMBER /* 9 */:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: d */
    private static boolean m57d(int i8) {
        return i8 == 1 || i8 == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static int m58e(String str) {
        try {
            int i8 = Integer.parseInt(str.trim());
            if (m56c(i8)) {
                return i8;
            }
        } catch (NumberFormatException unused) {
        }
        AbstractC0172u.m613h("SsaStyle", "Ignoring unknown alignment: " + str);
        return -1;
    }

    /* JADX INFO: renamed from: f */
    private static boolean m59f(String str) {
        try {
            int i8 = Integer.parseInt(str);
            return i8 == 1 || i8 == -1;
        } catch (NumberFormatException e9) {
            AbstractC0172u.m614i("SsaStyle", "Failed to parse boolean value: '" + str + "'", e9);
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    private static int m60g(String str) {
        try {
            int i8 = Integer.parseInt(str.trim());
            if (m57d(i8)) {
                return i8;
            }
        } catch (NumberFormatException unused) {
        }
        AbstractC0172u.m613h("SsaStyle", "Ignoring unknown BorderStyle: " + str);
        return -1;
    }

    /* JADX INFO: renamed from: h */
    public static Integer m61h(String str) {
        try {
            long j8 = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            AbstractC1315o.m5650d(j8 <= 4294967295L);
            return Integer.valueOf(Color.argb(AbstractC1798h.m8562e(((j8 >> 24) & 255) ^ 255), AbstractC1798h.m8562e(j8 & 255), AbstractC1798h.m8562e((j8 >> 8) & 255), AbstractC1798h.m8562e((j8 >> 16) & 255)));
        } catch (IllegalArgumentException e9) {
            AbstractC0172u.m614i("SsaStyle", "Failed to parse color expression: '" + str + "'", e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    private static float m62i(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e9) {
            AbstractC0172u.m614i("SsaStyle", "Failed to parse font size: '" + str + "'", e9);
            return -3.4028235E38f;
        }
    }
}
