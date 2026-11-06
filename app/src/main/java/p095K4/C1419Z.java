package p095K4;

import p131O4.AbstractC1798h;

/* JADX INFO: renamed from: K4.Z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C1419Z extends AbstractC1395A {

    /* JADX INFO: renamed from: t */
    static final C1419Z f5895t = new C1419Z(C1414U.m6501a());

    /* JADX INFO: renamed from: q */
    final transient C1414U f5896q;

    /* JADX INFO: renamed from: r */
    private final transient int f5897r;

    /* JADX INFO: renamed from: s */
    private transient AbstractC1397C f5898s;

    /* JADX INFO: renamed from: K4.Z$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class b extends AbstractC1398D {
        private b() {
        }

        @Override // p095K4.AbstractC1449u, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return C1419Z.this.contains(obj);
        }

        @Override // p095K4.AbstractC1398D
        Object get(int i8) {
            return C1419Z.this.f5896q.m6515h(i8);
        }

        @Override // p095K4.AbstractC1449u
        /* JADX INFO: renamed from: m */
        boolean mo6360m() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C1419Z.this.f5896q.m6523v();
        }
    }

    C1419Z(C1414U c1414u) {
        this.f5896q = c1414u;
        long jM6516j = 0;
        for (int i8 = 0; i8 < c1414u.m6523v(); i8++) {
            jM6516j += (long) c1414u.m6516j(i8);
        }
        this.f5897r = AbstractC1798h.m8571n(jM6516j);
    }

    @Override // p095K4.AbstractC1449u
    /* JADX INFO: renamed from: m */
    boolean mo6360m() {
        return false;
    }

    @Override // p095K4.InterfaceC1409O
    /* JADX INFO: renamed from: q */
    public int mo6488q(Object obj) {
        return this.f5896q.m6513e(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, p095K4.InterfaceC1409O
    public int size() {
        return this.f5897r;
    }

    @Override // p095K4.InterfaceC1409O
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public AbstractC1397C mo6487i() {
        AbstractC1397C abstractC1397C = this.f5898s;
        if (abstractC1397C != null) {
            return abstractC1397C;
        }
        b bVar = new b();
        this.f5898s = bVar;
        return bVar;
    }

    @Override // p095K4.AbstractC1395A
    /* JADX INFO: renamed from: w */
    InterfaceC1409O.a mo6352w(int i8) {
        return this.f5896q.m6514f(i8);
    }
}
