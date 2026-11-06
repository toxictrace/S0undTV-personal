package p294f6;

import java.util.Arrays;
import java.util.Map;
import org.joda.time.DateTimeConstants;
import p141P5.C1977d;
import p141P5.C1981h;
import p141P5.C1986m;
import p141P5.C1990q;
import p141P5.C1992s;
import p141P5.EnumC1974a;
import p141P5.EnumC1991r;
import p204W5.C2697a;

/* JADX INFO: renamed from: f6.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6090e extends AbstractC6103r {

    /* JADX INFO: renamed from: e */
    static final int[] f27244e = {52, 289, 97, 352, 49, 304, 112, 37, 292, 100, 265, 73, 328, 25, 280, 88, 13, 268, 76, 28, 259, 67, 322, 19, 274, 82, 7, 262, 70, 22, 385, 193, 448, 145, 400, 208, 133, 388, 196, DateTimeConstants.HOURS_PER_WEEK, 162, 138, 42};

    /* JADX INFO: renamed from: a */
    private final boolean f27245a;

    /* JADX INFO: renamed from: b */
    private final boolean f27246b;

    /* JADX INFO: renamed from: c */
    private final StringBuilder f27247c;

    /* JADX INFO: renamed from: d */
    private final int[] f27248d;

    public C6090e() {
        this(false);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    /* JADX INFO: renamed from: h */
    private static String m30662h(CharSequence charSequence) throws C1981h {
        int i8;
        char c9;
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        int i9 = 0;
        while (i9 < length) {
            char cCharAt = charSequence.charAt(i9);
            if (cCharAt == '+' || cCharAt == '$' || cCharAt == '%' || cCharAt == '/') {
                i9++;
                char cCharAt2 = charSequence.charAt(i9);
                if (cCharAt != '$') {
                    if (cCharAt != '%') {
                        if (cCharAt != '+') {
                            if (cCharAt != '/') {
                                c9 = 0;
                            } else if (cCharAt2 >= 'A' && cCharAt2 <= 'O') {
                                i8 = cCharAt2 - ' ';
                            } else {
                                if (cCharAt2 != 'Z') {
                                    throw C1981h.m9421a();
                                }
                                c9 = ':';
                            }
                        } else {
                            if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                                throw C1981h.m9421a();
                            }
                            i8 = cCharAt2 + ' ';
                        }
                    } else if (cCharAt2 >= 'A' && cCharAt2 <= 'E') {
                        i8 = cCharAt2 - '&';
                    } else if (cCharAt2 >= 'F' && cCharAt2 <= 'J') {
                        i8 = cCharAt2 - 11;
                    } else if (cCharAt2 >= 'K' && cCharAt2 <= 'O') {
                        i8 = cCharAt2 + 16;
                    } else if (cCharAt2 >= 'P' && cCharAt2 <= 'T') {
                        i8 = cCharAt2 + '+';
                    } else if (cCharAt2 == 'U') {
                        c9 = 0;
                    } else if (cCharAt2 == 'V') {
                        c9 = '@';
                    } else if (cCharAt2 == 'W') {
                        c9 = '`';
                    } else {
                        if (cCharAt2 != 'X' && cCharAt2 != 'Y' && cCharAt2 != 'Z') {
                            throw C1981h.m9421a();
                        }
                        c9 = 127;
                    }
                    sb.append(c9);
                } else {
                    if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                        throw C1981h.m9421a();
                    }
                    i8 = cCharAt2 - '@';
                }
                c9 = (char) i8;
                sb.append(c9);
            } else {
                sb.append(cCharAt);
            }
            i9++;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: i */
    private static int[] m30663i(C2697a c2697a, int[] iArr) throws C1986m {
        int iM12687o = c2697a.m12687o();
        int iM12685j = c2697a.m12685j(0);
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
                    if (m30665k(iArr) == 148 && c2697a.m12689q(Math.max(0, i9 - ((iM12685j - i9) / 2)), i9, false)) {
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

    /* JADX INFO: renamed from: j */
    private static char m30664j(int i8) throws C1986m {
        int i9 = 0;
        while (true) {
            int[] iArr = f27244e;
            if (i9 >= iArr.length) {
                if (i8 == 148) {
                    return '*';
                }
                throw C1986m.m9436a();
            }
            if (iArr[i9] == i8) {
                return "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(i9);
            }
            i9++;
        }
    }

    /* JADX INFO: renamed from: k */
    private static int m30665k(int[] iArr) {
        int length = iArr.length;
        int i8 = 0;
        while (true) {
            int i9 = Integer.MAX_VALUE;
            for (int i10 : iArr) {
                if (i10 < i9 && i10 > i8) {
                    i9 = i10;
                }
            }
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            for (int i14 = 0; i14 < length; i14++) {
                int i15 = iArr[i14];
                if (i15 > i9) {
                    i12 |= 1 << ((length - 1) - i14);
                    i11++;
                    i13 += i15;
                }
            }
            if (i11 == 3) {
                for (int i16 = 0; i16 < length && i11 > 0; i16++) {
                    int i17 = iArr[i16];
                    if (i17 > i9) {
                        i11--;
                        if (i17 * 2 >= i13) {
                            return -1;
                        }
                    }
                }
                return i12;
            }
            if (i11 <= 3) {
                return -1;
            }
            i8 = i9;
        }
    }

    @Override // p294f6.AbstractC6103r
    /* JADX INFO: renamed from: c */
    public C1990q mo30644c(int i8, C2697a c2697a, Map map) throws C1986m, C1977d {
        int[] iArr = this.f27248d;
        Arrays.fill(iArr, 0);
        StringBuilder sb = this.f27247c;
        sb.setLength(0);
        int[] iArrM30663i = m30663i(c2697a, iArr);
        int iM12685j = c2697a.m12685j(iArrM30663i[1]);
        int iM12687o = c2697a.m12687o();
        while (true) {
            AbstractC6103r.m30690f(c2697a, iM12685j, iArr);
            int iM30665k = m30665k(iArr);
            if (iM30665k < 0) {
                throw C1986m.m9436a();
            }
            char cM30664j = m30664j(iM30665k);
            sb.append(cM30664j);
            int i9 = iM12685j;
            for (int i10 : iArr) {
                i9 += i10;
            }
            int iM12685j2 = c2697a.m12685j(i9);
            if (cM30664j == '*') {
                sb.setLength(sb.length() - 1);
                int i11 = 0;
                for (int i12 : iArr) {
                    i11 += i12;
                }
                int i13 = (iM12685j2 - iM12685j) - i11;
                if (iM12685j2 != iM12687o && i13 * 2 < i11) {
                    throw C1986m.m9436a();
                }
                if (this.f27245a) {
                    int length = sb.length() - 1;
                    int iIndexOf = 0;
                    for (int i14 = 0; i14 < length; i14++) {
                        iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(this.f27247c.charAt(i14));
                    }
                    if (sb.charAt(length) != "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(iIndexOf % 43)) {
                        throw C1977d.m9417a();
                    }
                    sb.setLength(length);
                }
                if (sb.length() == 0) {
                    throw C1986m.m9436a();
                }
                float f9 = i8;
                C1990q c1990q = new C1990q(this.f27246b ? m30662h(sb) : sb.toString(), null, new C1992s[]{new C1992s((iArrM30663i[1] + iArrM30663i[0]) / 2.0f, f9), new C1992s(iM12685j + (i11 / 2.0f), f9)}, EnumC1974a.CODE_39);
                c1990q.m9445h(EnumC1991r.SYMBOLOGY_IDENTIFIER, "]A0");
                return c1990q;
            }
            iM12685j = iM12685j2;
        }
    }

    public C6090e(boolean z8) {
        this(z8, false);
    }

    public C6090e(boolean z8, boolean z9) {
        this.f27245a = z8;
        this.f27246b = z9;
        this.f27247c = new StringBuilder(20);
        this.f27248d = new int[9];
    }
}
