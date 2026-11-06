package p208X0;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: X0.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2766l {
    /* JADX INFO: renamed from: a */
    private static int m12995a(ByteBuffer byteBuffer, int i8, int i9) {
        int i10 = 0;
        while (i8 < i9) {
            int i11 = byteBuffer.get(i8) & 255;
            if (i10 >= 2 && i11 == 1) {
                return i8 - 2;
            }
            i10 = i11 == 0 ? i10 + 1 : 0;
            i8++;
        }
        return i9;
    }

    /* JADX INFO: renamed from: b */
    public static void m12996b(ByteBuffer byteBuffer) {
        int iM12995a;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        if (iLimit - iPosition < 4) {
            return;
        }
        while (iPosition < iLimit) {
            int iM12995a2 = m12995a(byteBuffer, iPosition, iLimit);
            if (iM12995a2 == iLimit || (iM12995a = iM12995a2 + 3) >= iLimit) {
                return;
            }
            int i8 = (byteBuffer.get(iM12995a) & 126) >> 1;
            if (i8 >= 0 && i8 <= 31) {
                return;
            }
            if (i8 == 39) {
                int i9 = iM12995a2 + 5;
                iM12995a = m12995a(byteBuffer, i9, iLimit);
                int i10 = 0;
                while (i9 < iM12995a) {
                    int i11 = 0;
                    while (i9 < iM12995a) {
                        int i12 = byteBuffer.get(i9) & 255;
                        if (i12 != 3 || i10 < 2) {
                            i10 = i12 == 0 ? i10 + 1 : 0;
                            int i13 = i9 + 1;
                            i11 += i12;
                            if (i12 != 255) {
                                if (i11 == 4) {
                                    byteBuffer.put(i9, (byte) -2);
                                }
                                i9 = i13;
                                break;
                            }
                            i9 = i13;
                        } else {
                            i9++;
                            i10 = 0;
                        }
                    }
                    if (i9 >= iM12995a) {
                        break;
                    }
                    int i14 = 0;
                    while (i9 < iM12995a) {
                        int i15 = byteBuffer.get(i9) & 255;
                        if (i15 != 3 || i10 < 2) {
                            i10 = i15 == 0 ? i10 + 1 : 0;
                            i9++;
                            i14 += i15;
                            if (i15 != 255) {
                                break;
                            }
                        } else {
                            i9++;
                            i10 = 0;
                        }
                    }
                    int i16 = 0;
                    while (i16 < i14 && i9 < iM12995a) {
                        int i17 = i9 + 1;
                        int i18 = byteBuffer.get(i9) & 255;
                        if (i18 != 3 || i10 < 2) {
                            if (i18 == 0) {
                                i10++;
                            }
                            i16++;
                            i9 = i17;
                        } else {
                            i16--;
                        }
                        i10 = 0;
                        i16++;
                        i9 = i17;
                    }
                }
            }
            iPosition = iM12995a;
        }
    }
}
