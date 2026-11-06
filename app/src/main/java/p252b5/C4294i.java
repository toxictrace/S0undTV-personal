package p252b5;

import android.os.Process;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: b5.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C4294i {

    /* JADX INFO: renamed from: b */
    private static final String f20047b = AbstractC4295j.m22508A(UUID.randomUUID().toString() + System.currentTimeMillis());

    /* JADX INFO: renamed from: c */
    private static final AtomicLong f20048c = new AtomicLong(0);

    /* JADX INFO: renamed from: a */
    private final String f20049a;

    C4294i() {
        byte[] bArr = new byte[10];
        m22506f(bArr);
        m22505e(bArr);
        m22504d(bArr);
        String strM22530u = AbstractC4295j.m22530u(bArr);
        Locale locale = Locale.US;
        this.f20049a = String.format(locale, "%s%s%s%s", strM22530u.substring(0, 12), strM22530u.substring(12, 16), strM22530u.subSequence(16, 20), f20047b.substring(0, 12)).toUpperCase(locale);
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m22502a(long j8) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt((int) j8);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.position(0);
        return byteBufferAllocate.array();
    }

    /* JADX INFO: renamed from: b */
    private static byte[] m22503b(long j8) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(2);
        byteBufferAllocate.putShort((short) j8);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.position(0);
        return byteBufferAllocate.array();
    }

    /* JADX INFO: renamed from: d */
    private void m22504d(byte[] bArr) {
        byte[] bArrM22503b = m22503b(Integer.valueOf(Process.myPid()).shortValue());
        bArr[8] = bArrM22503b[0];
        bArr[9] = bArrM22503b[1];
    }

    /* JADX INFO: renamed from: e */
    private void m22505e(byte[] bArr) {
        byte[] bArrM22503b = m22503b(f20048c.incrementAndGet());
        bArr[6] = bArrM22503b[0];
        bArr[7] = bArrM22503b[1];
    }

    /* JADX INFO: renamed from: f */
    private void m22506f(byte[] bArr) {
        long time = new Date().getTime();
        byte[] bArrM22502a = m22502a(time / 1000);
        bArr[0] = bArrM22502a[0];
        bArr[1] = bArrM22502a[1];
        bArr[2] = bArrM22502a[2];
        bArr[3] = bArrM22502a[3];
        byte[] bArrM22503b = m22503b(time % 1000);
        bArr[4] = bArrM22503b[0];
        bArr[5] = bArrM22503b[1];
    }

    /* JADX INFO: renamed from: c */
    public String m22507c() {
        return this.f20049a;
    }

    public String toString() {
        return this.f20049a;
    }
}
