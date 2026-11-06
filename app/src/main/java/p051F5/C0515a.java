package p051F5;

import java.util.List;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: F5.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0515a {

    /* JADX INFO: renamed from: a */
    private final String f2257a;

    /* JADX INFO: renamed from: b */
    private final String f2258b;

    /* JADX INFO: renamed from: c */
    private final String f2259c;

    /* JADX INFO: renamed from: d */
    private final String f2260d;

    /* JADX INFO: renamed from: e */
    private final C0493D f2261e;

    /* JADX INFO: renamed from: f */
    private final List f2262f;

    public C0515a(String str, String str2, String str3, String str4, C0493D c0493d, List list) {
        AbstractC6232n.m31003e(str, "packageName");
        AbstractC6232n.m31003e(str2, "versionName");
        AbstractC6232n.m31003e(str3, "appBuildVersion");
        AbstractC6232n.m31003e(str4, "deviceManufacturer");
        AbstractC6232n.m31003e(c0493d, "currentProcessDetails");
        AbstractC6232n.m31003e(list, "appProcessDetails");
        this.f2257a = str;
        this.f2258b = str2;
        this.f2259c = str3;
        this.f2260d = str4;
        this.f2261e = c0493d;
        this.f2262f = list;
    }

    /* JADX INFO: renamed from: a */
    public final String m2570a() {
        return this.f2259c;
    }

    /* JADX INFO: renamed from: b */
    public final List m2571b() {
        return this.f2262f;
    }

    /* JADX INFO: renamed from: c */
    public final C0493D m2572c() {
        return this.f2261e;
    }

    /* JADX INFO: renamed from: d */
    public final String m2573d() {
        return this.f2260d;
    }

    /* JADX INFO: renamed from: e */
    public final String m2574e() {
        return this.f2257a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0515a)) {
            return false;
        }
        C0515a c0515a = (C0515a) obj;
        return AbstractC6232n.m30999a(this.f2257a, c0515a.f2257a) && AbstractC6232n.m30999a(this.f2258b, c0515a.f2258b) && AbstractC6232n.m30999a(this.f2259c, c0515a.f2259c) && AbstractC6232n.m30999a(this.f2260d, c0515a.f2260d) && AbstractC6232n.m30999a(this.f2261e, c0515a.f2261e) && AbstractC6232n.m30999a(this.f2262f, c0515a.f2262f);
    }

    /* JADX INFO: renamed from: f */
    public final String m2575f() {
        return this.f2258b;
    }

    public int hashCode() {
        return (((((((((this.f2257a.hashCode() * 31) + this.f2258b.hashCode()) * 31) + this.f2259c.hashCode()) * 31) + this.f2260d.hashCode()) * 31) + this.f2261e.hashCode()) * 31) + this.f2262f.hashCode();
    }

    public String toString() {
        return "AndroidApplicationInfo(packageName=" + this.f2257a + ", versionName=" + this.f2258b + ", appBuildVersion=" + this.f2259c + ", deviceManufacturer=" + this.f2260d + ", currentProcessDetails=" + this.f2261e + ", appProcessDetails=" + this.f2262f + ')';
    }
}
