package p196V6;

import java.util.Comparator;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: V6.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C2644f implements Comparator {

    /* JADX INFO: renamed from: n */
    public static final C2644f f11128n = new C2644f();

    private C2644f() {
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable comparable, Comparable comparable2) {
        AbstractC6232n.m31003e(comparable, "a");
        AbstractC6232n.m31003e(comparable2, "b");
        return comparable2.compareTo(comparable);
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        return C2643e.f11127n;
    }
}
