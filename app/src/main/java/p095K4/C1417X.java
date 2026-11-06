package p095K4;

import java.util.Objects;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: K4.X */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C1417X extends AbstractC1451w {

    /* JADX INFO: renamed from: r */
    static final AbstractC1451w f5878r = new C1417X(new Object[0], 0);

    /* JADX INFO: renamed from: p */
    final transient Object[] f5879p;

    /* JADX INFO: renamed from: q */
    private final transient int f5880q;

    C1417X(Object[] objArr, int i8) {
        this.f5879p = objArr;
        this.f5880q = i8;
    }

    @Override // p095K4.AbstractC1451w, p095K4.AbstractC1449u
    /* JADX INFO: renamed from: d */
    int mo6348d(Object[] objArr, int i8) {
        System.arraycopy(this.f5879p, 0, objArr, i8, this.f5880q);
        return i8 + this.f5880q;
    }

    @Override // p095K4.AbstractC1449u
    /* JADX INFO: renamed from: e */
    Object[] mo6535e() {
        return this.f5879p;
    }

    @Override // p095K4.AbstractC1449u
    /* JADX INFO: renamed from: f */
    int mo6536f() {
        return this.f5880q;
    }

    @Override // java.util.List
    public Object get(int i8) {
        AbstractC1315o.m5660n(i8, this.f5880q);
        Object obj = this.f5879p[i8];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // p095K4.AbstractC1449u
    /* JADX INFO: renamed from: l */
    int mo6537l() {
        return 0;
    }

    @Override // p095K4.AbstractC1449u
    /* JADX INFO: renamed from: m */
    boolean mo6360m() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f5880q;
    }
}
