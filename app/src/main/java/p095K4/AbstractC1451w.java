package p095K4;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: K4.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1451w extends AbstractC1449u implements List, RandomAccess {

    /* JADX INFO: renamed from: o */
    private static final AbstractC1437i0 f6012o = new b(C1417X.f5878r, 0);

    /* JADX INFO: renamed from: K4.w$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends AbstractC1449u.a {
        public a() {
            this(4);
        }

        @Override // p095K4.AbstractC1449u.b
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public a mo6354a(Object obj) {
            super.m6711d(obj);
            return this;
        }

        /* JADX INFO: renamed from: i */
        public a m6736i(Object... objArr) {
            super.m6712e(objArr);
            return this;
        }

        /* JADX INFO: renamed from: j */
        public a m6737j(Iterable iterable) {
            super.mo6710b(iterable);
            return this;
        }

        /* JADX INFO: renamed from: k */
        public AbstractC1451w m6738k() {
            this.f6009c = true;
            return AbstractC1451w.m6725r(this.f6007a, this.f6008b);
        }

        /* JADX INFO: renamed from: l */
        AbstractC1451w m6739l(Comparator comparator) {
            this.f6009c = true;
            Arrays.sort(this.f6007a, 0, this.f6008b, comparator);
            return AbstractC1451w.m6725r(this.f6007a, this.f6008b);
        }

        a(int i8) {
            super(i8);
        }
    }

    /* JADX INFO: renamed from: K4.w$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b extends AbstractC1420a {

        /* JADX INFO: renamed from: p */
        private final AbstractC1451w f6013p;

        b(AbstractC1451w abstractC1451w, int i8) {
            super(abstractC1451w.size(), i8);
            this.f6013p = abstractC1451w;
        }

        @Override // p095K4.AbstractC1420a
        /* JADX INFO: renamed from: c */
        protected Object mo6415c(int i8) {
            return this.f6013p.get(i8);
        }
    }

    /* JADX INFO: renamed from: K4.w$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c extends AbstractC1451w {

        /* JADX INFO: renamed from: p */
        final transient int f6014p;

        /* JADX INFO: renamed from: q */
        final transient int f6015q;

        c(int i8, int i9) {
            this.f6014p = i8;
            this.f6015q = i9;
        }

        @Override // p095K4.AbstractC1451w, java.util.List
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public AbstractC1451w subList(int i8, int i9) {
            AbstractC1315o.m5666t(i8, i9, this.f6015q);
            AbstractC1451w abstractC1451w = AbstractC1451w.this;
            int i10 = this.f6014p;
            return abstractC1451w.subList(i8 + i10, i9 + i10);
        }

        @Override // p095K4.AbstractC1449u
        /* JADX INFO: renamed from: e */
        Object[] mo6535e() {
            return AbstractC1451w.this.mo6535e();
        }

        @Override // p095K4.AbstractC1449u
        /* JADX INFO: renamed from: f */
        int mo6536f() {
            return AbstractC1451w.this.mo6537l() + this.f6014p + this.f6015q;
        }

        @Override // java.util.List
        public Object get(int i8) {
            AbstractC1315o.m5660n(i8, this.f6015q);
            return AbstractC1451w.this.get(i8 + this.f6014p);
        }

        @Override // p095K4.AbstractC1451w, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // p095K4.AbstractC1449u
        /* JADX INFO: renamed from: l */
        int mo6537l() {
            return AbstractC1451w.this.mo6537l() + this.f6014p;
        }

        @Override // p095K4.AbstractC1451w, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // p095K4.AbstractC1449u
        /* JADX INFO: renamed from: m */
        boolean mo6360m() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f6015q;
        }

        @Override // p095K4.AbstractC1451w, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i8) {
            return super.listIterator(i8);
        }
    }

    AbstractC1451w() {
    }

    /* JADX INFO: renamed from: B */
    public static AbstractC1451w m6715B() {
        return C1417X.f5878r;
    }

    /* JADX INFO: renamed from: C */
    public static AbstractC1451w m6716C(Object obj) {
        return m6728w(obj);
    }

    /* JADX INFO: renamed from: D */
    public static AbstractC1451w m6717D(Object obj, Object obj2) {
        return m6728w(obj, obj2);
    }

    /* JADX INFO: renamed from: E */
    public static AbstractC1451w m6718E(Object obj, Object obj2, Object obj3) {
        return m6728w(obj, obj2, obj3);
    }

    /* JADX INFO: renamed from: F */
    public static AbstractC1451w m6719F(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return m6728w(obj, obj2, obj3, obj4, obj5);
    }

    /* JADX INFO: renamed from: G */
    public static AbstractC1451w m6720G(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return m6728w(obj, obj2, obj3, obj4, obj5, obj6);
    }

    /* JADX INFO: renamed from: H */
    public static AbstractC1451w m6721H(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        return m6728w(obj, obj2, obj3, obj4, obj5, obj6, obj7);
    }

    /* JADX INFO: renamed from: I */
    public static AbstractC1451w m6722I(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object... objArr) {
        AbstractC1315o.m5651e(objArr.length <= 2147483635, "the total number of elements must fit in an int");
        Object[] objArr2 = new Object[objArr.length + 12];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        objArr2[6] = obj7;
        objArr2[7] = obj8;
        objArr2[8] = obj9;
        objArr2[9] = obj10;
        objArr2[10] = obj11;
        objArr2[11] = obj12;
        System.arraycopy(objArr, 0, objArr2, 12, objArr.length);
        return m6728w(objArr2);
    }

    /* JADX INFO: renamed from: J */
    public static AbstractC1451w m6723J(Comparator comparator, Iterable iterable) {
        AbstractC1315o.m5662p(comparator);
        Object[] objArrM6392k = AbstractC1399E.m6392k(iterable);
        AbstractC1413T.m6498b(objArrM6392k);
        Arrays.sort(objArrM6392k, comparator);
        return m6724o(objArrM6392k);
    }

    /* JADX INFO: renamed from: o */
    static AbstractC1451w m6724o(Object[] objArr) {
        return m6725r(objArr, objArr.length);
    }

    /* JADX INFO: renamed from: r */
    static AbstractC1451w m6725r(Object[] objArr, int i8) {
        return i8 == 0 ? m6715B() : new C1417X(objArr, i8);
    }

    /* JADX INFO: renamed from: u */
    public static a m6726u() {
        return new a();
    }

    /* JADX INFO: renamed from: v */
    public static a m6727v(int i8) {
        AbstractC1436i.m6617b(i8, "expectedSize");
        return new a(i8);
    }

    /* JADX INFO: renamed from: w */
    private static AbstractC1451w m6728w(Object... objArr) {
        return m6724o(AbstractC1413T.m6498b(objArr));
    }

    /* JADX INFO: renamed from: x */
    public static AbstractC1451w m6729x(Collection collection) {
        if (!(collection instanceof AbstractC1449u)) {
            return m6728w(collection.toArray());
        }
        AbstractC1451w abstractC1451wMo6347b = ((AbstractC1449u) collection).mo6347b();
        return abstractC1451wMo6347b.mo6360m() ? m6724o(abstractC1451wMo6347b.toArray()) : abstractC1451wMo6347b;
    }

    /* JADX INFO: renamed from: y */
    public static AbstractC1451w m6730y(Object[] objArr) {
        return objArr.length == 0 ? m6715B() : m6728w((Object[]) objArr.clone());
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public AbstractC1437i0 listIterator(int i8) {
        AbstractC1315o.m5664r(i8, size());
        return isEmpty() ? f6012o : new b(this, i8);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: K */
    public AbstractC1451w subList(int i8, int i9) {
        AbstractC1315o.m5666t(i8, i9, size());
        int i10 = i9 - i8;
        if (i10 == size()) {
            return this;
        }
        return i10 == 0 ? m6715B() : m6733L(i8, i9);
    }

    /* JADX INFO: renamed from: L */
    AbstractC1451w m6733L(int i8, int i9) {
        return new c(i8, i9 - i8);
    }

    @Override // java.util.List
    public final void add(int i8, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i8, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // p095K4.AbstractC1449u, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // p095K4.AbstractC1449u
    /* JADX INFO: renamed from: d */
    int mo6348d(Object[] objArr, int i8) {
        int size = size();
        for (int i9 = 0; i9 < size; i9++) {
            objArr[i8 + i9] = get(i9);
        }
        return i8 + size;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return AbstractC1402H.m6418b(this, obj);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i8 = 1;
        for (int i9 = 0; i9 < size; i9++) {
            i8 = ~(~((i8 * 31) + get(i9).hashCode()));
        }
        return i8;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return AbstractC1402H.m6419c(this, obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return AbstractC1402H.m6421e(this, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public AbstractC1435h0 iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final Object remove(int i8) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i8, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public AbstractC1437i0 listIterator() {
        return listIterator(0);
    }

    @Override // p095K4.AbstractC1449u
    /* JADX INFO: renamed from: b */
    public final AbstractC1451w mo6347b() {
        return this;
    }
}
