package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC4933w4 {

    /* JADX INFO: renamed from: a */
    private static volatile int f21684a = 100;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f21685b = 0;

    /* JADX INFO: renamed from: a */
    static int m25048a(byte[] bArr, int i8, C4924v4 c4924v4) {
        int i9 = i8 + 1;
        byte b9 = bArr[i8];
        if (b9 < 0) {
            return m25049b(b9, bArr, i9, c4924v4);
        }
        c4924v4.f21673a = b9;
        return i9;
    }

    /* JADX INFO: renamed from: b */
    static int m25049b(int i8, byte[] bArr, int i9, C4924v4 c4924v4) {
        byte b9 = bArr[i9];
        int i10 = i9 + 1;
        int i11 = i8 & 127;
        if (b9 >= 0) {
            c4924v4.f21673a = i11 | (b9 << 7);
            return i10;
        }
        int i12 = i11 | ((b9 & 127) << 7);
        int i13 = i9 + 2;
        byte b10 = bArr[i10];
        if (b10 >= 0) {
            c4924v4.f21673a = i12 | (b10 << 14);
            return i13;
        }
        int i14 = i12 | ((b10 & 127) << 14);
        int i15 = i9 + 3;
        byte b11 = bArr[i13];
        if (b11 >= 0) {
            c4924v4.f21673a = i14 | (b11 << 21);
            return i15;
        }
        int i16 = i14 | ((b11 & 127) << 21);
        int i17 = i9 + 4;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            c4924v4.f21673a = i16 | (b12 << 28);
            return i17;
        }
        int i18 = i16 | ((b12 & 127) << 28);
        while (true) {
            int i19 = i17 + 1;
            if (bArr[i17] >= 0) {
                c4924v4.f21673a = i18;
                return i19;
            }
            i17 = i19;
        }
    }

    /* JADX INFO: renamed from: c */
    static int m25050c(byte[] bArr, int i8, C4924v4 c4924v4) {
        long j8 = bArr[i8];
        int i9 = i8 + 1;
        if (j8 >= 0) {
            c4924v4.f21674b = j8;
            return i9;
        }
        int i10 = i8 + 2;
        byte b9 = bArr[i9];
        long j9 = (j8 & 127) | (((long) (b9 & 127)) << 7);
        int i11 = 7;
        while (b9 < 0) {
            int i12 = i10 + 1;
            byte b10 = bArr[i10];
            i11 += 7;
            j9 |= ((long) (b10 & 127)) << i11;
            b9 = b10;
            i10 = i12;
        }
        c4924v4.f21674b = j9;
        return i10;
    }

    /* JADX INFO: renamed from: d */
    static int m25051d(byte[] bArr, int i8) {
        int i9 = bArr[i8] & 255;
        int i10 = bArr[i8 + 1] & 255;
        int i11 = bArr[i8 + 2] & 255;
        return ((bArr[i8 + 3] & 255) << 24) | (i10 << 8) | i9 | (i11 << 16);
    }

    /* JADX INFO: renamed from: e */
    static long m25052e(byte[] bArr, int i8) {
        return (((long) bArr[i8]) & 255) | ((((long) bArr[i8 + 1]) & 255) << 8) | ((((long) bArr[i8 + 2]) & 255) << 16) | ((((long) bArr[i8 + 3]) & 255) << 24) | ((((long) bArr[i8 + 4]) & 255) << 32) | ((((long) bArr[i8 + 5]) & 255) << 40) | ((((long) bArr[i8 + 6]) & 255) << 48) | ((((long) bArr[i8 + 7]) & 255) << 56);
    }

    /* JADX INFO: renamed from: f */
    static int m25053f(byte[] bArr, int i8, C4924v4 c4924v4) throws C4826k5 {
        int i9;
        int iM25048a = m25048a(bArr, i8, c4924v4);
        int i10 = c4924v4.f21673a;
        if (i10 < 0) {
            throw new C4826k5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i10 == 0) {
            c4924v4.f21675c = "";
            return iM25048a;
        }
        int i11 = AbstractC4800h6.f21366a;
        int length = bArr.length;
        if ((((length - iM25048a) - i10) | iM25048a | i10) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iM25048a), Integer.valueOf(i10)));
        }
        int i12 = iM25048a + i10;
        char[] cArr = new char[i10];
        int i13 = 0;
        while (iM25048a < i12) {
            byte b9 = bArr[iM25048a];
            if (!AbstractC4782f6.m24587a(b9)) {
                break;
            }
            iM25048a++;
            cArr[i13] = (char) b9;
            i13++;
        }
        int i14 = i13;
        while (iM25048a < i12) {
            int i15 = iM25048a + 1;
            byte b10 = bArr[iM25048a];
            if (AbstractC4782f6.m24587a(b10)) {
                cArr[i14] = (char) b10;
                i14++;
                iM25048a = i15;
                while (iM25048a < i12) {
                    byte b11 = bArr[iM25048a];
                    if (!AbstractC4782f6.m24587a(b11)) {
                        break;
                    }
                    iM25048a++;
                    cArr[i14] = (char) b11;
                    i14++;
                }
            } else {
                if (b10 < -32) {
                    if (i15 >= i12) {
                        throw new C4826k5("Protocol message had invalid UTF-8.");
                    }
                    i9 = i14 + 1;
                    iM25048a += 2;
                    AbstractC4782f6.m24588b(b10, bArr[i15], cArr, i14);
                } else if (b10 < -16) {
                    if (i15 >= i12 - 1) {
                        throw new C4826k5("Protocol message had invalid UTF-8.");
                    }
                    i9 = i14 + 1;
                    int i16 = iM25048a + 2;
                    iM25048a += 3;
                    AbstractC4782f6.m24589c(b10, bArr[i15], bArr[i16], cArr, i14);
                } else {
                    if (i15 >= i12 - 2) {
                        throw new C4826k5("Protocol message had invalid UTF-8.");
                    }
                    byte b12 = bArr[i15];
                    int i17 = iM25048a + 3;
                    byte b13 = bArr[iM25048a + 2];
                    iM25048a += 4;
                    AbstractC4782f6.m24590d(b10, b12, b13, bArr[i17], cArr, i14);
                    i14 += 2;
                }
                i14 = i9;
            }
        }
        c4924v4.f21675c = new String(cArr, 0, i14);
        return i12;
    }

    /* JADX INFO: renamed from: g */
    static int m25054g(byte[] bArr, int i8, C4924v4 c4924v4) throws C4826k5 {
        int iM25048a = m25048a(bArr, i8, c4924v4);
        int i9 = c4924v4.f21673a;
        if (i9 < 0) {
            throw new C4826k5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i9 > bArr.length - iM25048a) {
            throw new C4826k5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i9 == 0) {
            c4924v4.f21675c = AbstractC4563G4.f20962o;
            return iM25048a;
        }
        c4924v4.f21675c = AbstractC4563G4.m23677n(bArr, iM25048a, i9);
        return iM25048a + i9;
    }

    /* JADX INFO: renamed from: h */
    static int m25055h(InterfaceC4618M5 interfaceC4618M5, byte[] bArr, int i8, int i9, C4924v4 c4924v4) throws C4826k5 {
        Object objMo23633a = interfaceC4618M5.mo23633a();
        int iM25057j = m25057j(objMo23633a, interfaceC4618M5, bArr, i8, i9, c4924v4);
        interfaceC4618M5.mo23638f(objMo23633a);
        c4924v4.f21675c = objMo23633a;
        return iM25057j;
    }

    /* JADX INFO: renamed from: i */
    static int m25056i(InterfaceC4618M5 interfaceC4618M5, byte[] bArr, int i8, int i9, int i10, C4924v4 c4924v4) throws C4826k5 {
        Object objMo23633a = interfaceC4618M5.mo23633a();
        int iM25058k = m25058k(objMo23633a, interfaceC4618M5, bArr, i8, i9, i10, c4924v4);
        interfaceC4618M5.mo23638f(objMo23633a);
        c4924v4.f21675c = objMo23633a;
        return iM25058k;
    }

    /* JADX INFO: renamed from: j */
    static int m25057j(Object obj, InterfaceC4618M5 interfaceC4618M5, byte[] bArr, int i8, int i9, C4924v4 c4924v4) throws C4826k5 {
        int iM25049b = i8 + 1;
        int i10 = bArr[i8];
        if (i10 < 0) {
            iM25049b = m25049b(i10, bArr, iM25049b, c4924v4);
            i10 = c4924v4.f21673a;
        }
        int i11 = iM25049b;
        if (i10 < 0 || i10 > i9 - i11) {
            throw new C4826k5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i12 = c4924v4.f21677e + 1;
        c4924v4.f21677e = i12;
        m25064q(i12);
        int i13 = i11 + i10;
        interfaceC4618M5.mo23639g(obj, bArr, i11, i13, c4924v4);
        c4924v4.f21677e--;
        c4924v4.f21675c = obj;
        return i13;
    }

    /* JADX INFO: renamed from: k */
    static int m25058k(Object obj, InterfaceC4618M5 interfaceC4618M5, byte[] bArr, int i8, int i9, int i10, C4924v4 c4924v4) throws C4826k5 {
        int i11 = c4924v4.f21677e + 1;
        c4924v4.f21677e = i11;
        m25064q(i11);
        int iM23632A = ((C4546E5) interfaceC4618M5).m23632A(obj, bArr, i8, i9, i10, c4924v4);
        c4924v4.f21677e--;
        c4924v4.f21675c = obj;
        return iM23632A;
    }

    /* JADX INFO: renamed from: l */
    static int m25059l(int i8, byte[] bArr, int i9, int i10, InterfaceC4799h5 interfaceC4799h5, C4924v4 c4924v4) {
        C4754c5 c4754c5 = (C4754c5) interfaceC4799h5;
        int iM25048a = m25048a(bArr, i9, c4924v4);
        c4754c5.m24444f(c4924v4.f21673a);
        while (iM25048a < i10) {
            int iM25048a2 = m25048a(bArr, iM25048a, c4924v4);
            if (i8 != c4924v4.f21673a) {
                break;
            }
            iM25048a = m25048a(bArr, iM25048a2, c4924v4);
            c4754c5.m24444f(c4924v4.f21673a);
        }
        return iM25048a;
    }

    /* JADX INFO: renamed from: m */
    static int m25060m(byte[] bArr, int i8, InterfaceC4799h5 interfaceC4799h5, C4924v4 c4924v4) throws C4826k5 {
        C4754c5 c4754c5 = (C4754c5) interfaceC4799h5;
        int iM25048a = m25048a(bArr, i8, c4924v4);
        int i9 = c4924v4.f21673a + iM25048a;
        while (iM25048a < i9) {
            iM25048a = m25048a(bArr, iM25048a, c4924v4);
            c4754c5.m24444f(c4924v4.f21673a);
        }
        if (iM25048a == i9) {
            return iM25048a;
        }
        throw new C4826k5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: renamed from: n */
    static int m25061n(InterfaceC4618M5 interfaceC4618M5, int i8, byte[] bArr, int i9, int i10, InterfaceC4799h5 interfaceC4799h5, C4924v4 c4924v4) throws C4826k5 {
        int iM25055h = m25055h(interfaceC4618M5, bArr, i9, i10, c4924v4);
        interfaceC4799h5.add(c4924v4.f21675c);
        while (iM25055h < i10) {
            int iM25048a = m25048a(bArr, iM25055h, c4924v4);
            if (i8 != c4924v4.f21673a) {
                break;
            }
            iM25055h = m25055h(interfaceC4618M5, bArr, iM25048a, i10, c4924v4);
            interfaceC4799h5.add(c4924v4.f21675c);
        }
        return iM25055h;
    }

    /* JADX INFO: renamed from: o */
    static int m25062o(int i8, byte[] bArr, int i9, int i10, C4720Y5 c4720y5, C4924v4 c4924v4) throws C4826k5 {
        if ((i8 >>> 3) == 0) {
            throw new C4826k5("Protocol message contained an invalid tag (zero).");
        }
        int i11 = i8 & 7;
        if (i11 == 0) {
            int iM25050c = m25050c(bArr, i9, c4924v4);
            c4720y5.m24191j(i8, Long.valueOf(c4924v4.f21674b));
            return iM25050c;
        }
        if (i11 == 1) {
            c4720y5.m24191j(i8, Long.valueOf(m25052e(bArr, i9)));
            return i9 + 8;
        }
        if (i11 == 2) {
            int iM25048a = m25048a(bArr, i9, c4924v4);
            int i12 = c4924v4.f21673a;
            if (i12 < 0) {
                throw new C4826k5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i12 > bArr.length - iM25048a) {
                throw new C4826k5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i12 == 0) {
                c4720y5.m24191j(i8, AbstractC4563G4.f20962o);
            } else {
                c4720y5.m24191j(i8, AbstractC4563G4.m23677n(bArr, iM25048a, i12));
            }
            return iM25048a + i12;
        }
        if (i11 != 3) {
            if (i11 != 5) {
                throw new C4826k5("Protocol message contained an invalid tag (zero).");
            }
            c4720y5.m24191j(i8, Integer.valueOf(m25051d(bArr, i9)));
            return i9 + 4;
        }
        int i13 = (i8 & (-8)) | 4;
        C4720Y5 c4720y5M24182b = C4720Y5.m24182b();
        int i14 = c4924v4.f21677e + 1;
        c4924v4.f21677e = i14;
        m25064q(i14);
        int i15 = 0;
        while (i9 < i10) {
            int iM25048a2 = m25048a(bArr, i9, c4924v4);
            int i16 = c4924v4.f21673a;
            if (i16 == i13) {
                i15 = i16;
                i9 = iM25048a2;
                break;
            }
            i9 = m25062o(i16, bArr, iM25048a2, i10, c4720y5M24182b, c4924v4);
            i15 = i16;
        }
        c4924v4.f21677e--;
        if (i9 > i10 || i15 != i13) {
            throw new C4826k5("Failed to parse the message.");
        }
        c4720y5.m24191j(i8, c4720y5M24182b);
        return i9;
    }

    /* JADX INFO: renamed from: p */
    static int m25063p(int i8, byte[] bArr, int i9, int i10, C4924v4 c4924v4) throws C4826k5 {
        if ((i8 >>> 3) == 0) {
            throw new C4826k5("Protocol message contained an invalid tag (zero).");
        }
        int i11 = i8 & 7;
        if (i11 == 0) {
            return m25050c(bArr, i9, c4924v4);
        }
        if (i11 == 1) {
            return i9 + 8;
        }
        if (i11 == 2) {
            return m25048a(bArr, i9, c4924v4) + c4924v4.f21673a;
        }
        if (i11 != 3) {
            if (i11 == 5) {
                return i9 + 4;
            }
            throw new C4826k5("Protocol message contained an invalid tag (zero).");
        }
        int i12 = (i8 & (-8)) | 4;
        int i13 = 0;
        while (i9 < i10) {
            i9 = m25048a(bArr, i9, c4924v4);
            i13 = c4924v4.f21673a;
            if (i13 == i12) {
                break;
            }
            i9 = m25063p(i13, bArr, i9, i10, c4924v4);
        }
        if (i9 > i10 || i13 != i12) {
            throw new C4826k5("Failed to parse the message.");
        }
        return i9;
    }

    /* JADX INFO: renamed from: q */
    private static void m25064q(int i8) throws C4826k5 {
        if (i8 >= f21684a) {
            throw new C4826k5("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
