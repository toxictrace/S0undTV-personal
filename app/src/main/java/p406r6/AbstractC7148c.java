package p406r6;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.Map;
import p141P5.C1995v;
import p141P5.EnumC1980g;
import p204W5.AbstractC2712p;
import p204W5.C2697a;
import p204W5.EnumC2700d;
import p222Y5.C2975a;
import p222Y5.C2978d;
import p388p6.C6921j;
import p388p6.EnumC6917f;
import p388p6.EnumC6919h;

/* JADX INFO: renamed from: r6.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7148c {

    /* JADX INFO: renamed from: a */
    private static final int[] f31138a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: b */
    static final Charset f31139b = StandardCharsets.ISO_8859_1;

    /* JADX INFO: renamed from: r6.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f31140a;

        static {
            int[] iArr = new int[EnumC6919h.values().length];
            f31140a = iArr;
            try {
                iArr[EnumC6919h.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31140a[EnumC6919h.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31140a[EnumC6919h.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f31140a[EnumC6919h.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    static void m33686a(String str, C2697a c2697a, Charset charset) {
        for (byte b9 : str.getBytes(charset)) {
            c2697a.m12680c(b9, 8);
        }
    }

    /* JADX INFO: renamed from: b */
    static void m33687b(CharSequence charSequence, C2697a c2697a) throws C1995v {
        int length = charSequence.length();
        int i8 = 0;
        while (i8 < length) {
            int iM33701p = m33701p(charSequence.charAt(i8));
            if (iM33701p == -1) {
                throw new C1995v();
            }
            int i9 = i8 + 1;
            if (i9 < length) {
                int iM33701p2 = m33701p(charSequence.charAt(i9));
                if (iM33701p2 == -1) {
                    throw new C1995v();
                }
                c2697a.m12680c((iM33701p * 45) + iM33701p2, 11);
                i8 += 2;
            } else {
                c2697a.m12680c(iM33701p, 6);
                i8 = i9;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    static void m33688c(String str, EnumC6919h enumC6919h, C2697a c2697a, Charset charset) {
        int i8 = a.f31140a[enumC6919h.ordinal()];
        if (i8 == 1) {
            m33693h(str, c2697a);
            return;
        }
        if (i8 == 2) {
            m33687b(str, c2697a);
            return;
        }
        if (i8 == 3) {
            m33686a(str, c2697a, charset);
        } else {
            if (i8 == 4) {
                m33690e(str, c2697a);
                return;
            }
            throw new C1995v("Invalid mode: " + enumC6919h);
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m33689d(EnumC2700d enumC2700d, C2697a c2697a) {
        c2697a.m12680c(EnumC6919h.ECI.m32842i(), 4);
        c2697a.m12680c(enumC2700d.m12723m(), 8);
    }

    /* JADX INFO: renamed from: e */
    static void m33690e(String str, C2697a c2697a) throws C1995v {
        int i8;
        Charset charset = AbstractC2712p.f11410b;
        if (charset == null) {
            throw new C1995v("SJIS Charset not supported on this platform");
        }
        byte[] bytes = str.getBytes(charset);
        if (bytes.length % 2 != 0) {
            throw new C1995v("Kanji byte size not even");
        }
        int length = bytes.length - 1;
        for (int i9 = 0; i9 < length; i9 += 2) {
            int i10 = ((bytes[i9] & 255) << 8) | (bytes[i9 + 1] & 255);
            int i11 = 33088;
            if (i10 >= 33088 && i10 <= 40956) {
                i8 = i10 - i11;
            } else if (i10 < 57408 || i10 > 60351) {
                i8 = -1;
            } else {
                i11 = 49472;
                i8 = i10 - i11;
            }
            if (i8 == -1) {
                throw new C1995v("Invalid byte sequence");
            }
            c2697a.m12680c(((i8 >> 8) * 192) + (i8 & 255), 13);
        }
    }

    /* JADX INFO: renamed from: f */
    static void m33691f(int i8, C6921j c6921j, EnumC6919h enumC6919h, C2697a c2697a) throws C1995v {
        int iM32843j = enumC6919h.m32843j(c6921j);
        int i9 = 1 << iM32843j;
        if (i8 < i9) {
            c2697a.m12680c(i8, iM32843j);
            return;
        }
        throw new C1995v(i8 + " is bigger than " + (i9 - 1));
    }

    /* JADX INFO: renamed from: g */
    static void m33692g(EnumC6919h enumC6919h, C2697a c2697a) {
        c2697a.m12680c(enumC6919h.m32842i(), 4);
    }

    /* JADX INFO: renamed from: h */
    static void m33693h(CharSequence charSequence, C2697a c2697a) {
        int length = charSequence.length();
        int i8 = 0;
        while (i8 < length) {
            int iCharAt = charSequence.charAt(i8) - '0';
            int i9 = i8 + 2;
            if (i9 < length) {
                c2697a.m12680c((iCharAt * 100) + ((charSequence.charAt(i8 + 1) - '0') * 10) + (charSequence.charAt(i9) - '0'), 10);
                i8 += 3;
            } else {
                i8++;
                if (i8 < length) {
                    c2697a.m12680c((iCharAt * 10) + (charSequence.charAt(i8) - '0'), 7);
                    i8 = i9;
                } else {
                    c2697a.m12680c(iCharAt, 4);
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private static int m33694i(EnumC6919h enumC6919h, C2697a c2697a, C2697a c2697a2, C6921j c6921j) {
        return c2697a.m12687o() + enumC6919h.m32843j(c6921j) + c2697a2.m12687o();
    }

    /* JADX INFO: renamed from: j */
    private static int m33695j(C7147b c7147b) {
        return AbstractC7149d.m33708a(c7147b) + AbstractC7149d.m33710c(c7147b) + AbstractC7149d.m33711d(c7147b) + AbstractC7149d.m33712e(c7147b);
    }

    /* JADX INFO: renamed from: k */
    private static int m33696k(C2697a c2697a, EnumC6917f enumC6917f, C6921j c6921j, C7147b c7147b) throws C1995v {
        int i8 = Integer.MAX_VALUE;
        int i9 = -1;
        for (int i10 = 0; i10 < 8; i10++) {
            AbstractC7150e.m33716a(c2697a, enumC6917f, c6921j, i10, c7147b);
            int iM33695j = m33695j(c7147b);
            if (iM33695j < i8) {
                i9 = i10;
                i8 = iM33695j;
            }
        }
        return i9;
    }

    /* JADX INFO: renamed from: l */
    private static EnumC6919h m33697l(String str, Charset charset) {
        Charset charset2 = AbstractC2712p.f11410b;
        if (charset2 != null && charset2.equals(charset) && m33704s(str)) {
            return EnumC6919h.KANJI;
        }
        boolean z8 = false;
        boolean z9 = false;
        for (int i8 = 0; i8 < str.length(); i8++) {
            char cCharAt = str.charAt(i8);
            if (cCharAt >= '0' && cCharAt <= '9') {
                z9 = true;
            } else {
                if (m33701p(cCharAt) == -1) {
                    return EnumC6919h.BYTE;
                }
                z8 = true;
            }
        }
        if (z8) {
            return EnumC6919h.ALPHANUMERIC;
        }
        return z9 ? EnumC6919h.NUMERIC : EnumC6919h.BYTE;
    }

    /* JADX INFO: renamed from: m */
    private static C6921j m33698m(int i8, EnumC6917f enumC6917f) throws C1995v {
        for (int i9 = 1; i9 <= 40; i9++) {
            C6921j c6921jM32848i = C6921j.m32848i(i9);
            if (m33707v(i8, c6921jM32848i, enumC6917f)) {
                return c6921jM32848i;
            }
        }
        throw new C1995v("Data too big");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:59:0x013d  */
    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    /* JADX INFO: renamed from: n */
    public static C7152g m33699n(String str, EnumC6917f enumC6917f, Map map) throws C1995v {
        boolean z8;
        boolean z9;
        C6921j c6921jM33705t;
        EnumC6919h enumC6919h;
        C6921j c6921jM33761e;
        C2697a c2697a;
        EnumC2700d enumC2700dM12719f;
        int iM33696k;
        boolean z10 = false;
        if (map != null) {
            EnumC1980g enumC1980g = EnumC1980g.GS1_FORMAT;
            if (map.containsKey(enumC1980g) && Boolean.parseBoolean(map.get(enumC1980g).toString())) {
                z8 = true;
            } else {
                z8 = false;
            }
        } else {
            z8 = false;
        }
        if (map != null) {
            EnumC1980g enumC1980g2 = EnumC1980g.QR_COMPACT;
            if (map.containsKey(enumC1980g2) && Boolean.parseBoolean(map.get(enumC1980g2).toString())) {
                z9 = true;
            } else {
                z9 = false;
            }
        } else {
            z9 = false;
        }
        Charset charsetForName = f31139b;
        if (map != null && map.containsKey(EnumC1980g.CHARACTER_SET)) {
            z10 = true;
        }
        if (z10) {
            try {
                charsetForName = Charset.forName(map.get(EnumC1980g.CHARACTER_SET).toString());
            } catch (UnsupportedCharsetException unused) {
            }
        }
        if (z9) {
            enumC6919h = EnumC6919h.BYTE;
            if (charsetForName.equals(f31139b)) {
                charsetForName = null;
            }
            C7151f.c cVarM33739h = C7151f.m33739h(str, null, charsetForName, z8, enumC6917f);
            c2697a = new C2697a();
            cVarM33739h.m33759b(c2697a);
            c6921jM33761e = cVarM33739h.m33761e();
        } else {
            EnumC6919h enumC6919hM33697l = m33697l(str, charsetForName);
            C2697a c2697a2 = new C2697a();
            EnumC6919h enumC6919h2 = EnumC6919h.BYTE;
            if (enumC6919hM33697l == enumC6919h2 && z10 && (enumC2700dM12719f = EnumC2700d.m12719f(charsetForName)) != null) {
                m33689d(enumC2700dM12719f, c2697a2);
            }
            if (z8) {
                m33692g(EnumC6919h.FNC1_FIRST_POSITION, c2697a2);
            }
            m33692g(enumC6919hM33697l, c2697a2);
            C2697a c2697a3 = new C2697a();
            m33688c(str, enumC6919hM33697l, c2697a3, charsetForName);
            if (map != null) {
                EnumC1980g enumC1980g3 = EnumC1980g.QR_VERSION;
                if (map.containsKey(enumC1980g3)) {
                    c6921jM33705t = C6921j.m32848i(Integer.parseInt(map.get(enumC1980g3).toString()));
                    if (!m33707v(m33694i(enumC6919hM33697l, c2697a2, c2697a3, c6921jM33705t), c6921jM33705t, enumC6917f)) {
                        throw new C1995v("Data too big for requested version");
                    }
                } else {
                    c6921jM33705t = m33705t(enumC6917f, enumC6919hM33697l, c2697a2, c2697a3);
                }
            } else {
                c6921jM33705t = m33705t(enumC6917f, enumC6919hM33697l, c2697a2, c2697a3);
            }
            C2697a c2697a4 = new C2697a();
            c2697a4.m12679b(c2697a2);
            m33691f(enumC6919hM33697l == enumC6919h2 ? c2697a3.m12688p() : str.length(), c6921jM33705t, enumC6919hM33697l, c2697a4);
            c2697a4.m12679b(c2697a3);
            enumC6919h = enumC6919hM33697l;
            c6921jM33761e = c6921jM33705t;
            c2697a = c2697a4;
        }
        C6921j.b bVarM32852f = c6921jM33761e.m32852f(enumC6917f);
        int iM32853h = c6921jM33761e.m32853h() - bVarM32852f.m32860d();
        m33706u(iM32853h, c2697a);
        C2697a c2697aM33703r = m33703r(c2697a, c6921jM33761e.m32853h(), iM32853h, bVarM32852f.m32859c());
        C7152g c7152g = new C7152g();
        c7152g.m33772c(enumC6917f);
        c7152g.m33775f(enumC6919h);
        c7152g.m33776g(c6921jM33761e);
        int iM32851e = c6921jM33761e.m32851e();
        C7147b c7147b = new C7147b(iM32851e, iM32851e);
        if (map != null) {
            EnumC1980g enumC1980g4 = EnumC1980g.QR_MASK_PATTERN;
            if (map.containsKey(enumC1980g4)) {
                iM33696k = Integer.parseInt(map.get(enumC1980g4).toString());
                if (!C7152g.m33770b(iM33696k)) {
                    iM33696k = -1;
                }
            } else {
                iM33696k = -1;
            }
        } else {
            iM33696k = -1;
        }
        if (iM33696k == -1) {
            iM33696k = m33696k(c2697aM33703r, enumC6917f, c6921jM33761e, c7147b);
        }
        c7152g.m33773d(iM33696k);
        AbstractC7150e.m33716a(c2697aM33703r, enumC6917f, c6921jM33761e, iM33696k, c7147b);
        c7152g.m33774e(c7147b);
        return c7152g;
    }

    /* JADX INFO: renamed from: o */
    static byte[] m33700o(byte[] bArr, int i8) {
        int length = bArr.length;
        int[] iArr = new int[length + i8];
        for (int i9 = 0; i9 < length; i9++) {
            iArr[i9] = bArr[i9] & 255;
        }
        new C2978d(C2975a.f12452l).m13798b(iArr, i8);
        byte[] bArr2 = new byte[i8];
        for (int i10 = 0; i10 < i8; i10++) {
            bArr2[i10] = (byte) iArr[length + i10];
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: p */
    static int m33701p(int i8) {
        int[] iArr = f31138a;
        if (i8 < iArr.length) {
            return iArr[i8];
        }
        return -1;
    }

    /* JADX INFO: renamed from: q */
    static void m33702q(int i8, int i9, int i10, int i11, int[] iArr, int[] iArr2) throws C1995v {
        if (i11 >= i10) {
            throw new C1995v("Block ID too large");
        }
        int i12 = i8 % i10;
        int i13 = i10 - i12;
        int i14 = i8 / i10;
        int i15 = i14 + 1;
        int i16 = i9 / i10;
        int i17 = i16 + 1;
        int i18 = i14 - i16;
        int i19 = i15 - i17;
        if (i18 != i19) {
            throw new C1995v("EC bytes mismatch");
        }
        if (i10 != i13 + i12) {
            throw new C1995v("RS blocks mismatch");
        }
        if (i8 != ((i16 + i18) * i13) + ((i17 + i19) * i12)) {
            throw new C1995v("Total bytes mismatch");
        }
        if (i11 < i13) {
            iArr[0] = i16;
            iArr2[0] = i18;
        } else {
            iArr[0] = i17;
            iArr2[0] = i19;
        }
    }

    /* JADX INFO: renamed from: r */
    static C2697a m33703r(C2697a c2697a, int i8, int i9, int i10) throws C1995v {
        if (c2697a.m12688p() != i9) {
            throw new C1995v("Number of bits and data bytes does not match");
        }
        ArrayList arrayList = new ArrayList(i10);
        int i11 = 0;
        int i12 = 0;
        int iMax = 0;
        int iMax2 = 0;
        while (i11 < i10) {
            int[] iArr = new int[1];
            int[] iArr2 = new int[1];
            int i13 = i8;
            int i14 = i9;
            int i15 = i10;
            m33702q(i13, i14, i15, i11, iArr, iArr2);
            int i16 = iArr[0];
            byte[] bArr = new byte[i16];
            c2697a.m12693x(i12 * 8, bArr, 0, i16);
            byte[] bArrM33700o = m33700o(bArr, iArr2[0]);
            arrayList.add(new C7146a(bArr, bArrM33700o));
            iMax = Math.max(iMax, i16);
            iMax2 = Math.max(iMax2, bArrM33700o.length);
            i12 += iArr[0];
            i11++;
            i8 = i13;
            i9 = i14;
            i10 = i15;
        }
        int i17 = i8;
        if (i9 != i12) {
            throw new C1995v("Data bytes does not match offset");
        }
        C2697a c2697a2 = new C2697a();
        for (int i18 = 0; i18 < iMax; i18++) {
            int size = arrayList.size();
            int i19 = 0;
            while (i19 < size) {
                Object obj = arrayList.get(i19);
                i19++;
                byte[] bArrM33677a = ((C7146a) obj).m33677a();
                if (i18 < bArrM33677a.length) {
                    c2697a2.m12680c(bArrM33677a[i18], 8);
                }
            }
        }
        for (int i20 = 0; i20 < iMax2; i20++) {
            int size2 = arrayList.size();
            int i21 = 0;
            while (i21 < size2) {
                Object obj2 = arrayList.get(i21);
                i21++;
                byte[] bArrM33678b = ((C7146a) obj2).m33678b();
                if (i20 < bArrM33678b.length) {
                    c2697a2.m12680c(bArrM33678b[i20], 8);
                }
            }
        }
        if (i17 == c2697a2.m12688p()) {
            return c2697a2;
        }
        throw new C1995v("Interleaving error: " + i17 + " and " + c2697a2.m12688p() + " differ.");
    }

    /* JADX INFO: renamed from: s */
    static boolean m33704s(String str) {
        byte[] bytes = str.getBytes(AbstractC2712p.f11410b);
        int length = bytes.length;
        if (length % 2 != 0) {
            return false;
        }
        for (int i8 = 0; i8 < length; i8 += 2) {
            int i9 = bytes[i8] & 255;
            if ((i9 < 129 || i9 > 159) && (i9 < 224 || i9 > 235)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: t */
    private static C6921j m33705t(EnumC6917f enumC6917f, EnumC6919h enumC6919h, C2697a c2697a, C2697a c2697a2) {
        return m33698m(m33694i(enumC6919h, c2697a, c2697a2, m33698m(m33694i(enumC6919h, c2697a, c2697a2, C6921j.m32848i(1)), enumC6917f)), enumC6917f);
    }

    /* JADX INFO: renamed from: u */
    static void m33706u(int i8, C2697a c2697a) throws C1995v {
        int i9 = i8 * 8;
        if (c2697a.m12687o() > i9) {
            throw new C1995v("data bits cannot fit in the QR Code" + c2697a.m12687o() + " > " + i9);
        }
        for (int i10 = 0; i10 < 4 && c2697a.m12687o() < i9; i10++) {
            c2697a.m12678a(false);
        }
        int iM12687o = c2697a.m12687o() & 7;
        if (iM12687o > 0) {
            while (iM12687o < 8) {
                c2697a.m12678a(false);
                iM12687o++;
            }
        }
        int iM12688p = i8 - c2697a.m12688p();
        for (int i11 = 0; i11 < iM12688p; i11++) {
            c2697a.m12680c((i11 & 1) == 0 ? 236 : 17, 8);
        }
        if (c2697a.m12687o() != i9) {
            throw new C1995v("Bits size does not equal capacity");
        }
    }

    /* JADX INFO: renamed from: v */
    static boolean m33707v(int i8, C6921j c6921j, EnumC6917f enumC6917f) {
        return c6921j.m32853h() - c6921j.m32852f(enumC6917f).m32860d() >= (i8 + 7) / 8;
    }
}
