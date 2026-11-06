package p178T6;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: T6.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2472e extends AbstractC2468a {

    /* JADX INFO: renamed from: n */
    private final C2471d f10473n;

    public C2472e(C2471d c2471d) {
        AbstractC6232n.m31003e(c2471d, "backing");
        this.f10473n = c2471d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        AbstractC6232n.m31003e(collection, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // p169S6.AbstractC2361g
    /* JADX INFO: renamed from: b */
    public int mo10963b() {
        return this.f10473n.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f10473n.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        AbstractC6232n.m31003e(collection, "elements");
        return this.f10473n.m11686n(collection);
    }

    @Override // p178T6.AbstractC2468a
    /* JADX INFO: renamed from: e */
    public boolean mo11602e(Map.Entry entry) {
        AbstractC6232n.m31003e(entry, "element");
        return this.f10473n.m11687o(entry);
    }

    @Override // p178T6.AbstractC2468a
    /* JADX INFO: renamed from: f */
    public boolean mo11603f(Map.Entry entry) {
        AbstractC6232n.m31003e(entry, "element");
        return this.f10473n.m11679I(entry);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f10473n.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return this.f10473n.m11688s();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public boolean add(Map.Entry entry) {
        AbstractC6232n.m31003e(entry, "element");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        AbstractC6232n.m31003e(collection, "elements");
        this.f10473n.m11685l();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        AbstractC6232n.m31003e(collection, "elements");
        this.f10473n.m11685l();
        return super.retainAll(collection);
    }
}
