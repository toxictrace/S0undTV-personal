package p197V7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import p276d8.C5920e;
import p276d8.C5926h;
import p305g7.AbstractC6232n;
import p352l7.AbstractC6584d;
import p352l7.C6581a;
import p379o7.AbstractC6804a;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: V7.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2648d {

    /* JADX INFO: renamed from: a */
    public static final C2648d f11133a = new C2648d();

    /* JADX INFO: renamed from: b */
    private static final String f11134b = "xn--";

    /* JADX INFO: renamed from: c */
    private static final C5926h f11135c = C5926h.f26436q.m29798d("xn--");

    private C2648d() {
    }

    /* JADX INFO: renamed from: a */
    private final int m12425a(int i8, int i9, boolean z8) {
        int i10 = z8 ? i8 / 700 : i8 / 2;
        int i11 = i10 + (i10 / i9);
        int i12 = 0;
        while (i11 > 455) {
            i11 /= 35;
            i12 += 36;
        }
        return i12 + ((i11 * 36) / (i11 + 38));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [char] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX INFO: renamed from: b */
    private final List m12426b(String str, int i8, int i9) {
        ArrayList arrayList = new ArrayList();
        while (i8 < i9) {
            int iCharAt = str.charAt(i8);
            if (AbstractC6804a.m32568e(iCharAt)) {
                int i10 = i8 + 1;
                char cCharAt = i10 < i9 ? str.charAt(i10) : (char) 0;
                if (Character.isLowSurrogate(iCharAt) || !Character.isLowSurrogate(cCharAt)) {
                    iCharAt = 63;
                } else {
                    iCharAt = 65536 + (((iCharAt & 1023) << 10) | (cCharAt & 1023));
                    i8 = i10;
                }
            }
            arrayList.add(Integer.valueOf(iCharAt));
            i8++;
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    private final boolean m12427d(String str, int i8, int i9, C5920e c5920e) {
        int i10;
        int i11;
        int i12;
        int i13 = 1;
        if (!AbstractC6817n.m32624E(str, i8, f11134b, 0, 4, true)) {
            c5920e.mo29630v0(str, i8, i9);
            return true;
        }
        int i14 = i8 + 4;
        ArrayList arrayList = new ArrayList();
        int iK0 = AbstractC6817n.m32545k0(str, '-', i9, false, 4, null);
        char c9 = '0';
        char c10 = '[';
        char c11 = '{';
        int i15 = 0;
        if (iK0 >= i14) {
            while (i14 < iK0) {
                int i16 = i14 + 1;
                char cCharAt = str.charAt(i14);
                if (('a' > cCharAt || cCharAt >= '{') && (('A' > cCharAt || cCharAt >= '[') && (('0' > cCharAt || cCharAt >= ':') && cCharAt != '-'))) {
                    return false;
                }
                arrayList.add(Integer.valueOf(cCharAt));
                i14 = i16;
            }
            i14++;
        }
        int i17 = 128;
        int iM12425a = 72;
        int i18 = 0;
        while (i14 < i9) {
            int i19 = i13;
            boolean z8 = i15;
            C6581a c6581aJ = AbstractC6584d.m32096j(AbstractC6584d.m32097k(36, Integer.MAX_VALUE), 36);
            int iM32078b = c6581aJ.m32078b();
            int iM32079d = c6581aJ.m32079d();
            int iM32080e = c6581aJ.m32080e();
            if ((iM32080e > 0 && iM32078b <= iM32079d) || (iM32080e < 0 && iM32079d <= iM32078b)) {
                i10 = i18;
                int i20 = i19;
                while (i14 != i9) {
                    int i21 = i14 + 1;
                    char cCharAt2 = str.charAt(i14);
                    if ('a' <= cCharAt2 && cCharAt2 < c11) {
                        i11 = cCharAt2 - 'a';
                    } else if ('A' <= cCharAt2 && cCharAt2 < c10) {
                        i11 = cCharAt2 - 'A';
                    } else {
                        if (c9 > cCharAt2 || cCharAt2 >= ':') {
                            return z8;
                        }
                        i11 = cCharAt2 - 22;
                    }
                    int i22 = i20;
                    int i23 = i11 * i22;
                    int i24 = i10;
                    if (i24 > Integer.MAX_VALUE - i23) {
                        return z8;
                    }
                    i10 = i24 + i23;
                    if (iM32078b <= iM12425a) {
                        i12 = i19;
                    } else {
                        i12 = iM32078b >= iM12425a + 26 ? 26 : iM32078b - iM12425a;
                    }
                    if (i11 >= i12) {
                        int i25 = 36 - i12;
                        if (i22 > Integer.MAX_VALUE / i25) {
                            return z8;
                        }
                        i20 = i22 * i25;
                        if (iM32078b != iM32079d) {
                            iM32078b += iM32080e;
                            i14 = i21;
                            c9 = '0';
                            c10 = '[';
                            c11 = '{';
                        }
                    }
                    i14 = i21;
                }
                return z8;
            }
            i10 = i18;
            iM12425a = m12425a(i10 - i18, arrayList.size() + 1, i18 == 0 ? i19 : z8 ? 1 : 0);
            int size = i10 / (arrayList.size() + 1);
            if (i17 > Integer.MAX_VALUE - size) {
                return z8;
            }
            i17 += size;
            int size2 = i10 % (arrayList.size() + 1);
            if (i17 > 1114111) {
                return z8;
            }
            arrayList.add(size2, Integer.valueOf(i17));
            i18 = size2 + 1;
            i15 = z8 ? 1 : 0;
            i13 = i19;
            c9 = '0';
            c10 = '[';
            c11 = '{';
        }
        boolean z9 = i13;
        int size3 = arrayList.size();
        while (i15 < size3) {
            Object obj = arrayList.get(i15);
            i15++;
            c5920e.mo29622F(((Number) obj).intValue());
        }
        return z9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    private final boolean m12428f(String str, int i8, int i9, C5920e c5920e) {
        int i10;
        int i11;
        int i12;
        int i13 = 1;
        if (!m12430h(str, i8, i9)) {
            c5920e.mo29630v0(str, i8, i9);
            return true;
        }
        c5920e.mo29623N(f11135c);
        List listM12426b = m12426b(str, i8, i9);
        Iterator it = listM12426b.iterator();
        int i14 = 0;
        while (true) {
            i10 = 128;
            if (!it.hasNext()) {
                break;
            }
            int iIntValue = ((Number) it.next()).intValue();
            if (iIntValue < 128) {
                c5920e.writeByte(iIntValue);
                i14++;
            }
        }
        if (i14 > 0) {
            c5920e.writeByte(45);
        }
        int iM12425a = 72;
        int i15 = 0;
        int i16 = i14;
        while (i16 < listM12426b.size()) {
            Iterator it2 = listM12426b.iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next = it2.next();
            if (it2.hasNext()) {
                int iIntValue2 = ((Number) next).intValue();
                if (iIntValue2 < i10) {
                    iIntValue2 = Integer.MAX_VALUE;
                }
                do {
                    Object next2 = it2.next();
                    int iIntValue3 = ((Number) next2).intValue();
                    if (iIntValue3 < i10) {
                        iIntValue3 = Integer.MAX_VALUE;
                    }
                    if (iIntValue2 > iIntValue3) {
                        next = next2;
                        iIntValue2 = iIntValue3;
                    }
                } while (it2.hasNext());
            }
            int iIntValue4 = ((Number) next).intValue();
            int i17 = (iIntValue4 - i10) * (i16 + 1);
            if (i15 > Integer.MAX_VALUE - i17) {
                return false;
            }
            int i18 = i15 + i17;
            Iterator it3 = listM12426b.iterator();
            while (it3.hasNext()) {
                int iIntValue5 = ((Number) it3.next()).intValue();
                if (iIntValue5 < iIntValue4) {
                    if (i18 == Integer.MAX_VALUE) {
                        return false;
                    }
                    i18++;
                } else if (iIntValue5 == iIntValue4) {
                    C6581a c6581aJ = AbstractC6584d.m32096j(AbstractC6584d.m32097k(36, Integer.MAX_VALUE), 36);
                    int iM32078b = c6581aJ.m32078b();
                    int iM32079d = c6581aJ.m32079d();
                    int iM32080e = c6581aJ.m32080e();
                    if ((iM32080e > 0 && iM32078b <= iM32079d) || (iM32080e < 0 && iM32079d <= iM32078b)) {
                        i12 = i18;
                        while (true) {
                            if (iM32078b <= iM12425a) {
                                i11 = i13;
                            } else {
                                i11 = i13;
                                i13 = iM32078b >= iM12425a + 26 ? 26 : iM32078b - iM12425a;
                            }
                            if (i12 < i13) {
                                break;
                            }
                            int i19 = i12 - i13;
                            int i20 = 36 - i13;
                            c5920e.writeByte(m12429g(i13 + (i19 % i20)));
                            i12 = i19 / i20;
                            if (iM32078b == iM32079d) {
                                break;
                            }
                            iM32078b += iM32080e;
                            i13 = i11;
                        }
                    } else {
                        i11 = i13;
                        i12 = i18;
                    }
                    c5920e.writeByte(m12429g(i12));
                    int i21 = i16 + 1;
                    iM12425a = m12425a(i18, i21, i16 == i14 ? i11 : false);
                    i16 = i21;
                    i18 = 0;
                    i13 = i11;
                }
            }
            i15 = i18 + 1;
            i10 = iIntValue4 + 1;
        }
        return i13;
    }

    /* JADX INFO: renamed from: g */
    private final int m12429g(int i8) {
        if (i8 < 26) {
            return i8 + 97;
        }
        if (i8 < 36) {
            return i8 + 22;
        }
        throw new IllegalStateException(("unexpected digit: " + i8).toString());
    }

    /* JADX INFO: renamed from: h */
    private final boolean m12430h(String str, int i8, int i9) {
        while (i8 < i9) {
            if (str.charAt(i8) >= 128) {
                return true;
            }
            i8++;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final String m12431c(String str) {
        AbstractC6232n.m31003e(str, "string");
        int length = str.length();
        C5920e c5920e = new C5920e();
        int i8 = 0;
        while (i8 < length) {
            String str2 = str;
            int iE0 = AbstractC6817n.m32539e0(str2, '.', i8, false, 4, null);
            if (iE0 == -1) {
                iE0 = length;
            }
            if (!m12427d(str2, i8, iE0, c5920e)) {
                return null;
            }
            if (iE0 >= length) {
                break;
            }
            c5920e.writeByte(46);
            i8 = iE0 + 1;
            str = str2;
        }
        return c5920e.m29726M0();
    }

    /* JADX INFO: renamed from: e */
    public final String m12432e(String str) {
        AbstractC6232n.m31003e(str, "string");
        int length = str.length();
        C5920e c5920e = new C5920e();
        int i8 = 0;
        while (i8 < length) {
            String str2 = str;
            int iE0 = AbstractC6817n.m32539e0(str2, '.', i8, false, 4, null);
            if (iE0 == -1) {
                iE0 = length;
            }
            if (!m12428f(str2, i8, iE0, c5920e)) {
                return null;
            }
            if (iE0 >= length) {
                break;
            }
            c5920e.writeByte(46);
            i8 = iE0 + 1;
            str = str2;
        }
        return c5920e.m29726M0();
    }
}
