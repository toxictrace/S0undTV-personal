package p095K4;

import java.util.Arrays;
import p086J4.AbstractC1311k;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: K4.U */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C1414U {

    /* JADX INFO: renamed from: a */
    transient Object[] f5867a;

    /* JADX INFO: renamed from: b */
    transient int[] f5868b;

    /* JADX INFO: renamed from: c */
    transient int f5869c;

    /* JADX INFO: renamed from: d */
    transient int f5870d;

    /* JADX INFO: renamed from: e */
    private transient int[] f5871e;

    /* JADX INFO: renamed from: f */
    transient long[] f5872f;

    /* JADX INFO: renamed from: g */
    private transient float f5873g;

    /* JADX INFO: renamed from: h */
    private transient int f5874h;

    /* JADX INFO: renamed from: K4.U$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC1410P.a {

        /* JADX INFO: renamed from: a */
        final Object f5875a;

        /* JADX INFO: renamed from: b */
        int f5876b;

        a(int i8) {
            this.f5875a = C1414U.this.f5867a[i8];
            this.f5876b = i8;
        }

        @Override // p095K4.InterfaceC1409O.a
        /* JADX INFO: renamed from: a */
        public Object mo6489a() {
            return this.f5875a;
        }

        /* JADX INFO: renamed from: b */
        void m6524b() {
            int i8 = this.f5876b;
            if (i8 == -1 || i8 >= C1414U.this.m6523v() || !AbstractC1311k.m5637a(this.f5875a, C1414U.this.f5867a[this.f5876b])) {
                this.f5876b = C1414U.this.m6517l(this.f5875a);
            }
        }

        @Override // p095K4.InterfaceC1409O.a
        public int getCount() {
            m6524b();
            int i8 = this.f5876b;
            if (i8 == -1) {
                return 0;
            }
            return C1414U.this.f5868b[i8];
        }
    }

    C1414U() {
        m6518m(3, 1.0f);
    }

    /* JADX INFO: renamed from: a */
    static C1414U m6501a() {
        return new C1414U();
    }

    /* JADX INFO: renamed from: b */
    static C1414U m6502b(int i8) {
        return new C1414U(i8);
    }

    /* JADX INFO: renamed from: g */
    private static int m6503g(long j8) {
        return (int) (j8 >>> 32);
    }

    /* JADX INFO: renamed from: i */
    private static int m6504i(long j8) {
        return (int) j8;
    }

    /* JADX INFO: renamed from: k */
    private int m6505k() {
        return this.f5871e.length - 1;
    }

    /* JADX INFO: renamed from: o */
    private static long[] m6506o(int i8) {
        long[] jArr = new long[i8];
        Arrays.fill(jArr, -1L);
        return jArr;
    }

    /* JADX INFO: renamed from: p */
    private static int[] m6507p(int i8) {
        int[] iArr = new int[i8];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    /* JADX INFO: renamed from: t */
    private void m6508t(int i8) {
        int length = this.f5872f.length;
        if (i8 > length) {
            int iMax = Math.max(1, length >>> 1) + length;
            if (iMax < 0) {
                iMax = Integer.MAX_VALUE;
            }
            if (iMax != length) {
                m6522s(iMax);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    private void m6509u(int i8) {
        if (this.f5871e.length >= 1073741824) {
            this.f5874h = Integer.MAX_VALUE;
            return;
        }
        int i9 = ((int) (i8 * this.f5873g)) + 1;
        int[] iArrM6507p = m6507p(i8);
        long[] jArr = this.f5872f;
        int length = iArrM6507p.length - 1;
        for (int i10 = 0; i10 < this.f5869c; i10++) {
            int iM6503g = m6503g(jArr[i10]);
            int i11 = iM6503g & length;
            int i12 = iArrM6507p[i11];
            iArrM6507p[i11] = i10;
            jArr[i10] = (((long) iM6503g) << 32) | (4294967295L & ((long) i12));
        }
        this.f5874h = i9;
        this.f5871e = iArrM6507p;
    }

    /* JADX INFO: renamed from: w */
    private static long m6510w(long j8, int i8) {
        return (j8 & (-4294967296L)) | (4294967295L & ((long) i8));
    }

    /* JADX INFO: renamed from: c */
    void m6511c(int i8) {
        if (i8 > this.f5872f.length) {
            m6522s(i8);
        }
        if (i8 >= this.f5874h) {
            m6509u(Math.max(2, Integer.highestOneBit(i8 - 1) << 1));
        }
    }

    /* JADX INFO: renamed from: d */
    int m6512d() {
        return this.f5869c == 0 ? -1 : 0;
    }

    /* JADX INFO: renamed from: e */
    public int m6513e(Object obj) {
        int iM6517l = m6517l(obj);
        if (iM6517l == -1) {
            return 0;
        }
        return this.f5868b[iM6517l];
    }

    /* JADX INFO: renamed from: f */
    InterfaceC1409O.a m6514f(int i8) {
        AbstractC1315o.m5660n(i8, this.f5869c);
        return new a(i8);
    }

    /* JADX INFO: renamed from: h */
    Object m6515h(int i8) {
        AbstractC1315o.m5660n(i8, this.f5869c);
        return this.f5867a[i8];
    }

    /* JADX INFO: renamed from: j */
    int m6516j(int i8) {
        AbstractC1315o.m5660n(i8, this.f5869c);
        return this.f5868b[i8];
    }

    /* JADX INFO: renamed from: l */
    int m6517l(Object obj) {
        int iM6707c = AbstractC1447s.m6707c(obj);
        int iM6504i = this.f5871e[m6505k() & iM6707c];
        while (iM6504i != -1) {
            long j8 = this.f5872f[iM6504i];
            if (m6503g(j8) == iM6707c && AbstractC1311k.m5637a(obj, this.f5867a[iM6504i])) {
                return iM6504i;
            }
            iM6504i = m6504i(j8);
        }
        return -1;
    }

    /* JADX INFO: renamed from: m */
    void m6518m(int i8, float f9) {
        AbstractC1315o.m5651e(i8 >= 0, "Initial capacity must be non-negative");
        AbstractC1315o.m5651e(f9 > 0.0f, "Illegal load factor");
        int iM6705a = AbstractC1447s.m6705a(i8, f9);
        this.f5871e = m6507p(iM6705a);
        this.f5873g = f9;
        this.f5867a = new Object[i8];
        this.f5868b = new int[i8];
        this.f5872f = m6506o(i8);
        this.f5874h = Math.max(1, (int) (iM6705a * f9));
    }

    /* JADX INFO: renamed from: n */
    void m6519n(int i8, Object obj, int i9, int i10) {
        this.f5872f[i8] = (((long) i10) << 32) | 4294967295L;
        this.f5867a[i8] = obj;
        this.f5868b[i8] = i9;
    }

    /* JADX INFO: renamed from: q */
    int m6520q(int i8) {
        int i9 = i8 + 1;
        if (i9 < this.f5869c) {
            return i9;
        }
        return -1;
    }

    /* JADX INFO: renamed from: r */
    public int m6521r(Object obj, int i8) {
        AbstractC1436i.m6618c(i8, "count");
        long[] jArr = this.f5872f;
        Object[] objArr = this.f5867a;
        int[] iArr = this.f5868b;
        int iM6707c = AbstractC1447s.m6707c(obj);
        int iM6505k = m6505k() & iM6707c;
        int i9 = this.f5869c;
        int[] iArr2 = this.f5871e;
        int i10 = iArr2[iM6505k];
        if (i10 == -1) {
            iArr2[iM6505k] = i9;
        } else {
            while (true) {
                long j8 = jArr[i10];
                if (m6503g(j8) == iM6707c && AbstractC1311k.m5637a(obj, objArr[i10])) {
                    int i11 = iArr[i10];
                    iArr[i10] = i8;
                    return i11;
                }
                int iM6504i = m6504i(j8);
                if (iM6504i == -1) {
                    jArr[i10] = m6510w(j8, i9);
                    break;
                }
                i10 = iM6504i;
            }
        }
        if (i9 == Integer.MAX_VALUE) {
            throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
        }
        int i12 = i9 + 1;
        m6508t(i12);
        m6519n(i9, obj, i8, iM6707c);
        this.f5869c = i12;
        if (i9 >= this.f5874h) {
            m6509u(this.f5871e.length * 2);
        }
        this.f5870d++;
        return 0;
    }

    /* JADX INFO: renamed from: s */
    void m6522s(int i8) {
        this.f5867a = Arrays.copyOf(this.f5867a, i8);
        this.f5868b = Arrays.copyOf(this.f5868b, i8);
        long[] jArr = this.f5872f;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i8);
        if (i8 > length) {
            Arrays.fill(jArrCopyOf, length, i8, -1L);
        }
        this.f5872f = jArrCopyOf;
    }

    /* JADX INFO: renamed from: v */
    int m6523v() {
        return this.f5869c;
    }

    C1414U(C1414U c1414u) {
        m6518m(c1414u.m6523v(), 1.0f);
        int iM6512d = c1414u.m6512d();
        while (iM6512d != -1) {
            m6521r(c1414u.m6515h(iM6512d), c1414u.m6516j(iM6512d));
            iM6512d = c1414u.m6520q(iM6512d);
        }
    }

    C1414U(int i8) {
        this(i8, 1.0f);
    }

    C1414U(int i8, float f9) {
        m6518m(i8, f9);
    }
}
