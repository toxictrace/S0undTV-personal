package p178T6;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import p169S6.AbstractC2361g;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: T6.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2473f extends AbstractC2361g implements Set {

    /* JADX INFO: renamed from: n */
    private final C2471d f10474n;

    public C2473f(C2471d c2471d) {
        AbstractC6232n.m31003e(c2471d, "backing");
        this.f10474n = c2471d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        AbstractC6232n.m31003e(collection, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // p169S6.AbstractC2361g
    /* JADX INFO: renamed from: b */
    public int mo10963b() {
        return this.f10474n.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f10474n.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f10474n.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f10474n.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return this.f10474n.m11678C();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        return this.f10474n.m11680L(obj);
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        AbstractC6232n.m31003e(collection, "elements");
        this.f10474n.m11685l();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        AbstractC6232n.m31003e(collection, "elements");
        this.f10474n.m11685l();
        return super.retainAll(collection);
    }
}
