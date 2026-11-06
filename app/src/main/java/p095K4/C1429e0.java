package p095K4;

import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: K4.e0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1429e0 extends AbstractC1397C {

    /* JADX INFO: renamed from: p */
    final transient Object f5962p;

    C1429e0(Object obj) {
        this.f5962p = AbstractC1315o.m5662p(obj);
    }

    @Override // p095K4.AbstractC1397C, p095K4.AbstractC1449u
    /* JADX INFO: renamed from: b */
    public AbstractC1451w mo6347b() {
        return AbstractC1451w.m6716C(this.f5962p);
    }

    @Override // p095K4.AbstractC1449u, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.f5962p.equals(obj);
    }

    @Override // p095K4.AbstractC1449u
    /* JADX INFO: renamed from: d */
    int mo6348d(Object[] objArr, int i8) {
        objArr[i8] = this.f5962p;
        return i8 + 1;
    }

    @Override // p095K4.AbstractC1397C, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f5962p.hashCode();
    }

    @Override // p095K4.AbstractC1449u
    /* JADX INFO: renamed from: m */
    boolean mo6360m() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: n */
    public AbstractC1435h0 iterator() {
        return AbstractC1400F.m6411s(this.f5962p);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return '[' + this.f5962p.toString() + ']';
    }
}
