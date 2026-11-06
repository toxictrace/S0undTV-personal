package p169S6;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p305g7.AbstractC6232n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: S6.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2376v extends AbstractC2375u {
    /* JADX INFO: renamed from: w */
    public static void m11049w(List list) {
        AbstractC6232n.m31003e(list, "<this>");
        if (list.size() > 1) {
            Collections.sort(list);
        }
    }

    /* JADX INFO: renamed from: x */
    public static final void m11050x(List list, Comparator comparator) {
        AbstractC6232n.m31003e(list, "<this>");
        AbstractC6232n.m31003e(comparator, "comparator");
        if (list.size() > 1) {
            Collections.sort(list, comparator);
        }
    }
}
