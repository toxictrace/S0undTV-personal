package p095K4;

/* JADX INFO: renamed from: K4.a0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1421a0 extends AbstractC1397C {

    /* JADX INFO: renamed from: u */
    private static final Object[] f5902u;

    /* JADX INFO: renamed from: v */
    static final C1421a0 f5903v;

    /* JADX INFO: renamed from: p */
    final transient Object[] f5904p;

    /* JADX INFO: renamed from: q */
    private final transient int f5905q;

    /* JADX INFO: renamed from: r */
    final transient Object[] f5906r;

    /* JADX INFO: renamed from: s */
    private final transient int f5907s;

    /* JADX INFO: renamed from: t */
    private final transient int f5908t;

    static {
        Object[] objArr = new Object[0];
        f5902u = objArr;
        f5903v = new C1421a0(objArr, 0, objArr, 0, 0);
    }

    C1421a0(Object[] objArr, int i8, Object[] objArr2, int i9, int i10) {
        this.f5904p = objArr;
        this.f5905q = i8;
        this.f5906r = objArr2;
        this.f5907s = i9;
        this.f5908t = i10;
    }

    @Override // p095K4.AbstractC1397C
    /* JADX INFO: renamed from: A */
    boolean mo6376A() {
        return true;
    }

    @Override // p095K4.AbstractC1449u, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        Object[] objArr = this.f5906r;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int iM6707c = AbstractC1447s.m6707c(obj);
        while (true) {
            int i8 = iM6707c & this.f5907s;
            Object obj2 = objArr[i8];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iM6707c = i8 + 1;
        }
    }

    @Override // p095K4.AbstractC1449u
    /* JADX INFO: renamed from: d */
    int mo6348d(Object[] objArr, int i8) {
        System.arraycopy(this.f5904p, 0, objArr, i8, this.f5908t);
        return i8 + this.f5908t;
    }

    @Override // p095K4.AbstractC1449u
    /* JADX INFO: renamed from: e */
    Object[] mo6535e() {
        return this.f5904p;
    }

    @Override // p095K4.AbstractC1449u
    /* JADX INFO: renamed from: f */
    int mo6536f() {
        return this.f5908t;
    }

    @Override // p095K4.AbstractC1397C, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f5905q;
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

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: n */
    public AbstractC1435h0 iterator() {
        return mo6347b().iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f5908t;
    }

    @Override // p095K4.AbstractC1397C
    /* JADX INFO: renamed from: z */
    AbstractC1451w mo6377z() {
        return AbstractC1451w.m6725r(this.f5904p, this.f5908t);
    }
}
