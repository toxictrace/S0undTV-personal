package p095K4;

/* JADX INFO: renamed from: K4.D */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1398D extends AbstractC1397C {

    /* JADX INFO: renamed from: K4.D$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC1451w {
        a() {
        }

        @Override // java.util.List
        public Object get(int i8) {
            return AbstractC1398D.this.get(i8);
        }

        @Override // p095K4.AbstractC1449u
        /* JADX INFO: renamed from: m */
        boolean mo6360m() {
            return AbstractC1398D.this.mo6360m();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return AbstractC1398D.this.size();
        }
    }

    AbstractC1398D() {
    }

    @Override // p095K4.AbstractC1449u
    /* JADX INFO: renamed from: d */
    int mo6348d(Object[] objArr, int i8) {
        return mo6347b().mo6348d(objArr, i8);
    }

    abstract Object get(int i8);

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: n */
    public AbstractC1435h0 iterator() {
        return mo6347b().iterator();
    }

    @Override // p095K4.AbstractC1397C
    /* JADX INFO: renamed from: z */
    AbstractC1451w mo6377z() {
        return new a();
    }
}
