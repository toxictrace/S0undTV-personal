package p208X0;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import p019C0.AbstractC0236i;

/* JADX INFO: renamed from: X0.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2755a {

    /* JADX INFO: renamed from: a */
    private static final byte[] f11512a = {-75, 0, 60, 0, 1, 4};

    /* JADX INFO: renamed from: a */
    private static boolean m12959a(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() < f11512a.length) {
            return false;
        }
        int iPosition = byteBuffer.position();
        int i8 = 0;
        while (true) {
            byte[] bArr = f11512a;
            if (i8 >= bArr.length) {
                return true;
            }
            if (byteBuffer.get(iPosition + i8) != bArr[i8]) {
                return false;
            }
            i8++;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m12960b(ByteBuffer byteBuffer) {
        m12962d(byteBuffer, false);
    }

    /* JADX INFO: renamed from: c */
    public static void m12961c(ByteBuffer byteBuffer) {
        m12962d(byteBuffer, true);
    }

    /* JADX INFO: renamed from: d */
    private static void m12962d(ByteBuffer byteBuffer, boolean z8) {
        for (AbstractC0236i.e eVar : AbstractC0236i.m916f(byteBuffer.asReadOnlyBuffer())) {
            if (eVar.f845a == 5) {
                try {
                    AbstractC0236i.c cVarM920a = AbstractC0236i.c.m920a(eVar);
                    if (cVarM920a.f843a == 4 && (!z8 || !m12959a(cVarM920a.f844b))) {
                        byteBuffer.put(eVar.f847c.position(), (byte) 31);
                    }
                } catch (BufferUnderflowException unused) {
                }
            }
        }
    }
}
