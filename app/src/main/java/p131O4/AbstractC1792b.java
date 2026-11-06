package p131O4;

import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: O4.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1792b {
    /* JADX INFO: renamed from: a */
    private static int m8528a(long j8) {
        int i8 = (int) j8;
        AbstractC1315o.m5655i(j8 == ((long) i8), "the total number of elements (%s) in the arrays must fit in an int", j8);
        return i8;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m8529b(byte[]... bArr) {
        long length = 0;
        for (byte[] bArr2 : bArr) {
            length += (long) bArr2.length;
        }
        byte[] bArr3 = new byte[m8528a(length)];
        int length2 = 0;
        for (byte[] bArr4 : bArr) {
            System.arraycopy(bArr4, 0, bArr3, length2, bArr4.length);
            length2 += bArr4.length;
        }
        return bArr3;
    }
}
