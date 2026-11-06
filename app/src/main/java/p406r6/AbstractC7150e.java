package p406r6;

import p141P5.C1995v;
import p204W5.C2697a;
import p388p6.C6921j;
import p388p6.EnumC6917f;

/* JADX INFO: renamed from: r6.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC7150e {

    /* JADX INFO: renamed from: a */
    private static final int[][] f31141a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* JADX INFO: renamed from: b */
    private static final int[][] f31142b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* JADX INFO: renamed from: c */
    private static final int[][] f31143c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, 132, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, 114, 142, 170}};

    /* JADX INFO: renamed from: d */
    private static final int[][] f31144d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    /* JADX INFO: renamed from: a */
    static void m33716a(C2697a c2697a, EnumC6917f enumC6917f, C6921j c6921j, int i8, C7147b c7147b) throws C1995v {
        m33718c(c7147b);
        m33719d(c6921j, c7147b);
        m33727l(enumC6917f, i8, c7147b);
        m33734s(c6921j, c7147b);
        m33721f(c2697a, i8, c7147b);
    }

    /* JADX INFO: renamed from: b */
    static int m33717b(int i8, int i9) {
        if (i9 == 0) {
            throw new IllegalArgumentException("0 polynomial");
        }
        int iM33729n = m33729n(i9);
        int iM33729n2 = i8 << (iM33729n - 1);
        while (m33729n(iM33729n2) >= iM33729n) {
            iM33729n2 ^= i9 << (m33729n(iM33729n2) - iM33729n);
        }
        return iM33729n2;
    }

    /* JADX INFO: renamed from: c */
    static void m33718c(C7147b c7147b) {
        c7147b.m33679a((byte) -1);
    }

    /* JADX INFO: renamed from: d */
    static void m33719d(C6921j c6921j, C7147b c7147b) throws C1995v {
        m33725j(c7147b);
        m33720e(c7147b);
        m33733r(c6921j, c7147b);
        m33726k(c7147b);
    }

    /* JADX INFO: renamed from: e */
    private static void m33720e(C7147b c7147b) throws C1995v {
        if (c7147b.m33680b(8, c7147b.m33682d() - 8) == 0) {
            throw new C1995v();
        }
        c7147b.m33684f(8, c7147b.m33682d() - 8, 1);
    }

    /* JADX INFO: renamed from: f */
    static void m33721f(C2697a c2697a, int i8, C7147b c7147b) throws C1995v {
        boolean zM12683h;
        int iM33683e = c7147b.m33683e() - 1;
        int iM33682d = c7147b.m33682d() - 1;
        int i9 = 0;
        int i10 = -1;
        while (iM33683e > 0) {
            if (iM33683e == 6) {
                iM33683e--;
            }
            while (iM33682d >= 0 && iM33682d < c7147b.m33682d()) {
                for (int i11 = 0; i11 < 2; i11++) {
                    int i12 = iM33683e - i11;
                    if (m33730o(c7147b.m33680b(i12, iM33682d))) {
                        if (i9 < c2697a.m12687o()) {
                            zM12683h = c2697a.m12683h(i9);
                            i9++;
                        } else {
                            zM12683h = false;
                        }
                        if (i8 != -1 && AbstractC7149d.m33713f(i8, i12, iM33682d)) {
                            zM12683h = !zM12683h;
                        }
                        c7147b.m33685g(i12, iM33682d, zM12683h);
                    }
                }
                iM33682d += i10;
            }
            i10 = -i10;
            iM33682d += i10;
            iM33683e -= 2;
        }
        if (i9 == c2697a.m12687o()) {
            return;
        }
        throw new C1995v("Not all bits consumed: " + i9 + '/' + c2697a.m12687o());
    }

    /* JADX INFO: renamed from: g */
    private static void m33722g(int i8, int i9, C7147b c7147b) throws C1995v {
        for (int i10 = 0; i10 < 8; i10++) {
            int i11 = i8 + i10;
            if (!m33730o(c7147b.m33680b(i11, i9))) {
                throw new C1995v();
            }
            c7147b.m33684f(i11, i9, 0);
        }
    }

    /* JADX INFO: renamed from: h */
    private static void m33723h(int i8, int i9, C7147b c7147b) {
        for (int i10 = 0; i10 < 5; i10++) {
            int[] iArr = f31142b[i10];
            for (int i11 = 0; i11 < 5; i11++) {
                c7147b.m33684f(i8 + i11, i9 + i10, iArr[i11]);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private static void m33724i(int i8, int i9, C7147b c7147b) {
        for (int i10 = 0; i10 < 7; i10++) {
            int[] iArr = f31141a[i10];
            for (int i11 = 0; i11 < 7; i11++) {
                c7147b.m33684f(i8 + i11, i9 + i10, iArr[i11]);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private static void m33725j(C7147b c7147b) throws C1995v {
        int length = f31141a[0].length;
        m33724i(0, 0, c7147b);
        m33724i(c7147b.m33683e() - length, 0, c7147b);
        m33724i(0, c7147b.m33683e() - length, c7147b);
        m33722g(0, 7, c7147b);
        m33722g(c7147b.m33683e() - 8, 7, c7147b);
        m33722g(0, c7147b.m33683e() - 8, c7147b);
        m33728m(7, 0, c7147b);
        m33728m(c7147b.m33682d() - 8, 0, c7147b);
        m33728m(7, c7147b.m33682d() - 7, c7147b);
    }

    /* JADX INFO: renamed from: k */
    private static void m33726k(C7147b c7147b) {
        int i8 = 8;
        while (i8 < c7147b.m33683e() - 8) {
            int i9 = i8 + 1;
            int i10 = i9 % 2;
            if (m33730o(c7147b.m33680b(i8, 6))) {
                c7147b.m33684f(i8, 6, i10);
            }
            if (m33730o(c7147b.m33680b(6, i8))) {
                c7147b.m33684f(6, i8, i10);
            }
            i8 = i9;
        }
    }

    /* JADX INFO: renamed from: l */
    static void m33727l(EnumC6917f enumC6917f, int i8, C7147b c7147b) throws C1995v {
        int iM33682d;
        C2697a c2697a = new C2697a();
        m33731p(enumC6917f, i8, c2697a);
        for (int i9 = 0; i9 < c2697a.m12687o(); i9++) {
            boolean zM12683h = c2697a.m12683h((c2697a.m12687o() - 1) - i9);
            int[] iArr = f31144d[i9];
            c7147b.m33685g(iArr[0], iArr[1], zM12683h);
            int iM33683e = 8;
            if (i9 < 8) {
                iM33682d = 8;
                iM33683e = (c7147b.m33683e() - i9) - 1;
            } else {
                iM33682d = (c7147b.m33682d() - 7) + (i9 - 8);
            }
            c7147b.m33685g(iM33683e, iM33682d, zM12683h);
        }
    }

    /* JADX INFO: renamed from: m */
    private static void m33728m(int i8, int i9, C7147b c7147b) throws C1995v {
        for (int i10 = 0; i10 < 7; i10++) {
            int i11 = i9 + i10;
            if (!m33730o(c7147b.m33680b(i8, i11))) {
                throw new C1995v();
            }
            c7147b.m33684f(i8, i11, 0);
        }
    }

    /* JADX INFO: renamed from: n */
    static int m33729n(int i8) {
        return 32 - Integer.numberOfLeadingZeros(i8);
    }

    /* JADX INFO: renamed from: o */
    private static boolean m33730o(int i8) {
        return i8 == -1;
    }

    /* JADX INFO: renamed from: p */
    static void m33731p(EnumC6917f enumC6917f, int i8, C2697a c2697a) throws C1995v {
        if (!C7152g.m33770b(i8)) {
            throw new C1995v("Invalid mask pattern");
        }
        int iM32834i = (enumC6917f.m32834i() << 3) | i8;
        c2697a.m12680c(iM32834i, 5);
        c2697a.m12680c(m33717b(iM32834i, 1335), 10);
        C2697a c2697a2 = new C2697a();
        c2697a2.m12680c(21522, 15);
        c2697a.m12694y(c2697a2);
        if (c2697a.m12687o() == 15) {
            return;
        }
        throw new C1995v("should not happen but we got: " + c2697a.m12687o());
    }

    /* JADX INFO: renamed from: q */
    static void m33732q(C6921j c6921j, C2697a c2697a) throws C1995v {
        c2697a.m12680c(c6921j.m32854j(), 6);
        c2697a.m12680c(m33717b(c6921j.m32854j(), 7973), 12);
        if (c2697a.m12687o() == 18) {
            return;
        }
        throw new C1995v("should not happen but we got: " + c2697a.m12687o());
    }

    /* JADX INFO: renamed from: r */
    private static void m33733r(C6921j c6921j, C7147b c7147b) {
        if (c6921j.m32854j() < 2) {
            return;
        }
        int[] iArr = f31143c[c6921j.m32854j() - 1];
        for (int i8 : iArr) {
            if (i8 >= 0) {
                for (int i9 : iArr) {
                    if (i9 >= 0 && m33730o(c7147b.m33680b(i9, i8))) {
                        m33723h(i9 - 2, i8 - 2, c7147b);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: s */
    static void m33734s(C6921j c6921j, C7147b c7147b) throws C1995v {
        if (c6921j.m32854j() < 7) {
            return;
        }
        C2697a c2697a = new C2697a();
        m33732q(c6921j, c2697a);
        int i8 = 17;
        for (int i9 = 0; i9 < 6; i9++) {
            for (int i10 = 0; i10 < 3; i10++) {
                boolean zM12683h = c2697a.m12683h(i8);
                i8--;
                c7147b.m33685g(i9, (c7147b.m33682d() - 11) + i10, zM12683h);
                c7147b.m33685g((c7147b.m33682d() - 11) + i10, i9, zM12683h);
            }
        }
    }
}
