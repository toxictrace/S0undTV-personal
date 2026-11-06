package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3533j0 {

    /* JADX INFO: renamed from: a */
    private static final b f15280a;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public static void m16690h(byte b9, byte b10, byte b11, byte b12, char[] cArr, int i8) throws C3547v {
            if (m16695m(b10) || (((b9 << 28) + (b10 + 112)) >> 30) != 0 || m16695m(b11) || m16695m(b12)) {
                throw C3547v.m16804d();
            }
            int iM16700r = ((b9 & 7) << 18) | (m16700r(b10) << 12) | (m16700r(b11) << 6) | m16700r(b12);
            cArr[i8] = m16694l(iM16700r);
            cArr[i8 + 1] = m16699q(iM16700r);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static void m16691i(byte b9, char[] cArr, int i8) {
            cArr[i8] = (char) b9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public static void m16692j(byte b9, byte b10, byte b11, char[] cArr, int i8) throws C3547v {
            if (m16695m(b10) || ((b9 == -32 && b10 < -96) || ((b9 == -19 && b10 >= -96) || m16695m(b11)))) {
                throw C3547v.m16804d();
            }
            cArr[i8] = (char) (((b9 & 15) << 12) | (m16700r(b10) << 6) | m16700r(b11));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public static void m16693k(byte b9, byte b10, char[] cArr, int i8) throws C3547v {
            if (b9 < -62 || m16695m(b10)) {
                throw C3547v.m16804d();
            }
            cArr[i8] = (char) (((b9 & 31) << 6) | m16700r(b10));
        }

        /* JADX INFO: renamed from: l */
        private static char m16694l(int i8) {
            return (char) ((i8 >>> 10) + 55232);
        }

        /* JADX INFO: renamed from: m */
        private static boolean m16695m(byte b9) {
            return b9 > -65;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public static boolean m16696n(byte b9) {
            return b9 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public static boolean m16697o(byte b9) {
            return b9 < -16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public static boolean m16698p(byte b9) {
            return b9 < -32;
        }

        /* JADX INFO: renamed from: q */
        private static char m16699q(int i8) {
            return (char) ((i8 & 1023) + 56320);
        }

        /* JADX INFO: renamed from: r */
        private static int m16700r(byte b9) {
            return b9 & 63;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static abstract class b {
        b() {
        }

        /* JADX INFO: renamed from: a */
        abstract String mo16701a(byte[] bArr, int i8, int i9);

        /* JADX INFO: renamed from: b */
        abstract int mo16702b(String str, byte[] bArr, int i8, int i9);
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j0$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c extends b {
        c() {
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3533j0.b
        /* JADX INFO: renamed from: a */
        String mo16701a(byte[] bArr, int i8, int i9) throws C3547v {
            if ((i8 | i9 | ((bArr.length - i8) - i9)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i8), Integer.valueOf(i9)));
            }
            int i10 = i8 + i9;
            char[] cArr = new char[i9];
            int i11 = 0;
            while (i8 < i10) {
                byte b9 = bArr[i8];
                if (!a.m16696n(b9)) {
                    break;
                }
                i8++;
                a.m16691i(b9, cArr, i11);
                i11++;
            }
            int i12 = i11;
            while (i8 < i10) {
                int i13 = i8 + 1;
                byte b10 = bArr[i8];
                if (a.m16696n(b10)) {
                    int i14 = i12 + 1;
                    a.m16691i(b10, cArr, i12);
                    while (i13 < i10) {
                        byte b11 = bArr[i13];
                        if (!a.m16696n(b11)) {
                            break;
                        }
                        i13++;
                        a.m16691i(b11, cArr, i14);
                        i14++;
                    }
                    i12 = i14;
                    i8 = i13;
                } else if (a.m16698p(b10)) {
                    if (i13 >= i10) {
                        throw C3547v.m16804d();
                    }
                    i8 += 2;
                    a.m16693k(b10, bArr[i13], cArr, i12);
                    i12++;
                } else if (a.m16697o(b10)) {
                    if (i13 >= i10 - 1) {
                        throw C3547v.m16804d();
                    }
                    int i15 = i8 + 2;
                    i8 += 3;
                    a.m16692j(b10, bArr[i13], bArr[i15], cArr, i12);
                    i12++;
                } else {
                    if (i13 >= i10 - 2) {
                        throw C3547v.m16804d();
                    }
                    byte b12 = bArr[i13];
                    int i16 = i8 + 3;
                    byte b13 = bArr[i8 + 2];
                    i8 += 4;
                    a.m16690h(b10, b12, b13, bArr[i16], cArr, i12);
                    i12 += 2;
                }
            }
            return new String(cArr, 0, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3533j0.b
        /* JADX INFO: renamed from: b */
        int mo16702b(String str, byte[] bArr, int i8, int i9) {
            int i10;
            int i11;
            char cCharAt;
            int length = str.length();
            int i12 = i9 + i8;
            int i13 = 0;
            while (i13 < length && (i11 = i13 + i8) < i12 && (cCharAt = str.charAt(i13)) < 128) {
                bArr[i11] = (byte) cCharAt;
                i13++;
            }
            if (i13 == length) {
                return i8 + length;
            }
            int i14 = i8 + i13;
            while (i13 < length) {
                char cCharAt2 = str.charAt(i13);
                if (cCharAt2 < 128 && i14 < i12) {
                    bArr[i14] = (byte) cCharAt2;
                    i14++;
                } else if (cCharAt2 < 2048 && i14 <= i12 - 2) {
                    int i15 = i14 + 1;
                    bArr[i14] = (byte) ((cCharAt2 >>> 6) | 960);
                    i14 += 2;
                    bArr[i15] = (byte) ((cCharAt2 & '?') | 128);
                } else {
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i14 > i12 - 3) {
                        if (i14 > i12 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i10 = i13 + 1) == str.length() || !Character.isSurrogatePair(cCharAt2, str.charAt(i10)))) {
                                throw new d(i13, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i14);
                        }
                        int i16 = i13 + 1;
                        if (i16 != str.length()) {
                            char cCharAt3 = str.charAt(i16);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                bArr[i14] = (byte) ((codePoint >>> 18) | 240);
                                bArr[i14 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                int i17 = i14 + 3;
                                bArr[i14 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                i14 += 4;
                                bArr[i17] = (byte) ((codePoint & 63) | 128);
                                i13 = i16;
                            } else {
                                i13 = i16;
                            }
                        }
                        throw new d(i13 - 1, length);
                    }
                    bArr[i14] = (byte) ((cCharAt2 >>> '\f') | 480);
                    int i18 = i14 + 2;
                    bArr[i14 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                    i14 += 3;
                    bArr[i18] = (byte) ((cCharAt2 & '?') | 128);
                }
                i13++;
            }
            return i14;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j0$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class d extends IllegalArgumentException {
        d(int i8, int i9) {
            super("Unpaired surrogate at index " + i8 + " of " + i9);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j0$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class e extends b {
        e() {
        }

        /* JADX INFO: renamed from: c */
        static boolean m16703c() {
            return AbstractC3531i0.m16557B() && AbstractC3531i0.m16558C();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3533j0.b
        /* JADX INFO: renamed from: a */
        String mo16701a(byte[] bArr, int i8, int i9) throws C3547v {
            Charset charset = AbstractC3546u.f15414b;
            String str = new String(bArr, i8, i9, charset);
            if (str.indexOf(65533) >= 0 && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i8, i9 + i8))) {
                throw C3547v.m16804d();
            }
            return str;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3533j0.b
        /* JADX INFO: renamed from: b */
        int mo16702b(String str, byte[] bArr, int i8, int i9) {
            long j8;
            long j9;
            long j10;
            int i10;
            char cCharAt;
            long j11 = i8;
            long j12 = ((long) i9) + j11;
            int length = str.length();
            if (length > i9 || bArr.length - i9 < i8) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(length - 1) + " at index " + (i8 + i9));
            }
            int i11 = 0;
            while (true) {
                j8 = 1;
                if (i11 >= length || (cCharAt = str.charAt(i11)) >= 128) {
                    break;
                }
                AbstractC3531i0.m16563H(bArr, j11, (byte) cCharAt);
                i11++;
                j11 = 1 + j11;
            }
            if (i11 == length) {
                return (int) j11;
            }
            while (i11 < length) {
                char cCharAt2 = str.charAt(i11);
                if (cCharAt2 < 128 && j11 < j12) {
                    AbstractC3531i0.m16563H(bArr, j11, (byte) cCharAt2);
                    j10 = j12;
                    j9 = j8;
                    j11 += j8;
                } else if (cCharAt2 >= 2048 || j11 > j12 - 2) {
                    j9 = j8;
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || j11 > j12 - 3) {
                        j10 = j12;
                        if (j11 > j10 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i10 = i11 + 1) == length || !Character.isSurrogatePair(cCharAt2, str.charAt(i10)))) {
                                throw new d(i11, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + j11);
                        }
                        int i12 = i11 + 1;
                        if (i12 != length) {
                            char cCharAt3 = str.charAt(i12);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                AbstractC3531i0.m16563H(bArr, j11, (byte) ((codePoint >>> 18) | 240));
                                AbstractC3531i0.m16563H(bArr, j11 + j9, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j13 = j11 + 3;
                                AbstractC3531i0.m16563H(bArr, j11 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                j11 += 4;
                                AbstractC3531i0.m16563H(bArr, j13, (byte) ((codePoint & 63) | 128));
                                i11 = i12;
                            } else {
                                i11 = i12;
                            }
                        }
                        throw new d(i11 - 1, length);
                    }
                    AbstractC3531i0.m16563H(bArr, j11, (byte) ((cCharAt2 >>> '\f') | 480));
                    j10 = j12;
                    long j14 = j11 + 2;
                    AbstractC3531i0.m16563H(bArr, j11 + j9, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    j11 += 3;
                    AbstractC3531i0.m16563H(bArr, j14, (byte) ((cCharAt2 & '?') | 128));
                } else {
                    j9 = j8;
                    long j15 = j11 + j9;
                    AbstractC3531i0.m16563H(bArr, j11, (byte) ((cCharAt2 >>> 6) | 960));
                    j11 += 2;
                    AbstractC3531i0.m16563H(bArr, j15, (byte) ((cCharAt2 & '?') | 128));
                    j10 = j12;
                }
                i11++;
                j8 = j9;
                j12 = j10;
            }
            return (int) j11;
        }
    }

    static {
        f15280a = (!e.m16703c() || AbstractC3520d.m16286c()) ? new c() : new e();
    }

    /* JADX INFO: renamed from: a */
    static String m16679a(byte[] bArr, int i8, int i9) {
        return f15280a.mo16701a(bArr, i8, i9);
    }

    /* JADX INFO: renamed from: b */
    static int m16680b(String str, byte[] bArr, int i8, int i9) {
        return f15280a.mo16702b(str, bArr, i8, i9);
    }

    /* JADX INFO: renamed from: c */
    static int m16681c(String str) {
        int length = str.length();
        int i8 = 0;
        while (i8 < length && str.charAt(i8) < 128) {
            i8++;
        }
        int iM16682d = length;
        while (i8 < length) {
            char cCharAt = str.charAt(i8);
            if (cCharAt >= 2048) {
                iM16682d += m16682d(str, i8);
                break;
            }
            iM16682d += (127 - cCharAt) >>> 31;
            i8++;
        }
        if (iM16682d >= length) {
            return iM16682d;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) iM16682d) + 4294967296L));
    }

    /* JADX INFO: renamed from: d */
    private static int m16682d(String str, int i8) {
        int length = str.length();
        int i9 = 0;
        while (i8 < length) {
            char cCharAt = str.charAt(i8);
            if (cCharAt < 2048) {
                i9 += (127 - cCharAt) >>> 31;
            } else {
                i9 += 2;
                if (55296 <= cCharAt && cCharAt <= 57343) {
                    if (Character.codePointAt(str, i8) < 65536) {
                        throw new d(i8, length);
                    }
                    i8++;
                }
            }
            i8++;
        }
        return i9;
    }
}
