package androidx.datastore.preferences.protobuf;

import android.support.v4.media.session.AbstractC3307b;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.b0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3517b0 extends AbstractMap {

    /* JADX INFO: renamed from: n */
    private List f15176n;

    /* JADX INFO: renamed from: o */
    private Map f15177o;

    /* JADX INFO: renamed from: p */
    private boolean f15178p;

    /* JADX INFO: renamed from: q */
    private volatile f f15179q;

    /* JADX INFO: renamed from: r */
    private Map f15180r;

    /* JADX INFO: renamed from: s */
    private volatile c f15181s;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.b0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC3517b0 {
        a() {
            super(null);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3517b0
        /* JADX INFO: renamed from: p */
        public void mo16271p() {
            if (!m16270o()) {
                if (m16267k() > 0) {
                    AbstractC3307b.m14783a(m16266j(0).getKey());
                    throw null;
                }
                Iterator it = m16269m().iterator();
                if (it.hasNext()) {
                    AbstractC3307b.m14783a(((Map.Entry) it.next()).getKey());
                    throw null;
                }
            }
            super.mo16271p();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.m16272r((Comparable) obj, obj2);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.b0$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class c extends f {
        private c() {
            super(AbstractC3517b0.this, null);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3517b0.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new b(AbstractC3517b0.this, null);
        }

        /* synthetic */ c(AbstractC3517b0 abstractC3517b0, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.b0$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class d implements Map.Entry, Comparable {

        /* JADX INFO: renamed from: n */
        private final Comparable f15186n;

        /* JADX INFO: renamed from: o */
        private Object f15187o;

        d(AbstractC3517b0 abstractC3517b0, Map.Entry entry) {
            this((Comparable) entry.getKey(), entry.getValue());
        }

        /* JADX INFO: renamed from: f */
        private boolean m16275f(Object obj, Object obj2) {
            if (obj == null) {
                return obj2 == null;
            }
            return obj.equals(obj2);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return getKey().compareTo(dVar.getKey());
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return m16275f(this.f15186n, entry.getKey()) && m16275f(this.f15187o, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f15187o;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Comparable comparable = this.f15186n;
            int iHashCode = comparable == null ? 0 : comparable.hashCode();
            Object obj = this.f15187o;
            return iHashCode ^ (obj != null ? obj.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Comparable getKey() {
            return this.f15186n;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            AbstractC3517b0.this.m16260g();
            Object obj2 = this.f15187o;
            this.f15187o = obj;
            return obj2;
        }

        public String toString() {
            return this.f15186n + "=" + this.f15187o;
        }

        d(Comparable comparable, Object obj) {
            this.f15186n = comparable;
            this.f15187o = obj;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.b0$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class f extends AbstractSet {
        private f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry entry) {
            if (contains(entry)) {
                return false;
            }
            AbstractC3517b0.this.m16272r((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            AbstractC3517b0.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = AbstractC3517b0.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new e(AbstractC3517b0.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            AbstractC3517b0.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return AbstractC3517b0.this.size();
        }

        /* synthetic */ f(AbstractC3517b0 abstractC3517b0, a aVar) {
            this();
        }
    }

    /* synthetic */ AbstractC3517b0(a aVar) {
        this();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    private int m16259f(Comparable comparable) {
        int i8;
        int i9;
        int i10;
        int iCompareTo;
        int size = this.f15176n.size();
        int i11 = size - 1;
        if (i11 < 0) {
            i8 = 0;
            while (i8 <= i11) {
                i10 = (i8 + i11) / 2;
                iCompareTo = comparable.compareTo(((d) this.f15176n.get(i10)).getKey());
                if (iCompareTo < 0) {
                    i11 = i10 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i10;
                    }
                    i8 = i10 + 1;
                }
            }
            i9 = i8 + 1;
        } else {
            int iCompareTo2 = comparable.compareTo(((d) this.f15176n.get(i11)).getKey());
            if (iCompareTo2 > 0) {
                i9 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i11;
                }
                i8 = 0;
                while (i8 <= i11) {
                    i10 = (i8 + i11) / 2;
                    iCompareTo = comparable.compareTo(((d) this.f15176n.get(i10)).getKey());
                    if (iCompareTo < 0) {
                        i11 = i10 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i10;
                        }
                        i8 = i10 + 1;
                    }
                }
                i9 = i8 + 1;
            }
        }
        return -i9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m16260g() {
        if (this.f15178p) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: i */
    private void m16261i() {
        m16260g();
        if (!this.f15176n.isEmpty() || (this.f15176n instanceof ArrayList)) {
            return;
        }
        this.f15176n = new ArrayList(16);
    }

    /* JADX INFO: renamed from: n */
    private SortedMap m16262n() {
        m16260g();
        if (this.f15177o.isEmpty() && !(this.f15177o instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f15177o = treeMap;
            this.f15180r = treeMap.descendingMap();
        }
        return (SortedMap) this.f15177o;
    }

    /* JADX INFO: renamed from: q */
    static AbstractC3517b0 m16263q() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public Object m16264s(int i8) {
        m16260g();
        Object value = ((d) this.f15176n.remove(i8)).getValue();
        if (!this.f15177o.isEmpty()) {
            Iterator it = m16262n().entrySet().iterator();
            this.f15176n.add(new d(this, (Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        m16260g();
        if (!this.f15176n.isEmpty()) {
            this.f15176n.clear();
        }
        if (this.f15177o.isEmpty()) {
            return;
        }
        this.f15177o.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m16259f(comparable) >= 0 || this.f15177o.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.f15179q == null) {
            this.f15179q = new f(this, null);
        }
        return this.f15179q;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC3517b0)) {
            return super.equals(obj);
        }
        AbstractC3517b0 abstractC3517b0 = (AbstractC3517b0) obj;
        int size = size();
        if (size != abstractC3517b0.size()) {
            return false;
        }
        int iM16267k = m16267k();
        if (iM16267k != abstractC3517b0.m16267k()) {
            return entrySet().equals(abstractC3517b0.entrySet());
        }
        for (int i8 = 0; i8 < iM16267k; i8++) {
            if (!m16266j(i8).equals(abstractC3517b0.m16266j(i8))) {
                return false;
            }
        }
        if (iM16267k != size) {
            return this.f15177o.equals(abstractC3517b0.f15177o);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM16259f = m16259f(comparable);
        return iM16259f >= 0 ? ((d) this.f15176n.get(iM16259f)).getValue() : this.f15177o.get(comparable);
    }

    /* JADX INFO: renamed from: h */
    Set m16265h() {
        if (this.f15181s == null) {
            this.f15181s = new c(this, null);
        }
        return this.f15181s;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iM16267k = m16267k();
        int iHashCode = 0;
        for (int i8 = 0; i8 < iM16267k; i8++) {
            iHashCode += ((d) this.f15176n.get(i8)).hashCode();
        }
        return m16268l() > 0 ? iHashCode + this.f15177o.hashCode() : iHashCode;
    }

    /* JADX INFO: renamed from: j */
    public Map.Entry m16266j(int i8) {
        return (Map.Entry) this.f15176n.get(i8);
    }

    /* JADX INFO: renamed from: k */
    public int m16267k() {
        return this.f15176n.size();
    }

    /* JADX INFO: renamed from: l */
    public int m16268l() {
        return this.f15177o.size();
    }

    /* JADX INFO: renamed from: m */
    public Iterable m16269m() {
        return this.f15177o.isEmpty() ? Collections.EMPTY_SET : this.f15177o.entrySet();
    }

    /* JADX INFO: renamed from: o */
    public boolean m16270o() {
        return this.f15178p;
    }

    /* JADX INFO: renamed from: p */
    public void mo16271p() {
        if (this.f15178p) {
            return;
        }
        this.f15177o = this.f15177o.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f15177o);
        this.f15180r = this.f15180r.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f15180r);
        this.f15178p = true;
    }

    /* JADX INFO: renamed from: r */
    public Object m16272r(Comparable comparable, Object obj) {
        m16260g();
        int iM16259f = m16259f(comparable);
        if (iM16259f >= 0) {
            return ((d) this.f15176n.get(iM16259f)).setValue(obj);
        }
        m16261i();
        int i8 = -(iM16259f + 1);
        if (i8 >= 16) {
            return m16262n().put(comparable, obj);
        }
        if (this.f15176n.size() == 16) {
            d dVar = (d) this.f15176n.remove(15);
            m16262n().put(dVar.getKey(), dVar.getValue());
        }
        this.f15176n.add(i8, new d(comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        m16260g();
        Comparable comparable = (Comparable) obj;
        int iM16259f = m16259f(comparable);
        if (iM16259f >= 0) {
            return m16264s(iM16259f);
        }
        if (this.f15177o.isEmpty()) {
            return null;
        }
        return this.f15177o.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f15176n.size() + this.f15177o.size();
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.b0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class b implements Iterator {

        /* JADX INFO: renamed from: n */
        private int f15182n;

        /* JADX INFO: renamed from: o */
        private Iterator f15183o;

        private b() {
            this.f15182n = AbstractC3517b0.this.f15176n.size();
        }

        /* JADX INFO: renamed from: c */
        private Iterator m16273c() {
            if (this.f15183o == null) {
                this.f15183o = AbstractC3517b0.this.f15180r.entrySet().iterator();
            }
            return this.f15183o;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (m16273c().hasNext()) {
                return (Map.Entry) m16273c().next();
            }
            List list = AbstractC3517b0.this.f15176n;
            int i8 = this.f15182n - 1;
            this.f15182n = i8;
            return (Map.Entry) list.get(i8);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i8 = this.f15182n;
            return (i8 > 0 && i8 <= AbstractC3517b0.this.f15176n.size()) || m16273c().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        /* synthetic */ b(AbstractC3517b0 abstractC3517b0, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.b0$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class e implements Iterator {

        /* JADX INFO: renamed from: n */
        private int f15189n;

        /* JADX INFO: renamed from: o */
        private boolean f15190o;

        /* JADX INFO: renamed from: p */
        private Iterator f15191p;

        private e() {
            this.f15189n = -1;
        }

        /* JADX INFO: renamed from: c */
        private Iterator m16278c() {
            if (this.f15191p == null) {
                this.f15191p = AbstractC3517b0.this.f15177o.entrySet().iterator();
            }
            return this.f15191p;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            this.f15190o = true;
            int i8 = this.f15189n + 1;
            this.f15189n = i8;
            return i8 < AbstractC3517b0.this.f15176n.size() ? (Map.Entry) AbstractC3517b0.this.f15176n.get(this.f15189n) : (Map.Entry) m16278c().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f15189n + 1 < AbstractC3517b0.this.f15176n.size() || (!AbstractC3517b0.this.f15177o.isEmpty() && m16278c().hasNext());
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f15190o) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f15190o = false;
            AbstractC3517b0.this.m16260g();
            if (this.f15189n >= AbstractC3517b0.this.f15176n.size()) {
                m16278c().remove();
                return;
            }
            AbstractC3517b0 abstractC3517b0 = AbstractC3517b0.this;
            int i8 = this.f15189n;
            this.f15189n = i8 - 1;
            abstractC3517b0.m16264s(i8);
        }

        /* synthetic */ e(AbstractC3517b0 abstractC3517b0, a aVar) {
            this();
        }
    }

    private AbstractC3517b0() {
        this.f15176n = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        this.f15177o = map;
        this.f15180r = map;
    }
}
