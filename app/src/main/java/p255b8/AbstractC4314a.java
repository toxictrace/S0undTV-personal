package p255b8;

import java.io.EOFException;
import java.nio.charset.Charset;
import p098K7.AbstractC1489j;
import p160R6.C2267A;
import p276d8.C5920e;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;
import p379o7.C6807d;

/* JADX INFO: renamed from: b8.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4314a {

    /* JADX INFO: renamed from: a */
    private static final char[] f20132a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a */
    public static final String m22615a(String str, int i8, int i9, String str2, boolean z8, boolean z9, boolean z10, boolean z11) {
        AbstractC6232n.m31003e(str, "<this>");
        AbstractC6232n.m31003e(str2, "encodeSet");
        return m22618d(str, i8, i9, str2, z8, z9, z10, z11, null, 128, null);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ String m22616b(String str, int i8, int i9, String str2, boolean z8, boolean z9, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i8 = 0;
        }
        if ((i10 & 2) != 0) {
            i9 = str.length();
        }
        if ((i10 & 8) != 0) {
            z8 = false;
        }
        if ((i10 & 16) != 0) {
            z9 = false;
        }
        if ((i10 & 32) != 0) {
            z10 = false;
        }
        if ((i10 & 64) != 0) {
            z11 = false;
        }
        return m22615a(str, i8, i9, str2, z8, z9, z10, z11);
    }

    /* JADX INFO: renamed from: c */
    public static final String m22617c(String str, int i8, int i9, String str2, boolean z8, boolean z9, boolean z10, boolean z11, Charset charset) throws EOFException {
        AbstractC6232n.m31003e(str, "<this>");
        AbstractC6232n.m31003e(str2, "encodeSet");
        int iCharCount = i8;
        while (iCharCount < i9) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z11) || AbstractC6817n.m32521S(str2, (char) iCodePointAt, false, 2, null) || ((iCodePointAt == 37 && (!z8 || (z9 && !m22619e(str, iCharCount, i9)))) || (iCodePointAt == 43 && z10)))) {
                C5920e c5920e = new C5920e();
                c5920e.mo29630v0(str, i8, iCharCount);
                m22622h(c5920e, str, iCharCount, i9, str2, z8, z9, z10, z11, charset);
                return c5920e.m29726M0();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        String strSubstring = str.substring(i8, i9);
        AbstractC6232n.m31002d(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ String m22618d(String str, int i8, int i9, String str2, boolean z8, boolean z9, boolean z10, boolean z11, Charset charset, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i8 = 0;
        }
        if ((i10 & 2) != 0) {
            i9 = str.length();
        }
        if ((i10 & 8) != 0) {
            z8 = false;
        }
        if ((i10 & 16) != 0) {
            z9 = false;
        }
        if ((i10 & 32) != 0) {
            z10 = false;
        }
        if ((i10 & 64) != 0) {
            z11 = false;
        }
        if ((i10 & 128) != 0) {
            charset = null;
        }
        return m22617c(str, i8, i9, str2, z8, z9, z10, z11, charset);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m22619e(String str, int i8, int i9) {
        AbstractC6232n.m31003e(str, "<this>");
        int i10 = i8 + 2;
        return i10 < i9 && str.charAt(i8) == '%' && AbstractC1489j.m6945z(str.charAt(i8 + 1)) != -1 && AbstractC1489j.m6945z(str.charAt(i10)) != -1;
    }

    /* JADX INFO: renamed from: f */
    public static final String m22620f(String str, int i8, int i9, boolean z8) {
        AbstractC6232n.m31003e(str, "<this>");
        for (int i10 = i8; i10 < i9; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '%' || (cCharAt == '+' && z8)) {
                C5920e c5920e = new C5920e();
                c5920e.mo29630v0(str, i8, i10);
                m22623i(c5920e, str, i10, i9, z8);
                return c5920e.m29726M0();
            }
        }
        String strSubstring = str.substring(i8, i9);
        AbstractC6232n.m31002d(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ String m22621g(String str, int i8, int i9, boolean z8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i8 = 0;
        }
        if ((i10 & 2) != 0) {
            i9 = str.length();
        }
        if ((i10 & 4) != 0) {
            z8 = false;
        }
        return m22620f(str, i8, i9, z8);
    }

    /* JADX INFO: renamed from: h */
    public static final void m22622h(C5920e c5920e, String str, int i8, int i9, String str2, boolean z8, boolean z9, boolean z10, boolean z11, Charset charset) throws EOFException {
        AbstractC6232n.m31003e(c5920e, "<this>");
        AbstractC6232n.m31003e(str, "input");
        AbstractC6232n.m31003e(str2, "encodeSet");
        C5920e c5920e2 = null;
        while (i8 < i9) {
            int iCodePointAt = str.codePointAt(i8);
            if (z8 && (iCodePointAt == 9 || iCodePointAt == 10 || iCodePointAt == 12 || iCodePointAt == 13)) {
                C2267A c2267a = C2267A.f9604a;
            } else {
                if (iCodePointAt == 32 && str2 == " !\"#$&'()+,/:;<=>?@[\\]^`{|}~") {
                    c5920e.mo29629m0("+");
                } else if (iCodePointAt == 43 && z10) {
                    c5920e.mo29629m0(z8 ? "+" : "%2B");
                } else if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z11) || AbstractC6817n.m32521S(str2, (char) iCodePointAt, false, 2, null) || (iCodePointAt == 37 && (!z8 || (z9 && !m22619e(str, i8, i9)))))) {
                    if (c5920e2 == null) {
                        c5920e2 = new C5920e();
                    }
                    if (charset == null || AbstractC6232n.m30999a(charset, C6807d.f29674b)) {
                        c5920e2.mo29622F(iCodePointAt);
                    } else {
                        c5920e2.m29753o1(str, i8, Character.charCount(iCodePointAt) + i8, charset);
                    }
                    while (!c5920e2.mo29638M()) {
                        byte b9 = c5920e2.readByte();
                        c5920e.writeByte(37);
                        char[] cArr = f20132a;
                        c5920e.writeByte(cArr[((b9 & 255) >> 4) & 15]);
                        c5920e.writeByte(cArr[b9 & 15]);
                    }
                    C2267A c2267a2 = C2267A.f9604a;
                } else {
                    c5920e.mo29622F(iCodePointAt);
                }
            }
            i8 += Character.charCount(iCodePointAt);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m22623i(C5920e c5920e, String str, int i8, int i9, boolean z8) {
        int i10;
        AbstractC6232n.m31003e(c5920e, "<this>");
        AbstractC6232n.m31003e(str, "encoded");
        while (i8 < i9) {
            int iCodePointAt = str.codePointAt(i8);
            if (iCodePointAt == 37 && (i10 = i8 + 2) < i9) {
                int iM6945z = AbstractC1489j.m6945z(str.charAt(i8 + 1));
                int iM6945z2 = AbstractC1489j.m6945z(str.charAt(i10));
                if (iM6945z == -1 || iM6945z2 == -1) {
                    c5920e.mo29622F(iCodePointAt);
                    i8 += Character.charCount(iCodePointAt);
                } else {
                    c5920e.writeByte((iM6945z << 4) + iM6945z2);
                    i8 = Character.charCount(iCodePointAt) + i10;
                }
            } else if (iCodePointAt == 43 && z8) {
                c5920e.writeByte(32);
                i8++;
            } else {
                c5920e.mo29622F(iCodePointAt);
                i8 += Character.charCount(iCodePointAt);
            }
        }
    }
}
