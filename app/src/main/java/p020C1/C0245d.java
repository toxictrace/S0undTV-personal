package p020C1;

import android.text.Layout;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0153j;
import p010B0.AbstractC0168q0;
import p010B0.AbstractC0172u;
import p010B0.InterfaceC0157l;
import p086J4.AbstractC1303c;
import p086J4.AbstractC1315o;
import p446w1.AbstractC7668i;
import p446w1.AbstractC7678s;
import p446w1.C7672m;
import p446w1.InterfaceC7670k;
import p446w1.InterfaceC7679t;

/* JADX INFO: renamed from: C1.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0245d implements InterfaceC7679t {

    /* JADX INFO: renamed from: b */
    private static final Pattern f923b = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* JADX INFO: renamed from: c */
    private static final Pattern f924c = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* JADX INFO: renamed from: d */
    private static final Pattern f925d = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: e */
    static final Pattern f926e = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: f */
    static final Pattern f927f = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: g */
    private static final Pattern f928g = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");

    /* JADX INFO: renamed from: h */
    private static final Pattern f929h = Pattern.compile("^(\\d+) (\\d+)$");

    /* JADX INFO: renamed from: i */
    private static final a f930i = new a(30.0f, 1, 1);

    /* JADX INFO: renamed from: a */
    private final XmlPullParserFactory f931a;

    /* JADX INFO: renamed from: C1.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        final float f932a;

        /* JADX INFO: renamed from: b */
        final int f933b;

        /* JADX INFO: renamed from: c */
        final int f934c;

        a(float f9, int i8, int i9) {
            this.f932a = f9;
            this.f933b = i8;
            this.f934c = i9;
        }
    }

    /* JADX INFO: renamed from: C1.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        final int f935a;

        /* JADX INFO: renamed from: b */
        final int f936b;

        b(int i8, int i9) {
            this.f935a = i8;
            this.f936b = i9;
        }
    }

    public C0245d() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f931a = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e9) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e9);
        }
    }

    /* JADX INFO: renamed from: d */
    private static C0248g m995d(C0248g c0248g) {
        return c0248g == null ? new C0248g() : c0248g;
    }

    /* JADX INFO: renamed from: e */
    private static boolean m996e(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals("information");
    }

    /* JADX INFO: renamed from: f */
    private static Layout.Alignment m997f(String str) {
        String strM5596f = AbstractC1303c.m5596f(str);
        strM5596f.getClass();
        switch (strM5596f) {
            case "center":
                return Layout.Alignment.ALIGN_CENTER;
            case "end":
            case "right":
                return Layout.Alignment.ALIGN_OPPOSITE;
            case "left":
            case "start":
                return Layout.Alignment.ALIGN_NORMAL;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: g */
    private static int m998g(XmlPullParser xmlPullParser, int i8) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return i8;
        }
        Matcher matcher = f929h.matcher(attributeValue);
        if (!matcher.matches()) {
            AbstractC0172u.m613h("TtmlParser", "Ignoring malformed cell resolution: " + attributeValue);
            return i8;
        }
        boolean z8 = true;
        try {
            int i9 = Integer.parseInt((String) AbstractC1315o.m5662p(matcher.group(1)));
            int i10 = Integer.parseInt((String) AbstractC1315o.m5662p(matcher.group(2)));
            if (i9 == 0 || i10 == 0) {
                z8 = false;
            }
            AbstractC1315o.m5654h(z8, "Invalid cell resolution %s %s", i9, i10);
            return i10;
        } catch (NumberFormatException unused) {
            AbstractC0172u.m613h("TtmlParser", "Ignoring malformed cell resolution: " + attributeValue);
            return i8;
        }
    }

    /* JADX INFO: renamed from: h */
    private static void m999h(String str, C0248g c0248g) throws C7672m {
        Matcher matcher;
        String[] strArrM428s1 = AbstractC0144e0.m428s1(str, "\\s+");
        if (strArrM428s1.length == 1) {
            matcher = f925d.matcher(str);
        } else {
            if (strArrM428s1.length != 2) {
                throw new C7672m("Invalid number of entries for fontSize: " + strArrM428s1.length + ".");
            }
            matcher = f925d.matcher(strArrM428s1[1]);
            AbstractC0172u.m613h("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new C7672m("Invalid expression for fontSize: '" + str + "'.");
        }
        String str2 = (String) AbstractC1315o.m5662p(matcher.group(3));
        str2.getClass();
        switch (str2) {
            case "%":
                c0248g.m1021E(3);
                break;
            case "em":
                c0248g.m1021E(2);
                break;
            case "px":
                c0248g.m1021E(1);
                break;
            default:
                throw new C7672m("Invalid unit for fontSize: '" + str2 + "'.");
        }
        c0248g.m1020D(Float.parseFloat((String) AbstractC1315o.m5662p(matcher.group(1))));
    }

    /* JADX INFO: renamed from: i */
    private static a m1000i(XmlPullParser xmlPullParser) {
        float f9;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i8 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String[] strArrM428s1 = AbstractC0144e0.m428s1(attributeValue2, " ");
            AbstractC1315o.m5651e(strArrM428s1.length == 2, "frameRateMultiplier doesn't have 2 parts");
            f9 = Integer.parseInt(strArrM428s1[0]) / Integer.parseInt(strArrM428s1[1]);
        } else {
            f9 = 1.0f;
        }
        a aVar = f930i;
        int i9 = aVar.f933b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i9 = Integer.parseInt(attributeValue3);
        }
        int i10 = aVar.f934c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i10 = Integer.parseInt(attributeValue4);
        }
        return new a(i8 * f9, i9, i10);
    }

    /* JADX INFO: renamed from: j */
    private static Map m1001j(XmlPullParser xmlPullParser, Map map, int i8, b bVar, Map map2, Map map3) throws XmlPullParserException, IOException {
        do {
            xmlPullParser.next();
            if (AbstractC0168q0.m586e(xmlPullParser, "style")) {
                String strM582a = AbstractC0168q0.m582a(xmlPullParser, "style");
                C0248g c0248gM1006o = m1006o(xmlPullParser, new C0248g());
                if (strM582a != null) {
                    for (String str : m1007p(strM582a)) {
                        c0248gM1006o.m1034a((C0248g) map.get(str));
                    }
                }
                String strM1042i = c0248gM1006o.m1042i();
                if (strM1042i != null) {
                    map.put(strM1042i, c0248gM1006o);
                }
            } else if (AbstractC0168q0.m586e(xmlPullParser, "region")) {
                C0246e c0246eM1004m = m1004m(xmlPullParser, i8, bVar, map);
                if (c0246eM1004m != null) {
                    map2.put(c0246eM1004m.f937a, c0246eM1004m);
                }
            } else if (AbstractC0168q0.m586e(xmlPullParser, "metadata")) {
                m1002k(xmlPullParser, map3);
            }
        } while (!AbstractC0168q0.m584c(xmlPullParser, "head"));
        return map;
    }

    /* JADX INFO: renamed from: k */
    private static void m1002k(XmlPullParser xmlPullParser, Map map) throws XmlPullParserException, IOException {
        String strM582a;
        do {
            xmlPullParser.next();
            if (AbstractC0168q0.m586e(xmlPullParser, "image") && (strM582a = AbstractC0168q0.m582a(xmlPullParser, "id")) != null) {
                map.put(strM582a, xmlPullParser.nextText());
            }
        } while (!AbstractC0168q0.m584c(xmlPullParser, "metadata"));
    }

    /* JADX INFO: renamed from: l */
    private static C0244c m1003l(XmlPullParser xmlPullParser, C0244c c0244c, Map map, a aVar) throws C7672m {
        XmlPullParser xmlPullParser2 = xmlPullParser;
        int attributeCount = xmlPullParser2.getAttributeCount();
        String strSubstring = null;
        C0248g c0248gM1006o = m1006o(xmlPullParser2, null);
        long jM1008q = -9223372036854775807L;
        long jM1008q2 = -9223372036854775807L;
        long jM1008q3 = -9223372036854775807L;
        String[] strArr = null;
        String str = "";
        int i8 = 0;
        while (i8 < attributeCount) {
            String attributeName = xmlPullParser2.getAttributeName(i8);
            int i9 = attributeCount;
            String attributeValue = xmlPullParser2.getAttributeValue(i8);
            attributeName.getClass();
            switch (attributeName) {
                case "region":
                    if (map.containsKey(attributeValue)) {
                        str = attributeValue;
                        continue;
                    }
                    i8++;
                    xmlPullParser2 = xmlPullParser;
                    attributeCount = i9;
                    break;
                case "dur":
                    jM1008q3 = m1008q(attributeValue, aVar);
                    break;
                case "end":
                    jM1008q2 = m1008q(attributeValue, aVar);
                    break;
                case "begin":
                    jM1008q = m1008q(attributeValue, aVar);
                    break;
                case "style":
                    String[] strArrM1007p = m1007p(attributeValue);
                    if (strArrM1007p.length > 0) {
                        strArr = strArrM1007p;
                        break;
                    }
                    break;
                case "backgroundImage":
                    if (attributeValue.startsWith("#")) {
                        strSubstring = attributeValue.substring(1);
                        break;
                    }
                    break;
            }
            i8++;
            xmlPullParser2 = xmlPullParser;
            attributeCount = i9;
        }
        if (c0244c != null) {
            long j8 = c0244c.f913d;
            if (j8 != -9223372036854775807L) {
                jM1008q = jM1008q != -9223372036854775807L ? jM1008q + j8 : j8;
                if (jM1008q2 != -9223372036854775807L) {
                    jM1008q2 += j8;
                }
            }
        }
        long j9 = jM1008q;
        if (jM1008q2 == -9223372036854775807L) {
            if (jM1008q3 != -9223372036854775807L) {
                jM1008q2 = j9 + jM1008q3;
            } else if (c0244c != null) {
                long j10 = c0244c.f914e;
                if (j10 != -9223372036854775807L) {
                    jM1008q2 = j10;
                }
            }
        }
        return C0244c.m980c(xmlPullParser.getName(), j9, jM1008q2, c0248gM1006o, strArr, str, strSubstring, c0244c);
    }

    /* JADX WARN: Code duplicated, block: B:76:0x0213  */
    /* JADX WARN: Code duplicated, block: B:97:0x025b  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: m */
    private static C0246e m1004m(XmlPullParser xmlPullParser, int i8, b bVar, Map map) {
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        int i9;
        float f15;
        String strM582a;
        C0248g c0248g;
        float f16;
        String strM582a2;
        C0248g c0248g2;
        String strM582a3;
        C0248g c0248g3;
        String strM582a4 = AbstractC0168q0.m582a(xmlPullParser, "id");
        if (strM582a4 == null) {
            return null;
        }
        String strM582a5 = AbstractC0168q0.m582a(xmlPullParser, "origin");
        if (strM582a5 == null && (strM582a3 = AbstractC0168q0.m582a(xmlPullParser, "style")) != null && (c0248g3 = (C0248g) map.get(strM582a3)) != null) {
            strM582a5 = c0248g3.m1044k();
        }
        int i10 = 2;
        if (strM582a5 != null) {
            Matcher matcher = f927f.matcher(strM582a5);
            Matcher matcher2 = f928g.matcher(strM582a5);
            if (matcher.matches()) {
                try {
                    f10 = Float.parseFloat((String) AbstractC1315o.m5662p(matcher.group(1))) / 100.0f;
                    f9 = Float.parseFloat((String) AbstractC1315o.m5662p(matcher.group(2))) / 100.0f;
                } catch (NumberFormatException unused) {
                    AbstractC0172u.m613h("TtmlParser", "Ignoring region with malformed origin: " + strM582a5);
                    return null;
                }
            } else {
                if (!matcher2.matches()) {
                    AbstractC0172u.m613h("TtmlParser", "Ignoring region with unsupported origin: " + strM582a5);
                    return null;
                }
                if (bVar == null) {
                    AbstractC0172u.m613h("TtmlParser", "Ignoring region with missing tts:extent: " + strM582a5);
                    return null;
                }
                try {
                    int i11 = Integer.parseInt((String) AbstractC1315o.m5662p(matcher2.group(1)));
                    int i12 = Integer.parseInt((String) AbstractC1315o.m5662p(matcher2.group(2)));
                    float f17 = i11 / bVar.f935a;
                    float f18 = i12 / bVar.f936b;
                    f10 = f17;
                    f9 = f18;
                } catch (NumberFormatException unused2) {
                    AbstractC0172u.m613h("TtmlParser", "Ignoring region with malformed origin: " + strM582a5);
                    return null;
                }
            }
        } else {
            f9 = 0.0f;
            f10 = 0.0f;
        }
        String strM582a6 = AbstractC0168q0.m582a(xmlPullParser, "extent");
        if (strM582a6 == null && (strM582a2 = AbstractC0168q0.m582a(xmlPullParser, "style")) != null && (c0248g2 = (C0248g) map.get(strM582a2)) != null) {
            strM582a6 = c0248g2.m1037d();
        }
        if (strM582a6 != null) {
            Matcher matcher3 = f927f.matcher(strM582a6);
            Matcher matcher4 = f928g.matcher(strM582a6);
            f11 = 1.0f;
            if (matcher3.matches()) {
                try {
                    f12 = Float.parseFloat((String) AbstractC1315o.m5662p(matcher3.group(1))) / 100.0f;
                    f16 = Float.parseFloat((String) AbstractC1315o.m5662p(matcher3.group(2))) / 100.0f;
                } catch (NumberFormatException unused3) {
                    AbstractC0172u.m613h("TtmlParser", "Ignoring region with malformed extent: " + strM582a5);
                    return null;
                }
            } else {
                if (!matcher4.matches()) {
                    AbstractC0172u.m613h("TtmlParser", "Ignoring region with unsupported extent: " + strM582a5);
                    return null;
                }
                if (bVar == null) {
                    AbstractC0172u.m613h("TtmlParser", "Ignoring region with missing tts:extent: " + strM582a5);
                    return null;
                }
                try {
                    int i13 = Integer.parseInt((String) AbstractC1315o.m5662p(matcher4.group(1)));
                    int i14 = Integer.parseInt((String) AbstractC1315o.m5662p(matcher4.group(2)));
                    float f19 = i13 / bVar.f935a;
                    f16 = i14 / bVar.f936b;
                    f12 = f19;
                } catch (NumberFormatException unused4) {
                    AbstractC0172u.m613h("TtmlParser", "Ignoring region with malformed extent: " + strM582a5);
                    return null;
                }
            }
            f13 = f16;
        } else {
            f11 = 1.0f;
            f12 = 1.0f;
            f13 = 1.0f;
        }
        String strM582a7 = AbstractC0168q0.m582a(xmlPullParser, "displayAlign");
        if (strM582a7 == null && (strM582a = AbstractC0168q0.m582a(xmlPullParser, "style")) != null && (c0248g = (C0248g) map.get(strM582a)) != null) {
            strM582a7 = c0248g.m1036c();
        }
        int i15 = 0;
        if (strM582a7 != null) {
            String strM5596f = AbstractC1303c.m5596f(strM582a7);
            strM5596f.getClass();
            if (strM5596f.equals("center")) {
                f15 = f9 + (f13 / 2.0f);
                i10 = 1;
            } else if (strM5596f.equals("after")) {
                f15 = f9 + f13;
            } else {
                i8 = i8;
                i10 = 2;
                f14 = f9;
                i10 = 0;
            }
            f14 = f15;
        } else {
            i8 = i8;
            i10 = 2;
            f14 = f9;
            i10 = 0;
        }
        float f20 = f11 / i8;
        String strM582a8 = AbstractC0168q0.m582a(xmlPullParser, "writingMode");
        if (strM582a8 != null) {
            String strM5596f2 = AbstractC1303c.m5596f(strM582a8);
            strM5596f2.getClass();
            switch (strM5596f2.hashCode()) {
                case 3694:
                    if (!strM5596f2.equals("tb")) {
                        i15 = -1;
                    }
                    break;
                case 3553396:
                    i15 = !strM5596f2.equals("tblr") ? -1 : 1;
                    break;
                case 3553576:
                    i15 = !strM5596f2.equals("tbrl") ? -1 : i10;
                    break;
                default:
                    i15 = -1;
                    break;
            }
            switch (i15) {
                case 0:
                case 1:
                    i9 = i10;
                    break;
                case 2:
                    i9 = 1;
                    break;
                default:
                    i9 = Integer.MIN_VALUE;
                    break;
            }
        } else {
            i9 = Integer.MIN_VALUE;
        }
        return new C0246e(strM582a4, f10, f14, 0, i10, f12, f13, 1, f20, i9);
    }

    /* JADX INFO: renamed from: n */
    private static float m1005n(String str) {
        Matcher matcher = f926e.matcher(str);
        if (!matcher.matches()) {
            AbstractC0172u.m613h("TtmlParser", "Invalid value for shear: " + str);
            return Float.MAX_VALUE;
        }
        try {
            return Math.min(100.0f, Math.max(-100.0f, Float.parseFloat((String) AbstractC1315o.m5662p(matcher.group(1)))));
        } catch (NumberFormatException e9) {
            AbstractC0172u.m614i("TtmlParser", "Failed to parse shear: " + str, e9);
            return Float.MAX_VALUE;
        }
    }

    /* JADX INFO: renamed from: o */
    private static C0248g m1006o(XmlPullParser xmlPullParser, C0248g c0248g) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i8 = 0; i8 < attributeCount; i8++) {
            String attributeValue = xmlPullParser.getAttributeValue(i8);
            String attributeName = xmlPullParser.getAttributeName(i8);
            attributeName.getClass();
            switch (attributeName) {
                case "fontStyle":
                    c0248g = m995d(c0248g).m1023G("italic".equalsIgnoreCase(attributeValue));
                    break;
                case "extent":
                    c0248g = m995d(c0248g).m1017A(attributeValue);
                    break;
                case "fontFamily":
                    c0248g = m995d(c0248g).m1019C(attributeValue);
                    break;
                case "textAlign":
                    c0248g = m995d(c0248g).m1030N(m997f(attributeValue));
                    break;
                case "origin":
                    c0248g = m995d(c0248g).m1026J(attributeValue);
                    break;
                case "textDecoration":
                    String strM5596f = AbstractC1303c.m5596f(attributeValue);
                    strM5596f.getClass();
                    switch (strM5596f) {
                        case "nounderline":
                            c0248g = m995d(c0248g).m1033Q(false);
                            break;
                        case "underline":
                            c0248g = m995d(c0248g).m1033Q(true);
                            break;
                        case "nolinethrough":
                            c0248g = m995d(c0248g).m1024H(false);
                            break;
                        case "linethrough":
                            c0248g = m995d(c0248g).m1024H(true);
                            break;
                    }
                    break;
                case "fontWeight":
                    c0248g = m995d(c0248g).m1057y("bold".equalsIgnoreCase(attributeValue));
                    break;
                case "id":
                    if (!"style".equals(xmlPullParser.getName())) {
                        break;
                    } else {
                        c0248g = m995d(c0248g).m1022F(attributeValue);
                        break;
                    }
                    break;
                case "ruby":
                    String strM5596f2 = AbstractC1303c.m5596f(attributeValue);
                    strM5596f2.getClass();
                    switch (strM5596f2) {
                        case "baseContainer":
                        case "base":
                            c0248g = m995d(c0248g).m1028L(2);
                            break;
                        case "container":
                            c0248g = m995d(c0248g).m1028L(1);
                            break;
                        case "delimiter":
                            c0248g = m995d(c0248g).m1028L(4);
                            break;
                        case "textContainer":
                        case "text":
                            c0248g = m995d(c0248g).m1028L(3);
                            break;
                    }
                    break;
                case "color":
                    c0248g = m995d(c0248g);
                    try {
                        c0248g.m1018B(AbstractC0153j.m504c(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused) {
                        AbstractC0172u.m613h("TtmlParser", "Failed parsing color value: " + attributeValue);
                        break;
                    }
                    break;
                case "shear":
                    c0248g = m995d(c0248g).m1029M(m1005n(attributeValue));
                    break;
                case "textCombine":
                    String strM5596f3 = AbstractC1303c.m5596f(attributeValue);
                    strM5596f3.getClass();
                    if (!strM5596f3.equals("all")) {
                        if (strM5596f3.equals("none")) {
                            c0248g = m995d(c0248g).m1031O(false);
                        }
                        break;
                    } else {
                        c0248g = m995d(c0248g).m1031O(true);
                        break;
                    }
                    break;
                case "fontSize":
                    try {
                        c0248g = m995d(c0248g);
                        m999h(attributeValue, c0248g);
                        break;
                    } catch (C7672m unused2) {
                        AbstractC0172u.m613h("TtmlParser", "Failed parsing fontSize value: " + attributeValue);
                        break;
                    }
                    break;
                case "textEmphasis":
                    c0248g = m995d(c0248g).m1032P(C0243b.m977a(attributeValue));
                    break;
                case "rubyPosition":
                    String strM5596f4 = AbstractC1303c.m5596f(attributeValue);
                    strM5596f4.getClass();
                    if (!strM5596f4.equals("before")) {
                        if (strM5596f4.equals("after")) {
                            c0248g = m995d(c0248g).m1027K(2);
                        }
                        break;
                    } else {
                        c0248g = m995d(c0248g).m1027K(1);
                        break;
                    }
                    break;
                case "backgroundColor":
                    c0248g = m995d(c0248g);
                    try {
                        c0248g.m1056x(AbstractC0153j.m504c(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused3) {
                        AbstractC0172u.m613h("TtmlParser", "Failed parsing background value: " + attributeValue);
                        break;
                    }
                    break;
                case "displayAlign":
                    c0248g = m995d(c0248g).m1058z(attributeValue);
                    break;
                case "multiRowAlign":
                    c0248g = m995d(c0248g).m1025I(m997f(attributeValue));
                    break;
            }
        }
        return c0248g;
    }

    /* JADX INFO: renamed from: p */
    private static String[] m1007p(String str) {
        String strTrim = str.trim();
        return strTrim.isEmpty() ? new String[0] : AbstractC0144e0.m428s1(strTrim, "\\s+");
    }

    /* JADX INFO: renamed from: q */
    private static long m1008q(String str, a aVar) throws C7672m {
        double d9;
        double d10;
        Matcher matcher = f923b.matcher(str);
        if (matcher.matches()) {
            double d11 = (Long.parseLong((String) AbstractC1315o.m5662p(matcher.group(1))) * 3600) + (Long.parseLong((String) AbstractC1315o.m5662p(matcher.group(2))) * 60) + Long.parseLong((String) AbstractC1315o.m5662p(matcher.group(3)));
            String strGroup = matcher.group(4);
            double d12 = d11 + (strGroup != null ? Double.parseDouble(strGroup) : 0.0d);
            String strGroup2 = matcher.group(5);
            double d13 = d12 + (strGroup2 != null ? Long.parseLong(strGroup2) / aVar.f932a : 0.0d);
            String strGroup3 = matcher.group(6);
            return (long) ((d13 + (strGroup3 != null ? (Long.parseLong(strGroup3) / ((double) aVar.f933b)) / ((double) aVar.f932a) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = f924c.matcher(str);
        if (!matcher2.matches()) {
            throw new C7672m("Malformed time expression: " + str);
        }
        double d14 = Double.parseDouble((String) AbstractC1315o.m5662p(matcher2.group(1)));
        String str2 = (String) AbstractC1315o.m5662p(matcher2.group(2));
        str2.getClass();
        switch (str2) {
            case "f":
                d9 = aVar.f932a;
                d14 /= d9;
                return (long) (d14 * 1000000.0d);
            case "h":
                d10 = 3600.0d;
                break;
            case "m":
                d10 = 60.0d;
                break;
            case "t":
                d9 = aVar.f934c;
                d14 /= d9;
                return (long) (d14 * 1000000.0d);
            case "ms":
                d9 = 1000.0d;
                d14 /= d9;
                return (long) (d14 * 1000000.0d);
            default:
                return (long) (d14 * 1000000.0d);
        }
        d14 *= d10;
        return (long) (d14 * 1000000.0d);
    }

    /* JADX INFO: renamed from: r */
    private static b m1009r(XmlPullParser xmlPullParser) {
        String strM582a = AbstractC0168q0.m582a(xmlPullParser, "extent");
        if (strM582a == null) {
            return null;
        }
        Matcher matcher = f928g.matcher(strM582a);
        if (!matcher.matches()) {
            AbstractC0172u.m613h("TtmlParser", "Ignoring non-pixel tts extent: " + strM582a);
            return null;
        }
        try {
            return new b(Integer.parseInt((String) AbstractC1315o.m5662p(matcher.group(1))), Integer.parseInt((String) AbstractC1315o.m5662p(matcher.group(2))));
        } catch (NumberFormatException unused) {
            AbstractC0172u.m613h("TtmlParser", "Ignoring malformed tts extent: " + strM582a);
            return null;
        }
    }

    @Override // p446w1.InterfaceC7679t
    /* JADX INFO: renamed from: a */
    public InterfaceC7670k mo51a(byte[] bArr, int i8, int i9) {
        char c9;
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f931a.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new C0246e(""));
            C0249h c0249h = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i8, i9), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            int i10 = 0;
            int iM998g = 15;
            a aVarM1000i = f930i;
            b bVarM1009r = null;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                C0244c c0244c = (C0244c) arrayDeque.peek();
                if (i10 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            aVarM1000i = m1000i(xmlPullParserNewPullParser);
                            c9 = 15;
                            iM998g = m998g(xmlPullParserNewPullParser, 15);
                            bVarM1009r = m1009r(xmlPullParserNewPullParser);
                        } else {
                            c9 = 15;
                        }
                        a aVar = aVarM1000i;
                        b bVar = bVarM1009r;
                        int i11 = iM998g;
                        if (m996e(name)) {
                            if ("head".equals(name)) {
                                m1001j(xmlPullParserNewPullParser, map, i11, bVar, map2, map3);
                            } else {
                                try {
                                    C0244c c0244cM1003l = m1003l(xmlPullParserNewPullParser, c0244c, map2, aVar);
                                    arrayDeque.push(c0244cM1003l);
                                    if (c0244c != null) {
                                        c0244c.m988a(c0244cM1003l);
                                    }
                                } catch (C7672m e9) {
                                    AbstractC0172u.m614i("TtmlParser", "Suppressing parser error", e9);
                                    i10++;
                                }
                            }
                            iM998g = i11;
                            bVarM1009r = bVar;
                            aVarM1000i = aVar;
                        } else {
                            AbstractC0172u.m611f("TtmlParser", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                        }
                        i10++;
                        iM998g = i11;
                        bVarM1009r = bVar;
                        aVarM1000i = aVar;
                    } else {
                        c9 = 15;
                        if (eventType == 4) {
                            ((C0244c) AbstractC1315o.m5662p(c0244c)).m988a(C0244c.m981d(xmlPullParserNewPullParser.getText()));
                        } else if (eventType == 3) {
                            if (xmlPullParserNewPullParser.getName().equals("tt")) {
                                c0249h = new C0249h((C0244c) AbstractC1315o.m5662p((C0244c) arrayDeque.peek()), map, map2, map3);
                            }
                            arrayDeque.pop();
                        }
                    }
                } else if (eventType == 2) {
                    i10++;
                } else if (eventType == 3) {
                    i10--;
                }
                xmlPullParserNewPullParser.next();
            }
            return (InterfaceC7670k) AbstractC1315o.m5662p(c0249h);
        } catch (IOException e10) {
            throw new IllegalStateException("Unexpected error when reading input.", e10);
        } catch (XmlPullParserException e11) {
            throw new IllegalStateException("Unable to decode source", e11);
        }
    }

    @Override // p446w1.InterfaceC7679t
    /* JADX INFO: renamed from: b */
    public void mo52b(byte[] bArr, int i8, int i9, InterfaceC7679t.b bVar, InterfaceC0157l interfaceC0157l) {
        AbstractC7668i.m35338c(mo51a(bArr, i8, i9), bVar, interfaceC0157l);
    }

    @Override // p446w1.InterfaceC7679t
    /* JADX INFO: renamed from: c */
    public int mo53c() {
        return 1;
    }

    @Override // p446w1.InterfaceC7679t
    public /* synthetic */ void reset() {
        AbstractC7678s.m35356b(this);
    }
}
