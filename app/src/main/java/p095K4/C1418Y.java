package p095K4;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: K4.Y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1418Y extends AbstractC1453y {

    /* JADX INFO: renamed from: u */
    static final AbstractC1453y f5881u = new C1418Y(null, new Object[0], 0);

    /* JADX INFO: renamed from: r */
    private final transient Object f5882r;

    /* JADX INFO: renamed from: s */
    final transient Object[] f5883s;

    /* JADX INFO: renamed from: t */
    private final transient int f5884t;

    /* JADX INFO: renamed from: K4.Y$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a extends AbstractC1397C {

        /* JADX INFO: renamed from: p */
        private final transient AbstractC1453y f5885p;

        /* JADX INFO: renamed from: q */
        private final transient Object[] f5886q;

        /* JADX INFO: renamed from: r */
        private final transient int f5887r;

        /* JADX INFO: renamed from: s */
        private final transient int f5888s;

        /* JADX INFO: renamed from: K4.Y$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class C8038a extends AbstractC1451w {
            C8038a() {
            }

            @Override // java.util.List
            /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
            public Map.Entry get(int i8) {
                AbstractC1315o.m5660n(i8, a.this.f5888s);
                int i9 = i8 * 2;
                Object obj = a.this.f5886q[a.this.f5887r + i9];
                Objects.requireNonNull(obj);
                Object obj2 = a.this.f5886q[i9 + (a.this.f5887r ^ 1)];
                Objects.requireNonNull(obj2);
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }

            @Override // p095K4.AbstractC1449u
            /* JADX INFO: renamed from: m */
            public boolean mo6360m() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return a.this.f5888s;
            }
        }

        a(AbstractC1453y abstractC1453y, Object[] objArr, int i8, int i9) {
            this.f5885p = abstractC1453y;
            this.f5886q = objArr;
            this.f5887r = i8;
            this.f5888s = i9;
        }

        @Override // p095K4.AbstractC1449u, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value != null && value.equals(this.f5885p.get(key))) {
                    return true;
                }
            }
            return false;
        }

        @Override // p095K4.AbstractC1449u
        /* JADX INFO: renamed from: d */
        int mo6348d(Object[] objArr, int i8) {
            return mo6347b().mo6348d(objArr, i8);
        }

        @Override // p095K4.AbstractC1449u
        /* JADX INFO: renamed from: m */
        boolean mo6360m() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: n */
        public AbstractC1435h0 iterator() {
            return mo6347b().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f5888s;
        }

        @Override // p095K4.AbstractC1397C
        /* JADX INFO: renamed from: z */
        AbstractC1451w mo6377z() {
            return new C8038a();
        }
    }

    /* JADX INFO: renamed from: K4.Y$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC1397C {

        /* JADX INFO: renamed from: p */
        private final transient AbstractC1453y f5890p;

        /* JADX INFO: renamed from: q */
        private final transient AbstractC1451w f5891q;

        b(AbstractC1453y abstractC1453y, AbstractC1451w abstractC1451w) {
            this.f5890p = abstractC1453y;
            this.f5891q = abstractC1451w;
        }

        @Override // p095K4.AbstractC1397C, p095K4.AbstractC1449u
        /* JADX INFO: renamed from: b */
        public AbstractC1451w mo6347b() {
            return this.f5891q;
        }

        @Override // p095K4.AbstractC1449u, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return this.f5890p.get(obj) != null;
        }

        @Override // p095K4.AbstractC1449u
        /* JADX INFO: renamed from: d */
        int mo6348d(Object[] objArr, int i8) {
            return mo6347b().mo6348d(objArr, i8);
        }

        @Override // p095K4.AbstractC1449u
        /* JADX INFO: renamed from: m */
        boolean mo6360m() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: n */
        public AbstractC1435h0 iterator() {
            return mo6347b().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f5890p.size();
        }
    }

    /* JADX INFO: renamed from: K4.Y$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c extends AbstractC1451w {

        /* JADX INFO: renamed from: p */
        private final transient Object[] f5892p;

        /* JADX INFO: renamed from: q */
        private final transient int f5893q;

        /* JADX INFO: renamed from: r */
        private final transient int f5894r;

        c(Object[] objArr, int i8, int i9) {
            this.f5892p = objArr;
            this.f5893q = i8;
            this.f5894r = i9;
        }

        @Override // java.util.List
        public Object get(int i8) {
            AbstractC1315o.m5660n(i8, this.f5894r);
            Object obj = this.f5892p[(i8 * 2) + this.f5893q];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // p095K4.AbstractC1449u
        /* JADX INFO: renamed from: m */
        boolean mo6360m() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f5894r;
        }
    }

    private C1418Y(Object obj, Object[] objArr, int i8) {
        this.f5882r = obj;
        this.f5883s = objArr;
        this.f5884t = i8;
    }

    /* JADX INFO: renamed from: p */
    static C1418Y m6538p(int i8, Object[] objArr) {
        return m6539q(i8, objArr, null);
    }

    /* JADX INFO: renamed from: q */
    static C1418Y m6539q(int i8, Object[] objArr, AbstractC1453y.a aVar) {
        if (i8 == 0) {
            return (C1418Y) f5881u;
        }
        if (i8 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[1];
            Objects.requireNonNull(obj2);
            AbstractC1436i.m6616a(obj, obj2);
            return new C1418Y(null, objArr, 1);
        }
        AbstractC1315o.m5664r(i8, objArr.length >> 1);
        Object objM6540r = m6540r(objArr, i8, AbstractC1397C.m6372v(i8), 0);
        if (objM6540r instanceof Object[]) {
            Object[] objArr2 = (Object[]) objM6540r;
            AbstractC1453y.a.C8040a c8040a = (AbstractC1453y.a.C8040a) objArr2[2];
            if (aVar == null) {
                throw c8040a.m6769a();
            }
            aVar.f6025e = c8040a;
            Object obj3 = objArr2[0];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArr = Arrays.copyOf(objArr, iIntValue * 2);
            objM6540r = obj3;
            i8 = iIntValue;
        }
        return new C1418Y(objM6540r, objArr, i8);
    }

    /* JADX INFO: renamed from: r */
    private static Object m6540r(Object[] objArr, int i8, int i9, int i10) {
        int i11;
        AbstractC1453y.a.C8040a c8040a = null;
        int i12 = 1;
        if (i8 == 1) {
            Object obj = objArr[i10];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[i10 ^ 1];
            Objects.requireNonNull(obj2);
            AbstractC1436i.m6616a(obj, obj2);
            return null;
        }
        int i13 = i9 - 1;
        if (i9 <= 128) {
            byte[] bArr = new byte[i9];
            Arrays.fill(bArr, (byte) -1);
            int i14 = 0;
            for (int i15 = 0; i15 < i8; i15++) {
                int i16 = (i15 * 2) + i10;
                int i17 = (i14 * 2) + i10;
                Object obj3 = objArr[i16];
                Objects.requireNonNull(obj3);
                Object obj4 = objArr[i16 ^ 1];
                Objects.requireNonNull(obj4);
                AbstractC1436i.m6616a(obj3, obj4);
                int iM6706b = AbstractC1447s.m6706b(obj3.hashCode());
                while (true) {
                    int i18 = iM6706b & i13;
                    int i19 = bArr[i18] & 255;
                    if (i19 == 255) {
                        bArr[i18] = (byte) i17;
                        if (i14 < i15) {
                            objArr[i17] = obj3;
                            objArr[i17 ^ 1] = obj4;
                        }
                        i14++;
                        break;
                    }
                    if (obj3.equals(objArr[i19])) {
                        int i20 = i19 ^ 1;
                        Object obj5 = objArr[i20];
                        Objects.requireNonNull(obj5);
                        c8040a = new AbstractC1453y.a.C8040a(obj3, obj4, obj5);
                        objArr[i20] = obj4;
                        break;
                    }
                    iM6706b = i18 + 1;
                }
            }
            return i14 == i8 ? bArr : new Object[]{bArr, Integer.valueOf(i14), c8040a};
        }
        if (i9 <= 32768) {
            short[] sArr = new short[i9];
            Arrays.fill(sArr, (short) -1);
            int i21 = 0;
            for (int i22 = 0; i22 < i8; i22++) {
                int i23 = (i22 * 2) + i10;
                int i24 = (i21 * 2) + i10;
                Object obj6 = objArr[i23];
                Objects.requireNonNull(obj6);
                Object obj7 = objArr[i23 ^ 1];
                Objects.requireNonNull(obj7);
                AbstractC1436i.m6616a(obj6, obj7);
                int iM6706b2 = AbstractC1447s.m6706b(obj6.hashCode());
                while (true) {
                    int i25 = iM6706b2 & i13;
                    int i26 = sArr[i25] & 65535;
                    if (i26 == 65535) {
                        sArr[i25] = (short) i24;
                        if (i21 < i22) {
                            objArr[i24] = obj6;
                            objArr[i24 ^ 1] = obj7;
                        }
                        i21++;
                        break;
                    }
                    if (obj6.equals(objArr[i26])) {
                        int i27 = i26 ^ 1;
                        Object obj8 = objArr[i27];
                        Objects.requireNonNull(obj8);
                        c8040a = new AbstractC1453y.a.C8040a(obj6, obj7, obj8);
                        objArr[i27] = obj7;
                        break;
                    }
                    iM6706b2 = i25 + 1;
                }
            }
            return i21 == i8 ? sArr : new Object[]{sArr, Integer.valueOf(i21), c8040a};
        }
        int[] iArr = new int[i9];
        Arrays.fill(iArr, -1);
        int i28 = 0;
        int i29 = 0;
        while (i28 < i8) {
            int i30 = (i28 * 2) + i10;
            int i31 = (i29 * 2) + i10;
            Object obj9 = objArr[i30];
            Objects.requireNonNull(obj9);
            Object obj10 = objArr[i30 ^ i12];
            Objects.requireNonNull(obj10);
            AbstractC1436i.m6616a(obj9, obj10);
            int iM6706b3 = AbstractC1447s.m6706b(obj9.hashCode());
            while (true) {
                int i32 = iM6706b3 & i13;
                int i33 = iArr[i32];
                if (i33 == -1) {
                    iArr[i32] = i31;
                    if (i29 < i28) {
                        objArr[i31] = obj9;
                        objArr[i31 ^ 1] = obj10;
                    }
                    i29++;
                    i11 = i12;
                    break;
                }
                i11 = i12;
                if (obj9.equals(objArr[i33])) {
                    int i34 = i33 ^ 1;
                    Object obj11 = objArr[i34];
                    Objects.requireNonNull(obj11);
                    c8040a = new AbstractC1453y.a.C8040a(obj9, obj10, obj11);
                    objArr[i34] = obj10;
                    break;
                }
                iM6706b3 = i32 + 1;
                i12 = i11;
            }
            i28++;
            i12 = i11;
        }
        int i35 = i12;
        if (i29 == i8) {
            return iArr;
        }
        Object[] objArr2 = new Object[3];
        objArr2[0] = iArr;
        objArr2[i35] = Integer.valueOf(i29);
        objArr2[2] = c8040a;
        return objArr2;
    }

    /* JADX INFO: renamed from: s */
    static Object m6541s(Object obj, Object[] objArr, int i8, int i9, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i8 == 1) {
            Object obj3 = objArr[i9];
            Objects.requireNonNull(obj3);
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i9 ^ 1];
            Objects.requireNonNull(obj4);
            return obj4;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int iM6706b = AbstractC1447s.m6706b(obj2.hashCode());
            while (true) {
                int i10 = iM6706b & length;
                int i11 = bArr[i10] & 255;
                if (i11 == 255) {
                    return null;
                }
                if (obj2.equals(objArr[i11])) {
                    return objArr[i11 ^ 1];
                }
                iM6706b = i10 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int iM6706b2 = AbstractC1447s.m6706b(obj2.hashCode());
            while (true) {
                int i12 = iM6706b2 & length2;
                int i13 = sArr[i12] & 65535;
                if (i13 == 65535) {
                    return null;
                }
                if (obj2.equals(objArr[i13])) {
                    return objArr[i13 ^ 1];
                }
                iM6706b2 = i12 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int iM6706b3 = AbstractC1447s.m6706b(obj2.hashCode());
            while (true) {
                int i14 = iM6706b3 & length3;
                int i15 = iArr[i14];
                if (i15 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i15])) {
                    return objArr[i15 ^ 1];
                }
                iM6706b3 = i14 + 1;
            }
        }
    }

    @Override // p095K4.AbstractC1453y
    /* JADX INFO: renamed from: d */
    AbstractC1397C mo6542d() {
        return new a(this, this.f5883s, 0, this.f5884t);
    }

    @Override // p095K4.AbstractC1453y
    /* JADX INFO: renamed from: e */
    AbstractC1397C mo6543e() {
        return new b(this, new c(this.f5883s, 0, this.f5884t));
    }

    @Override // p095K4.AbstractC1453y
    /* JADX INFO: renamed from: f */
    AbstractC1449u mo6544f() {
        return new c(this.f5883s, 1, this.f5884t);
    }

    @Override // p095K4.AbstractC1453y, java.util.Map
    public Object get(Object obj) {
        Object objM6541s = m6541s(this.f5882r, this.f5883s, this.f5884t, 0, obj);
        if (objM6541s == null) {
            return null;
        }
        return objM6541s;
    }

    @Override // p095K4.AbstractC1453y
    /* JADX INFO: renamed from: h */
    boolean mo6545h() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.f5884t;
    }
}
