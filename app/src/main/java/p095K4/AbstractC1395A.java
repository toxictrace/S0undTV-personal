package p095K4;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: K4.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1395A extends AbstractC1396B implements InterfaceC1409O {

    /* JADX INFO: renamed from: o */
    private transient AbstractC1451w f5811o;

    /* JADX INFO: renamed from: p */
    private transient AbstractC1397C f5812p;

    /* JADX INFO: renamed from: K4.A$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC1435h0 {

        /* JADX INFO: renamed from: n */
        int f5813n;

        /* JADX INFO: renamed from: o */
        Object f5814o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ Iterator f5815p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ AbstractC1395A f5816q;

        a(AbstractC1395A abstractC1395A, Iterator it) {
            this.f5815p = it;
            this.f5816q = abstractC1395A;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f5813n > 0 || this.f5815p.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f5813n <= 0) {
                InterfaceC1409O.a aVar = (InterfaceC1409O.a) this.f5815p.next();
                this.f5814o = aVar.mo6489a();
                this.f5813n = aVar.getCount();
            }
            this.f5813n--;
            Object obj = this.f5814o;
            Objects.requireNonNull(obj);
            return obj;
        }
    }

    /* JADX INFO: renamed from: K4.A$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b extends AbstractC1449u.b {

        /* JADX INFO: renamed from: a */
        C1414U f5817a;

        /* JADX INFO: renamed from: b */
        boolean f5818b = false;

        /* JADX INFO: renamed from: c */
        boolean f5819c = false;

        b(int i8) {
            this.f5817a = C1414U.m6502b(i8);
        }

        /* JADX INFO: renamed from: h */
        static C1414U m6353h(Iterable iterable) {
            if (iterable instanceof C1419Z) {
                return ((C1419Z) iterable).f5896q;
            }
            return null;
        }

        @Override // p095K4.AbstractC1449u.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public b mo6354a(Object obj) {
            return m6357f(obj, 1);
        }

        /* JADX INFO: renamed from: e */
        public b m6356e(Iterable iterable) {
            Objects.requireNonNull(this.f5817a);
            if (!(iterable instanceof InterfaceC1409O)) {
                super.mo6710b(iterable);
                return this;
            }
            InterfaceC1409O interfaceC1409OM6490a = AbstractC1410P.m6490a(iterable);
            C1414U c1414uM6353h = m6353h(interfaceC1409OM6490a);
            if (c1414uM6353h != null) {
                C1414U c1414u = this.f5817a;
                c1414u.m6511c(Math.max(c1414u.m6523v(), c1414uM6353h.m6523v()));
                for (int iM6512d = c1414uM6353h.m6512d(); iM6512d >= 0; iM6512d = c1414uM6353h.m6520q(iM6512d)) {
                    m6357f(c1414uM6353h.m6515h(iM6512d), c1414uM6353h.m6516j(iM6512d));
                }
            } else {
                Set setEntrySet = interfaceC1409OM6490a.entrySet();
                C1414U c1414u2 = this.f5817a;
                c1414u2.m6511c(Math.max(c1414u2.m6523v(), setEntrySet.size()));
                for (InterfaceC1409O.a aVar : interfaceC1409OM6490a.entrySet()) {
                    m6357f(aVar.mo6489a(), aVar.getCount());
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m6357f(Object obj, int i8) {
            Objects.requireNonNull(this.f5817a);
            if (i8 == 0) {
                return this;
            }
            if (this.f5818b) {
                this.f5817a = new C1414U(this.f5817a);
                this.f5819c = false;
            }
            this.f5818b = false;
            AbstractC1315o.m5662p(obj);
            C1414U c1414u = this.f5817a;
            c1414u.m6521r(obj, i8 + c1414u.m6513e(obj));
            return this;
        }

        /* JADX INFO: renamed from: g */
        public AbstractC1395A m6358g() {
            Objects.requireNonNull(this.f5817a);
            if (this.f5817a.m6523v() == 0) {
                return AbstractC1395A.m6346x();
            }
            if (this.f5819c) {
                this.f5817a = new C1414U(this.f5817a);
                this.f5819c = false;
            }
            this.f5818b = true;
            return new C1419Z(this.f5817a);
        }
    }

    /* JADX INFO: renamed from: K4.A$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class c extends AbstractC1398D {
        private c() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p095K4.AbstractC1398D
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public InterfaceC1409O.a get(int i8) {
            return AbstractC1395A.this.mo6352w(i8);
        }

        @Override // p095K4.AbstractC1449u, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (obj instanceof InterfaceC1409O.a) {
                InterfaceC1409O.a aVar = (InterfaceC1409O.a) obj;
                if (aVar.getCount() > 0 && AbstractC1395A.this.mo6488q(aVar.mo6489a()) == aVar.getCount()) {
                    return true;
                }
            }
            return false;
        }

        @Override // p095K4.AbstractC1397C, java.util.Collection, java.util.Set
        public int hashCode() {
            return AbstractC1395A.this.hashCode();
        }

        @Override // p095K4.AbstractC1449u
        /* JADX INFO: renamed from: m */
        boolean mo6360m() {
            return AbstractC1395A.this.mo6360m();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return AbstractC1395A.this.mo6487i().size();
        }

        /* synthetic */ c(AbstractC1395A abstractC1395A, a aVar) {
            this();
        }
    }

    AbstractC1395A() {
    }

    /* JADX INFO: renamed from: o */
    public static AbstractC1395A m6344o(Iterable iterable) {
        if (iterable instanceof AbstractC1395A) {
            AbstractC1395A abstractC1395A = (AbstractC1395A) iterable;
            if (!abstractC1395A.mo6360m()) {
                return abstractC1395A;
            }
        }
        b bVar = new b(AbstractC1410P.m6492c(iterable));
        bVar.m6356e(iterable);
        return bVar.m6358g();
    }

    /* JADX INFO: renamed from: r */
    private AbstractC1397C m6345r() {
        return isEmpty() ? AbstractC1397C.m6361B() : new c(this, null);
    }

    /* JADX INFO: renamed from: x */
    public static AbstractC1395A m6346x() {
        return C1419Z.f5895t;
    }

    @Override // p095K4.AbstractC1449u
    /* JADX INFO: renamed from: b */
    public AbstractC1451w mo6347b() {
        AbstractC1451w abstractC1451w = this.f5811o;
        if (abstractC1451w != null) {
            return abstractC1451w;
        }
        AbstractC1451w abstractC1451wMo6347b = super.mo6347b();
        this.f5811o = abstractC1451wMo6347b;
        return abstractC1451wMo6347b;
    }

    @Override // p095K4.AbstractC1449u, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return mo6488q(obj) > 0;
    }

    @Override // p095K4.AbstractC1449u
    /* JADX INFO: renamed from: d */
    int mo6348d(Object[] objArr, int i8) {
        AbstractC1435h0 it = entrySet().iterator();
        while (it.hasNext()) {
            InterfaceC1409O.a aVar = (InterfaceC1409O.a) it.next();
            Arrays.fill(objArr, i8, aVar.getCount() + i8, aVar.mo6489a());
            i8 += aVar.getCount();
        }
        return i8;
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return AbstractC1410P.m6491b(this, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return AbstractC1427d0.m6604d(entrySet());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: n */
    public AbstractC1435h0 iterator() {
        return new a(this, entrySet().iterator());
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return entrySet().toString();
    }

    /* JADX INFO: renamed from: u */
    public abstract AbstractC1397C mo6487i();

    @Override // p095K4.InterfaceC1409O
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public AbstractC1397C entrySet() {
        AbstractC1397C abstractC1397C = this.f5812p;
        if (abstractC1397C != null) {
            return abstractC1397C;
        }
        AbstractC1397C abstractC1397CM6345r = m6345r();
        this.f5812p = abstractC1397CM6345r;
        return abstractC1397CM6345r;
    }

    /* JADX INFO: renamed from: w */
    abstract InterfaceC1409O.a mo6352w(int i8);
}
