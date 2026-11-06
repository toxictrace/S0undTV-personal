package p408s;

import java.lang.reflect.Array;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import p417t.AbstractC7295a;

/* JADX INFO: renamed from: s.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7161a extends C7176p implements Map {

    /* JADX INFO: renamed from: q */
    a f31186q;

    /* JADX INFO: renamed from: r */
    c f31187r;

    /* JADX INFO: renamed from: s */
    e f31188s;

    /* JADX INFO: renamed from: s.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    final class a extends AbstractSet {
        a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return C7161a.this.new d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C7161a.this.size();
        }
    }

    /* JADX INFO: renamed from: s.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    final class b extends AbstractC7168h {
        b() {
            super(C7161a.this.size());
        }

        @Override // p408s.AbstractC7168h
        /* JADX INFO: renamed from: c */
        protected Object mo33794c(int i8) {
            return C7161a.this.m33877f(i8);
        }

        @Override // p408s.AbstractC7168h
        /* JADX INFO: renamed from: d */
        protected void mo33795d(int i8) {
            C7161a.this.mo32274h(i8);
        }
    }

    /* JADX INFO: renamed from: s.a$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    final class d implements Iterator, Map.Entry {

        /* JADX INFO: renamed from: n */
        int f31192n;

        /* JADX INFO: renamed from: o */
        int f31193o = -1;

        /* JADX INFO: renamed from: p */
        boolean f31194p;

        d() {
            this.f31192n = C7161a.this.size() - 1;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.f31193o++;
            this.f31194p = true;
            return this;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!this.f31194p) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return AbstractC7295a.m34301c(entry.getKey(), C7161a.this.m33877f(this.f31193o)) && AbstractC7295a.m34301c(entry.getValue(), C7161a.this.m33878j(this.f31193o));
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            if (this.f31194p) {
                return C7161a.this.m33877f(this.f31193o);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            if (this.f31194p) {
                return C7161a.this.m33878j(this.f31193o);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f31193o < this.f31192n;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (!this.f31194p) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            Object objM33877f = C7161a.this.m33877f(this.f31193o);
            Object objM33878j = C7161a.this.m33878j(this.f31193o);
            return (objM33877f == null ? 0 : objM33877f.hashCode()) ^ (objM33878j != null ? objM33878j.hashCode() : 0);
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f31194p) {
                throw new IllegalStateException();
            }
            C7161a.this.mo32274h(this.f31193o);
            this.f31193o--;
            this.f31192n--;
            this.f31194p = false;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (this.f31194p) {
                return C7161a.this.mo32275i(this.f31193o, obj);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }
    }

    /* JADX INFO: renamed from: s.a$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    final class f extends AbstractC7168h {
        f() {
            super(C7161a.this.size());
        }

        @Override // p408s.AbstractC7168h
        /* JADX INFO: renamed from: c */
        protected Object mo33794c(int i8) {
            return C7161a.this.m33878j(i8);
        }

        @Override // p408s.AbstractC7168h
        /* JADX INFO: renamed from: d */
        protected void mo33795d(int i8) {
            C7161a.this.mo32274h(i8);
        }
    }

    public C7161a() {
    }

    /* JADX INFO: renamed from: l */
    static boolean m33790l(Set set, Object obj) {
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

    @Override // p408s.C7176p, java.util.Map
    public boolean containsKey(Object obj) {
        return super.containsKey(obj);
    }

    @Override // p408s.C7176p, java.util.Map
    public boolean containsValue(Object obj) {
        return super.containsValue(obj);
    }

    @Override // java.util.Map
    public Set entrySet() {
        a aVar = this.f31186q;
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a();
        this.f31186q = aVar2;
        return aVar2;
    }

    @Override // p408s.C7176p, java.util.Map
    public Object get(Object obj) {
        return super.get(obj);
    }

    /* JADX INFO: renamed from: k */
    public boolean m33791k(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Map
    public Set keySet() {
        c cVar = this.f31187r;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        this.f31187r = cVar2;
        return cVar2;
    }

    /* JADX INFO: renamed from: m */
    public boolean m33792m(Collection collection) {
        int size = size();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return size != size();
    }

    /* JADX INFO: renamed from: n */
    public boolean m33793n(Collection collection) {
        int size = size();
        for (int size2 = size() - 1; size2 >= 0; size2--) {
            if (!collection.contains(m33877f(size2))) {
                mo32274h(size2);
            }
        }
        return size != size();
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        m33875b(size() + map.size());
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // p408s.C7176p, java.util.Map
    public Object remove(Object obj) {
        return super.remove(obj);
    }

    @Override // java.util.Map
    public Collection values() {
        e eVar = this.f31188s;
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e();
        this.f31188s = eVar2;
        return eVar2;
    }

    public C7161a(int i8) {
        super(i8);
    }

    /* JADX INFO: renamed from: s.a$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    final class c implements Set {
        c() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            C7161a.this.clear();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return C7161a.this.containsKey(obj);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection collection) {
            return C7161a.this.m33791k(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return C7161a.m33790l(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int iHashCode = 0;
            for (int size = C7161a.this.size() - 1; size >= 0; size--) {
                Object objM33877f = C7161a.this.m33877f(size);
                iHashCode += objM33877f == null ? 0 : objM33877f.hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return C7161a.this.isEmpty();
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return C7161a.this.new b();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int iM33876d = C7161a.this.m33876d(obj);
            if (iM33876d < 0) {
                return false;
            }
            C7161a.this.mo32274h(iM33876d);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection collection) {
            return C7161a.this.m33792m(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection collection) {
            return C7161a.this.m33793n(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return C7161a.this.size();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            int size = C7161a.this.size();
            Object[] objArr = new Object[size];
            for (int i8 = 0; i8 < size; i8++) {
                objArr[i8] = C7161a.this.m33877f(i8);
            }
            return objArr;
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            int size = size();
            if (objArr.length < size) {
                objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), size);
            }
            for (int i8 = 0; i8 < size; i8++) {
                objArr[i8] = C7161a.this.m33877f(i8);
            }
            if (objArr.length > size) {
                objArr[size] = null;
            }
            return objArr;
        }
    }

    /* JADX INFO: renamed from: s.a$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    final class e implements Collection {
        e() {
        }

        @Override // java.util.Collection
        public boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public void clear() {
            C7161a.this.clear();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return C7161a.this.m33874a(obj) >= 0;
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection collection) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return C7161a.this.isEmpty();
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return C7161a.this.new f();
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            int iM33874a = C7161a.this.m33874a(obj);
            if (iM33874a < 0) {
                return false;
            }
            C7161a.this.mo32274h(iM33874a);
            return true;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection collection) {
            int size = C7161a.this.size();
            int i8 = 0;
            boolean z8 = false;
            while (i8 < size) {
                if (collection.contains(C7161a.this.m33878j(i8))) {
                    C7161a.this.mo32274h(i8);
                    i8--;
                    size--;
                    z8 = true;
                }
                i8++;
            }
            return z8;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection collection) {
            int size = C7161a.this.size();
            int i8 = 0;
            boolean z8 = false;
            while (i8 < size) {
                if (!collection.contains(C7161a.this.m33878j(i8))) {
                    C7161a.this.mo32274h(i8);
                    i8--;
                    size--;
                    z8 = true;
                }
                i8++;
            }
            return z8;
        }

        @Override // java.util.Collection
        public int size() {
            return C7161a.this.size();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            int size = C7161a.this.size();
            Object[] objArr = new Object[size];
            for (int i8 = 0; i8 < size; i8++) {
                objArr[i8] = C7161a.this.m33878j(i8);
            }
            return objArr;
        }

        @Override // java.util.Collection
        public Object[] toArray(Object[] objArr) {
            int size = size();
            if (objArr.length < size) {
                objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), size);
            }
            for (int i8 = 0; i8 < size; i8++) {
                objArr[i8] = C7161a.this.m33878j(i8);
            }
            if (objArr.length > size) {
                objArr[size] = null;
            }
            return objArr;
        }
    }

    public C7161a(C7176p c7176p) {
        super(c7176p);
    }
}
