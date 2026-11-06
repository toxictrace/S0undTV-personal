package p369n6;

import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import p141P5.C1995v;
import p204W5.C2710n;
import p204W5.EnumC2700d;
import p204W5.InterfaceC2705i;

/* JADX INFO: renamed from: n6.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC6739f {

    /* JADX INFO: renamed from: c */
    private static final byte[] f29550c;

    /* JADX INFO: renamed from: a */
    private static final byte[] f29548a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 38, 13, 9, 44, 58, 35, 45, 46, 36, 47, 43, 37, 42, 61, 94, 0, 32, 0, 0, 0};

    /* JADX INFO: renamed from: b */
    private static final byte[] f29549b = {59, 60, 62, 64, 91, 92, 93, 95, 96, 126, 33, 13, 9, 44, 58, 10, 45, 46, 36, 47, 34, 124, 42, 40, 41, 63, 123, 125, 39, 0};

    /* JADX INFO: renamed from: d */
    private static final byte[] f29551d = new byte[128];

    /* JADX INFO: renamed from: e */
    private static final Charset f29552e = StandardCharsets.ISO_8859_1;

    /* JADX INFO: renamed from: n6.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f29553a;

        static {
            int[] iArr = new int[EnumC6736c.values().length];
            f29553a = iArr;
            try {
                iArr[EnumC6736c.TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29553a[EnumC6736c.BYTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f29553a[EnumC6736c.NUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: n6.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b implements InterfaceC2705i {

        /* JADX INFO: renamed from: a */
        String f29554a;

        /* synthetic */ b(String str, a aVar) {
            this(str);
        }

        @Override // p204W5.InterfaceC2705i
        /* JADX INFO: renamed from: a */
        public int mo12751a(int i8) {
            return -1;
        }

        @Override // p204W5.InterfaceC2705i
        /* JADX INFO: renamed from: b */
        public boolean mo12752b(int i8) {
            return false;
        }

        @Override // p204W5.InterfaceC2705i
        public char charAt(int i8) {
            return this.f29554a.charAt(i8);
        }

        @Override // p204W5.InterfaceC2705i
        public int length() {
            return this.f29554a.length();
        }

        @Override // p204W5.InterfaceC2705i
        public CharSequence subSequence(int i8, int i9) {
            return this.f29554a.subSequence(i8, i9);
        }

        public String toString() {
            return this.f29554a;
        }

        private b(String str) {
            this.f29554a = str;
        }
    }

    static {
        byte[] bArr = new byte[128];
        f29550c = bArr;
        Arrays.fill(bArr, (byte) -1);
        int i8 = 0;
        int i9 = 0;
        while (true) {
            byte[] bArr2 = f29548a;
            if (i9 >= bArr2.length) {
                break;
            }
            byte b9 = bArr2[i9];
            if (b9 > 0) {
                f29550c[b9] = (byte) i9;
            }
            i9++;
        }
        Arrays.fill(f29551d, (byte) -1);
        while (true) {
            byte[] bArr3 = f29549b;
            if (i8 >= bArr3.length) {
                return;
            }
            byte b10 = bArr3[i8];
            if (b10 > 0) {
                f29551d[b10] = (byte) i8;
            }
            i8++;
        }
    }

    /* JADX INFO: renamed from: a */
    protected static void m32351a(String str, int i8, String str2) throws C1995v {
        for (int i9 = 0; i9 < str.length(); i9++) {
            if (str.charAt(i9) > i8) {
                throw new C1995v("Non-encodable character detected: " + str.charAt(i9) + " (Unicode: " + ((int) str.charAt(i9)) + ") at position #" + i9 + " - " + str2);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static int m32352b(InterfaceC2705i interfaceC2705i, int i8, Charset charset) throws C1995v {
        CharsetEncoder charsetEncoderNewEncoder = charset == null ? null : charset.newEncoder();
        int length = interfaceC2705i.length();
        int i9 = i8;
        while (i9 < length) {
            int i10 = 0;
            int i11 = i9;
            while (i10 < 13 && !interfaceC2705i.mo12752b(i11) && m32363m(interfaceC2705i.charAt(i11)) && (i11 = i9 + (i10 = i10 + 1)) < length) {
            }
            if (i10 >= 13) {
                return i9 - i8;
            }
            if (charsetEncoderNewEncoder != null && !charsetEncoderNewEncoder.canEncode(interfaceC2705i.charAt(i9))) {
                char cCharAt = interfaceC2705i.charAt(i9);
                throw new C1995v("Non-encodable character detected: " + cCharAt + " (Unicode: " + ((int) cCharAt) + ')');
            }
            i9++;
        }
        return i9 - i8;
    }

    /* JADX INFO: renamed from: c */
    private static int m32353c(InterfaceC2705i interfaceC2705i, int i8) {
        int length = interfaceC2705i.length();
        int i9 = 0;
        if (i8 < length) {
            while (i8 < length && !interfaceC2705i.mo12752b(i8) && m32363m(interfaceC2705i.charAt(i8))) {
                i9++;
                i8++;
            }
        }
        return i9;
    }

    /* JADX INFO: renamed from: d */
    private static int m32354d(InterfaceC2705i interfaceC2705i, int i8) {
        int length = interfaceC2705i.length();
        int i9 = i8;
        while (i9 < length) {
            int i10 = 0;
            while (i10 < 13 && i9 < length && !interfaceC2705i.mo12752b(i9) && m32363m(interfaceC2705i.charAt(i9))) {
                i10++;
                i9++;
            }
            if (i10 >= 13) {
                return (i9 - i8) - i10;
            }
            if (i10 <= 0) {
                if (interfaceC2705i.mo12752b(i9) || !m32366p(interfaceC2705i.charAt(i9))) {
                    break;
                }
                i9++;
            }
        }
        return i9 - i8;
    }

    /* JADX INFO: renamed from: e */
    private static void m32355e(byte[] bArr, int i8, int i9, int i10, StringBuilder sb) {
        int i11;
        if (i9 == 1 && i10 == 0) {
            sb.append((char) 913);
        } else if (i9 % 6 == 0) {
            sb.append((char) 924);
        } else {
            sb.append((char) 901);
        }
        if (i9 >= 6) {
            char[] cArr = new char[5];
            i11 = i8;
            while ((i8 + i9) - i11 >= 6) {
                long j8 = 0;
                for (int i12 = 0; i12 < 6; i12++) {
                    j8 = (j8 << 8) + ((long) (bArr[i11 + i12] & 255));
                }
                for (int i13 = 0; i13 < 5; i13++) {
                    cArr[i13] = (char) (j8 % 900);
                    j8 /= 900;
                }
                for (int i14 = 4; i14 >= 0; i14--) {
                    sb.append(cArr[i14]);
                }
                i11 += 6;
            }
        } else {
            i11 = i8;
        }
        while (i11 < i8 + i9) {
            sb.append((char) (bArr[i11] & 255));
            i11++;
        }
    }

    /* JADX INFO: renamed from: f */
    static String m32356f(String str, EnumC6736c enumC6736c, Charset charset, boolean z8) throws C1995v {
        InterfaceC2705i bVar;
        EnumC2700d enumC2700dM12719f;
        if (str.isEmpty()) {
            throw new C1995v("Empty message not allowed");
        }
        if (EnumC6736c.TEXT == enumC6736c) {
            m32351a(str, 127, "Consider specifying Compaction.AUTO instead of Compaction.TEXT");
        }
        if (charset == null && !z8) {
            m32351a(str, 255, "Consider specifying EncodeHintType.PDF417_AUTO_ECI and/or EncodeTypeHint.CHARACTER_SET");
        }
        StringBuilder sb = new StringBuilder(str.length());
        a aVar = null;
        if (z8) {
            bVar = new C2710n(str, charset, -1);
        } else {
            bVar = new b(str, aVar);
            if (charset == null) {
                charset = f29552e;
            } else if (!f29552e.equals(charset) && (enumC2700dM12719f = EnumC2700d.m12719f(charset)) != null) {
                m32360j(enumC2700dM12719f.m12723m(), sb);
            }
        }
        int length = bVar.length();
        int i8 = a.f29553a[enumC6736c.ordinal()];
        if (i8 == 1) {
            m32359i(bVar, 0, length, sb, 0);
        } else if (i8 != 2) {
            if (i8 != 3) {
                int i9 = 0;
                int iM32359i = 0;
                int i10 = 0;
                while (i9 < length) {
                    while (i9 < length && bVar.mo12752b(i9)) {
                        m32360j(bVar.mo12751a(i9), sb);
                        i9++;
                    }
                    if (i9 >= length) {
                        break;
                    }
                    int iM32353c = m32353c(bVar, i9);
                    if (iM32353c >= 13) {
                        sb.append((char) 902);
                        m32358h(bVar, i9, iM32353c, sb);
                        i9 += iM32353c;
                        iM32359i = 0;
                        i10 = 2;
                    } else {
                        int iM32354d = m32354d(bVar, i9);
                        if (iM32354d >= 5 || iM32353c == length) {
                            if (i10 != 0) {
                                sb.append((char) 900);
                                iM32359i = 0;
                                i10 = 0;
                            }
                            iM32359i = m32359i(bVar, i9, iM32354d, sb, iM32359i);
                            i9 += iM32354d;
                        } else {
                            int iM32352b = m32352b(bVar, i9, z8 ? null : charset);
                            if (iM32352b == 0) {
                                iM32352b = 1;
                            }
                            byte[] bytes = z8 ? null : bVar.subSequence(i9, i9 + iM32352b).toString().getBytes(charset);
                            if ((!(bytes == null && iM32352b == 1) && (bytes == null || bytes.length != 1)) || i10 != 0) {
                                if (z8) {
                                    m32357g(bVar, i9, i9 + iM32352b, i10, sb);
                                } else {
                                    m32355e(bytes, 0, bytes.length, i10, sb);
                                }
                                i10 = 1;
                                iM32359i = 0;
                            } else if (z8) {
                                m32357g(bVar, i9, 1, 0, sb);
                            } else {
                                m32355e(bytes, 0, 1, 0, sb);
                            }
                            i9 += iM32352b;
                        }
                    }
                }
            } else {
                sb.append((char) 902);
                m32358h(bVar, 0, length, sb);
            }
        } else if (z8) {
            m32357g(bVar, 0, bVar.length(), 0, sb);
        } else {
            byte[] bytes2 = bVar.toString().getBytes(charset);
            m32355e(bytes2, 0, bytes2.length, 1, sb);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: g */
    private static void m32357g(InterfaceC2705i interfaceC2705i, int i8, int i9, int i10, StringBuilder sb) throws C1995v {
        int iMin = Math.min(i9 + i8, interfaceC2705i.length());
        int i11 = i8;
        while (true) {
            if (i11 >= iMin || !interfaceC2705i.mo12752b(i11)) {
                int i12 = i11;
                while (i12 < iMin && !interfaceC2705i.mo12752b(i12)) {
                    i12++;
                }
                int i13 = i12 - i11;
                if (i13 <= 0) {
                    return;
                }
                m32355e(m32367q(interfaceC2705i, i11, i12), 0, i13, i11 == i8 ? i10 : 1, sb);
                i11 = i12;
            } else {
                m32360j(interfaceC2705i.mo12751a(i11), sb);
                i11++;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private static void m32358h(InterfaceC2705i interfaceC2705i, int i8, int i9, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder((i9 / 3) + 1);
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(0L);
        int i10 = 0;
        while (i10 < i9) {
            sb2.setLength(0);
            int iMin = Math.min(44, i9 - i10);
            StringBuilder sb3 = new StringBuilder();
            sb3.append("1");
            int i11 = i8 + i10;
            sb3.append((Object) interfaceC2705i.subSequence(i11, i11 + iMin));
            BigInteger bigInteger = new BigInteger(sb3.toString());
            do {
                sb2.append((char) bigInteger.mod(bigIntegerValueOf).intValue());
                bigInteger = bigInteger.divide(bigIntegerValueOf);
            } while (!bigInteger.equals(bigIntegerValueOf2));
            for (int length = sb2.length() - 1; length >= 0; length--) {
                sb.append(sb2.charAt(length));
            }
            i10 += iMin;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x000f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x010b A[EDGE_INSN: B:80:0x010b->B:60:0x010b BREAK  A[LOOP:0: B:3:0x000f->B:98:0x000f], SYNTHETIC] */
    /* JADX INFO: renamed from: i */
    private static int m32359i(InterfaceC2705i interfaceC2705i, int i8, int i9, StringBuilder sb, int i10) throws C1995v {
        StringBuilder sb2 = new StringBuilder(i9);
        int i11 = i10;
        int i12 = 0;
        while (true) {
            int i13 = i8 + i12;
            if (!interfaceC2705i.mo12752b(i13)) {
                char cCharAt = interfaceC2705i.charAt(i13);
                if (i11 == 0) {
                    if (m32362l(cCharAt)) {
                        if (cCharAt == ' ') {
                            sb2.append((char) 26);
                        } else {
                            sb2.append((char) (cCharAt - 'A'));
                        }
                    } else if (m32361k(cCharAt)) {
                        sb2.append((char) 27);
                        i11 = 1;
                    } else if (m32364n(cCharAt)) {
                        sb2.append((char) 28);
                        i11 = 2;
                    } else {
                        sb2.append((char) 29);
                        sb2.append((char) f29551d[cCharAt]);
                    }
                    i12++;
                    if (i12 >= i9) {
                        break;
                        break;
                    }
                } else {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            if (m32365o(cCharAt)) {
                                sb2.append((char) f29551d[cCharAt]);
                            } else {
                                sb2.append((char) 29);
                                i11 = 0;
                            }
                        } else if (m32364n(cCharAt)) {
                            sb2.append((char) f29550c[cCharAt]);
                        } else if (m32362l(cCharAt)) {
                            sb2.append((char) 28);
                            i11 = 0;
                        } else if (m32361k(cCharAt)) {
                            sb2.append((char) 27);
                            i11 = 1;
                        } else {
                            int i14 = i13 + 1;
                            if (i14 >= i9 || interfaceC2705i.mo12752b(i14) || !m32365o(interfaceC2705i.charAt(i14))) {
                                sb2.append((char) 29);
                                sb2.append((char) f29551d[cCharAt]);
                            } else {
                                sb2.append((char) 25);
                                i11 = 3;
                            }
                        }
                    } else if (m32361k(cCharAt)) {
                        if (cCharAt == ' ') {
                            sb2.append((char) 26);
                        } else {
                            sb2.append((char) (cCharAt - 'a'));
                        }
                    } else if (m32362l(cCharAt)) {
                        sb2.append((char) 27);
                        sb2.append((char) (cCharAt - 'A'));
                    } else if (m32364n(cCharAt)) {
                        sb2.append((char) 28);
                        i11 = 2;
                    } else {
                        sb2.append((char) 29);
                        sb2.append((char) f29551d[cCharAt]);
                    }
                    i12++;
                    if (i12 >= i9) {
                        break;
                    }
                }
            } else {
                m32360j(interfaceC2705i.mo12751a(i13), sb);
                i12++;
            }
        }
        int length = sb2.length();
        char cCharAt2 = 0;
        for (int i15 = 0; i15 < length; i15++) {
            if (i15 % 2 != 0) {
                cCharAt2 = (char) ((cCharAt2 * 30) + sb2.charAt(i15));
                sb.append(cCharAt2);
            } else {
                cCharAt2 = sb2.charAt(i15);
            }
        }
        if (length % 2 != 0) {
            sb.append((char) ((cCharAt2 * 30) + 29));
        }
        return i11;
    }

    /* JADX INFO: renamed from: j */
    private static void m32360j(int i8, StringBuilder sb) throws C1995v {
        if (i8 >= 0 && i8 < 900) {
            sb.append((char) 927);
            sb.append((char) i8);
            return;
        }
        if (i8 < 810900) {
            sb.append((char) 926);
            sb.append((char) ((i8 / 900) - 1));
            sb.append((char) (i8 % 900));
        } else if (i8 < 811800) {
            sb.append((char) 925);
            sb.append((char) (810900 - i8));
        } else {
            throw new C1995v("ECI number not in valid range from 0..811799, but was " + i8);
        }
    }

    /* JADX INFO: renamed from: k */
    private static boolean m32361k(char c9) {
        if (c9 != ' ') {
            return c9 >= 'a' && c9 <= 'z';
        }
        return true;
    }

    /* JADX INFO: renamed from: l */
    private static boolean m32362l(char c9) {
        if (c9 != ' ') {
            return c9 >= 'A' && c9 <= 'Z';
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    private static boolean m32363m(char c9) {
        return c9 >= '0' && c9 <= '9';
    }

    /* JADX INFO: renamed from: n */
    private static boolean m32364n(char c9) {
        return f29550c[c9] != -1;
    }

    /* JADX INFO: renamed from: o */
    private static boolean m32365o(char c9) {
        return f29551d[c9] != -1;
    }

    /* JADX INFO: renamed from: p */
    private static boolean m32366p(char c9) {
        if (c9 == '\t' || c9 == '\n' || c9 == '\r') {
            return true;
        }
        return c9 >= ' ' && c9 <= '~';
    }

    /* JADX INFO: renamed from: q */
    static byte[] m32367q(InterfaceC2705i interfaceC2705i, int i8, int i9) {
        byte[] bArr = new byte[i9 - i8];
        for (int i10 = i8; i10 < i9; i10++) {
            bArr[i10 - i8] = (byte) (interfaceC2705i.charAt(i10) & 255);
        }
        return bArr;
    }
}
