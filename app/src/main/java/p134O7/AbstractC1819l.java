package p134O7;

import java.net.Inet6Address;
import java.util.ArrayList;
import java.util.List;
import p089J7.C1338J;
import p098K7.AbstractC1489j;
import p160R6.C2282n;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: O7.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1819l {
    /* JADX INFO: renamed from: a */
    public static final List m8729a(List list) {
        AbstractC6232n.m31003e(list, "addresses");
        if (list.size() < 2) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (((C1338J) obj).m5963e().getAddress() instanceof Inet6Address) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        C2282n c2282n = new C2282n(arrayList, arrayList2);
        List list2 = (List) c2282n.m10689a();
        List list3 = (List) c2282n.m10690b();
        return (list2.isEmpty() || list3.isEmpty()) ? list : AbstractC1489j.m6941v(list2, list3);
    }
}
