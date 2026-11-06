package p073I0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import p010B0.AbstractC0144e0;
import p019C0.AbstractC0237j;
import p046F0.C0459i;
import p086J4.AbstractC1315o;
import p131O4.AbstractC1801k;
import p472z0.InterfaceC7973x;

/* JADX INFO: renamed from: I0.J0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1032J0 {

    /* JADX INFO: renamed from: d */
    private static final byte[] f4127d = {79, 103, 103, 83, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28, -43, -59, -9, 1, 19, 79, 112, 117, 115, 72, 101, 97, 100, 1, 2, 56, 1, -128, -69, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: e */
    private static final byte[] f4128e = {79, 103, 103, 83, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 11, -103, 87, 83, 1, 16, 79, 112, 117, 115, 84, 97, 103, 115, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: a */
    private ByteBuffer f4129a = InterfaceC7973x.f35316a;

    /* JADX INFO: renamed from: c */
    private int f4131c = 0;

    /* JADX INFO: renamed from: b */
    private int f4130b = 2;

    /* JADX INFO: renamed from: b */
    private ByteBuffer m4601b(ByteBuffer byteBuffer, byte[] bArr) {
        int i8;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i9 = iLimit - iPosition;
        int i10 = (i9 + 255) / 255;
        int length = i10 + 27 + i9;
        if (this.f4130b == 2) {
            int length2 = bArr != null ? bArr.length + 28 : f4127d.length;
            length += f4128e.length + length2;
            i8 = length2;
        } else {
            i8 = 0;
        }
        ByteBuffer byteBufferM4602c = m4602c(length);
        if (this.f4130b == 2) {
            if (bArr != null) {
                m4603e(byteBufferM4602c, bArr);
            } else {
                byteBufferM4602c.put(f4127d);
            }
            byteBufferM4602c.put(f4128e);
        }
        int iM932j = this.f4131c + AbstractC0237j.m932j(byteBuffer);
        this.f4131c = iM932j;
        m4604f(byteBufferM4602c, iM932j, this.f4130b, i10, false);
        for (int i11 = 0; i11 < i10; i11++) {
            if (i9 >= 255) {
                byteBufferM4602c.put((byte) -1);
                i9 -= 255;
            } else {
                byteBufferM4602c.put((byte) i9);
                i9 = 0;
            }
        }
        while (iPosition < iLimit) {
            byteBufferM4602c.put(byteBuffer.get(iPosition));
            iPosition++;
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferM4602c.flip();
        if (this.f4130b == 2) {
            byte[] bArrArray = byteBufferM4602c.array();
            int iArrayOffset = byteBufferM4602c.arrayOffset() + i8;
            byte[] bArr2 = f4128e;
            byteBufferM4602c.putInt(i8 + bArr2.length + 22, AbstractC0144e0.m441x(bArrArray, iArrayOffset + bArr2.length, byteBufferM4602c.limit() - byteBufferM4602c.position(), 0));
        } else {
            byteBufferM4602c.putInt(22, AbstractC0144e0.m441x(byteBufferM4602c.array(), byteBufferM4602c.arrayOffset(), byteBufferM4602c.limit() - byteBufferM4602c.position(), 0));
        }
        this.f4130b++;
        return byteBufferM4602c;
    }

    /* JADX INFO: renamed from: c */
    private ByteBuffer m4602c(int i8) {
        if (this.f4129a.capacity() < i8) {
            this.f4129a = ByteBuffer.allocate(i8).order(ByteOrder.LITTLE_ENDIAN);
        } else {
            this.f4129a.clear();
        }
        return this.f4129a;
    }

    /* JADX INFO: renamed from: e */
    private void m4603e(ByteBuffer byteBuffer, byte[] bArr) {
        m4604f(byteBuffer, 0L, 0, 1, true);
        byteBuffer.put(AbstractC1801k.m8585a(bArr.length));
        byteBuffer.put(bArr);
        byteBuffer.putInt(22, AbstractC0144e0.m441x(byteBuffer.array(), byteBuffer.arrayOffset(), bArr.length + 28, 0));
        byteBuffer.position(bArr.length + 28);
    }

    /* JADX INFO: renamed from: f */
    private void m4604f(ByteBuffer byteBuffer, long j8, int i8, int i9, boolean z8) {
        byteBuffer.put((byte) 79);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 83);
        byteBuffer.put((byte) 0);
        byteBuffer.put(z8 ? (byte) 2 : (byte) 0);
        byteBuffer.putLong(j8);
        byteBuffer.putInt(0);
        byteBuffer.putInt(i8);
        byteBuffer.putInt(0);
        byteBuffer.put(AbstractC1801k.m8585a(i9));
    }

    /* JADX INFO: renamed from: a */
    public void m4605a(C0459i c0459i, List list) {
        AbstractC1315o.m5662p(c0459i.f1841q);
        if (c0459i.f1841q.limit() - c0459i.f1841q.position() == 0) {
            return;
        }
        this.f4129a = m4601b(c0459i.f1841q, (this.f4130b == 2 && (list.size() == 1 || list.size() == 3)) ? (byte[]) list.get(0) : null);
        c0459i.mo2111m();
        c0459i.m2136w(this.f4129a.remaining());
        c0459i.f1841q.put(this.f4129a);
        c0459i.m2137x();
    }

    /* JADX INFO: renamed from: d */
    public void m4606d() {
        this.f4129a = InterfaceC7973x.f35316a;
        this.f4131c = 0;
        this.f4130b = 2;
    }
}
