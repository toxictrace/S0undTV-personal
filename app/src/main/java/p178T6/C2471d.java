package p178T6;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import p169S6.AbstractC2358d;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p352l7.AbstractC6584d;

/* JADX INFO: renamed from: T6.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2471d implements Map, Serializable {

    /* JADX INFO: renamed from: A */
    public static final a f10451A = new a(null);

    /* JADX INFO: renamed from: B */
    private static final C2471d f10452B;

    /* JADX INFO: renamed from: n */
    private Object[] f10453n;

    /* JADX INFO: renamed from: o */
    private Object[] f10454o;

    /* JADX INFO: renamed from: p */
    private int[] f10455p;

    /* JADX INFO: renamed from: q */
    private int[] f10456q;

    /* JADX INFO: renamed from: r */
    private int f10457r;

    /* JADX INFO: renamed from: s */
    private int f10458s;

    /* JADX INFO: renamed from: t */
    private int f10459t;

    /* JADX INFO: renamed from: u */
    private int f10460u;

    /* JADX INFO: renamed from: v */
    private int f10461v;

    /* JADX INFO: renamed from: w */
    private C2473f f10462w;

    /* JADX INFO: renamed from: x */
    private C2474g f10463x;

    /* JADX INFO: renamed from: y */
    private C2472e f10464y;

    /* JADX INFO: renamed from: z */
    private boolean f10465z;

    /* JADX INFO: renamed from: T6.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public final int m11695c(int i8) {
            return Integer.highestOneBit(AbstractC6584d.m32088b(i8, 1) * 3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public final int m11696d(int i8) {
            return Integer.numberOfLeadingZeros(i8) + 1;
        }

        /* JADX INFO: renamed from: e */
        public final C2471d m11697e() {
            return C2471d.f10452B;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: T6.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b extends d implements Iterator {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2471d c2471d) {
            super(c2471d);
            AbstractC6232n.m31003e(c2471d, "map");
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public c next() {
            m11702c();
            if (m11703d() >= m11705f().f10458s) {
                throw new NoSuchElementException();
            }
            int iM11703d = m11703d();
            m11707h(iM11703d + 1);
            m11708i(iM11703d);
            c cVar = new c(m11705f(), m11704e());
            m11706g();
            return cVar;
        }

        /* JADX INFO: renamed from: k */
        public final void m11699k(StringBuilder sb) {
            AbstractC6232n.m31003e(sb, "sb");
            if (m11703d() >= m11705f().f10458s) {
                throw new NoSuchElementException();
            }
            int iM11703d = m11703d();
            m11707h(iM11703d + 1);
            m11708i(iM11703d);
            Object obj = m11705f().f10453n[m11704e()];
            if (obj == m11705f()) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = m11705f().f10454o;
            AbstractC6232n.m31000b(objArr);
            Object obj2 = objArr[m11704e()];
            if (obj2 == m11705f()) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            m11706g();
        }

        /* JADX INFO: renamed from: l */
        public final int m11700l() {
            if (m11703d() >= m11705f().f10458s) {
                throw new NoSuchElementException();
            }
            int iM11703d = m11703d();
            m11707h(iM11703d + 1);
            m11708i(iM11703d);
            Object obj = m11705f().f10453n[m11704e()];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = m11705f().f10454o;
            AbstractC6232n.m31000b(objArr);
            Object obj2 = objArr[m11704e()];
            int iHashCode2 = iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
            m11706g();
            return iHashCode2;
        }
    }

    /* JADX INFO: renamed from: T6.d$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c implements Map.Entry {

        /* JADX INFO: renamed from: n */
        private final C2471d f10466n;

        /* JADX INFO: renamed from: o */
        private final int f10467o;

        /* JADX INFO: renamed from: p */
        private final int f10468p;

        public c(C2471d c2471d, int i8) {
            AbstractC6232n.m31003e(c2471d, "map");
            this.f10466n = c2471d;
            this.f10467o = i8;
            this.f10468p = c2471d.f10460u;
        }

        /* JADX INFO: renamed from: a */
        private final void m11701a() {
            if (this.f10466n.f10460u != this.f10468p) {
                throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
            }
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return AbstractC6232n.m30999a(entry.getKey(), getKey()) && AbstractC6232n.m30999a(entry.getValue(), getValue());
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            m11701a();
            return this.f10466n.f10453n[this.f10467o];
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            m11701a();
            Object[] objArr = this.f10466n.f10454o;
            AbstractC6232n.m31000b(objArr);
            return objArr[this.f10467o];
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object key = getKey();
            int iHashCode = key != null ? key.hashCode() : 0;
            Object value = getValue();
            return iHashCode ^ (value != null ? value.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            m11701a();
            this.f10466n.m11685l();
            Object[] objArrM11669j = this.f10466n.m11669j();
            int i8 = this.f10467o;
            Object obj2 = objArrM11669j[i8];
            objArrM11669j[i8] = obj;
            return obj2;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(getKey());
            sb.append('=');
            sb.append(getValue());
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: T6.d$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class d {

        /* JADX INFO: renamed from: n */
        private final C2471d f10469n;

        /* JADX INFO: renamed from: o */
        private int f10470o;

        /* JADX INFO: renamed from: p */
        private int f10471p;

        /* JADX INFO: renamed from: q */
        private int f10472q;

        public d(C2471d c2471d) {
            AbstractC6232n.m31003e(c2471d, "map");
            this.f10469n = c2471d;
            this.f10471p = -1;
            this.f10472q = c2471d.f10460u;
            m11706g();
        }

        /* JADX INFO: renamed from: c */
        public final void m11702c() {
            if (this.f10469n.f10460u != this.f10472q) {
                throw new ConcurrentModificationException();
            }
        }

        /* JADX INFO: renamed from: d */
        public final int m11703d() {
            return this.f10470o;
        }

        /* JADX INFO: renamed from: e */
        public final int m11704e() {
            return this.f10471p;
        }

        /* JADX INFO: renamed from: f */
        public final C2471d m11705f() {
            return this.f10469n;
        }

        /* JADX INFO: renamed from: g */
        public final void m11706g() {
            while (this.f10470o < this.f10469n.f10458s) {
                int[] iArr = this.f10469n.f10455p;
                int i8 = this.f10470o;
                if (iArr[i8] >= 0) {
                    return;
                } else {
                    this.f10470o = i8 + 1;
                }
            }
        }

        /* JADX INFO: renamed from: h */
        public final void m11707h(int i8) {
            this.f10470o = i8;
        }

        public final boolean hasNext() {
            return this.f10470o < this.f10469n.f10458s;
        }

        /* JADX INFO: renamed from: i */
        public final void m11708i(int i8) {
            this.f10471p = i8;
        }

        public final void remove() {
            m11702c();
            if (this.f10471p == -1) {
                throw new IllegalStateException("Call next() before removing element from the iterator.");
            }
            this.f10469n.m11685l();
            this.f10469n.m11658J(this.f10471p);
            this.f10471p = -1;
            this.f10472q = this.f10469n.f10460u;
        }
    }

    /* JADX INFO: renamed from: T6.d$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class e extends d implements Iterator {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C2471d c2471d) {
            super(c2471d);
            AbstractC6232n.m31003e(c2471d, "map");
        }

        @Override // java.util.Iterator
        public Object next() {
            m11702c();
            if (m11703d() >= m11705f().f10458s) {
                throw new NoSuchElementException();
            }
            int iM11703d = m11703d();
            m11707h(iM11703d + 1);
            m11708i(iM11703d);
            Object obj = m11705f().f10453n[m11704e()];
            m11706g();
            return obj;
        }
    }

    /* JADX INFO: renamed from: T6.d$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class f extends d implements Iterator {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C2471d c2471d) {
            super(c2471d);
            AbstractC6232n.m31003e(c2471d, "map");
        }

        @Override // java.util.Iterator
        public Object next() {
            m11702c();
            if (m11703d() >= m11705f().f10458s) {
                throw new NoSuchElementException();
            }
            int iM11703d = m11703d();
            m11707h(iM11703d + 1);
            m11708i(iM11703d);
            Object[] objArr = m11705f().f10454o;
            AbstractC6232n.m31000b(objArr);
            Object obj = objArr[m11704e()];
            m11706g();
            return obj;
        }
    }

    static {
        C2471d c2471d = new C2471d(0);
        c2471d.f10465z = true;
        f10452B = c2471d;
    }

    private C2471d(Object[] objArr, Object[] objArr2, int[] iArr, int[] iArr2, int i8, int i9) {
        this.f10453n = objArr;
        this.f10454o = objArr2;
        this.f10455p = iArr;
        this.f10456q = iArr2;
        this.f10457r = i8;
        this.f10458s = i9;
        this.f10459t = f10451A.m11696d(m11676x());
    }

    /* JADX INFO: renamed from: B */
    private final int m11652B(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.f10459t;
    }

    /* JADX INFO: renamed from: D */
    private final boolean m11653D(Collection collection) {
        boolean z8 = false;
        if (collection.isEmpty()) {
            return false;
        }
        m11673r(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (m11654E((Map.Entry) it.next())) {
                z8 = true;
            }
        }
        return z8;
    }

    /* JADX INFO: renamed from: E */
    private final boolean m11654E(Map.Entry entry) {
        int iM11683i = m11683i(entry.getKey());
        Object[] objArrM11669j = m11669j();
        if (iM11683i >= 0) {
            objArrM11669j[iM11683i] = entry.getValue();
            return true;
        }
        int i8 = (-iM11683i) - 1;
        if (AbstractC6232n.m30999a(entry.getValue(), objArrM11669j[i8])) {
            return false;
        }
        objArrM11669j[i8] = entry.getValue();
        return true;
    }

    /* JADX INFO: renamed from: F */
    private final boolean m11655F(int i8) {
        int iM11652B = m11652B(this.f10453n[i8]);
        int i9 = this.f10457r;
        while (true) {
            int[] iArr = this.f10456q;
            if (iArr[iM11652B] == 0) {
                iArr[iM11652B] = i8 + 1;
                this.f10455p[i8] = iM11652B;
                return true;
            }
            i9--;
            if (i9 < 0) {
                return false;
            }
            iM11652B = iM11652B == 0 ? m11676x() - 1 : iM11652B - 1;
        }
    }

    /* JADX INFO: renamed from: G */
    private final void m11656G() {
        this.f10460u++;
    }

    /* JADX INFO: renamed from: H */
    private final void m11657H(int i8) {
        m11656G();
        int i9 = 0;
        if (this.f10458s > size()) {
            m11670m(false);
        }
        this.f10456q = new int[i8];
        this.f10459t = f10451A.m11696d(i8);
        while (i9 < this.f10458s) {
            int i10 = i9 + 1;
            if (!m11655F(i9)) {
                throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
            }
            i9 = i10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public final void m11658J(int i8) {
        AbstractC2470c.m11647f(this.f10453n, i8);
        Object[] objArr = this.f10454o;
        if (objArr != null) {
            AbstractC2470c.m11647f(objArr, i8);
        }
        m11659K(this.f10455p[i8]);
        this.f10455p[i8] = -1;
        this.f10461v = size() - 1;
        m11656G();
    }

    /* JADX INFO: renamed from: K */
    private final void m11659K(int i8) {
        int iD = AbstractC6584d.m32090d(this.f10457r * 2, m11676x() / 2);
        int i9 = 0;
        int i10 = i8;
        do {
            i8 = i8 == 0 ? m11676x() - 1 : i8 - 1;
            i9++;
            if (i9 > this.f10457r) {
                this.f10456q[i10] = 0;
                return;
            }
            int[] iArr = this.f10456q;
            int i11 = iArr[i8];
            if (i11 == 0) {
                iArr[i10] = 0;
                return;
            }
            if (i11 < 0) {
                iArr[i10] = -1;
            } else {
                int i12 = i11 - 1;
                if (((m11652B(this.f10453n[i12]) - i8) & (m11676x() - 1)) >= i9) {
                    this.f10456q[i10] = i11;
                    this.f10455p[i12] = i10;
                }
                iD--;
            }
            i10 = i8;
            i9 = 0;
            iD--;
        } while (iD >= 0);
        this.f10456q[i10] = -1;
    }

    /* JADX INFO: renamed from: N */
    private final boolean m11660N(int i8) {
        int iM11689v = m11689v();
        int i9 = this.f10458s;
        int i10 = iM11689v - i9;
        int size = i9 - size();
        return i10 < i8 && i10 + size >= i8 && size >= m11689v() / 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final Object[] m11669j() {
        Object[] objArr = this.f10454o;
        if (objArr != null) {
            return objArr;
        }
        Object[] objArrM11645d = AbstractC2470c.m11645d(m11689v());
        this.f10454o = objArrM11645d;
        return objArrM11645d;
    }

    /* JADX INFO: renamed from: m */
    private final void m11670m(boolean z8) {
        int i8;
        Object[] objArr = this.f10454o;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            i8 = this.f10458s;
            if (i9 >= i8) {
                break;
            }
            int[] iArr = this.f10455p;
            int i11 = iArr[i9];
            if (i11 >= 0) {
                Object[] objArr2 = this.f10453n;
                objArr2[i10] = objArr2[i9];
                if (objArr != null) {
                    objArr[i10] = objArr[i9];
                }
                if (z8) {
                    iArr[i10] = i11;
                    this.f10456q[i11] = i10 + 1;
                }
                i10++;
            }
            i9++;
        }
        AbstractC2470c.m11648g(this.f10453n, i10, i8);
        if (objArr != null) {
            AbstractC2470c.m11648g(objArr, i10, this.f10458s);
        }
        this.f10458s = i10;
    }

    /* JADX INFO: renamed from: p */
    private final boolean m11671p(Map map) {
        return size() == map.size() && m11686n(map.entrySet());
    }

    /* JADX INFO: renamed from: q */
    private final void m11672q(int i8) {
        if (i8 < 0) {
            throw new OutOfMemoryError();
        }
        if (i8 > m11689v()) {
            int iM10955e = AbstractC2358d.f9757n.m10955e(m11689v(), i8);
            this.f10453n = AbstractC2470c.m11646e(this.f10453n, iM10955e);
            Object[] objArr = this.f10454o;
            this.f10454o = objArr != null ? AbstractC2470c.m11646e(objArr, iM10955e) : null;
            int[] iArrCopyOf = Arrays.copyOf(this.f10455p, iM10955e);
            AbstractC6232n.m31002d(iArrCopyOf, "copyOf(...)");
            this.f10455p = iArrCopyOf;
            int iM11695c = f10451A.m11695c(iM10955e);
            if (iM11695c > m11676x()) {
                m11657H(iM11695c);
            }
        }
    }

    /* JADX INFO: renamed from: r */
    private final void m11673r(int i8) {
        if (m11660N(i8)) {
            m11670m(true);
        } else {
            m11672q(this.f10458s + i8);
        }
    }

    /* JADX INFO: renamed from: t */
    private final int m11674t(Object obj) {
        int iM11652B = m11652B(obj);
        int i8 = this.f10457r;
        while (true) {
            int i9 = this.f10456q[iM11652B];
            if (i9 == 0) {
                return -1;
            }
            if (i9 > 0) {
                int i10 = i9 - 1;
                if (AbstractC6232n.m30999a(this.f10453n[i10], obj)) {
                    return i10;
                }
            }
            i8--;
            if (i8 < 0) {
                return -1;
            }
            iM11652B = iM11652B == 0 ? m11676x() - 1 : iM11652B - 1;
        }
    }

    /* JADX INFO: renamed from: u */
    private final int m11675u(Object obj) {
        int i8 = this.f10458s;
        while (true) {
            i8--;
            if (i8 < 0) {
                return -1;
            }
            if (this.f10455p[i8] >= 0) {
                Object[] objArr = this.f10454o;
                AbstractC6232n.m31000b(objArr);
                if (AbstractC6232n.m30999a(objArr[i8], obj)) {
                    return i8;
                }
            }
        }
    }

    /* JADX INFO: renamed from: x */
    private final int m11676x() {
        return this.f10456q.length;
    }

    /* JADX INFO: renamed from: A */
    public Collection m11677A() {
        C2474g c2474g = this.f10463x;
        if (c2474g != null) {
            return c2474g;
        }
        C2474g c2474g2 = new C2474g(this);
        this.f10463x = c2474g2;
        return c2474g2;
    }

    /* JADX INFO: renamed from: C */
    public final e m11678C() {
        return new e(this);
    }

    /* JADX INFO: renamed from: I */
    public final boolean m11679I(Map.Entry entry) {
        AbstractC6232n.m31003e(entry, "entry");
        m11685l();
        int iM11674t = m11674t(entry.getKey());
        if (iM11674t < 0) {
            return false;
        }
        Object[] objArr = this.f10454o;
        AbstractC6232n.m31000b(objArr);
        if (!AbstractC6232n.m30999a(objArr[iM11674t], entry.getValue())) {
            return false;
        }
        m11658J(iM11674t);
        return true;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m11680L(Object obj) {
        m11685l();
        int iM11674t = m11674t(obj);
        if (iM11674t < 0) {
            return false;
        }
        m11658J(iM11674t);
        return true;
    }

    /* JADX INFO: renamed from: M */
    public final boolean m11681M(Object obj) {
        m11685l();
        int iM11675u = m11675u(obj);
        if (iM11675u < 0) {
            return false;
        }
        m11658J(iM11675u);
        return true;
    }

    /* JADX INFO: renamed from: O */
    public final f m11682O() {
        return new f(this);
    }

    @Override // java.util.Map
    public void clear() {
        m11685l();
        int i8 = this.f10458s - 1;
        if (i8 >= 0) {
            int i9 = 0;
            while (true) {
                int[] iArr = this.f10455p;
                int i10 = iArr[i9];
                if (i10 >= 0) {
                    this.f10456q[i10] = 0;
                    iArr[i9] = -1;
                }
                if (i9 == i8) {
                    break;
                } else {
                    i9++;
                }
            }
        }
        AbstractC2470c.m11648g(this.f10453n, 0, this.f10458s);
        Object[] objArr = this.f10454o;
        if (objArr != null) {
            AbstractC2470c.m11648g(objArr, 0, this.f10458s);
        }
        this.f10461v = 0;
        this.f10458s = 0;
        m11656G();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return m11674t(obj) >= 0;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return m11675u(obj) >= 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        return m11690w();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof Map) && m11671p((Map) obj);
        }
        return true;
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        int iM11674t = m11674t(obj);
        if (iM11674t < 0) {
            return null;
        }
        Object[] objArr = this.f10454o;
        AbstractC6232n.m31000b(objArr);
        return objArr[iM11674t];
    }

    @Override // java.util.Map
    public int hashCode() {
        b bVarM11688s = m11688s();
        int iM11700l = 0;
        while (bVarM11688s.hasNext()) {
            iM11700l += bVarM11688s.m11700l();
        }
        return iM11700l;
    }

    /* JADX INFO: renamed from: i */
    public final int m11683i(Object obj) {
        m11685l();
        while (true) {
            int iM11652B = m11652B(obj);
            int iD = AbstractC6584d.m32090d(this.f10457r * 2, m11676x() / 2);
            int i8 = 0;
            while (true) {
                int i9 = this.f10456q[iM11652B];
                if (i9 <= 0) {
                    if (this.f10458s >= m11689v()) {
                        m11673r(1);
                        break;
                    }
                    int i10 = this.f10458s;
                    int i11 = i10 + 1;
                    this.f10458s = i11;
                    this.f10453n[i10] = obj;
                    this.f10455p[i10] = iM11652B;
                    this.f10456q[iM11652B] = i11;
                    this.f10461v = size() + 1;
                    m11656G();
                    if (i8 > this.f10457r) {
                        this.f10457r = i8;
                    }
                    return i10;
                }
                if (AbstractC6232n.m30999a(this.f10453n[i9 - 1], obj)) {
                    return -i9;
                }
                i8++;
                if (i8 > iD) {
                    m11657H(m11676x() * 2);
                    break;
                }
                iM11652B = iM11652B == 0 ? m11676x() - 1 : iM11652B - 1;
            }
        }
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    /* JADX INFO: renamed from: k */
    public final Map m11684k() {
        m11685l();
        this.f10465z = true;
        if (size() > 0) {
            return this;
        }
        C2471d c2471d = f10452B;
        AbstractC6232n.m31001c(c2471d, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return c2471d;
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        return m11691y();
    }

    /* JADX INFO: renamed from: l */
    public final void m11685l() {
        if (this.f10465z) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: n */
    public final boolean m11686n(Collection collection) {
        AbstractC6232n.m31003e(collection, "m");
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    if (!m11687o((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m11687o(Map.Entry entry) {
        AbstractC6232n.m31003e(entry, "entry");
        int iM11674t = m11674t(entry.getKey());
        if (iM11674t < 0) {
            return false;
        }
        Object[] objArr = this.f10454o;
        AbstractC6232n.m31000b(objArr);
        return AbstractC6232n.m30999a(objArr[iM11674t], entry.getValue());
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        m11685l();
        int iM11683i = m11683i(obj);
        Object[] objArrM11669j = m11669j();
        if (iM11683i >= 0) {
            objArrM11669j[iM11683i] = obj2;
            return null;
        }
        int i8 = (-iM11683i) - 1;
        Object obj3 = objArrM11669j[i8];
        objArrM11669j[i8] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        AbstractC6232n.m31003e(map, "from");
        m11685l();
        m11653D(map.entrySet());
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        m11685l();
        int iM11674t = m11674t(obj);
        if (iM11674t < 0) {
            return null;
        }
        Object[] objArr = this.f10454o;
        AbstractC6232n.m31000b(objArr);
        Object obj2 = objArr[iM11674t];
        m11658J(iM11674t);
        return obj2;
    }

    /* JADX INFO: renamed from: s */
    public final b m11688s() {
        return new b(this);
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return m11692z();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((size() * 3) + 2);
        sb.append("{");
        b bVarM11688s = m11688s();
        int i8 = 0;
        while (bVarM11688s.hasNext()) {
            if (i8 > 0) {
                sb.append(", ");
            }
            bVarM11688s.m11699k(sb);
            i8++;
        }
        sb.append("}");
        String string = sb.toString();
        AbstractC6232n.m31002d(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: v */
    public final int m11689v() {
        return this.f10453n.length;
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return m11677A();
    }

    /* JADX INFO: renamed from: w */
    public Set m11690w() {
        C2472e c2472e = this.f10464y;
        if (c2472e != null) {
            return c2472e;
        }
        C2472e c2472e2 = new C2472e(this);
        this.f10464y = c2472e2;
        return c2472e2;
    }

    /* JADX INFO: renamed from: y */
    public Set m11691y() {
        C2473f c2473f = this.f10462w;
        if (c2473f != null) {
            return c2473f;
        }
        C2473f c2473f2 = new C2473f(this);
        this.f10462w = c2473f2;
        return c2473f2;
    }

    /* JADX INFO: renamed from: z */
    public int m11692z() {
        return this.f10461v;
    }

    public C2471d() {
        this(8);
    }

    public C2471d(int i8) {
        this(AbstractC2470c.m11645d(i8), null, new int[i8], new int[f10451A.m11695c(i8)], 2, 0);
    }
}
