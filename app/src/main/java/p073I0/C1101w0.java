package p073I0;

import java.nio.ByteBuffer;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;
import p131O4.C1796f;
import p472z0.AbstractC7975z;
import p472z0.InterfaceC7973x;

/* JADX INFO: renamed from: I0.w0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1101w0 extends AbstractC7975z {

    /* JADX INFO: renamed from: i */
    private C1796f f4381i;

    /* JADX INFO: renamed from: j */
    private C1796f f4382j;

    /* JADX WARN: Code duplicated, block: B:33:0x0088  */
    /* JADX WARN: Code duplicated, block: B:34:0x0090  */
    /* JADX WARN: Code duplicated, block: B:35:0x0098  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a8  */
    @Override // p472z0.InterfaceC7973x
    /* JADX INFO: renamed from: e */
    public void mo4672e(ByteBuffer byteBuffer) {
        C1796f c1796f = (C1796f) AbstractC1315o.m5662p(this.f4382j);
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferM37412o = m37412o(((iLimit - iPosition) / this.f35330b.f35321d) * this.f35331c.f35321d);
        while (iPosition < iLimit) {
            for (int i8 = 0; i8 < c1796f.m8544f(); i8++) {
                int iM354R = (AbstractC0144e0.m354R(this.f35330b.f35320c) * c1796f.m8542d(i8)) + iPosition;
                int i9 = this.f35330b.f35320c;
                if (i9 == 2) {
                    byteBufferM37412o.putShort(byteBuffer.getShort(iM354R));
                } else if (i9 == 3) {
                    byteBufferM37412o.put(byteBuffer.get(iM354R));
                } else if (i9 == 4) {
                    byteBufferM37412o.putFloat(byteBuffer.getFloat(iM354R));
                } else if (i9 == 21) {
                    AbstractC0144e0.m398i1(byteBufferM37412o, AbstractC0144e0.m397i0(byteBuffer, iM354R));
                } else if (i9 == 22) {
                    byteBufferM37412o.putInt(byteBuffer.getInt(iM354R));
                } else if (i9 == 268435456) {
                    byteBufferM37412o.putShort(byteBuffer.getShort(iM354R));
                } else if (i9 == 1342177280) {
                    AbstractC0144e0.m398i1(byteBufferM37412o, AbstractC0144e0.m397i0(byteBuffer, iM354R));
                } else if (i9 != 1610612736) {
                    if (i9 != 1879048192) {
                        if (i9 == 1895825408) {
                            byteBufferM37412o.putFloat(byteBuffer.getFloat(iM354R));
                        } else if (i9 != 1912602624) {
                            throw new IllegalStateException("Unexpected encoding: " + this.f35330b.f35320c);
                        }
                    }
                    byteBufferM37412o.putDouble(byteBuffer.getDouble(iM354R));
                } else {
                    byteBufferM37412o.putInt(byteBuffer.getInt(iM354R));
                }
            }
            iPosition += this.f35330b.f35321d;
        }
        byteBuffer.position(iLimit);
        byteBufferM37412o.flip();
    }

    @Override // p472z0.AbstractC7975z
    /* JADX INFO: renamed from: j */
    public InterfaceC7973x.b mo4673j(InterfaceC7973x.b bVar) throws InterfaceC7973x.d {
        C1796f c1796f = this.f4381i;
        if (c1796f == null) {
            return InterfaceC7973x.b.f35317e;
        }
        if (!AbstractC0144e0.m345M0(bVar.f35320c)) {
            throw new InterfaceC7973x.d(bVar);
        }
        int iM8544f = c1796f.m8544f();
        boolean z8 = bVar.f35319b != iM8544f;
        int i8 = 0;
        while (i8 < iM8544f) {
            int iM8542d = c1796f.m8542d(i8);
            if (iM8542d >= bVar.f35319b) {
                throw new InterfaceC7973x.d("Channel map (" + c1796f + ") trying to access non-existent input channel.", bVar);
            }
            z8 |= iM8542d != i8;
            i8++;
        }
        return z8 ? new InterfaceC7973x.b(bVar.f35318a, iM8544f, bVar.f35320c) : InterfaceC7973x.b.f35317e;
    }

    @Override // p472z0.AbstractC7975z
    /* JADX INFO: renamed from: l */
    protected void mo4674l(InterfaceC7973x.c cVar) {
        this.f4382j = this.f4381i;
    }

    @Override // p472z0.AbstractC7975z
    /* JADX INFO: renamed from: n */
    protected void mo4676n() {
        this.f4382j = null;
        this.f4381i = null;
    }

    /* JADX INFO: renamed from: p */
    public void m4950p(C1796f c1796f) {
        this.f4381i = c1796f;
    }
}
