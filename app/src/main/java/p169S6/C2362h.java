package p169S6;

import java.util.Collection;
import java.util.Iterator;
import p305g7.AbstractC6221c;
import p305g7.AbstractC6225g;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: S6.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C2362h implements Collection {

    /* JADX INFO: renamed from: n */
    private final Object[] f9764n;

    /* JADX INFO: renamed from: o */
    private final boolean f9765o;

    public C2362h(Object[] objArr, boolean z8) {
        AbstractC6232n.m31003e(objArr, "values");
        this.f9764n = objArr;
        this.f9765o = z8;
    }

    @Override // java.util.Collection
    public boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX INFO: renamed from: b */
    public int m10964b() {
        return this.f9764n.length;
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return AbstractC2368n.m11025z(this.f9764n, obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        AbstractC6232n.m31003e(collection, "elements");
        if (collection.isEmpty()) {
            return true;
        }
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
        return this.f9764n.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return AbstractC6221c.m30975a(this.f9764n);
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return m10964b();
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] objArr) {
        AbstractC6232n.m31003e(objArr, "array");
        return AbstractC6225g.m30995b(this, objArr);
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return AbstractC2371q.m11028b(this.f9764n, this.f9765o);
    }
}
