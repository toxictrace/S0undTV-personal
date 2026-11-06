package p095K4;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.SortedMap;

/* JADX INFO: renamed from: K4.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1453y implements Map, Serializable {

    /* JADX INFO: renamed from: q */
    static final Map.Entry[] f6017q = new Map.Entry[0];

    /* JADX INFO: renamed from: n */
    private transient AbstractC1397C f6018n;

    /* JADX INFO: renamed from: o */
    private transient AbstractC1397C f6019o;

    /* JADX INFO: renamed from: p */
    private transient AbstractC1449u f6020p;

    /* JADX INFO: renamed from: K4.y$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {

        /* JADX INFO: renamed from: a */
        Comparator f6021a;

        /* JADX INFO: renamed from: b */
        Object[] f6022b;

        /* JADX INFO: renamed from: c */
        int f6023c;

        /* JADX INFO: renamed from: d */
        boolean f6024d;

        /* JADX INFO: renamed from: e */
        C8040a f6025e;

        /* JADX INFO: renamed from: K4.y$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class C8040a {

            /* JADX INFO: renamed from: a */
            private final Object f6026a;

            /* JADX INFO: renamed from: b */
            private final Object f6027b;

            /* JADX INFO: renamed from: c */
            private final Object f6028c;

            C8040a(Object obj, Object obj2, Object obj3) {
                this.f6026a = obj;
                this.f6027b = obj2;
                this.f6028c = obj3;
            }

            /* JADX INFO: renamed from: a */
            IllegalArgumentException m6769a() {
                return new IllegalArgumentException("Multiple entries with same key: " + this.f6026a + "=" + this.f6027b + " and " + this.f6026a + "=" + this.f6028c);
            }
        }

        public a() {
            this(4);
        }

        /* JADX INFO: renamed from: b */
        private AbstractC1453y m6758b(boolean z8) {
            Object[] objArrM6760f;
            C8040a c8040a;
            C8040a c8040a2;
            if (z8 && (c8040a2 = this.f6025e) != null) {
                throw c8040a2.m6769a();
            }
            int length = this.f6023c;
            if (this.f6021a == null) {
                objArrM6760f = this.f6022b;
            } else {
                if (this.f6024d) {
                    this.f6022b = Arrays.copyOf(this.f6022b, length * 2);
                }
                objArrM6760f = this.f6022b;
                if (!z8) {
                    objArrM6760f = m6760f(objArrM6760f, this.f6023c);
                    if (objArrM6760f.length < this.f6022b.length) {
                        length = objArrM6760f.length >>> 1;
                    }
                }
                m6761k(objArrM6760f, length, this.f6021a);
            }
            this.f6024d = true;
            C1418Y c1418yM6539q = C1418Y.m6539q(length, objArrM6760f, this);
            if (!z8 || (c8040a = this.f6025e) == null) {
                return c1418yM6539q;
            }
            throw c8040a.m6769a();
        }

        /* JADX INFO: renamed from: e */
        private void m6759e(int i8) {
            int i9 = i8 * 2;
            Object[] objArr = this.f6022b;
            if (i9 > objArr.length) {
                this.f6022b = Arrays.copyOf(objArr, AbstractC1449u.b.m6714c(objArr.length, i9));
                this.f6024d = false;
            }
        }

        /* JADX INFO: renamed from: f */
        private Object[] m6760f(Object[] objArr, int i8) {
            HashSet hashSet = new HashSet();
            BitSet bitSet = new BitSet();
            for (int i9 = i8 - 1; i9 >= 0; i9--) {
                Object obj = objArr[i9 * 2];
                Objects.requireNonNull(obj);
                if (!hashSet.add(obj)) {
                    bitSet.set(i9);
                }
            }
            if (bitSet.isEmpty()) {
                return objArr;
            }
            Object[] objArr2 = new Object[(i8 - bitSet.cardinality()) * 2];
            int i10 = 0;
            int i11 = 0;
            while (i10 < i8 * 2) {
                if (bitSet.get(i10 >>> 1)) {
                    i10 += 2;
                } else {
                    int i12 = i11 + 1;
                    int i13 = i10 + 1;
                    Object obj2 = objArr[i10];
                    Objects.requireNonNull(obj2);
                    objArr2[i11] = obj2;
                    i11 += 2;
                    i10 += 2;
                    Object obj3 = objArr[i13];
                    Objects.requireNonNull(obj3);
                    objArr2[i12] = obj3;
                }
            }
            return objArr2;
        }

        /* JADX INFO: renamed from: k */
        static void m6761k(Object[] objArr, int i8, Comparator comparator) {
            Map.Entry[] entryArr = new Map.Entry[i8];
            for (int i9 = 0; i9 < i8; i9++) {
                int i10 = i9 * 2;
                Object obj = objArr[i10];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i10 + 1];
                Objects.requireNonNull(obj2);
                entryArr[i9] = new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }
            Arrays.sort(entryArr, 0, i8, AbstractC1415V.m6525b(comparator).m6530f(AbstractC1403I.m6444s()));
            for (int i11 = 0; i11 < i8; i11++) {
                int i12 = i11 * 2;
                objArr[i12] = entryArr[i11].getKey();
                objArr[i12 + 1] = entryArr[i11].getValue();
            }
        }

        /* JADX INFO: renamed from: a */
        public AbstractC1453y m6762a() {
            return m6764d();
        }

        /* JADX INFO: renamed from: c */
        public AbstractC1453y m6763c() {
            return m6758b(false);
        }

        /* JADX INFO: renamed from: d */
        public AbstractC1453y m6764d() {
            return m6758b(true);
        }

        /* JADX INFO: renamed from: g */
        public a m6765g(Object obj, Object obj2) {
            m6759e(this.f6023c + 1);
            AbstractC1436i.m6616a(obj, obj2);
            Object[] objArr = this.f6022b;
            int i8 = this.f6023c;
            objArr[i8 * 2] = obj;
            objArr[(i8 * 2) + 1] = obj2;
            this.f6023c = i8 + 1;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public a m6766h(Map.Entry entry) {
            return m6765g(entry.getKey(), entry.getValue());
        }

        /* JADX INFO: renamed from: i */
        public a m6767i(Iterable iterable) {
            if (iterable instanceof Collection) {
                m6759e(this.f6023c + ((Collection) iterable).size());
            }
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                m6766h((Map.Entry) it.next());
            }
            return this;
        }

        /* JADX INFO: renamed from: j */
        public a m6768j(Map map) {
            return m6767i(map.entrySet());
        }

        a(int i8) {
            this.f6022b = new Object[i8 * 2];
            this.f6023c = 0;
            this.f6024d = false;
        }
    }

    AbstractC1453y() {
    }

    /* JADX INFO: renamed from: a */
    public static a m6747a() {
        return new a();
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC1453y m6748b(Iterable iterable) {
        a aVar = new a(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        aVar.m6767i(iterable);
        return aVar.m6762a();
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC1453y m6749c(Map map) {
        if ((map instanceof AbstractC1453y) && !(map instanceof SortedMap)) {
            AbstractC1453y abstractC1453y = (AbstractC1453y) map;
            if (!abstractC1453y.mo6545h()) {
                return abstractC1453y;
            }
        }
        return m6748b(map.entrySet());
    }

    /* JADX INFO: renamed from: j */
    public static AbstractC1453y m6750j() {
        return C1418Y.f5881u;
    }

    /* JADX INFO: renamed from: k */
    public static AbstractC1453y m6751k(Object obj, Object obj2, Object obj3, Object obj4) {
        AbstractC1436i.m6616a(obj, obj2);
        AbstractC1436i.m6616a(obj3, obj4);
        return C1418Y.m6538p(2, new Object[]{obj, obj2, obj3, obj4});
    }

    /* JADX INFO: renamed from: l */
    public static AbstractC1453y m6752l(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        AbstractC1436i.m6616a(obj, obj2);
        AbstractC1436i.m6616a(obj3, obj4);
        AbstractC1436i.m6616a(obj5, obj6);
        AbstractC1436i.m6616a(obj7, obj8);
        return C1418Y.m6538p(4, new Object[]{obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8});
    }

    /* JADX INFO: renamed from: m */
    public static AbstractC1453y m6753m(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
        AbstractC1436i.m6616a(obj, obj2);
        AbstractC1436i.m6616a(obj3, obj4);
        AbstractC1436i.m6616a(obj5, obj6);
        AbstractC1436i.m6616a(obj7, obj8);
        AbstractC1436i.m6616a(obj9, obj10);
        return C1418Y.m6538p(5, new Object[]{obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10});
    }

    /* JADX INFO: renamed from: n */
    public static AbstractC1453y m6754n(Map.Entry... entryArr) {
        return m6748b(Arrays.asList(entryArr));
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    /* JADX INFO: renamed from: d */
    abstract AbstractC1397C mo6542d();

    /* JADX INFO: renamed from: e */
    abstract AbstractC1397C mo6543e();

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return AbstractC1403I.m6432g(this, obj);
    }

    /* JADX INFO: renamed from: f */
    abstract AbstractC1449u mo6544f();

    @Override // java.util.Map
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public AbstractC1397C entrySet() {
        AbstractC1397C abstractC1397C = this.f6018n;
        if (abstractC1397C != null) {
            return abstractC1397C;
        }
        AbstractC1397C abstractC1397CMo6542d = mo6542d();
        this.f6018n = abstractC1397CMo6542d;
        return abstractC1397CMo6542d;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    /* JADX INFO: renamed from: h */
    abstract boolean mo6545h();

    @Override // java.util.Map
    public int hashCode() {
        return AbstractC1427d0.m6604d(entrySet());
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public AbstractC1397C keySet() {
        AbstractC1397C abstractC1397C = this.f6019o;
        if (abstractC1397C != null) {
            return abstractC1397C;
        }
        AbstractC1397C abstractC1397CMo6543e = mo6543e();
        this.f6019o = abstractC1397CMo6543e;
        return abstractC1397CMo6543e;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public AbstractC1449u values() {
        AbstractC1449u abstractC1449u = this.f6020p;
        if (abstractC1449u != null) {
            return abstractC1449u;
        }
        AbstractC1449u abstractC1449uMo6544f = mo6544f();
        this.f6020p = abstractC1449uMo6544f;
        return abstractC1449uMo6544f;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return AbstractC1403I.m6440o(this);
    }
}
