package p073I0;

import java.nio.ByteBuffer;
import p010B0.AbstractC0144e0;
import p472z0.AbstractC7975z;
import p472z0.InterfaceC7973x;

/* JADX INFO: renamed from: I0.R0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1047R0 extends AbstractC7975z {

    /* JADX INFO: renamed from: i */
    private int f4192i;

    /* JADX INFO: renamed from: j */
    private int f4193j;

    /* JADX INFO: renamed from: k */
    private boolean f4194k;

    /* JADX INFO: renamed from: l */
    private int f4195l;

    /* JADX INFO: renamed from: m */
    private byte[] f4196m = AbstractC0144e0.f474f;

    /* JADX INFO: renamed from: n */
    private int f4197n;

    /* JADX INFO: renamed from: o */
    private long f4198o;

    @Override // p472z0.AbstractC7975z, p472z0.InterfaceC7973x
    /* JADX INFO: renamed from: b */
    public ByteBuffer mo4716b() {
        int i8;
        if (super.mo4717c() && (i8 = this.f4197n) > 0) {
            m37412o(i8).put(this.f4196m, 0, this.f4197n).flip();
            this.f4197n = 0;
        }
        return super.mo4716b();
    }

    @Override // p472z0.AbstractC7975z, p472z0.InterfaceC7973x
    /* JADX INFO: renamed from: c */
    public boolean mo4717c() {
        return super.mo4717c() && this.f4197n == 0;
    }

    @Override // p472z0.InterfaceC7973x
    /* JADX INFO: renamed from: e */
    public void mo4672e(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i8 = iLimit - iPosition;
        if (i8 == 0) {
            return;
        }
        int iMin = Math.min(i8, this.f4195l);
        this.f4198o += (long) (iMin / this.f35330b.f35321d);
        this.f4195l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f4195l > 0) {
            return;
        }
        int i9 = i8 - iMin;
        int length = (this.f4197n + i9) - this.f4196m.length;
        ByteBuffer byteBufferM37412o = m37412o(length);
        int iM417p = AbstractC0144e0.m417p(length, 0, this.f4197n);
        byteBufferM37412o.put(this.f4196m, 0, iM417p);
        int iM417p2 = AbstractC0144e0.m417p(length - iM417p, 0, i9);
        byteBuffer.limit(byteBuffer.position() + iM417p2);
        byteBufferM37412o.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i10 = i9 - iM417p2;
        int i11 = this.f4197n - iM417p;
        this.f4197n = i11;
        byte[] bArr = this.f4196m;
        System.arraycopy(bArr, iM417p, bArr, 0, i11);
        byteBuffer.get(this.f4196m, this.f4197n, i10);
        this.f4197n += i10;
        byteBufferM37412o.flip();
    }

    @Override // p472z0.AbstractC7975z, p472z0.InterfaceC7973x
    /* JADX INFO: renamed from: h */
    public long mo4718h(long j8) {
        return Math.max(0L, j8 - AbstractC0144e0.m404k1(this.f4193j + this.f4192i, this.f35330b.f35318a));
    }

    @Override // p472z0.AbstractC7975z
    /* JADX INFO: renamed from: j */
    public InterfaceC7973x.b mo4673j(InterfaceC7973x.b bVar) throws InterfaceC7973x.d {
        if (!AbstractC0144e0.m345M0(bVar.f35320c)) {
            throw new InterfaceC7973x.d(bVar);
        }
        this.f4194k = true;
        return (this.f4192i == 0 && this.f4193j == 0) ? InterfaceC7973x.b.f35317e : bVar;
    }

    @Override // p472z0.AbstractC7975z
    /* JADX INFO: renamed from: l */
    protected void mo4674l(InterfaceC7973x.c cVar) {
        if (this.f4194k) {
            this.f4194k = false;
            int i8 = this.f4193j;
            int i9 = this.f35330b.f35321d;
            this.f4196m = new byte[i8 * i9];
            this.f4195l = this.f4192i * i9;
        }
        this.f4197n = 0;
    }

    @Override // p472z0.AbstractC7975z
    /* JADX INFO: renamed from: m */
    protected void mo4675m() {
        if (this.f4194k) {
            int i8 = this.f4197n;
            if (i8 > 0) {
                this.f4198o += (long) (i8 / this.f35330b.f35321d);
            }
            this.f4197n = 0;
        }
    }

    @Override // p472z0.AbstractC7975z
    /* JADX INFO: renamed from: n */
    protected void mo4676n() {
        this.f4196m = AbstractC0144e0.f474f;
    }

    /* JADX INFO: renamed from: p */
    public long m4719p() {
        return this.f4198o;
    }

    /* JADX INFO: renamed from: q */
    public void m4720q() {
        this.f4198o = 0L;
    }

    /* JADX INFO: renamed from: r */
    public void m4721r(int i8, int i9) {
        this.f4192i = i8;
        this.f4193j = i9;
    }
}
