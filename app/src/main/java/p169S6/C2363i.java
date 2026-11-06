package p169S6;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p352l7.AbstractC6584d;

/* JADX INFO: renamed from: S6.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2363i extends AbstractC2360f {

    /* JADX INFO: renamed from: q */
    public static final a f9766q = new a(null);

    /* JADX INFO: renamed from: r */
    private static final Object[] f9767r = new Object[0];

    /* JADX INFO: renamed from: n */
    private int f9768n;

    /* JADX INFO: renamed from: o */
    private Object[] f9769o;

    /* JADX INFO: renamed from: p */
    private int f9770p;

    /* JADX INFO: renamed from: S6.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    public C2363i(int i8) {
        Object[] objArr;
        if (i8 == 0) {
            objArr = f9767r;
        } else {
            if (i8 <= 0) {
                throw new IllegalArgumentException("Illegal Capacity: " + i8);
            }
            objArr = new Object[i8];
        }
        this.f9769o = objArr;
    }

    /* JADX INFO: renamed from: e */
    private final void m10965e(int i8, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f9769o.length;
        while (i8 < length && it.hasNext()) {
            this.f9769o[i8] = it.next();
            i8++;
        }
        int i9 = this.f9768n;
        for (int i10 = 0; i10 < i9 && it.hasNext(); i10++) {
            this.f9769o[i10] = it.next();
        }
        this.f9770p = size() + collection.size();
    }

    /* JADX INFO: renamed from: f */
    private final void m10966f(int i8) {
        Object[] objArr = new Object[i8];
        Object[] objArr2 = this.f9769o;
        AbstractC2367m.m10986i(objArr2, objArr, 0, this.f9768n, objArr2.length);
        Object[] objArr3 = this.f9769o;
        int length = objArr3.length;
        int i9 = this.f9768n;
        AbstractC2367m.m10986i(objArr3, objArr, length - i9, 0, i9);
        this.f9768n = 0;
        this.f9769o = objArr;
    }

    /* JADX INFO: renamed from: l */
    private final int m10967l(int i8) {
        return i8 == 0 ? AbstractC2368n.m11004D(this.f9769o) : i8 - 1;
    }

    /* JADX INFO: renamed from: m */
    private final void m10968m(int i8) {
        if (i8 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f9769o;
        if (i8 <= objArr.length) {
            return;
        }
        if (objArr == f9767r) {
            this.f9769o = new Object[AbstractC6584d.m32088b(i8, 10)];
        } else {
            m10966f(AbstractC2358d.f9757n.m10955e(objArr.length, i8));
        }
    }

    /* JADX INFO: renamed from: n */
    private final int m10969n(int i8) {
        if (i8 == AbstractC2368n.m11004D(this.f9769o)) {
            return 0;
        }
        return i8 + 1;
    }

    /* JADX INFO: renamed from: o */
    private final int m10970o(int i8) {
        return i8 < 0 ? i8 + this.f9769o.length : i8;
    }

    /* JADX INFO: renamed from: r */
    private final void m10971r(int i8, int i9) {
        if (i8 < i9) {
            AbstractC2367m.m10994q(this.f9769o, null, i8, i9);
            return;
        }
        Object[] objArr = this.f9769o;
        AbstractC2367m.m10994q(objArr, null, i8, objArr.length);
        AbstractC2367m.m10994q(this.f9769o, null, 0, i9);
    }

    /* JADX INFO: renamed from: u */
    private final int m10972u(int i8) {
        Object[] objArr = this.f9769o;
        return i8 >= objArr.length ? i8 - objArr.length : i8;
    }

    /* JADX INFO: renamed from: v */
    private final void m10973v() {
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: y */
    private final void m10974y(int i8, int i9) {
        int iM10972u = m10972u(this.f9768n + (i8 - 1));
        int iM10972u2 = m10972u(this.f9768n + (i9 - 1));
        while (i8 > 0) {
            int i10 = iM10972u + 1;
            int iMin = Math.min(i8, Math.min(i10, iM10972u2 + 1));
            Object[] objArr = this.f9769o;
            int i11 = iM10972u2 - iMin;
            int i12 = iM10972u - iMin;
            AbstractC2367m.m10986i(objArr, objArr, i11 + 1, i12 + 1, i10);
            iM10972u = m10970o(i12);
            iM10972u2 = m10970o(i11);
            i8 -= iMin;
        }
    }

    /* JADX INFO: renamed from: z */
    private final void m10975z(int i8, int i9) {
        int iM10972u = m10972u(this.f9768n + i9);
        int iM10972u2 = m10972u(this.f9768n + i8);
        int size = size();
        while (true) {
            size -= i9;
            if (size <= 0) {
                return;
            }
            Object[] objArr = this.f9769o;
            i9 = Math.min(size, Math.min(objArr.length - iM10972u, objArr.length - iM10972u2));
            Object[] objArr2 = this.f9769o;
            int i10 = iM10972u + i9;
            AbstractC2367m.m10986i(objArr2, objArr2, iM10972u2, iM10972u, i10);
            iM10972u = m10972u(i10);
            iM10972u2 = m10972u(iM10972u2 + i9);
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        AbstractC6232n.m31003e(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        m10973v();
        m10968m(size() + collection.size());
        m10965e(m10972u(this.f9768n + size()), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        m10973v();
        m10968m(size() + 1);
        int iM10967l = m10967l(this.f9768n);
        this.f9768n = iM10967l;
        this.f9769o[iM10967l] = obj;
        this.f9770p = size() + 1;
    }

    public final void addLast(Object obj) {
        m10973v();
        m10968m(size() + 1);
        this.f9769o[m10972u(this.f9768n + size())] = obj;
        this.f9770p = size() + 1;
    }

    @Override // p169S6.AbstractC2360f
    /* JADX INFO: renamed from: b */
    public int mo10961b() {
        return this.f9770p;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (!isEmpty()) {
            m10973v();
            m10971r(this.f9768n, m10972u(this.f9768n + size()));
        }
        this.f9768n = 0;
        this.f9770p = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // p169S6.AbstractC2360f
    /* JADX INFO: renamed from: d */
    public Object mo10962d(int i8) {
        AbstractC2358d.f9757n.m10952b(i8, size());
        if (i8 == AbstractC2372r.m11038l(this)) {
            return removeLast();
        }
        if (i8 == 0) {
            return removeFirst();
        }
        m10973v();
        int iM10972u = m10972u(this.f9768n + i8);
        Object obj = this.f9769o[iM10972u];
        if (i8 < (size() >> 1)) {
            int i9 = this.f9768n;
            if (iM10972u >= i9) {
                Object[] objArr = this.f9769o;
                AbstractC2367m.m10986i(objArr, objArr, i9 + 1, i9, iM10972u);
            } else {
                Object[] objArr2 = this.f9769o;
                AbstractC2367m.m10986i(objArr2, objArr2, 1, 0, iM10972u);
                Object[] objArr3 = this.f9769o;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i10 = this.f9768n;
                AbstractC2367m.m10986i(objArr3, objArr3, i10 + 1, i10, objArr3.length - 1);
            }
            Object[] objArr4 = this.f9769o;
            int i11 = this.f9768n;
            objArr4[i11] = null;
            this.f9768n = m10969n(i11);
        } else {
            int iM10972u2 = m10972u(this.f9768n + AbstractC2372r.m11038l(this));
            if (iM10972u <= iM10972u2) {
                Object[] objArr5 = this.f9769o;
                AbstractC2367m.m10986i(objArr5, objArr5, iM10972u, iM10972u + 1, iM10972u2 + 1);
            } else {
                Object[] objArr6 = this.f9769o;
                AbstractC2367m.m10986i(objArr6, objArr6, iM10972u, iM10972u + 1, objArr6.length);
                Object[] objArr7 = this.f9769o;
                objArr7[objArr7.length - 1] = objArr7[0];
                AbstractC2367m.m10986i(objArr7, objArr7, 0, 1, iM10972u2 + 1);
            }
            this.f9769o[iM10972u2] = null;
        }
        this.f9770p = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i8) {
        AbstractC2358d.f9757n.m10952b(i8, size());
        return this.f9769o[m10972u(this.f9768n + i8)];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int i8;
        int iM10972u = m10972u(this.f9768n + size());
        int length = this.f9768n;
        if (length < iM10972u) {
            while (length < iM10972u) {
                if (AbstractC6232n.m30999a(obj, this.f9769o[length])) {
                    i8 = this.f9768n;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iM10972u) {
            return -1;
        }
        int length2 = this.f9769o.length;
        while (length < length2) {
            if (AbstractC6232n.m30999a(obj, this.f9769o[length])) {
                i8 = this.f9768n;
            } else {
                length++;
            }
        }
        for (int i9 = 0; i9 < iM10972u; i9++) {
            if (AbstractC6232n.m30999a(obj, this.f9769o[i9])) {
                length = i9 + this.f9769o.length;
                i8 = this.f9768n;
            }
        }
        return -1;
        return length - i8;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int iM11004D;
        int i8;
        int iM10972u = m10972u(this.f9768n + size());
        int i9 = this.f9768n;
        if (i9 < iM10972u) {
            iM11004D = iM10972u - 1;
            if (i9 <= iM11004D) {
                while (!AbstractC6232n.m30999a(obj, this.f9769o[iM11004D])) {
                    if (iM11004D != i9) {
                        iM11004D--;
                    }
                }
                i8 = this.f9768n;
                return iM11004D - i8;
            }
            return -1;
        }
        if (i9 > iM10972u) {
            for (int i10 = iM10972u - 1; -1 < i10; i10--) {
                if (AbstractC6232n.m30999a(obj, this.f9769o[i10])) {
                    iM11004D = i10 + this.f9769o.length;
                    i8 = this.f9768n;
                    return iM11004D - i8;
                }
            }
            iM11004D = AbstractC2368n.m11004D(this.f9769o);
            int i11 = this.f9768n;
            if (i11 <= iM11004D) {
                while (!AbstractC6232n.m30999a(obj, this.f9769o[iM11004D])) {
                    if (iM11004D != i11) {
                        iM11004D--;
                    }
                }
                i8 = this.f9768n;
                return iM11004D - i8;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        mo10962d(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        int iM10972u;
        AbstractC6232n.m31003e(collection, "elements");
        boolean z8 = false;
        z8 = false;
        z8 = false;
        if (!isEmpty() && this.f9769o.length != 0) {
            int iM10972u2 = m10972u(this.f9768n + size());
            int i8 = this.f9768n;
            if (i8 < iM10972u2) {
                iM10972u = i8;
                while (i8 < iM10972u2) {
                    Object obj = this.f9769o[i8];
                    if (collection.contains(obj)) {
                        z8 = true;
                    } else {
                        this.f9769o[iM10972u] = obj;
                        iM10972u++;
                    }
                    i8++;
                }
                AbstractC2367m.m10994q(this.f9769o, null, iM10972u, iM10972u2);
            } else {
                int length = this.f9769o.length;
                boolean z9 = false;
                int i9 = i8;
                while (i8 < length) {
                    Object[] objArr = this.f9769o;
                    Object obj2 = objArr[i8];
                    objArr[i8] = null;
                    if (collection.contains(obj2)) {
                        z9 = true;
                    } else {
                        this.f9769o[i9] = obj2;
                        i9++;
                    }
                    i8++;
                }
                iM10972u = m10972u(i9);
                for (int i10 = 0; i10 < iM10972u2; i10++) {
                    Object[] objArr2 = this.f9769o;
                    Object obj3 = objArr2[i10];
                    objArr2[i10] = null;
                    if (collection.contains(obj3)) {
                        z9 = true;
                    } else {
                        this.f9769o[iM10972u] = obj3;
                        iM10972u = m10969n(iM10972u);
                    }
                }
                z8 = z9;
            }
            if (z8) {
                m10973v();
                this.f9770p = m10970o(iM10972u - this.f9768n);
            }
        }
        return z8;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m10973v();
        Object[] objArr = this.f9769o;
        int i8 = this.f9768n;
        Object obj = objArr[i8];
        objArr[i8] = null;
        this.f9768n = m10969n(i8);
        this.f9770p = size() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m10973v();
        int iM10972u = m10972u(this.f9768n + AbstractC2372r.m11038l(this));
        Object[] objArr = this.f9769o;
        Object obj = objArr[iM10972u];
        objArr[iM10972u] = null;
        this.f9770p = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i8, int i9) {
        AbstractC2358d.f9757n.m10954d(i8, i9, size());
        int i10 = i9 - i8;
        if (i10 == 0) {
            return;
        }
        if (i10 == size()) {
            clear();
            return;
        }
        if (i10 == 1) {
            mo10962d(i8);
            return;
        }
        m10973v();
        if (i8 < size() - i9) {
            m10974y(i8, i9);
            int iM10972u = m10972u(this.f9768n + i10);
            m10971r(this.f9768n, iM10972u);
            this.f9768n = iM10972u;
        } else {
            m10975z(i8, i9);
            int iM10972u2 = m10972u(this.f9768n + size());
            m10971r(m10970o(iM10972u2 - i10), iM10972u2);
        }
        this.f9770p = size() - i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        int iM10972u;
        AbstractC6232n.m31003e(collection, "elements");
        boolean z8 = false;
        z8 = false;
        z8 = false;
        if (!isEmpty() && this.f9769o.length != 0) {
            int iM10972u2 = m10972u(this.f9768n + size());
            int i8 = this.f9768n;
            if (i8 < iM10972u2) {
                iM10972u = i8;
                while (i8 < iM10972u2) {
                    Object obj = this.f9769o[i8];
                    if (collection.contains(obj)) {
                        this.f9769o[iM10972u] = obj;
                        iM10972u++;
                    } else {
                        z8 = true;
                    }
                    i8++;
                }
                AbstractC2367m.m10994q(this.f9769o, null, iM10972u, iM10972u2);
            } else {
                int length = this.f9769o.length;
                boolean z9 = false;
                int i9 = i8;
                while (i8 < length) {
                    Object[] objArr = this.f9769o;
                    Object obj2 = objArr[i8];
                    objArr[i8] = null;
                    if (collection.contains(obj2)) {
                        this.f9769o[i9] = obj2;
                        i9++;
                    } else {
                        z9 = true;
                    }
                    i8++;
                }
                iM10972u = m10972u(i9);
                for (int i10 = 0; i10 < iM10972u2; i10++) {
                    Object[] objArr2 = this.f9769o;
                    Object obj3 = objArr2[i10];
                    objArr2[i10] = null;
                    if (collection.contains(obj3)) {
                        this.f9769o[iM10972u] = obj3;
                        iM10972u = m10969n(iM10972u);
                    } else {
                        z9 = true;
                    }
                }
                z8 = z9;
            }
            if (z8) {
                m10973v();
                this.f9770p = m10970o(iM10972u - this.f9768n);
            }
        }
        return z8;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i8, Object obj) {
        AbstractC2358d.f9757n.m10952b(i8, size());
        int iM10972u = m10972u(this.f9768n + i8);
        Object[] objArr = this.f9769o;
        Object obj2 = objArr[iM10972u];
        objArr[iM10972u] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        AbstractC6232n.m31003e(objArr, "array");
        if (objArr.length < size()) {
            objArr = AbstractC2365k.m10978a(objArr, size());
        }
        Object[] objArr2 = objArr;
        int iM10972u = m10972u(this.f9768n + size());
        int i8 = this.f9768n;
        if (i8 < iM10972u) {
            AbstractC2367m.m10989l(this.f9769o, objArr2, 0, i8, iM10972u, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr3 = this.f9769o;
            AbstractC2367m.m10986i(objArr3, objArr2, 0, this.f9768n, objArr3.length);
            Object[] objArr4 = this.f9769o;
            AbstractC2367m.m10986i(objArr4, objArr2, objArr4.length - this.f9768n, 0, iM10972u);
        }
        return AbstractC2371q.m11031e(size(), objArr2);
    }

    /* JADX INFO: renamed from: w */
    public final Object m10976w() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    /* JADX INFO: renamed from: x */
    public final Object m10977x() {
        if (isEmpty()) {
            return null;
        }
        return removeLast();
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i8, Object obj) {
        AbstractC2358d.f9757n.m10953c(i8, size());
        if (i8 == size()) {
            addLast(obj);
            return;
        }
        if (i8 == 0) {
            addFirst(obj);
            return;
        }
        m10973v();
        m10968m(size() + 1);
        int iM10972u = m10972u(this.f9768n + i8);
        if (i8 < ((size() + 1) >> 1)) {
            int iM10967l = m10967l(iM10972u);
            int iM10967l2 = m10967l(this.f9768n);
            int i9 = this.f9768n;
            if (iM10967l >= i9) {
                Object[] objArr = this.f9769o;
                objArr[iM10967l2] = objArr[i9];
                AbstractC2367m.m10986i(objArr, objArr, i9, i9 + 1, iM10967l + 1);
            } else {
                Object[] objArr2 = this.f9769o;
                AbstractC2367m.m10986i(objArr2, objArr2, i9 - 1, i9, objArr2.length);
                Object[] objArr3 = this.f9769o;
                objArr3[objArr3.length - 1] = objArr3[0];
                AbstractC2367m.m10986i(objArr3, objArr3, 0, 1, iM10967l + 1);
            }
            this.f9769o[iM10967l] = obj;
            this.f9768n = iM10967l2;
        } else {
            int iM10972u2 = m10972u(this.f9768n + size());
            if (iM10972u < iM10972u2) {
                Object[] objArr4 = this.f9769o;
                AbstractC2367m.m10986i(objArr4, objArr4, iM10972u + 1, iM10972u, iM10972u2);
            } else {
                Object[] objArr5 = this.f9769o;
                AbstractC2367m.m10986i(objArr5, objArr5, 1, 0, iM10972u2);
                Object[] objArr6 = this.f9769o;
                objArr6[0] = objArr6[objArr6.length - 1];
                AbstractC2367m.m10986i(objArr6, objArr6, iM10972u + 1, iM10972u, objArr6.length - 1);
            }
            this.f9769o[iM10972u] = obj;
        }
        this.f9770p = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i8, Collection collection) {
        AbstractC6232n.m31003e(collection, "elements");
        AbstractC2358d.f9757n.m10953c(i8, size());
        if (collection.isEmpty()) {
            return false;
        }
        if (i8 == size()) {
            return addAll(collection);
        }
        m10973v();
        m10968m(size() + collection.size());
        int iM10972u = m10972u(this.f9768n + size());
        int iM10972u2 = m10972u(this.f9768n + i8);
        int size = collection.size();
        if (i8 < ((size() + 1) >> 1)) {
            int i9 = this.f9768n;
            int length = i9 - size;
            if (iM10972u2 < i9) {
                Object[] objArr = this.f9769o;
                AbstractC2367m.m10986i(objArr, objArr, length, i9, objArr.length);
                if (size >= iM10972u2) {
                    Object[] objArr2 = this.f9769o;
                    AbstractC2367m.m10986i(objArr2, objArr2, objArr2.length - size, 0, iM10972u2);
                } else {
                    Object[] objArr3 = this.f9769o;
                    AbstractC2367m.m10986i(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.f9769o;
                    AbstractC2367m.m10986i(objArr4, objArr4, 0, size, iM10972u2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.f9769o;
                AbstractC2367m.m10986i(objArr5, objArr5, length, i9, iM10972u2);
            } else {
                Object[] objArr6 = this.f9769o;
                length += objArr6.length;
                int i10 = iM10972u2 - i9;
                int length2 = objArr6.length - length;
                if (length2 >= i10) {
                    AbstractC2367m.m10986i(objArr6, objArr6, length, i9, iM10972u2);
                } else {
                    AbstractC2367m.m10986i(objArr6, objArr6, length, i9, i9 + length2);
                    Object[] objArr7 = this.f9769o;
                    AbstractC2367m.m10986i(objArr7, objArr7, 0, this.f9768n + length2, iM10972u2);
                }
            }
            this.f9768n = length;
            m10965e(m10970o(iM10972u2 - size), collection);
        } else {
            int i11 = iM10972u2 + size;
            if (iM10972u2 < iM10972u) {
                int i12 = size + iM10972u;
                Object[] objArr8 = this.f9769o;
                if (i12 <= objArr8.length) {
                    AbstractC2367m.m10986i(objArr8, objArr8, i11, iM10972u2, iM10972u);
                } else if (i11 >= objArr8.length) {
                    AbstractC2367m.m10986i(objArr8, objArr8, i11 - objArr8.length, iM10972u2, iM10972u);
                } else {
                    int length3 = iM10972u - (i12 - objArr8.length);
                    AbstractC2367m.m10986i(objArr8, objArr8, 0, length3, iM10972u);
                    Object[] objArr9 = this.f9769o;
                    AbstractC2367m.m10986i(objArr9, objArr9, i11, iM10972u2, length3);
                }
            } else {
                Object[] objArr10 = this.f9769o;
                AbstractC2367m.m10986i(objArr10, objArr10, size, 0, iM10972u);
                Object[] objArr11 = this.f9769o;
                if (i11 >= objArr11.length) {
                    AbstractC2367m.m10986i(objArr11, objArr11, i11 - objArr11.length, iM10972u2, objArr11.length);
                } else {
                    AbstractC2367m.m10986i(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.f9769o;
                    AbstractC2367m.m10986i(objArr12, objArr12, i11, iM10972u2, objArr12.length - size);
                }
            }
            m10965e(iM10972u2, collection);
        }
        return true;
    }

    public C2363i() {
        this.f9769o = f9767r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
