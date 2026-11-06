package p095K4;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.Spliterators;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: K4.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1449u extends AbstractCollection implements Serializable {

    /* JADX INFO: renamed from: n */
    private static final Object[] f6006n = new Object[0];

    /* JADX INFO: renamed from: K4.u$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static abstract class a extends b {

        /* JADX INFO: renamed from: a */
        Object[] f6007a;

        /* JADX INFO: renamed from: b */
        int f6008b;

        /* JADX INFO: renamed from: c */
        boolean f6009c;

        a(int i8) {
            AbstractC1436i.m6617b(i8, "initialCapacity");
            this.f6007a = new Object[i8];
            this.f6008b = 0;
        }

        /* JADX INFO: renamed from: g */
        private void m6709g(int i8) {
            Object[] objArr = this.f6007a;
            int iM6714c = b.m6714c(objArr.length, this.f6008b + i8);
            if (iM6714c > objArr.length || this.f6009c) {
                this.f6007a = Arrays.copyOf(this.f6007a, iM6714c);
                this.f6009c = false;
            }
        }

        @Override // p095K4.AbstractC1449u.b
        /* JADX INFO: renamed from: b */
        public b mo6710b(Iterable iterable) {
            if (iterable instanceof Collection) {
                Collection collection = (Collection) iterable;
                m6709g(collection.size());
                if (collection instanceof AbstractC1449u) {
                    this.f6008b = ((AbstractC1449u) collection).mo6348d(this.f6007a, this.f6008b);
                    return this;
                }
            }
            super.mo6710b(iterable);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m6711d(Object obj) {
            AbstractC1315o.m5662p(obj);
            m6709g(1);
            Object[] objArr = this.f6007a;
            int i8 = this.f6008b;
            this.f6008b = i8 + 1;
            objArr[i8] = obj;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m6712e(Object... objArr) {
            m6713f(objArr, objArr.length);
            return this;
        }

        /* JADX INFO: renamed from: f */
        final void m6713f(Object[] objArr, int i8) {
            AbstractC1413T.m6499c(objArr, i8);
            m6709g(i8);
            System.arraycopy(objArr, 0, this.f6007a, this.f6008b, i8);
            this.f6008b += i8;
        }
    }

    /* JADX INFO: renamed from: K4.u$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class b {
        b() {
        }

        /* JADX INFO: renamed from: c */
        static int m6714c(int i8, int i9) {
            if (i9 < 0) {
                throw new IllegalArgumentException("cannot store more than MAX_VALUE elements");
            }
            if (i9 <= i8) {
                return i8;
            }
            int iHighestOneBit = i8 + (i8 >> 1) + 1;
            if (iHighestOneBit < i9) {
                iHighestOneBit = Integer.highestOneBit(i9 - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                return Integer.MAX_VALUE;
            }
            return iHighestOneBit;
        }

        /* JADX INFO: renamed from: a */
        public abstract b mo6354a(Object obj);

        /* JADX INFO: renamed from: b */
        public b mo6710b(Iterable iterable) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                mo6354a(it.next());
            }
            return this;
        }
    }

    AbstractC1449u() {
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: b */
    public AbstractC1451w mo6347b() {
        return isEmpty() ? AbstractC1451w.m6715B() : AbstractC1451w.m6724o(toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public abstract boolean contains(Object obj);

    /* JADX INFO: renamed from: d */
    int mo6348d(Object[] objArr, int i8) {
        AbstractC1435h0 it = iterator();
        while (it.hasNext()) {
            objArr[i8] = it.next();
            i8++;
        }
        return i8;
    }

    /* JADX INFO: renamed from: e */
    Object[] mo6535e() {
        return null;
    }

    /* JADX INFO: renamed from: f */
    int mo6536f() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: l */
    int mo6537l() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: m */
    abstract boolean mo6360m();

    /* JADX INFO: renamed from: n */
    public abstract AbstractC1435h0 iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Spliterator spliterator() {
        return Spliterators.spliterator(this, 1296);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f6006n);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        AbstractC1315o.m5662p(objArr);
        int size = size();
        if (objArr.length < size) {
            Object[] objArrMo6535e = mo6535e();
            if (objArrMo6535e != null) {
                return AbstractC1416W.m6531a(objArrMo6535e, mo6537l(), mo6536f(), objArr);
            }
            objArr = AbstractC1413T.m6500d(objArr, size);
        } else if (objArr.length > size) {
            objArr[size] = null;
        }
        mo6348d(objArr, 0);
        return objArr;
    }
}
