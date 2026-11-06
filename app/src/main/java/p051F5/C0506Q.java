package p051F5;

import p305g7.AbstractC6232n;
import p402r2.AbstractC7121u;

/* JADX INFO: renamed from: F5.Q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0506Q {

    /* JADX INFO: renamed from: a */
    private final String f2194a;

    /* JADX INFO: renamed from: b */
    private final String f2195b;

    /* JADX INFO: renamed from: c */
    private final int f2196c;

    /* JADX INFO: renamed from: d */
    private final long f2197d;

    /* JADX INFO: renamed from: e */
    private final C0522f f2198e;

    /* JADX INFO: renamed from: f */
    private final String f2199f;

    /* JADX INFO: renamed from: g */
    private final String f2200g;

    public C0506Q(String str, String str2, int i8, long j8, C0522f c0522f, String str3, String str4) {
        AbstractC6232n.m31003e(str, "sessionId");
        AbstractC6232n.m31003e(str2, "firstSessionId");
        AbstractC6232n.m31003e(c0522f, "dataCollectionStatus");
        AbstractC6232n.m31003e(str3, "firebaseInstallationId");
        AbstractC6232n.m31003e(str4, "firebaseAuthenticationToken");
        this.f2194a = str;
        this.f2195b = str2;
        this.f2196c = i8;
        this.f2197d = j8;
        this.f2198e = c0522f;
        this.f2199f = str3;
        this.f2200g = str4;
    }

    /* JADX INFO: renamed from: a */
    public final C0522f m2524a() {
        return this.f2198e;
    }

    /* JADX INFO: renamed from: b */
    public final long m2525b() {
        return this.f2197d;
    }

    /* JADX INFO: renamed from: c */
    public final String m2526c() {
        return this.f2200g;
    }

    /* JADX INFO: renamed from: d */
    public final String m2527d() {
        return this.f2199f;
    }

    /* JADX INFO: renamed from: e */
    public final String m2528e() {
        return this.f2195b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0506Q)) {
            return false;
        }
        C0506Q c0506q = (C0506Q) obj;
        return AbstractC6232n.m30999a(this.f2194a, c0506q.f2194a) && AbstractC6232n.m30999a(this.f2195b, c0506q.f2195b) && this.f2196c == c0506q.f2196c && this.f2197d == c0506q.f2197d && AbstractC6232n.m30999a(this.f2198e, c0506q.f2198e) && AbstractC6232n.m30999a(this.f2199f, c0506q.f2199f) && AbstractC6232n.m30999a(this.f2200g, c0506q.f2200g);
    }

    /* JADX INFO: renamed from: f */
    public final String m2529f() {
        return this.f2194a;
    }

    /* JADX INFO: renamed from: g */
    public final int m2530g() {
        return this.f2196c;
    }

    public int hashCode() {
        return (((((((((((this.f2194a.hashCode() * 31) + this.f2195b.hashCode()) * 31) + this.f2196c) * 31) + AbstractC7121u.m33552a(this.f2197d)) * 31) + this.f2198e.hashCode()) * 31) + this.f2199f.hashCode()) * 31) + this.f2200g.hashCode();
    }

    public String toString() {
        return "SessionInfo(sessionId=" + this.f2194a + ", firstSessionId=" + this.f2195b + ", sessionIndex=" + this.f2196c + ", eventTimestampUs=" + this.f2197d + ", dataCollectionStatus=" + this.f2198e + ", firebaseInstallationId=" + this.f2199f + ", firebaseAuthenticationToken=" + this.f2200g + ')';
    }
}
