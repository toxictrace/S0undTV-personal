package p095K4;

import java.io.Serializable;
import java.util.Comparator;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: K4.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1441m extends AbstractC1415V implements Serializable {

    /* JADX INFO: renamed from: n */
    final Comparator f5999n;

    C1441m(Comparator comparator) {
        this.f5999n = (Comparator) AbstractC1315o.m5662p(comparator);
    }

    @Override // p095K4.AbstractC1415V, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.f5999n.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1441m) {
            return this.f5999n.equals(((C1441m) obj).f5999n);
        }
        return false;
    }

    public int hashCode() {
        return this.f5999n.hashCode();
    }

    public String toString() {
        return this.f5999n.toString();
    }
}
