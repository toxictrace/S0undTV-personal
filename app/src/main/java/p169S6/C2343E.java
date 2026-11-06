package p169S6;

import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: S6.E */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2343E {

    /* JADX INFO: renamed from: a */
    private final int f9752a;

    /* JADX INFO: renamed from: b */
    private final Object f9753b;

    public C2343E(int i8, Object obj) {
        this.f9752a = i8;
        this.f9753b = obj;
    }

    /* JADX INFO: renamed from: a */
    public final int m10914a() {
        return this.f9752a;
    }

    /* JADX INFO: renamed from: b */
    public final Object m10915b() {
        return this.f9753b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2343E)) {
            return false;
        }
        C2343E c2343e = (C2343E) obj;
        return this.f9752a == c2343e.f9752a && AbstractC6232n.m30999a(this.f9753b, c2343e.f9753b);
    }

    public int hashCode() {
        int i8 = this.f9752a * 31;
        Object obj = this.f9753b;
        return i8 + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "IndexedValue(index=" + this.f9752a + ", value=" + this.f9753b + ')';
    }
}
