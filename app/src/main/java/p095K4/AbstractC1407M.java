package p095K4;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p086J4.AbstractC1315o;
import p086J4.InterfaceC1306f;
import p086J4.InterfaceC1321u;

/* JADX INFO: renamed from: K4.M */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1407M {

    /* JADX INFO: renamed from: K4.M$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a extends AbstractC1424c {

        /* JADX INFO: renamed from: t */
        transient InterfaceC1321u f5862t;

        a(Map map, InterfaceC1321u interfaceC1321u) {
            super(map);
            this.f5862t = (InterfaceC1321u) AbstractC1315o.m5662p(interfaceC1321u);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p095K4.AbstractC1426d
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public List mo6478s() {
            return (List) this.f5862t.get();
        }

        @Override // p095K4.AbstractC1430f
        /* JADX INFO: renamed from: e */
        Map mo6476e() {
            return m6569u();
        }

        @Override // p095K4.AbstractC1430f
        /* JADX INFO: renamed from: g */
        Set mo6477g() {
            return m6570v();
        }
    }

    /* JADX INFO: renamed from: K4.M$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static abstract class b extends AbstractCollection {
        b() {
        }

        /* JADX INFO: renamed from: b */
        abstract InterfaceC1405K mo6479b();

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            mo6479b().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return mo6479b().mo6461c(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return mo6479b().remove(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return mo6479b().size();
        }
    }

    /* JADX INFO: renamed from: K4.M$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c extends d implements InterfaceC1401G {
        c(InterfaceC1401G interfaceC1401G, AbstractC1403I.i iVar) {
            super(interfaceC1401G, iVar);
        }

        @Override // p095K4.AbstractC1407M.d, p095K4.InterfaceC1405K
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public List get(Object obj) {
            return mo6480m(obj, this.f5863r.get(obj));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p095K4.AbstractC1407M.d
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public List mo6480m(Object obj, Collection collection) {
            return AbstractC1402H.m6425i((List) collection, AbstractC1403I.m6429d(this.f5864s, obj));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K4.M$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class d extends AbstractC1430f {

        /* JADX INFO: renamed from: r */
        final InterfaceC1405K f5863r;

        /* JADX INFO: renamed from: s */
        final AbstractC1403I.i f5864s;

        d(InterfaceC1405K interfaceC1405K, AbstractC1403I.i iVar) {
            this.f5863r = (InterfaceC1405K) AbstractC1315o.m5662p(interfaceC1405K);
            this.f5864s = (AbstractC1403I.i) AbstractC1315o.m5662p(iVar);
        }

        @Override // p095K4.InterfaceC1405K
        public void clear() {
            this.f5863r.clear();
        }

        @Override // p095K4.AbstractC1430f
        /* JADX INFO: renamed from: e */
        Map mo6476e() {
            return AbstractC1403I.m6441p(this.f5863r.mo6460b(), new AbstractC1403I.i() { // from class: K4.N
                @Override // p095K4.AbstractC1403I.i
                /* JADX INFO: renamed from: a */
                public final Object mo6449a(Object obj, Object obj2) {
                    return this.f5865a.mo6480m(obj, (Collection) obj2);
                }
            });
        }

        @Override // p095K4.AbstractC1430f
        /* JADX INFO: renamed from: f */
        Collection mo6484f() {
            return new AbstractC1430f.a();
        }

        @Override // p095K4.AbstractC1430f
        /* JADX INFO: renamed from: g */
        Set mo6477g() {
            return this.f5863r.keySet();
        }

        @Override // p095K4.InterfaceC1405K
        public abstract Collection get(Object obj);

        @Override // p095K4.AbstractC1430f
        /* JADX INFO: renamed from: h */
        Collection mo6485h() {
            return AbstractC1438j.m6623d(this.f5863r.mo6459a(), AbstractC1403I.m6427b(this.f5864s));
        }

        @Override // p095K4.AbstractC1430f
        /* JADX INFO: renamed from: i */
        Iterator mo6486i() {
            return AbstractC1400F.m6412t(this.f5863r.mo6459a().iterator(), AbstractC1403I.m6426a(this.f5864s));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: renamed from: m */
        public abstract Collection mo6480m(Object obj, Collection collection);

        @Override // p095K4.InterfaceC1405K
        public boolean put(Object obj, Object obj2) {
            throw new UnsupportedOperationException();
        }

        @Override // p095K4.AbstractC1430f, p095K4.InterfaceC1405K
        public boolean remove(Object obj, Object obj2) {
            return get(obj).remove(obj2);
        }

        @Override // p095K4.InterfaceC1405K
        public int size() {
            return this.f5863r.size();
        }
    }

    /* JADX INFO: renamed from: a */
    static boolean m6471a(InterfaceC1405K interfaceC1405K, Object obj) {
        if (obj == interfaceC1405K) {
            return true;
        }
        if (obj instanceof InterfaceC1405K) {
            return interfaceC1405K.mo6460b().equals(((InterfaceC1405K) obj).mo6460b());
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC1401G m6472b(Map map, InterfaceC1321u interfaceC1321u) {
        return new a(map, interfaceC1321u);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC1401G m6473c(InterfaceC1401G interfaceC1401G, AbstractC1403I.i iVar) {
        return new c(interfaceC1401G, iVar);
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC1401G m6474d(InterfaceC1401G interfaceC1401G, InterfaceC1306f interfaceC1306f) {
        AbstractC1315o.m5662p(interfaceC1306f);
        return m6473c(interfaceC1401G, AbstractC1403I.m6428c(interfaceC1306f));
    }
}
