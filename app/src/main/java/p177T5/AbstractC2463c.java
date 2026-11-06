package p177T5;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import p204W5.C2697a;
import p204W5.C2698b;
import p222Y5.C2975a;
import p222Y5.C2978d;

/* JADX INFO: renamed from: T5.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2463c {

    /* JADX INFO: renamed from: a */
    private static final int[] f10415a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    /* JADX INFO: renamed from: a */
    private static int[] m11570a(C2697a c2697a, int i8, int i9) {
        int[] iArr = new int[i9];
        int iM12687o = c2697a.m12687o() / i8;
        for (int i10 = 0; i10 < iM12687o; i10++) {
            int i11 = 0;
            for (int i12 = 0; i12 < i8; i12++) {
                i11 |= c2697a.m12683h((i10 * i8) + i12) ? 1 << ((i8 - i12) - 1) : 0;
            }
            iArr[i10] = i11;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: b */
    private static void m11571b(C2698b c2698b, int i8, int i9) {
        for (int i10 = 0; i10 < i9; i10 += 2) {
            int i11 = i8 - i10;
            int i12 = i11;
            while (true) {
                int i13 = i8 + i10;
                if (i12 <= i13) {
                    c2698b.m12710u(i12, i11);
                    c2698b.m12710u(i12, i13);
                    c2698b.m12710u(i11, i12);
                    c2698b.m12710u(i13, i12);
                    i12++;
                }
            }
        }
        int i14 = i8 - i9;
        c2698b.m12710u(i14, i14);
        int i15 = i14 + 1;
        c2698b.m12710u(i15, i14);
        c2698b.m12710u(i14, i15);
        int i16 = i8 + i9;
        c2698b.m12710u(i16, i14);
        c2698b.m12710u(i16, i15);
        c2698b.m12710u(i16, i16 - 1);
    }

    /* JADX INFO: renamed from: c */
    private static void m11572c(C2698b c2698b, boolean z8, int i8, C2697a c2697a) {
        int i9 = i8 / 2;
        int i10 = 0;
        if (z8) {
            while (i10 < 7) {
                int i11 = (i9 - 3) + i10;
                if (c2697a.m12683h(i10)) {
                    c2698b.m12710u(i11, i9 - 5);
                }
                if (c2697a.m12683h(i10 + 7)) {
                    c2698b.m12710u(i9 + 5, i11);
                }
                if (c2697a.m12683h(20 - i10)) {
                    c2698b.m12710u(i11, i9 + 5);
                }
                if (c2697a.m12683h(27 - i10)) {
                    c2698b.m12710u(i9 - 5, i11);
                }
                i10++;
            }
            return;
        }
        while (i10 < 10) {
            int i12 = (i9 - 5) + i10 + (i10 / 5);
            if (c2697a.m12683h(i10)) {
                c2698b.m12710u(i12, i9 - 7);
            }
            if (c2697a.m12683h(i10 + 10)) {
                c2698b.m12710u(i9 + 7, i12);
            }
            if (c2697a.m12683h(29 - i10)) {
                c2698b.m12710u(i12, i9 + 7);
            }
            if (c2697a.m12683h(39 - i10)) {
                c2698b.m12710u(i9 - 7, i12);
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: d */
    public static C2461a m11573d(String str, int i8, int i9, Charset charset) {
        return m11574e(str.getBytes(charset != null ? charset : StandardCharsets.ISO_8859_1), i8, i9, charset);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static C2461a m11574e(byte[] bArr, int i8, int i9, Charset charset) {
        C2697a c2697aM11578i;
        int i10;
        boolean z8;
        int iAbs;
        int iM11579j;
        int i11;
        C2697a c2697aM11585a = new C2464d(bArr, charset).m11585a();
        int iM12687o = ((c2697aM11585a.m12687o() * i8) / 100) + 11;
        int iM12687o2 = c2697aM11585a.m12687o() + iM12687o;
        int i12 = 4;
        int i13 = 0;
        int i14 = 1;
        if (i9 != 0) {
            boolean z9 = i9 < 0;
            iAbs = Math.abs(i9);
            if (iAbs > (z9 ? 4 : 32)) {
                throw new IllegalArgumentException(String.format("Illegal value %s for layers", Integer.valueOf(i9)));
            }
            iM11579j = m11579j(iAbs, z9);
            i10 = f10415a[iAbs];
            int i15 = iM11579j - (iM11579j % i10);
            c2697aM11578i = m11578i(c2697aM11585a, i10);
            if (c2697aM11578i.m12687o() + iM12687o > i15) {
                z8 = z9;
                throw new IllegalArgumentException("Data to large for user specified layer");
            }
            if (z9) {
                z8 = z9;
                if (c2697aM11578i.m12687o() > i10 * 64) {
                    throw new IllegalArgumentException("Data to large for user specified layer");
                }
            }
        } else {
            C2697a c2697aM11578i2 = null;
            int i16 = 0;
            int i17 = 0;
            while (true) {
                if (i16 > 32) {
                    throw new IllegalArgumentException("Data too large for an Aztec code");
                }
                boolean z10 = i16 <= 3 ? i14 : i13;
                int i18 = z10 != 0 ? i16 + 1 : i16;
                int iM11579j2 = m11579j(i18, z10);
                if (iM12687o2 <= iM11579j2) {
                    if (c2697aM11578i2 == null || i17 != f10415a[i18]) {
                        int i19 = f10415a[i18];
                        i17 = i19;
                        c2697aM11578i2 = m11578i(c2697aM11585a, i19);
                    }
                    int i20 = iM11579j2 - (iM11579j2 % i17);
                    if ((z10 == 0 || c2697aM11578i2.m12687o() <= i17 * 64) && c2697aM11578i2.m12687o() + iM12687o <= i20) {
                        c2697aM11578i = c2697aM11578i2;
                        i10 = i17;
                        z8 = z10;
                        iAbs = i18;
                        iM11579j = iM11579j2;
                        break;
                    }
                }
                i16++;
                i14 = i14;
                i12 = 4;
                i13 = 0;
            }
        }
        C2697a c2697aM11575f = m11575f(c2697aM11578i, iM11579j, i10);
        int iM12687o3 = c2697aM11578i.m12687o() / i10;
        C2697a c2697aM11576g = m11576g(z8, iAbs, iM12687o3);
        int i21 = (z8 ? 11 : 14) + (iAbs * 4);
        int[] iArr = new int[i21];
        int i22 = 2;
        if (z8) {
            for (int i23 = i13; i23 < i21; i23++) {
                iArr[i23] = i23;
            }
            i11 = i21;
        } else {
            int i24 = i21 / 2;
            i11 = i21 + 1 + (((i24 - 1) / 15) * 2);
            int i25 = i11 / 2;
            for (int i26 = i13; i26 < i24; i26++) {
                int i27 = (i26 / 15) + i26;
                iArr[(i24 - i26) - 1] = (i25 - i27) - 1;
                iArr[i24 + i26] = i27 + i25 + i14;
            }
        }
        C2698b c2698b = new C2698b(i11);
        int i28 = i13;
        int i29 = i28;
        while (i28 < iAbs) {
            int i30 = ((iAbs - i28) * i12) + (z8 ? 9 : 12);
            int i31 = i13;
            while (i31 < i30) {
                int i32 = i31 * 2;
                while (i13 < i22) {
                    int i33 = i14;
                    if (c2697aM11575f.m12683h(i29 + i32 + i13)) {
                        int i34 = i28 * 2;
                        c2698b.m12710u(iArr[i34 + i13], iArr[i34 + i31]);
                    }
                    if (c2697aM11575f.m12683h((i30 * 2) + i29 + i32 + i13)) {
                        int i35 = i28 * 2;
                        c2698b.m12710u(iArr[i35 + i31], iArr[((i21 - 1) - i35) - i13]);
                    }
                    if (c2697aM11575f.m12683h((i30 * 4) + i29 + i32 + i13)) {
                        int i36 = (i21 - 1) - (i28 * 2);
                        c2698b.m12710u(iArr[i36 - i13], iArr[i36 - i31]);
                    }
                    if (c2697aM11575f.m12683h((i30 * 6) + i29 + i32 + i13)) {
                        int i37 = i28 * 2;
                        c2698b.m12710u(iArr[((i21 - 1) - i37) - i31], iArr[i37 + i13]);
                    }
                    i13++;
                    i22 = i22;
                    i14 = i33;
                }
                i31++;
                i13 = 0;
            }
            i29 += i30 * 8;
            i28++;
            i12 = 4;
            i13 = 0;
        }
        m11572c(c2698b, z8, i11, c2697aM11576g);
        if (z8) {
            m11571b(c2698b, i11 / 2, 5);
        } else {
            int i38 = i11 / 2;
            m11571b(c2698b, i38, 7);
            int i39 = 0;
            int i40 = 0;
            while (i40 < (i21 / 2) - 1) {
                for (int i41 = i38 & 1; i41 < i11; i41 += 2) {
                    int i42 = i38 - i39;
                    c2698b.m12710u(i42, i41);
                    int i43 = i38 + i39;
                    c2698b.m12710u(i43, i41);
                    c2698b.m12710u(i41, i42);
                    c2698b.m12710u(i41, i43);
                }
                i40 += 15;
                i39 += 16;
            }
        }
        C2461a c2461a = new C2461a();
        c2461a.m11565c(z8);
        c2461a.m11568f(i11);
        c2461a.m11566d(iAbs);
        c2461a.m11564b(iM12687o3);
        c2461a.m11567e(c2698b);
        return c2461a;
    }

    /* JADX INFO: renamed from: f */
    private static C2697a m11575f(C2697a c2697a, int i8, int i9) {
        int iM12687o = c2697a.m12687o() / i9;
        C2978d c2978d = new C2978d(m11577h(i9));
        int i10 = i8 / i9;
        int[] iArrM11570a = m11570a(c2697a, i9, i10);
        c2978d.m13798b(iArrM11570a, i10 - iM12687o);
        C2697a c2697a2 = new C2697a();
        c2697a2.m12680c(0, i8 % i9);
        for (int i11 : iArrM11570a) {
            c2697a2.m12680c(i11, i9);
        }
        return c2697a2;
    }

    /* JADX INFO: renamed from: g */
    static C2697a m11576g(boolean z8, int i8, int i9) {
        C2697a c2697a = new C2697a();
        if (z8) {
            c2697a.m12680c(i8 - 1, 2);
            c2697a.m12680c(i9 - 1, 6);
            return m11575f(c2697a, 28, 4);
        }
        c2697a.m12680c(i8 - 1, 5);
        c2697a.m12680c(i9 - 1, 11);
        return m11575f(c2697a, 40, 4);
    }

    /* JADX INFO: renamed from: h */
    private static C2975a m11577h(int i8) {
        if (i8 == 4) {
            return C2975a.f12451k;
        }
        if (i8 == 6) {
            return C2975a.f12450j;
        }
        if (i8 == 8) {
            return C2975a.f12454n;
        }
        if (i8 == 10) {
            return C2975a.f12449i;
        }
        if (i8 == 12) {
            return C2975a.f12448h;
        }
        throw new IllegalArgumentException("Unsupported word size " + i8);
    }

    /* JADX INFO: renamed from: i */
    static C2697a m11578i(C2697a c2697a, int i8) {
        C2697a c2697a2 = new C2697a();
        int iM12687o = c2697a.m12687o();
        int i9 = (1 << i8) - 2;
        int i10 = 0;
        while (i10 < iM12687o) {
            int i11 = 0;
            for (int i12 = 0; i12 < i8; i12++) {
                int i13 = i10 + i12;
                if (i13 >= iM12687o || c2697a.m12683h(i13)) {
                    i11 |= 1 << ((i8 - 1) - i12);
                }
            }
            int i14 = i11 & i9;
            if (i14 == i9) {
                c2697a2.m12680c(i14, i8);
            } else {
                if (i14 == 0) {
                    c2697a2.m12680c(i11 | 1, i8);
                } else {
                    c2697a2.m12680c(i11, i8);
                }
                i10 += i8;
            }
            i10--;
            i10 += i8;
        }
        return c2697a2;
    }

    /* JADX INFO: renamed from: j */
    private static int m11579j(int i8, boolean z8) {
        return ((z8 ? 88 : 112) + (i8 * 16)) * i8;
    }
}
