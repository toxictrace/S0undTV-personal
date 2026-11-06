package p379o7;

import p305g7.AbstractC6232n;
import p352l7.C6583c;

/* JADX INFO: renamed from: o7.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6810g {

    /* JADX INFO: renamed from: a */
    private final String f29698a;

    /* JADX INFO: renamed from: b */
    private final C6583c f29699b;

    public C6810g(String str, C6583c c6583c) {
        AbstractC6232n.m31003e(str, "value");
        AbstractC6232n.m31003e(c6583c, "range");
        this.f29698a = str;
        this.f29699b = c6583c;
    }

    /* JADX INFO: renamed from: a */
    public final String m32578a() {
        return this.f29698a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6810g)) {
            return false;
        }
        C6810g c6810g = (C6810g) obj;
        return AbstractC6232n.m30999a(this.f29698a, c6810g.f29698a) && AbstractC6232n.m30999a(this.f29699b, c6810g.f29699b);
    }

    public int hashCode() {
        return (this.f29698a.hashCode() * 31) + this.f29699b.hashCode();
    }

    public String toString() {
        return "MatchGroup(value=" + this.f29698a + ", range=" + this.f29699b + ')';
    }
}
