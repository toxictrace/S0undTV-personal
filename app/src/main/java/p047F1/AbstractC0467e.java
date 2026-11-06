package p047F1;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p001A0.AbstractC0010h;
import p001A0.C0003a;
import p001A0.C0007e;
import p001A0.C0009g;
import p001A0.C0012j;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p010B0.C0118I;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: F1.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0467e {

    /* JADX INFO: renamed from: a */
    public static final Pattern f1895a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)((?:.|\\f)*+)?$");

    /* JADX INFO: renamed from: b */
    private static final Pattern f1896b = Pattern.compile("(\\S+?):(\\S+)");

    /* JADX INFO: renamed from: c */
    private static final Map f1897c;

    /* JADX INFO: renamed from: d */
    private static final Map f1898d;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F1.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b {

        /* JADX INFO: renamed from: c */
        private static final Comparator f1899c = new Comparator() { // from class: F1.f
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((AbstractC0467e.b) obj).f1900a.f1903b, ((AbstractC0467e.b) obj2).f1900a.f1903b);
            }
        };

        /* JADX INFO: renamed from: a */
        private final c f1900a;

        /* JADX INFO: renamed from: b */
        private final int f1901b;

        private b(c cVar, int i8) {
            this.f1900a = cVar;
            this.f1901b = i8;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F1.e$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c {

        /* JADX INFO: renamed from: a */
        public final String f1902a;

        /* JADX INFO: renamed from: b */
        public final int f1903b;

        /* JADX INFO: renamed from: c */
        public final String f1904c;

        /* JADX INFO: renamed from: d */
        public final Set f1905d;

        private c(String str, int i8, String str2, Set set) {
            this.f1903b = i8;
            this.f1902a = str;
            this.f1904c = str2;
            this.f1905d = set;
        }

        /* JADX INFO: renamed from: a */
        public static c m2230a(String str, int i8) {
            String str2;
            String strTrim = str.trim();
            AbstractC1315o.m5650d(!strTrim.isEmpty());
            int iIndexOf = strTrim.indexOf(" ");
            if (iIndexOf == -1) {
                str2 = "";
            } else {
                String strTrim2 = strTrim.substring(iIndexOf).trim();
                strTrim = strTrim.substring(0, iIndexOf);
                str2 = strTrim2;
            }
            String[] strArrM428s1 = AbstractC0144e0.m428s1(strTrim, "\\.");
            String str3 = strArrM428s1[0];
            HashSet hashSet = new HashSet();
            for (int i9 = 1; i9 < strArrM428s1.length; i9++) {
                hashSet.add(strArrM428s1[i9]);
            }
            return new c(str3, i8, str2, hashSet);
        }

        /* JADX INFO: renamed from: b */
        public static c m2231b() {
            return new c("", 0, "", Collections.EMPTY_SET);
        }
    }

    /* JADX INFO: renamed from: F1.e$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class d implements Comparable {

        /* JADX INFO: renamed from: n */
        public final int f1906n;

        /* JADX INFO: renamed from: o */
        public final C0465c f1907o;

        public d(int i8, C0465c c0465c) {
            this.f1906n = i8;
            this.f1907o = c0465c;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return Integer.compare(this.f1906n, dVar.f1906n);
        }
    }

    /* JADX INFO: renamed from: F1.e$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class e {

        /* JADX INFO: renamed from: c */
        public CharSequence f1910c;

        /* JADX INFO: renamed from: a */
        public long f1908a = 0;

        /* JADX INFO: renamed from: b */
        public long f1909b = 0;

        /* JADX INFO: renamed from: d */
        public int f1911d = 2;

        /* JADX INFO: renamed from: e */
        public float f1912e = -3.4028235E38f;

        /* JADX INFO: renamed from: f */
        public int f1913f = 1;

        /* JADX INFO: renamed from: g */
        public int f1914g = 0;

        /* JADX INFO: renamed from: h */
        public float f1915h = -3.4028235E38f;

        /* JADX INFO: renamed from: i */
        public int f1916i = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: j */
        public float f1917j = 1.0f;

        /* JADX INFO: renamed from: k */
        public int f1918k = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: b */
        private static float m2233b(float f9, int i8) {
            if (f9 != -3.4028235E38f && i8 == 0 && (f9 < 0.0f || f9 > 1.0f)) {
                return 1.0f;
            }
            if (f9 != -3.4028235E38f) {
                return f9;
            }
            return i8 == 0 ? 1.0f : -3.4028235E38f;
        }

        /* JADX INFO: renamed from: c */
        private static Layout.Alignment m2234c(int i8) {
            if (i8 != 1) {
                if (i8 == 2) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (i8 != 3) {
                    if (i8 != 4) {
                        if (i8 != 5) {
                            AbstractC0172u.m613h("WebvttCueParser", "Unknown textAlignment: " + i8);
                            return null;
                        }
                    }
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        /* JADX INFO: renamed from: d */
        private static float m2235d(int i8, float f9) {
            if (i8 == 0) {
                return 1.0f - f9;
            }
            if (i8 == 1) {
                return f9 <= 0.5f ? f9 * 2.0f : (1.0f - f9) * 2.0f;
            }
            if (i8 == 2) {
                return f9;
            }
            throw new IllegalStateException(String.valueOf(i8));
        }

        /* JADX INFO: renamed from: e */
        private static float m2236e(int i8) {
            if (i8 != 4) {
                return i8 != 5 ? 0.5f : 1.0f;
            }
            return 0.0f;
        }

        /* JADX INFO: renamed from: f */
        private static int m2237f(int i8) {
            if (i8 == 1) {
                return 0;
            }
            if (i8 == 3) {
                return 2;
            }
            if (i8 != 4) {
                return i8 != 5 ? 1 : 2;
            }
            return 0;
        }

        /* JADX INFO: renamed from: a */
        public C0466d m2238a() {
            return new C0466d(m2239g().m4a(), this.f1908a, this.f1909b);
        }

        /* JADX INFO: renamed from: g */
        public C0003a.b m2239g() {
            float fM2236e = this.f1915h;
            if (fM2236e == -3.4028235E38f) {
                fM2236e = m2236e(this.f1911d);
            }
            int iM2237f = this.f1916i;
            if (iM2237f == Integer.MIN_VALUE) {
                iM2237f = m2237f(this.f1911d);
            }
            C0003a.b bVarM21r = new C0003a.b().m19p(m2234c(this.f1911d)).m11h(m2233b(this.f1912e, this.f1913f), this.f1913f).m12i(this.f1914g).m14k(fM2236e).m15l(iM2237f).m17n(Math.min(this.f1917j, m2235d(iM2237f, fM2236e))).m21r(this.f1918k);
            CharSequence charSequence = this.f1910c;
            if (charSequence != null) {
                bVarM21r.m18o(charSequence);
            }
            return bVarM21r;
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f1897c = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f1898d = Collections.unmodifiableMap(map2);
    }

    /* JADX INFO: renamed from: a */
    private static void m2202a(SpannableStringBuilder spannableStringBuilder, Set set, int i8, int i9) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Map map = f1897c;
            if (map.containsKey(str)) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str)).intValue()), i8, i9, 33);
            } else {
                Map map2 = f1898d;
                if (map2.containsKey(str)) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str)).intValue()), i8, i9, 33);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m2203b(String str, SpannableStringBuilder spannableStringBuilder) {
        str.getClass();
        switch (str) {
            case "gt":
                spannableStringBuilder.append('>');
                break;
            case "lt":
                spannableStringBuilder.append('<');
                break;
            case "amp":
                spannableStringBuilder.append('&');
                break;
            case "nbsp":
                spannableStringBuilder.append(' ');
                break;
            default:
                AbstractC0172u.m613h("WebvttCueParser", "ignoring unsupported entity: '&" + str + ";'");
                break;
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m2204c(SpannableStringBuilder spannableStringBuilder, String str, c cVar, List list, List list2) {
        int iM2211j = m2211j(list2, str, cVar);
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        Collections.sort(arrayList, b.f1899c);
        int i8 = cVar.f1903b;
        int length = 0;
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            if ("rt".equals(((b) arrayList.get(i9)).f1900a.f1902a)) {
                b bVar = (b) arrayList.get(i9);
                int iM2209h = m2209h(m2211j(list2, str, bVar.f1900a), iM2211j, 1);
                int i10 = bVar.f1900a.f1903b - length;
                int i11 = bVar.f1901b - length;
                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i10, i11);
                spannableStringBuilder.delete(i10, i11);
                spannableStringBuilder.setSpan(new C0009g(charSequenceSubSequence.toString(), iM2209h), i8, i10, 33);
                length += charSequenceSubSequence.length();
                i8 = i10;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m2205d(String str, c cVar, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        int i8 = cVar.f1903b;
        int length = spannableStringBuilder.length();
        String str2 = cVar.f1902a;
        str2.getClass();
        switch (str2) {
            case "":
            case "lang":
                break;
            case "b":
                spannableStringBuilder.setSpan(new StyleSpan(1), i8, length, 33);
                break;
            case "c":
                m2202a(spannableStringBuilder, cVar.f1905d, i8, length);
                break;
            case "i":
                spannableStringBuilder.setSpan(new StyleSpan(2), i8, length, 33);
                break;
            case "u":
                spannableStringBuilder.setSpan(new UnderlineSpan(), i8, length, 33);
                break;
            case "v":
                m2207f(spannableStringBuilder, cVar.f1904c, i8, length);
                break;
            case "ruby":
                m2204c(spannableStringBuilder, str, cVar, list, list2);
                break;
            default:
                return;
        }
        List listM2210i = m2210i(list2, str, cVar);
        for (int i9 = 0; i9 < listM2210i.size(); i9++) {
            m2206e(spannableStringBuilder, ((d) listM2210i.get(i9)).f1907o, i8, length);
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m2206e(SpannableStringBuilder spannableStringBuilder, C0465c c0465c, int i8, int i9) {
        if (c0465c == null) {
            return;
        }
        if (c0465c.m2184i() != -1) {
            AbstractC0010h.m31b(spannableStringBuilder, new StyleSpan(c0465c.m2184i()), i8, i9, 33);
        }
        if (c0465c.m2187l()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i8, i9, 33);
        }
        if (c0465c.m2188m()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i8, i9, 33);
        }
        if (c0465c.m2186k()) {
            AbstractC0010h.m31b(spannableStringBuilder, new ForegroundColorSpan(c0465c.m2178c()), i8, i9, 33);
        }
        if (c0465c.m2185j()) {
            AbstractC0010h.m31b(spannableStringBuilder, new BackgroundColorSpan(c0465c.m2176a()), i8, i9, 33);
        }
        if (c0465c.m2179d() != null) {
            AbstractC0010h.m31b(spannableStringBuilder, new TypefaceSpan(c0465c.m2179d()), i8, i9, 33);
        }
        int iM2181f = c0465c.m2181f();
        if (iM2181f == 1) {
            AbstractC0010h.m31b(spannableStringBuilder, new AbsoluteSizeSpan((int) c0465c.m2180e(), true), i8, i9, 33);
        } else if (iM2181f == 2) {
            AbstractC0010h.m31b(spannableStringBuilder, new RelativeSizeSpan(c0465c.m2180e()), i8, i9, 33);
        } else if (iM2181f == 3) {
            AbstractC0010h.m31b(spannableStringBuilder, new RelativeSizeSpan(c0465c.m2180e() / 100.0f), i8, i9, 33);
        }
        if (c0465c.m2177b()) {
            spannableStringBuilder.setSpan(new C0007e(), i8, i9, 33);
        }
    }

    /* JADX INFO: renamed from: f */
    private static void m2207f(SpannableStringBuilder spannableStringBuilder, String str, int i8, int i9) {
        spannableStringBuilder.setSpan(new C0012j(str), i8, i9, 33);
    }

    /* JADX INFO: renamed from: g */
    private static int m2208g(String str, int i8) {
        int iIndexOf = str.indexOf(62, i8);
        return iIndexOf == -1 ? str.length() : iIndexOf + 1;
    }

    /* JADX INFO: renamed from: h */
    private static int m2209h(int i8, int i9, int i10) {
        if (i8 != -1) {
            return i8;
        }
        if (i9 != -1) {
            return i9;
        }
        if (i10 != -1) {
            return i10;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: i */
    private static List m2210i(List list, String str, c cVar) {
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < list.size(); i8++) {
            C0465c c0465c = (C0465c) list.get(i8);
            int iM2183h = c0465c.m2183h(str, cVar.f1902a, cVar.f1905d, cVar.f1904c);
            if (iM2183h > 0) {
                arrayList.add(new d(iM2183h, c0465c));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    private static int m2211j(List list, String str, c cVar) {
        List listM2210i = m2210i(list, str, cVar);
        for (int i8 = 0; i8 < listM2210i.size(); i8++) {
            C0465c c0465c = ((d) listM2210i.get(i8)).f1907o;
            if (c0465c.m2182g() != -1) {
                return c0465c.m2182g();
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: k */
    private static String m2212k(String str) {
        String strTrim = str.trim();
        AbstractC1315o.m5650d(!strTrim.isEmpty());
        return AbstractC0144e0.m431t1(strTrim, "[ \\.]")[0];
    }

    /* JADX INFO: renamed from: l */
    private static boolean m2213l(String str) {
        str.getClass();
        switch (str) {
            case "b":
            case "c":
            case "i":
            case "u":
            case "v":
            case "rt":
            case "lang":
            case "ruby":
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: m */
    public static C0003a m2214m(CharSequence charSequence) {
        e eVar = new e();
        eVar.f1910c = charSequence;
        return eVar.m2239g().m4a();
    }

    /* JADX INFO: renamed from: n */
    public static C0466d m2215n(C0118I c0118i, List list) {
        String strM144E = c0118i.m144E();
        if (strM144E == null) {
            return null;
        }
        Pattern pattern = f1895a;
        Matcher matcher = pattern.matcher(strM144E);
        if (matcher.matches()) {
            return m2216o(null, matcher, c0118i, list);
        }
        String strM144E2 = c0118i.m144E();
        if (strM144E2 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(strM144E2);
        if (matcher2.matches()) {
            return m2216o(strM144E.trim(), matcher2, c0118i, list);
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    private static C0466d m2216o(String str, Matcher matcher, C0118I c0118i, List list) {
        e eVar = new e();
        try {
            eVar.f1908a = AbstractC0470h.m2245d((String) AbstractC1315o.m5662p(matcher.group(1)));
            eVar.f1909b = AbstractC0470h.m2245d((String) AbstractC1315o.m5662p(matcher.group(2)));
            m2218q((String) AbstractC1315o.m5662p(matcher.group(3)), eVar);
            StringBuilder sb = new StringBuilder();
            String strM144E = c0118i.m144E();
            while (!TextUtils.isEmpty(strM144E)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(strM144E.trim());
                strM144E = c0118i.m144E();
            }
            eVar.f1910c = m2219r(str, sb.toString(), list);
            return eVar.m2238a();
        } catch (IllegalArgumentException unused) {
            AbstractC0172u.m613h("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    /* JADX INFO: renamed from: p */
    static C0003a.b m2217p(String str) {
        e eVar = new e();
        m2218q(str, eVar);
        return eVar.m2239g();
    }

    /* JADX INFO: renamed from: q */
    private static void m2218q(String str, e eVar) {
        Matcher matcher = f1896b.matcher(str);
        while (matcher.find()) {
            String str2 = (String) AbstractC1315o.m5662p(matcher.group(1));
            String str3 = (String) AbstractC1315o.m5662p(matcher.group(2));
            try {
                if ("line".equals(str2)) {
                    m2221t(str3, eVar);
                } else if ("align".equals(str2)) {
                    eVar.f1911d = m2224w(str3);
                } else if ("position".equals(str2)) {
                    m2223v(str3, eVar);
                } else if ("size".equals(str2)) {
                    eVar.f1917j = AbstractC0470h.m2244c(str3);
                } else if ("vertical".equals(str2)) {
                    eVar.f1918k = m2225x(str3);
                } else {
                    AbstractC0172u.m613h("WebvttCueParser", "Unknown cue setting " + str2 + ":" + str3);
                }
            } catch (NumberFormatException unused) {
                AbstractC0172u.m613h("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    /* JADX INFO: renamed from: r */
    static SpannedString m2219r(String str, String str2, List list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i8 = 0;
        while (i8 < str2.length()) {
            char cCharAt = str2.charAt(i8);
            if (cCharAt == '&') {
                i8++;
                int iIndexOf = str2.indexOf(59, i8);
                int iIndexOf2 = str2.indexOf(32, i8);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    m2203b(str2.substring(i8, iIndexOf), spannableStringBuilder);
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i8 = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
                i8++;
            } else {
                int iM2208g = i8 + 1;
                if (iM2208g < str2.length()) {
                    boolean z8 = str2.charAt(iM2208g) == '/';
                    iM2208g = m2208g(str2, iM2208g);
                    int i9 = iM2208g - 2;
                    boolean z9 = str2.charAt(i9) == '/';
                    int i10 = i8 + (z8 ? 2 : 1);
                    if (!z9) {
                        i9 = iM2208g - 1;
                    }
                    String strSubstring = str2.substring(i10, i9);
                    if (!strSubstring.trim().isEmpty()) {
                        String strM2212k = m2212k(strSubstring);
                        if (m2213l(strM2212k)) {
                            if (z8) {
                                while (!arrayDeque.isEmpty()) {
                                    c cVar = (c) arrayDeque.pop();
                                    m2205d(str, cVar, arrayList, spannableStringBuilder, list);
                                    if (arrayDeque.isEmpty()) {
                                        arrayList.clear();
                                    } else {
                                        arrayList.add(new b(cVar, spannableStringBuilder.length()));
                                    }
                                    if (cVar.f1902a.equals(strM2212k)) {
                                        break;
                                    }
                                }
                            } else if (!z9) {
                                arrayDeque.push(c.m2230a(strSubstring, spannableStringBuilder.length()));
                            }
                        }
                    }
                }
                i8 = iM2208g;
            }
        }
        while (!arrayDeque.isEmpty()) {
            m2205d(str, (c) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        m2205d(str, c.m2231b(), Collections.EMPTY_LIST, spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    /* JADX INFO: renamed from: s */
    private static int m2220s(String str) {
        str.getClass();
        switch (str) {
            case "center":
            case "middle":
                return 1;
            case "end":
                return 2;
            case "start":
                return 0;
            default:
                AbstractC0172u.m613h("WebvttCueParser", "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    /* JADX INFO: renamed from: t */
    private static void m2221t(String str, e eVar) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            eVar.f1914g = m2220s(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            eVar.f1912e = AbstractC0470h.m2244c(str);
            eVar.f1913f = 0;
        } else {
            eVar.f1912e = Integer.parseInt(str);
            eVar.f1913f = 1;
        }
    }

    /* JADX INFO: renamed from: u */
    private static int m2222u(String str) {
        str.getClass();
        switch (str) {
            case "line-left":
            case "start":
                return 0;
            case "center":
            case "middle":
                return 1;
            case "line-right":
            case "end":
                return 2;
            default:
                AbstractC0172u.m613h("WebvttCueParser", "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    /* JADX INFO: renamed from: v */
    private static void m2223v(String str, e eVar) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            eVar.f1916i = m2222u(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        eVar.f1915h = AbstractC0470h.m2244c(str);
    }

    /* JADX INFO: renamed from: w */
    private static int m2224w(String str) {
        str.getClass();
        switch (str) {
            case "center":
            case "middle":
                return 2;
            case "end":
                return 3;
            case "left":
                return 4;
            case "right":
                return 5;
            case "start":
                return 1;
            default:
                AbstractC0172u.m613h("WebvttCueParser", "Invalid alignment value: " + str);
                return 2;
        }
    }

    /* JADX INFO: renamed from: x */
    private static int m2225x(String str) {
        str.getClass();
        if (str.equals("lr")) {
            return 2;
        }
        if (str.equals("rl")) {
            return 1;
        }
        AbstractC0172u.m613h("WebvttCueParser", "Invalid 'vertical' value: " + str);
        return Integer.MIN_VALUE;
    }
}
