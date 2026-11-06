package p294f6;

import java.util.Arrays;
import java.util.Map;
import p141P5.C1977d;
import p141P5.C1981h;
import p141P5.C1986m;
import p141P5.C1990q;
import p141P5.C1992s;
import p141P5.EnumC1974a;
import p141P5.EnumC1991r;
import p204W5.C2697a;

/* JADX INFO: renamed from: f6.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6092g extends AbstractC6103r {

    /* JADX INFO: renamed from: c */
    private static final char[] f27249c = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".toCharArray();

    /* JADX INFO: renamed from: d */
    static final int[] f27250d;

    /* JADX INFO: renamed from: e */
    static final int f27251e;

    /* JADX INFO: renamed from: a */
    private final StringBuilder f27252a = new StringBuilder(20);

    /* JADX INFO: renamed from: b */
    private final int[] f27253b = new int[6];

    static {
        int[] iArr = {276, 328, 324, 322, 296, 292, 290, 336, 274, 266, 424, 420, 418, 404, 402, 394, 360, 356, 354, 308, 282, 344, 332, 326, 300, 278, 436, 434, 428, 422, 406, 410, 364, 358, 310, 314, 302, 468, 466, 458, 366, 374, 430, 294, 474, 470, 306, 350};
        f27250d = iArr;
        f27251e = iArr[47];
    }

    /* JADX INFO: renamed from: h */
    private static void m30668h(CharSequence charSequence) throws C1977d {
        int length = charSequence.length();
        m30669i(charSequence, length - 2, 20);
        m30669i(charSequence, length - 1, 15);
    }

    /* JADX INFO: renamed from: i */
    private static void m30669i(CharSequence charSequence, int i8, int i9) throws C1977d {
        int iIndexOf = 0;
        int i10 = 1;
        for (int i11 = i8 - 1; i11 >= 0; i11--) {
            iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(charSequence.charAt(i11)) * i10;
            i10++;
            if (i10 > i9) {
                i10 = 1;
            }
        }
        if (charSequence.charAt(i8) != f27249c[iIndexOf % 47]) {
            throw C1977d.m9417a();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:12:0x002c  */
    /* JADX INFO: renamed from: j */
    private static String m30670j(CharSequence charSequence) throws C1981h {
        int i8;
        char c9;
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        int i9 = 0;
        while (i9 < length) {
            char cCharAt = charSequence.charAt(i9);
            if (cCharAt >= 'a' && cCharAt <= 'd') {
                if (i9 >= length - 1) {
                    throw C1981h.m9421a();
                }
                i9++;
                char cCharAt2 = charSequence.charAt(i9);
                switch (cCharAt) {
                    case 'a':
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            throw C1981h.m9421a();
                        }
                        i8 = cCharAt2 - '@';
                        c9 = (char) i8;
                        sb.append(c9);
                        break;
                    case 'b':
                        if (cCharAt2 >= 'A' && cCharAt2 <= 'E') {
                            i8 = cCharAt2 - '&';
                        } else if (cCharAt2 >= 'F' && cCharAt2 <= 'J') {
                            i8 = cCharAt2 - 11;
                        } else if (cCharAt2 < 'K' || cCharAt2 > 'O') {
                            if (cCharAt2 >= 'P' && cCharAt2 <= 'T') {
                                i8 = cCharAt2 + '+';
                            } else if (cCharAt2 == 'U') {
                                c9 = 0;
                            } else if (cCharAt2 == 'V') {
                                c9 = '@';
                            } else if (cCharAt2 == 'W') {
                                c9 = '`';
                            } else {
                                if (cCharAt2 < 'X' || cCharAt2 > 'Z') {
                                    throw C1981h.m9421a();
                                }
                                c9 = 127;
                            }
                            sb.append(c9);
                        } else {
                            i8 = cCharAt2 + 16;
                        }
                        c9 = (char) i8;
                        sb.append(c9);
                        break;
                    case 'c':
                        if (cCharAt2 >= 'A' && cCharAt2 <= 'O') {
                            i8 = cCharAt2 - ' ';
                            c9 = (char) i8;
                        } else {
                            if (cCharAt2 != 'Z') {
                                throw C1981h.m9421a();
                            }
                            c9 = ':';
                        }
                        sb.append(c9);
                        break;
                    case 'd':
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            throw C1981h.m9421a();
                        }
                        i8 = cCharAt2 + ' ';
                        c9 = (char) i8;
                        sb.append(c9);
                        break;
                    default:
                        c9 = 0;
                        sb.append(c9);
                        break;
                }
            } else {
                sb.append(cCharAt);
            }
            i9++;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: k */
    private int[] m30671k(C2697a c2697a) throws C1986m {
        int iM12687o = c2697a.m12687o();
        int iM12685j = c2697a.m12685j(0);
        Arrays.fill(this.f27253b, 0);
        int[] iArr = this.f27253b;
        int length = iArr.length;
        boolean z8 = false;
        int i8 = 0;
        int i9 = iM12685j;
        while (iM12685j < iM12687o) {
            if (c2697a.m12683h(iM12685j) != z8) {
                iArr[i8] = iArr[i8] + 1;
            } else {
                if (i8 != length - 1) {
                    i8++;
                } else {
                    if (m30673m(iArr) == f27251e) {
                        return new int[]{i9, iM12685j};
                    }
                    i9 += iArr[0] + iArr[1];
                    int i10 = i8 - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i10);
                    iArr[i10] = 0;
                    iArr[i8] = 0;
                    i8--;
                }
                iArr[i8] = 1;
                z8 = !z8;
            }
            iM12685j++;
        }
        throw C1986m.m9436a();
    }

    /* JADX INFO: renamed from: l */
    private static char m30672l(int i8) throws C1986m {
        int i9 = 0;
        while (true) {
            int[] iArr = f27250d;
            if (i9 >= iArr.length) {
                throw C1986m.m9436a();
            }
            if (iArr[i9] == i8) {
                return f27249c[i9];
            }
            i9++;
        }
    }

    /* JADX INFO: renamed from: m */
    private static int m30673m(int[] iArr) {
        int i8 = 0;
        for (int i9 : iArr) {
            i8 += i9;
        }
        int length = iArr.length;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            int iRound = Math.round((iArr[i11] * 9.0f) / i8);
            if (iRound < 1 || iRound > 4) {
                return -1;
            }
            if ((i11 & 1) == 0) {
                for (int i12 = 0; i12 < iRound; i12++) {
                    i10 = (i10 << 1) | 1;
                }
            } else {
                i10 <<= iRound;
            }
        }
        return i10;
    }

    @Override // p294f6.AbstractC6103r
    /* JADX INFO: renamed from: c */
    public C1990q mo30644c(int i8, C2697a c2697a, Map map) throws C1986m, C1977d {
        int[] iArrM30671k = m30671k(c2697a);
        int iM12685j = c2697a.m12685j(iArrM30671k[1]);
        int iM12687o = c2697a.m12687o();
        int[] iArr = this.f27253b;
        Arrays.fill(iArr, 0);
        StringBuilder sb = this.f27252a;
        sb.setLength(0);
        while (true) {
            AbstractC6103r.m30690f(c2697a, iM12685j, iArr);
            int iM30673m = m30673m(iArr);
            if (iM30673m < 0) {
                throw C1986m.m9436a();
            }
            char cM30672l = m30672l(iM30673m);
            sb.append(cM30672l);
            int i9 = iM12685j;
            for (int i10 : iArr) {
                i9 += i10;
            }
            int iM12685j2 = c2697a.m12685j(i9);
            if (cM30672l == '*') {
                sb.deleteCharAt(sb.length() - 1);
                int i11 = 0;
                for (int i12 : iArr) {
                    i11 += i12;
                }
                if (iM12685j2 == iM12687o || !c2697a.m12683h(iM12685j2)) {
                    throw C1986m.m9436a();
                }
                if (sb.length() < 2) {
                    throw C1986m.m9436a();
                }
                m30668h(sb);
                sb.setLength(sb.length() - 2);
                float f9 = i8;
                C1990q c1990q = new C1990q(m30670j(sb), null, new C1992s[]{new C1992s((iArrM30671k[1] + iArrM30671k[0]) / 2.0f, f9), new C1992s(iM12685j + (i11 / 2.0f), f9)}, EnumC1974a.CODE_93);
                c1990q.m9445h(EnumC1991r.SYMBOLOGY_IDENTIFIER, "]G0");
                return c1990q;
            }
            iM12685j = iM12685j2;
        }
    }
}
