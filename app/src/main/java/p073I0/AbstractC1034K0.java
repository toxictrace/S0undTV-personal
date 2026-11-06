package p073I0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p010B0.AbstractC0144e0;

/* JADX INFO: renamed from: I0.K0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1034K0 {
    /* JADX INFO: renamed from: a */
    public static ByteBuffer m4607a(ByteBuffer byteBuffer, int i8, int i9, int i10, int i11) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
        int iPosition = byteBuffer.position();
        while (byteBuffer.hasRemaining() && i10 < i11) {
            m4609c(byteBufferOrder, (int) ((((long) m4608b(byteBuffer, i8)) * ((long) i10)) / ((long) i11)), i8);
            if (byteBuffer.position() == iPosition + i9) {
                i10++;
                iPosition = byteBuffer.position();
            }
        }
        byteBufferOrder.put(byteBuffer);
        byteBufferOrder.flip();
        return byteBufferOrder;
    }

    /* JADX INFO: renamed from: b */
    public static int m4608b(ByteBuffer byteBuffer, int i8) {
        if (i8 == 2) {
            return ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16);
        }
        if (i8 == 3) {
            return ((byteBuffer.get() & 255) - 128) << 24;
        }
        if (i8 == 4) {
            float fM414o = AbstractC0144e0.m414o(byteBuffer.getFloat(), -1.0f, 1.0f);
            return fM414o < 0.0f ? (int) ((-fM414o) * (-2.1474836E9f)) : (int) (fM414o * 2.1474836E9f);
        }
        if (i8 == 21) {
            return ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
        }
        if (i8 == 22) {
            return ((byteBuffer.get() & 255) << 24) | (byteBuffer.get() & 255) | ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
        }
        if (i8 == 268435456) {
            return ((byteBuffer.get() & 255) << 16) | ((byteBuffer.get() & 255) << 24);
        }
        if (i8 == 1342177280) {
            return ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16);
        }
        if (i8 == 1610612736) {
            return (byteBuffer.get() & 255) | ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16) | ((byteBuffer.get() & 255) << 8);
        }
        if (i8 == 1879048192) {
            double dM411n = AbstractC0144e0.m411n(byteBuffer.getDouble(), -1.0d, 1.0d);
            return dM411n < 0.0d ? (int) ((-dM411n) * (-2.147483648E9d)) : (int) (dM411n * 2.147483647E9d);
        }
        if (i8 == 1895825408) {
            float fM414o2 = AbstractC0144e0.m414o(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt())), -1.0f, 1.0f);
            return fM414o2 < 0.0f ? (int) ((-fM414o2) * (-2.1474836E9f)) : (int) (fM414o2 * 2.1474836E9f);
        }
        if (i8 != 1912602624) {
            throw new IllegalStateException();
        }
        double dM411n2 = AbstractC0144e0.m411n(Double.longBitsToDouble(Long.reverseBytes(byteBuffer.getLong())), -1.0d, 1.0d);
        return dM411n2 < 0.0d ? (int) ((-dM411n2) * (-2.147483648E9d)) : (int) (dM411n2 * 2.147483647E9d);
    }

    /* JADX INFO: renamed from: c */
    public static void m4609c(ByteBuffer byteBuffer, int i8, int i9) {
        if (i9 == 2) {
            byteBuffer.put((byte) (i8 >> 16));
            byteBuffer.put((byte) (i8 >> 24));
            return;
        }
        if (i9 == 3) {
            byteBuffer.put((byte) ((i8 >> 24) + 128));
            return;
        }
        if (i9 == 4) {
            if (i8 < 0) {
                byteBuffer.putFloat((-i8) / (-2.1474836E9f));
                return;
            } else {
                byteBuffer.putFloat(i8 / 2.1474836E9f);
                return;
            }
        }
        if (i9 == 21) {
            byteBuffer.put((byte) (i8 >> 8));
            byteBuffer.put((byte) (i8 >> 16));
            byteBuffer.put((byte) (i8 >> 24));
            return;
        }
        if (i9 == 22) {
            byteBuffer.put((byte) i8);
            byteBuffer.put((byte) (i8 >> 8));
            byteBuffer.put((byte) (i8 >> 16));
            byteBuffer.put((byte) (i8 >> 24));
            return;
        }
        if (i9 == 268435456) {
            byteBuffer.put((byte) (i8 >> 24));
            byteBuffer.put((byte) (i8 >> 16));
            return;
        }
        if (i9 == 1342177280) {
            byteBuffer.put((byte) (i8 >> 24));
            byteBuffer.put((byte) (i8 >> 16));
            byteBuffer.put((byte) (i8 >> 8));
            return;
        }
        if (i9 == 1610612736) {
            byteBuffer.put((byte) (i8 >> 24));
            byteBuffer.put((byte) (i8 >> 16));
            byteBuffer.put((byte) (i8 >> 8));
            byteBuffer.put((byte) i8);
            return;
        }
        if (i9 == 1879048192) {
            if (i8 < 0) {
                byteBuffer.putDouble((-i8) / (-2.147483648E9d));
                return;
            } else {
                byteBuffer.putDouble(((double) i8) / 2.147483647E9d);
                return;
            }
        }
        if (i9 == 1895825408) {
            byteBuffer.putInt(Integer.reverseBytes(Float.floatToIntBits(i8 < 0 ? (-i8) / (-2.1474836E9f) : i8 / 2.1474836E9f)));
        } else {
            if (i9 != 1912602624) {
                throw new IllegalStateException();
            }
            byteBuffer.putLong(Long.reverseBytes(Double.doubleToLongBits(i8 < 0 ? (-i8) / (-2.147483648E9d) : ((double) i8) / 2.147483647E9d)));
        }
    }
}
