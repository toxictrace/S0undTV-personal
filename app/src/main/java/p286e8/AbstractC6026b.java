package p286e8;

import p160R6.C2267A;
import p276d8.C5920e;
import p276d8.C5926h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: e8.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6026b {

    /* JADX INFO: renamed from: a */
    private static final char[] f27093a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final int m30423b(byte[] bArr, int i8) {
        byte b9;
        int i9;
        int length = bArr.length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length) {
            byte b10 = bArr[i10];
            if (b10 >= 0) {
                int i13 = i12 + 1;
                if (i12 == i8) {
                    break;
                }
                if ((b10 != 10 && b10 != 13 && ((b10 >= 0 && b10 < 32) || (127 <= b10 && b10 < 160))) || b10 == 65533) {
                    return -1;
                }
                i11 += b10 < 65536 ? 1 : 2;
                i10++;
                while (true) {
                    i12 = i13;
                    if (i10 >= length || (b9 = bArr[i10]) < 0) {
                        break;
                    }
                    i10++;
                    i13 = i12 + 1;
                    if (i12 == i8) {
                        return i11;
                    }
                    if ((b9 != 10 && b9 != 13 && ((b9 >= 0 && b9 < 32) || (127 <= b9 && b9 < 160))) || b9 == 65533) {
                        return -1;
                    }
                    i11 += b9 < 65536 ? 1 : 2;
                }
                C2267A c2267a = C2267A.f9604a;
            } else if ((b10 >> 5) == -2) {
                int i14 = i10 + 1;
                if (length <= i14) {
                    if (i12 == i8) {
                        break;
                    }
                    return -1;
                }
                byte b11 = bArr[i14];
                if ((b11 & 192) != 128) {
                    if (i12 == i8) {
                        break;
                    }
                    return -1;
                }
                int i15 = (b10 << 6) ^ (b11 ^ 3968);
                if (i15 < 128) {
                    if (i12 == i8) {
                        break;
                    }
                    return -1;
                }
                int i16 = i12 + 1;
                if (i12 == i8) {
                    break;
                }
                if ((i15 != 10 && i15 != 13 && ((i15 >= 0 && i15 < 32) || (127 <= i15 && i15 < 160))) || i15 == 65533) {
                    return -1;
                }
                i11 += i15 < 65536 ? 1 : 2;
                C2267A c2267a2 = C2267A.f9604a;
                i10 += 2;
                i12 = i16;
            } else if ((b10 >> 4) == -2) {
                int i17 = i10 + 2;
                if (length <= i17) {
                    if (i12 == i8) {
                        break;
                    }
                    return -1;
                }
                byte b12 = bArr[i10 + 1];
                if ((b12 & 192) != 128) {
                    if (i12 == i8) {
                        break;
                    }
                    return -1;
                }
                byte b13 = bArr[i17];
                if ((b13 & 192) != 128) {
                    if (i12 == i8) {
                        break;
                    }
                    return -1;
                }
                int i18 = (b10 << 12) ^ ((b13 ^ (-123008)) ^ (b12 << 6));
                if (i18 < 2048) {
                    if (i12 == i8) {
                        break;
                    }
                    return -1;
                }
                if (55296 <= i18 && i18 < 57344) {
                    if (i12 == i8) {
                        break;
                    }
                    return -1;
                }
                i9 = i12 + 1;
                if (i12 == i8) {
                    break;
                }
                if ((i18 != 10 && i18 != 13 && ((i18 >= 0 && i18 < 32) || (127 <= i18 && i18 < 160))) || i18 == 65533) {
                    return -1;
                }
                i11 += i18 < 65536 ? 1 : 2;
                C2267A c2267a3 = C2267A.f9604a;
                i10 += 3;
                i12 = i9;
            } else {
                if ((b10 >> 3) != -2) {
                    if (i12 == i8) {
                        break;
                    }
                    return -1;
                }
                int i19 = i10 + 3;
                if (length <= i19) {
                    if (i12 == i8) {
                        break;
                    }
                    return -1;
                }
                byte b14 = bArr[i10 + 1];
                if ((b14 & 192) != 128) {
                    if (i12 == i8) {
                        break;
                    }
                    return -1;
                }
                byte b15 = bArr[i10 + 2];
                if ((b15 & 192) != 128) {
                    if (i12 == i8) {
                        break;
                    }
                    return -1;
                }
                byte b16 = bArr[i19];
                if ((b16 & 192) != 128) {
                    if (i12 == i8) {
                        break;
                    }
                    return -1;
                }
                int i20 = (b10 << 18) ^ (((b16 ^ 3678080) ^ (b15 << 6)) ^ (b14 << 12));
                if (i20 > 1114111) {
                    if (i12 == i8) {
                        break;
                    }
                    return -1;
                }
                if (55296 <= i20 && i20 < 57344) {
                    if (i12 == i8) {
                        break;
                    }
                    return -1;
                }
                if (i20 < 65536) {
                    if (i12 == i8) {
                        break;
                    }
                    return -1;
                }
                i9 = i12 + 1;
                if (i12 == i8) {
                    break;
                }
                if ((i20 != 10 && i20 != 13 && ((i20 >= 0 && i20 < 32) || (127 <= i20 && i20 < 160))) || i20 == 65533) {
                    return -1;
                }
                i11 += i20 < 65536 ? 1 : 2;
                C2267A c2267a4 = C2267A.f9604a;
                i10 += 4;
                i12 = i9;
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: c */
    public static final void m30424c(C5926h c5926h, C5920e c5920e, int i8, int i9) {
        AbstractC6232n.m31003e(c5926h, "<this>");
        AbstractC6232n.m31003e(c5920e, "buffer");
        c5920e.write(c5926h.m29789o(), i8, i9);
    }

    /* JADX INFO: renamed from: d */
    public static final char[] m30425d() {
        return f27093a;
    }
}
