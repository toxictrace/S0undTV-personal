package p406r6;

/* JADX INFO: renamed from: r6.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC7149d {
    /* JADX INFO: renamed from: a */
    static int m33708a(C7147b c7147b) {
        return m33709b(c7147b, true) + m33709b(c7147b, false);
    }

    /* JADX INFO: renamed from: b */
    private static int m33709b(C7147b c7147b, boolean z8) {
        int iM33682d = z8 ? c7147b.m33682d() : c7147b.m33683e();
        int iM33683e = z8 ? c7147b.m33683e() : c7147b.m33682d();
        byte[][] bArrM33681c = c7147b.m33681c();
        int i8 = 0;
        for (int i9 = 0; i9 < iM33682d; i9++) {
            byte b9 = -1;
            int i10 = 0;
            for (int i11 = 0; i11 < iM33683e; i11++) {
                byte b10 = z8 ? bArrM33681c[i9][i11] : bArrM33681c[i11][i9];
                if (b10 == b9) {
                    i10++;
                } else {
                    if (i10 >= 5) {
                        i8 += i10 - 2;
                    }
                    i10 = 1;
                    b9 = b10;
                }
            }
            if (i10 >= 5) {
                i8 += i10 - 2;
            }
        }
        return i8;
    }

    /* JADX INFO: renamed from: c */
    static int m33710c(C7147b c7147b) {
        byte[][] bArrM33681c = c7147b.m33681c();
        int iM33683e = c7147b.m33683e();
        int iM33682d = c7147b.m33682d();
        int i8 = 0;
        for (int i9 = 0; i9 < iM33682d - 1; i9++) {
            byte[] bArr = bArrM33681c[i9];
            int i10 = 0;
            while (i10 < iM33683e - 1) {
                byte b9 = bArr[i10];
                int i11 = i10 + 1;
                if (b9 == bArr[i11]) {
                    byte[] bArr2 = bArrM33681c[i9 + 1];
                    if (b9 == bArr2[i10] && b9 == bArr2[i11]) {
                        i8++;
                    }
                }
                i10 = i11;
            }
        }
        return i8 * 3;
    }

    /* JADX INFO: renamed from: d */
    static int m33711d(C7147b c7147b) {
        byte[][] bArrM33681c = c7147b.m33681c();
        int iM33683e = c7147b.m33683e();
        int iM33682d = c7147b.m33682d();
        int i8 = 0;
        for (int i9 = 0; i9 < iM33682d; i9++) {
            for (int i10 = 0; i10 < iM33683e; i10++) {
                byte[] bArr = bArrM33681c[i9];
                int i11 = i10 + 6;
                if (i11 < iM33683e && bArr[i10] == 1 && bArr[i10 + 1] == 0 && bArr[i10 + 2] == 1 && bArr[i10 + 3] == 1 && bArr[i10 + 4] == 1 && bArr[i10 + 5] == 0 && bArr[i11] == 1 && (m33714g(bArr, i10 - 4, i10) || m33714g(bArr, i10 + 7, i10 + 11))) {
                    i8++;
                }
                int i12 = i9 + 6;
                if (i12 < iM33682d && bArrM33681c[i9][i10] == 1 && bArrM33681c[i9 + 1][i10] == 0 && bArrM33681c[i9 + 2][i10] == 1 && bArrM33681c[i9 + 3][i10] == 1 && bArrM33681c[i9 + 4][i10] == 1 && bArrM33681c[i9 + 5][i10] == 0 && bArrM33681c[i12][i10] == 1 && (m33715h(bArrM33681c, i10, i9 - 4, i9) || m33715h(bArrM33681c, i10, i9 + 7, i9 + 11))) {
                    i8++;
                }
            }
        }
        return i8 * 40;
    }

    /* JADX INFO: renamed from: e */
    static int m33712e(C7147b c7147b) {
        byte[][] bArrM33681c = c7147b.m33681c();
        int iM33683e = c7147b.m33683e();
        int iM33682d = c7147b.m33682d();
        int i8 = 0;
        for (int i9 = 0; i9 < iM33682d; i9++) {
            byte[] bArr = bArrM33681c[i9];
            for (int i10 = 0; i10 < iM33683e; i10++) {
                if (bArr[i10] == 1) {
                    i8++;
                }
            }
        }
        int iM33682d2 = c7147b.m33682d() * c7147b.m33683e();
        return ((Math.abs((i8 * 2) - iM33682d2) * 10) / iM33682d2) * 10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:16:0x0043 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[RETURN] */
    /* JADX INFO: renamed from: f */
    static boolean m33713f(int i8, int i9, int i10) {
        int i11;
        int i12;
        switch (i8) {
            case 0:
                i10 += i9;
                i11 = i10 & 1;
                if (i11 == 0) {
                    return true;
                }
                return false;
            case 1:
                i11 = i10 & 1;
                if (i11 == 0) {
                    return true;
                }
                return false;
            case 2:
                i11 = i9 % 3;
                if (i11 == 0) {
                    return true;
                }
                return false;
            case 3:
                i11 = (i10 + i9) % 3;
                if (i11 == 0) {
                    return true;
                }
                return false;
            case 4:
                i10 /= 2;
                i9 /= 3;
                i10 += i9;
                i11 = i10 & 1;
                if (i11 == 0) {
                    return true;
                }
                return false;
            case 5:
                int i13 = i10 * i9;
                i11 = (i13 & 1) + (i13 % 3);
                if (i11 == 0) {
                    return true;
                }
                return false;
            case 6:
                int i14 = i10 * i9;
                i12 = (i14 & 1) + (i14 % 3);
                i11 = i12 & 1;
                if (i11 == 0) {
                    return true;
                }
                return false;
            case 7:
                i12 = ((i10 * i9) % 3) + ((i10 + i9) & 1);
                i11 = i12 & 1;
                if (i11 == 0) {
                    return true;
                }
                return false;
            default:
                throw new IllegalArgumentException("Invalid mask pattern: " + i8);
        }
    }

    /* JADX INFO: renamed from: g */
    private static boolean m33714g(byte[] bArr, int i8, int i9) {
        if (i8 < 0 || bArr.length < i9) {
            return false;
        }
        while (i8 < i9) {
            if (bArr[i8] == 1) {
                return false;
            }
            i8++;
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    private static boolean m33715h(byte[][] bArr, int i8, int i9, int i10) {
        if (i9 < 0 || bArr.length < i10) {
            return false;
        }
        while (i9 < i10) {
            if (bArr[i9][i8] == 1) {
                return false;
            }
            i9++;
        }
        return true;
    }
}
