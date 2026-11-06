package p196V6;

import java.util.Comparator;
import p305g7.AbstractC6232n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: V6.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2640b {
    /* JADX INFO: renamed from: a */
    public static int m12416a(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    /* JADX INFO: renamed from: b */
    public static Comparator m12417b() {
        C2643e c2643e = C2643e.f11127n;
        AbstractC6232n.m31001c(c2643e, "null cannot be cast to non-null type java.util.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.naturalOrder>");
        return c2643e;
    }
}
