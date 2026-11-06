package p095K4;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import p086J4.AbstractC1311k;
import p086J4.AbstractC1315o;
import p131O4.AbstractC1798h;

/* JADX INFO: renamed from: K4.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C1439k extends AbstractMap implements Serializable {

    /* JADX INFO: renamed from: w */
    private static final Object f5976w = new Object();

    /* JADX INFO: renamed from: n */
    private transient Object f5977n;

    /* JADX INFO: renamed from: o */
    transient int[] f5978o;

    /* JADX INFO: renamed from: p */
    transient Object[] f5979p;

    /* JADX INFO: renamed from: q */
    transient Object[] f5980q;

    /* JADX INFO: renamed from: r */
    private transient int f5981r;

    /* JADX INFO: renamed from: s */
    private transient int f5982s;

    /* JADX INFO: renamed from: t */
    private transient Set f5983t;

    /* JADX INFO: renamed from: u */
    private transient Set f5984u;

    /* JADX INFO: renamed from: v */
    private transient Collection f5985v;

    /* JADX INFO: renamed from: K4.k$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends e {
        a() {
            super(C1439k.this, null);
        }

        @Override // p095K4.C1439k.e
        /* JADX INFO: renamed from: d */
        Object mo6675d(int i8) {
            return C1439k.this.m6626H(i8);
        }
    }

    /* JADX INFO: renamed from: K4.k$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends e {
        b() {
            super(C1439k.this, null);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p095K4.C1439k.e
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map.Entry mo6675d(int i8) {
            return C1439k.this.new g(i8);
        }
    }

    /* JADX INFO: renamed from: K4.k$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c extends e {
        c() {
            super(C1439k.this, null);
        }

        @Override // p095K4.C1439k.e
        /* JADX INFO: renamed from: d */
        Object mo6675d(int i8) {
            return C1439k.this.m6638X(i8);
        }
    }

    /* JADX INFO: renamed from: K4.k$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class d extends AbstractSet {
        d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C1439k.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map mapM6673x = C1439k.this.m6673x();
            if (mapM6673x != null) {
                return mapM6673x.entrySet().contains(obj);
            }
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                int iM6625E = C1439k.this.m6625E(entry.getKey());
                if (iM6625E != -1 && AbstractC1311k.m5637a(C1439k.this.m6638X(iM6625E), entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return C1439k.this.m6674z();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iM6624C;
            int iM6685f;
            Map mapM6673x = C1439k.this.m6673x();
            if (mapM6673x != null) {
                return mapM6673x.entrySet().remove(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (C1439k.this.m6662K() || (iM6685f = AbstractC1440l.m6685f(entry.getKey(), entry.getValue(), (iM6624C = C1439k.this.m6624C()), C1439k.this.m6630O(), C1439k.this.m6628M(), C1439k.this.m6629N(), C1439k.this.m6631P())) == -1) {
                return false;
            }
            C1439k.this.m6661J(iM6685f, iM6624C);
            C1439k.m6643e(C1439k.this);
            C1439k.this.m6657D();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C1439k.this.size();
        }
    }

    /* JADX INFO: renamed from: K4.k$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class f extends AbstractSet {
        f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C1439k.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return C1439k.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return C1439k.this.m6660I();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map mapM6673x = C1439k.this.m6673x();
            if (mapM6673x != null) {
                return mapM6673x.keySet().remove(obj);
            }
            return C1439k.this.m6627L(obj) != C1439k.f5976w;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C1439k.this.size();
        }
    }

    /* JADX INFO: renamed from: K4.k$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    final class g extends AbstractC1428e {

        /* JADX INFO: renamed from: n */
        private final Object f5995n;

        /* JADX INFO: renamed from: o */
        private int f5996o;

        g(int i8) {
            this.f5995n = C1439k.this.m6626H(i8);
            this.f5996o = i8;
        }

        /* JADX INFO: renamed from: a */
        private void m6679a() {
            int i8 = this.f5996o;
            if (i8 == -1 || i8 >= C1439k.this.size() || !AbstractC1311k.m5637a(this.f5995n, C1439k.this.m6626H(this.f5996o))) {
                this.f5996o = C1439k.this.m6625E(this.f5995n);
            }
        }

        @Override // p095K4.AbstractC1428e, java.util.Map.Entry
        public Object getKey() {
            return this.f5995n;
        }

        @Override // p095K4.AbstractC1428e, java.util.Map.Entry
        public Object getValue() {
            Map mapM6673x = C1439k.this.m6673x();
            if (mapM6673x != null) {
                return AbstractC1412S.m6495a(mapM6673x.get(this.f5995n));
            }
            m6679a();
            int i8 = this.f5996o;
            return i8 == -1 ? AbstractC1412S.m6496b() : C1439k.this.m6638X(i8);
        }

        @Override // p095K4.AbstractC1428e, java.util.Map.Entry
        public Object setValue(Object obj) {
            Map mapM6673x = C1439k.this.m6673x();
            if (mapM6673x != null) {
                return AbstractC1412S.m6495a(mapM6673x.put(this.f5995n, obj));
            }
            m6679a();
            int i8 = this.f5996o;
            if (i8 == -1) {
                C1439k.this.put(this.f5995n, obj);
                return AbstractC1412S.m6496b();
            }
            Object objM6638X = C1439k.this.m6638X(i8);
            C1439k.this.m6637W(this.f5996o, obj);
            return objM6638X;
        }
    }

    /* JADX INFO: renamed from: K4.k$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class h extends AbstractCollection {
        h() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            C1439k.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return C1439k.this.m6664Y();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return C1439k.this.size();
        }
    }

    C1439k() {
        m6658F(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public int m6624C() {
        return (1 << (this.f5981r & 31)) - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public int m6625E(Object obj) {
        if (m6662K()) {
            return -1;
        }
        int iM6707c = AbstractC1447s.m6707c(obj);
        int iM6624C = m6624C();
        int iM6687h = AbstractC1440l.m6687h(m6630O(), iM6707c & iM6624C);
        if (iM6687h == 0) {
            return -1;
        }
        int iM6681b = AbstractC1440l.m6681b(iM6707c, iM6624C);
        do {
            int i8 = iM6687h - 1;
            int iM6654y = m6654y(i8);
            if (AbstractC1440l.m6681b(iM6654y, iM6624C) == iM6681b && AbstractC1311k.m5637a(obj, m6626H(i8))) {
                return i8;
            }
            iM6687h = AbstractC1440l.m6682c(iM6654y, iM6624C);
        } while (iM6687h != 0);
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public Object m6626H(int i8) {
        return m6629N()[i8];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public Object m6627L(Object obj) {
        if (m6662K()) {
            return f5976w;
        }
        int iM6624C = m6624C();
        int iM6685f = AbstractC1440l.m6685f(obj, null, iM6624C, m6630O(), m6628M(), m6629N(), null);
        if (iM6685f == -1) {
            return f5976w;
        }
        Object objM6638X = m6638X(iM6685f);
        m6661J(iM6685f, iM6624C);
        this.f5982s--;
        m6657D();
        return objM6638X;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public int[] m6628M() {
        int[] iArr = this.f5978o;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public Object[] m6629N() {
        Object[] objArr = this.f5979p;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public Object m6630O() {
        Object obj = this.f5977n;
        Objects.requireNonNull(obj);
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public Object[] m6631P() {
        Object[] objArr = this.f5980q;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: renamed from: R */
    private void m6632R(int i8) {
        int iMin;
        int length = m6628M().length;
        if (i8 <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        m6663Q(iMin);
    }

    /* JADX INFO: renamed from: S */
    private int m6633S(int i8, int i9, int i10, int i11) {
        Object objM6680a = AbstractC1440l.m6680a(i9);
        int i12 = i9 - 1;
        if (i11 != 0) {
            AbstractC1440l.m6688i(objM6680a, i10 & i12, i11 + 1);
        }
        Object objM6630O = m6630O();
        int[] iArrM6628M = m6628M();
        for (int i13 = 0; i13 <= i8; i13++) {
            int iM6687h = AbstractC1440l.m6687h(objM6630O, i13);
            while (iM6687h != 0) {
                int i14 = iM6687h - 1;
                int i15 = iArrM6628M[i14];
                int iM6681b = AbstractC1440l.m6681b(i15, i8) | i13;
                int i16 = iM6681b & i12;
                int iM6687h2 = AbstractC1440l.m6687h(objM6680a, i16);
                AbstractC1440l.m6688i(objM6680a, i16, iM6687h);
                iArrM6628M[i14] = AbstractC1440l.m6683d(iM6681b, iM6687h2, i12);
                iM6687h = AbstractC1440l.m6682c(i15, i8);
            }
        }
        this.f5977n = objM6680a;
        m6635U(i12);
        return i12;
    }

    /* JADX INFO: renamed from: T */
    private void m6634T(int i8, int i9) {
        m6628M()[i8] = i9;
    }

    /* JADX INFO: renamed from: U */
    private void m6635U(int i8) {
        this.f5981r = AbstractC1440l.m6683d(this.f5981r, 32 - Integer.numberOfLeadingZeros(i8), 31);
    }

    /* JADX INFO: renamed from: V */
    private void m6636V(int i8, Object obj) {
        m6629N()[i8] = obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public void m6637W(int i8, Object obj) {
        m6631P()[i8] = obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public Object m6638X(int i8) {
        return m6631P()[i8];
    }

    /* JADX INFO: renamed from: e */
    static /* synthetic */ int m6643e(C1439k c1439k) {
        int i8 = c1439k.f5982s;
        c1439k.f5982s = i8 - 1;
        return i8;
    }

    /* JADX INFO: renamed from: r */
    public static C1439k m6652r() {
        return new C1439k();
    }

    /* JADX INFO: renamed from: w */
    public static C1439k m6653w(int i8) {
        return new C1439k(i8);
    }

    /* JADX INFO: renamed from: y */
    private int m6654y(int i8) {
        return m6628M()[i8];
    }

    /* JADX INFO: renamed from: A */
    int m6655A() {
        return isEmpty() ? -1 : 0;
    }

    /* JADX INFO: renamed from: B */
    int m6656B(int i8) {
        int i9 = i8 + 1;
        if (i9 < this.f5982s) {
            return i9;
        }
        return -1;
    }

    /* JADX INFO: renamed from: D */
    void m6657D() {
        this.f5981r += 32;
    }

    /* JADX INFO: renamed from: F */
    void m6658F(int i8) {
        AbstractC1315o.m5651e(i8 >= 0, "Expected size must be >= 0");
        this.f5981r = AbstractC1798h.m8564g(i8, 1, 1073741823);
    }

    /* JADX INFO: renamed from: G */
    void m6659G(int i8, Object obj, Object obj2, int i9, int i10) {
        m6634T(i8, AbstractC1440l.m6683d(i9, 0, i10));
        m6636V(i8, obj);
        m6637W(i8, obj2);
    }

    /* JADX INFO: renamed from: I */
    Iterator m6660I() {
        Map mapM6673x = m6673x();
        return mapM6673x != null ? mapM6673x.keySet().iterator() : new a();
    }

    /* JADX INFO: renamed from: J */
    void m6661J(int i8, int i9) {
        Object objM6630O = m6630O();
        int[] iArrM6628M = m6628M();
        Object[] objArrM6629N = m6629N();
        Object[] objArrM6631P = m6631P();
        int size = size();
        int i10 = size - 1;
        if (i8 >= i10) {
            objArrM6629N[i8] = null;
            objArrM6631P[i8] = null;
            iArrM6628M[i8] = 0;
            return;
        }
        Object obj = objArrM6629N[i10];
        objArrM6629N[i8] = obj;
        objArrM6631P[i8] = objArrM6631P[i10];
        objArrM6629N[i10] = null;
        objArrM6631P[i10] = null;
        iArrM6628M[i8] = iArrM6628M[i10];
        iArrM6628M[i10] = 0;
        int iM6707c = AbstractC1447s.m6707c(obj) & i9;
        int iM6687h = AbstractC1440l.m6687h(objM6630O, iM6707c);
        if (iM6687h == size) {
            AbstractC1440l.m6688i(objM6630O, iM6707c, i8 + 1);
            return;
        }
        while (true) {
            int i11 = iM6687h - 1;
            int i12 = iArrM6628M[i11];
            int iM6682c = AbstractC1440l.m6682c(i12, i9);
            if (iM6682c == size) {
                iArrM6628M[i11] = AbstractC1440l.m6683d(i12, i8 + 1, i9);
                return;
            }
            iM6687h = iM6682c;
        }
    }

    /* JADX INFO: renamed from: K */
    boolean m6662K() {
        return this.f5977n == null;
    }

    /* JADX INFO: renamed from: Q */
    void m6663Q(int i8) {
        this.f5978o = Arrays.copyOf(m6628M(), i8);
        this.f5979p = Arrays.copyOf(m6629N(), i8);
        this.f5980q = Arrays.copyOf(m6631P(), i8);
    }

    /* JADX INFO: renamed from: Y */
    Iterator m6664Y() {
        Map mapM6673x = m6673x();
        return mapM6673x != null ? mapM6673x.values().iterator() : new c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (m6662K()) {
            return;
        }
        m6657D();
        Map mapM6673x = m6673x();
        if (mapM6673x != null) {
            this.f5981r = AbstractC1798h.m8564g(size(), 3, 1073741823);
            mapM6673x.clear();
            this.f5977n = null;
            this.f5982s = 0;
            return;
        }
        Arrays.fill(m6629N(), 0, this.f5982s, (Object) null);
        Arrays.fill(m6631P(), 0, this.f5982s, (Object) null);
        AbstractC1440l.m6686g(m6630O());
        Arrays.fill(m6628M(), 0, this.f5982s, 0);
        this.f5982s = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Map mapM6673x = m6673x();
        if (mapM6673x != null) {
            return mapM6673x.containsKey(obj);
        }
        return m6625E(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        Map mapM6673x = m6673x();
        if (mapM6673x != null) {
            return mapM6673x.containsValue(obj);
        }
        for (int i8 = 0; i8 < this.f5982s; i8++) {
            if (AbstractC1311k.m5637a(obj, m6638X(i8))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        Set set = this.f5984u;
        if (set != null) {
            return set;
        }
        Set setM6669s = m6669s();
        this.f5984u = setM6669s;
        return setM6669s;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Map mapM6673x = m6673x();
        if (mapM6673x != null) {
            return mapM6673x.get(obj);
        }
        int iM6625E = m6625E(obj);
        if (iM6625E == -1) {
            return null;
        }
        m6665n(iM6625E);
        return m6638X(iM6625E);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set set = this.f5983t;
        if (set != null) {
            return set;
        }
        Set setM6671u = m6671u();
        this.f5983t = setM6671u;
        return setM6671u;
    }

    /* JADX INFO: renamed from: o */
    int m6666o(int i8, int i9) {
        return i8 - 1;
    }

    /* JADX INFO: renamed from: p */
    int m6667p() {
        AbstractC1315o.m5668v(m6662K(), "Arrays already allocated");
        int i8 = this.f5981r;
        int iM6689j = AbstractC1440l.m6689j(i8);
        this.f5977n = AbstractC1440l.m6680a(iM6689j);
        m6635U(iM6689j - 1);
        this.f5978o = new int[i8];
        this.f5979p = new Object[i8];
        this.f5980q = new Object[i8];
        return i8;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        if (m6662K()) {
            m6667p();
        }
        Map mapM6673x = m6673x();
        if (mapM6673x != null) {
            return mapM6673x.put(obj, obj2);
        }
        int[] iArrM6628M = m6628M();
        Object[] objArrM6629N = m6629N();
        Object[] objArrM6631P = m6631P();
        int i8 = this.f5982s;
        int i9 = i8 + 1;
        int iM6707c = AbstractC1447s.m6707c(obj);
        int iM6624C = m6624C();
        int i10 = iM6707c & iM6624C;
        int iM6687h = AbstractC1440l.m6687h(m6630O(), i10);
        if (iM6687h != 0) {
            int iM6681b = AbstractC1440l.m6681b(iM6707c, iM6624C);
            int i11 = 0;
            while (true) {
                int i12 = iM6687h - 1;
                int i13 = iArrM6628M[i12];
                if (AbstractC1440l.m6681b(i13, iM6624C) == iM6681b && AbstractC1311k.m5637a(obj, objArrM6629N[i12])) {
                    Object obj3 = objArrM6631P[i12];
                    objArrM6631P[i12] = obj2;
                    m6665n(i12);
                    return obj3;
                }
                int iM6682c = AbstractC1440l.m6682c(i13, iM6624C);
                i11++;
                if (iM6682c == 0) {
                    if (i11 < 9) {
                        if (i9 <= iM6624C) {
                            iArrM6628M[i12] = AbstractC1440l.m6683d(i13, i9, iM6624C);
                            break;
                        }
                        iM6624C = m6633S(iM6624C, AbstractC1440l.m6684e(iM6624C), iM6707c, i8);
                        break;
                    }
                    return m6668q().put(obj, obj2);
                }
                obj = obj;
                obj2 = obj2;
                iM6687h = iM6682c;
            }
        } else if (i9 > iM6624C) {
            iM6624C = m6633S(iM6624C, AbstractC1440l.m6684e(iM6624C), iM6707c, i8);
        } else {
            AbstractC1440l.m6688i(m6630O(), i10, i9);
        }
        int i14 = iM6624C;
        m6632R(i9);
        m6659G(i8, obj, obj2, iM6707c, i14);
        this.f5982s = i9;
        m6657D();
        return null;
    }

    /* JADX INFO: renamed from: q */
    Map m6668q() {
        Map mapM6670t = m6670t(m6624C() + 1);
        int iM6655A = m6655A();
        while (iM6655A >= 0) {
            mapM6670t.put(m6626H(iM6655A), m6638X(iM6655A));
            iM6655A = m6656B(iM6655A);
        }
        this.f5977n = mapM6670t;
        this.f5978o = null;
        this.f5979p = null;
        this.f5980q = null;
        m6657D();
        return mapM6670t;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        Map mapM6673x = m6673x();
        if (mapM6673x != null) {
            return mapM6673x.remove(obj);
        }
        Object objM6627L = m6627L(obj);
        if (objM6627L == f5976w) {
            return null;
        }
        return objM6627L;
    }

    /* JADX INFO: renamed from: s */
    Set m6669s() {
        return new d();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map mapM6673x = m6673x();
        return mapM6673x != null ? mapM6673x.size() : this.f5982s;
    }

    /* JADX INFO: renamed from: t */
    Map m6670t(int i8) {
        return new LinkedHashMap(i8, 1.0f);
    }

    /* JADX INFO: renamed from: u */
    Set m6671u() {
        return new f();
    }

    /* JADX INFO: renamed from: v */
    Collection m6672v() {
        return new h();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        Collection collection = this.f5985v;
        if (collection != null) {
            return collection;
        }
        Collection collectionM6672v = m6672v();
        this.f5985v = collectionM6672v;
        return collectionM6672v;
    }

    /* JADX INFO: renamed from: x */
    Map m6673x() {
        Object obj = this.f5977n;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: z */
    Iterator m6674z() {
        Map mapM6673x = m6673x();
        return mapM6673x != null ? mapM6673x.entrySet().iterator() : new b();
    }

    C1439k(int i8) {
        m6658F(i8);
    }

    /* JADX INFO: renamed from: K4.k$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private abstract class e implements Iterator {

        /* JADX INFO: renamed from: n */
        int f5990n;

        /* JADX INFO: renamed from: o */
        int f5991o;

        /* JADX INFO: renamed from: p */
        int f5992p;

        private e() {
            this.f5990n = C1439k.this.f5981r;
            this.f5991o = C1439k.this.m6655A();
            this.f5992p = -1;
        }

        /* JADX INFO: renamed from: c */
        private void m6677c() {
            if (C1439k.this.f5981r != this.f5990n) {
                throw new ConcurrentModificationException();
            }
        }

        /* JADX INFO: renamed from: d */
        abstract Object mo6675d(int i8);

        /* JADX INFO: renamed from: e */
        void m6678e() {
            this.f5990n += 32;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f5991o >= 0;
        }

        @Override // java.util.Iterator
        public Object next() {
            m6677c();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i8 = this.f5991o;
            this.f5992p = i8;
            Object objMo6675d = mo6675d(i8);
            this.f5991o = C1439k.this.m6656B(this.f5991o);
            return objMo6675d;
        }

        @Override // java.util.Iterator
        public void remove() {
            m6677c();
            AbstractC1436i.m6619d(this.f5992p >= 0);
            m6678e();
            C1439k c1439k = C1439k.this;
            c1439k.remove(c1439k.m6626H(this.f5992p));
            this.f5991o = C1439k.this.m6666o(this.f5991o, this.f5992p);
            this.f5992p = -1;
        }

        /* synthetic */ e(C1439k c1439k, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: n */
    void m6665n(int i8) {
    }
}
