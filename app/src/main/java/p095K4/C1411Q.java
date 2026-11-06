package p095K4;

import java.io.Serializable;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: K4.Q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1411Q extends AbstractC1415V implements Serializable {

    /* JADX INFO: renamed from: n */
    static final C1411Q f5866n = new C1411Q();

    private C1411Q() {
    }

    @Override // p095K4.AbstractC1415V
    /* JADX INFO: renamed from: g */
    public AbstractC1415V mo6493g() {
        return C1423b0.f5916n;
    }

    @Override // p095K4.AbstractC1415V, java.util.Comparator
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable comparable, Comparable comparable2) {
        AbstractC1315o.m5662p(comparable);
        AbstractC1315o.m5662p(comparable2);
        return comparable.compareTo(comparable2);
    }

    public String toString() {
        return "Ordering.natural()";
    }
}
