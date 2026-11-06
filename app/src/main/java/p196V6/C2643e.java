package p196V6;

import java.util.Comparator;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: V6.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C2643e implements Comparator {

    /* JADX INFO: renamed from: n */
    public static final C2643e f11127n = new C2643e();

    private C2643e() {
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable comparable, Comparable comparable2) {
        AbstractC6232n.m31003e(comparable, "a");
        AbstractC6232n.m31003e(comparable2, "b");
        return comparable.compareTo(comparable2);
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        return C2644f.f11128n;
    }
}
