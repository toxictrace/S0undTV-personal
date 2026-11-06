package p056G1;

import p010B0.C0118I;

/* JADX INFO: renamed from: G1.N */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0664N {
    /* JADX INFO: renamed from: a */
    public static int m2995a(byte[] bArr, int i8, int i9) {
        while (i8 < i9 && bArr[i8] != 71) {
            i8++;
        }
        return i8;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m2996b(byte[] bArr, int i8, int i9, int i10) {
        int i11 = 0;
        for (int i12 = -4; i12 <= 4; i12++) {
            int i13 = (i12 * 188) + i10;
            if (i13 < i8 || i13 >= i9 || bArr[i13] != 71) {
                i11 = 0;
            } else {
                i11++;
                if (i11 == 5) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static long m2997c(C0118I c0118i, int i8, int i9) {
        c0118i.m179i0(i8);
        if (c0118i.m167b() < 5) {
            return -9223372036854775807L;
        }
        int iM142C = c0118i.m142C();
        if ((8388608 & iM142C) != 0 || ((2096896 & iM142C) >> 8) != i9 || (iM142C & 32) == 0 || c0118i.m159T() < 7 || c0118i.m167b() < 7 || (c0118i.m159T() & 16) != 16) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[6];
        c0118i.m189x(bArr, 0, 6);
        return m2998d(bArr);
    }

    /* JADX INFO: renamed from: d */
    private static long m2998d(byte[] bArr) {
        return ((((long) bArr[0]) & 255) << 25) | ((((long) bArr[1]) & 255) << 17) | ((((long) bArr[2]) & 255) << 9) | ((((long) bArr[3]) & 255) << 1) | ((255 & ((long) bArr[4])) >> 7);
    }
}
