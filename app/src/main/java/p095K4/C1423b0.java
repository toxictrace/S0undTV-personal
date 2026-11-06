package p095K4;

import java.io.Serializable;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: K4.b0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1423b0 extends AbstractC1415V implements Serializable {

    /* JADX INFO: renamed from: n */
    static final C1423b0 f5916n = new C1423b0();

    private C1423b0() {
    }

    @Override // p095K4.AbstractC1415V
    /* JADX INFO: renamed from: g */
    public AbstractC1415V mo6493g() {
        return AbstractC1415V.m6526d();
    }

    @Override // p095K4.AbstractC1415V, java.util.Comparator
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable comparable, Comparable comparable2) {
        AbstractC1315o.m5662p(comparable);
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }
}
