package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import p358m4.EnumC6663u;
import p358m4.EnumC6664v;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5350y {

    /* JADX INFO: renamed from: f */
    public static final C5350y f22886f = new C5350y((Boolean) null, 100, (Boolean) null, (String) null);

    /* JADX INFO: renamed from: a */
    private final int f22887a;

    /* JADX INFO: renamed from: b */
    private final String f22888b;

    /* JADX INFO: renamed from: c */
    private final Boolean f22889c;

    /* JADX INFO: renamed from: d */
    private final String f22890d;

    /* JADX INFO: renamed from: e */
    private final EnumMap f22891e;

    C5350y(Boolean bool, int i8, Boolean bool2, String str) {
        EnumMap enumMap = new EnumMap(EnumC6664v.class);
        this.f22891e = enumMap;
        enumMap.put(EnumC6664v.AD_USER_DATA, C5003E3.m25238h(bool));
        this.f22887a = i8;
        this.f22888b = m26056l();
        this.f22889c = bool2;
        this.f22890d = str;
    }

    /* JADX INFO: renamed from: a */
    static C5350y m26052a(EnumC6663u enumC6663u, int i8) {
        EnumMap enumMap = new EnumMap(EnumC6664v.class);
        enumMap.put(EnumC6664v.AD_USER_DATA, enumC6663u);
        return new C5350y(enumMap, -10, (Boolean) null, (String) null);
    }

    /* JADX INFO: renamed from: g */
    public static C5350y m26053g(String str) {
        if (str == null || str.length() <= 0) {
            return f22886f;
        }
        String[] strArrSplit = str.split(":");
        int i8 = Integer.parseInt(strArrSplit[0]);
        EnumMap enumMap = new EnumMap(EnumC6664v.class);
        EnumC6664v[] enumC6664vArrM25195b = EnumC4995D3.DMA.m25195b();
        int length = enumC6664vArrM25195b.length;
        int i9 = 1;
        int i10 = 0;
        while (i10 < length) {
            enumMap.put(enumC6664vArrM25195b[i10], C5003E3.m25240j(strArrSplit[i9].charAt(0)));
            i10++;
            i9++;
        }
        return new C5350y(enumMap, i8, (Boolean) null, (String) null);
    }

    /* JADX INFO: renamed from: h */
    public static C5350y m26054h(Bundle bundle, int i8) {
        if (bundle == null) {
            return new C5350y((Boolean) null, i8, (Boolean) null, (String) null);
        }
        EnumMap enumMap = new EnumMap(EnumC6664v.class);
        for (EnumC6664v enumC6664v : EnumC4995D3.DMA.m25195b()) {
            enumMap.put(enumC6664v, C5003E3.m25237g(bundle.getString(enumC6664v.f29340n)));
        }
        return new C5350y(enumMap, i8, bundle.containsKey("is_dma_region") ? Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    /* JADX INFO: renamed from: i */
    public static Boolean m26055i(Bundle bundle) {
        EnumC6663u enumC6663uM25237g;
        if (bundle == null || (enumC6663uM25237g = C5003E3.m25237g(bundle.getString("ad_personalization"))) == null) {
            return null;
        }
        int iOrdinal = enumC6663uM25237g.ordinal();
        if (iOrdinal == 2) {
            return Boolean.FALSE;
        }
        if (iOrdinal != 3) {
            return null;
        }
        return Boolean.TRUE;
    }

    /* JADX INFO: renamed from: l */
    private final String m26056l() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f22887a);
        for (EnumC6664v enumC6664v : EnumC4995D3.DMA.m25195b()) {
            sb.append(":");
            sb.append(C5003E3.m25241m((EnumC6663u) this.f22891e.get(enumC6664v)));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public final int m26057b() {
        return this.f22887a;
    }

    /* JADX INFO: renamed from: c */
    public final EnumC6663u m26058c() {
        EnumC6663u enumC6663u = (EnumC6663u) this.f22891e.get(EnumC6664v.AD_USER_DATA);
        return enumC6663u == null ? EnumC6663u.UNINITIALIZED : enumC6663u;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m26059d() {
        Iterator it = this.f22891e.values().iterator();
        while (it.hasNext()) {
            if (((EnumC6663u) it.next()) != EnumC6663u.UNINITIALIZED) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final String m26060e() {
        return this.f22888b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C5350y)) {
            return false;
        }
        C5350y c5350y = (C5350y) obj;
        if (this.f22888b.equalsIgnoreCase(c5350y.f22888b) && Objects.equals(this.f22889c, c5350y.f22889c)) {
            return Objects.equals(this.f22890d, c5350y.f22890d);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final Bundle m26061f() {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : this.f22891e.entrySet()) {
            String strM25239i = C5003E3.m25239i((EnumC6663u) entry.getValue());
            if (strM25239i != null) {
                bundle.putString(((EnumC6664v) entry.getKey()).f29340n, strM25239i);
            }
        }
        Boolean bool = this.f22889c;
        if (bool != null) {
            bundle.putString("is_dma_region", bool.toString());
        }
        String str = this.f22890d;
        if (str != null) {
            bundle.putString("cps_display_str", str);
        }
        return bundle;
    }

    public final int hashCode() {
        int i8;
        Boolean bool = this.f22889c;
        if (bool == null) {
            i8 = 3;
        } else {
            i8 = true != bool.booleanValue() ? 13 : 7;
        }
        String str = this.f22890d;
        return this.f22888b.hashCode() + (i8 * 29) + ((str == null ? 17 : str.hashCode()) * 137);
    }

    /* JADX INFO: renamed from: j */
    public final Boolean m26062j() {
        return this.f22889c;
    }

    /* JADX INFO: renamed from: k */
    public final String m26063k() {
        return this.f22890d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(C5003E3.m25234d(this.f22887a));
        for (EnumC6664v enumC6664v : EnumC4995D3.DMA.m25195b()) {
            sb.append(",");
            sb.append(enumC6664v.f29340n);
            sb.append("=");
            EnumC6663u enumC6663u = (EnumC6663u) this.f22891e.get(enumC6664v);
            if (enumC6663u == null) {
                sb.append("uninitialized");
            } else {
                int iOrdinal = enumC6663u.ordinal();
                if (iOrdinal == 0) {
                    sb.append("uninitialized");
                } else if (iOrdinal == 1) {
                    sb.append("eu_consent_policy");
                } else if (iOrdinal == 2) {
                    sb.append("denied");
                } else if (iOrdinal == 3) {
                    sb.append("granted");
                }
            }
        }
        Boolean bool = this.f22889c;
        if (bool != null) {
            sb.append(",isDmaRegion=");
            sb.append(bool);
        }
        String str = this.f22890d;
        if (str != null) {
            sb.append(",cpsDisplayStr=");
            sb.append(str);
        }
        return sb.toString();
    }

    private C5350y(EnumMap enumMap, int i8, Boolean bool, String str) {
        EnumMap enumMap2 = new EnumMap(EnumC6664v.class);
        this.f22891e = enumMap2;
        enumMap2.putAll(enumMap);
        this.f22887a = i8;
        this.f22888b = m26056l();
        this.f22889c = bool;
        this.f22890d = str;
    }
}
