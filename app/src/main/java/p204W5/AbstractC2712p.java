package p204W5;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.util.Map;
import p141P5.EnumC1978e;

/* JADX INFO: renamed from: W5.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2712p {

    /* JADX INFO: renamed from: a */
    private static final Charset f11409a = Charset.defaultCharset();

    /* JADX INFO: renamed from: b */
    public static final Charset f11410b;

    /* JADX INFO: renamed from: c */
    public static final Charset f11411c;

    /* JADX INFO: renamed from: d */
    private static final Charset f11412d;

    /* JADX INFO: renamed from: e */
    private static final boolean f11413e;

    static {
        Charset charsetForName;
        Charset charsetForName2;
        Charset charsetForName3 = null;
        try {
            charsetForName = Charset.forName("SJIS");
        } catch (UnsupportedCharsetException unused) {
            charsetForName = null;
        }
        f11410b = charsetForName;
        try {
            charsetForName2 = Charset.forName("GB2312");
        } catch (UnsupportedCharsetException unused2) {
            charsetForName2 = null;
        }
        f11411c = charsetForName2;
        try {
            charsetForName3 = Charset.forName("EUC_JP");
        } catch (UnsupportedCharsetException unused3) {
        }
        f11412d = charsetForName3;
        Charset charset = f11410b;
        f11413e = (charset != null && charset.equals(f11409a)) || (charsetForName3 != null && charsetForName3.equals(f11409a));
    }

    /* JADX WARN: Code duplicated, block: B:88:0x00e1 A[PHI: r19
      0x00e1: PHI (r19v6 boolean) = (r19v5 boolean), (r19v5 boolean), (r19v5 boolean), (r19v7 boolean), (r19v7 boolean), (r19v7 boolean) binds: [B:90:0x00e7, B:92:0x00eb, B:94:0x00ef, B:82:0x00d5, B:83:0x00d7, B:85:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    public static Charset m12787a(byte[] bArr, Map map) {
        boolean z8;
        boolean z9;
        boolean z10;
        byte b9;
        byte[] bArr2 = bArr;
        if (map != null) {
            EnumC1978e enumC1978e = EnumC1978e.CHARACTER_SET;
            if (map.containsKey(enumC1978e)) {
                return Charset.forName(map.get(enumC1978e).toString());
            }
        }
        boolean z11 = true;
        int i8 = 0;
        if (bArr2.length > 2 && (((b9 = bArr2[0]) == -2 && bArr2[1] == -1) || (b9 == -1 && bArr2[1] == -2))) {
            return StandardCharsets.UTF_16;
        }
        int length = bArr2.length;
        boolean z12 = f11410b != null;
        boolean z13 = bArr2.length > 3 && bArr2[0] == -17 && bArr2[1] == -69 && bArr2[2] == -65;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        boolean z14 = z12;
        boolean z15 = true;
        while (i10 < length && (z11 || z14 || z15)) {
            byte b10 = bArr2[i10];
            int i20 = b10 & 255;
            if (z15) {
                if (i11 <= 0) {
                    z8 = z11;
                    if ((b10 & 128) != 0) {
                        if ((b10 & 64) != 0) {
                            int i21 = i11 + 1;
                            if ((b10 & 32) == 0) {
                                i13++;
                            } else {
                                i21 = i11 + 2;
                                if ((b10 & 16) == 0) {
                                    i14++;
                                } else {
                                    i11 += 3;
                                    if ((b10 & 8) == 0) {
                                        i15++;
                                    }
                                }
                            }
                            i11 = i21;
                        }
                    }
                } else if ((b10 & 128) == 0) {
                    z8 = z11;
                } else {
                    i11--;
                    z8 = z11;
                }
                z15 = false;
            } else {
                z8 = z11;
            }
            if (!z8) {
                z9 = z8;
            } else if (i20 <= 127 || i20 >= 160) {
                if (i20 > 159 && (i20 < 192 || i20 == 215 || i20 == 247)) {
                    i17++;
                }
                z9 = z8;
            } else {
                z9 = false;
            }
            if (!z14) {
                z10 = z9;
            } else if (i12 > 0) {
                z10 = z9;
                if (i20 < 64 || i20 == 127 || i20 > 252) {
                    z14 = false;
                } else {
                    i12--;
                }
            } else {
                z10 = z9;
                if (i20 == 128 || i20 == 160 || i20 > 239) {
                    z14 = false;
                } else if (i20 <= 160 || i20 >= 224) {
                    if (i20 > 127) {
                        i12++;
                        int i22 = i18 + 1;
                        if (i22 > i8) {
                            i8 = i22;
                            i18 = i8;
                        } else {
                            i18 = i22;
                        }
                    } else {
                        i18 = 0;
                    }
                    i19 = 0;
                } else {
                    i9++;
                    int i23 = i19 + 1;
                    if (i23 > i16) {
                        i16 = i23;
                        i19 = i16;
                    } else {
                        i19 = i23;
                    }
                    i18 = 0;
                }
            }
            i10++;
            bArr2 = bArr;
            z11 = z10;
        }
        boolean z16 = z11;
        if (z15 && i11 > 0) {
            z15 = false;
        }
        if (z14 && i12 > 0) {
            z14 = false;
        }
        if (z15 && (z13 || i13 + i14 + i15 > 0)) {
            return StandardCharsets.UTF_8;
        }
        if (z14 && (f11413e || i16 >= 3 || i8 >= 3)) {
            return f11410b;
        }
        if (z16 && z14) {
            return (!(i16 == 2 && i9 == 2) && i17 * 10 < length) ? StandardCharsets.ISO_8859_1 : f11410b;
        }
        if (z16) {
            return StandardCharsets.ISO_8859_1;
        }
        if (z14) {
            return f11410b;
        }
        return z15 ? StandardCharsets.UTF_8 : f11409a;
    }
}
