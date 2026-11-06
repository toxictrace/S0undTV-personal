package p105L5;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: L5.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1557h extends AbstractMap implements Serializable {

    /* JADX INFO: renamed from: v */
    private static final Comparator f6750v = new a();

    /* JADX INFO: renamed from: n */
    private final Comparator f6751n;

    /* JADX INFO: renamed from: o */
    private final boolean f6752o;

    /* JADX INFO: renamed from: p */
    e f6753p;

    /* JADX INFO: renamed from: q */
    int f6754q;

    /* JADX INFO: renamed from: r */
    int f6755r;

    /* JADX INFO: renamed from: s */
    final e f6756s;

    /* JADX INFO: renamed from: t */
    private b f6757t;

    /* JADX INFO: renamed from: u */
    private c f6758u;

    /* JADX INFO: renamed from: L5.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* JADX INFO: renamed from: L5.h$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends AbstractSet {

        /* JADX INFO: renamed from: L5.h$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a extends d {
            a() {
                super();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                return m7355c();
            }
        }

        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C1557h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && C1557h.this.m7349c((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            e eVarM7349c;
            if (!(obj instanceof Map.Entry) || (eVarM7349c = C1557h.this.m7349c((Map.Entry) obj)) == null) {
                return false;
            }
            C1557h.this.m7351f(eVarM7349c, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C1557h.this.f6754q;
        }
    }

    /* JADX INFO: renamed from: L5.h$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    final class c extends AbstractSet {

        /* JADX INFO: renamed from: L5.h$c$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a extends d {
            a() {
                super();
            }

            @Override // java.util.Iterator
            public Object next() {
                return m7355c().f6772s;
            }
        }

        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C1557h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return C1557h.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return C1557h.this.m7352g(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C1557h.this.f6754q;
        }
    }

    /* JADX INFO: renamed from: L5.h$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private abstract class d implements Iterator {

        /* JADX INFO: renamed from: n */
        e f6763n;

        /* JADX INFO: renamed from: o */
        e f6764o = null;

        /* JADX INFO: renamed from: p */
        int f6765p;

        d() {
            this.f6763n = C1557h.this.f6756s.f6770q;
            this.f6765p = C1557h.this.f6755r;
        }

        /* JADX INFO: renamed from: c */
        final e m7355c() {
            e eVar = this.f6763n;
            C1557h c1557h = C1557h.this;
            if (eVar == c1557h.f6756s) {
                throw new NoSuchElementException();
            }
            if (c1557h.f6755r != this.f6765p) {
                throw new ConcurrentModificationException();
            }
            this.f6763n = eVar.f6770q;
            this.f6764o = eVar;
            return eVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f6763n != C1557h.this.f6756s;
        }

        @Override // java.util.Iterator
        public final void remove() {
            e eVar = this.f6764o;
            if (eVar == null) {
                throw new IllegalStateException();
            }
            C1557h.this.m7351f(eVar, true);
            this.f6764o = null;
            this.f6765p = C1557h.this.f6755r;
        }
    }

    public C1557h() {
        this(f6750v, true);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m7343a(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    /* JADX INFO: renamed from: e */
    private void m7344e(e eVar, boolean z8) {
        while (eVar != null) {
            e eVar2 = eVar.f6768o;
            e eVar3 = eVar.f6769p;
            int i8 = eVar2 != null ? eVar2.f6775v : 0;
            int i9 = eVar3 != null ? eVar3.f6775v : 0;
            int i10 = i8 - i9;
            if (i10 == -2) {
                e eVar4 = eVar3.f6768o;
                e eVar5 = eVar3.f6769p;
                int i11 = (eVar4 != null ? eVar4.f6775v : 0) - (eVar5 != null ? eVar5.f6775v : 0);
                if (i11 == -1 || (i11 == 0 && !z8)) {
                    m7346i(eVar);
                } else {
                    m7347j(eVar3);
                    m7346i(eVar);
                }
                if (z8) {
                    return;
                }
            } else if (i10 == 2) {
                e eVar6 = eVar2.f6768o;
                e eVar7 = eVar2.f6769p;
                int i12 = (eVar6 != null ? eVar6.f6775v : 0) - (eVar7 != null ? eVar7.f6775v : 0);
                if (i12 == 1 || (i12 == 0 && !z8)) {
                    m7347j(eVar);
                } else {
                    m7346i(eVar2);
                    m7347j(eVar);
                }
                if (z8) {
                    return;
                }
            } else if (i10 == 0) {
                eVar.f6775v = i8 + 1;
                if (z8) {
                    return;
                }
            } else {
                eVar.f6775v = Math.max(i8, i9) + 1;
                if (!z8) {
                    return;
                }
            }
            eVar = eVar.f6767n;
        }
    }

    /* JADX INFO: renamed from: h */
    private void m7345h(e eVar, e eVar2) {
        e eVar3 = eVar.f6767n;
        eVar.f6767n = null;
        if (eVar2 != null) {
            eVar2.f6767n = eVar3;
        }
        if (eVar3 == null) {
            this.f6753p = eVar2;
        } else if (eVar3.f6768o == eVar) {
            eVar3.f6768o = eVar2;
        } else {
            eVar3.f6769p = eVar2;
        }
    }

    /* JADX INFO: renamed from: i */
    private void m7346i(e eVar) {
        e eVar2 = eVar.f6768o;
        e eVar3 = eVar.f6769p;
        e eVar4 = eVar3.f6768o;
        e eVar5 = eVar3.f6769p;
        eVar.f6769p = eVar4;
        if (eVar4 != null) {
            eVar4.f6767n = eVar;
        }
        m7345h(eVar, eVar3);
        eVar3.f6768o = eVar;
        eVar.f6767n = eVar3;
        int iMax = Math.max(eVar2 != null ? eVar2.f6775v : 0, eVar4 != null ? eVar4.f6775v : 0) + 1;
        eVar.f6775v = iMax;
        eVar3.f6775v = Math.max(iMax, eVar5 != null ? eVar5.f6775v : 0) + 1;
    }

    /* JADX INFO: renamed from: j */
    private void m7347j(e eVar) {
        e eVar2 = eVar.f6768o;
        e eVar3 = eVar.f6769p;
        e eVar4 = eVar2.f6768o;
        e eVar5 = eVar2.f6769p;
        eVar.f6768o = eVar5;
        if (eVar5 != null) {
            eVar5.f6767n = eVar;
        }
        m7345h(eVar, eVar2);
        eVar2.f6769p = eVar;
        eVar.f6767n = eVar2;
        int iMax = Math.max(eVar3 != null ? eVar3.f6775v : 0, eVar5 != null ? eVar5.f6775v : 0) + 1;
        eVar.f6775v = iMax;
        eVar2.f6775v = Math.max(iMax, eVar4 != null ? eVar4.f6775v : 0) + 1;
    }

    /* JADX INFO: renamed from: b */
    e m7348b(Object obj, boolean z8) {
        int iCompareTo;
        e eVar;
        Comparator comparator = this.f6751n;
        e eVar2 = this.f6753p;
        if (eVar2 != null) {
            Comparable comparable = comparator == f6750v ? (Comparable) obj : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(eVar2.f6772s) : comparator.compare(obj, eVar2.f6772s);
                if (iCompareTo == 0) {
                    return eVar2;
                }
                e eVar3 = iCompareTo < 0 ? eVar2.f6768o : eVar2.f6769p;
                if (eVar3 == null) {
                    break;
                }
                eVar2 = eVar3;
            }
        } else {
            iCompareTo = 0;
        }
        e eVar4 = eVar2;
        if (!z8) {
            return null;
        }
        e eVar5 = this.f6756s;
        if (eVar4 != null) {
            eVar = new e(this.f6752o, eVar4, obj, eVar5, eVar5.f6771r);
            if (iCompareTo < 0) {
                eVar4.f6768o = eVar;
            } else {
                eVar4.f6769p = eVar;
            }
            m7344e(eVar4, true);
        } else {
            if (comparator == f6750v && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName() + " is not Comparable");
            }
            eVar = new e(this.f6752o, eVar4, obj, eVar5, eVar5.f6771r);
            this.f6753p = eVar;
        }
        this.f6754q++;
        this.f6755r++;
        return eVar;
    }

    /* JADX INFO: renamed from: c */
    e m7349c(Map.Entry entry) {
        e eVarM7350d = m7350d(entry.getKey());
        if (eVarM7350d == null || !m7343a(eVarM7350d.f6774u, entry.getValue())) {
            return null;
        }
        return eVarM7350d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f6753p = null;
        this.f6754q = 0;
        this.f6755r++;
        e eVar = this.f6756s;
        eVar.f6771r = eVar;
        eVar.f6770q = eVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return m7350d(obj) != null;
    }

    /* JADX INFO: renamed from: d */
    e m7350d(Object obj) {
        if (obj != null) {
            try {
                return m7348b(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        b bVar = this.f6757t;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b();
        this.f6757t = bVar2;
        return bVar2;
    }

    /* JADX INFO: renamed from: f */
    void m7351f(e eVar, boolean z8) {
        int i8;
        if (z8) {
            e eVar2 = eVar.f6771r;
            eVar2.f6770q = eVar.f6770q;
            eVar.f6770q.f6771r = eVar2;
        }
        e eVar3 = eVar.f6768o;
        e eVar4 = eVar.f6769p;
        e eVar5 = eVar.f6767n;
        int i9 = 0;
        if (eVar3 == null || eVar4 == null) {
            if (eVar3 != null) {
                m7345h(eVar, eVar3);
                eVar.f6768o = null;
            } else if (eVar4 != null) {
                m7345h(eVar, eVar4);
                eVar.f6769p = null;
            } else {
                m7345h(eVar, null);
            }
            m7344e(eVar5, false);
            this.f6754q--;
            this.f6755r++;
            return;
        }
        e eVarM7357b = eVar3.f6775v > eVar4.f6775v ? eVar3.m7357b() : eVar4.m7356a();
        m7351f(eVarM7357b, false);
        e eVar6 = eVar.f6768o;
        if (eVar6 != null) {
            i8 = eVar6.f6775v;
            eVarM7357b.f6768o = eVar6;
            eVar6.f6767n = eVarM7357b;
            eVar.f6768o = null;
        } else {
            i8 = 0;
        }
        e eVar7 = eVar.f6769p;
        if (eVar7 != null) {
            i9 = eVar7.f6775v;
            eVarM7357b.f6769p = eVar7;
            eVar7.f6767n = eVarM7357b;
            eVar.f6769p = null;
        }
        eVarM7357b.f6775v = Math.max(i8, i9) + 1;
        m7345h(eVar, eVarM7357b);
    }

    /* JADX INFO: renamed from: g */
    e m7352g(Object obj) {
        e eVarM7350d = m7350d(obj);
        if (eVarM7350d != null) {
            m7351f(eVarM7350d, true);
        }
        return eVarM7350d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        e eVarM7350d = m7350d(obj);
        if (eVarM7350d != null) {
            return eVarM7350d.f6774u;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        c cVar = this.f6758u;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        this.f6758u = cVar2;
        return cVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        if (obj2 == null && !this.f6752o) {
            throw new NullPointerException("value == null");
        }
        e eVarM7348b = m7348b(obj, true);
        Object obj3 = eVarM7348b.f6774u;
        eVarM7348b.f6774u = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        e eVarM7352g = m7352g(obj);
        if (eVarM7352g != null) {
            return eVarM7352g.f6774u;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f6754q;
    }

    public C1557h(boolean z8) {
        this(f6750v, z8);
    }

    public C1557h(Comparator comparator, boolean z8) {
        this.f6754q = 0;
        this.f6755r = 0;
        this.f6751n = comparator == null ? f6750v : comparator;
        this.f6752o = z8;
        this.f6756s = new e(z8);
    }

    /* JADX INFO: renamed from: L5.h$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class e implements Map.Entry {

        /* JADX INFO: renamed from: n */
        e f6767n;

        /* JADX INFO: renamed from: o */
        e f6768o;

        /* JADX INFO: renamed from: p */
        e f6769p;

        /* JADX INFO: renamed from: q */
        e f6770q;

        /* JADX INFO: renamed from: r */
        e f6771r;

        /* JADX INFO: renamed from: s */
        final Object f6772s;

        /* JADX INFO: renamed from: t */
        final boolean f6773t;

        /* JADX INFO: renamed from: u */
        Object f6774u;

        /* JADX INFO: renamed from: v */
        int f6775v;

        e(boolean z8) {
            this.f6772s = null;
            this.f6773t = z8;
            this.f6771r = this;
            this.f6770q = this;
        }

        /* JADX INFO: renamed from: a */
        public e m7356a() {
            e eVar = this;
            for (e eVar2 = this.f6768o; eVar2 != null; eVar2 = eVar2.f6768o) {
                eVar = eVar2;
            }
            return eVar;
        }

        /* JADX INFO: renamed from: b */
        public e m7357b() {
            e eVar = this;
            for (e eVar2 = this.f6769p; eVar2 != null; eVar2 = eVar2.f6769p) {
                eVar = eVar2;
            }
            return eVar;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = this.f6772s;
                if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                    Object obj3 = this.f6774u;
                    if (obj3 == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (obj3.equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f6772s;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f6774u;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object obj = this.f6772s;
            int iHashCode = obj == null ? 0 : obj.hashCode();
            Object obj2 = this.f6774u;
            return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj == null && !this.f6773t) {
                throw new NullPointerException("value == null");
            }
            Object obj2 = this.f6774u;
            this.f6774u = obj;
            return obj2;
        }

        public String toString() {
            return this.f6772s + "=" + this.f6774u;
        }

        e(boolean z8, e eVar, Object obj, e eVar2, e eVar3) {
            this.f6767n = eVar;
            this.f6772s = obj;
            this.f6773t = z8;
            this.f6775v = 1;
            this.f6770q = eVar2;
            this.f6771r = eVar3;
            eVar3.f6770q = this;
            eVar2.f6771r = this;
        }
    }
}
