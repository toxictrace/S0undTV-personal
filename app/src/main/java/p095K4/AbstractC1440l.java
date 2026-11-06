package p095K4;

import java.util.Arrays;
import p086J4.AbstractC1311k;

/* JADX INFO: renamed from: K4.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1440l {
    /* JADX INFO: renamed from: a */
    static Object m6680a(int i8) {
        if (i8 >= 2 && i8 <= 1073741824 && Integer.highestOneBit(i8) == i8) {
            if (i8 <= 256) {
                return new byte[i8];
            }
            return i8 <= 65536 ? new short[i8] : new int[i8];
        }
        throw new IllegalArgumentException("must be power of 2 between 2^1 and 2^30: " + i8);
    }

    /* JADX INFO: renamed from: b */
    static int m6681b(int i8, int i9) {
        return i8 & (~i9);
    }

    /* JADX INFO: renamed from: c */
    static int m6682c(int i8, int i9) {
        return i8 & i9;
    }

    /* JADX INFO: renamed from: d */
    static int m6683d(int i8, int i9, int i10) {
        return (i8 & (~i10)) | (i9 & i10);
    }

    /* JADX INFO: renamed from: e */
    static int m6684e(int i8) {
        return (i8 < 32 ? 4 : 2) * (i8 + 1);
    }

    /* JADX INFO: renamed from: f */
    static int m6685f(Object obj, Object obj2, int i8, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iM6707c = AbstractC1447s.m6707c(obj);
        int i9 = iM6707c & i8;
        int iM6687h = m6687h(obj3, i9);
        if (iM6687h == 0) {
            return -1;
        }
        int iM6681b = m6681b(iM6707c, i8);
        int i10 = -1;
        while (true) {
            int i11 = iM6687h - 1;
            int i12 = iArr[i11];
            if (m6681b(i12, i8) == iM6681b && AbstractC1311k.m5637a(obj, objArr[i11]) && (objArr2 == null || AbstractC1311k.m5637a(obj2, objArr2[i11]))) {
                int iM6682c = m6682c(i12, i8);
                if (i10 == -1) {
                    m6688i(obj3, i9, iM6682c);
                    return i11;
                }
                iArr[i10] = m6683d(iArr[i10], iM6682c, i8);
                return i11;
            }
            int iM6682c2 = m6682c(i12, i8);
            if (iM6682c2 == 0) {
                return -1;
            }
            i10 = i11;
            iM6687h = iM6682c2;
        }
    }

    /* JADX INFO: renamed from: g */
    static void m6686g(Object obj) {
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
    }

    /* JADX INFO: renamed from: h */
    static int m6687h(Object obj, int i8) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i8] & 255;
        }
        return obj instanceof short[] ? ((short[]) obj)[i8] & 65535 : ((int[]) obj)[i8];
    }

    /* JADX INFO: renamed from: i */
    static void m6688i(Object obj, int i8, int i9) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i8] = (byte) i9;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i8] = (short) i9;
        } else {
            ((int[]) obj)[i8] = i9;
        }
    }

    /* JADX INFO: renamed from: j */
    static int m6689j(int i8) {
        return Math.max(4, AbstractC1447s.m6705a(i8 + 1, 1.0d));
    }
}
