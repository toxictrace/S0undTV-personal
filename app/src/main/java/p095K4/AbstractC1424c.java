package p095K4;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: K4.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1424c extends AbstractC1426d implements InterfaceC1401G {
    protected AbstractC1424c(Map map) {
        super(map);
    }

    @Override // p095K4.AbstractC1426d, p095K4.InterfaceC1405K
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public List get(Object obj) {
        return (List) super.get(obj);
    }

    @Override // p095K4.AbstractC1430f, p095K4.InterfaceC1405K
    /* JADX INFO: renamed from: b */
    public Map mo6460b() {
        return super.mo6460b();
    }

    @Override // p095K4.AbstractC1430f
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // p095K4.AbstractC1426d, p095K4.InterfaceC1405K
    public boolean put(Object obj, Object obj2) {
        return super.put(obj, obj2);
    }

    @Override // p095K4.AbstractC1426d
    /* JADX INFO: renamed from: y */
    Collection mo6555y(Collection collection) {
        return Collections.unmodifiableList((List) collection);
    }

    @Override // p095K4.AbstractC1426d
    /* JADX INFO: renamed from: z */
    Collection mo6556z(Object obj, Collection collection) {
        return m6566A(obj, (List) collection, null);
    }
}
