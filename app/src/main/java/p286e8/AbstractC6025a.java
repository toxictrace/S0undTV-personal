package p286e8;

import java.io.EOFException;
import p276d8.AbstractC5914b;
import p276d8.AbstractC5929i0;
import p276d8.C5903Q;
import p276d8.C5911Z;
import p276d8.C5920e;
import p276d8.C5926h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: e8.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6025a {

    /* JADX INFO: renamed from: a */
    private static final byte[] f27091a = AbstractC5929i0.m29812a("0123456789abcdef");

    /* JADX INFO: renamed from: b */
    private static final long[] f27092b = {-1, 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, 9999999999L, 99999999999L, 999999999999L, 9999999999999L, 99999999999999L, 999999999999999L, 9999999999999999L, 99999999999999999L, 999999999999999999L, Long.MAX_VALUE};

    /* JADX INFO: renamed from: b */
    public static final long m30413b(C5920e c5920e, C5926h c5926h, long j8, long j9, int i8, int i9) {
        C5911Z c5911z;
        int i10;
        long j10 = j8;
        long size = j9;
        AbstractC6232n.m31003e(c5920e, "<this>");
        AbstractC6232n.m31003e(c5926h, "bytes");
        long j11 = i9;
        AbstractC5914b.m29671b(c5926h.size(), i8, j11);
        if (i9 <= 0) {
            throw new IllegalArgumentException("byteCount == 0");
        }
        long size2 = 0;
        if (j10 < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j10).toString());
        }
        if (j10 > size) {
            throw new IllegalArgumentException(("fromIndex > toIndex: " + j10 + " > " + size).toString());
        }
        if (size > c5920e.size()) {
            size = c5920e.size();
        }
        long j12 = -1;
        if (j10 == size || (c5911z = c5920e.f26420n) == null) {
            return -1L;
        }
        if (c5920e.size() - j10 >= j10) {
            while (true) {
                long j13 = ((long) (c5911z.f26396c - c5911z.f26395b)) + size2;
                if (j13 > j10) {
                    break;
                }
                c5911z = c5911z.f26399f;
                AbstractC6232n.m31000b(c5911z);
                size2 = j13;
            }
            byte[] bArrMo29692w = c5926h.mo29692w();
            byte b9 = bArrMo29692w[i8];
            long jMin = Math.min(size, (c5920e.size() - j11) + 1);
            while (size2 < jMin) {
                byte[] bArr = c5911z.f26394a;
                int iMin = (int) Math.min(c5911z.f26396c, (((long) c5911z.f26395b) + jMin) - size2);
                i10 = (int) ((((long) c5911z.f26395b) + j10) - size2);
                while (i10 < iMin) {
                    if (bArr[i10] != b9 || !m30418g(c5911z, i10 + 1, bArrMo29692w, i8 + 1, i9)) {
                        i10++;
                    }
                }
                size2 += (long) (c5911z.f26396c - c5911z.f26395b);
                c5911z = c5911z.f26399f;
                AbstractC6232n.m31000b(c5911z);
                j10 = size2;
            }
            return -1L;
        }
        size2 = c5920e.size();
        while (size2 > j10) {
            c5911z = c5911z.f26400g;
            AbstractC6232n.m31000b(c5911z);
            size2 -= (long) (c5911z.f26396c - c5911z.f26395b);
            j12 = j12;
        }
        long j14 = j12;
        byte[] bArrMo29692w2 = c5926h.mo29692w();
        byte b10 = bArrMo29692w2[i8];
        long jMin2 = Math.min(size, (c5920e.size() - j11) + 1);
        while (size2 < jMin2) {
            byte[] bArr2 = c5911z.f26394a;
            int iMin2 = (int) Math.min(c5911z.f26396c, (((long) c5911z.f26395b) + jMin2) - size2);
            i10 = (int) ((((long) c5911z.f26395b) + j10) - size2);
            while (i10 < iMin2) {
                if (bArr2[i10] != b10 || !m30418g(c5911z, i10 + 1, bArrMo29692w2, i8 + 1, i9)) {
                    i10++;
                }
            }
            size2 += (long) (c5911z.f26396c - c5911z.f26395b);
            c5911z = c5911z.f26399f;
            AbstractC6232n.m31000b(c5911z);
            j10 = size2;
        }
        return j14;
        return ((long) (i10 - c5911z.f26395b)) + size2;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ long m30414c(C5920e c5920e, C5926h c5926h, long j8, long j9, int i8, int i9, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            j9 = Long.MAX_VALUE;
        }
        return m30413b(c5920e, c5926h, j8, j9, (i10 & 8) != 0 ? 0 : i8, (i10 & 16) != 0 ? c5926h.size() : i9);
    }

    /* JADX INFO: renamed from: d */
    public static final C5920e.a m30415d(C5920e c5920e, C5920e.a aVar) {
        AbstractC6232n.m31003e(c5920e, "<this>");
        AbstractC6232n.m31003e(aVar, "unsafeCursor");
        if (aVar.f26422n != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        aVar.f26422n = c5920e;
        aVar.f26423o = true;
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final int m30416e(long j8) {
        int iNumberOfLeadingZeros = ((64 - Long.numberOfLeadingZeros(j8)) * 10) >>> 5;
        return iNumberOfLeadingZeros + (j8 > f27092b[iNumberOfLeadingZeros] ? 1 : 0);
    }

    /* JADX INFO: renamed from: f */
    public static final byte[] m30417f() {
        return f27091a;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m30418g(C5911Z c5911z, int i8, byte[] bArr, int i9, int i10) {
        AbstractC6232n.m31003e(c5911z, "segment");
        AbstractC6232n.m31003e(bArr, "bytes");
        int i11 = c5911z.f26396c;
        byte[] bArr2 = c5911z.f26394a;
        while (i9 < i10) {
            if (i8 == i11) {
                c5911z = c5911z.f26399f;
                AbstractC6232n.m31000b(c5911z);
                byte[] bArr3 = c5911z.f26394a;
                bArr2 = bArr3;
                i8 = c5911z.f26395b;
                i11 = c5911z.f26396c;
            }
            if (bArr2[i8] != bArr[i9]) {
                return false;
            }
            i8++;
            i9++;
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public static final String m30419h(C5920e c5920e, long j8) throws EOFException {
        AbstractC6232n.m31003e(c5920e, "<this>");
        if (j8 > 0) {
            long j9 = j8 - 1;
            if (c5920e.m29732X(j9) == 13) {
                String strMo29654t = c5920e.mo29654t(j9);
                c5920e.skip(2L);
                return strMo29654t;
            }
        }
        String strMo29654t2 = c5920e.mo29654t(j8);
        c5920e.skip(1L);
        return strMo29654t2;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a5 A[LOOP:0: B:8:0x0026->B:46:0x00a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a4 A[SYNTHETIC] */
    /* JADX INFO: renamed from: i */
    public static final int m30420i(C5920e c5920e, C5903Q c5903q, boolean z8) {
        int i8;
        int i9;
        C5911Z c5911z;
        int i10;
        int i11;
        AbstractC6232n.m31003e(c5920e, "<this>");
        AbstractC6232n.m31003e(c5903q, "options");
        C5911Z c5911z2 = c5920e.f26420n;
        if (c5911z2 == null) {
            return z8 ? -2 : -1;
        }
        byte[] bArr = c5911z2.f26394a;
        int i12 = c5911z2.f26395b;
        int i13 = c5911z2.f26396c;
        int[] iArrM29589n = c5903q.m29589n();
        C5911Z c5911z3 = c5911z2;
        int i14 = -1;
        int i15 = 0;
        loop0: while (true) {
            int i16 = i15 + 1;
            int i17 = iArrM29589n[i15];
            int i18 = i15 + 2;
            int i19 = iArrM29589n[i16];
            if (i19 != -1) {
                i14 = i19;
            }
            if (c5911z3 == null) {
                break;
            }
            if (i17 >= 0) {
                i8 = i12 + 1;
                int i20 = bArr[i12] & 255;
                int i21 = i18 + i17;
                while (i18 != i21) {
                    if (i20 == iArrM29589n[i18]) {
                        i9 = iArrM29589n[i18 + i17];
                        if (i8 == i13) {
                            c5911z3 = c5911z3.f26399f;
                            AbstractC6232n.m31000b(c5911z3);
                            i8 = c5911z3.f26395b;
                            bArr = c5911z3.f26394a;
                            i13 = c5911z3.f26396c;
                            if (c5911z3 == c5911z2) {
                                c5911z3 = null;
                            }
                        }
                        if (i9 >= 0) {
                            return i9;
                        }
                        i15 = -i9;
                        i12 = i8;
                    } else {
                        i18++;
                    }
                }
                return i14;
            }
            int i22 = i18 + (i17 * (-1));
            while (true) {
                int i23 = i12 + 1;
                int i24 = i18 + 1;
                if ((bArr[i12] & 255) == iArrM29589n[i18]) {
                    boolean z9 = i24 == i22;
                    if (i23 == i13) {
                        AbstractC6232n.m31000b(c5911z3);
                        C5911Z c5911z4 = c5911z3.f26399f;
                        AbstractC6232n.m31000b(c5911z4);
                        i11 = c5911z4.f26395b;
                        byte[] bArr2 = c5911z4.f26394a;
                        i10 = c5911z4.f26396c;
                        if (c5911z4 != c5911z2) {
                            c5911z = c5911z4;
                            bArr = bArr2;
                        } else {
                            if (!z9) {
                                break loop0;
                            }
                            bArr = bArr2;
                            c5911z = null;
                        }
                    } else {
                        c5911z = c5911z3;
                        i10 = i13;
                        i11 = i23;
                    }
                    if (z9) {
                        i9 = iArrM29589n[i24];
                        i8 = i11;
                        i13 = i10;
                        c5911z3 = c5911z;
                        break;
                    }
                    i12 = i11;
                    i13 = i10;
                    c5911z3 = c5911z;
                    i18 = i24;
                }
                return i14;
            }
            if (i9 >= 0) {
                return i9;
            }
            i15 = -i9;
            i12 = i8;
        }
        if (z8) {
            return -2;
        }
        return i14;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ int m30421j(C5920e c5920e, C5903Q c5903q, boolean z8, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            z8 = false;
        }
        return m30420i(c5920e, c5903q, z8);
    }
}
