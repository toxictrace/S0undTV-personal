package p010B0;

import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: B0.q0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0168q0 {
    /* JADX INFO: renamed from: a */
    public static String m582a(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i8 = 0; i8 < attributeCount; i8++) {
            if (xmlPullParser.getAttributeName(i8).equals(str)) {
                return xmlPullParser.getAttributeValue(i8);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m583b(XmlPullParser xmlPullParser) {
        return xmlPullParser.getEventType() == 3;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m584c(XmlPullParser xmlPullParser, String str) {
        return m583b(xmlPullParser) && xmlPullParser.getName().equals(str);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m585d(XmlPullParser xmlPullParser) {
        return xmlPullParser.getEventType() == 2;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m586e(XmlPullParser xmlPullParser, String str) {
        return m585d(xmlPullParser) && xmlPullParser.getName().equals(str);
    }
}
