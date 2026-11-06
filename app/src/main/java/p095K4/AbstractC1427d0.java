package p095K4;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;
import p086J4.AbstractC1315o;
import p086J4.AbstractC1317q;
import p086J4.InterfaceC1316p;

/* JADX INFO: renamed from: K4.d0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1427d0 {

    /* JADX INFO: renamed from: K4.d0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends f {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Set f5953n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ Set f5954o;

        /* JADX INFO: renamed from: K4.d0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class C8039a extends AbstractC1422b {

            /* JADX INFO: renamed from: p */
            final Iterator f5955p;

            /* JADX INFO: renamed from: q */
            final Iterator f5956q;

            C8039a() {
                this.f5955p = a.this.f5953n.iterator();
                this.f5956q = a.this.f5954o.iterator();
            }

            @Override // p095K4.AbstractC1422b
            /* JADX INFO: renamed from: c */
            protected Object mo6413c() {
                if (this.f5955p.hasNext()) {
                    return this.f5955p.next();
                }
                while (this.f5956q.hasNext()) {
                    Object next = this.f5956q.next();
                    if (!a.this.f5953n.contains(next)) {
                        return next;
                    }
                }
                return m6551d();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Set set, Set set2) {
            super(null);
            this.f5953n = set;
            this.f5954o = set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AbstractC1435h0 iterator() {
            return new C8039a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f5953n.contains(obj) || this.f5954o.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.f5953n.isEmpty() && this.f5954o.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            int size = this.f5953n.size();
            Iterator it = this.f5954o.iterator();
            while (it.hasNext()) {
                if (!this.f5953n.contains(it.next())) {
                    size++;
                }
            }
            return size;
        }
    }

    /* JADX INFO: renamed from: K4.d0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends f {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Set f5958n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ Set f5959o;

        /* JADX INFO: renamed from: K4.d0$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a extends AbstractC1422b {

            /* JADX INFO: renamed from: p */
            final Iterator f5960p;

            a() {
                this.f5960p = b.this.f5958n.iterator();
            }

            @Override // p095K4.AbstractC1422b
            /* JADX INFO: renamed from: c */
            protected Object mo6413c() {
                while (this.f5960p.hasNext()) {
                    Object next = this.f5960p.next();
                    if (b.this.f5959o.contains(next)) {
                        return next;
                    }
                }
                return m6551d();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Set set, Set set2) {
            super(null);
            this.f5958n = set;
            this.f5959o = set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: b */
        public AbstractC1435h0 iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f5958n.contains(obj) && this.f5959o.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection collection) {
            return this.f5958n.containsAll(collection) && this.f5959o.containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return Collections.disjoint(this.f5959o, this.f5958n);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Iterator it = this.f5958n.iterator();
            int i8 = 0;
            while (it.hasNext()) {
                if (this.f5959o.contains(it.next())) {
                    i8++;
                }
            }
            return i8;
        }
    }

    /* JADX INFO: renamed from: K4.d0$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c extends AbstractC1438j.a implements Set {
        c(Set set, InterfaceC1316p interfaceC1316p) {
            super(set, interfaceC1316p);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return AbstractC1427d0.m6601a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return AbstractC1427d0.m6604d(this);
        }
    }

    /* JADX INFO: renamed from: K4.d0$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class d extends c implements SortedSet {
        d(SortedSet sortedSet, InterfaceC1316p interfaceC1316p) {
            super(sortedSet, interfaceC1316p);
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return ((SortedSet) this.f5972n).comparator();
        }

        @Override // java.util.SortedSet
        public Object first() {
            return AbstractC1400F.m6402j(this.f5972n.iterator(), this.f5973o);
        }

        @Override // java.util.SortedSet
        public SortedSet headSet(Object obj) {
            return new d(((SortedSet) this.f5972n).headSet(obj), this.f5973o);
        }

        @Override // java.util.SortedSet
        public Object last() {
            SortedSet sortedSetHeadSet = (SortedSet) this.f5972n;
            while (true) {
                Object objLast = sortedSetHeadSet.last();
                if (this.f5973o.apply(objLast)) {
                    return objLast;
                }
                sortedSetHeadSet = sortedSetHeadSet.headSet(objLast);
            }
        }

        @Override // java.util.SortedSet
        public SortedSet subSet(Object obj, Object obj2) {
            return new d(((SortedSet) this.f5972n).subSet(obj, obj2), this.f5973o);
        }

        @Override // java.util.SortedSet
        public SortedSet tailSet(Object obj) {
            return new d(((SortedSet) this.f5972n).tailSet(obj), this.f5973o);
        }
    }

    /* JADX INFO: renamed from: K4.d0$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static abstract class e extends AbstractSet {
        e() {
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            return AbstractC1427d0.m6609i(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            return super.retainAll((Collection) AbstractC1315o.m5662p(collection));
        }
    }

    /* JADX INFO: renamed from: K4.d0$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class f extends AbstractSet {
        /* synthetic */ f(a aVar) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        /* JADX INFO: renamed from: b */
        public abstract AbstractC1435h0 iterator();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean removeAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean retainAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        private f() {
        }
    }

    /* JADX INFO: renamed from: a */
    static boolean m6601a(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size() && set.containsAll(set2)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static Set m6602b(Set set, InterfaceC1316p interfaceC1316p) {
        if (set instanceof SortedSet) {
            return m6603c((SortedSet) set, interfaceC1316p);
        }
        if (!(set instanceof c)) {
            return new c((Set) AbstractC1315o.m5662p(set), (InterfaceC1316p) AbstractC1315o.m5662p(interfaceC1316p));
        }
        c cVar = (c) set;
        return new c((Set) cVar.f5972n, AbstractC1317q.m5675c(cVar.f5973o, interfaceC1316p));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static SortedSet m6603c(SortedSet sortedSet, InterfaceC1316p interfaceC1316p) {
        if (!(sortedSet instanceof c)) {
            return new d((SortedSet) AbstractC1315o.m5662p(sortedSet), (InterfaceC1316p) AbstractC1315o.m5662p(interfaceC1316p));
        }
        c cVar = (c) sortedSet;
        return new d((SortedSet) cVar.f5972n, AbstractC1317q.m5675c(cVar.f5973o, interfaceC1316p));
    }

    /* JADX INFO: renamed from: d */
    static int m6604d(Set set) {
        Iterator it = set.iterator();
        int i8 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i8 = ~(~(i8 + (next != null ? next.hashCode() : 0)));
        }
        return i8;
    }

    /* JADX INFO: renamed from: e */
    public static f m6605e(Set set, Set set2) {
        AbstractC1315o.m5663q(set, "set1");
        AbstractC1315o.m5663q(set2, "set2");
        return new b(set, set2);
    }

    /* JADX INFO: renamed from: f */
    public static HashSet m6606f() {
        return new HashSet();
    }

    /* JADX INFO: renamed from: g */
    public static HashSet m6607g(int i8) {
        return new HashSet(AbstractC1403I.m6430e(i8));
    }

    /* JADX INFO: renamed from: h */
    public static Set m6608h() {
        return Collections.newSetFromMap(AbstractC1403I.m6436k());
    }

    /* JADX INFO: renamed from: i */
    static boolean m6609i(Set set, Collection collection) {
        AbstractC1315o.m5662p(collection);
        if (collection instanceof InterfaceC1409O) {
            collection = ((InterfaceC1409O) collection).mo6487i();
        }
        return (!(collection instanceof Set) || collection.size() <= set.size()) ? m6610j(set, collection.iterator()) : AbstractC1400F.m6409q(set.iterator(), collection);
    }

    /* JADX INFO: renamed from: j */
    static boolean m6610j(Set set, Iterator it) {
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= set.remove(it.next());
        }
        return zRemove;
    }

    /* JADX INFO: renamed from: k */
    public static f m6611k(Set set, Set set2) {
        AbstractC1315o.m5663q(set, "set1");
        AbstractC1315o.m5663q(set2, "set2");
        return new a(set, set2);
    }
}
