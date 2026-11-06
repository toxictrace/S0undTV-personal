package p095K4;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: K4.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1430f implements InterfaceC1405K {

    /* JADX INFO: renamed from: n */
    private transient Collection f5963n;

    /* JADX INFO: renamed from: o */
    private transient Set f5964o;

    /* JADX INFO: renamed from: p */
    private transient Collection f5965p;

    /* JADX INFO: renamed from: q */
    private transient Map f5966q;

    /* JADX INFO: renamed from: K4.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC1407M.b {
        a() {
        }

        @Override // p095K4.AbstractC1407M.b
        /* JADX INFO: renamed from: b */
        InterfaceC1405K mo6479b() {
            return AbstractC1430f.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return AbstractC1430f.this.mo6486i();
        }
    }

    /* JADX INFO: renamed from: K4.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends AbstractCollection {
        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            AbstractC1430f.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return AbstractC1430f.this.mo6613d(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return AbstractC1430f.this.mo6567k();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return AbstractC1430f.this.size();
        }
    }

    AbstractC1430f() {
    }

    @Override // p095K4.InterfaceC1405K
    /* JADX INFO: renamed from: a */
    public Collection mo6459a() {
        Collection collection = this.f5963n;
        if (collection != null) {
            return collection;
        }
        Collection collectionMo6484f = mo6484f();
        this.f5963n = collectionMo6484f;
        return collectionMo6484f;
    }

    @Override // p095K4.InterfaceC1405K
    /* JADX INFO: renamed from: b */
    public Map mo6460b() {
        Map map = this.f5966q;
        if (map != null) {
            return map;
        }
        Map mapMo6476e = mo6476e();
        this.f5966q = mapMo6476e;
        return mapMo6476e;
    }

    @Override // p095K4.InterfaceC1405K
    /* JADX INFO: renamed from: c */
    public boolean mo6461c(Object obj, Object obj2) {
        Collection collection = (Collection) mo6460b().get(obj);
        return collection != null && collection.contains(obj2);
    }

    /* JADX INFO: renamed from: d */
    public boolean mo6613d(Object obj) {
        Iterator it = mo6460b().values().iterator();
        while (it.hasNext()) {
            if (((Collection) it.next()).contains(obj)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    abstract Map mo6476e();

    public boolean equals(Object obj) {
        return AbstractC1407M.m6471a(this, obj);
    }

    /* JADX INFO: renamed from: f */
    abstract Collection mo6484f();

    /* JADX INFO: renamed from: g */
    abstract Set mo6477g();

    /* JADX INFO: renamed from: h */
    abstract Collection mo6485h();

    public int hashCode() {
        return mo6460b().hashCode();
    }

    /* JADX INFO: renamed from: i */
    abstract Iterator mo6486i();

    /* JADX INFO: renamed from: j */
    public boolean mo6614j() {
        return size() == 0;
    }

    /* JADX INFO: renamed from: k */
    Iterator mo6567k() {
        return AbstractC1403I.m6445t(mo6459a().iterator());
    }

    @Override // p095K4.InterfaceC1405K
    public Set keySet() {
        Set set = this.f5964o;
        if (set != null) {
            return set;
        }
        Set setMo6477g = mo6477g();
        this.f5964o = setMo6477g;
        return setMo6477g;
    }

    @Override // p095K4.InterfaceC1405K
    public boolean remove(Object obj, Object obj2) {
        Collection collection = (Collection) mo6460b().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public String toString() {
        return mo6460b().toString();
    }

    @Override // p095K4.InterfaceC1405K
    public Collection values() {
        Collection collection = this.f5965p;
        if (collection != null) {
            return collection;
        }
        Collection collectionMo6485h = mo6485h();
        this.f5965p = collectionMo6485h;
        return collectionMo6485h;
    }
}
