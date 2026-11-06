package p169S6;

import java.util.Collection;
import java.util.Iterator;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6225g;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: S6.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2356b implements Collection {
    protected AbstractC2356b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final CharSequence m10945e(AbstractC2356b abstractC2356b, Object obj) {
        return obj == abstractC2356b ? "(this Collection)" : String.valueOf(obj);
    }

    @Override // java.util.Collection
    public boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        if (isEmpty()) {
            return false;
        }
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            if (AbstractC6232n.m30999a(it.next(), obj)) {
                return true;
            }
        }
        return false;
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

    /* JADX INFO: renamed from: d */
    public abstract int mo10946d();

    @Override // java.util.Collection
    public boolean isEmpty() {
        return size() == 0;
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
        return mo10946d();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return AbstractC6225g.m30994a(this);
    }

    public String toString() {
        return AbstractC2380z.m11073U(this, ", ", "[", "]", 0, null, new InterfaceC6123l() { // from class: S6.a
            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: a */
            public final Object mo103a(Object obj) {
                return AbstractC2356b.m10945e(this.f9754n, obj);
            }
        }, 24, null);
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] objArr) {
        AbstractC6232n.m31003e(objArr, "array");
        return AbstractC6225g.m30995b(this, objArr);
    }
}
