package p089J7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import p098K7.AbstractC1486g;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p305g7.C6217E;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: J7.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1368z implements Iterable {

    /* JADX INFO: renamed from: o */
    public static final b f5673o = new b(null);

    /* JADX INFO: renamed from: p */
    public static final C1368z f5674p = new C1368z(new String[0]);

    /* JADX INFO: renamed from: n */
    private final String[] f5675n;

    /* JADX INFO: renamed from: J7.z$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final List f5676a = new ArrayList(20);

        /* JADX INFO: renamed from: a */
        public final a m6183a(String str, String str2) {
            AbstractC6232n.m31003e(str, "name");
            AbstractC6232n.m31003e(str2, "value");
            return AbstractC1486g.m6882b(this, str, str2);
        }

        /* JADX INFO: renamed from: b */
        public final a m6184b(String str) {
            AbstractC6232n.m31003e(str, "line");
            int iE0 = AbstractC6817n.m32539e0(str, ':', 1, false, 4, null);
            if (iE0 != -1) {
                String strSubstring = str.substring(0, iE0);
                AbstractC6232n.m31002d(strSubstring, "substring(...)");
                String strSubstring2 = str.substring(iE0 + 1);
                AbstractC6232n.m31002d(strSubstring2, "substring(...)");
                m6185c(strSubstring, strSubstring2);
                return this;
            }
            if (str.charAt(0) != ':') {
                m6185c("", str);
                return this;
            }
            String strSubstring3 = str.substring(1);
            AbstractC6232n.m31002d(strSubstring3, "substring(...)");
            m6185c("", strSubstring3);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final a m6185c(String str, String str2) {
            AbstractC6232n.m31003e(str, "name");
            AbstractC6232n.m31003e(str2, "value");
            return AbstractC1486g.m6883c(this, str, str2);
        }

        /* JADX INFO: renamed from: d */
        public final C1368z m6186d() {
            return AbstractC1486g.m6884d(this);
        }

        /* JADX INFO: renamed from: e */
        public final String m6187e(String str) {
            AbstractC6232n.m31003e(str, "name");
            return AbstractC1486g.m6886f(this, str);
        }

        /* JADX INFO: renamed from: f */
        public final List m6188f() {
            return this.f5676a;
        }

        /* JADX INFO: renamed from: g */
        public final a m6189g(String str) {
            AbstractC6232n.m31003e(str, "name");
            return AbstractC1486g.m6893m(this, str);
        }

        /* JADX INFO: renamed from: h */
        public final a m6190h(String str, String str2) {
            AbstractC6232n.m31003e(str, "name");
            AbstractC6232n.m31003e(str2, "value");
            return AbstractC1486g.m6894n(this, str, str2);
        }
    }

    /* JADX INFO: renamed from: J7.z$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C1368z m6191a(String... strArr) {
            AbstractC6232n.m31003e(strArr, "namesAndValues");
            return AbstractC1486g.m6889i((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        private b() {
        }
    }

    public C1368z(String[] strArr) {
        AbstractC6232n.m31003e(strArr, "namesAndValues");
        this.f5675n = strArr;
    }

    /* JADX INFO: renamed from: b */
    public final String m6176b(String str) {
        AbstractC6232n.m31003e(str, "name");
        return AbstractC1486g.m6888h(this.f5675n, str);
    }

    /* JADX INFO: renamed from: d */
    public final String[] m6177d() {
        return this.f5675n;
    }

    /* JADX INFO: renamed from: e */
    public final String m6178e(int i8) {
        return AbstractC1486g.m6891k(this, i8);
    }

    public boolean equals(Object obj) {
        return AbstractC1486g.m6885e(this, obj);
    }

    /* JADX INFO: renamed from: f */
    public final a m6179f() {
        return AbstractC1486g.m6892l(this);
    }

    public int hashCode() {
        return AbstractC1486g.m6887g(this);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return AbstractC1486g.m6890j(this);
    }

    /* JADX INFO: renamed from: l */
    public final Map m6180l() {
        TreeMap treeMap = new TreeMap(AbstractC6817n.m32623D(C6217E.f27852a));
        int size = size();
        for (int i8 = 0; i8 < size; i8++) {
            String strM6178e = m6178e(i8);
            Locale locale = Locale.US;
            AbstractC6232n.m31002d(locale, "US");
            String lowerCase = strM6178e.toLowerCase(locale);
            AbstractC6232n.m31002d(lowerCase, "toLowerCase(...)");
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(m6181m(i8));
        }
        return treeMap;
    }

    /* JADX INFO: renamed from: m */
    public final String m6181m(int i8) {
        return AbstractC1486g.m6896p(this, i8);
    }

    /* JADX INFO: renamed from: n */
    public final List m6182n(String str) {
        AbstractC6232n.m31003e(str, "name");
        return AbstractC1486g.m6897q(this, str);
    }

    public final int size() {
        return this.f5675n.length / 2;
    }

    public String toString() {
        return AbstractC1486g.m6895o(this);
    }
}
