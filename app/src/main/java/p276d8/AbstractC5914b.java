package p276d8;

import p286e8.AbstractC6026b;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: d8.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5914b {
    /* JADX INFO: renamed from: a */
    public static final boolean m29670a(byte[] bArr, int i8, byte[] bArr2, int i9, int i10) {
        AbstractC6232n.m31003e(bArr, "a");
        AbstractC6232n.m31003e(bArr2, "b");
        for (int i11 = 0; i11 < i10; i11++) {
            if (bArr[i11 + i8] != bArr2[i11 + i9]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final void m29671b(long j8, long j9, long j10) {
        if ((j9 | j10) < 0 || j9 > j8 || j8 - j9 < j10) {
            throw new ArrayIndexOutOfBoundsException("size=" + j8 + " offset=" + j9 + " byteCount=" + j10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final int m29672c(int i8) {
        return ((i8 & 255) << 24) | (((-16777216) & i8) >>> 24) | ((16711680 & i8) >>> 8) | ((65280 & i8) << 8);
    }

    /* JADX INFO: renamed from: d */
    public static final long m29673d(long j8) {
        return ((j8 & 255) << 56) | (((-72057594037927936L) & j8) >>> 56) | ((71776119061217280L & j8) >>> 40) | ((280375465082880L & j8) >>> 24) | ((1095216660480L & j8) >>> 8) | ((4278190080L & j8) << 8) | ((16711680 & j8) << 24) | ((65280 & j8) << 40);
    }

    /* JADX INFO: renamed from: e */
    public static final short m29674e(short s8) {
        return (short) (((s8 & 255) << 8) | ((65280 & s8) >>> 8));
    }

    /* JADX INFO: renamed from: f */
    public static final String m29675f(byte b9) {
        return AbstractC6817n.m32634w(new char[]{AbstractC6026b.m30425d()[(b9 >> 4) & 15], AbstractC6026b.m30425d()[b9 & 15]});
    }

    /* JADX INFO: renamed from: g */
    public static final String m29676g(int i8) {
        if (i8 == 0) {
            return "0";
        }
        int i9 = 0;
        char[] cArr = {AbstractC6026b.m30425d()[(i8 >> 28) & 15], AbstractC6026b.m30425d()[(i8 >> 24) & 15], AbstractC6026b.m30425d()[(i8 >> 20) & 15], AbstractC6026b.m30425d()[(i8 >> 16) & 15], AbstractC6026b.m30425d()[(i8 >> 12) & 15], AbstractC6026b.m30425d()[(i8 >> 8) & 15], AbstractC6026b.m30425d()[(i8 >> 4) & 15], AbstractC6026b.m30425d()[i8 & 15]};
        while (i9 < 8 && cArr[i9] == '0') {
            i9++;
        }
        return AbstractC6817n.m32635x(cArr, i9, 8);
    }
}
