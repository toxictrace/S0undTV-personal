package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f6 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC4782f6 {
    /* JADX INFO: renamed from: a */
    static /* synthetic */ boolean m24587a(byte b9) {
        return b9 >= 0;
    }

    /* JADX INFO: renamed from: b */
    static /* synthetic */ void m24588b(byte b9, byte b10, char[] cArr, int i8) throws C4826k5 {
        if (b9 < -62 || m24591e(b10)) {
            throw new C4826k5("Protocol message had invalid UTF-8.");
        }
        cArr[i8] = (char) (((b9 & 31) << 6) | (b10 & 63));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:11:0x0015  */
    /* JADX WARN: Code duplicated, block: B:12:0x0016 A[PHI: r2
      0x0016: PHI (r2v3 byte) = (r2v2 byte), (r2v9 byte) binds: [B:9:0x0011, B:11:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x001c  */
    /* JADX INFO: renamed from: c */
    static /* synthetic */ void m24589c(byte b9, byte b10, byte b11, char[] cArr, int i8) throws C4826k5 {
        if (!m24591e(b10)) {
            if (b9 != -32) {
                if (b9 != -19) {
                    if (!m24591e(b11)) {
                        cArr[i8] = (char) (((b9 & 15) << 12) | ((b10 & 63) << 6) | (b11 & 63));
                        return;
                    }
                } else if (b10 < -96) {
                    b9 = -19;
                    if (!m24591e(b11)) {
                        cArr[i8] = (char) (((b9 & 15) << 12) | ((b10 & 63) << 6) | (b11 & 63));
                        return;
                    }
                }
            } else if (b10 >= -96) {
                b9 = -32;
                if (b9 != -19) {
                    if (!m24591e(b11)) {
                        cArr[i8] = (char) (((b9 & 15) << 12) | ((b10 & 63) << 6) | (b11 & 63));
                        return;
                    }
                } else if (b10 < -96) {
                    b9 = -19;
                    if (!m24591e(b11)) {
                        cArr[i8] = (char) (((b9 & 15) << 12) | ((b10 & 63) << 6) | (b11 & 63));
                        return;
                    }
                }
            }
        }
        throw new C4826k5("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: renamed from: d */
    static /* synthetic */ void m24590d(byte b9, byte b10, byte b11, byte b12, char[] cArr, int i8) throws C4826k5 {
        if (m24591e(b10) || (((b9 << 28) + (b10 + 112)) >> 30) != 0 || m24591e(b11) || m24591e(b12)) {
            throw new C4826k5("Protocol message had invalid UTF-8.");
        }
        int i9 = ((b9 & 7) << 18) | ((b10 & 63) << 12) | ((b11 & 63) << 6) | (b12 & 63);
        cArr[i8] = (char) ((i9 >>> 10) + 55232);
        cArr[i8 + 1] = (char) ((i9 & 1023) + 56320);
    }

    /* JADX INFO: renamed from: e */
    private static boolean m24591e(byte b9) {
        return b9 > -65;
    }
}
