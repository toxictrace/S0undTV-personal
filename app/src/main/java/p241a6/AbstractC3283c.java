package p241a6;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import p141P5.C1981h;
import p204W5.C2699c;
import p204W5.C2701e;
import p204W5.C2706j;

/* JADX INFO: renamed from: a6.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3283c {

    /* JADX INFO: renamed from: b */
    private static final char[] f13254b;

    /* JADX INFO: renamed from: d */
    private static final char[] f13256d;

    /* JADX INFO: renamed from: a */
    private static final char[] f13253a = {'*', '*', '*', ' ', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};

    /* JADX INFO: renamed from: c */
    private static final char[] f13255c = {'*', '*', '*', ' ', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};

    /* JADX INFO: renamed from: e */
    private static final char[] f13257e = {'`', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '{', '|', '}', '~', 127};

    /* JADX INFO: renamed from: a6.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private enum a {
        PAD_ENCODE,
        ASCII_ENCODE,
        C40_ENCODE,
        TEXT_ENCODE,
        ANSIX12_ENCODE,
        EDIFACT_ENCODE,
        BASE256_ENCODE,
        ECI_ENCODE
    }

    static {
        char[] cArr = {'!', '\"', '#', '$', '%', '&', '\'', '(', ')', '*', '+', ',', '-', '.', '/', ':', ';', '<', '=', '>', '?', '@', '[', '\\', ']', '^', '_'};
        f13254b = cArr;
        f13256d = cArr;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0071  */
    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    /* JADX WARN: Code duplicated, block: B:37:0x0093  */
    /* JADX WARN: Code duplicated, block: B:38:0x0095  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c2  */
    /* JADX INFO: renamed from: a */
    static C2701e m14693a(byte[] bArr) throws C1981h {
        int i8 = 5;
        C2699c c2699c = new C2699c(bArr);
        C2706j c2706j = new C2706j(100);
        boolean z8 = false;
        StringBuilder sb = new StringBuilder(0);
        ArrayList arrayList = new ArrayList(1);
        a aVarM14695c = a.ASCII_ENCODE;
        HashSet hashSet = new HashSet();
        do {
            a aVar = a.ASCII_ENCODE;
            if (aVarM14695c == aVar) {
                aVarM14695c = m14695c(c2699c, c2706j, sb, hashSet);
            } else {
                switch (aVarM14695c.ordinal()) {
                    case 2:
                        m14697e(c2699c, c2706j, hashSet);
                        break;
                    case 3:
                        m14700h(c2699c, c2706j, hashSet);
                        break;
                    case 4:
                        m14694b(c2699c, c2706j);
                        break;
                    case 5:
                        m14699g(c2699c, c2706j);
                        break;
                    case 6:
                        m14696d(c2699c, c2706j, arrayList);
                        break;
                    case 7:
                        m14698f(c2699c, c2706j);
                        z8 = true;
                        break;
                    default:
                        throw C1981h.m9421a();
                }
                aVarM14695c = aVar;
            }
            if (aVarM14695c != a.PAD_ENCODE) {
            }
            if (sb.length() > 0) {
                c2706j.m12758e(sb);
            }
            if (!z8) {
                if (!hashSet.contains(0) && !hashSet.contains(4)) {
                    if (!hashSet.contains(1) || hashSet.contains(5)) {
                        i8 = 6;
                    } else {
                        i8 = 4;
                    }
                }
            } else {
                if (hashSet.contains(0) && !hashSet.contains(4)) {
                    if (hashSet.contains(1) || hashSet.contains(5)) {
                        i8 = 3;
                    } else {
                        i8 = 1;
                    }
                    String string = c2706j.toString();
                    if (arrayList.isEmpty()) {
                        arrayList = null;
                    }
                    return new C2701e(bArr, string, arrayList, null, i8);
                }
                i8 = 2;
            }
            String string2 = c2706j.toString();
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            return new C2701e(bArr, string2, arrayList, null, i8);
        } while (c2699c.m12714a() > 0);
        if (sb.length() > 0) {
            c2706j.m12758e(sb);
        }
        if (!z8) {
            if (hashSet.contains(0)) {
                i8 = 2;
            } else {
                i8 = 2;
            }
            String string3 = c2706j.toString();
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            return new C2701e(bArr, string3, arrayList, null, i8);
        }
        if (!hashSet.contains(0)) {
            if (hashSet.contains(1)) {
                i8 = 6;
            } else {
                i8 = 6;
            }
        }
        String string4 = c2706j.toString();
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        return new C2701e(bArr, string4, arrayList, null, i8);
    }

    /* JADX INFO: renamed from: b */
    private static void m14694b(C2699c c2699c, C2706j c2706j) throws C1981h {
        int iM12717d;
        int[] iArr = new int[3];
        while (c2699c.m12714a() != 8 && (iM12717d = c2699c.m12717d(8)) != 254) {
            m14701i(iM12717d, c2699c.m12717d(8), iArr);
            for (int i8 = 0; i8 < 3; i8++) {
                int i9 = iArr[i8];
                if (i9 == 0) {
                    c2706j.m12755b('\r');
                } else if (i9 == 1) {
                    c2706j.m12755b('*');
                } else if (i9 == 2) {
                    c2706j.m12755b('>');
                } else if (i9 == 3) {
                    c2706j.m12755b(' ');
                } else if (i9 < 14) {
                    c2706j.m12755b((char) (i9 + 44));
                } else {
                    if (i9 >= 40) {
                        throw C1981h.m9421a();
                    }
                    c2706j.m12755b((char) (i9 + 51));
                }
            }
            if (c2699c.m12714a() <= 0) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static a m14695c(C2699c c2699c, C2706j c2706j, StringBuilder sb, Set set) throws C1981h {
        boolean z8 = false;
        do {
            int iM12717d = c2699c.m12717d(8);
            if (iM12717d == 0) {
                throw C1981h.m9421a();
            }
            if (iM12717d > 128) {
                if (iM12717d != 129) {
                    if (iM12717d > 229) {
                        switch (iM12717d) {
                            case 230:
                                return a.C40_ENCODE;
                            case 231:
                                return a.BASE256_ENCODE;
                            case 232:
                                set.add(Integer.valueOf(c2706j.m12761i()));
                                c2706j.m12755b((char) 29);
                                break;
                            case 233:
                            case 234:
                                break;
                            case 235:
                                z8 = true;
                                break;
                            case 236:
                                c2706j.m12757d("[)>\u001e05\u001d");
                                sb.insert(0, "\u001e\u0004");
                                break;
                            case 237:
                                c2706j.m12757d("[)>\u001e06\u001d");
                                sb.insert(0, "\u001e\u0004");
                                break;
                            case 238:
                                return a.ANSIX12_ENCODE;
                            case 239:
                                return a.TEXT_ENCODE;
                            case 240:
                                return a.EDIFACT_ENCODE;
                            case 241:
                                return a.ECI_ENCODE;
                            default:
                                if (iM12717d != 254 || c2699c.m12714a() != 0) {
                                    throw C1981h.m9421a();
                                }
                                break;
                        }
                    } else {
                        int i8 = iM12717d - 130;
                        if (i8 < 10) {
                            c2706j.m12755b('0');
                        }
                        c2706j.m12756c(i8);
                    }
                } else {
                    return a.PAD_ENCODE;
                }
            } else {
                if (z8) {
                    iM12717d += 128;
                }
                c2706j.m12755b((char) (iM12717d - 1));
                return a.ASCII_ENCODE;
            }
        } while (c2699c.m12714a() > 0);
        return a.ASCII_ENCODE;
    }

    /* JADX INFO: renamed from: d */
    private static void m14696d(C2699c c2699c, C2706j c2706j, Collection collection) throws C1981h {
        int iM12716c = c2699c.m12716c();
        int i8 = iM12716c + 2;
        int iM14702j = m14702j(c2699c.m12717d(8), iM12716c + 1);
        if (iM14702j == 0) {
            iM14702j = c2699c.m12714a() / 8;
        } else if (iM14702j >= 250) {
            iM14702j = ((iM14702j - 249) * 250) + m14702j(c2699c.m12717d(8), i8);
            i8 = iM12716c + 3;
        }
        if (iM14702j < 0) {
            throw C1981h.m9421a();
        }
        byte[] bArr = new byte[iM14702j];
        int i9 = 0;
        while (i9 < iM14702j) {
            if (c2699c.m12714a() < 8) {
                throw C1981h.m9421a();
            }
            bArr[i9] = (byte) m14702j(c2699c.m12717d(8), i8);
            i9++;
            i8++;
        }
        collection.add(bArr);
        c2706j.m12757d(new String(bArr, StandardCharsets.ISO_8859_1));
    }

    /* JADX INFO: renamed from: e */
    private static void m14697e(C2699c c2699c, C2706j c2706j, Set set) throws C1981h {
        int iM12717d;
        int[] iArr = new int[3];
        boolean z8 = false;
        int i8 = 0;
        while (c2699c.m12714a() != 8 && (iM12717d = c2699c.m12717d(8)) != 254) {
            m14701i(iM12717d, c2699c.m12717d(8), iArr);
            for (int i9 = 0; i9 < 3; i9++) {
                int i10 = iArr[i9];
                if (i8 != 0) {
                    if (i8 != 1) {
                        if (i8 == 2) {
                            char[] cArr = f13254b;
                            if (i10 < cArr.length) {
                                char c9 = cArr[i10];
                                if (z8) {
                                    c2706j.m12755b((char) (c9 + 128));
                                    z8 = false;
                                } else {
                                    c2706j.m12755b(c9);
                                }
                            } else if (i10 == 27) {
                                set.add(Integer.valueOf(c2706j.m12761i()));
                                c2706j.m12755b((char) 29);
                            } else {
                                if (i10 != 30) {
                                    throw C1981h.m9421a();
                                }
                                z8 = true;
                            }
                        } else {
                            if (i8 != 3) {
                                throw C1981h.m9421a();
                            }
                            if (z8) {
                                c2706j.m12755b((char) (i10 + 224));
                                z8 = false;
                            } else {
                                c2706j.m12755b((char) (i10 + 96));
                            }
                        }
                    } else if (z8) {
                        c2706j.m12755b((char) (i10 + 128));
                        z8 = false;
                    } else {
                        c2706j.m12755b((char) i10);
                    }
                    i8 = 0;
                } else if (i10 < 3) {
                    i8 = i10 + 1;
                } else {
                    char[] cArr2 = f13253a;
                    if (i10 >= cArr2.length) {
                        throw C1981h.m9421a();
                    }
                    char c10 = cArr2[i10];
                    if (z8) {
                        c2706j.m12755b((char) (c10 + 128));
                        z8 = false;
                    } else {
                        c2706j.m12755b(c10);
                    }
                }
            }
            if (c2699c.m12714a() <= 0) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private static void m14698f(C2699c c2699c, C2706j c2706j) throws C1981h {
        if (c2699c.m12714a() < 8) {
            throw C1981h.m9421a();
        }
        int iM12717d = c2699c.m12717d(8);
        if (iM12717d <= 127) {
            c2706j.m12759f(iM12717d - 1);
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m14699g(C2699c c2699c, C2706j c2706j) {
        while (c2699c.m12714a() > 16) {
            for (int i8 = 0; i8 < 4; i8++) {
                int iM12717d = c2699c.m12717d(6);
                if (iM12717d == 31) {
                    int iM12715b = 8 - c2699c.m12715b();
                    if (iM12715b != 8) {
                        c2699c.m12717d(iM12715b);
                        return;
                    }
                    return;
                }
                if ((iM12717d & 32) == 0) {
                    iM12717d |= 64;
                }
                c2706j.m12755b((char) iM12717d);
            }
            if (c2699c.m12714a() <= 0) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private static void m14700h(C2699c c2699c, C2706j c2706j, Set set) throws C1981h {
        int iM12717d;
        int[] iArr = new int[3];
        boolean z8 = false;
        int i8 = 0;
        while (c2699c.m12714a() != 8 && (iM12717d = c2699c.m12717d(8)) != 254) {
            m14701i(iM12717d, c2699c.m12717d(8), iArr);
            for (int i9 = 0; i9 < 3; i9++) {
                int i10 = iArr[i9];
                if (i8 != 0) {
                    if (i8 != 1) {
                        if (i8 == 2) {
                            char[] cArr = f13256d;
                            if (i10 < cArr.length) {
                                char c9 = cArr[i10];
                                if (z8) {
                                    c2706j.m12755b((char) (c9 + 128));
                                    z8 = false;
                                } else {
                                    c2706j.m12755b(c9);
                                }
                            } else if (i10 == 27) {
                                set.add(Integer.valueOf(c2706j.m12761i()));
                                c2706j.m12755b((char) 29);
                            } else {
                                if (i10 != 30) {
                                    throw C1981h.m9421a();
                                }
                                z8 = true;
                            }
                        } else {
                            if (i8 != 3) {
                                throw C1981h.m9421a();
                            }
                            char[] cArr2 = f13257e;
                            if (i10 >= cArr2.length) {
                                throw C1981h.m9421a();
                            }
                            char c10 = cArr2[i10];
                            if (z8) {
                                c2706j.m12755b((char) (c10 + 128));
                                z8 = false;
                            } else {
                                c2706j.m12755b(c10);
                            }
                        }
                    } else if (z8) {
                        c2706j.m12755b((char) (i10 + 128));
                        z8 = false;
                    } else {
                        c2706j.m12755b((char) i10);
                    }
                    i8 = 0;
                } else if (i10 < 3) {
                    i8 = i10 + 1;
                } else {
                    char[] cArr3 = f13255c;
                    if (i10 >= cArr3.length) {
                        throw C1981h.m9421a();
                    }
                    char c11 = cArr3[i10];
                    if (z8) {
                        c2706j.m12755b((char) (c11 + 128));
                        z8 = false;
                    } else {
                        c2706j.m12755b(c11);
                    }
                }
            }
            if (c2699c.m12714a() <= 0) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private static void m14701i(int i8, int i9, int[] iArr) {
        int i10 = ((i8 << 8) + i9) - 1;
        int i11 = i10 / 1600;
        iArr[0] = i11;
        int i12 = i10 - (i11 * 1600);
        int i13 = i12 / 40;
        iArr[1] = i13;
        iArr[2] = i12 - (i13 * 40);
    }

    /* JADX INFO: renamed from: j */
    private static int m14702j(int i8, int i9) {
        int i10 = i8 - (((i9 * 149) % 255) + 1);
        return i10 >= 0 ? i10 : i10 + 256;
    }
}
