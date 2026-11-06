package p204W5;

import java.lang.reflect.Array;
import p141P5.AbstractC1975b;
import p141P5.AbstractC1983j;

/* JADX INFO: renamed from: W5.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2709m extends AbstractC2707k {

    /* JADX INFO: renamed from: e */
    private C2698b f11393e;

    public C2709m(AbstractC1983j abstractC1983j) {
        super(abstractC1983j);
    }

    /* JADX INFO: renamed from: i */
    private static int[][] m12766i(byte[] bArr, int i8, int i9, int i10, int i11) {
        int i12 = 8;
        int i13 = i11 - 8;
        int i14 = i10 - 8;
        char c9 = 2;
        boolean z8 = true;
        int i15 = 0;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i9, i8);
        int i16 = 0;
        while (i16 < i9) {
            int i17 = i16 << 3;
            if (i17 > i13) {
                i17 = i13;
            }
            int i18 = i15;
            while (i18 < i8) {
                int i19 = i18 << 3;
                if (i19 > i14) {
                    i19 = i14;
                }
                int i20 = (i17 * i10) + i19;
                char c10 = c9;
                boolean z9 = z8;
                int i21 = i15;
                int i22 = i21;
                int i23 = i22;
                int i24 = 255;
                while (i21 < i12) {
                    int i25 = i15;
                    int i26 = i23;
                    while (i25 < i12) {
                        int i27 = bArr[i20 + i25] & 255;
                        i22 += i27;
                        if (i27 < i24) {
                            i24 = i27;
                        }
                        if (i27 > i26) {
                            i26 = i27;
                        }
                        i25++;
                        i12 = 8;
                    }
                    if (i26 - i24 > 24) {
                        while (true) {
                            i21++;
                            i20 += i10;
                            if (i21 < 8) {
                                int i28 = 0;
                                for (int i29 = 8; i28 < i29; i29 = 8) {
                                    i22 += bArr[i20 + i28] & 255;
                                    i28++;
                                }
                            }
                        }
                    }
                    i21++;
                    i20 += i10;
                    i23 = i26;
                    i12 = 8;
                    i15 = 0;
                }
                int i30 = i22 >> 6;
                if (i23 - i24 <= 24) {
                    i30 = i24 / 2;
                    if (i16 > 0 && i18 > 0) {
                        int[] iArr2 = iArr[i16 - 1];
                        int i31 = i18 - 1;
                        int i32 = ((iArr2[i18] + (iArr[i16][i31] * 2)) + iArr2[i31]) / 4;
                        if (i24 < i32) {
                            i30 = i32;
                        }
                    }
                }
                iArr[i16][i18] = i30;
                i18++;
                c9 = c10;
                z8 = z9;
                i12 = 8;
                i15 = 0;
            }
            i16++;
            i12 = 8;
            i15 = 0;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: j */
    private static void m12767j(byte[] bArr, int i8, int i9, int i10, int i11, int[][] iArr, C2698b c2698b) {
        int i12 = i11 - 8;
        int i13 = i10 - 8;
        for (int i14 = 0; i14 < i9; i14++) {
            int i15 = i14 << 3;
            int i16 = i15 > i12 ? i12 : i15;
            int iM12768k = m12768k(i14, i9 - 3);
            for (int i17 = 0; i17 < i8; i17++) {
                int i18 = i17 << 3;
                int i19 = i18 > i13 ? i13 : i18;
                int iM12768k2 = m12768k(i17, i8 - 3);
                int i20 = 0;
                for (int i21 = -2; i21 <= 2; i21++) {
                    int[] iArr2 = iArr[iM12768k + i21];
                    i20 += iArr2[iM12768k2 - 2] + iArr2[iM12768k2 - 1] + iArr2[iM12768k2] + iArr2[iM12768k2 + 1] + iArr2[2 + iM12768k2];
                }
                m12769l(bArr, i19, i16, i20 / 25, i10, c2698b);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private static int m12768k(int i8, int i9) {
        if (i8 < 2) {
            return 2;
        }
        return Math.min(i8, i9);
    }

    /* JADX INFO: renamed from: l */
    private static void m12769l(byte[] bArr, int i8, int i9, int i10, int i11, C2698b c2698b) {
        int i12 = (i9 * i11) + i8;
        int i13 = 0;
        while (i13 < 8) {
            for (int i14 = 0; i14 < 8; i14++) {
                if ((bArr[i12 + i14] & 255) <= i10) {
                    c2698b.m12710u(i8 + i14, i9 + i13);
                }
            }
            i13++;
            i12 += i11;
        }
    }

    @Override // p141P5.AbstractC1975b
    /* JADX INFO: renamed from: a */
    public AbstractC1975b mo9405a(AbstractC1983j abstractC1983j) {
        return new C2709m(abstractC1983j);
    }

    @Override // p204W5.AbstractC2707k, p141P5.AbstractC1975b
    /* JADX INFO: renamed from: b */
    public C2698b mo9406b() {
        C2698b c2698b = this.f11393e;
        if (c2698b != null) {
            return c2698b;
        }
        AbstractC1983j abstractC1983jM9409e = m9409e();
        int iM9429d = abstractC1983jM9409e.m9429d();
        int iM9428a = abstractC1983jM9409e.m9428a();
        if (iM9429d < 40 || iM9428a < 40) {
            this.f11393e = super.mo9406b();
        } else {
            byte[] bArrMo9423b = abstractC1983jM9409e.mo9423b();
            int i8 = iM9429d >> 3;
            if ((iM9429d & 7) != 0) {
                i8++;
            }
            int i9 = i8;
            int i10 = iM9428a >> 3;
            if ((iM9428a & 7) != 0) {
                i10++;
            }
            int i11 = i10;
            int[][] iArrM12766i = m12766i(bArrMo9423b, i9, i11, iM9429d, iM9428a);
            C2698b c2698b2 = new C2698b(iM9429d, iM9428a);
            m12767j(bArrMo9423b, i9, i11, iM9429d, iM9428a, iArrM12766i, c2698b2);
            this.f11393e = c2698b2;
        }
        return this.f11393e;
    }
}
