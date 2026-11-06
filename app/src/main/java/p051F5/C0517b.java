package p051F5;

import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: F5.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0517b {

    /* JADX INFO: renamed from: a */
    private final String f2263a;

    /* JADX INFO: renamed from: b */
    private final String f2264b;

    /* JADX INFO: renamed from: c */
    private final String f2265c;

    /* JADX INFO: renamed from: d */
    private final String f2266d;

    /* JADX INFO: renamed from: e */
    private final EnumC0538v f2267e;

    /* JADX INFO: renamed from: f */
    private final C0515a f2268f;

    public C0517b(String str, String str2, String str3, String str4, EnumC0538v enumC0538v, C0515a c0515a) {
        AbstractC6232n.m31003e(str, "appId");
        AbstractC6232n.m31003e(str2, "deviceModel");
        AbstractC6232n.m31003e(str3, "sessionSdkVersion");
        AbstractC6232n.m31003e(str4, "osVersion");
        AbstractC6232n.m31003e(enumC0538v, "logEnvironment");
        AbstractC6232n.m31003e(c0515a, "androidAppInfo");
        this.f2263a = str;
        this.f2264b = str2;
        this.f2265c = str3;
        this.f2266d = str4;
        this.f2267e = enumC0538v;
        this.f2268f = c0515a;
    }

    /* JADX INFO: renamed from: a */
    public final C0515a m2576a() {
        return this.f2268f;
    }

    /* JADX INFO: renamed from: b */
    public final String m2577b() {
        return this.f2263a;
    }

    /* JADX INFO: renamed from: c */
    public final String m2578c() {
        return this.f2264b;
    }

    /* JADX INFO: renamed from: d */
    public final EnumC0538v m2579d() {
        return this.f2267e;
    }

    /* JADX INFO: renamed from: e */
    public final String m2580e() {
        return this.f2266d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0517b)) {
            return false;
        }
        C0517b c0517b = (C0517b) obj;
        return AbstractC6232n.m30999a(this.f2263a, c0517b.f2263a) && AbstractC6232n.m30999a(this.f2264b, c0517b.f2264b) && AbstractC6232n.m30999a(this.f2265c, c0517b.f2265c) && AbstractC6232n.m30999a(this.f2266d, c0517b.f2266d) && this.f2267e == c0517b.f2267e && AbstractC6232n.m30999a(this.f2268f, c0517b.f2268f);
    }

    /* JADX INFO: renamed from: f */
    public final String m2581f() {
        return this.f2265c;
    }

    public int hashCode() {
        return (((((((((this.f2263a.hashCode() * 31) + this.f2264b.hashCode()) * 31) + this.f2265c.hashCode()) * 31) + this.f2266d.hashCode()) * 31) + this.f2267e.hashCode()) * 31) + this.f2268f.hashCode();
    }

    public String toString() {
        return "ApplicationInfo(appId=" + this.f2263a + ", deviceModel=" + this.f2264b + ", sessionSdkVersion=" + this.f2265c + ", osVersion=" + this.f2266d + ", logEnvironment=" + this.f2267e + ", androidAppInfo=" + this.f2268f + ')';
    }
}
