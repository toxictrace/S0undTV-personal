package p019C0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import org.joda.time.DateTimeConstants;

/* JADX INFO: renamed from: C0.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0237j {
    /* JADX INFO: renamed from: a */
    public static List m923a(byte[] bArr) {
        long jM933k = m933k(m928f(bArr));
        long jM933k2 = m933k(3840L);
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(m924b(jM933k));
        arrayList.add(m924b(jM933k2));
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private static byte[] m924b(long j8) {
        return ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j8).array();
    }

    /* JADX INFO: renamed from: c */
    public static int m925c(byte[] bArr) {
        return bArr[9] & 255;
    }

    /* JADX INFO: renamed from: d */
    private static long m926d(byte b9, byte b10) {
        int i8;
        int i9;
        int i10 = b9 & 255;
        int i11 = b9 & 3;
        if (i11 != 0) {
            i8 = 2;
            if (i11 != 1 && i11 != 2) {
                i8 = b10 & 63;
            }
        } else {
            i8 = 1;
        }
        int i12 = i10 >> 3;
        int i13 = i12 & 3;
        if (i12 >= 16) {
            i9 = 2500 << i13;
        } else if (i12 >= 12) {
            i9 = 10000 << (i12 & 1);
        } else {
            i9 = i13 == 3 ? DateTimeConstants.MILLIS_PER_MINUTE : 10000 << i13;
        }
        return ((long) i8) * ((long) i9);
    }

    /* JADX INFO: renamed from: e */
    public static long m927e(byte[] bArr) {
        return m926d(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0);
    }

    /* JADX INFO: renamed from: f */
    public static int m928f(byte[] bArr) {
        return (bArr[10] & 255) | ((bArr[11] & 255) << 8);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m929g(long j8, long j9) {
        return j8 - j9 <= m933k(3840L) / 1000;
    }

    /* JADX INFO: renamed from: h */
    public static int m930h(ByteBuffer byteBuffer) {
        int iM931i = m931i(byteBuffer);
        int i8 = byteBuffer.get(iM931i + 26) + 27 + iM931i;
        return (int) ((m926d(byteBuffer.get(i8), byteBuffer.limit() - i8 > 1 ? byteBuffer.get(i8 + 1) : (byte) 0) * 48000) / 1000000);
    }

    /* JADX INFO: renamed from: i */
    public static int m931i(ByteBuffer byteBuffer) {
        if ((byteBuffer.get(5) & 2) == 0) {
            return 0;
        }
        byte b9 = byteBuffer.get(26);
        int i8 = 28;
        int i9 = 28;
        for (int i10 = 0; i10 < b9; i10++) {
            i9 += byteBuffer.get(i10 + 27);
        }
        byte b10 = byteBuffer.get(i9 + 26);
        for (int i11 = 0; i11 < b10; i11++) {
            i8 += byteBuffer.get(i9 + 27 + i11);
        }
        return i9 + i8;
    }

    /* JADX INFO: renamed from: j */
    public static int m932j(ByteBuffer byteBuffer) {
        return (int) ((m926d(byteBuffer.get(0), byteBuffer.limit() > 1 ? byteBuffer.get(1) : (byte) 0) * 48000) / 1000000);
    }

    /* JADX INFO: renamed from: k */
    private static long m933k(long j8) {
        return (j8 * 1000000000) / 48000;
    }
}
