package p472z0;

import java.nio.ByteBuffer;
import p010B0.AbstractC0144e0;

/* JADX INFO: renamed from: z0.C */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7949C extends AbstractC7975z {
    /* JADX WARN: Code duplicated, block: B:19:0x0047  */
    @Override // p472z0.InterfaceC7973x
    /* JADX INFO: renamed from: e */
    public void mo4672e(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i8 = iLimit - iPosition;
        int i9 = this.f35330b.f35320c;
        if (i9 == 3) {
            i8 *= 2;
        } else if (i9 == 4) {
            i8 /= 2;
        } else {
            if (i9 != 21) {
                if (i9 == 22) {
                    i8 /= 2;
                } else if (i9 != 268435456) {
                    if (i9 != 1342177280) {
                        if (i9 == 1610612736) {
                            i8 /= 2;
                        } else {
                            if (i9 != 1879048192) {
                                if (i9 == 1895825408) {
                                    i8 /= 2;
                                } else if (i9 != 1912602624) {
                                    throw new IllegalStateException();
                                }
                            }
                            i8 /= 4;
                        }
                    }
                }
            }
            i8 /= 3;
            i8 *= 2;
        }
        ByteBuffer byteBufferM37412o = m37412o(i8);
        int i10 = this.f35330b.f35320c;
        if (i10 == 3) {
            while (iPosition < iLimit) {
                byteBufferM37412o.put((byte) 0);
                byteBufferM37412o.put((byte) ((byteBuffer.get(iPosition) & 255) - 128));
                iPosition++;
            }
        } else if (i10 == 4) {
            while (iPosition < iLimit) {
                short sM414o = (short) (AbstractC0144e0.m414o(byteBuffer.getFloat(iPosition), -1.0f, 1.0f) * 32767.0f);
                byteBufferM37412o.put((byte) (sM414o & 255));
                byteBufferM37412o.put((byte) ((sM414o >> 8) & 255));
                iPosition += 4;
            }
        } else if (i10 == 21) {
            while (iPosition < iLimit) {
                byteBufferM37412o.put(byteBuffer.get(iPosition + 1));
                byteBufferM37412o.put(byteBuffer.get(iPosition + 2));
                iPosition += 3;
            }
        } else if (i10 == 22) {
            while (iPosition < iLimit) {
                byteBufferM37412o.put(byteBuffer.get(iPosition + 2));
                byteBufferM37412o.put(byteBuffer.get(iPosition + 3));
                iPosition += 4;
            }
        } else if (i10 == 268435456) {
            while (iPosition < iLimit) {
                byteBufferM37412o.put(byteBuffer.get(iPosition + 1));
                byteBufferM37412o.put(byteBuffer.get(iPosition));
                iPosition += 2;
            }
        } else if (i10 == 1342177280) {
            while (iPosition < iLimit) {
                byteBufferM37412o.put(byteBuffer.get(iPosition + 1));
                byteBufferM37412o.put(byteBuffer.get(iPosition));
                iPosition += 3;
            }
        } else if (i10 == 1610612736) {
            while (iPosition < iLimit) {
                byteBufferM37412o.put(byteBuffer.get(iPosition + 1));
                byteBufferM37412o.put(byteBuffer.get(iPosition));
                iPosition += 4;
            }
        } else if (i10 == 1879048192) {
            while (iPosition < iLimit) {
                short sM411n = (short) (AbstractC0144e0.m411n(byteBuffer.getDouble(iPosition), -1.0d, 1.0d) * 32767.0d);
                byteBufferM37412o.put((byte) (sM411n & 255));
                byteBufferM37412o.put((byte) ((sM411n >> 8) & 255));
                iPosition += 8;
            }
        } else if (i10 == 1895825408) {
            while (iPosition < iLimit) {
                short sM414o2 = (short) (AbstractC0144e0.m414o(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt(iPosition))), -1.0f, 1.0f) * 32767.0f);
                byteBufferM37412o.put((byte) (sM414o2 & 255));
                byteBufferM37412o.put((byte) ((sM414o2 >> 8) & 255));
                iPosition += 4;
            }
        } else {
            if (i10 != 1912602624) {
                throw new IllegalStateException();
            }
            while (iPosition < iLimit) {
                short sM411n2 = (short) (AbstractC0144e0.m411n(Double.longBitsToDouble(Long.reverseBytes(byteBuffer.getLong(iPosition))), -1.0d, 1.0d) * 32767.0d);
                byteBufferM37412o.put((byte) (sM411n2 & 255));
                byteBufferM37412o.put((byte) ((sM411n2 >> 8) & 255));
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
            return i8 != 2 ? new InterfaceC7973x.b(bVar.f35318a, bVar.f35319b, 2) : InterfaceC7973x.b.f35317e;
        }
        throw new InterfaceC7973x.d(bVar);
    }
}
