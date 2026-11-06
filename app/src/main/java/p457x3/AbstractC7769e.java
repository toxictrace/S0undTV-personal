package p457x3;

import java.util.List;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: x3.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7769e {
    /* JADX INFO: renamed from: a */
    public static final int m36037a(List list, int i8) {
        AbstractC6232n.m31003e(list, "colors");
        if (list.isEmpty()) {
            return -16777216;
        }
        return ((Number) list.get(AbstractC7768d.m36036a(i8, list.size()))).intValue();
    }
}
