package p263c6;

import java.util.Arrays;
import p141P5.AbstractC1979f;

/* JADX INFO: renamed from: c6.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4365j {
    /* JADX INFO: renamed from: a */
    public static int m22856a(CharSequence charSequence, int i8) {
        int length = charSequence.length();
        int i9 = i8;
        while (i9 < length && m22861f(charSequence.charAt(i9))) {
            i9++;
        }
        return i9 - i8;
    }

    /* JADX INFO: renamed from: b */
    public static String m22857b(String str, EnumC4368m enumC4368m, AbstractC1979f abstractC1979f, AbstractC1979f abstractC1979f2, boolean z8) {
        C4358c c4358c = new C4358c();
        int iM22840e = 0;
        InterfaceC4362g[] interfaceC4362gArr = {new C4356a(), c4358c, new C4369n(), new C4370o(), new C4361f(), new C4357b()};
        C4363h c4363h = new C4363h(str);
        c4363h.m22848n(enumC4368m);
        c4363h.m22846l(abstractC1979f, abstractC1979f2);
        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
            c4363h.m22852r((char) 236);
            c4363h.m22847m(2);
            c4363h.f20263d += 7;
        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
            c4363h.m22852r((char) 237);
            c4363h.m22847m(2);
            c4363h.f20263d += 7;
        }
        if (z8) {
            c4358c.m22816d(c4363h);
            iM22840e = c4363h.m22840e();
            c4363h.m22844j();
        }
        while (c4363h.m22843i()) {
            interfaceC4362gArr[iM22840e].mo22808a(c4363h);
            if (c4363h.m22840e() >= 0) {
                iM22840e = c4363h.m22840e();
                c4363h.m22844j();
            }
        }
        int iM22836a = c4363h.m22836a();
        c4363h.m22850p();
        int iM22926a = c4363h.m22842g().m22926a();
        if (iM22836a < iM22926a && iM22840e != 0 && iM22840e != 5 && iM22840e != 4) {
            c4363h.m22852r((char) 254);
        }
        StringBuilder sbM22837b = c4363h.m22837b();
        if (sbM22837b.length() < iM22926a) {
            sbM22837b.append((char) 129);
        }
        while (sbM22837b.length() < iM22926a) {
            sbM22837b.append(m22873r(sbM22837b.length() + 1));
        }
        return c4363h.m22837b().toString();
    }

    /* JADX INFO: renamed from: c */
    private static int m22858c(float[] fArr, int[] iArr, int i8, byte[] bArr) {
        for (int i9 = 0; i9 < 6; i9++) {
            int iCeil = (int) Math.ceil(fArr[i9]);
            iArr[i9] = iCeil;
            if (i8 > iCeil) {
                Arrays.fill(bArr, (byte) 0);
                i8 = iCeil;
            }
            if (i8 == iCeil) {
                bArr[i9] = (byte) (bArr[i9] + 1);
            }
        }
        return i8;
    }

    /* JADX INFO: renamed from: d */
    private static int m22859d(byte[] bArr) {
        int i8 = 0;
        for (int i9 = 0; i9 < 6; i9++) {
            i8 += bArr[i9];
        }
        return i8;
    }

    /* JADX INFO: renamed from: e */
    static void m22860e(char c9) {
        String hexString = Integer.toHexString(c9);
        throw new IllegalArgumentException("Illegal character: " + c9 + " (0x" + ("0000".substring(0, 4 - hexString.length()) + hexString) + ')');
    }

    /* JADX INFO: renamed from: f */
    static boolean m22861f(char c9) {
        return c9 >= '0' && c9 <= '9';
    }

    /* JADX INFO: renamed from: g */
    static boolean m22862g(char c9) {
        return c9 >= 128 && c9 <= 255;
    }

    /* JADX INFO: renamed from: h */
    static boolean m22863h(char c9) {
        if (c9 == ' ') {
            return true;
        }
        if (c9 < '0' || c9 > '9') {
            return c9 >= 'A' && c9 <= 'Z';
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    static boolean m22864i(char c9) {
        return c9 >= ' ' && c9 <= '^';
    }

    /* JADX INFO: renamed from: j */
    static boolean m22865j(char c9) {
        if (c9 == ' ') {
            return true;
        }
        if (c9 < '0' || c9 > '9') {
            return c9 >= 'a' && c9 <= 'z';
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    static boolean m22866k(char c9) {
        if (m22868m(c9) || c9 == ' ') {
            return true;
        }
        if (c9 < '0' || c9 > '9') {
            return c9 >= 'A' && c9 <= 'Z';
        }
        return true;
    }

    /* JADX INFO: renamed from: l */
    private static boolean m22867l(char c9) {
        return false;
    }

    /* JADX INFO: renamed from: m */
    private static boolean m22868m(char c9) {
        return c9 == '\r' || c9 == '*' || c9 == '>';
    }

    /* JADX INFO: renamed from: n */
    static int m22869n(CharSequence charSequence, int i8, int i9) {
        int iM22870o = m22870o(charSequence, i8, i9);
        if (i9 == 3 && iM22870o == 3) {
            int iMin = Math.min(i8 + 3, charSequence.length());
            while (i8 < iMin) {
                if (!m22866k(charSequence.charAt(i8))) {
                    return 0;
                }
                i8++;
            }
        } else if (i9 == 4 && iM22870o == 4) {
            int iMin2 = Math.min(i8 + 4, charSequence.length());
            while (i8 < iMin2) {
                if (!m22864i(charSequence.charAt(i8))) {
                    return 0;
                }
                i8++;
            }
        }
        return iM22870o;
    }

    /* JADX INFO: renamed from: o */
    static int m22870o(CharSequence charSequence, int i8, int i9) {
        float[] fArr;
        float f9;
        int i10;
        if (i8 >= charSequence.length()) {
            return i9;
        }
        float f10 = 2.0f;
        float f11 = 1.0f;
        int i11 = 5;
        int i12 = 2;
        if (i9 == 0) {
            fArr = new float[]{0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.25f};
        } else {
            fArr = new float[6];
            fArr[0] = 1.0f;
            fArr[1] = 2.0f;
            fArr[2] = 2.0f;
            fArr[3] = 2.0f;
            fArr[4] = 2.0f;
            fArr[5] = 2.25f;
            fArr[i9] = 0.0f;
        }
        byte[] bArr = new byte[6];
        int[] iArr = new int[6];
        int i13 = 0;
        while (true) {
            int i14 = i8 + i13;
            float f12 = f10;
            if (i14 == charSequence.length()) {
                Arrays.fill(bArr, (byte) 0);
                Arrays.fill(iArr, 0);
                int iM22858c = m22858c(fArr, iArr, Integer.MAX_VALUE, bArr);
                int iM22859d = m22859d(bArr);
                if (iArr[0] == iM22858c) {
                    return 0;
                }
                if (iM22859d == 1) {
                    if (bArr[i11] > 0) {
                        return i11;
                    }
                    if (bArr[4] > 0) {
                        return 4;
                    }
                    if (bArr[i12] > 0) {
                        return i12;
                    }
                    if (bArr[3] > 0) {
                        return 3;
                    }
                }
                return 1;
            }
            char cCharAt = charSequence.charAt(i14);
            i13++;
            if (m22861f(cCharAt)) {
                fArr[0] = fArr[0] + 0.5f;
                f9 = f11;
            } else if (m22862g(cCharAt)) {
                f9 = f11;
                float fCeil = (float) Math.ceil(fArr[0]);
                fArr[0] = fCeil;
                fArr[0] = fCeil + f12;
            } else {
                f9 = f11;
                float fCeil2 = (float) Math.ceil(fArr[0]);
                fArr[0] = fCeil2;
                fArr[0] = fCeil2 + f9;
            }
            if (m22863h(cCharAt)) {
                fArr[1] = fArr[1] + 0.6666667f;
            } else if (m22862g(cCharAt)) {
                fArr[1] = fArr[1] + 2.6666667f;
            } else {
                fArr[1] = fArr[1] + 1.3333334f;
            }
            if (m22865j(cCharAt)) {
                fArr[i12] = fArr[i12] + 0.6666667f;
            } else if (m22862g(cCharAt)) {
                fArr[i12] = fArr[i12] + 2.6666667f;
            } else {
                fArr[i12] = fArr[i12] + 1.3333334f;
            }
            if (m22866k(cCharAt)) {
                fArr[3] = fArr[3] + 0.6666667f;
            } else if (m22862g(cCharAt)) {
                fArr[3] = fArr[3] + 4.3333335f;
            } else {
                fArr[3] = fArr[3] + 3.3333333f;
            }
            if (m22864i(cCharAt)) {
                fArr[4] = fArr[4] + 0.75f;
            } else if (m22862g(cCharAt)) {
                fArr[4] = fArr[4] + 4.25f;
            } else {
                fArr[4] = fArr[4] + 3.25f;
            }
            if (m22867l(cCharAt)) {
                fArr[i11] = fArr[i11] + 4.0f;
            } else {
                fArr[i11] = fArr[i11] + f9;
            }
            if (i13 >= 4) {
                Arrays.fill(bArr, (byte) 0);
                Arrays.fill(iArr, 0);
                m22858c(fArr, iArr, Integer.MAX_VALUE, bArr);
                i10 = i12;
                if (iArr[0] < m22872q(iArr[i11], iArr[1], iArr[i12], iArr[3], iArr[4])) {
                    return 0;
                }
                int i15 = iArr[i11];
                if (i15 < iArr[0] || i15 + 1 < m22871p(iArr[1], iArr[i10], iArr[3], iArr[4])) {
                    return i11;
                }
                if (iArr[4] + 1 < m22872q(iArr[i11], iArr[1], iArr[i10], iArr[3], iArr[0])) {
                    return 4;
                }
                if (iArr[i10] + 1 < m22872q(iArr[i11], iArr[1], iArr[4], iArr[3], iArr[0])) {
                    return i10;
                }
                if (iArr[3] + 1 < m22872q(iArr[i11], iArr[1], iArr[4], iArr[i10], iArr[0])) {
                    return 3;
                }
                if (iArr[1] + 1 >= m22871p(iArr[0], iArr[i11], iArr[4], iArr[i10])) {
                    continue;
                } else {
                    int i16 = iArr[1];
                    int i17 = iArr[3];
                    if (i16 < i17) {
                        return 1;
                    }
                    if (i16 == i17) {
                        for (int i18 = i8 + i13 + 1; i18 < charSequence.length(); i18++) {
                            char cCharAt2 = charSequence.charAt(i18);
                            if (m22868m(cCharAt2)) {
                                return 3;
                            }
                            if (!m22866k(cCharAt2)) {
                                break;
                            }
                        }
                        return 1;
                    }
                }
            } else {
                i10 = i12;
            }
            f10 = f12;
            f11 = f9;
            i11 = i11;
            i12 = i10;
        }
    }

    /* JADX INFO: renamed from: p */
    private static int m22871p(int i8, int i9, int i10, int i11) {
        return Math.min(i8, Math.min(i9, Math.min(i10, i11)));
    }

    /* JADX INFO: renamed from: q */
    private static int m22872q(int i8, int i9, int i10, int i11, int i12) {
        return Math.min(m22871p(i8, i9, i10, i11), i12);
    }

    /* JADX INFO: renamed from: r */
    private static char m22873r(int i8) {
        int i9 = (i8 * 149) % 253;
        int i10 = i9 + 130;
        if (i10 > 254) {
            i10 = i9 - 124;
        }
        return (char) i10;
    }
}
