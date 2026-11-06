package p273d5;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p221Y4.C2969g;
import p252b5.AbstractC4295j;

/* JADX INFO: renamed from: d5.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C5873e {

    /* JADX INFO: renamed from: a */
    private final Map f26311a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final int f26312b;

    /* JADX INFO: renamed from: c */
    private final int f26313c;

    public C5873e(int i8, int i9) {
        this.f26312b = i8;
        this.f26313c = i9;
    }

    /* JADX INFO: renamed from: b */
    private String m29451b(String str) {
        if (str != null) {
            return m29452c(str, this.f26313c);
        }
        throw new IllegalArgumentException("Custom attribute key must not be null.");
    }

    /* JADX INFO: renamed from: c */
    public static String m29452c(String str, int i8) {
        if (str == null) {
            return str;
        }
        String strTrim = str.trim();
        return strTrim.length() > i8 ? strTrim.substring(0, i8) : strTrim;
    }

    /* JADX INFO: renamed from: a */
    public synchronized Map m29453a() {
        return Collections.unmodifiableMap(new HashMap(this.f26311a));
    }

    /* JADX INFO: renamed from: d */
    public synchronized boolean m29454d(String str, String str2) {
        String strM29451b = m29451b(str);
        if (this.f26311a.size() >= this.f26312b && !this.f26311a.containsKey(strM29451b)) {
            C2969g.m13753f().m13762k("Ignored entry \"" + str + "\" when adding custom keys. Maximum allowable: " + this.f26312b);
            return false;
        }
        String strM29452c = m29452c(str2, this.f26313c);
        if (AbstractC4295j.m22535z((String) this.f26311a.get(strM29451b), strM29452c)) {
            return false;
        }
        Map map = this.f26311a;
        if (str2 == null) {
            strM29452c = "";
        }
        map.put(strM29451b, strM29452c);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m29455e(Map map) {
        try {
            int i8 = 0;
            for (Map.Entry entry : map.entrySet()) {
                String strM29451b = m29451b((String) entry.getKey());
                if (this.f26311a.size() < this.f26312b || this.f26311a.containsKey(strM29451b)) {
                    String str = (String) entry.getValue();
                    this.f26311a.put(strM29451b, str == null ? "" : m29452c(str, this.f26313c));
                } else {
                    i8++;
                }
            }
            if (i8 > 0) {
                C2969g.m13753f().m13762k("Ignored " + i8 + " entries when adding custom keys. Maximum allowable: " + this.f26312b);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
