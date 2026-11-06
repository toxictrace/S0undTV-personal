package p073I0;

import java.nio.ByteBuffer;
import p010B0.AbstractC0144e0;
import p131O4.AbstractC1798h;
import p472z0.AbstractC7975z;
import p472z0.InterfaceC7973x;

/* JADX INFO: renamed from: I0.Q0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1046Q0 extends AbstractC7975z {
    /* JADX INFO: renamed from: p */
    private static void m4715p(int i8, ByteBuffer byteBuffer) {
        float f9 = (float) (((double) i8) * 4.656612875245797E-10d);
        byteBuffer.putInt(Float.isNaN(f9) ? 0 : Float.floatToIntBits(f9));
    }

    @Override // p472z0.InterfaceC7973x
    /* JADX INFO: renamed from: e */
    public void mo4672e(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferM37412o;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i8 = iLimit - iPosition;
        int i9 = this.f35330b.f35320c;
        if (i9 == 2) {
            byteBufferM37412o = m37412o(i8 * 2);
            while (iPosition < iLimit) {
                m4715p(byteBuffer.getShort(iPosition) << 16, byteBufferM37412o);
                iPosition += 2;
            }
        } else if (i9 == 3) {
            byteBufferM37412o = m37412o(i8 * 4);
            while (iPosition < iLimit) {
                m4715p(((byteBuffer.get(iPosition) & 255) - 128) << 24, byteBufferM37412o);
                iPosition++;
            }
        } else if (i9 == 21) {
            byteBufferM37412o = m37412o((i8 / 3) * 4);
            while (iPosition < iLimit) {
                m4715p(AbstractC1798h.m8566i(byteBuffer.get(iPosition + 2), byteBuffer.get(iPosition + 1), byteBuffer.get(iPosition), (byte) 0), byteBufferM37412o);
                iPosition += 3;
            }
        } else if (i9 == 22) {
            byteBufferM37412o = m37412o(i8);
            while (iPosition < iLimit) {
                m4715p(byteBuffer.getInt(iPosition), byteBufferM37412o);
                iPosition += 4;
            }
        } else if (i9 == 268435456) {
            byteBufferM37412o = m37412o(i8 * 2);
            while (iPosition < iLimit) {
                m4715p(Short.reverseBytes(byteBuffer.getShort(iPosition)) << 16, byteBufferM37412o);
                iPosition += 2;
            }
        } else if (i9 == 1342177280) {
            byteBufferM37412o = m37412o((i8 / 3) * 4);
            while (iPosition < iLimit) {
                m4715p(AbstractC1798h.m8566i(byteBuffer.get(iPosition), byteBuffer.get(iPosition + 1), byteBuffer.get(iPosition + 2), (byte) 0), byteBufferM37412o);
                iPosition += 3;
            }
        } else if (i9 == 1610612736) {
            byteBufferM37412o = m37412o(i8);
            while (iPosition < iLimit) {
                m4715p(Integer.reverseBytes(byteBuffer.getInt(iPosition)), byteBufferM37412o);
                iPosition += 4;
            }
        } else if (i9 == 1879048192) {
            byteBufferM37412o = m37412o(i8 / 2);
            while (iPosition < iLimit) {
                byteBufferM37412o.putFloat((float) byteBuffer.getDouble(iPosition));
                iPosition += 8;
            }
        } else if (i9 == 1895825408) {
            byteBufferM37412o = m37412o(i8);
            while (iPosition < iLimit) {
                byteBufferM37412o.putFloat(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt(iPosition))));
                iPosition += 4;
            }
        } else {
            if (i9 != 1912602624) {
                throw new IllegalStateException();
            }
            byteBufferM37412o = m37412o(i8 / 2);
            while (iPosition < iLimit) {
                byteBufferM37412o.putFloat((float) Double.longBitsToDouble(Long.reverseBytes(byteBuffer.getLong(iPosition))));
                iPosition += 8;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferM37412o.flip();
    }

    @Override // p472z0.AbstractC7975z
    /* JADX INFO: renamed from: j */
    public InterfaceC7973x.b mo4673j(InterfaceC7973x.b bVar) throws InterfaceC7973x.d {
        int i8 = bVar.f35320c;
        if (AbstractC0144e0.m345M0(i8)) {
            return i8 != 4 ? new InterfaceC7973x.b(bVar.f35318a, bVar.f35319b, 4) : InterfaceC7973x.b.f35317e;
        }
        throw new InterfaceC7973x.d(bVar);
    }
}
