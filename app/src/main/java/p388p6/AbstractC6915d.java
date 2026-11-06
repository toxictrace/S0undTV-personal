package p388p6;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import org.joda.time.DateTimeConstants;
import p141P5.C1981h;
import p204W5.AbstractC2712p;
import p204W5.C2699c;
import p204W5.C2701e;
import p204W5.EnumC2700d;

/* JADX INFO: renamed from: p6.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC6915d {

    /* JADX INFO: renamed from: a */
    private static final char[] f29915a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    /* JADX INFO: renamed from: p6.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f29916a;

        static {
            int[] iArr = new int[EnumC6919h.values().length];
            f29916a = iArr;
            try {
                iArr[EnumC6919h.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29916a[EnumC6919h.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f29916a[EnumC6919h.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f29916a[EnumC6919h.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f29916a[EnumC6919h.TERMINATOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f29916a[EnumC6919h.FNC1_FIRST_POSITION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f29916a[EnumC6919h.FNC1_SECOND_POSITION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f29916a[EnumC6919h.STRUCTURED_APPEND.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f29916a[EnumC6919h.ECI.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f29916a[EnumC6919h.HANZI.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:42:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:44:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00da  */
    /* JADX WARN: Code duplicated, block: B:50:0x00dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00df  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ff A[LOOP:0: B:64:0x001e->B:61:0x00ff, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x00c8 A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    static C2701e m32821a(byte[] bArr, C6921j c6921j, EnumC6917f enumC6917f, Map map) throws C1981h {
        int i8;
        int i9;
        String string;
        byte[] bArr2 = bArr;
        C2699c c2699c = new C2699c(bArr2);
        StringBuilder sb = new StringBuilder(50);
        int i10 = 1;
        ArrayList arrayList = new ArrayList(1);
        int iM12717d = -1;
        int iM12717d2 = -1;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        EnumC2700d enumC2700dM12721j = null;
        while (true) {
            try {
                EnumC6919h enumC6919hM32841f = c2699c.m12714a() < 4 ? EnumC6919h.TERMINATOR : EnumC6919h.m32841f(c2699c.m12717d(4));
                int[] iArr = a.f29916a;
                switch (iArr[enumC6919hM32841f.ordinal()]) {
                    case 5:
                        i8 = 4;
                        if (enumC6919hM32841f == EnumC6919h.TERMINATOR) {
                            if (enumC2700dM12721j != null) {
                                if (z9) {
                                    i9 = i8;
                                } else if (z10) {
                                    i10 = 6;
                                    i9 = i10;
                                } else {
                                    i9 = 2;
                                }
                            } else if (z9) {
                                i9 = 3;
                            } else {
                                if (z10) {
                                    i10 = 5;
                                }
                                i9 = i10;
                            }
                            String string2 = sb.toString();
                            if (arrayList.isEmpty()) {
                                arrayList = null;
                            }
                            if (enumC6917f == null) {
                                string = null;
                            } else {
                                string = enumC6917f.toString();
                            }
                            return new C2701e(bArr2, string2, arrayList, string, iM12717d, iM12717d2, i9);
                        }
                        bArr2 = bArr;
                        break;
                    case 6:
                        enumC6919hM32841f = enumC6919hM32841f;
                        i8 = 4;
                        z8 = true;
                        z9 = true;
                        if (enumC6919hM32841f == EnumC6919h.TERMINATOR) {
                            if (enumC2700dM12721j != null) {
                                if (z9) {
                                    i9 = i8;
                                } else if (z10) {
                                    i10 = 6;
                                    i9 = i10;
                                } else {
                                    i9 = 2;
                                }
                            } else if (z9) {
                                i9 = 3;
                            } else {
                                if (z10) {
                                    i10 = 5;
                                }
                                i9 = i10;
                            }
                            String string3 = sb.toString();
                            if (arrayList.isEmpty()) {
                                arrayList = null;
                            }
                            if (enumC6917f == null) {
                                string = null;
                            } else {
                                string = enumC6917f.toString();
                            }
                            return new C2701e(bArr2, string3, arrayList, string, iM12717d, iM12717d2, i9);
                        }
                        bArr2 = bArr;
                        break;
                    case 7:
                        enumC6919hM32841f = enumC6919hM32841f;
                        i8 = 4;
                        z8 = true;
                        z10 = true;
                        if (enumC6919hM32841f == EnumC6919h.TERMINATOR) {
                            if (enumC2700dM12721j != null) {
                                if (z9) {
                                    i9 = i8;
                                } else if (z10) {
                                    i10 = 6;
                                    i9 = i10;
                                } else {
                                    i9 = 2;
                                }
                            } else if (z9) {
                                i9 = 3;
                            } else {
                                if (z10) {
                                    i10 = 5;
                                }
                                i9 = i10;
                            }
                            String string4 = sb.toString();
                            if (arrayList.isEmpty()) {
                                arrayList = null;
                            }
                            if (enumC6917f == null) {
                                string = null;
                            } else {
                                string = enumC6917f.toString();
                            }
                            return new C2701e(bArr2, string4, arrayList, string, iM12717d, iM12717d2, i9);
                        }
                        bArr2 = bArr;
                        break;
                    case 8:
                        enumC6919hM32841f = enumC6919hM32841f;
                        i8 = 4;
                        if (c2699c.m12714a() < 16) {
                            throw C1981h.m9421a();
                        }
                        iM12717d = c2699c.m12717d(8);
                        iM12717d2 = c2699c.m12717d(8);
                        if (enumC6919hM32841f == EnumC6919h.TERMINATOR) {
                            if (enumC2700dM12721j != null) {
                                if (z9) {
                                    i9 = i8;
                                } else if (z10) {
                                    i10 = 6;
                                    i9 = i10;
                                } else {
                                    i9 = 2;
                                }
                            } else if (z9) {
                                i9 = 3;
                            } else {
                                if (z10) {
                                    i10 = 5;
                                }
                                i9 = i10;
                            }
                            String string5 = sb.toString();
                            if (arrayList.isEmpty()) {
                                arrayList = null;
                            }
                            if (enumC6917f == null) {
                                string = null;
                            } else {
                                string = enumC6917f.toString();
                            }
                            return new C2701e(bArr2, string5, arrayList, string, iM12717d, iM12717d2, i9);
                        }
                        bArr2 = bArr;
                        break;
                        break;
                    case DateTimeConstants.SEPTEMBER /* 9 */:
                        enumC6919hM32841f = enumC6919hM32841f;
                        i8 = 4;
                        enumC2700dM12721j = EnumC2700d.m12721j(m32827g(c2699c));
                        if (enumC2700dM12721j == null) {
                            throw C1981h.m9421a();
                        }
                        if (enumC6919hM32841f == EnumC6919h.TERMINATOR) {
                            if (enumC2700dM12721j != null) {
                                if (z9) {
                                    i9 = i8;
                                } else if (z10) {
                                    i10 = 6;
                                    i9 = i10;
                                } else {
                                    i9 = 2;
                                }
                            } else if (z9) {
                                i9 = 3;
                            } else {
                                if (z10) {
                                    i10 = 5;
                                }
                                i9 = i10;
                            }
                            String string6 = sb.toString();
                            if (arrayList.isEmpty()) {
                                arrayList = null;
                            }
                            if (enumC6917f == null) {
                                string = null;
                            } else {
                                string = enumC6917f.toString();
                            }
                            return new C2701e(bArr2, string6, arrayList, string, iM12717d, iM12717d2, i9);
                        }
                        bArr2 = bArr;
                        break;
                        break;
                    case DateTimeConstants.OCTOBER /* 10 */:
                        enumC6919hM32841f = enumC6919hM32841f;
                        i8 = 4;
                        int iM12717d3 = c2699c.m12717d(4);
                        int iM12717d4 = c2699c.m12717d(enumC6919hM32841f.m32843j(c6921j));
                        if (iM12717d3 == 1) {
                            m32824d(c2699c, sb, iM12717d4);
                        }
                        if (enumC6919hM32841f == EnumC6919h.TERMINATOR) {
                            if (enumC2700dM12721j != null) {
                                if (z9) {
                                    i9 = i8;
                                } else if (z10) {
                                    i10 = 6;
                                    i9 = i10;
                                } else {
                                    i9 = 2;
                                }
                            } else if (z9) {
                                i9 = 3;
                            } else {
                                if (z10) {
                                    i10 = 5;
                                }
                                i9 = i10;
                            }
                            String string7 = sb.toString();
                            if (arrayList.isEmpty()) {
                                arrayList = null;
                            }
                            if (enumC6917f == null) {
                                string = null;
                            } else {
                                string = enumC6917f.toString();
                            }
                            return new C2701e(bArr2, string7, arrayList, string, iM12717d, iM12717d2, i9);
                        }
                        bArr2 = bArr;
                        break;
                    default:
                        int iM12717d5 = c2699c.m12717d(enumC6919hM32841f.m32843j(c6921j));
                        int i11 = iArr[enumC6919hM32841f.ordinal()];
                        if (i11 == 1) {
                            m32826f(c2699c, sb, iM12717d5);
                        } else if (i11 == 2) {
                            m32822b(c2699c, sb, iM12717d5, z8);
                        } else if (i11 == 3) {
                            m32823c(c2699c, sb, iM12717d5, enumC2700dM12721j, arrayList, map);
                        } else {
                            if (i11 != 4) {
                                throw C1981h.m9421a();
                            }
                            m32825e(c2699c, sb, iM12717d5);
                        }
                        i8 = 4;
                        if (enumC6919hM32841f == EnumC6919h.TERMINATOR) {
                            if (enumC2700dM12721j != null) {
                                if (z9) {
                                    i9 = i8;
                                } else if (z10) {
                                    i10 = 6;
                                    i9 = i10;
                                } else {
                                    i9 = 2;
                                }
                            } else if (z9) {
                                i9 = 3;
                            } else {
                                if (z10) {
                                    i10 = 5;
                                }
                                i9 = i10;
                            }
                            String string8 = sb.toString();
                            if (arrayList.isEmpty()) {
                                arrayList = null;
                            }
                            if (enumC6917f == null) {
                                string = null;
                            } else {
                                string = enumC6917f.toString();
                            }
                            return new C2701e(bArr2, string8, arrayList, string, iM12717d, iM12717d2, i9);
                        }
                        bArr2 = bArr;
                        break;
                }
            } catch (IllegalArgumentException unused) {
                throw C1981h.m9421a();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX INFO: renamed from: b */
    private static void m32822b(C2699c c2699c, StringBuilder sb, int i8, boolean z8) throws C1981h {
        while (i8 > 1) {
            if (c2699c.m12714a() < 11) {
                throw C1981h.m9421a();
            }
            int iM12717d = c2699c.m12717d(11);
            sb.append(m32828h(iM12717d / 45));
            sb.append(m32828h(iM12717d % 45));
            i8 -= 2;
        }
        if (i8 == 1) {
            if (c2699c.m12714a() < 6) {
                throw C1981h.m9421a();
            }
            sb.append(m32828h(c2699c.m12717d(6)));
        }
        if (z8) {
            for (int length = sb.length(); length < sb.length(); length++) {
                if (sb.charAt(length) == '%') {
                    if (length < sb.length() - 1) {
                        int i9 = length + 1;
                        if (sb.charAt(i9) == '%') {
                            sb.deleteCharAt(i9);
                        } else {
                            sb.setCharAt(length, (char) 29);
                        }
                    } else {
                        sb.setCharAt(length, (char) 29);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m32823c(C2699c c2699c, StringBuilder sb, int i8, EnumC2700d enumC2700d, Collection collection, Map map) throws C1981h {
        if (i8 * 8 > c2699c.m12714a()) {
            throw C1981h.m9421a();
        }
        byte[] bArr = new byte[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            bArr[i9] = (byte) c2699c.m12717d(8);
        }
        sb.append(new String(bArr, enumC2700d == null ? AbstractC2712p.m12787a(bArr, map) : enumC2700d.m12722k()));
        collection.add(bArr);
    }

    /* JADX INFO: renamed from: d */
    private static void m32824d(C2699c c2699c, StringBuilder sb, int i8) throws C1981h {
        if (AbstractC2712p.f11411c == null) {
            throw C1981h.m9421a();
        }
        if (i8 * 13 > c2699c.m12714a()) {
            throw C1981h.m9421a();
        }
        byte[] bArr = new byte[i8 * 2];
        int i9 = 0;
        while (i8 > 0) {
            int iM12717d = c2699c.m12717d(13);
            int i10 = (iM12717d % 96) | ((iM12717d / 96) << 8);
            int i11 = i10 + (i10 < 2560 ? 41377 : 42657);
            bArr[i9] = (byte) ((i11 >> 8) & 255);
            bArr[i9 + 1] = (byte) (i11 & 255);
            i9 += 2;
            i8--;
        }
        sb.append(new String(bArr, AbstractC2712p.f11411c));
    }

    /* JADX INFO: renamed from: e */
    private static void m32825e(C2699c c2699c, StringBuilder sb, int i8) throws C1981h {
        if (AbstractC2712p.f11410b == null) {
            throw C1981h.m9421a();
        }
        if (i8 * 13 > c2699c.m12714a()) {
            throw C1981h.m9421a();
        }
        byte[] bArr = new byte[i8 * 2];
        int i9 = 0;
        while (i8 > 0) {
            int iM12717d = c2699c.m12717d(13);
            int i10 = (iM12717d % 192) | ((iM12717d / 192) << 8);
            int i11 = i10 + (i10 < 7936 ? 33088 : 49472);
            bArr[i9] = (byte) (i11 >> 8);
            bArr[i9 + 1] = (byte) i11;
            i9 += 2;
            i8--;
        }
        sb.append(new String(bArr, AbstractC2712p.f11410b));
    }

    /* JADX INFO: renamed from: f */
    private static void m32826f(C2699c c2699c, StringBuilder sb, int i8) throws C1981h {
        while (i8 >= 3) {
            if (c2699c.m12714a() < 10) {
                throw C1981h.m9421a();
            }
            int iM12717d = c2699c.m12717d(10);
            if (iM12717d >= 1000) {
                throw C1981h.m9421a();
            }
            sb.append(m32828h(iM12717d / 100));
            sb.append(m32828h((iM12717d / 10) % 10));
            sb.append(m32828h(iM12717d % 10));
            i8 -= 3;
        }
        if (i8 == 2) {
            if (c2699c.m12714a() < 7) {
                throw C1981h.m9421a();
            }
            int iM12717d2 = c2699c.m12717d(7);
            if (iM12717d2 >= 100) {
                throw C1981h.m9421a();
            }
            sb.append(m32828h(iM12717d2 / 10));
            sb.append(m32828h(iM12717d2 % 10));
            return;
        }
        if (i8 == 1) {
            if (c2699c.m12714a() < 4) {
                throw C1981h.m9421a();
            }
            int iM12717d3 = c2699c.m12717d(4);
            if (iM12717d3 >= 10) {
                throw C1981h.m9421a();
            }
            sb.append(m32828h(iM12717d3));
        }
    }

    /* JADX INFO: renamed from: g */
    private static int m32827g(C2699c c2699c) throws C1981h {
        int iM12717d = c2699c.m12717d(8);
        if ((iM12717d & 128) == 0) {
            return iM12717d & 127;
        }
        if ((iM12717d & 192) == 128) {
            return c2699c.m12717d(8) | ((iM12717d & 63) << 8);
        }
        if ((iM12717d & 224) == 192) {
            return c2699c.m12717d(16) | ((iM12717d & 31) << 16);
        }
        throw C1981h.m9421a();
    }

    /* JADX INFO: renamed from: h */
    private static char m32828h(int i8) throws C1981h {
        char[] cArr = f29915a;
        if (i8 < cArr.length) {
            return cArr[i8];
        }
        throw C1981h.m9421a();
    }
}
