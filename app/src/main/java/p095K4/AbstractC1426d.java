package p095K4;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: K4.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1426d extends AbstractC1430f implements Serializable {

    /* JADX INFO: renamed from: r */
    private transient Map f5918r;

    /* JADX INFO: renamed from: s */
    private transient int f5919s;

    /* JADX INFO: renamed from: K4.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends d {
        b() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p095K4.AbstractC1426d.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry mo6571c(Object obj, Object obj2) {
            return AbstractC1403I.m6433h(obj, obj2);
        }
    }

    /* JADX INFO: renamed from: K4.d$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class c extends AbstractC1403I.n {

        /* JADX INFO: renamed from: p */
        final transient Map f5922p;

        /* JADX INFO: renamed from: K4.d$c$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a extends AbstractC1403I.h {
            a() {
            }

            @Override // p095K4.AbstractC1403I.h
            /* JADX INFO: renamed from: b */
            Map mo6453b() {
                return c.this;
            }

            @Override // p095K4.AbstractC1403I.h, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return AbstractC1438j.m6622c(c.this.f5922p.entrySet(), obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return c.this.new b();
            }

            @Override // p095K4.AbstractC1403I.h, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                AbstractC1426d.this.m6565x(entry.getKey());
                return true;
            }
        }

        /* JADX INFO: renamed from: K4.d$c$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class b implements Iterator {

            /* JADX INFO: renamed from: n */
            final Iterator f5925n;

            /* JADX INFO: renamed from: o */
            Collection f5926o;

            b() {
                this.f5925n = c.this.f5922p.entrySet().iterator();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                Map.Entry entry = (Map.Entry) this.f5925n.next();
                this.f5926o = (Collection) entry.getValue();
                return c.this.m6575e(entry);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f5925n.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                AbstractC1315o.m5668v(this.f5926o != null, "no calls to next() since the last call to remove()");
                this.f5925n.remove();
                AbstractC1426d.m6562q(AbstractC1426d.this, this.f5926o.size());
                this.f5926o.clear();
                this.f5926o = null;
            }
        }

        c(Map map) {
            this.f5922p = map;
        }

        @Override // p095K4.AbstractC1403I.n
        /* JADX INFO: renamed from: a */
        protected Set mo6457a() {
            return new a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Collection get(Object obj) {
            Collection collection = (Collection) AbstractC1403I.m6438m(this.f5922p, obj);
            if (collection == null) {
                return null;
            }
            return AbstractC1426d.this.mo6556z(obj, collection);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            if (this.f5922p == AbstractC1426d.this.f5918r) {
                AbstractC1426d.this.clear();
            } else {
                AbstractC1400F.m6395c(new b());
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return AbstractC1403I.m6437l(this.f5922p, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Collection remove(Object obj) {
            Collection collection = (Collection) this.f5922p.remove(obj);
            if (collection == null) {
                return null;
            }
            Collection collectionMo6478s = AbstractC1426d.this.mo6478s();
            collectionMo6478s.addAll(collection);
            AbstractC1426d.m6562q(AbstractC1426d.this, collection.size());
            collection.clear();
            return collectionMo6478s;
        }

        /* JADX INFO: renamed from: e */
        Map.Entry m6575e(Map.Entry entry) {
            Object key = entry.getKey();
            return AbstractC1403I.m6433h(key, AbstractC1426d.this.mo6556z(key, (Collection) entry.getValue()));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(Object obj) {
            return this == obj || this.f5922p.equals(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.f5922p.hashCode();
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: keySet */
        public Set mo6578g() {
            return AbstractC1426d.this.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f5922p.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.f5922p.toString();
        }
    }

    /* JADX INFO: renamed from: K4.d$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private abstract class d implements Iterator {

        /* JADX INFO: renamed from: n */
        final Iterator f5928n;

        /* JADX INFO: renamed from: o */
        Object f5929o = null;

        /* JADX INFO: renamed from: p */
        Collection f5930p = null;

        /* JADX INFO: renamed from: q */
        Iterator f5931q = AbstractC1400F.m6400h();

        d() {
            this.f5928n = AbstractC1426d.this.f5918r.entrySet().iterator();
        }

        /* JADX INFO: renamed from: c */
        abstract Object mo6571c(Object obj, Object obj2);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f5928n.hasNext() || this.f5931q.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f5931q.hasNext()) {
                Map.Entry entry = (Map.Entry) this.f5928n.next();
                this.f5929o = entry.getKey();
                Collection collection = (Collection) entry.getValue();
                this.f5930p = collection;
                this.f5931q = collection.iterator();
            }
            return mo6571c(AbstractC1412S.m6495a(this.f5929o), this.f5931q.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f5931q.remove();
            Collection collection = this.f5930p;
            Objects.requireNonNull(collection);
            if (collection.isEmpty()) {
                this.f5928n.remove();
            }
            AbstractC1426d.m6560o(AbstractC1426d.this);
        }
    }

    /* JADX INFO: renamed from: K4.d$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class e extends AbstractC1403I.k {

        /* JADX INFO: renamed from: K4.d$e$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements Iterator {

            /* JADX INFO: renamed from: n */
            Map.Entry f5934n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ Iterator f5935o;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ e f5936p;

            a(e eVar, Iterator it) {
                this.f5935o = it;
                this.f5936p = eVar;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f5935o.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                Map.Entry entry = (Map.Entry) this.f5935o.next();
                this.f5934n = entry;
                return entry.getKey();
            }

            @Override // java.util.Iterator
            public void remove() {
                AbstractC1315o.m5668v(this.f5934n != null, "no calls to next() since the last call to remove()");
                Collection collection = (Collection) this.f5934n.getValue();
                this.f5935o.remove();
                AbstractC1426d.m6562q(AbstractC1426d.this, collection.size());
                collection.clear();
                this.f5934n = null;
            }
        }

        e(Map map) {
            super(map);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            AbstractC1400F.m6395c(iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection collection) {
            return m6455b().keySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return this == obj || m6455b().keySet().equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return m6455b().keySet().hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new a(this, m6455b().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int size;
            Collection collection = (Collection) m6455b().remove(obj);
            if (collection != null) {
                size = collection.size();
                collection.clear();
                AbstractC1426d.m6562q(AbstractC1426d.this, size);
            } else {
                size = 0;
            }
            return size > 0;
        }
    }

    /* JADX INFO: renamed from: K4.d$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class f extends i implements NavigableMap {
        f(NavigableMap navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableMap
        public Map.Entry ceilingEntry(Object obj) {
            Map.Entry entryCeilingEntry = mo6579h().ceilingEntry(obj);
            if (entryCeilingEntry == null) {
                return null;
            }
            return m6575e(entryCeilingEntry);
        }

        @Override // java.util.NavigableMap
        public Object ceilingKey(Object obj) {
            return mo6579h().ceilingKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableSet descendingKeySet() {
            return descendingMap().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap descendingMap() {
            return AbstractC1426d.this.new f(mo6579h().descendingMap());
        }

        @Override // java.util.NavigableMap
        public Map.Entry firstEntry() {
            Map.Entry entryFirstEntry = mo6579h().firstEntry();
            if (entryFirstEntry == null) {
                return null;
            }
            return m6575e(entryFirstEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry floorEntry(Object obj) {
            Map.Entry entryFloorEntry = mo6579h().floorEntry(obj);
            if (entryFloorEntry == null) {
                return null;
            }
            return m6575e(entryFloorEntry);
        }

        @Override // java.util.NavigableMap
        public Object floorKey(Object obj) {
            return mo6579h().floorKey(obj);
        }

        @Override // java.util.NavigableMap
        public Map.Entry higherEntry(Object obj) {
            Map.Entry entryHigherEntry = mo6579h().higherEntry(obj);
            if (entryHigherEntry == null) {
                return null;
            }
            return m6575e(entryHigherEntry);
        }

        @Override // java.util.NavigableMap
        public Object higherKey(Object obj) {
            return mo6579h().higherKey(obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p095K4.AbstractC1426d.i
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public NavigableSet mo6577f() {
            return AbstractC1426d.this.new g(mo6579h());
        }

        @Override // p095K4.AbstractC1426d.i, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public NavigableMap headMap(Object obj) {
            return headMap(obj, false);
        }

        /* JADX INFO: renamed from: k */
        Map.Entry m6582k(Iterator it) {
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Collection collectionMo6478s = AbstractC1426d.this.mo6478s();
            collectionMo6478s.addAll((Collection) entry.getValue());
            it.remove();
            return AbstractC1403I.m6433h(entry.getKey(), AbstractC1426d.this.mo6555y(collectionMo6478s));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p095K4.AbstractC1426d.i
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public NavigableMap mo6579h() {
            return (NavigableMap) super.mo6579h();
        }

        @Override // java.util.NavigableMap
        public Map.Entry lastEntry() {
            Map.Entry entryLastEntry = mo6579h().lastEntry();
            if (entryLastEntry == null) {
                return null;
            }
            return m6575e(entryLastEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry lowerEntry(Object obj) {
            Map.Entry entryLowerEntry = mo6579h().lowerEntry(obj);
            if (entryLowerEntry == null) {
                return null;
            }
            return m6575e(entryLowerEntry);
        }

        @Override // java.util.NavigableMap
        public Object lowerKey(Object obj) {
            return mo6579h().lowerKey(obj);
        }

        @Override // p095K4.AbstractC1426d.i, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public NavigableMap subMap(Object obj, Object obj2) {
            return subMap(obj, true, obj2, false);
        }

        @Override // p095K4.AbstractC1426d.i, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public NavigableMap tailMap(Object obj) {
            return tailMap(obj, true);
        }

        @Override // java.util.NavigableMap
        public NavigableSet navigableKeySet() {
            return mo6578g();
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollFirstEntry() {
            return m6582k(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollLastEntry() {
            return m6582k(descendingMap().entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public NavigableMap headMap(Object obj, boolean z8) {
            return AbstractC1426d.this.new f(mo6579h().headMap(obj, z8));
        }

        @Override // p095K4.AbstractC1426d.i, p095K4.AbstractC1426d.c, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: keySet, reason: merged with bridge method [inline-methods] */
        public NavigableSet mo6578g() {
            return (NavigableSet) super.mo6578g();
        }

        @Override // java.util.NavigableMap
        public NavigableMap subMap(Object obj, boolean z8, Object obj2, boolean z9) {
            return AbstractC1426d.this.new f(mo6579h().subMap(obj, z8, obj2, z9));
        }

        @Override // java.util.NavigableMap
        public NavigableMap tailMap(Object obj, boolean z8) {
            return AbstractC1426d.this.new f(mo6579h().tailMap(obj, z8));
        }
    }

    /* JADX INFO: renamed from: K4.d$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class g extends j implements NavigableSet {
        g(NavigableMap navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            return mo6586d().ceilingKey(obj);
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            return AbstractC1426d.this.new g(mo6586d().descendingMap());
        }

        @Override // p095K4.AbstractC1426d.j, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public NavigableSet headSet(Object obj) {
            return headSet(obj, false);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p095K4.AbstractC1426d.j
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public NavigableMap mo6586d() {
            return (NavigableMap) super.mo6586d();
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            return mo6586d().floorKey(obj);
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            return mo6586d().higherKey(obj);
        }

        @Override // p095K4.AbstractC1426d.j, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public NavigableSet subSet(Object obj, Object obj2) {
            return subSet(obj, true, obj2, false);
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            return mo6586d().lowerKey(obj);
        }

        @Override // p095K4.AbstractC1426d.j, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public NavigableSet tailSet(Object obj) {
            return tailSet(obj, true);
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            return AbstractC1400F.m6408p(iterator());
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            return AbstractC1400F.m6408p(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object obj, boolean z8) {
            return AbstractC1426d.this.new g(mo6586d().headMap(obj, z8));
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object obj, boolean z8, Object obj2, boolean z9) {
            return AbstractC1426d.this.new g(mo6586d().subMap(obj, z8, obj2, z9));
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object obj, boolean z8) {
            return AbstractC1426d.this.new g(mo6586d().tailMap(obj, z8));
        }
    }

    /* JADX INFO: renamed from: K4.d$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class h extends l implements RandomAccess {
        h(Object obj, List list, k kVar) {
            super(obj, list, kVar);
        }
    }

    /* JADX INFO: renamed from: K4.d$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class i extends c implements SortedMap {

        /* JADX INFO: renamed from: r */
        SortedSet f5940r;

        i(SortedMap sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return mo6579h().comparator();
        }

        /* JADX INFO: renamed from: f */
        SortedSet mo6577f() {
            return AbstractC1426d.this.new j(mo6579h());
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            return mo6579h().firstKey();
        }

        @Override // p095K4.AbstractC1426d.c, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: g */
        public SortedSet mo6578g() {
            SortedSet sortedSet = this.f5940r;
            if (sortedSet != null) {
                return sortedSet;
            }
            SortedSet sortedSetMo6577f = mo6577f();
            this.f5940r = sortedSetMo6577f;
            return sortedSetMo6577f;
        }

        /* JADX INFO: renamed from: h */
        SortedMap mo6579h() {
            return (SortedMap) this.f5922p;
        }

        public SortedMap headMap(Object obj) {
            return AbstractC1426d.this.new i(mo6579h().headMap(obj));
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            return mo6579h().lastKey();
        }

        public SortedMap subMap(Object obj, Object obj2) {
            return AbstractC1426d.this.new i(mo6579h().subMap(obj, obj2));
        }

        public SortedMap tailMap(Object obj) {
            return AbstractC1426d.this.new i(mo6579h().tailMap(obj));
        }
    }

    /* JADX INFO: renamed from: K4.d$j */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class j extends e implements SortedSet {
        j(SortedMap sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return mo6586d().comparator();
        }

        /* JADX INFO: renamed from: d */
        SortedMap mo6586d() {
            return (SortedMap) super.m6455b();
        }

        @Override // java.util.SortedSet
        public Object first() {
            return mo6586d().firstKey();
        }

        public SortedSet headSet(Object obj) {
            return AbstractC1426d.this.new j(mo6586d().headMap(obj));
        }

        @Override // java.util.SortedSet
        public Object last() {
            return mo6586d().lastKey();
        }

        public SortedSet subSet(Object obj, Object obj2) {
            return AbstractC1426d.this.new j(mo6586d().subMap(obj, obj2));
        }

        public SortedSet tailSet(Object obj) {
            return AbstractC1426d.this.new j(mo6586d().tailMap(obj));
        }
    }

    protected AbstractC1426d(Map map) {
        AbstractC1315o.m5650d(map.isEmpty());
        this.f5918r = map;
    }

    /* JADX INFO: renamed from: n */
    static /* synthetic */ int m6559n(AbstractC1426d abstractC1426d) {
        int i8 = abstractC1426d.f5919s;
        abstractC1426d.f5919s = i8 + 1;
        return i8;
    }

    /* JADX INFO: renamed from: o */
    static /* synthetic */ int m6560o(AbstractC1426d abstractC1426d) {
        int i8 = abstractC1426d.f5919s;
        abstractC1426d.f5919s = i8 - 1;
        return i8;
    }

    /* JADX INFO: renamed from: p */
    static /* synthetic */ int m6561p(AbstractC1426d abstractC1426d, int i8) {
        int i9 = abstractC1426d.f5919s + i8;
        abstractC1426d.f5919s = i9;
        return i9;
    }

    /* JADX INFO: renamed from: q */
    static /* synthetic */ int m6562q(AbstractC1426d abstractC1426d, int i8) {
        int i9 = abstractC1426d.f5919s - i8;
        abstractC1426d.f5919s = i9;
        return i9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static Iterator m6564w(Collection collection) {
        return collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public void m6565x(Object obj) {
        Collection collection = (Collection) AbstractC1403I.m6439n(this.f5918r, obj);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.f5919s -= size;
        }
    }

    /* JADX INFO: renamed from: A */
    final List m6566A(Object obj, List list, k kVar) {
        return list instanceof RandomAccess ? new h(obj, list, kVar) : new l(obj, list, kVar);
    }

    @Override // p095K4.AbstractC1430f, p095K4.InterfaceC1405K
    /* JADX INFO: renamed from: a */
    public Collection mo6459a() {
        return super.mo6459a();
    }

    @Override // p095K4.InterfaceC1405K
    public void clear() {
        Iterator it = this.f5918r.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        this.f5918r.clear();
        this.f5919s = 0;
    }

    @Override // p095K4.AbstractC1430f
    /* JADX INFO: renamed from: f */
    Collection mo6484f() {
        return new AbstractC1430f.a();
    }

    @Override // p095K4.InterfaceC1405K
    public Collection get(Object obj) {
        Collection collectionM6568t = (Collection) this.f5918r.get(obj);
        if (collectionM6568t == null) {
            collectionM6568t = m6568t(obj);
        }
        return mo6556z(obj, collectionM6568t);
    }

    @Override // p095K4.AbstractC1430f
    /* JADX INFO: renamed from: h */
    Collection mo6485h() {
        return new AbstractC1430f.b();
    }

    @Override // p095K4.AbstractC1430f
    /* JADX INFO: renamed from: i */
    Iterator mo6486i() {
        return new b();
    }

    @Override // p095K4.AbstractC1430f
    /* JADX INFO: renamed from: k */
    Iterator mo6567k() {
        return new a();
    }

    @Override // p095K4.InterfaceC1405K
    public boolean put(Object obj, Object obj2) {
        Collection collection = (Collection) this.f5918r.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.f5919s++;
            return true;
        }
        Collection collectionM6568t = m6568t(obj);
        if (!collectionM6568t.add(obj2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f5919s++;
        this.f5918r.put(obj, collectionM6568t);
        return true;
    }

    /* JADX INFO: renamed from: s */
    abstract Collection mo6478s();

    @Override // p095K4.InterfaceC1405K
    public int size() {
        return this.f5919s;
    }

    /* JADX INFO: renamed from: t */
    Collection m6568t(Object obj) {
        return mo6478s();
    }

    /* JADX INFO: renamed from: u */
    final Map m6569u() {
        Map map = this.f5918r;
        if (map instanceof NavigableMap) {
            return new f((NavigableMap) this.f5918r);
        }
        return map instanceof SortedMap ? new i((SortedMap) this.f5918r) : new c(this.f5918r);
    }

    /* JADX INFO: renamed from: v */
    final Set m6570v() {
        Map map = this.f5918r;
        if (map instanceof NavigableMap) {
            return new g((NavigableMap) this.f5918r);
        }
        return map instanceof SortedMap ? new j((SortedMap) this.f5918r) : new e(this.f5918r);
    }

    @Override // p095K4.AbstractC1430f, p095K4.InterfaceC1405K
    public Collection values() {
        return super.values();
    }

    /* JADX INFO: renamed from: y */
    abstract Collection mo6555y(Collection collection);

    /* JADX INFO: renamed from: z */
    abstract Collection mo6556z(Object obj, Collection collection);

    /* JADX INFO: renamed from: K4.d$k */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class k extends AbstractCollection {

        /* JADX INFO: renamed from: n */
        final Object f5943n;

        /* JADX INFO: renamed from: o */
        Collection f5944o;

        /* JADX INFO: renamed from: p */
        final k f5945p;

        /* JADX INFO: renamed from: q */
        final Collection f5946q;

        k(Object obj, Collection collection, k kVar) {
            this.f5943n = obj;
            this.f5944o = collection;
            this.f5945p = kVar;
            this.f5946q = kVar == null ? null : kVar.m6593e();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(Object obj) {
            m6595l();
            boolean zIsEmpty = this.f5944o.isEmpty();
            boolean zAdd = this.f5944o.add(obj);
            if (zAdd) {
                AbstractC1426d.m6559n(AbstractC1426d.this);
                if (zIsEmpty) {
                    m6591b();
                }
            }
            return zAdd;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = this.f5944o.addAll(collection);
            if (zAddAll) {
                AbstractC1426d.m6561p(AbstractC1426d.this, this.f5944o.size() - size);
                if (size == 0) {
                    m6591b();
                }
            }
            return zAddAll;
        }

        /* JADX INFO: renamed from: b */
        void m6591b() {
            k kVar = this.f5945p;
            if (kVar != null) {
                kVar.m6591b();
            } else {
                AbstractC1426d.this.f5918r.put(this.f5943n, this.f5944o);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            int size = size();
            if (size == 0) {
                return;
            }
            this.f5944o.clear();
            AbstractC1426d.m6562q(AbstractC1426d.this, size);
            m6596m();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            m6595l();
            return this.f5944o.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection collection) {
            m6595l();
            return this.f5944o.containsAll(collection);
        }

        /* JADX INFO: renamed from: d */
        k m6592d() {
            return this.f5945p;
        }

        /* JADX INFO: renamed from: e */
        Collection m6593e() {
            return this.f5944o;
        }

        @Override // java.util.Collection
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            m6595l();
            return this.f5944o.equals(obj);
        }

        /* JADX INFO: renamed from: f */
        Object m6594f() {
            return this.f5943n;
        }

        @Override // java.util.Collection
        public int hashCode() {
            m6595l();
            return this.f5944o.hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            m6595l();
            return new a();
        }

        /* JADX INFO: renamed from: l */
        void m6595l() {
            Collection collection;
            k kVar = this.f5945p;
            if (kVar != null) {
                kVar.m6595l();
                if (this.f5945p.m6593e() != this.f5946q) {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (!this.f5944o.isEmpty() || (collection = (Collection) AbstractC1426d.this.f5918r.get(this.f5943n)) == null) {
                    return;
                }
                this.f5944o = collection;
            }
        }

        /* JADX INFO: renamed from: m */
        void m6596m() {
            k kVar = this.f5945p;
            if (kVar != null) {
                kVar.m6596m();
            } else if (this.f5944o.isEmpty()) {
                AbstractC1426d.this.f5918r.remove(this.f5943n);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            m6595l();
            boolean zRemove = this.f5944o.remove(obj);
            if (zRemove) {
                AbstractC1426d.m6560o(AbstractC1426d.this);
                m6596m();
            }
            return zRemove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zRemoveAll = this.f5944o.removeAll(collection);
            if (zRemoveAll) {
                AbstractC1426d.m6561p(AbstractC1426d.this, this.f5944o.size() - size);
                m6596m();
            }
            return zRemoveAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection collection) {
            AbstractC1315o.m5662p(collection);
            int size = size();
            boolean zRetainAll = this.f5944o.retainAll(collection);
            if (zRetainAll) {
                AbstractC1426d.m6561p(AbstractC1426d.this, this.f5944o.size() - size);
                m6596m();
            }
            return zRetainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            m6595l();
            return this.f5944o.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            m6595l();
            return this.f5944o.toString();
        }

        /* JADX INFO: renamed from: K4.d$k$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements Iterator {

            /* JADX INFO: renamed from: n */
            final Iterator f5948n;

            /* JADX INFO: renamed from: o */
            final Collection f5949o;

            a() {
                Collection collection = k.this.f5944o;
                this.f5949o = collection;
                this.f5948n = AbstractC1426d.m6564w(collection);
            }

            /* JADX INFO: renamed from: c */
            Iterator m6597c() {
                m6598d();
                return this.f5948n;
            }

            /* JADX INFO: renamed from: d */
            void m6598d() {
                k.this.m6595l();
                if (k.this.f5944o != this.f5949o) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                m6598d();
                return this.f5948n.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                m6598d();
                return this.f5948n.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f5948n.remove();
                AbstractC1426d.m6560o(AbstractC1426d.this);
                k.this.m6596m();
            }

            a(Iterator it) {
                this.f5949o = k.this.f5944o;
                this.f5948n = it;
            }
        }
    }

    /* JADX INFO: renamed from: K4.d$l */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class l extends k implements List {

        /* JADX INFO: renamed from: K4.d$l$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        private class a extends k.a implements ListIterator {
            a() {
                super();
            }

            /* JADX INFO: renamed from: e */
            private ListIterator m6600e() {
                return (ListIterator) m6597c();
            }

            @Override // java.util.ListIterator
            public void add(Object obj) {
                boolean zIsEmpty = l.this.isEmpty();
                m6600e().add(obj);
                AbstractC1426d.m6559n(AbstractC1426d.this);
                if (zIsEmpty) {
                    l.this.m6591b();
                }
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return m6600e().hasPrevious();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return m6600e().nextIndex();
            }

            @Override // java.util.ListIterator
            public Object previous() {
                return m6600e().previous();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return m6600e().previousIndex();
            }

            @Override // java.util.ListIterator
            public void set(Object obj) {
                m6600e().set(obj);
            }

            public a(int i8) {
                super(l.this.m6599n().listIterator(i8));
            }
        }

        l(Object obj, List list, k kVar) {
            super(obj, list, kVar);
        }

        @Override // java.util.List
        public void add(int i8, Object obj) {
            m6595l();
            boolean zIsEmpty = m6593e().isEmpty();
            m6599n().add(i8, obj);
            AbstractC1426d.m6559n(AbstractC1426d.this);
            if (zIsEmpty) {
                m6591b();
            }
        }

        @Override // java.util.List
        public boolean addAll(int i8, Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = m6599n().addAll(i8, collection);
            if (zAddAll) {
                AbstractC1426d.m6561p(AbstractC1426d.this, m6593e().size() - size);
                if (size == 0) {
                    m6591b();
                }
            }
            return zAddAll;
        }

        @Override // java.util.List
        public Object get(int i8) {
            m6595l();
            return m6599n().get(i8);
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            m6595l();
            return m6599n().indexOf(obj);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            m6595l();
            return m6599n().lastIndexOf(obj);
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            m6595l();
            return new a();
        }

        /* JADX INFO: renamed from: n */
        List m6599n() {
            return (List) m6593e();
        }

        @Override // java.util.List
        public Object remove(int i8) {
            m6595l();
            Object objRemove = m6599n().remove(i8);
            AbstractC1426d.m6560o(AbstractC1426d.this);
            m6596m();
            return objRemove;
        }

        @Override // java.util.List
        public Object set(int i8, Object obj) {
            m6595l();
            return m6599n().set(i8, obj);
        }

        @Override // java.util.List
        public List subList(int i8, int i9) {
            m6595l();
            return AbstractC1426d.this.m6566A(m6594f(), m6599n().subList(i8, i9), m6592d() == null ? this : m6592d());
        }

        @Override // java.util.List
        public ListIterator listIterator(int i8) {
            m6595l();
            return new a(i8);
        }
    }

    /* JADX INFO: renamed from: K4.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends d {
        a() {
            super();
        }

        @Override // p095K4.AbstractC1426d.d
        /* JADX INFO: renamed from: c */
        Object mo6571c(Object obj, Object obj2) {
            return obj2;
        }
    }
}
