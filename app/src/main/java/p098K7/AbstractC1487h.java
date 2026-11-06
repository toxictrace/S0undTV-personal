package p098K7;

import java.io.EOFException;
import p169S6.AbstractC2364j;
import p197V7.AbstractC2646b;
import p197V7.C2648d;
import p276d8.C5920e;
import p305g7.AbstractC6232n;
import p352l7.AbstractC6584d;
import p379o7.AbstractC6817n;
import p379o7.C6815l;

/* JADX INFO: renamed from: K7.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1487h {

    /* JADX INFO: renamed from: a */
    private static final C6815l f6142a = new C6815l("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    /* JADX INFO: renamed from: a */
    public static final boolean m6900a(String str) {
        AbstractC6232n.m31003e(str, "<this>");
        return f6142a.m32592b(str);
    }

    /* JADX INFO: renamed from: b */
    public static final byte[] m6901b(byte[] bArr) {
        AbstractC6232n.m31003e(bArr, "address");
        return m6909j(bArr) ? AbstractC2364j.m11016P(bArr, AbstractC6584d.m32097k(12, 16)) : bArr;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m6902c(String str) {
        AbstractC6232n.m31003e(str, "<this>");
        int length = str.length();
        for (int i8 = 0; i8 < length; i8++) {
            char cCharAt = str.charAt(i8);
            if (AbstractC6232n.m31004f(cCharAt, 31) <= 0 || AbstractC6232n.m31004f(cCharAt, 127) >= 0 || AbstractC6817n.m32539e0(" #%/:?@[\\]", cCharAt, 0, false, 6, null) != -1) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m6903d(String str) {
        AbstractC6232n.m31003e(str, "<this>");
        int length = str.length();
        if (1 <= length && length < 254) {
            int i8 = 0;
            while (true) {
                String str2 = str;
                int iE0 = AbstractC6817n.m32539e0(str2, '.', i8, false, 4, null);
                int length2 = iE0 == -1 ? str2.length() - i8 : iE0 - i8;
                if (1 <= length2 && length2 < 64) {
                    if (iE0 == -1 || iE0 == str2.length() - 1) {
                        break;
                    }
                    i8 = iE0 + 1;
                    str = str2;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m6904e(String str, int i8, int i9, byte[] bArr, int i10) {
        AbstractC6232n.m31003e(str, "input");
        AbstractC6232n.m31003e(bArr, "address");
        int i11 = i10;
        while (i8 < i9) {
            if (i11 == bArr.length) {
                return false;
            }
            if (i11 != i10) {
                if (str.charAt(i8) != '.') {
                    return false;
                }
                i8++;
            }
            int i12 = i8;
            int i13 = 0;
            while (i12 < i9) {
                char cCharAt = str.charAt(i12);
                if (AbstractC6232n.m31004f(cCharAt, 48) < 0 || AbstractC6232n.m31004f(cCharAt, 57) > 0) {
                    break;
                }
                if ((i13 == 0 && i8 != i12) || (i13 = ((i13 * 10) + cCharAt) - 48) > 255) {
                    return false;
                }
                i12++;
            }
            if (i12 - i8 == 0) {
                return false;
            }
            bArr[i11] = (byte) i13;
            i11++;
            i8 = i12;
        }
        return i11 == i10 + 4;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0075 A[LOOP:1: B:30:0x0069->B:33:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x007b A[EDGE_INSN: B:53:0x007b->B:34:0x007b BREAK  A[LOOP:1: B:30:0x0069->B:33:0x0075], SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public static final byte[] m6905f(String str, int i8, int i9) {
        int i10;
        int i11;
        int iM6945z;
        str = str;
        AbstractC6232n.m31003e(str, "input");
        byte[] bArr = new byte[16];
        int i12 = i8;
        int i13 = 0;
        int i14 = -1;
        int i15 = -1;
        while (i12 < i9) {
            if (i13 == 16) {
                return null;
            }
            int i16 = i12 + 2;
            if (i16 <= i9 && AbstractC6817n.m32632M(str, "::", i12, false, 4, null)) {
                if (i14 != -1) {
                    return null;
                }
                i13 += 2;
                if (i16 == i9) {
                    i14 = i13;
                    break;
                }
                i14 = i13;
                i15 = i16;
                i10 = 0;
                i12 = i15;
                while (i12 < i9) {
                    iM6945z = AbstractC1489j.m6945z(str.charAt(i12));
                    if (iM6945z != -1) {
                        break;
                        break;
                    }
                    i10 = (i10 << 4) + iM6945z;
                    i12++;
                }
                i11 = i12 - i15;
                if (i11 != 0) {
                }
                return null;
            }
            if (i13 != 0) {
                if (!AbstractC6817n.m32632M(str, ":", i12, false, 4, null)) {
                    if (!AbstractC6817n.m32632M(str, ".", i12, false, 4, null) || !m6904e(str, i15, i9, bArr, i13 - 2)) {
                        return null;
                    }
                    i13 += 2;
                    break;
                }
                i12++;
            }
            i15 = i12;
            i10 = 0;
            i12 = i15;
            while (i12 < i9) {
                iM6945z = AbstractC1489j.m6945z(str.charAt(i12));
                if (iM6945z != -1) {
                    break;
                }
                i10 = (i10 << 4) + iM6945z;
                i12++;
            }
            i11 = i12 - i15;
            if (i11 != 0 || i11 > 4) {
                return null;
            }
            int i17 = i13 + 1;
            bArr[i13] = (byte) ((i10 >>> 8) & 255);
            i13 += 2;
            bArr[i17] = (byte) (i10 & 255);
        }
        if (i13 != 16) {
            if (i14 == -1) {
                return null;
            }
            AbstractC2364j.m10983f(bArr, bArr, 16 - (i13 - i14), i14, i13);
            AbstractC2364j.m10992o(bArr, (byte) 0, i14, (16 - i13) + i14);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: g */
    public static final String m6906g(String str) throws EOFException {
        AbstractC6232n.m31003e(str, "host");
        C5920e c5920eMo29629m0 = new C5920e().mo29629m0(str);
        C5920e c5920e = new C5920e();
        while (!c5920eMo29629m0.mo29638M()) {
            if (!AbstractC2646b.m12423a().m12422c(c5920eMo29629m0.m29728P0(), c5920e)) {
                return null;
            }
        }
        c5920eMo29629m0.mo29629m0(AbstractC1488i.m6911a(c5920e.m29726M0()));
        C2648d c2648d = C2648d.f11133a;
        String strM12431c = c2648d.m12431c(c5920eMo29629m0.m29726M0());
        if (strM12431c != null && AbstractC6232n.m30999a(strM12431c, AbstractC1488i.m6911a(strM12431c))) {
            return c2648d.m12432e(strM12431c);
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static final String m6907h(byte[] bArr) {
        AbstractC6232n.m31003e(bArr, "address");
        if (bArr.length == 4) {
            return new C5920e().mo29626X0(AbstractC1489j.m6921b(bArr[0], 255)).writeByte(46).mo29626X0(AbstractC1489j.m6921b(bArr[1], 255)).writeByte(46).mo29626X0(AbstractC1489j.m6921b(bArr[2], 255)).writeByte(46).mo29626X0(AbstractC1489j.m6921b(bArr[3], 255)).m29726M0();
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    /* JADX INFO: renamed from: i */
    public static final String m6908i(byte[] bArr) {
        AbstractC6232n.m31003e(bArr, "address");
        int i8 = -1;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i10 < bArr.length) {
            int i12 = i10;
            while (i12 < 16 && bArr[i12] == 0 && bArr[i12 + 1] == 0) {
                i12 += 2;
            }
            int i13 = i12 - i10;
            if (i13 > i11 && i13 >= 4) {
                i8 = i10;
                i11 = i13;
            }
            i10 = i12 + 2;
        }
        C5920e c5920e = new C5920e();
        while (i9 < bArr.length) {
            if (i9 == i8) {
                c5920e.writeByte(58);
                i9 += i11;
                if (i9 == 16) {
                    c5920e.writeByte(58);
                }
            } else {
                if (i9 > 0) {
                    c5920e.writeByte(58);
                }
                c5920e.mo29631w0((AbstractC1489j.m6921b(bArr[i9], 255) << 8) | AbstractC1489j.m6921b(bArr[i9 + 1], 255));
                i9 += 2;
            }
        }
        return c5920e.m29726M0();
    }

    /* JADX INFO: renamed from: j */
    private static final boolean m6909j(byte[] bArr) {
        if (bArr.length != 16) {
            return false;
        }
        for (int i8 = 0; i8 < 10; i8++) {
            if (bArr[i8] != 0) {
                return false;
            }
        }
        return bArr[10] == -1 && bArr[11] == -1;
    }

    /* JADX INFO: renamed from: k */
    public static final String m6910k(String str) {
        AbstractC6232n.m31003e(str, "<this>");
        if (!AbstractC6817n.m32523T(str, ":", false, 2, null)) {
            String strM6906g = m6906g(str);
            if (strM6906g == null || strM6906g.length() == 0 || m6902c(strM6906g) || m6903d(strM6906g)) {
                return null;
            }
            return strM6906g;
        }
        byte[] bArrM6905f = (AbstractC6817n.m32633N(str, "[", false, 2, null) && AbstractC6817n.m32621B(str, "]", false, 2, null)) ? m6905f(str, 1, str.length() - 1) : m6905f(str, 0, str.length());
        if (bArrM6905f == null) {
            return null;
        }
        byte[] bArrM6901b = m6901b(bArrM6905f);
        if (bArrM6901b.length == 16) {
            return m6908i(bArrM6901b);
        }
        if (bArrM6901b.length == 4) {
            return m6907h(bArrM6901b);
        }
        throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
    }
}
