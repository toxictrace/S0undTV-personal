package p342k6;

import java.math.BigInteger;
import java.util.Arrays;
import p141P5.C1981h;
import p204W5.C2701e;
import p204W5.C2706j;
import p333j6.C6498c;

/* JADX INFO: renamed from: k6.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC6543e {

    /* JADX INFO: renamed from: a */
    private static final char[] f28827a = ";<>@[\\]_`~!\r\t,:\n-.$/\"|*()?{}'".toCharArray();

    /* JADX INFO: renamed from: b */
    private static final char[] f28828b = "0123456789&\r\t,:#-.$/+%*=^".toCharArray();

    /* JADX INFO: renamed from: c */
    private static final BigInteger[] f28829c;

    /* JADX INFO: renamed from: k6.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private enum a {
        ALPHA,
        LOWER,
        MIXED,
        PUNCT,
        ALPHA_SHIFT,
        PUNCT_SHIFT
    }

    static {
        BigInteger[] bigIntegerArr = new BigInteger[16];
        f28829c = bigIntegerArr;
        bigIntegerArr[0] = BigInteger.ONE;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        bigIntegerArr[1] = bigIntegerValueOf;
        int i8 = 2;
        while (true) {
            BigInteger[] bigIntegerArr2 = f28829c;
            if (i8 >= bigIntegerArr2.length) {
                return;
            }
            bigIntegerArr2[i8] = bigIntegerArr2[i8 - 1].multiply(bigIntegerValueOf);
            i8++;
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m31951a(int i8, int[] iArr, int i9, C2706j c2706j) throws C1981h {
        int i10;
        int i11;
        boolean z8 = false;
        while (i9 < iArr[0] && !z8) {
            while (true) {
                i10 = iArr[0];
                if (i9 >= i10 || iArr[i9] != 927) {
                    break;
                }
                c2706j.m12759f(iArr[i9 + 1]);
                i9 += 2;
            }
            if (i9 >= i10 || iArr[i9] >= 900) {
                z8 = true;
            } else {
                long j8 = 0;
                int i12 = 0;
                while (true) {
                    i11 = i9 + 1;
                    j8 = (j8 * 900) + ((long) iArr[i9]);
                    i12++;
                    if (i12 >= 5 || i11 >= iArr[0] || iArr[i11] >= 900) {
                        break;
                    }
                    i9 = i11;
                }
                if (i12 != 5 || (i8 != 924 && (i11 >= iArr[0] || iArr[i11] >= 900))) {
                    i11 -= i12;
                    while (i11 < iArr[0] && !z8) {
                        int i13 = i11 + 1;
                        int i14 = iArr[i11];
                        if (i14 < 900) {
                            c2706j.m12754a((byte) i14);
                            i11 = i13;
                        } else if (i14 == 927) {
                            i11 += 2;
                            c2706j.m12759f(iArr[i13]);
                        } else {
                            z8 = true;
                        }
                    }
                } else {
                    for (int i15 = 0; i15 < 6; i15++) {
                        c2706j.m12754a((byte) (j8 >> ((5 - i15) * 8)));
                    }
                }
                i9 = i11;
            }
        }
        return i9;
    }

    /* JADX INFO: renamed from: b */
    static C2701e m31952b(int[] iArr, String str) throws C1981h {
        C2706j c2706j = new C2706j(iArr.length * 2);
        int iM31957g = m31957g(iArr, 1, c2706j);
        C6498c c6498c = new C6498c();
        while (iM31957g < iArr[0]) {
            int i8 = iM31957g + 1;
            int i9 = iArr[iM31957g];
            if (i9 != 913) {
                switch (i9) {
                    case 900:
                        iM31957g = m31957g(iArr, i8, c2706j);
                        continue;
                    case 901:
                        break;
                    case 902:
                        iM31957g = m31956f(iArr, i8, c2706j);
                        continue;
                    default:
                        switch (i9) {
                            case 922:
                            case 923:
                                throw C1981h.m9421a();
                            case 924:
                                break;
                            case 925:
                                iM31957g += 2;
                                continue;
                            case 926:
                                iM31957g += 3;
                                continue;
                            case 927:
                                iM31957g += 2;
                                c2706j.m12759f(iArr[i8]);
                                continue;
                            case 928:
                                iM31957g = m31954d(iArr, i8, c6498c);
                                continue;
                            default:
                                iM31957g = m31957g(iArr, iM31957g, c2706j);
                                continue;
                        }
                        break;
                }
                iM31957g = m31951a(i9, iArr, i8, c2706j);
            } else {
                iM31957g += 2;
                c2706j.m12755b((char) iArr[i8]);
            }
        }
        if (c2706j.m12760h() && c6498c.m31823a() == null) {
            throw C1981h.m9421a();
        }
        C2701e c2701e = new C2701e(null, c2706j.toString(), null, str);
        c2701e.m12739p(c6498c);
        return c2701e;
    }

    /* JADX INFO: renamed from: c */
    private static String m31953c(int[] iArr, int i8) throws C1981h {
        BigInteger bigIntegerAdd = BigInteger.ZERO;
        for (int i9 = 0; i9 < i8; i9++) {
            bigIntegerAdd = bigIntegerAdd.add(f28829c[(i8 - i9) - 1].multiply(BigInteger.valueOf(iArr[i9])));
        }
        String string = bigIntegerAdd.toString();
        if (string.charAt(0) == '1') {
            return string.substring(1);
        }
        throw C1981h.m9421a();
    }

    /* JADX INFO: renamed from: d */
    static int m31954d(int[] iArr, int i8, C6498c c6498c) throws C1981h {
        int i9;
        if (i8 + 2 > iArr[0]) {
            throw C1981h.m9421a();
        }
        int[] iArr2 = new int[2];
        int i10 = 0;
        while (i10 < 2) {
            iArr2[i10] = iArr[i8];
            i10++;
            i8++;
        }
        String strM31953c = m31953c(iArr2, 2);
        if (strM31953c.isEmpty()) {
            c6498c.m31833k(0);
        } else {
            try {
                c6498c.m31833k(Integer.parseInt(strM31953c));
            } catch (NumberFormatException unused) {
                throw C1981h.m9421a();
            }
        }
        StringBuilder sb = new StringBuilder();
        while (i8 < iArr[0] && i8 < iArr.length && (i9 = iArr[i8]) != 922 && i9 != 923) {
            sb.append(String.format("%03d", Integer.valueOf(i9)));
            i8++;
        }
        if (sb.length() == 0) {
            throw C1981h.m9421a();
        }
        c6498c.m31827e(sb.toString());
        int i11 = iArr[i8] == 923 ? i8 + 1 : -1;
        while (i8 < iArr[0]) {
            int i12 = iArr[i8];
            if (i12 == 922) {
                i8++;
                c6498c.m31830h(true);
            } else {
                if (i12 != 923) {
                    throw C1981h.m9421a();
                }
                switch (iArr[i8 + 1]) {
                    case 0:
                        C2706j c2706j = new C2706j();
                        i8 = m31957g(iArr, i8 + 2, c2706j);
                        c6498c.m31828f(c2706j.toString());
                        break;
                    case 1:
                        C2706j c2706j2 = new C2706j();
                        i8 = m31956f(iArr, i8 + 2, c2706j2);
                        try {
                            c6498c.m31832j(Integer.parseInt(c2706j2.toString()));
                        } catch (NumberFormatException unused2) {
                            throw C1981h.m9421a();
                        }
                        break;
                    case 2:
                        C2706j c2706j3 = new C2706j();
                        i8 = m31956f(iArr, i8 + 2, c2706j3);
                        try {
                            c6498c.m31835m(Long.parseLong(c2706j3.toString()));
                        } catch (NumberFormatException unused3) {
                            throw C1981h.m9421a();
                        }
                        break;
                    case 3:
                        C2706j c2706j4 = new C2706j();
                        i8 = m31957g(iArr, i8 + 2, c2706j4);
                        c6498c.m31834l(c2706j4.toString());
                        break;
                    case 4:
                        C2706j c2706j5 = new C2706j();
                        i8 = m31957g(iArr, i8 + 2, c2706j5);
                        c6498c.m31825c(c2706j5.toString());
                        break;
                    case 5:
                        C2706j c2706j6 = new C2706j();
                        i8 = m31956f(iArr, i8 + 2, c2706j6);
                        try {
                            c6498c.m31829g(Long.parseLong(c2706j6.toString()));
                        } catch (NumberFormatException unused4) {
                            throw C1981h.m9421a();
                        }
                        break;
                    case 6:
                        C2706j c2706j7 = new C2706j();
                        i8 = m31956f(iArr, i8 + 2, c2706j7);
                        try {
                            c6498c.m31826d(Integer.parseInt(c2706j7.toString()));
                        } catch (NumberFormatException unused5) {
                            throw C1981h.m9421a();
                        }
                        break;
                    default:
                        throw C1981h.m9421a();
                }
            }
        }
        if (i11 != -1) {
            int i13 = i8 - i11;
            if (c6498c.m31824b()) {
                i13--;
            }
            if (i13 > 0) {
                c6498c.m31831i(Arrays.copyOfRange(iArr, i11, i13 + i11));
            }
        }
        return i8;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x005c A[FALL_THROUGH, PHI: r3 r4
      0x005c: PHI (r3v7 k6.e$a) = 
      (r3v1 k6.e$a)
      (r3v1 k6.e$a)
      (r3v2 k6.e$a)
      (r3v1 k6.e$a)
      (r3v1 k6.e$a)
      (r3v10 k6.e$a)
      (r3v1 k6.e$a)
      (r3v1 k6.e$a)
      (r3v11 k6.e$a)
      (r3v16 k6.e$a)
     binds: [B:80:0x00e7, B:75:0x00d6, B:77:0x00da, B:69:0x00c3, B:63:0x00b3, B:66:0x00b9, B:56:0x009f, B:50:0x008d, B:52:0x0091, B:33:0x005a] A[DONT_GENERATE, DONT_INLINE]
      0x005c: PHI (r4v7 k6.e$a) = 
      (r4v1 k6.e$a)
      (r4v1 k6.e$a)
      (r4v3 k6.e$a)
      (r4v1 k6.e$a)
      (r4v1 k6.e$a)
      (r4v12 k6.e$a)
      (r4v1 k6.e$a)
      (r4v1 k6.e$a)
      (r4v15 k6.e$a)
      (r4v1 k6.e$a)
     binds: [B:80:0x00e7, B:75:0x00d6, B:77:0x00da, B:69:0x00c3, B:63:0x00b3, B:66:0x00b9, B:56:0x009f, B:50:0x008d, B:52:0x0091, B:33:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a6  */
    /* JADX INFO: renamed from: e */
    private static a m31955e(int[] iArr, int[] iArr2, int i8, C2706j c2706j, a aVar) {
        int i9;
        char c9;
        char c10;
        a aVar2;
        a aVar3;
        a aVar4 = aVar;
        a aVar5 = aVar4;
        a aVar6 = aVar5;
        int i10 = 0;
        while (i10 < i8) {
            int i11 = iArr[i10];
            int iOrdinal = aVar5.ordinal();
            char c11 = ' ';
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        if (iOrdinal != 3) {
                            if (iOrdinal != 4) {
                                if (iOrdinal == 5) {
                                    if (i11 < 29) {
                                        c10 = f28827a[i11];
                                    } else if (i11 == 29 || i11 == 900) {
                                        aVar5 = a.ALPHA;
                                    } else {
                                        if (i11 == 913) {
                                            c2706j.m12755b((char) iArr2[i10]);
                                        }
                                        c10 = 0;
                                    }
                                }
                            } else if (i11 < 26) {
                                c10 = (char) (i11 + 65);
                            } else {
                                if (i11 != 26) {
                                    if (i11 != 900) {
                                        c11 = 0;
                                    } else {
                                        aVar5 = a.ALPHA;
                                        c11 = 0;
                                        aVar2 = aVar6;
                                        aVar6 = aVar5;
                                        c10 = c11;
                                    }
                                }
                                aVar5 = aVar6;
                                aVar2 = aVar6;
                                aVar6 = aVar5;
                                c10 = c11;
                            }
                            aVar2 = aVar6;
                        } else if (i11 < 29) {
                            c9 = f28827a[i11];
                            a aVar7 = aVar6;
                            aVar6 = aVar5;
                            c10 = c9;
                            aVar2 = aVar7;
                        } else if (i11 == 29 || i11 == 900) {
                            aVar4 = a.ALPHA;
                            aVar5 = aVar4;
                        } else if (i11 == 913) {
                            c2706j.m12755b((char) iArr2[i10]);
                        }
                        aVar2 = aVar6;
                        aVar6 = aVar5;
                        c10 = 0;
                    } else if (i11 < 25) {
                        c9 = f28828b[i11];
                        a aVar8 = aVar6;
                        aVar6 = aVar5;
                        c10 = c9;
                        aVar2 = aVar8;
                    } else {
                        if (i11 == 900) {
                            aVar4 = a.ALPHA;
                            c11 = 0;
                            aVar5 = aVar4;
                        } else {
                            if (i11 != 913) {
                                switch (i11) {
                                    case 25:
                                        aVar4 = a.PUNCT;
                                        c11 = 0;
                                        aVar5 = aVar4;
                                        break;
                                    case 26:
                                        break;
                                    case 27:
                                        aVar4 = a.LOWER;
                                        c11 = 0;
                                        aVar5 = aVar4;
                                        break;
                                    case 28:
                                        aVar4 = a.ALPHA;
                                        c11 = 0;
                                        aVar5 = aVar4;
                                        break;
                                    case 29:
                                        aVar6 = aVar5;
                                        aVar5 = a.PUNCT_SHIFT;
                                    default:
                                        c11 = 0;
                                        break;
                                }
                            } else {
                                c2706j.m12755b((char) iArr2[i10]);
                            }
                            c11 = 0;
                        }
                        aVar2 = aVar6;
                        aVar6 = aVar5;
                        c10 = c11;
                    }
                } else if (i11 < 26) {
                    i9 = i11 + 97;
                    c9 = (char) i9;
                    a aVar9 = aVar6;
                    aVar6 = aVar5;
                    c10 = c9;
                    aVar2 = aVar9;
                } else {
                    if (i11 != 900) {
                        if (i11 != 913) {
                            switch (i11) {
                                case 27:
                                    aVar3 = a.ALPHA_SHIFT;
                                    a aVar10 = aVar3;
                                    aVar6 = aVar5;
                                    aVar5 = aVar10;
                                    break;
                                case 28:
                                    aVar4 = a.MIXED;
                                    break;
                                case 29:
                                    aVar3 = a.PUNCT_SHIFT;
                                    a aVar11 = aVar3;
                                    aVar6 = aVar5;
                                    aVar5 = aVar11;
                                    break;
                            }
                            aVar2 = aVar6;
                            aVar6 = aVar5;
                            c10 = c11;
                        } else {
                            c2706j.m12755b((char) iArr2[i10]);
                        }
                        c11 = 0;
                        aVar2 = aVar6;
                        aVar6 = aVar5;
                        c10 = c11;
                    } else {
                        aVar4 = a.ALPHA;
                    }
                    c11 = 0;
                    aVar5 = aVar4;
                    aVar2 = aVar6;
                    aVar6 = aVar5;
                    c10 = c11;
                }
            } else if (i11 < 26) {
                i9 = i11 + 65;
                c9 = (char) i9;
                a aVar12 = aVar6;
                aVar6 = aVar5;
                c10 = c9;
                aVar2 = aVar12;
            } else {
                if (i11 != 900) {
                    if (i11 != 913) {
                        switch (i11) {
                            case 26:
                                break;
                            case 27:
                                aVar4 = a.LOWER;
                                break;
                            case 28:
                                aVar4 = a.MIXED;
                                break;
                            case 29:
                                aVar6 = aVar5;
                                aVar5 = a.PUNCT_SHIFT;
                            default:
                                c11 = 0;
                                break;
                        }
                        aVar2 = aVar6;
                        aVar6 = aVar5;
                        c10 = c11;
                    } else {
                        c2706j.m12755b((char) iArr2[i10]);
                    }
                    c11 = 0;
                    aVar2 = aVar6;
                    aVar6 = aVar5;
                    c10 = c11;
                } else {
                    aVar4 = a.ALPHA;
                }
                c11 = 0;
                aVar5 = aVar4;
                aVar2 = aVar6;
                aVar6 = aVar5;
                c10 = c11;
            }
            if (c10 != 0) {
                c2706j.m12755b(c10);
            }
            i10++;
            aVar5 = aVar6;
            aVar6 = aVar2;
        }
        return aVar4;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x003e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0007 A[SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    private static int m31956f(int[] iArr, int i8, C2706j c2706j) {
        int[] iArr2 = new int[15];
        boolean z8 = false;
        int i9 = 0;
        while (true) {
            int i10 = iArr[0];
            if (i8 < i10 && !z8) {
                int i11 = i8 + 1;
                int i12 = iArr[i8];
                if (i11 == i10) {
                    z8 = true;
                }
                if (i12 < 900) {
                    iArr2[i9] = i12;
                    i9++;
                } else {
                    if (i12 != 900 && i12 != 901 && i12 != 927 && i12 != 928) {
                        switch (i12) {
                            case 922:
                            case 923:
                            case 924:
                                z8 = true;
                                break;
                        }
                    } else {
                        z8 = true;
                    }
                    if (i9 % 15 != 0 || i12 == 902 || z8) {
                        if (i9 > 0) {
                            c2706j.m12757d(m31953c(iArr2, i9));
                            i9 = 0;
                        }
                    }
                }
                i8 = i11;
                if (i9 % 15 != 0) {
                }
                if (i9 > 0) {
                    c2706j.m12757d(m31953c(iArr2, i9));
                    i9 = 0;
                }
            }
        }
        return i8;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x003a. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:17:0x003d. Please report as an issue. */
    /* JADX INFO: renamed from: g */
    private static int m31957g(int[] iArr, int i8, C2706j c2706j) throws C1981h {
        int i9 = iArr[0];
        int[] iArr2 = new int[(i9 - i8) * 2];
        int[] iArr3 = new int[(i9 - i8) * 2];
        a aVar = a.ALPHA;
        boolean z8 = false;
        int i10 = 0;
        while (i8 < iArr[0] && !z8) {
            int i11 = i8 + 1;
            int i12 = iArr[i8];
            if (i12 < 900) {
                iArr2[i10] = i12 / 30;
                iArr2[i10 + 1] = i12 % 30;
                i10 += 2;
            } else if (i12 == 913) {
                iArr2[i10] = 913;
                i8 += 2;
                iArr3[i10] = iArr[i11];
                i10++;
            } else if (i12 != 927) {
                if (i12 != 928) {
                    switch (i12) {
                        case 900:
                            iArr2[i10] = 900;
                            i10++;
                            break;
                        case 901:
                        case 902:
                            break;
                        default:
                            switch (i12) {
                                case 922:
                                case 923:
                                case 924:
                                    break;
                                default:
                                    break;
                            }
                            break;
                    }
                }
                z8 = true;
            } else {
                a aVarM31955e = m31955e(iArr2, iArr3, i10, c2706j, aVar);
                i8 += 2;
                c2706j.m12759f(iArr[i11]);
                int i13 = iArr[0];
                if (i8 > i13) {
                    throw C1981h.m9421a();
                }
                aVar = aVarM31955e;
                iArr3 = new int[(i13 - i8) * 2];
                iArr2 = new int[(i13 - i8) * 2];
                i10 = 0;
            }
            i8 = i11;
        }
        m31955e(iArr2, iArr3, i10, c2706j, aVar);
        return i8;
    }
}
