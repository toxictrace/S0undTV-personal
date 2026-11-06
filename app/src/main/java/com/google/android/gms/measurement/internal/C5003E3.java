package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import p358m4.EnumC6663u;
import p358m4.EnumC6664v;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.E3 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5003E3 {

    /* JADX INFO: renamed from: c */
    public static final C5003E3 f21846c = new C5003E3(null, null, 100);

    /* JADX INFO: renamed from: a */
    private final EnumMap f21847a;

    /* JADX INFO: renamed from: b */
    private final int f21848b;

    public C5003E3(Boolean bool, Boolean bool2, int i8) {
        EnumMap enumMap = new EnumMap(EnumC6664v.class);
        this.f21847a = enumMap;
        enumMap.put(EnumC6664v.AD_STORAGE, m25238h(null));
        enumMap.put(EnumC6664v.ANALYTICS_STORAGE, m25238h(null));
        this.f21848b = i8;
    }

    /* JADX INFO: renamed from: a */
    public static C5003E3 m25233a(EnumC6663u enumC6663u, EnumC6663u enumC6663u2, int i8) {
        EnumMap enumMap = new EnumMap(EnumC6664v.class);
        enumMap.put(EnumC6664v.AD_STORAGE, enumC6663u);
        enumMap.put(EnumC6664v.ANALYTICS_STORAGE, enumC6663u2);
        return new C5003E3(enumMap, -10);
    }

    /* JADX INFO: renamed from: d */
    static String m25234d(int i8) {
        if (i8 == -30) {
            return "TCF";
        }
        if (i8 == -20) {
            return "API";
        }
        if (i8 == -10) {
            return "MANIFEST";
        }
        if (i8 == 0) {
            return "1P_API";
        }
        if (i8 == 30) {
            return "1P_INIT";
        }
        if (i8 != 90) {
            return i8 != 100 ? "OTHER" : "UNKNOWN";
        }
        return "REMOTE_CONFIG";
    }

    /* JADX INFO: renamed from: e */
    public static C5003E3 m25235e(Bundle bundle, int i8) {
        if (bundle == null) {
            return new C5003E3(null, null, i8);
        }
        EnumMap enumMap = new EnumMap(EnumC6664v.class);
        for (EnumC6664v enumC6664v : EnumC4995D3.STORAGE.m25196f()) {
            enumMap.put(enumC6664v, m25237g(bundle.getString(enumC6664v.f29340n)));
        }
        return new C5003E3(enumMap, i8);
    }

    /* JADX INFO: renamed from: f */
    public static C5003E3 m25236f(String str, int i8) {
        EnumMap enumMap = new EnumMap(EnumC6664v.class);
        EnumC6664v[] enumC6664vArrM25195b = EnumC4995D3.STORAGE.m25195b();
        for (int i9 = 0; i9 < enumC6664vArrM25195b.length; i9++) {
            String str2 = str == null ? "" : str;
            EnumC6664v enumC6664v = enumC6664vArrM25195b[i9];
            int i10 = i9 + 2;
            if (i10 < str2.length()) {
                enumMap.put(enumC6664v, m25240j(str2.charAt(i10)));
            } else {
                enumMap.put(enumC6664v, EnumC6663u.UNINITIALIZED);
            }
        }
        return new C5003E3(enumMap, i8);
    }

    /* JADX INFO: renamed from: g */
    static EnumC6663u m25237g(String str) {
        if (str == null) {
            return EnumC6663u.UNINITIALIZED;
        }
        if (str.equals("granted")) {
            return EnumC6663u.GRANTED;
        }
        return str.equals("denied") ? EnumC6663u.DENIED : EnumC6663u.UNINITIALIZED;
    }

    /* JADX INFO: renamed from: h */
    static EnumC6663u m25238h(Boolean bool) {
        if (bool == null) {
            return EnumC6663u.UNINITIALIZED;
        }
        return bool.booleanValue() ? EnumC6663u.GRANTED : EnumC6663u.DENIED;
    }

    /* JADX INFO: renamed from: i */
    static String m25239i(EnumC6663u enumC6663u) {
        int iOrdinal = enumC6663u.ordinal();
        if (iOrdinal == 2) {
            return "denied";
        }
        if (iOrdinal != 3) {
            return null;
        }
        return "granted";
    }

    /* JADX INFO: renamed from: j */
    static EnumC6663u m25240j(char c9) {
        if (c9 == '+') {
            return EnumC6663u.POLICY;
        }
        if (c9 != '0') {
            return c9 != '1' ? EnumC6663u.UNINITIALIZED : EnumC6663u.GRANTED;
        }
        return EnumC6663u.DENIED;
    }

    /* JADX INFO: renamed from: m */
    static char m25241m(EnumC6663u enumC6663u) {
        if (enumC6663u == null) {
            return '-';
        }
        int iOrdinal = enumC6663u.ordinal();
        if (iOrdinal == 1) {
            return '+';
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? '-' : '1';
        }
        return '0';
    }

    /* JADX INFO: renamed from: u */
    public static boolean m25242u(int i8, int i9) {
        int i10 = -30;
        if (i8 == -20) {
            if (i9 == -30) {
                return true;
            }
            i8 = -20;
        }
        if (i8 != -30) {
            i10 = i8;
        } else if (i9 == -20) {
            return true;
        }
        return i10 == i9 || i8 < i9;
    }

    /* JADX INFO: renamed from: b */
    public final int m25243b() {
        return this.f21848b;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m25244c() {
        Iterator it = this.f21847a.values().iterator();
        while (it.hasNext()) {
            if (((EnumC6663u) it.next()) != EnumC6663u.UNINITIALIZED) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C5003E3)) {
            return false;
        }
        C5003E3 c5003e3 = (C5003E3) obj;
        for (EnumC6664v enumC6664v : EnumC4995D3.STORAGE.m25196f()) {
            if (this.f21847a.get(enumC6664v) != c5003e3.f21847a.get(enumC6664v)) {
                return false;
            }
        }
        return this.f21848b == c5003e3.f21848b;
    }

    public final int hashCode() {
        Iterator it = this.f21847a.values().iterator();
        int iHashCode = this.f21848b * 17;
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + ((EnumC6663u) it.next()).hashCode();
        }
        return iHashCode;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX INFO: renamed from: k */
    public final String m25245k() {
        int iOrdinal;
        StringBuilder sb = new StringBuilder("G1");
        for (EnumC6664v enumC6664v : EnumC4995D3.STORAGE.m25195b()) {
            EnumC6663u enumC6663u = (EnumC6663u) this.f21847a.get(enumC6664v);
            char c9 = '-';
            if (enumC6663u != null && (iOrdinal = enumC6663u.ordinal()) != 0) {
                if (iOrdinal == 1) {
                    c9 = '1';
                } else if (iOrdinal == 2) {
                    c9 = '0';
                } else if (iOrdinal == 3) {
                    c9 = '1';
                }
            }
            sb.append(c9);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: l */
    public final String m25246l() {
        StringBuilder sb = new StringBuilder("G1");
        for (EnumC6664v enumC6664v : EnumC4995D3.STORAGE.m25195b()) {
            sb.append(m25241m((EnumC6663u) this.f21847a.get(enumC6664v)));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: n */
    public final Bundle m25247n() {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : this.f21847a.entrySet()) {
            String strM25239i = m25239i((EnumC6663u) entry.getValue());
            if (strM25239i != null) {
                bundle.putString(((EnumC6664v) entry.getKey()).f29340n, strM25239i);
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m25248o(EnumC6664v enumC6664v) {
        return ((EnumC6663u) this.f21847a.get(enumC6664v)) != EnumC6663u.DENIED;
    }

    /* JADX INFO: renamed from: p */
    public final EnumC6663u m25249p() {
        EnumC6663u enumC6663u = (EnumC6663u) this.f21847a.get(EnumC6664v.AD_STORAGE);
        return enumC6663u == null ? EnumC6663u.UNINITIALIZED : enumC6663u;
    }

    /* JADX INFO: renamed from: q */
    public final EnumC6663u m25250q() {
        EnumC6663u enumC6663u = (EnumC6663u) this.f21847a.get(EnumC6664v.ANALYTICS_STORAGE);
        return enumC6663u == null ? EnumC6663u.UNINITIALIZED : enumC6663u;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m25251r(C5003E3 c5003e3) {
        EnumMap enumMap = this.f21847a;
        for (EnumC6664v enumC6664v : (EnumC6664v[]) enumMap.keySet().toArray(new EnumC6664v[0])) {
            EnumC6663u enumC6663u = (EnumC6663u) enumMap.get(enumC6664v);
            EnumC6663u enumC6663u2 = (EnumC6663u) c5003e3.f21847a.get(enumC6664v);
            EnumC6663u enumC6663u3 = EnumC6663u.DENIED;
            if (enumC6663u == enumC6663u3 && enumC6663u2 != enumC6663u3) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0033  */
    /* JADX INFO: renamed from: s */
    public final C5003E3 m25252s(C5003E3 c5003e3) {
        EnumMap enumMap = new EnumMap(EnumC6664v.class);
        for (EnumC6664v enumC6664v : EnumC4995D3.STORAGE.m25196f()) {
            EnumC6663u enumC6663u = (EnumC6663u) this.f21847a.get(enumC6664v);
            EnumC6663u enumC6663u2 = (EnumC6663u) c5003e3.f21847a.get(enumC6664v);
            if (enumC6663u == null) {
                enumC6663u = enumC6663u2;
            } else if (enumC6663u2 != null) {
                EnumC6663u enumC6663u3 = EnumC6663u.UNINITIALIZED;
                if (enumC6663u == enumC6663u3) {
                    enumC6663u = enumC6663u2;
                } else if (enumC6663u2 != enumC6663u3) {
                    EnumC6663u enumC6663u4 = EnumC6663u.POLICY;
                    if (enumC6663u == enumC6663u4) {
                        enumC6663u = enumC6663u2;
                    } else if (enumC6663u2 != enumC6663u4) {
                        EnumC6663u enumC6663u5 = EnumC6663u.DENIED;
                        enumC6663u = (enumC6663u == enumC6663u5 || enumC6663u2 == enumC6663u5) ? enumC6663u5 : EnumC6663u.GRANTED;
                    }
                }
            }
            if (enumC6663u != null) {
                enumMap.put(enumC6664v, enumC6663u);
            }
        }
        return new C5003E3(enumMap, 100);
    }

    /* JADX INFO: renamed from: t */
    public final C5003E3 m25253t(C5003E3 c5003e3) {
        EnumMap enumMap = new EnumMap(EnumC6664v.class);
        for (EnumC6664v enumC6664v : EnumC4995D3.STORAGE.m25196f()) {
            EnumC6663u enumC6663u = (EnumC6663u) this.f21847a.get(enumC6664v);
            if (enumC6663u == EnumC6663u.UNINITIALIZED) {
                enumC6663u = (EnumC6663u) c5003e3.f21847a.get(enumC6664v);
            }
            if (enumC6663u != null) {
                enumMap.put(enumC6664v, enumC6663u);
            }
        }
        return new C5003E3(enumMap, this.f21848b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(m25234d(this.f21848b));
        for (EnumC6664v enumC6664v : EnumC4995D3.STORAGE.m25196f()) {
            sb.append(",");
            sb.append(enumC6664v.f29340n);
            sb.append("=");
            EnumC6663u enumC6663u = (EnumC6663u) this.f21847a.get(enumC6664v);
            if (enumC6663u == null) {
                enumC6663u = EnumC6663u.UNINITIALIZED;
            }
            sb.append(enumC6663u);
        }
        return sb.toString();
    }

    private C5003E3(EnumMap enumMap, int i8) {
        EnumMap enumMap2 = new EnumMap(EnumC6664v.class);
        this.f21847a = enumMap2;
        enumMap2.putAll(enumMap);
        this.f21848b = i8;
    }
}
