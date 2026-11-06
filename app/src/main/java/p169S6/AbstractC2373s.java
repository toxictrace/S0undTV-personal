package p169S6;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p305g7.AbstractC6232n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: S6.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2373s extends AbstractC2372r {
    /* JADX INFO: renamed from: u */
    public static int m11047u(Iterable iterable, int i8) {
        AbstractC6232n.m31003e(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i8;
    }

    /* JADX INFO: renamed from: v */
    public static List m11048v(Iterable iterable) {
        AbstractC6232n.m31003e(iterable, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            AbstractC2377w.m11056y(arrayList, (Iterable) it.next());
        }
        return arrayList;
    }
}
