package p095K4;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: K4.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1452x extends AbstractC1454z implements InterfaceC1401G {

    /* JADX INFO: renamed from: K4.x$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends AbstractC1454z.c {
        /* JADX INFO: renamed from: e */
        public C1452x m6745e() {
            return (C1452x) super.m6778a();
        }

        /* JADX INFO: renamed from: f */
        public a m6746f(Object obj, Object obj2) {
            super.m6781d(obj, obj2);
            return this;
        }
    }

    C1452x(AbstractC1453y abstractC1453y, int i8) {
        super(abstractC1453y, i8);
    }

    /* JADX INFO: renamed from: t */
    public static a m6740t() {
        return new a();
    }

    /* JADX INFO: renamed from: u */
    static C1452x m6741u(Collection collection, Comparator comparator) {
        if (collection.isEmpty()) {
            return m6742w();
        }
        AbstractC1453y.a aVar = new AbstractC1453y.a(collection.size());
        Iterator it = collection.iterator();
        int size = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            AbstractC1451w.a aVar2 = (AbstractC1451w.a) entry.getValue();
            AbstractC1451w abstractC1451wM6738k = comparator == null ? aVar2.m6738k() : aVar2.m6739l(comparator);
            aVar.m6765g(key, abstractC1451wM6738k);
            size += abstractC1451wM6738k.size();
        }
        return new C1452x(aVar.m6764d(), size);
    }

    /* JADX INFO: renamed from: w */
    public static C1452x m6742w() {
        return C1444p.f6005t;
    }

    /* JADX INFO: renamed from: x */
    public static C1452x m6743x(Object obj, Object obj2) {
        a aVarM6740t = m6740t();
        aVarM6740t.m6746f(obj, obj2);
        return aVarM6740t.m6745e();
    }

    @Override // p095K4.InterfaceC1405K
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public AbstractC1451w get(Object obj) {
        AbstractC1451w abstractC1451w = (AbstractC1451w) this.f6029r.get(obj);
        return abstractC1451w == null ? AbstractC1451w.m6715B() : abstractC1451w;
    }
}
