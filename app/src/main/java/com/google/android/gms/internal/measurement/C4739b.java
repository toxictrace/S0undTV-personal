package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Map;
import p095K4.AbstractC1397C;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4739b {

    /* JADX INFO: renamed from: d */
    private static final AbstractC1397C f21294d = AbstractC1397C.m6364E("_syn", "_err", "_el");

    /* JADX INFO: renamed from: a */
    private String f21295a;

    /* JADX INFO: renamed from: b */
    private final long f21296b;

    /* JADX INFO: renamed from: c */
    private final Map f21297c;

    public C4739b(String str, long j8, Map map) {
        this.f21295a = str;
        this.f21296b = j8;
        HashMap map2 = new HashMap();
        this.f21297c = map2;
        if (map != null) {
            map2.putAll(map);
        }
    }

    /* JADX INFO: renamed from: h */
    public static Object m24381h(String str, Object obj, Object obj2) {
        if (f21294d.contains(str) && (obj2 instanceof Double)) {
            return Long.valueOf(Math.round(((Double) obj2).doubleValue()));
        }
        if (str.startsWith("_")) {
            if (!(obj instanceof String) && obj != null) {
                return obj;
            }
        } else if (!(obj instanceof Double)) {
            if (obj instanceof Long) {
                return Long.valueOf(Math.round(((Double) obj2).doubleValue()));
            }
            if (obj instanceof String) {
                return obj2.toString();
            }
        }
        return obj2;
    }

    /* JADX INFO: renamed from: a */
    public final long m24382a() {
        return this.f21296b;
    }

    /* JADX INFO: renamed from: b */
    public final String m24383b() {
        return this.f21295a;
    }

    /* JADX INFO: renamed from: c */
    public final void m24384c(String str) {
        this.f21295a = str;
    }

    /* JADX INFO: renamed from: d */
    public final void m24385d(String str, Object obj) {
        if (obj == null) {
            this.f21297c.remove(str);
        } else {
            Map map = this.f21297c;
            map.put(str, m24381h(str, map.get(str), obj));
        }
    }

    /* JADX INFO: renamed from: e */
    public final Object m24386e(String str) {
        Map map = this.f21297c;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4739b)) {
            return false;
        }
        C4739b c4739b = (C4739b) obj;
        if (this.f21296b == c4739b.f21296b && this.f21295a.equals(c4739b.f21295a)) {
            return this.f21297c.equals(c4739b.f21297c);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final Map m24387f() {
        return this.f21297c;
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final C4739b clone() {
        return new C4739b(this.f21295a, this.f21296b, new HashMap(this.f21297c));
    }

    public final int hashCode() {
        int iHashCode = this.f21295a.hashCode() * 31;
        long j8 = this.f21296b;
        return ((iHashCode + ((int) (j8 ^ (j8 >>> 32)))) * 31) + this.f21297c.hashCode();
    }

    public final String toString() {
        String str = this.f21295a;
        String string = this.f21297c.toString();
        int length = String.valueOf(str).length();
        long j8 = this.f21296b;
        StringBuilder sb = new StringBuilder(length + 25 + String.valueOf(j8).length() + 9 + string.length() + 1);
        sb.append("Event{name='");
        sb.append(str);
        sb.append("', timestamp=");
        sb.append(j8);
        sb.append(", params=");
        sb.append(string);
        sb.append("}");
        return sb.toString();
    }
}
