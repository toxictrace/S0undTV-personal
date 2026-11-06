package p160R6;

import java.io.Serializable;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: R6.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2282n implements Serializable {

    /* JADX INFO: renamed from: n */
    private final Object f9620n;

    /* JADX INFO: renamed from: o */
    private final Object f9621o;

    public C2282n(Object obj, Object obj2) {
        this.f9620n = obj;
        this.f9621o = obj2;
    }

    /* JADX INFO: renamed from: a */
    public final Object m10689a() {
        return this.f9620n;
    }

    /* JADX INFO: renamed from: b */
    public final Object m10690b() {
        return this.f9621o;
    }

    /* JADX INFO: renamed from: c */
    public final Object m10691c() {
        return this.f9620n;
    }

    /* JADX INFO: renamed from: d */
    public final Object m10692d() {
        return this.f9621o;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2282n)) {
            return false;
        }
        C2282n c2282n = (C2282n) obj;
        return AbstractC6232n.m30999a(this.f9620n, c2282n.f9620n) && AbstractC6232n.m30999a(this.f9621o, c2282n.f9621o);
    }

    public int hashCode() {
        Object obj = this.f9620n;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f9621o;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return '(' + this.f9620n + ", " + this.f9621o + ')';
    }
}
