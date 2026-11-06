package p045F;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p009B.AbstractC0109c;
import p108M.C1588f;

/* JADX INFO: renamed from: F.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0443h {

    /* JADX INFO: renamed from: F.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
    }

    /* JADX INFO: renamed from: F.h$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b implements a {

        /* JADX INFO: renamed from: a */
        private final c[] f1790a;

        public b(c[] cVarArr) {
            this.f1790a = cVarArr;
        }

        /* JADX INFO: renamed from: a */
        public c[] m2043a() {
            return this.f1790a;
        }
    }

    /* JADX INFO: renamed from: F.h$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c {

        /* JADX INFO: renamed from: a */
        private final String f1791a;

        /* JADX INFO: renamed from: b */
        private final int f1792b;

        /* JADX INFO: renamed from: c */
        private final boolean f1793c;

        /* JADX INFO: renamed from: d */
        private final String f1794d;

        /* JADX INFO: renamed from: e */
        private final int f1795e;

        /* JADX INFO: renamed from: f */
        private final int f1796f;

        public c(String str, int i8, boolean z8, String str2, int i9, int i10) {
            this.f1791a = str;
            this.f1792b = i8;
            this.f1793c = z8;
            this.f1794d = str2;
            this.f1795e = i9;
            this.f1796f = i10;
        }

        /* JADX INFO: renamed from: a */
        public String m2044a() {
            return this.f1791a;
        }

        /* JADX INFO: renamed from: b */
        public int m2045b() {
            return this.f1796f;
        }

        /* JADX INFO: renamed from: c */
        public int m2046c() {
            return this.f1795e;
        }

        /* JADX INFO: renamed from: d */
        public String m2047d() {
            return this.f1794d;
        }

        /* JADX INFO: renamed from: e */
        public int m2048e() {
            return this.f1792b;
        }

        /* JADX INFO: renamed from: f */
        public boolean m2049f() {
            return this.f1793c;
        }
    }

    /* JADX INFO: renamed from: F.h$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class d implements a {

        /* JADX INFO: renamed from: a */
        private final List f1797a;

        /* JADX INFO: renamed from: b */
        private final int f1798b;

        /* JADX INFO: renamed from: c */
        private final int f1799c;

        /* JADX INFO: renamed from: d */
        private final String f1800d;

        public d(List list, int i8, int i9, String str) {
            this.f1797a = list;
            this.f1799c = i8;
            this.f1798b = i9;
            this.f1800d = str;
        }

        /* JADX INFO: renamed from: a */
        public int m2050a() {
            return this.f1799c;
        }

        /* JADX INFO: renamed from: b */
        public List m2051b() {
            return this.f1797a;
        }

        /* JADX INFO: renamed from: c */
        public String m2052c() {
            return this.f1800d;
        }

        /* JADX INFO: renamed from: d */
        public int m2053d() {
            return this.f1798b;
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m2034a(TypedArray typedArray, int i8) {
        return typedArray.getType(i8);
    }

    /* JADX INFO: renamed from: b */
    public static a m2035b(XmlPullParser xmlPullParser, Resources resources) {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return m2038e(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX INFO: renamed from: c */
    public static List m2036c(Resources resources, int i8) {
        if (i8 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i8);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (m2034a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i9 = 0; i9 < typedArrayObtainTypedArray.length(); i9++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i9, 0);
                    if (resourceId != 0) {
                        arrayList.add(m2042i(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(m2042i(resources.getStringArray(i8)));
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    /* JADX INFO: renamed from: d */
    private static C1588f m2037d(XmlPullParser xmlPullParser, Resources resources, String str, String str2, List list) throws Exception {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), AbstractC0109c.f332B);
        try {
            String string = typedArrayObtainAttributes.getString(AbstractC0109c.f333C);
            String string2 = typedArrayObtainAttributes.getString(AbstractC0109c.f334D);
            String string3 = typedArrayObtainAttributes.getString(AbstractC0109c.f335E);
            if (string == null) {
                throw new XmlPullParserException("query attribute must be set in fallback element");
            }
            while (xmlPullParser.next() != 3) {
                m2041h(xmlPullParser);
            }
            C1588f c1588f = new C1588f(str, str2, string, list, string2, string3);
            AbstractC0440e.m2031a(typedArrayObtainAttributes);
            return c1588f;
        } catch (Throwable th) {
            if (typedArrayObtainAttributes == null) {
                throw th;
            }
            try {
                AbstractC0440e.m2031a(typedArrayObtainAttributes);
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private static a m2038e(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return m2039f(xmlPullParser, resources);
        }
        m2041h(xmlPullParser);
        return null;
    }

    /* JADX INFO: renamed from: f */
    private static a m2039f(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), AbstractC0109c.f359h);
        String string = typedArrayObtainAttributes.getString(AbstractC0109c.f360i);
        String string2 = typedArrayObtainAttributes.getString(AbstractC0109c.f365n);
        String string3 = typedArrayObtainAttributes.getString(AbstractC0109c.f366o);
        String string4 = typedArrayObtainAttributes.getString(AbstractC0109c.f362k);
        int resourceId = typedArrayObtainAttributes.getResourceId(AbstractC0109c.f361j, 0);
        int integer = typedArrayObtainAttributes.getInteger(AbstractC0109c.f363l, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(AbstractC0109c.f364m, 500);
        String string5 = typedArrayObtainAttributes.getString(AbstractC0109c.f367p);
        typedArrayObtainAttributes.recycle();
        if (string == null || string2 == null) {
            ArrayList arrayList = new ArrayList();
            while (xmlPullParser.next() != 3) {
                if (xmlPullParser.getEventType() == 2) {
                    if (xmlPullParser.getName().equals("font")) {
                        arrayList.add(m2040g(xmlPullParser, resources));
                    } else {
                        m2041h(xmlPullParser);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return new b((c[]) arrayList.toArray(new c[0]));
        }
        List listM2036c = m2036c(resources, resourceId);
        ArrayList arrayList2 = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("fallback")) {
                    arrayList2.add(m2037d(xmlPullParser, resources, string, string2, listM2036c));
                } else {
                    m2041h(xmlPullParser);
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            return new d(arrayList2, integer, integer2, string5);
        }
        if (string3 == null) {
            throw new IllegalArgumentException("The provider font XML requires query attribute or fallback children.");
        }
        arrayList2.add(new C1588f(string, string2, string3, listM2036c, null, null));
        if (string4 != null) {
            arrayList2.add(new C1588f(string, string2, string4, listM2036c, null, null));
        }
        return new d(arrayList2, integer, integer2, string5);
    }

    /* JADX INFO: renamed from: g */
    private static c m2040g(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), AbstractC0109c.f368q);
        int i8 = typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(AbstractC0109c.f377z) ? AbstractC0109c.f377z : AbstractC0109c.f370s, 400);
        boolean z8 = 1 == typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(AbstractC0109c.f375x) ? AbstractC0109c.f375x : AbstractC0109c.f371t, 0);
        int i9 = typedArrayObtainAttributes.hasValue(AbstractC0109c.f331A) ? AbstractC0109c.f331A : AbstractC0109c.f372u;
        String string = typedArrayObtainAttributes.getString(typedArrayObtainAttributes.hasValue(AbstractC0109c.f376y) ? AbstractC0109c.f376y : AbstractC0109c.f373v);
        int i10 = typedArrayObtainAttributes.getInt(i9, 0);
        int i11 = typedArrayObtainAttributes.hasValue(AbstractC0109c.f374w) ? AbstractC0109c.f374w : AbstractC0109c.f369r;
        int resourceId = typedArrayObtainAttributes.getResourceId(i11, 0);
        String string2 = typedArrayObtainAttributes.getString(i11);
        typedArrayObtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            m2041h(xmlPullParser);
        }
        return new c(string2, i8, z8, string, i10, resourceId);
    }

    /* JADX INFO: renamed from: h */
    private static void m2041h(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i8 = 1;
        while (i8 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i8++;
            } else if (next == 3) {
                i8--;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private static List m2042i(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }
}
