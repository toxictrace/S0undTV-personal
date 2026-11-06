package p276d8;

import java.util.Arrays;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d8.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5912a {

    /* JADX INFO: renamed from: a */
    private static final byte[] f26401a;

    /* JADX INFO: renamed from: b */
    private static final byte[] f26402b;

    static {
        C5926h.a aVar = C5926h.f26436q;
        f26401a = aVar.m29798d("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/").m29789o();
        f26402b = aVar.m29798d("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_").m29789o();
    }

    /* JADX INFO: renamed from: a */
    public static final byte[] m29664a(String str) {
        int i8;
        char cCharAt;
        AbstractC6232n.m31003e(str, "<this>");
        int length = str.length();
        while (length > 0 && ((cCharAt = str.charAt(length - 1)) == '=' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == '\t')) {
            length--;
        }
        int i9 = (int) ((((long) length) * 6) / 8);
        byte[] bArr = new byte[i9];
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            char cCharAt2 = str.charAt(i13);
            if ('A' <= cCharAt2 && cCharAt2 < '[') {
                i8 = cCharAt2 - 'A';
            } else if ('a' <= cCharAt2 && cCharAt2 < '{') {
                i8 = cCharAt2 - 'G';
            } else if ('0' <= cCharAt2 && cCharAt2 < ':') {
                i8 = cCharAt2 + 4;
            } else if (cCharAt2 == '+' || cCharAt2 == '-') {
                i8 = 62;
            } else {
                if (cCharAt2 == '/' || cCharAt2 == '_') {
                    i8 = 63;
                } else if (cCharAt2 != '\n' && cCharAt2 != '\r' && cCharAt2 != ' ' && cCharAt2 != '\t') {
                    return null;
                }
            }
            i11 = (i11 << 6) | i8;
            i10++;
            if (i10 % 4 == 0) {
                bArr[i12] = (byte) (i11 >> 16);
                int i14 = i12 + 2;
                bArr[i12 + 1] = (byte) (i11 >> 8);
                i12 += 3;
                bArr[i14] = (byte) i11;
            }
        }
        int i15 = i10 % 4;
        if (i15 == 1) {
            return null;
        }
        if (i15 == 2) {
            bArr[i12] = (byte) ((i11 << 12) >> 16);
            i12++;
        } else if (i15 == 3) {
            int i16 = i11 << 6;
            int i17 = i12 + 1;
            bArr[i12] = (byte) (i16 >> 16);
            i12 += 2;
            bArr[i17] = (byte) (i16 >> 8);
        }
        if (i12 == i9) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i12);
        AbstractC6232n.m31002d(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    /* JADX INFO: renamed from: b */
    public static final String m29665b(byte[] bArr, boolean z8, byte[] bArr2) {
        AbstractC6232n.m31003e(bArr, "<this>");
        AbstractC6232n.m31003e(bArr2, "map");
        byte[] bArr3 = new byte[z8 ? ((bArr.length + 2) / 3) * 4 : ((bArr.length * 4) + 2) / 3];
        int length = bArr.length - (bArr.length % 3);
        int i8 = 0;
        int i9 = 0;
        while (i8 < length) {
            byte b9 = bArr[i8];
            int i10 = i8 + 2;
            byte b10 = bArr[i8 + 1];
            i8 += 3;
            byte b11 = bArr[i10];
            bArr3[i9] = bArr2[(b9 & 255) >> 2];
            bArr3[i9 + 1] = bArr2[((b9 & 3) << 4) | ((b10 & 255) >> 4)];
            int i11 = i9 + 3;
            bArr3[i9 + 2] = bArr2[((b10 & 15) << 2) | ((b11 & 255) >> 6)];
            i9 += 4;
            bArr3[i11] = bArr2[b11 & 63];
        }
        int length2 = bArr.length - length;
        if (length2 == 1) {
            byte b12 = bArr[i8];
            bArr3[i9] = bArr2[(b12 & 255) >> 2];
            int i12 = i9 + 2;
            bArr3[i9 + 1] = bArr2[(b12 & 3) << 4];
            if (z8) {
                bArr3[i12] = 61;
                bArr3[i9 + 3] = 61;
            }
        } else if (length2 == 2) {
            int i13 = i8 + 1;
            byte b13 = bArr[i8];
            byte b14 = bArr[i13];
            bArr3[i9] = bArr2[(b13 & 255) >> 2];
            int i14 = i9 + 2;
            bArr3[i9 + 1] = bArr2[((b13 & 3) << 4) | ((b14 & 255) >> 4)];
            int i15 = i9 + 3;
            bArr3[i14] = bArr2[(b14 & 15) << 2];
            if (z8) {
                bArr3[i15] = 61;
            }
        }
        return AbstractC5929i0.m29814c(bArr3);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ String m29666c(byte[] bArr, boolean z8, byte[] bArr2, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            bArr2 = f26401a;
        }
        return m29665b(bArr, z8, bArr2);
    }
}
