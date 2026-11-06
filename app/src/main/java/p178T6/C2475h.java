package p178T6;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import p169S6.AbstractC2361g;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: T6.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2475h extends AbstractC2361g implements Set, Serializable {

    /* JADX INFO: renamed from: o */
    private static final a f10476o = new a(null);

    /* JADX INFO: renamed from: p */
    private static final C2475h f10477p = new C2475h(C2471d.f10451A.m11697e());

    /* JADX INFO: renamed from: n */
    private final C2471d f10478n;

    /* JADX INFO: renamed from: T6.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    public C2475h(C2471d c2471d) {
        AbstractC6232n.m31003e(c2471d, "backing");
        this.f10478n = c2471d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        return this.f10478n.m11683i(obj) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        AbstractC6232n.m31003e(collection, "elements");
        this.f10478n.m11685l();
        return super.addAll(collection);
    }

    @Override // p169S6.AbstractC2361g
    /* JADX INFO: renamed from: b */
    public int mo10963b() {
        return this.f10478n.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f10478n.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f10478n.containsKey(obj);
    }

    /* JADX INFO: renamed from: d */
    public final Set m11710d() {
        this.f10478n.m11684k();
        return size() > 0 ? this : f10477p;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f10478n.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return this.f10478n.m11678C();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        return this.f10478n.m11680L(obj);
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        AbstractC6232n.m31003e(collection, "elements");
        this.f10478n.m11685l();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        AbstractC6232n.m31003e(collection, "elements");
        this.f10478n.m11685l();
        return super.retainAll(collection);
    }

    public C2475h() {
        this(new C2471d());
    }
}
