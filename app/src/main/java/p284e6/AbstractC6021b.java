package p284e6;

import java.text.DecimalFormat;
import p141P5.C1981h;
import p204W5.C2701e;

/* JADX INFO: renamed from: e6.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC6021b {

    /* JADX INFO: renamed from: a */
    private static final byte[] f27084a = {53, 54, 43, 44, 45, 46, 47, 48, 37, 38};

    /* JADX INFO: renamed from: b */
    private static final byte[] f27085b = {55, 56, 57, 58, 59, 60, 49, 50, 51, 52};

    /* JADX INFO: renamed from: c */
    private static final byte[] f27086c = {39, 40, 41, 42, 31, 32};

    /* JADX INFO: renamed from: d */
    private static final byte[] f27087d = {33, 34, 35, 36, 25, 26, 27, 28, 29, 30, 19, 20, 21, 22, 23, 24, 13, 14, 15, 16, 17, 18, 7, 8, 9, 10, 11, 12, 1, 2};

    /* JADX INFO: renamed from: e */
    private static final byte[][] f27088e = {new byte[]{39, 40, 41, 42, 31, 32}, new byte[]{33, 34, 35, 36, 25, 26}, new byte[]{27, 28, 29, 30, 19, 20}, new byte[]{21, 22, 23, 24, 13, 14}, new byte[]{15, 16, 17, 18, 7, 8}, new byte[]{9, 10, 11, 12, 1, 2}};

    /* JADX INFO: renamed from: f */
    private static final String[] f27089f = {"\rABCDEFGHIJKLMNOPQRSTUVWXYZ\ufffa\u001c\u001d\u001e\ufffb ￼\"#$%&'()*+,-./0123456789:\ufff1\ufff2\ufff3\ufff4\ufff8", "`abcdefghijklmnopqrstuvwxyz\ufffa\u001c\u001d\u001e\ufffb{￼}~\u007f;<=>?[\\]^_ ,./:@!|￼\ufff5\ufff6￼\ufff0\ufff2\ufff3\ufff4\ufff7", "ÀÁÂÃÄÅÆÇÈÉÊËÌÍÎÏÐÑÒÓÔÕÖ×ØÙÚ\ufffa\u001c\u001d\u001e\ufffbÛÜÝÞßª¬±²³µ¹º¼½¾\u0080\u0081\u0082\u0083\u0084\u0085\u0086\u0087\u0088\u0089\ufff7 \ufff9\ufff3\ufff4\ufff8", "àáâãäåæçèéêëìíîïðñòóôõö÷øùú\ufffa\u001c\u001d\u001e\ufffbûüýþÿ¡¨«¯°´·¸»¿\u008a\u008b\u008c\u008d\u008e\u008f\u0090\u0091\u0092\u0093\u0094\ufff7 \ufff2\ufff9\ufff4\ufff8", "\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\ufffa￼￼\u001b\ufffb\u001c\u001d\u001e\u001f\u009f ¢£¤¥¦§©\u00ad®¶\u0095\u0096\u0097\u0098\u0099\u009a\u009b\u009c\u009d\u009e\ufff7 \ufff2\ufff3\ufff9\ufff8"};

    /* JADX INFO: renamed from: a */
    static C2701e m30398a(byte[] bArr, int i8) throws C1981h {
        String strM30405h;
        StringBuilder sb = new StringBuilder(144);
        if (i8 == 2 || i8 == 3) {
            if (i8 == 2) {
                int iM30403f = m30403f(bArr);
                int iM30404g = m30404g(bArr);
                if (iM30404g > 10) {
                    throw C1981h.m9421a();
                }
                strM30405h = new DecimalFormat("0000000000".substring(0, iM30404g)).format(iM30403f);
            } else {
                strM30405h = m30405h(bArr);
            }
            DecimalFormat decimalFormat = new DecimalFormat("000");
            String str = decimalFormat.format(m30400c(bArr));
            String str2 = decimalFormat.format(m30406i(bArr));
            sb.append(m30402e(bArr, 10, 84));
            if (sb.toString().startsWith("[)>\u001e01\u001d")) {
                sb.insert(9, strM30405h + (char) 29 + str + (char) 29 + str2 + (char) 29);
            } else {
                sb.insert(0, strM30405h + (char) 29 + str + (char) 29 + str2 + (char) 29);
            }
        } else if (i8 == 4) {
            sb.append(m30402e(bArr, 1, 93));
        } else if (i8 == 5) {
            sb.append(m30402e(bArr, 1, 77));
        }
        return new C2701e(bArr, sb.toString(), null, String.valueOf(i8));
    }

    /* JADX INFO: renamed from: b */
    private static int m30399b(int i8, byte[] bArr) {
        int i9 = i8 - 1;
        return ((1 << (5 - (i9 % 6))) & bArr[i9 / 6]) == 0 ? 0 : 1;
    }

    /* JADX INFO: renamed from: c */
    private static int m30400c(byte[] bArr) {
        return m30401d(bArr, f27084a);
    }

    /* JADX INFO: renamed from: d */
    private static int m30401d(byte[] bArr, byte[] bArr2) {
        int iM30399b = 0;
        for (int i8 = 0; i8 < bArr2.length; i8++) {
            iM30399b += m30399b(bArr2[i8], bArr) << ((bArr2.length - i8) - 1);
        }
        return iM30399b;
    }

    /* JADX INFO: renamed from: e */
    private static String m30402e(byte[] bArr, int i8, int i9) {
        StringBuilder sb = new StringBuilder();
        int i10 = i8;
        int i11 = -1;
        int i12 = 0;
        int i13 = 0;
        while (i10 < i8 + i9) {
            char cCharAt = f27089f[i12].charAt(bArr[i10]);
            switch (cCharAt) {
                case 65520:
                case 65521:
                case 65522:
                case 65523:
                case 65524:
                    i13 = i12;
                    i12 = cCharAt - 65520;
                    i11 = 1;
                    break;
                case 65525:
                    i11 = 2;
                    i13 = i12;
                    i12 = 0;
                    break;
                case 65526:
                    i11 = 3;
                    i13 = i12;
                    i12 = 0;
                    break;
                case 65527:
                    i11 = -1;
                    i12 = 0;
                    break;
                case 65528:
                    i11 = -1;
                    i12 = 1;
                    break;
                case 65529:
                    i11 = -1;
                    break;
                case 65530:
                default:
                    sb.append(cCharAt);
                    break;
                case 65531:
                    int i14 = (bArr[i10 + 1] << 24) + (bArr[i10 + 2] << 18) + (bArr[i10 + 3] << 12) + (bArr[i10 + 4] << 6);
                    i10 += 5;
                    sb.append(new DecimalFormat("000000000").format(i14 + bArr[i10]));
                    break;
            }
            int i15 = i11 - 1;
            if (i11 == 0) {
                i12 = i13;
            }
            i10++;
            i11 = i15;
        }
        while (sb.length() > 0 && sb.charAt(sb.length() - 1) == 65532) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: f */
    private static int m30403f(byte[] bArr) {
        return m30401d(bArr, f27087d);
    }

    /* JADX INFO: renamed from: g */
    private static int m30404g(byte[] bArr) {
        return m30401d(bArr, f27086c);
    }

    /* JADX INFO: renamed from: h */
    private static String m30405h(byte[] bArr) {
        byte[][] bArr2 = f27088e;
        StringBuilder sb = new StringBuilder(bArr2.length);
        for (byte[] bArr3 : bArr2) {
            sb.append(f27089f[0].charAt(m30401d(bArr, bArr3)));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: i */
    private static int m30406i(byte[] bArr) {
        return m30401d(bArr, f27085b);
    }
}
