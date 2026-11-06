package p402r2;

import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: r2.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7104d {

    /* JADX INFO: renamed from: a */
    private final String f30983a;

    /* JADX INFO: renamed from: b */
    private final Long f30984b;

    public C7104d(String str, Long l8) {
        AbstractC6232n.m31003e(str, "key");
        this.f30983a = str;
        this.f30984b = l8;
    }

    /* JADX INFO: renamed from: a */
    public final String m33520a() {
        return this.f30983a;
    }

    /* JADX INFO: renamed from: b */
    public final Long m33521b() {
        return this.f30984b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7104d)) {
            return false;
        }
        C7104d c7104d = (C7104d) obj;
        return AbstractC6232n.m30999a(this.f30983a, c7104d.f30983a) && AbstractC6232n.m30999a(this.f30984b, c7104d.f30984b);
    }

    public int hashCode() {
        int iHashCode = this.f30983a.hashCode() * 31;
        Long l8 = this.f30984b;
        return iHashCode + (l8 == null ? 0 : l8.hashCode());
    }

    public String toString() {
        return "Preference(key=" + this.f30983a + ", value=" + this.f30984b + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7104d(String str, boolean z8) {
        this(str, Long.valueOf(z8 ? 1L : 0L));
        AbstractC6232n.m31003e(str, "key");
    }
}
