package p131O4;

import java.io.Serializable;
import java.util.Arrays;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: O4.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1796f implements Serializable {

    /* JADX INFO: renamed from: q */
    private static final C1796f f7914q = new C1796f(new int[0]);

    /* JADX INFO: renamed from: n */
    private final int[] f7915n;

    /* JADX INFO: renamed from: o */
    private final transient int f7916o;

    /* JADX INFO: renamed from: p */
    private final int f7917p;

    /* JADX INFO: renamed from: O4.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private int[] f7918a;

        /* JADX INFO: renamed from: b */
        private int f7919b = 0;

        b(int i8) {
            this.f7918a = new int[i8];
        }

        /* JADX INFO: renamed from: c */
        private void m8545c(int i8) {
            int i9 = this.f7919b + i8;
            int[] iArr = this.f7918a;
            if (i9 > iArr.length) {
                this.f7918a = Arrays.copyOf(iArr, m8546d(iArr.length, i9));
            }
        }

        /* JADX INFO: renamed from: d */
        private static int m8546d(int i8, int i9) {
            if (i9 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int iHighestOneBit = i8 + (i8 >> 1) + 1;
            if (iHighestOneBit < i9) {
                iHighestOneBit = Integer.highestOneBit(i9 - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                return Integer.MAX_VALUE;
            }
            return iHighestOneBit;
        }

        /* JADX INFO: renamed from: a */
        public b m8547a(int i8) {
            m8545c(1);
            int[] iArr = this.f7918a;
            int i9 = this.f7919b;
            iArr[i9] = i8;
            this.f7919b = i9 + 1;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public C1796f m8548b() {
            if (this.f7919b == 0) {
                return C1796f.f7914q;
            }
            return new C1796f(this.f7918a, 0, this.f7919b);
        }
    }

    /* JADX INFO: renamed from: b */
    public static b m8535b(int i8) {
        AbstractC1315o.m5653g(i8 >= 0, "Invalid initialCapacity: %s", i8);
        return new b(i8);
    }

    /* JADX INFO: renamed from: c */
    public static C1796f m8536c(int[] iArr) {
        return iArr.length == 0 ? f7914q : new C1796f(Arrays.copyOf(iArr, iArr.length));
    }

    /* JADX INFO: renamed from: g */
    public static C1796f m8537g() {
        return f7914q;
    }

    /* JADX INFO: renamed from: h */
    public static C1796f m8538h(int i8, int i9, int i10) {
        return new C1796f(new int[]{i8, i9, i10});
    }

    /* JADX INFO: renamed from: i */
    public static C1796f m8539i(int i8, int i9, int i10, int i11, int i12) {
        return new C1796f(new int[]{i8, i9, i10, i11, i12});
    }

    /* JADX INFO: renamed from: j */
    public static C1796f m8540j(int i8, int i9, int i10, int i11, int i12, int i13) {
        return new C1796f(new int[]{i8, i9, i10, i11, i12, i13});
    }

    /* JADX INFO: renamed from: k */
    public static C1796f m8541k(int i8, int... iArr) {
        AbstractC1315o.m5651e(iArr.length <= 2147483646, "the total number of elements must fit in an int");
        int[] iArr2 = new int[iArr.length + 1];
        iArr2[0] = i8;
        System.arraycopy(iArr, 0, iArr2, 1, iArr.length);
        return new C1796f(iArr2);
    }

    /* JADX INFO: renamed from: d */
    public int m8542d(int i8) {
        AbstractC1315o.m5660n(i8, m8544f());
        return this.f7915n[this.f7916o + i8];
    }

    /* JADX INFO: renamed from: e */
    public boolean m8543e() {
        return this.f7917p == this.f7916o;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1796f)) {
            return false;
        }
        C1796f c1796f = (C1796f) obj;
        if (m8544f() != c1796f.m8544f()) {
            return false;
        }
        for (int i8 = 0; i8 < m8544f(); i8++) {
            if (m8542d(i8) != c1796f.m8542d(i8)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public int m8544f() {
        return this.f7917p - this.f7916o;
    }

    public int hashCode() {
        int iM8567j = 1;
        for (int i8 = this.f7916o; i8 < this.f7917p; i8++) {
            iM8567j = (iM8567j * 31) + AbstractC1798h.m8567j(this.f7915n[i8]);
        }
        return iM8567j;
    }

    public String toString() {
        if (m8543e()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(m8544f() * 5);
        sb.append('[');
        sb.append(this.f7915n[this.f7916o]);
        int i8 = this.f7916o;
        while (true) {
            i8++;
            if (i8 >= this.f7917p) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            sb.append(this.f7915n[i8]);
        }
    }

    private C1796f(int[] iArr) {
        this(iArr, 0, iArr.length);
    }

    private C1796f(int[] iArr, int i8, int i9) {
        this.f7915n = iArr;
        this.f7916o = i8;
        this.f7917p = i9;
    }
}
