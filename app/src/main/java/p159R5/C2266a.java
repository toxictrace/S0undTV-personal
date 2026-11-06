package p159R5;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import p141P5.C1981h;
import p150Q5.C2189a;
import p204W5.C2698b;
import p204W5.C2701e;
import p204W5.EnumC2700d;
import p222Y5.C2975a;
import p222Y5.C2977c;
import p222Y5.C2979e;

/* JADX INFO: renamed from: R5.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2266a {

    /* JADX INFO: renamed from: b */
    private static final String[] f9587b = {"CTRL_PS", " ", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "CTRL_LL", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* JADX INFO: renamed from: c */
    private static final String[] f9588c = {"CTRL_PS", " ", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "CTRL_US", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* JADX INFO: renamed from: d */
    private static final String[] f9589d = {"CTRL_PS", " ", "\u0001", "\u0002", "\u0003", "\u0004", "\u0005", "\u0006", "\u0007", "\b", "\t", "\n", "\u000b", "\f", "\r", "\u001b", "\u001c", "\u001d", "\u001e", "\u001f", "@", "\\", "^", "_", "`", "|", "~", "\u007f", "CTRL_LL", "CTRL_UL", "CTRL_PL", "CTRL_BS"};

    /* JADX INFO: renamed from: e */
    private static final String[] f9590e = {"FLG(n)", "\r", "\r\n", ". ", ", ", ": ", "!", "\"", "#", "$", "%", "&", "'", "(", ")", "*", "+", ",", "-", ".", "/", ":", ";", "<", "=", ">", "?", "[", "]", "{", "}", "CTRL_UL"};

    /* JADX INFO: renamed from: f */
    private static final String[] f9591f = {"CTRL_PS", " ", "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", ",", ".", "CTRL_UL", "CTRL_US"};

    /* JADX INFO: renamed from: g */
    private static final Charset f9592g = StandardCharsets.ISO_8859_1;

    /* JADX INFO: renamed from: a */
    private C2189a f9593a;

    /* JADX INFO: renamed from: R5.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a {

        /* JADX INFO: renamed from: a */
        private final boolean[] f9594a;

        /* JADX INFO: renamed from: b */
        private final int f9595b;

        /* JADX INFO: renamed from: c */
        private final int f9596c;

        a(boolean[] zArr, int i8, int i9) {
            this.f9594a = zArr;
            this.f9595b = i8;
            this.f9596c = i9;
        }
    }

    /* JADX INFO: renamed from: R5.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private enum b {
        UPPER,
        LOWER,
        MIXED,
        DIGIT,
        PUNCT,
        BINARY
    }

    /* JADX INFO: renamed from: a */
    static byte[] m10666a(boolean[] zArr) {
        int length = (zArr.length + 7) / 8;
        byte[] bArr = new byte[length];
        for (int i8 = 0; i8 < length; i8++) {
            bArr[i8] = m10672h(zArr, i8 * 8);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: b */
    private a m10667b(boolean[] zArr) throws C1981h {
        int i8;
        C2975a c2975a;
        if (this.f9593a.m10330e() <= 2) {
            c2975a = C2975a.f12450j;
            i8 = 6;
        } else {
            i8 = 8;
            if (this.f9593a.m10330e() <= 8) {
                c2975a = C2975a.f12454n;
            } else if (this.f9593a.m10330e() <= 22) {
                c2975a = C2975a.f12449i;
                i8 = 10;
            } else {
                c2975a = C2975a.f12448h;
                i8 = 12;
            }
        }
        int iM10329d = this.f9593a.m10329d();
        int length = zArr.length / i8;
        if (length < iM10329d) {
            throw C1981h.m9421a();
        }
        int length2 = zArr.length % i8;
        int[] iArr = new int[length];
        int i9 = 0;
        while (i9 < length) {
            iArr[i9] = m10673i(zArr, length2, i8);
            i9++;
            length2 += i8;
        }
        try {
            C2977c c2977c = new C2977c(c2975a);
            int i10 = length - iM10329d;
            int iM13796a = c2977c.m13796a(iArr, i10);
            int i11 = 1 << i8;
            int i12 = i11 - 1;
            int i13 = 0;
            for (int i14 = 0; i14 < iM10329d; i14++) {
                int i15 = iArr[i14];
                if (i15 == 0 || i15 == i12) {
                    throw C1981h.m9421a();
                }
                if (i15 == 1 || i15 == i11 - 2) {
                    i13++;
                }
            }
            boolean[] zArr2 = new boolean[(iM10329d * i8) - i13];
            int i16 = 0;
            for (int i17 = 0; i17 < iM10329d; i17++) {
                int i18 = iArr[i17];
                if (i18 == 1 || i18 == i11 - 2) {
                    Arrays.fill(zArr2, i16, (i16 + i8) - 1, i18 > 1);
                    i16 += i8 - 1;
                } else {
                    int i19 = i8 - 1;
                    while (i19 >= 0) {
                        int i20 = i16 + 1;
                        zArr2[i16] = (i18 & (1 << i19)) != 0;
                        i19--;
                        i16 = i20;
                    }
                }
            }
            return new a(zArr2, iM13796a, (i10 * 100) / length);
        } catch (C2979e e9) {
            throw C1981h.m9422b(e9);
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean[] m10668d(C2698b c2698b) {
        boolean zM10331f = this.f9593a.m10331f();
        int iM10330e = this.f9593a.m10330e();
        int i8 = (zM10331f ? 11 : 14) + (iM10330e * 4);
        int[] iArr = new int[i8];
        boolean[] zArr = new boolean[m10674j(iM10330e, zM10331f)];
        int i9 = 2;
        if (zM10331f) {
            for (int i10 = 0; i10 < i8; i10++) {
                iArr[i10] = i10;
            }
        } else {
            int i11 = i8 / 2;
            int i12 = ((i8 + 1) + (((i11 - 1) / 15) * 2)) / 2;
            for (int i13 = 0; i13 < i11; i13++) {
                int i14 = (i13 / 15) + i13;
                iArr[(i11 - i13) - 1] = (i12 - i14) - 1;
                iArr[i11 + i13] = i14 + i12 + 1;
            }
        }
        int i15 = 0;
        int i16 = 0;
        while (i15 < iM10330e) {
            int i17 = ((iM10330e - i15) * 4) + (zM10331f ? 9 : 12);
            int i18 = i15 * 2;
            int i19 = (i8 - 1) - i18;
            int i20 = 0;
            while (i20 < i17) {
                int i21 = i20 * 2;
                int i22 = 0;
                while (i22 < i9) {
                    int i23 = i18 + i22;
                    int i24 = i18 + i20;
                    zArr[i16 + i21 + i22] = c2698b.m12700g(iArr[i23], iArr[i24]);
                    int i25 = i19 - i22;
                    zArr[(i17 * 2) + i16 + i21 + i22] = c2698b.m12700g(iArr[i24], iArr[i25]);
                    int i26 = iArr[i25];
                    int i27 = i19 - i20;
                    zArr[(i17 * 4) + i16 + i21 + i22] = c2698b.m12700g(i26, iArr[i27]);
                    zArr[(i17 * 6) + i16 + i21 + i22] = c2698b.m12700g(iArr[i27], iArr[i23]);
                    i22++;
                    i9 = 2;
                }
                i20++;
                i9 = 2;
            }
            i16 += i17 * 8;
            i15++;
            i9 = 2;
        }
        return zArr;
    }

    /* JADX INFO: renamed from: e */
    private static String m10669e(b bVar, int i8) {
        int iOrdinal = bVar.ordinal();
        if (iOrdinal == 0) {
            return f9587b[i8];
        }
        if (iOrdinal == 1) {
            return f9588c[i8];
        }
        if (iOrdinal == 2) {
            return f9589d[i8];
        }
        if (iOrdinal == 3) {
            return f9591f[i8];
        }
        if (iOrdinal == 4) {
            return f9590e[i8];
        }
        throw new IllegalStateException("Bad table");
    }

    /* JADX INFO: renamed from: f */
    private static String m10670f(boolean[] zArr) throws C1981h {
        int length = zArr.length;
        b bVar = b.UPPER;
        StringBuilder sb = new StringBuilder((zArr.length - 5) / 4);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Charset charsetM12722k = f9592g;
        int i8 = 0;
        b bVarM10671g = bVar;
        while (i8 < length) {
            if (bVar != b.BINARY) {
                int i9 = bVar == b.DIGIT ? 4 : 5;
                if (length - i8 < i9) {
                    break;
                }
                int iM10673i = m10673i(zArr, i8, i9);
                i8 += i9;
                String strM10669e = m10669e(bVar, iM10673i);
                if ("FLG(n)".equals(strM10669e)) {
                    if (length - i8 < 3) {
                        break;
                    }
                    int iM10673i2 = m10673i(zArr, i8, 3);
                    i8 += 3;
                    try {
                        sb.append(byteArrayOutputStream.toString(charsetM12722k.name()));
                        byteArrayOutputStream.reset();
                        if (iM10673i2 == 0) {
                            sb.append((char) 29);
                        } else {
                            if (iM10673i2 == 7) {
                                throw C1981h.m9421a();
                            }
                            if (length - i8 >= iM10673i2 * 4) {
                                int i10 = 0;
                                while (true) {
                                    int i11 = iM10673i2 - 1;
                                    if (iM10673i2 <= 0) {
                                        EnumC2700d enumC2700dM12721j = EnumC2700d.m12721j(i10);
                                        if (enumC2700dM12721j == null) {
                                            throw C1981h.m9421a();
                                        }
                                        charsetM12722k = enumC2700dM12721j.m12722k();
                                        break;
                                    }
                                    int iM10673i3 = m10673i(zArr, i8, 4);
                                    i8 += 4;
                                    if (iM10673i3 < 2 || iM10673i3 > 11) {
                                        throw C1981h.m9421a();
                                    }
                                    i10 = (i10 * 10) + (iM10673i3 - 2);
                                    iM10673i2 = i11;
                                }
                            }
                        }
                    } catch (UnsupportedEncodingException e9) {
                        throw new IllegalStateException(e9);
                    }
                } else if (strM10669e.startsWith("CTRL_")) {
                    bVarM10671g = m10671g(strM10669e.charAt(5));
                    if (strM10669e.charAt(6) != 'L') {
                        bVarM10671g = bVar;
                        bVar = bVarM10671g;
                    }
                } else {
                    byte[] bytes = strM10669e.getBytes(StandardCharsets.US_ASCII);
                    byteArrayOutputStream.write(bytes, 0, bytes.length);
                }
                bVar = bVarM10671g;
            } else {
                if (length - i8 < 5) {
                    break;
                }
                int iM10673i4 = m10673i(zArr, i8, 5);
                int i12 = i8 + 5;
                if (iM10673i4 == 0) {
                    if (length - i12 < 11) {
                        break;
                    }
                    iM10673i4 = m10673i(zArr, i12, 11) + 31;
                    i12 = i8 + 16;
                }
                int i13 = 0;
                while (true) {
                    if (i13 >= iM10673i4) {
                        i8 = i12;
                        break;
                    }
                    if (length - i12 < 8) {
                        i8 = length;
                        break;
                    }
                    byteArrayOutputStream.write((byte) m10673i(zArr, i12, 8));
                    i12 += 8;
                    i13++;
                }
                bVar = bVarM10671g;
            }
        }
        try {
            sb.append(byteArrayOutputStream.toString(charsetM12722k.name()));
            return sb.toString();
        } catch (UnsupportedEncodingException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: renamed from: g */
    private static b m10671g(char c9) {
        if (c9 == 'B') {
            return b.BINARY;
        }
        if (c9 == 'D') {
            return b.DIGIT;
        }
        if (c9 == 'P') {
            return b.PUNCT;
        }
        if (c9 != 'L') {
            return c9 != 'M' ? b.UPPER : b.MIXED;
        }
        return b.LOWER;
    }

    /* JADX INFO: renamed from: h */
    private static byte m10672h(boolean[] zArr, int i8) {
        int length = zArr.length - i8;
        return (byte) (length >= 8 ? m10673i(zArr, i8, 8) : m10673i(zArr, i8, length) << (8 - length));
    }

    /* JADX INFO: renamed from: i */
    private static int m10673i(boolean[] zArr, int i8, int i9) {
        int i10 = 0;
        for (int i11 = i8; i11 < i8 + i9; i11++) {
            i10 <<= 1;
            if (zArr[i11]) {
                i10 |= 1;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: j */
    private static int m10674j(int i8, boolean z8) {
        return ((z8 ? 88 : 112) + (i8 * 16)) * i8;
    }

    /* JADX INFO: renamed from: c */
    public C2701e m10675c(C2189a c2189a) throws C1981h {
        this.f9593a = c2189a;
        a aVarM10667b = m10667b(m10668d(c2189a.m12742a()));
        C2701e c2701e = new C2701e(m10666a(aVarM10667b.f9594a), m10670f(aVarM10667b.f9594a), null, String.format("%d%%", Integer.valueOf(aVarM10667b.f9596c)));
        c2701e.m12738o(aVarM10667b.f9594a.length);
        c2701e.m12737n(Integer.valueOf(aVarM10667b.f9595b));
        return c2701e;
    }
}
