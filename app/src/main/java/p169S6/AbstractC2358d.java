package p169S6;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: S6.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2358d extends AbstractC2356b implements List {

    /* JADX INFO: renamed from: n */
    public static final a f9757n = new a(null);

    /* JADX INFO: renamed from: S6.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m10951a(int i8, int i9, int i10) {
            if (i8 < 0 || i9 > i10) {
                throw new IndexOutOfBoundsException("startIndex: " + i8 + ", endIndex: " + i9 + ", size: " + i10);
            }
            if (i8 <= i9) {
                return;
            }
            throw new IllegalArgumentException("startIndex: " + i8 + " > endIndex: " + i9);
        }

        /* JADX INFO: renamed from: b */
        public final void m10952b(int i8, int i9) {
            if (i8 < 0 || i8 >= i9) {
                throw new IndexOutOfBoundsException("index: " + i8 + ", size: " + i9);
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m10953c(int i8, int i9) {
            if (i8 < 0 || i8 > i9) {
                throw new IndexOutOfBoundsException("index: " + i8 + ", size: " + i9);
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m10954d(int i8, int i9, int i10) {
            if (i8 < 0 || i9 > i10) {
                throw new IndexOutOfBoundsException("fromIndex: " + i8 + ", toIndex: " + i9 + ", size: " + i10);
            }
            if (i8 <= i9) {
                return;
            }
            throw new IllegalArgumentException("fromIndex: " + i8 + " > toIndex: " + i9);
        }

        /* JADX INFO: renamed from: e */
        public final int m10955e(int i8, int i9) {
            int i10 = i8 + (i8 >> 1);
            if (i10 - i9 < 0) {
                i10 = i9;
            }
            if (i10 - 2147483639 > 0) {
                return i9 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            return i10;
        }

        /* JADX INFO: renamed from: f */
        public final boolean m10956f(Collection collection, Collection collection2) {
            AbstractC6232n.m31003e(collection, "c");
            AbstractC6232n.m31003e(collection2, "other");
            if (collection.size() != collection2.size()) {
                return false;
            }
            Iterator it = collection2.iterator();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                if (!AbstractC6232n.m30999a(it2.next(), it.next())) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: g */
        public final int m10957g(Collection collection) {
            AbstractC6232n.m31003e(collection, "c");
            Iterator it = collection.iterator();
            int iHashCode = 1;
            while (it.hasNext()) {
                Object next = it.next();
                iHashCode = (iHashCode * 31) + (next != null ? next.hashCode() : 0);
            }
            return iHashCode;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: S6.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class b implements Iterator {

        /* JADX INFO: renamed from: n */
        private int f9758n;

        public b() {
        }

        /* JADX INFO: renamed from: c */
        protected final int m10958c() {
            return this.f9758n;
        }

        /* JADX INFO: renamed from: d */
        protected final void m10959d(int i8) {
            this.f9758n = i8;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f9758n < AbstractC2358d.this.size();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            AbstractC2358d abstractC2358d = AbstractC2358d.this;
            int i8 = this.f9758n;
            this.f9758n = i8 + 1;
            return abstractC2358d.get(i8);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: renamed from: S6.d$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class c extends b implements ListIterator {
        public c(int i8) {
            super();
            AbstractC2358d.f9757n.m10953c(i8, AbstractC2358d.this.size());
            m10959d(i8);
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return m10958c() > 0;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return m10958c();
        }

        @Override // java.util.ListIterator
        public Object previous() {
            if (!hasPrevious()) {
                throw new NoSuchElementException();
            }
            AbstractC2358d abstractC2358d = AbstractC2358d.this;
            m10959d(m10958c() - 1);
            return abstractC2358d.get(m10958c());
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return m10958c() - 1;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: renamed from: S6.d$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class d extends AbstractC2358d implements RandomAccess {

        /* JADX INFO: renamed from: o */
        private final AbstractC2358d f9761o;

        /* JADX INFO: renamed from: p */
        private final int f9762p;

        /* JADX INFO: renamed from: q */
        private int f9763q;

        public d(AbstractC2358d abstractC2358d, int i8, int i9) {
            AbstractC6232n.m31003e(abstractC2358d, "list");
            this.f9761o = abstractC2358d;
            this.f9762p = i8;
            AbstractC2358d.f9757n.m10954d(i8, i9, abstractC2358d.size());
            this.f9763q = i9 - i8;
        }

        @Override // p169S6.AbstractC2356b
        /* JADX INFO: renamed from: d */
        public int mo10946d() {
            return this.f9763q;
        }

        @Override // p169S6.AbstractC2358d, java.util.List
        public Object get(int i8) {
            AbstractC2358d.f9757n.m10952b(i8, this.f9763q);
            return this.f9761o.get(this.f9762p + i8);
        }

        @Override // p169S6.AbstractC2358d, java.util.List
        public List subList(int i8, int i9) {
            AbstractC2358d.f9757n.m10954d(i8, i9, this.f9763q);
            AbstractC2358d abstractC2358d = this.f9761o;
            int i10 = this.f9762p;
            return new d(abstractC2358d, i8 + i10, i10 + i9);
        }
    }

    protected AbstractC2358d() {
    }

    @Override // java.util.List
    public void add(int i8, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i8, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            return f9757n.m10956f(this, (Collection) obj);
        }
        return false;
    }

    @Override // java.util.List
    public abstract Object get(int i8);

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        return f9757n.m10957g(this);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        Iterator it = iterator();
        int i8 = 0;
        while (it.hasNext()) {
            if (AbstractC6232n.m30999a(it.next(), obj)) {
                return i8;
            }
            i8++;
        }
        return -1;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new b();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        ListIterator listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (AbstractC6232n.m30999a(listIterator.previous(), obj)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return new c(0);
    }

    @Override // java.util.List
    public Object remove(int i8) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public Object set(int i8, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public List subList(int i8, int i9) {
        return new d(this, i8, i9);
    }

    @Override // java.util.List
    public ListIterator listIterator(int i8) {
        return new c(i8);
    }
}
