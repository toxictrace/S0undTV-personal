package p309h1;

import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p010B0.AbstractC0168q0;
import p010B0.AbstractC0172u;
import p095K4.AbstractC1451w;
import p463y0.C7849G;

/* JADX INFO: renamed from: h1.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC6255d {

    /* JADX INFO: renamed from: a */
    private static final String[] f28001a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* JADX INFO: renamed from: b */
    private static final String[] f28002b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* JADX INFO: renamed from: c */
    private static final String[] f28003c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX INFO: renamed from: a */
    public static boolean m31105a(String str) {
        if (str == null) {
            return false;
        }
        for (String str2 : f28001a) {
            if (str.contains(str2 + "=\"1\"")) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static C6254c m31106b(String str) {
        try {
            return m31107c(str);
        } catch (NumberFormatException | XmlPullParserException | C7849G unused) {
            AbstractC0172u.m613h("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private static C6254c m31107c(String str) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!AbstractC0168q0.m586e(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw C7849G.m36770a("Couldn't find xmp metadata", null);
        }
        AbstractC1451w abstractC1451wM6715B = AbstractC1451w.m6715B();
        long jM31110f = -9223372036854775807L;
        do {
            xmlPullParserNewPullParser.next();
            if (AbstractC0168q0.m586e(xmlPullParserNewPullParser, "rdf:Description")) {
                if (!m31109e(xmlPullParserNewPullParser)) {
                    return null;
                }
                jM31110f = m31110f(xmlPullParserNewPullParser);
                abstractC1451wM6715B = m31108d(xmlPullParserNewPullParser);
            } else if (AbstractC0168q0.m586e(xmlPullParserNewPullParser, "Container:Directory")) {
                abstractC1451wM6715B = m31111g(xmlPullParserNewPullParser, "Container", "Item");
            } else if (AbstractC0168q0.m586e(xmlPullParserNewPullParser, "GContainer:Directory")) {
                abstractC1451wM6715B = m31111g(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!AbstractC0168q0.m584c(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (abstractC1451wM6715B.isEmpty()) {
            return null;
        }
        return new C6254c(jM31110f, abstractC1451wM6715B);
    }

    /* JADX INFO: renamed from: d */
    private static AbstractC1451w m31108d(XmlPullParser xmlPullParser) {
        for (String str : f28003c) {
            String strM582a = AbstractC0168q0.m582a(xmlPullParser, str);
            if (strM582a != null) {
                return AbstractC1451w.m6717D(new C6254c.a("image/jpeg", "Primary", 0L, 0L), new C6254c.a("video/mp4", "MotionPhoto", Long.parseLong(strM582a), 0L));
            }
        }
        return AbstractC1451w.m6715B();
    }

    /* JADX INFO: renamed from: e */
    private static boolean m31109e(XmlPullParser xmlPullParser) {
        for (String str : f28001a) {
            String strM582a = AbstractC0168q0.m582a(xmlPullParser, str);
            if (strM582a != null) {
                return Integer.parseInt(strM582a) == 1;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    private static long m31110f(XmlPullParser xmlPullParser) {
        for (String str : f28002b) {
            String strM582a = AbstractC0168q0.m582a(xmlPullParser, str);
            if (strM582a != null) {
                long j8 = Long.parseLong(strM582a);
                if (j8 == -1) {
                    return -9223372036854775807L;
                }
                return j8;
            }
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: g */
    private static AbstractC1451w m31111g(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        AbstractC1451w.a aVarM6726u = AbstractC1451w.m6726u();
        String str3 = str + ":Item";
        String str4 = str + ":Directory";
        do {
            xmlPullParser.next();
            if (AbstractC0168q0.m586e(xmlPullParser, str3)) {
                String strM582a = AbstractC0168q0.m582a(xmlPullParser, str2 + ":Mime");
                String strM582a2 = AbstractC0168q0.m582a(xmlPullParser, str2 + ":Semantic");
                String strM582a3 = AbstractC0168q0.m582a(xmlPullParser, str2 + ":Length");
                String strM582a4 = AbstractC0168q0.m582a(xmlPullParser, str2 + ":Padding");
                if (strM582a == null || strM582a2 == null) {
                    return AbstractC1451w.m6715B();
                }
                aVarM6726u.mo6354a(new C6254c.a(strM582a, strM582a2, strM582a3 != null ? Long.parseLong(strM582a3) : 0L, strM582a4 != null ? Long.parseLong(strM582a4) : 0L));
            }
        } while (!AbstractC0168q0.m584c(xmlPullParser, str4));
        return aVarM6726u.m6738k();
    }
}
