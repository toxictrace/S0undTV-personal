package p089J7;

import java.nio.charset.Charset;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import p305g7.AbstractC6232n;
import p379o7.C6807d;

/* JADX INFO: renamed from: J7.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1351i {

    /* JADX INFO: renamed from: a */
    private final String f5480a;

    /* JADX INFO: renamed from: b */
    private final Map f5481b;

    public C1351i(String str, Map map) {
        String lowerCase;
        AbstractC6232n.m31003e(str, "scheme");
        AbstractC6232n.m31003e(map, "authParams");
        this.f5480a = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            if (str2 != null) {
                Locale locale = Locale.US;
                AbstractC6232n.m31002d(locale, "US");
                lowerCase = str2.toLowerCase(locale);
                AbstractC6232n.m31002d(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            linkedHashMap.put(lowerCase, str3);
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        AbstractC6232n.m31002d(mapUnmodifiableMap, "unmodifiableMap(...)");
        this.f5481b = mapUnmodifiableMap;
    }

    /* JADX INFO: renamed from: a */
    public final Charset m6058a() {
        String str = (String) this.f5481b.get("charset");
        if (str != null) {
            try {
                Charset charsetForName = Charset.forName(str);
                AbstractC6232n.m31002d(charsetForName, "forName(...)");
                return charsetForName;
            } catch (Exception unused) {
            }
        }
        return C6807d.f29679g;
    }

    /* JADX INFO: renamed from: b */
    public final String m6059b() {
        return (String) this.f5481b.get("realm");
    }

    /* JADX INFO: renamed from: c */
    public final String m6060c() {
        return this.f5480a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1351i)) {
            return false;
        }
        C1351i c1351i = (C1351i) obj;
        return AbstractC6232n.m30999a(c1351i.f5480a, this.f5480a) && AbstractC6232n.m30999a(c1351i.f5481b, this.f5481b);
    }

    public int hashCode() {
        return ((899 + this.f5480a.hashCode()) * 31) + this.f5481b.hashCode();
    }

    public String toString() {
        return this.f5480a + " authParams=" + this.f5481b;
    }
}
