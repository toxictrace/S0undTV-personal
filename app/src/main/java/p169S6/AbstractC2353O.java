package p169S6;

import java.util.LinkedHashSet;
import java.util.Set;
import p305g7.AbstractC6232n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: S6.O */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2353O extends AbstractC2352N {
    /* JADX INFO: renamed from: d */
    public static Set m10940d() {
        return C2342D.f9751n;
    }

    /* JADX INFO: renamed from: e */
    public static Set m10941e(Object... objArr) {
        AbstractC6232n.m31003e(objArr, "elements");
        return (Set) AbstractC2368n.m11019S(objArr, new LinkedHashSet(AbstractC2347I.m10920e(objArr.length)));
    }

    /* JADX INFO: renamed from: f */
    public static final Set m10942f(Set set) {
        AbstractC6232n.m31003e(set, "<this>");
        int size = set.size();
        if (size != 0) {
            return size != 1 ? set : AbstractC2352N.m10939c(set.iterator().next());
        }
        return m10940d();
    }

    /* JADX INFO: renamed from: g */
    public static Set m10943g(Object... objArr) {
        AbstractC6232n.m31003e(objArr, "elements");
        return AbstractC2368n.m11022V(objArr);
    }
}
