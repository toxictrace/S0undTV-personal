package p210X2;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: X2.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2804k implements InterfaceC2802i {

    /* JADX INFO: renamed from: c */
    private final Map f11769c;

    /* JADX INFO: renamed from: d */
    private volatile Map f11770d;

    /* JADX INFO: renamed from: X2.k$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: d */
        private static final String f11771d;

        /* JADX INFO: renamed from: e */
        private static final Map f11772e;

        /* JADX INFO: renamed from: a */
        private boolean f11773a = true;

        /* JADX INFO: renamed from: b */
        private Map f11774b = f11772e;

        /* JADX INFO: renamed from: c */
        private boolean f11775c = true;

        static {
            String strM13259b = m13259b();
            f11771d = strM13259b;
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(strM13259b)) {
                map.put("User-Agent", Collections.singletonList(new b(strM13259b)));
            }
            f11772e = Collections.unmodifiableMap(map);
        }

        /* JADX INFO: renamed from: b */
        static String m13259b() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb = new StringBuilder(property.length());
            for (int i8 = 0; i8 < length; i8++) {
                char cCharAt = property.charAt(i8);
                if ((cCharAt > 31 || cCharAt == '\t') && cCharAt < 127) {
                    sb.append(cCharAt);
                } else {
                    sb.append('?');
                }
            }
            return sb.toString();
        }

        /* JADX INFO: renamed from: a */
        public C2804k m13260a() {
            this.f11773a = true;
            return new C2804k(this.f11774b);
        }
    }

    /* JADX INFO: renamed from: X2.k$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b implements InterfaceC2803j {

        /* JADX INFO: renamed from: a */
        private final String f11776a;

        b(String str) {
            this.f11776a = str;
        }

        @Override // p210X2.InterfaceC2803j
        /* JADX INFO: renamed from: a */
        public String mo13256a() {
            return this.f11776a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f11776a.equals(((b) obj).f11776a);
            }
            return false;
        }

        public int hashCode() {
            return this.f11776a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f11776a + "'}";
        }
    }

    C2804k(Map map) {
        this.f11769c = Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: b */
    private String m13257b(List list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            String strMo13256a = ((InterfaceC2803j) list.get(i8)).mo13256a();
            if (!TextUtils.isEmpty(strMo13256a)) {
                sb.append(strMo13256a);
                if (i8 != list.size() - 1) {
                    sb.append(',');
                }
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    private Map m13258c() {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f11769c.entrySet()) {
            String strM13257b = m13257b((List) entry.getValue());
            if (!TextUtils.isEmpty(strM13257b)) {
                map.put((String) entry.getKey(), strM13257b);
            }
        }
        return map;
    }

    @Override // p210X2.InterfaceC2802i
    /* JADX INFO: renamed from: a */
    public Map mo13255a() {
        if (this.f11770d == null) {
            synchronized (this) {
                try {
                    if (this.f11770d == null) {
                        this.f11770d = Collections.unmodifiableMap(m13258c());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f11770d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C2804k) {
            return this.f11769c.equals(((C2804k) obj).f11769c);
        }
        return false;
    }

    public int hashCode() {
        return this.f11769c.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f11769c + '}';
    }
}
