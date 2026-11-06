package p178T6;

import java.util.Collection;
import java.util.Iterator;
import p169S6.AbstractC2359e;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: T6.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2474g extends AbstractC2359e implements Collection {

    /* JADX INFO: renamed from: n */
    private final C2471d f10475n;

    public C2474g(C2471d c2471d) {
        AbstractC6232n.m31003e(c2471d, "backing");
        this.f10475n = c2471d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection collection) {
        AbstractC6232n.m31003e(collection, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // p169S6.AbstractC2359e
    /* JADX INFO: renamed from: b */
    public int mo10960b() {
        return this.f10475n.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.f10475n.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.f10475n.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.f10475n.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.f10475n.m11682O();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        return this.f10475n.m11681M(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        AbstractC6232n.m31003e(collection, "elements");
        this.f10475n.m11685l();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        AbstractC6232n.m31003e(collection, "elements");
        this.f10475n.m11685l();
        return super.retainAll(collection);
    }
}
