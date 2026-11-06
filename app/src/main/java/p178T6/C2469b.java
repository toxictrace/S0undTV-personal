package p178T6;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import p169S6.AbstractC2358d;
import p169S6.AbstractC2360f;
import p169S6.AbstractC2364j;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: T6.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2469b extends AbstractC2360f implements List, RandomAccess, Serializable {

    /* JADX INFO: renamed from: q */
    private static final b f10433q = new b(null);

    /* JADX INFO: renamed from: r */
    private static final C2469b f10434r;

    /* JADX INFO: renamed from: n */
    private Object[] f10435n;

    /* JADX INFO: renamed from: o */
    private int f10436o;

    /* JADX INFO: renamed from: p */
    private boolean f10437p;

    /* JADX INFO: renamed from: T6.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends AbstractC2360f implements List, RandomAccess, Serializable {

        /* JADX INFO: renamed from: n */
        private Object[] f10438n;

        /* JADX INFO: renamed from: o */
        private final int f10439o;

        /* JADX INFO: renamed from: p */
        private int f10440p;

        /* JADX INFO: renamed from: q */
        private final a f10441q;

        /* JADX INFO: renamed from: r */
        private final C2469b f10442r;

        /* JADX INFO: renamed from: T6.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        private static final class C8059a implements ListIterator {

            /* JADX INFO: renamed from: n */
            private final a f10443n;

            /* JADX INFO: renamed from: o */
            private int f10444o;

            /* JADX INFO: renamed from: p */
            private int f10445p;

            /* JADX INFO: renamed from: q */
            private int f10446q;

            public C8059a(a aVar, int i8) {
                AbstractC6232n.m31003e(aVar, "list");
                this.f10443n = aVar;
                this.f10444o = i8;
                this.f10445p = -1;
                this.f10446q = ((AbstractList) aVar).modCount;
            }

            /* JADX INFO: renamed from: c */
            private final void m11640c() {
                if (((AbstractList) this.f10443n.f10442r).modCount != this.f10446q) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.ListIterator
            public void add(Object obj) {
                m11640c();
                a aVar = this.f10443n;
                int i8 = this.f10444o;
                this.f10444o = i8 + 1;
                aVar.add(i8, obj);
                this.f10445p = -1;
                this.f10446q = ((AbstractList) this.f10443n).modCount;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                return this.f10444o < this.f10443n.f10440p;
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return this.f10444o > 0;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public Object next() {
                m11640c();
                if (this.f10444o >= this.f10443n.f10440p) {
                    throw new NoSuchElementException();
                }
                int i8 = this.f10444o;
                this.f10444o = i8 + 1;
                this.f10445p = i8;
                return this.f10443n.f10438n[this.f10443n.f10439o + this.f10445p];
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return this.f10444o;
            }

            @Override // java.util.ListIterator
            public Object previous() {
                m11640c();
                int i8 = this.f10444o;
                if (i8 <= 0) {
                    throw new NoSuchElementException();
                }
                int i9 = i8 - 1;
                this.f10444o = i9;
                this.f10445p = i9;
                return this.f10443n.f10438n[this.f10443n.f10439o + this.f10445p];
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return this.f10444o - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                m11640c();
                int i8 = this.f10445p;
                if (i8 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                this.f10443n.mo10962d(i8);
                this.f10444o = this.f10445p;
                this.f10445p = -1;
                this.f10446q = ((AbstractList) this.f10443n).modCount;
            }

            @Override // java.util.ListIterator
            public void set(Object obj) {
                m11640c();
                int i8 = this.f10445p;
                if (i8 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                this.f10443n.set(i8, obj);
            }
        }

        public a(Object[] objArr, int i8, int i9, a aVar, C2469b c2469b) {
            AbstractC6232n.m31003e(objArr, "backing");
            AbstractC6232n.m31003e(c2469b, "root");
            this.f10438n = objArr;
            this.f10439o = i8;
            this.f10440p = i9;
            this.f10441q = aVar;
            this.f10442r = c2469b;
            ((AbstractList) this).modCount = ((AbstractList) c2469b).modCount;
        }

        /* JADX INFO: renamed from: A */
        private final void m11625A(int i8, int i9) {
            if (i9 > 0) {
                m11638y();
            }
            a aVar = this.f10441q;
            if (aVar != null) {
                aVar.m11625A(i8, i9);
            } else {
                this.f10442r.m11610G(i8, i9);
            }
            this.f10440p -= i9;
        }

        /* JADX INFO: renamed from: B */
        private final int m11626B(int i8, int i9, Collection collection, boolean z8) {
            a aVar = this.f10441q;
            int iM11626B = aVar != null ? aVar.m11626B(i8, i9, collection, z8) : this.f10442r.m11611H(i8, i9, collection, z8);
            if (iM11626B > 0) {
                m11638y();
            }
            this.f10440p -= iM11626B;
            return iM11626B;
        }

        /* JADX INFO: renamed from: o */
        private final void m11632o(int i8, Collection collection, int i9) {
            m11638y();
            a aVar = this.f10441q;
            if (aVar != null) {
                aVar.m11632o(i8, collection, i9);
            } else {
                this.f10442r.m11621w(i8, collection, i9);
            }
            this.f10438n = this.f10442r.f10435n;
            this.f10440p += i9;
        }

        /* JADX INFO: renamed from: r */
        private final void m11633r(int i8, Object obj) {
            m11638y();
            a aVar = this.f10441q;
            if (aVar != null) {
                aVar.m11633r(i8, obj);
            } else {
                this.f10442r.m11622x(i8, obj);
            }
            this.f10438n = this.f10442r.f10435n;
            this.f10440p++;
        }

        /* JADX INFO: renamed from: u */
        private final void m11634u() {
            if (((AbstractList) this.f10442r).modCount != ((AbstractList) this).modCount) {
                throw new ConcurrentModificationException();
            }
        }

        /* JADX INFO: renamed from: v */
        private final void m11635v() {
            if (m11637x()) {
                throw new UnsupportedOperationException();
            }
        }

        /* JADX INFO: renamed from: w */
        private final boolean m11636w(List list) {
            return AbstractC2470c.m11649h(this.f10438n, this.f10439o, this.f10440p, list);
        }

        /* JADX INFO: renamed from: x */
        private final boolean m11637x() {
            return this.f10442r.f10437p;
        }

        /* JADX INFO: renamed from: y */
        private final void m11638y() {
            ((AbstractList) this).modCount++;
        }

        /* JADX INFO: renamed from: z */
        private final Object m11639z(int i8) {
            m11638y();
            a aVar = this.f10441q;
            Object objM11639z = aVar != null ? aVar.m11639z(i8) : this.f10442r.m11609F(i8);
            this.f10440p--;
            return objM11639z;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(Object obj) {
            m11635v();
            m11634u();
            m11633r(this.f10439o + this.f10440p, obj);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean addAll(Collection collection) {
            AbstractC6232n.m31003e(collection, "elements");
            m11635v();
            m11634u();
            int size = collection.size();
            m11632o(this.f10439o + this.f10440p, collection, size);
            return size > 0;
        }

        @Override // p169S6.AbstractC2360f
        /* JADX INFO: renamed from: b */
        public int mo10961b() {
            m11634u();
            return this.f10440p;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            m11635v();
            m11634u();
            m11625A(this.f10439o, this.f10440p);
        }

        @Override // p169S6.AbstractC2360f
        /* JADX INFO: renamed from: d */
        public Object mo10962d(int i8) {
            m11635v();
            m11634u();
            AbstractC2358d.f9757n.m10952b(i8, this.f10440p);
            return m11639z(this.f10439o + i8);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            m11634u();
            if (obj != this) {
                return (obj instanceof List) && m11636w((List) obj);
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i8) {
            m11634u();
            AbstractC2358d.f9757n.m10952b(i8, this.f10440p);
            return this.f10438n[this.f10439o + i8];
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            m11634u();
            return AbstractC2470c.m11650i(this.f10438n, this.f10439o, this.f10440p);
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            m11634u();
            for (int i8 = 0; i8 < this.f10440p; i8++) {
                if (AbstractC6232n.m30999a(this.f10438n[this.f10439o + i8], obj)) {
                    return i8;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            m11634u();
            return this.f10440p == 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator iterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            m11634u();
            for (int i8 = this.f10440p - 1; i8 >= 0; i8--) {
                if (AbstractC6232n.m30999a(this.f10438n[this.f10439o + i8], obj)) {
                    return i8;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean remove(Object obj) {
            m11635v();
            m11634u();
            int iIndexOf = indexOf(obj);
            if (iIndexOf >= 0) {
                mo10962d(iIndexOf);
            }
            return iIndexOf >= 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean removeAll(Collection collection) {
            AbstractC6232n.m31003e(collection, "elements");
            m11635v();
            m11634u();
            return m11626B(this.f10439o, this.f10440p, collection, false) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean retainAll(Collection collection) {
            AbstractC6232n.m31003e(collection, "elements");
            m11635v();
            m11634u();
            return m11626B(this.f10439o, this.f10440p, collection, true) > 0;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object set(int i8, Object obj) {
            m11635v();
            m11634u();
            AbstractC2358d.f9757n.m10952b(i8, this.f10440p);
            Object[] objArr = this.f10438n;
            int i9 = this.f10439o;
            Object obj2 = objArr[i9 + i8];
            objArr[i9 + i8] = obj;
            return obj2;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i8, int i9) {
            AbstractC2358d.f9757n.m10954d(i8, i9, this.f10440p);
            return new a(this.f10438n, this.f10439o + i8, i9 - i8, this, this.f10442r);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray(Object[] objArr) {
            AbstractC6232n.m31003e(objArr, "array");
            m11634u();
            int length = objArr.length;
            int i8 = this.f10440p;
            if (length >= i8) {
                Object[] objArr2 = this.f10438n;
                int i9 = this.f10439o;
                AbstractC2364j.m10986i(objArr2, objArr, 0, i9, i8 + i9);
                return AbstractC2370p.m11031e(this.f10440p, objArr);
            }
            Object[] objArr3 = this.f10438n;
            int i10 = this.f10439o;
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr3, i10, i8 + i10, objArr.getClass());
            AbstractC6232n.m31002d(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            m11634u();
            return AbstractC2470c.m11651j(this.f10438n, this.f10439o, this.f10440p, this);
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i8) {
            m11634u();
            AbstractC2358d.f9757n.m10953c(i8, this.f10440p);
            return new C8059a(this, i8);
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int i8, Object obj) {
            m11635v();
            m11634u();
            AbstractC2358d.f9757n.m10953c(i8, this.f10440p);
            m11633r(this.f10439o + i8, obj);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int i8, Collection collection) {
            AbstractC6232n.m31003e(collection, "elements");
            m11635v();
            m11634u();
            AbstractC2358d.f9757n.m10953c(i8, this.f10440p);
            int size = collection.size();
            m11632o(this.f10439o + i8, collection, size);
            return size > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray() {
            m11634u();
            Object[] objArr = this.f10438n;
            int i8 = this.f10439o;
            return AbstractC2364j.m10991n(objArr, i8, this.f10440p + i8);
        }
    }

    /* JADX INFO: renamed from: T6.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b {
        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: T6.b$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c implements ListIterator {

        /* JADX INFO: renamed from: n */
        private final C2469b f10447n;

        /* JADX INFO: renamed from: o */
        private int f10448o;

        /* JADX INFO: renamed from: p */
        private int f10449p;

        /* JADX INFO: renamed from: q */
        private int f10450q;

        public c(C2469b c2469b, int i8) {
            AbstractC6232n.m31003e(c2469b, "list");
            this.f10447n = c2469b;
            this.f10448o = i8;
            this.f10449p = -1;
            this.f10450q = ((AbstractList) c2469b).modCount;
        }

        /* JADX INFO: renamed from: c */
        private final void m11641c() {
            if (((AbstractList) this.f10447n).modCount != this.f10450q) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            m11641c();
            C2469b c2469b = this.f10447n;
            int i8 = this.f10448o;
            this.f10448o = i8 + 1;
            c2469b.add(i8, obj);
            this.f10449p = -1;
            this.f10450q = ((AbstractList) this.f10447n).modCount;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f10448o < this.f10447n.f10436o;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f10448o > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            m11641c();
            if (this.f10448o >= this.f10447n.f10436o) {
                throw new NoSuchElementException();
            }
            int i8 = this.f10448o;
            this.f10448o = i8 + 1;
            this.f10449p = i8;
            return this.f10447n.f10435n[this.f10449p];
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f10448o;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            m11641c();
            int i8 = this.f10448o;
            if (i8 <= 0) {
                throw new NoSuchElementException();
            }
            int i9 = i8 - 1;
            this.f10448o = i9;
            this.f10449p = i9;
            return this.f10447n.f10435n[this.f10449p];
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f10448o - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            m11641c();
            int i8 = this.f10449p;
            if (i8 == -1) {
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
            }
            this.f10447n.mo10962d(i8);
            this.f10448o = this.f10449p;
            this.f10449p = -1;
            this.f10450q = ((AbstractList) this.f10447n).modCount;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            m11641c();
            int i8 = this.f10449p;
            if (i8 == -1) {
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
            }
            this.f10447n.set(i8, obj);
        }
    }

    static {
        C2469b c2469b = new C2469b(0);
        c2469b.f10437p = true;
        f10434r = c2469b;
    }

    public C2469b(int i8) {
        this.f10435n = AbstractC2470c.m11645d(i8);
    }

    /* JADX INFO: renamed from: A */
    private final boolean m11604A(List list) {
        return AbstractC2470c.m11649h(this.f10435n, 0, this.f10436o, list);
    }

    /* JADX INFO: renamed from: B */
    private final void m11605B(int i8) {
        if (i8 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f10435n;
        if (i8 > objArr.length) {
            this.f10435n = AbstractC2470c.m11646e(this.f10435n, AbstractC2358d.f9757n.m10955e(objArr.length, i8));
        }
    }

    /* JADX INFO: renamed from: C */
    private final void m11606C(int i8) {
        m11605B(this.f10436o + i8);
    }

    /* JADX INFO: renamed from: D */
    private final void m11607D(int i8, int i9) {
        m11606C(i9);
        Object[] objArr = this.f10435n;
        AbstractC2364j.m10986i(objArr, objArr, i8 + i9, i8, this.f10436o);
        this.f10436o += i9;
    }

    /* JADX INFO: renamed from: E */
    private final void m11608E() {
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public final Object m11609F(int i8) {
        m11608E();
        Object[] objArr = this.f10435n;
        Object obj = objArr[i8];
        AbstractC2364j.m10986i(objArr, objArr, i8, i8 + 1, this.f10436o);
        AbstractC2470c.m11647f(this.f10435n, this.f10436o - 1);
        this.f10436o--;
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public final void m11610G(int i8, int i9) {
        if (i9 > 0) {
            m11608E();
        }
        Object[] objArr = this.f10435n;
        AbstractC2364j.m10986i(objArr, objArr, i8, i8 + i9, this.f10436o);
        Object[] objArr2 = this.f10435n;
        int i10 = this.f10436o;
        AbstractC2470c.m11648g(objArr2, i10 - i9, i10);
        this.f10436o -= i9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public final int m11611H(int i8, int i9, Collection collection, boolean z8) {
        int i10 = 0;
        int i11 = 0;
        while (i10 < i9) {
            int i12 = i8 + i10;
            if (collection.contains(this.f10435n[i12]) == z8) {
                Object[] objArr = this.f10435n;
                i10++;
                objArr[i11 + i8] = objArr[i12];
                i11++;
            } else {
                i10++;
            }
        }
        int i13 = i9 - i11;
        Object[] objArr2 = this.f10435n;
        AbstractC2364j.m10986i(objArr2, objArr2, i8 + i11, i9 + i8, this.f10436o);
        Object[] objArr3 = this.f10435n;
        int i14 = this.f10436o;
        AbstractC2470c.m11648g(objArr3, i14 - i13, i14);
        if (i13 > 0) {
            m11608E();
        }
        this.f10436o -= i13;
        return i13;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public final void m11621w(int i8, Collection collection, int i9) {
        m11608E();
        m11607D(i8, i9);
        Iterator it = collection.iterator();
        for (int i10 = 0; i10 < i9; i10++) {
            this.f10435n[i8 + i10] = it.next();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public final void m11622x(int i8, Object obj) {
        m11608E();
        m11607D(i8, 1);
        this.f10435n[i8] = obj;
    }

    /* JADX INFO: renamed from: z */
    private final void m11623z() {
        if (this.f10437p) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        m11623z();
        m11622x(this.f10436o, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        AbstractC6232n.m31003e(collection, "elements");
        m11623z();
        int size = collection.size();
        m11621w(this.f10436o, collection, size);
        return size > 0;
    }

    @Override // p169S6.AbstractC2360f
    /* JADX INFO: renamed from: b */
    public int mo10961b() {
        return this.f10436o;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        m11623z();
        m11610G(0, this.f10436o);
    }

    @Override // p169S6.AbstractC2360f
    /* JADX INFO: renamed from: d */
    public Object mo10962d(int i8) {
        m11623z();
        AbstractC2358d.f9757n.m10952b(i8, this.f10436o);
        return m11609F(i8);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof List) && m11604A((List) obj);
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i8) {
        AbstractC2358d.f9757n.m10952b(i8, this.f10436o);
        return this.f10435n[i8];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        return AbstractC2470c.m11650i(this.f10435n, 0, this.f10436o);
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        for (int i8 = 0; i8 < this.f10436o; i8++) {
            if (AbstractC6232n.m30999a(this.f10435n[i8], obj)) {
                return i8;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.f10436o == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        for (int i8 = this.f10436o - 1; i8 >= 0; i8--) {
            if (AbstractC6232n.m30999a(this.f10435n[i8], obj)) {
                return i8;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        m11623z();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            mo10962d(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        AbstractC6232n.m31003e(collection, "elements");
        m11623z();
        return m11611H(0, this.f10436o, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        AbstractC6232n.m31003e(collection, "elements");
        m11623z();
        return m11611H(0, this.f10436o, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i8, Object obj) {
        m11623z();
        AbstractC2358d.f9757n.m10952b(i8, this.f10436o);
        Object[] objArr = this.f10435n;
        Object obj2 = objArr[i8];
        objArr[i8] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public List subList(int i8, int i9) {
        AbstractC2358d.f9757n.m10954d(i8, i9, this.f10436o);
        return new a(this.f10435n, i8, i9 - i8, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        AbstractC6232n.m31003e(objArr, "array");
        int length = objArr.length;
        int i8 = this.f10436o;
        if (length >= i8) {
            AbstractC2364j.m10986i(this.f10435n, objArr, 0, 0, i8);
            return AbstractC2370p.m11031e(this.f10436o, objArr);
        }
        Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f10435n, 0, i8, objArr.getClass());
        AbstractC6232n.m31002d(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return AbstractC2470c.m11651j(this.f10435n, 0, this.f10436o, this);
    }

    /* JADX INFO: renamed from: y */
    public final List m11624y() {
        m11623z();
        this.f10437p = true;
        return this.f10436o > 0 ? this : f10434r;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i8) {
        AbstractC2358d.f9757n.m10953c(i8, this.f10436o);
        return new c(this, i8);
    }

    public /* synthetic */ C2469b(int i8, int i9, AbstractC6226h abstractC6226h) {
        this((i9 & 1) != 0 ? 10 : i8);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i8, Object obj) {
        m11623z();
        AbstractC2358d.f9757n.m10953c(i8, this.f10436o);
        m11622x(i8, obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i8, Collection collection) {
        AbstractC6232n.m31003e(collection, "elements");
        m11623z();
        AbstractC2358d.f9757n.m10953c(i8, this.f10436o);
        int size = collection.size();
        m11621w(i8, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return AbstractC2364j.m10991n(this.f10435n, 0, this.f10436o);
    }
}
