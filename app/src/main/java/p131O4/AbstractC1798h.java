package p131O4;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: O4.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1798h extends AbstractC1799i {

    /* JADX INFO: renamed from: O4.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a extends AbstractList implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: n */
        final int[] f7926n;

        /* JADX INFO: renamed from: o */
        final int f7927o;

        /* JADX INFO: renamed from: p */
        final int f7928p;

        a(int[] iArr) {
            this(iArr, 0, iArr.length);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Integer get(int i8) {
            AbstractC1315o.m5660n(i8, size());
            return Integer.valueOf(this.f7926n[this.f7927o + i8]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Integer) && AbstractC1798h.m8569l(this.f7926n, ((Integer) obj).intValue(), this.f7927o, this.f7928p) != -1;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Integer set(int i8, Integer num) {
            AbstractC1315o.m5660n(i8, size());
            int[] iArr = this.f7926n;
            int i9 = this.f7927o;
            int i10 = iArr[i9 + i8];
            iArr[i9 + i8] = ((Integer) AbstractC1315o.m5662p(num)).intValue();
            return Integer.valueOf(i10);
        }

        /* JADX INFO: renamed from: e */
        int[] m8578e() {
            return Arrays.copyOfRange(this.f7926n, this.f7927o, this.f7928p);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return super.equals(obj);
            }
            a aVar = (a) obj;
            int size = size();
            if (aVar.size() != size) {
                return false;
            }
            for (int i8 = 0; i8 < size; i8++) {
                if (this.f7926n[this.f7927o + i8] != aVar.f7926n[aVar.f7927o + i8]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int iM8567j = 1;
            for (int i8 = this.f7927o; i8 < this.f7928p; i8++) {
                iM8567j = (iM8567j * 31) + AbstractC1798h.m8567j(this.f7926n[i8]);
            }
            return iM8567j;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int iM8569l;
            if (!(obj instanceof Integer) || (iM8569l = AbstractC1798h.m8569l(this.f7926n, ((Integer) obj).intValue(), this.f7927o, this.f7928p)) < 0) {
                return -1;
            }
            return iM8569l - this.f7927o;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int iM8570m;
            if (!(obj instanceof Integer) || (iM8570m = AbstractC1798h.m8570m(this.f7926n, ((Integer) obj).intValue(), this.f7927o, this.f7928p)) < 0) {
                return -1;
            }
            return iM8570m - this.f7927o;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f7928p - this.f7927o;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i8, int i9) {
            AbstractC1315o.m5666t(i8, i9, size());
            if (i8 == i9) {
                return Collections.EMPTY_LIST;
            }
            int[] iArr = this.f7926n;
            int i10 = this.f7927o;
            return new a(iArr, i8 + i10, i10 + i9);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 5);
            sb.append('[');
            sb.append(this.f7926n[this.f7927o]);
            int i8 = this.f7927o;
            while (true) {
                i8++;
                if (i8 >= this.f7928p) {
                    sb.append(']');
                    return sb.toString();
                }
                sb.append(", ");
                sb.append(this.f7926n[i8]);
            }
        }

        a(int[] iArr, int i8, int i9) {
            this.f7926n = iArr;
            this.f7927o = i8;
            this.f7928p = i9;
        }
    }

    /* JADX INFO: renamed from: c */
    public static List m8560c(int... iArr) {
        return iArr.length == 0 ? Collections.EMPTY_LIST : new a(iArr);
    }

    /* JADX INFO: renamed from: d */
    private static int m8561d(long j8) {
        int i8 = (int) j8;
        AbstractC1315o.m5655i(j8 == ((long) i8), "the total number of elements (%s) in the arrays must fit in an int", j8);
        return i8;
    }

    /* JADX INFO: renamed from: e */
    public static int m8562e(long j8) {
        int i8 = (int) j8;
        AbstractC1315o.m5655i(((long) i8) == j8, "Out of range: %s", j8);
        return i8;
    }

    /* JADX INFO: renamed from: f */
    public static int[] m8563f(int[]... iArr) {
        long length = 0;
        for (int[] iArr2 : iArr) {
            length += (long) iArr2.length;
        }
        int[] iArr3 = new int[m8561d(length)];
        int length2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, length2, iArr4.length);
            length2 += iArr4.length;
        }
        return iArr3;
    }

    /* JADX INFO: renamed from: g */
    public static int m8564g(int i8, int i9, int i10) {
        AbstractC1315o.m5654h(i9 <= i10, "min (%s) must be less than or equal to max (%s)", i9, i10);
        return Math.min(Math.max(i8, i9), i10);
    }

    /* JADX INFO: renamed from: h */
    public static int m8565h(byte[] bArr) {
        AbstractC1315o.m5654h(bArr.length >= 4, "array too small: %s < %s", bArr.length, 4);
        return m8566i(bArr[0], bArr[1], bArr[2], bArr[3]);
    }

    /* JADX INFO: renamed from: i */
    public static int m8566i(byte b9, byte b10, byte b11, byte b12) {
        return (b9 << 24) | ((b10 & 255) << 16) | ((b11 & 255) << 8) | (b12 & 255);
    }

    /* JADX INFO: renamed from: k */
    public static int m8568k(int[] iArr, int i8) {
        return m8569l(iArr, i8, 0, iArr.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static int m8569l(int[] iArr, int i8, int i9, int i10) {
        while (i9 < i10) {
            if (iArr[i9] == i8) {
                return i9;
            }
            i9++;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static int m8570m(int[] iArr, int i8, int i9, int i10) {
        for (int i11 = i10 - 1; i11 >= i9; i11--) {
            if (iArr[i11] == i8) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: n */
    public static int m8571n(long j8) {
        if (j8 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j8 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j8;
    }

    /* JADX INFO: renamed from: o */
    public static int[] m8572o(Collection collection) {
        if (collection instanceof a) {
            return ((a) collection).m8578e();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i8 = 0; i8 < length; i8++) {
            iArr[i8] = ((Number) AbstractC1315o.m5662p(array[i8])).intValue();
        }
        return iArr;
    }

    /* JADX INFO: renamed from: p */
    public static byte[] m8573p(int i8) {
        return new byte[]{(byte) (i8 >> 24), (byte) (i8 >> 16), (byte) (i8 >> 8), (byte) i8};
    }

    /* JADX INFO: renamed from: q */
    public static Integer m8574q(String str) {
        return m8575r(str, 10);
    }

    /* JADX INFO: renamed from: r */
    public static Integer m8575r(String str, int i8) {
        Long lM8583e = AbstractC1800j.m8583e(str, i8);
        if (lM8583e == null || lM8583e.longValue() != lM8583e.intValue()) {
            return null;
        }
        return Integer.valueOf(lM8583e.intValue());
    }

    /* JADX INFO: renamed from: j */
    public static int m8567j(int i8) {
        return i8;
    }
}
