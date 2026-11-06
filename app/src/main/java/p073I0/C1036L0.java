package p073I0;

import java.nio.ByteBuffer;
import org.joda.time.DateTimeConstants;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;
import p472z0.AbstractC7975z;
import p472z0.InterfaceC7973x;

/* JADX INFO: renamed from: I0.L0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1036L0 extends AbstractC7975z {

    /* JADX INFO: renamed from: i */
    private final float f4136i;

    /* JADX INFO: renamed from: j */
    private final short f4137j;

    /* JADX INFO: renamed from: k */
    private final int f4138k;

    /* JADX INFO: renamed from: l */
    private final long f4139l;

    /* JADX INFO: renamed from: m */
    private final long f4140m;

    /* JADX INFO: renamed from: n */
    private int f4141n;

    /* JADX INFO: renamed from: o */
    private boolean f4142o;

    /* JADX INFO: renamed from: p */
    private int f4143p;

    /* JADX INFO: renamed from: q */
    private long f4144q;

    /* JADX INFO: renamed from: r */
    private int f4145r;

    /* JADX INFO: renamed from: s */
    private byte[] f4146s;

    /* JADX INFO: renamed from: t */
    private int f4147t;

    /* JADX INFO: renamed from: u */
    private int f4148u;

    /* JADX INFO: renamed from: v */
    private byte[] f4149v;

    public C1036L0() {
        this(100000L, 0.2f, 2000000L, 10, (short) 1024);
    }

    /* JADX INFO: renamed from: A */
    private void m4652A(ByteBuffer byteBuffer) {
        m37412o(byteBuffer.remaining()).put(byteBuffer).flip();
    }

    /* JADX INFO: renamed from: B */
    private void m4653B(byte[] bArr, int i8, int i9) {
        AbstractC1315o.m5653g(i8 % this.f4141n == 0, "byteOutput size is not aligned to frame size %s", i8);
        m4669z(bArr, i8, i9);
        m37412o(i8).put(bArr, 0, i8).flip();
    }

    /* JADX INFO: renamed from: C */
    private void m4654C(boolean z8) {
        int length;
        int iM4664t;
        int i8 = this.f4148u;
        byte[] bArr = this.f4146s;
        if (i8 == bArr.length || z8) {
            if (this.f4145r == 0) {
                if (z8) {
                    m4655D(i8, 3);
                    length = i8;
                } else {
                    AbstractC1315o.m5667u(i8 >= bArr.length / 2);
                    length = this.f4146s.length / 2;
                    m4655D(length, 0);
                }
                iM4664t = length;
            } else if (z8) {
                int length2 = i8 - (bArr.length / 2);
                int length3 = (bArr.length / 2) + length2;
                int iM4664t2 = m4664t(length2) + (this.f4146s.length / 2);
                m4655D(iM4664t2, 2);
                iM4664t = iM4664t2;
                length = length3;
            } else {
                length = i8 - (bArr.length / 2);
                iM4664t = m4664t(length);
                m4655D(iM4664t, 1);
            }
            AbstractC1315o.m5670x(length % this.f4141n == 0, "bytesConsumed is not aligned to frame size: %s", length);
            AbstractC1315o.m5667u(i8 >= iM4664t);
            this.f4148u -= length;
            int i9 = this.f4147t + length;
            this.f4147t = i9;
            this.f4147t = i9 % this.f4146s.length;
            int i10 = this.f4145r;
            int i11 = this.f4141n;
            this.f4145r = i10 + (iM4664t / i11);
            this.f4144q += (long) ((length - iM4664t) / i11);
        }
    }

    /* JADX INFO: renamed from: D */
    private void m4655D(int i8, int i9) {
        if (i8 == 0) {
            return;
        }
        AbstractC1315o.m5650d(this.f4148u >= i8);
        if (i9 == 2) {
            int i10 = this.f4147t;
            int i11 = this.f4148u;
            int i12 = i10 + i11;
            byte[] bArr = this.f4146s;
            if (i12 <= bArr.length) {
                System.arraycopy(bArr, (i10 + i11) - i8, this.f4149v, 0, i8);
            } else {
                int length = i11 - (bArr.length - i10);
                if (length >= i8) {
                    System.arraycopy(bArr, length - i8, this.f4149v, 0, i8);
                } else {
                    int i13 = i8 - length;
                    System.arraycopy(bArr, bArr.length - i13, this.f4149v, 0, i13);
                    System.arraycopy(this.f4146s, 0, this.f4149v, i13, length);
                }
            }
        } else {
            int i14 = this.f4147t;
            int i15 = i14 + i8;
            byte[] bArr2 = this.f4146s;
            if (i15 <= bArr2.length) {
                System.arraycopy(bArr2, i14, this.f4149v, 0, i8);
            } else {
                int length2 = bArr2.length - i14;
                System.arraycopy(bArr2, i14, this.f4149v, 0, length2);
                System.arraycopy(this.f4146s, 0, this.f4149v, length2, i8 - length2);
            }
        }
        AbstractC1315o.m5653g(i8 % this.f4141n == 0, "sizeToOutput is not aligned to frame size: %s", i8);
        AbstractC1315o.m5667u(this.f4147t < this.f4146s.length);
        m4653B(this.f4149v, i8, i9);
    }

    /* JADX INFO: renamed from: E */
    private void m4656E(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.f4146s.length));
        int iM4666v = m4666v(byteBuffer);
        if (iM4666v == byteBuffer.position()) {
            this.f4143p = 1;
        } else {
            byteBuffer.limit(Math.min(iM4666v, byteBuffer.capacity()));
            m4652A(byteBuffer);
        }
        byteBuffer.limit(iLimit);
    }

    /* JADX INFO: renamed from: F */
    private static void m4657F(byte[] bArr, int i8, int i9) {
        if (i9 >= 32767) {
            bArr[i8] = -1;
            bArr[i8 + 1] = 127;
        } else if (i9 <= -32768) {
            bArr[i8] = 0;
            bArr[i8 + 1] = -128;
        } else {
            bArr[i8] = (byte) (i9 & 255);
            bArr[i8 + 1] = (byte) (i9 >> 8);
        }
    }

    /* JADX INFO: renamed from: H */
    private void m4658H(ByteBuffer byteBuffer) {
        int length;
        int i8;
        AbstractC1315o.m5667u(this.f4147t < this.f4146s.length);
        int iLimit = byteBuffer.limit();
        int iM4667w = m4667w(byteBuffer);
        int iPosition = iM4667w - byteBuffer.position();
        int i9 = this.f4147t;
        int i10 = this.f4148u;
        int i11 = i9 + i10;
        byte[] bArr = this.f4146s;
        if (i11 < bArr.length) {
            length = bArr.length - (i10 + i9);
            i8 = i9 + i10;
        } else {
            int length2 = i10 - (bArr.length - i9);
            length = i9 - length2;
            i8 = length2;
        }
        boolean z8 = iM4667w < iLimit;
        int iMin = Math.min(iPosition, length);
        byteBuffer.limit(byteBuffer.position() + iMin);
        byteBuffer.get(this.f4146s, i8, iMin);
        int i12 = this.f4148u + iMin;
        this.f4148u = i12;
        AbstractC1315o.m5667u(i12 <= this.f4146s.length);
        boolean z9 = z8 && iPosition < length;
        m4654C(z9);
        if (z9) {
            this.f4143p = 0;
            this.f4145r = 0;
        }
        byteBuffer.limit(iLimit);
    }

    /* JADX INFO: renamed from: I */
    private static int m4659I(byte b9, byte b10) {
        return (b9 << 8) | (b10 & 255);
    }

    /* JADX INFO: renamed from: p */
    private int m4660p(float f9) {
        return m4661q((int) f9);
    }

    /* JADX INFO: renamed from: q */
    private int m4661q(int i8) {
        int i9 = this.f4141n;
        return (i8 / i9) * i9;
    }

    /* JADX INFO: renamed from: r */
    private int m4662r(int i8, int i9) {
        if (i9 == 0) {
            return 100;
        }
        int i10 = this.f4138k;
        return i10 + ((((100 - i10) * (i8 * DateTimeConstants.MILLIS_PER_SECOND)) / i9) / DateTimeConstants.MILLIS_PER_SECOND);
    }

    /* JADX INFO: renamed from: s */
    private int m4663s(int i8, int i9) {
        return i9 == 0 ? this.f4138k : (((this.f4138k - 100) * ((i8 * DateTimeConstants.MILLIS_PER_SECOND) / i9)) / DateTimeConstants.MILLIS_PER_SECOND) + 100;
    }

    /* JADX INFO: renamed from: t */
    private int m4664t(int i8) {
        int iM4665u = ((m4665u(this.f4140m) - this.f4145r) * this.f4141n) - (this.f4146s.length / 2);
        AbstractC1315o.m5667u(iM4665u >= 0);
        return m4660p(Math.min((i8 * this.f4136i) + 0.5f, iM4665u));
    }

    /* JADX INFO: renamed from: u */
    private int m4665u(long j8) {
        return (int) ((j8 * ((long) this.f35330b.f35318a)) / 1000000);
    }

    /* JADX INFO: renamed from: v */
    private int m4666v(ByteBuffer byteBuffer) {
        for (int iLimit = byteBuffer.limit() - 1; iLimit >= byteBuffer.position(); iLimit -= 2) {
            if (m4668y(byteBuffer.get(iLimit), byteBuffer.get(iLimit - 1))) {
                int i8 = this.f4141n;
                return ((iLimit / i8) * i8) + i8;
            }
        }
        return byteBuffer.position();
    }

    /* JADX INFO: renamed from: w */
    private int m4667w(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position() + 1; iPosition < byteBuffer.limit(); iPosition += 2) {
            if (m4668y(byteBuffer.get(iPosition), byteBuffer.get(iPosition - 1))) {
                int i8 = this.f4141n;
                return i8 * (iPosition / i8);
            }
        }
        return byteBuffer.limit();
    }

    /* JADX INFO: renamed from: y */
    private boolean m4668y(byte b9, byte b10) {
        return Math.abs(m4659I(b9, b10)) > this.f4137j;
    }

    /* JADX INFO: renamed from: z */
    private void m4669z(byte[] bArr, int i8, int i9) {
        if (i9 == 3) {
            return;
        }
        int i10 = (i8 / this.f4141n) - 1;
        for (int i11 = 0; i11 < i8; i11 += 2) {
            m4657F(bArr, i11, (m4659I(bArr[i11 + 1], bArr[i11]) * (i9 == 0 ? m4663s(i11 / this.f4141n, i10) : i9 == 2 ? m4662r(i11 / this.f4141n, i10) : this.f4138k)) / 100);
        }
    }

    /* JADX INFO: renamed from: G */
    public void m4670G(boolean z8) {
        this.f4142o = z8;
    }

    @Override // p472z0.AbstractC7975z, p472z0.InterfaceC7973x
    /* JADX INFO: renamed from: a */
    public boolean mo4671a() {
        return super.mo4671a() && this.f4142o;
    }

    @Override // p472z0.InterfaceC7973x
    /* JADX INFO: renamed from: e */
    public void mo4672e(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !m37410i()) {
            int i8 = this.f4143p;
            if (i8 == 0) {
                m4656E(byteBuffer);
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException();
                }
                m4658H(byteBuffer);
            }
        }
    }

    @Override // p472z0.AbstractC7975z
    /* JADX INFO: renamed from: j */
    protected InterfaceC7973x.b mo4673j(InterfaceC7973x.b bVar) throws InterfaceC7973x.d {
        if (bVar.f35320c == 2) {
            return bVar.f35318a == -1 ? InterfaceC7973x.b.f35317e : bVar;
        }
        throw new InterfaceC7973x.d(bVar);
    }

    @Override // p472z0.AbstractC7975z
    /* JADX INFO: renamed from: l */
    public void mo4674l(InterfaceC7973x.c cVar) {
        if (mo4671a()) {
            this.f4141n = this.f35330b.f35319b * 2;
            int iM4661q = m4661q((m4665u(this.f4139l) * this.f4141n) / 2) * 2;
            if (this.f4146s.length != iM4661q) {
                this.f4146s = new byte[iM4661q];
                this.f4149v = new byte[iM4661q];
            }
        }
        this.f4143p = 0;
        this.f4144q = 0L;
        this.f4145r = 0;
        this.f4147t = 0;
        this.f4148u = 0;
    }

    @Override // p472z0.AbstractC7975z
    /* JADX INFO: renamed from: m */
    public void mo4675m() {
        if (this.f4148u > 0) {
            m4654C(true);
            this.f4145r = 0;
        }
    }

    @Override // p472z0.AbstractC7975z
    /* JADX INFO: renamed from: n */
    public void mo4676n() {
        this.f4142o = false;
        byte[] bArr = AbstractC0144e0.f474f;
        this.f4146s = bArr;
        this.f4149v = bArr;
    }

    /* JADX INFO: renamed from: x */
    public long m4677x() {
        return this.f4144q;
    }

    public C1036L0(long j8, float f9, long j9, int i8, short s8) {
        boolean z8 = false;
        this.f4145r = 0;
        this.f4147t = 0;
        this.f4148u = 0;
        if (f9 >= 0.0f && f9 <= 1.0f) {
            z8 = true;
        }
        AbstractC1315o.m5650d(z8);
        this.f4139l = j8;
        this.f4136i = f9;
        this.f4140m = j9;
        this.f4138k = i8;
        this.f4137j = s8;
        byte[] bArr = AbstractC0144e0.f474f;
        this.f4146s = bArr;
        this.f4149v = bArr;
    }
}
