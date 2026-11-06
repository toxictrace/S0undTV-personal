package androidx.work;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import p305g7.AbstractC6232n;
import p320i2.AbstractC6331m;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class OverwritingInputMerger extends AbstractC6331m {
    @Override // p320i2.AbstractC6331m
    /* JADX INFO: renamed from: a */
    public C4193b mo21994a(List list) {
        AbstractC6232n.m31003e(list, "inputs");
        C4193b.a aVar = new C4193b.a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            linkedHashMap.putAll(((C4193b) it.next()).m22049c());
        }
        aVar.m22057d(linkedHashMap);
        return aVar.m22054a();
    }
}
