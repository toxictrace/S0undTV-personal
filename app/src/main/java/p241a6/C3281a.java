package p241a6;

import p141P5.C1981h;
import p204W5.C2698b;

/* JADX INFO: renamed from: a6.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3281a {

    /* JADX INFO: renamed from: a */
    private final C2698b f13248a;

    /* JADX INFO: renamed from: b */
    private final C2698b f13249b;

    /* JADX INFO: renamed from: c */
    private final C3285e f13250c;

    C3281a(C2698b c2698b) throws C1981h {
        int iM12703j = c2698b.m12703j();
        if (iM12703j < 8 || iM12703j > 144 || (iM12703j & 1) != 0) {
            throw C1981h.m9421a();
        }
        this.f13250c = m14687j(c2698b);
        C2698b c2698bM14680a = m14680a(c2698b);
        this.f13248a = c2698bM14680a;
        this.f13249b = new C2698b(c2698bM14680a.m12706p(), c2698bM14680a.m12703j());
    }

    /* JADX INFO: renamed from: a */
    private C2698b m14680a(C2698b c2698b) {
        int iM14712f = this.f13250c.m14712f();
        int iM14711e = this.f13250c.m14711e();
        if (c2698b.m12703j() != iM14712f) {
            throw new IllegalArgumentException("Dimension of bitMatrix must match the version size");
        }
        int iM14709c = this.f13250c.m14709c();
        int iM14708b = this.f13250c.m14708b();
        int i8 = iM14712f / iM14709c;
        int i9 = iM14711e / iM14708b;
        C2698b c2698b2 = new C2698b(i9 * iM14708b, i8 * iM14709c);
        for (int i10 = 0; i10 < i8; i10++) {
            int i11 = i10 * iM14709c;
            for (int i12 = 0; i12 < i9; i12++) {
                int i13 = i12 * iM14708b;
                for (int i14 = 0; i14 < iM14709c; i14++) {
                    int i15 = ((iM14709c + 2) * i10) + 1 + i14;
                    int i16 = i11 + i14;
                    for (int i17 = 0; i17 < iM14708b; i17++) {
                        if (c2698b.m12700g(((iM14708b + 2) * i12) + 1 + i17, i15)) {
                            c2698b2.m12710u(i13 + i17, i16);
                        }
                    }
                }
            }
        }
        return c2698b2;
    }

    /* JADX INFO: renamed from: d */
    private int m14681d(int i8, int i9) {
        int i10 = i8 - 1;
        int i11 = (m14685h(i10, 0, i8, i9) ? 1 : 0) << 1;
        if (m14685h(i10, 1, i8, i9)) {
            i11 |= 1;
        }
        int i12 = i11 << 1;
        if (m14685h(i10, 2, i8, i9)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        if (m14685h(0, i9 - 2, i8, i9)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        int i15 = i9 - 1;
        if (m14685h(0, i15, i8, i9)) {
            i14 |= 1;
        }
        int i16 = i14 << 1;
        if (m14685h(1, i15, i8, i9)) {
            i16 |= 1;
        }
        int i17 = i16 << 1;
        if (m14685h(2, i15, i8, i9)) {
            i17 |= 1;
        }
        int i18 = i17 << 1;
        return m14685h(3, i15, i8, i9) ? i18 | 1 : i18;
    }

    /* JADX INFO: renamed from: e */
    private int m14682e(int i8, int i9) {
        int i10 = (m14685h(i8 + (-3), 0, i8, i9) ? 1 : 0) << 1;
        if (m14685h(i8 - 2, 0, i8, i9)) {
            i10 |= 1;
        }
        int i11 = i10 << 1;
        if (m14685h(i8 - 1, 0, i8, i9)) {
            i11 |= 1;
        }
        int i12 = i11 << 1;
        if (m14685h(0, i9 - 4, i8, i9)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        if (m14685h(0, i9 - 3, i8, i9)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        if (m14685h(0, i9 - 2, i8, i9)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        int i16 = i9 - 1;
        if (m14685h(0, i16, i8, i9)) {
            i15 |= 1;
        }
        int i17 = i15 << 1;
        return m14685h(1, i16, i8, i9) ? i17 | 1 : i17;
    }

    /* JADX INFO: renamed from: f */
    private int m14683f(int i8, int i9) {
        int i10 = i8 - 1;
        int i11 = (m14685h(i10, 0, i8, i9) ? 1 : 0) << 1;
        int i12 = i9 - 1;
        if (m14685h(i10, i12, i8, i9)) {
            i11 |= 1;
        }
        int i13 = i11 << 1;
        int i14 = i9 - 3;
        if (m14685h(0, i14, i8, i9)) {
            i13 |= 1;
        }
        int i15 = i13 << 1;
        int i16 = i9 - 2;
        if (m14685h(0, i16, i8, i9)) {
            i15 |= 1;
        }
        int i17 = i15 << 1;
        if (m14685h(0, i12, i8, i9)) {
            i17 |= 1;
        }
        int i18 = i17 << 1;
        if (m14685h(1, i14, i8, i9)) {
            i18 |= 1;
        }
        int i19 = i18 << 1;
        if (m14685h(1, i16, i8, i9)) {
            i19 |= 1;
        }
        int i20 = i19 << 1;
        return m14685h(1, i12, i8, i9) ? i20 | 1 : i20;
    }

    /* JADX INFO: renamed from: g */
    private int m14684g(int i8, int i9) {
        int i10 = (m14685h(i8 + (-3), 0, i8, i9) ? 1 : 0) << 1;
        if (m14685h(i8 - 2, 0, i8, i9)) {
            i10 |= 1;
        }
        int i11 = i10 << 1;
        if (m14685h(i8 - 1, 0, i8, i9)) {
            i11 |= 1;
        }
        int i12 = i11 << 1;
        if (m14685h(0, i9 - 2, i8, i9)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        int i14 = i9 - 1;
        if (m14685h(0, i14, i8, i9)) {
            i13 |= 1;
        }
        int i15 = i13 << 1;
        if (m14685h(1, i14, i8, i9)) {
            i15 |= 1;
        }
        int i16 = i15 << 1;
        if (m14685h(2, i14, i8, i9)) {
            i16 |= 1;
        }
        int i17 = i16 << 1;
        return m14685h(3, i14, i8, i9) ? i17 | 1 : i17;
    }

    /* JADX INFO: renamed from: h */
    private boolean m14685h(int i8, int i9, int i10, int i11) {
        if (i8 < 0) {
            i8 += i10;
            i9 += 4 - ((i10 + 4) & 7);
        }
        if (i9 < 0) {
            i9 += i11;
            i8 += 4 - ((i11 + 4) & 7);
        }
        if (i8 >= i10) {
            i8 -= i10;
        }
        this.f13249b.m12710u(i9, i8);
        return this.f13248a.m12700g(i9, i8);
    }

    /* JADX INFO: renamed from: i */
    private int m14686i(int i8, int i9, int i10, int i11) {
        int i12 = i8 - 2;
        int i13 = i9 - 2;
        int i14 = (m14685h(i12, i13, i10, i11) ? 1 : 0) << 1;
        int i15 = i9 - 1;
        if (m14685h(i12, i15, i10, i11)) {
            i14 |= 1;
        }
        int i16 = i14 << 1;
        int i17 = i8 - 1;
        if (m14685h(i17, i13, i10, i11)) {
            i16 |= 1;
        }
        int i18 = i16 << 1;
        if (m14685h(i17, i15, i10, i11)) {
            i18 |= 1;
        }
        int i19 = i18 << 1;
        if (m14685h(i17, i9, i10, i11)) {
            i19 |= 1;
        }
        int i20 = i19 << 1;
        if (m14685h(i8, i13, i10, i11)) {
            i20 |= 1;
        }
        int i21 = i20 << 1;
        if (m14685h(i8, i15, i10, i11)) {
            i21 |= 1;
        }
        int i22 = i21 << 1;
        return m14685h(i8, i9, i10, i11) ? i22 | 1 : i22;
    }

    /* JADX INFO: renamed from: j */
    private static C3285e m14687j(C2698b c2698b) {
        return C3285e.m14707h(c2698b.m12703j(), c2698b.m12706p());
    }

    /* JADX INFO: renamed from: b */
    C3285e m14688b() {
        return this.f13250c;
    }

    /* JADX INFO: renamed from: c */
    byte[] m14689c() throws C1981h {
        byte[] bArr = new byte[this.f13250c.m14713g()];
        int iM12703j = this.f13248a.m12703j();
        int iM12706p = this.f13248a.m12706p();
        int i8 = 0;
        boolean z8 = false;
        int i9 = 0;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        int i10 = 4;
        while (true) {
            if (i10 == iM12703j && i8 == 0 && !z8) {
                bArr[i9] = (byte) m14681d(iM12703j, iM12706p);
                i10 -= 2;
                i8 += 2;
                i9++;
                z8 = true;
            } else {
                int i11 = iM12703j - 2;
                if (i10 == i11 && i8 == 0 && (iM12706p & 3) != 0 && !z9) {
                    bArr[i9] = (byte) m14682e(iM12703j, iM12706p);
                    i10 -= 2;
                    i8 += 2;
                    i9++;
                    z9 = true;
                } else if (i10 == iM12703j + 4 && i8 == 2 && (iM12706p & 7) == 0 && !z10) {
                    bArr[i9] = (byte) m14683f(iM12703j, iM12706p);
                    i10 -= 2;
                    i8 += 2;
                    i9++;
                    z10 = true;
                } else if (i10 == i11 && i8 == 0 && (iM12706p & 7) == 4 && !z11) {
                    bArr[i9] = (byte) m14684g(iM12703j, iM12706p);
                    i10 -= 2;
                    i8 += 2;
                    i9++;
                    z11 = true;
                } else {
                    while (true) {
                        if (i10 < iM12703j && i8 >= 0 && !this.f13249b.m12700g(i8, i10)) {
                            bArr[i9] = (byte) m14686i(i10, i8, iM12703j, iM12706p);
                            i9++;
                        }
                        int i12 = i10 - 2;
                        int i13 = i8 + 2;
                        if (i12 < 0 || i13 >= iM12706p) {
                            break;
                        }
                        i10 = i12;
                        i8 = i13;
                    }
                    int i14 = i10 - 1;
                    int i15 = i8 + 5;
                    while (true) {
                        if (i14 >= 0 && i15 < iM12706p && !this.f13249b.m12700g(i15, i14)) {
                            bArr[i9] = (byte) m14686i(i14, i15, iM12703j, iM12706p);
                            i9++;
                        }
                        int i16 = i14 + 2;
                        int i17 = i15 - 2;
                        if (i16 >= iM12703j || i17 < 0) {
                            break;
                        }
                        i14 = i16;
                        i15 = i17;
                    }
                    i10 = i14 + 5;
                    i8 = i15 - 1;
                }
            }
            if (i10 >= iM12703j && i8 >= iM12706p) {
                break;
            }
        }
        if (i9 == this.f13250c.m14713g()) {
            return bArr;
        }
        throw C1981h.m9421a();
    }
}
