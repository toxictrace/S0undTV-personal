package p095K4;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: K4.C */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1397C extends AbstractC1449u implements Set {

    /* JADX INFO: renamed from: o */
    private transient AbstractC1451w f5821o;

    /* JADX INFO: renamed from: K4.C$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a extends AbstractC1449u.a {

        /* JADX INFO: renamed from: d */
        Object[] f5822d;

        /* JADX INFO: renamed from: e */
        private int f5823e;

        public a() {
            super(4);
        }

        /* JADX INFO: renamed from: j */
        private void m6378j(Object obj) {
            Objects.requireNonNull(this.f5822d);
            int length = this.f5822d.length - 1;
            int iHashCode = obj.hashCode();
            int iM6706b = AbstractC1447s.m6706b(iHashCode);
            while (true) {
                int i8 = iM6706b & length;
                Object[] objArr = this.f5822d;
                Object obj2 = objArr[i8];
                if (obj2 == null) {
                    objArr[i8] = obj;
                    this.f5823e += iHashCode;
                    super.m6711d(obj);
                    return;
                } else if (obj2.equals(obj)) {
                    return;
                } else {
                    iM6706b = i8 + 1;
                }
            }
        }

        @Override // p095K4.AbstractC1449u.b
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public a mo6354a(Object obj) {
            AbstractC1315o.m5662p(obj);
            if (this.f5822d != null && AbstractC1397C.m6372v(this.f6008b) <= this.f5822d.length) {
                m6378j(obj);
                return this;
            }
            this.f5822d = null;
            super.m6711d(obj);
            return this;
        }

        /* JADX INFO: renamed from: i */
        public a m6380i(Iterable iterable) {
            AbstractC1315o.m5662p(iterable);
            if (this.f5822d == null) {
                super.mo6710b(iterable);
                return this;
            }
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                mo6354a(it.next());
            }
            return this;
        }

        /* JADX INFO: renamed from: k */
        public AbstractC1397C m6381k() {
            AbstractC1397C abstractC1397CM6373w;
            int i8 = this.f6008b;
            if (i8 == 0) {
                return AbstractC1397C.m6361B();
            }
            if (i8 == 1) {
                Object obj = this.f6007a[0];
                Objects.requireNonNull(obj);
                return AbstractC1397C.m6362C(obj);
            }
            if (this.f5822d == null || AbstractC1397C.m6372v(i8) != this.f5822d.length) {
                abstractC1397CM6373w = AbstractC1397C.m6373w(this.f6008b, this.f6007a);
                this.f6008b = abstractC1397CM6373w.size();
            } else {
                Object[] objArrCopyOf = AbstractC1397C.m6368I(this.f6008b, this.f6007a.length) ? Arrays.copyOf(this.f6007a, this.f6008b) : this.f6007a;
                int i9 = this.f5823e;
                Object[] objArr = this.f5822d;
                abstractC1397CM6373w = new C1421a0(objArrCopyOf, i9, objArr, objArr.length - 1, this.f6008b);
            }
            this.f6009c = true;
            this.f5822d = null;
            return abstractC1397CM6373w;
        }
    }

    AbstractC1397C() {
    }

    /* JADX INFO: renamed from: B */
    public static AbstractC1397C m6361B() {
        return C1421a0.f5903v;
    }

    /* JADX INFO: renamed from: C */
    public static AbstractC1397C m6362C(Object obj) {
        return new C1429e0(obj);
    }

    /* JADX INFO: renamed from: D */
    public static AbstractC1397C m6363D(Object obj, Object obj2) {
        return m6373w(2, obj, obj2);
    }

    /* JADX INFO: renamed from: E */
    public static AbstractC1397C m6364E(Object obj, Object obj2, Object obj3) {
        return m6373w(3, obj, obj2, obj3);
    }

    /* JADX INFO: renamed from: F */
    public static AbstractC1397C m6365F(Object obj, Object obj2, Object obj3, Object obj4) {
        return m6373w(4, obj, obj2, obj3, obj4);
    }

    /* JADX INFO: renamed from: G */
    public static AbstractC1397C m6366G(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return m6373w(5, obj, obj2, obj3, obj4, obj5);
    }

    /* JADX INFO: renamed from: H */
    public static AbstractC1397C m6367H(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        AbstractC1315o.m5651e(objArr.length <= 2147483641, "the total number of elements must fit in an int");
        int length = objArr.length + 6;
        Object[] objArr2 = new Object[length];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        System.arraycopy(objArr, 0, objArr2, 6, objArr.length);
        return m6373w(length, objArr2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static boolean m6368I(int i8, int i9) {
        return i8 < (i9 >> 1) + (i9 >> 2);
    }

    /* JADX INFO: renamed from: u */
    public static a m6371u() {
        return new a();
    }

    /* JADX INFO: renamed from: v */
    static int m6372v(int i8) {
        int iMax = Math.max(i8, 2);
        if (iMax >= 751619276) {
            AbstractC1315o.m5651e(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static AbstractC1397C m6373w(int i8, Object... objArr) {
        if (i8 == 0) {
            return m6361B();
        }
        if (i8 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return m6362C(obj);
        }
        int iM6372v = m6372v(i8);
        Object[] objArr2 = new Object[iM6372v];
        int i9 = iM6372v - 1;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < i8; i12++) {
            Object objM6497a = AbstractC1413T.m6497a(objArr[i12], i12);
            int iHashCode = objM6497a.hashCode();
            int iM6706b = AbstractC1447s.m6706b(iHashCode);
            while (true) {
                int i13 = iM6706b & i9;
                Object obj2 = objArr2[i13];
                if (obj2 == null) {
                    objArr[i11] = objM6497a;
                    objArr2[i13] = objM6497a;
                    i10 += iHashCode;
                    i11++;
                    break;
                }
                if (obj2.equals(objM6497a)) {
                    break;
                }
                iM6706b++;
            }
        }
        Arrays.fill(objArr, i11, i8, (Object) null);
        if (i11 == 1) {
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            return new C1429e0(obj3);
        }
        if (m6372v(i11) < iM6372v / 2) {
            return m6373w(i11, objArr);
        }
        if (m6368I(i11, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i11);
        }
        return new C1421a0(objArr, i10, objArr2, i9, i11);
    }

    /* JADX INFO: renamed from: x */
    public static AbstractC1397C m6374x(Collection collection) {
        if ((collection instanceof AbstractC1397C) && !(collection instanceof SortedSet)) {
            AbstractC1397C abstractC1397C = (AbstractC1397C) collection;
            if (!abstractC1397C.mo6360m()) {
                return abstractC1397C;
            }
        }
        Object[] array = collection.toArray();
        return m6373w(array.length, array);
    }

    /* JADX INFO: renamed from: y */
    public static AbstractC1397C m6375y(Object[] objArr) {
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? m6373w(objArr.length, (Object[]) objArr.clone()) : m6362C(objArr[0]);
        }
        return m6361B();
    }

    /* JADX INFO: renamed from: A */
    boolean mo6376A() {
        return false;
    }

    @Override // p095K4.AbstractC1449u
    /* JADX INFO: renamed from: b */
    public AbstractC1451w mo6347b() {
        AbstractC1451w abstractC1451w = this.f5821o;
        if (abstractC1451w != null) {
            return abstractC1451w;
        }
        AbstractC1451w abstractC1451wMo6377z = mo6377z();
        this.f5821o = abstractC1451wMo6377z;
        return abstractC1451wMo6377z;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC1397C) && mo6376A() && ((AbstractC1397C) obj).mo6376A() && hashCode() != obj.hashCode()) {
            return false;
        }
        return AbstractC1427d0.m6601a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return AbstractC1427d0.m6604d(this);
    }

    @Override // p095K4.AbstractC1449u
    /* JADX INFO: renamed from: n */
    public abstract AbstractC1435h0 iterator();

    /* JADX INFO: renamed from: z */
    AbstractC1451w mo6377z() {
        return AbstractC1451w.m6724o(toArray());
    }
}
