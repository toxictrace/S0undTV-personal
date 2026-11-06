package p379o7;

import p305g7.AbstractC6232n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: o7.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6827x extends AbstractC6826w {
    /* JADX WARN: Code duplicated, block: B:106:0x0121  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c5  */
    /* JADX INFO: renamed from: q */
    private static final boolean m32614q(String str) {
        char c9;
        boolean z8;
        boolean z9;
        int i8;
        boolean z10;
        String str2;
        boolean z11;
        boolean z12 = true;
        int length = str.length() - 1;
        int i9 = 0;
        while (true) {
            c9 = ' ';
            if (i9 > length || str.charAt(i9) > ' ') {
                break;
            }
            i9++;
        }
        if (i9 > length) {
            return false;
        }
        while (length > i9 && str.charAt(length) <= ' ') {
            length--;
        }
        if (str.charAt(i9) == '+' || str.charAt(i9) == '-') {
            i9++;
        }
        if (i9 > length) {
            return false;
        }
        if (str.charAt(i9) != '0') {
            z8 = true;
            z9 = false;
        } else {
            int i10 = i9 + 1;
            if (i10 > length) {
                return true;
            }
            if ((str.charAt(i10) | ' ') == 120) {
                int i11 = i9 + 2;
                int i12 = i11;
                while (true) {
                    if (i12 > length) {
                        z8 = z12;
                        break;
                    }
                    char cCharAt = str.charAt(i12);
                    z8 = z12;
                    if (((cCharAt - '0') & 65535) >= 10 && (((cCharAt | ' ') - 97) & 65535) >= 6) {
                        break;
                    }
                    i12++;
                    z12 = z8;
                }
                boolean z13 = i11 != i12 ? z8 : false;
                if (i12 <= length) {
                    if (str.charAt(i12) == '.') {
                        int i13 = i12 + 1;
                        int i14 = i13;
                        while (i14 <= length) {
                            char cCharAt2 = str.charAt(i14);
                            char c10 = c9;
                            if (((cCharAt2 - '0') & 65535) >= 10 && (((cCharAt2 | ' ') - 97) & 65535) >= 6) {
                                break;
                            }
                            i14++;
                            c9 = c10;
                        }
                        z11 = i13 != i14 ? z8 : false;
                        i12 = i14;
                    } else {
                        z11 = false;
                    }
                    if (z13 || z11) {
                        i9 = i12;
                    }
                    if (i9 != -1 || i9 > length) {
                        return false;
                    }
                    z9 = z8;
                }
                i9 = -1;
                if (i9 != -1) {
                }
                return false;
            }
            z8 = true;
            z9 = false;
        }
        if (!z9) {
            int i15 = i9;
            while (i15 <= length && ((str.charAt(i15) - '0') & 65535) < 10) {
                i15++;
            }
            boolean z14 = i9 != i15 ? z8 : false;
            if (i15 > length) {
                i9 = i15;
            } else {
                if (str.charAt(i15) == '.') {
                    int i16 = i15 + 1;
                    i8 = i16;
                    while (i8 <= length && ((str.charAt(i8) - '0') & 65535) < 10) {
                        i8++;
                    }
                    if (i16 != i8) {
                        z10 = z8;
                    }
                    if (!z14 || z10) {
                        i9 = i8;
                    } else {
                        if (length == i8 + 2) {
                            str2 = "NaN";
                        } else {
                            str2 = length == i8 + 7 ? "Infinity" : null;
                        }
                        i9 = (str2 != null && AbstractC6801C.m32536b0(str, str2, i8, false) == i8) ? length + 1 : -1;
                    }
                } else {
                    i8 = i15;
                }
                z10 = false;
                if (z14) {
                    i9 = i8;
                } else {
                    i9 = i8;
                }
            }
            if (i9 == -1) {
                return false;
            }
            if (i9 > length) {
                return z8;
            }
        }
        int i17 = i9 + 1;
        int iCharAt = str.charAt(i9) | ' ';
        if (iCharAt != (z9 ? 112 : 101)) {
            if (z9 || (!(iCharAt == 102 || iCharAt == 100) || i17 <= length)) {
                return false;
            }
            return z8;
        }
        if (i17 > length) {
            return false;
        }
        if ((str.charAt(i17) == '+' || str.charAt(i17) == '-') && (i17 = i9 + 2) > length) {
            return false;
        }
        while (i17 <= length && ((str.charAt(i17) - '0') & 65535) < 10) {
            i17++;
        }
        if (i17 > length) {
            return z8;
        }
        if (i17 != length) {
            return false;
        }
        int iCharAt2 = str.charAt(i17) | ' ';
        if (iCharAt2 == 102 || iCharAt2 == 100) {
            return z8;
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public static Double m32615r(String str) {
        AbstractC6232n.m31003e(str, "<this>");
        try {
            if (m32614q(str)) {
                return Double.valueOf(Double.parseDouble(str));
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }
}
