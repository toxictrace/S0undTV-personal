package p288f0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: f0.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6051b extends AbstractC6052c {
    /* JADX INFO: renamed from: h */
    public static C6051b m30529h(ByteBuffer byteBuffer) {
        return m30530i(byteBuffer, new C6051b());
    }

    /* JADX INFO: renamed from: i */
    public static C6051b m30530i(ByteBuffer byteBuffer, C6051b c6051b) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return c6051b.m30531f(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    /* JADX INFO: renamed from: f */
    public C6051b m30531f(int i8, ByteBuffer byteBuffer) {
        m30532g(i8, byteBuffer);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public void m30532g(int i8, ByteBuffer byteBuffer) {
        m30538c(i8, byteBuffer);
    }

    /* JADX INFO: renamed from: j */
    public C6050a m30533j(C6050a c6050a, int i8) {
        int iM30537b = m30537b(6);
        if (iM30537b != 0) {
            return c6050a.m30520f(m30536a(m30539d(iM30537b) + (i8 * 4)), this.f27159b);
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public int m30534k() {
        int iM30537b = m30537b(6);
        if (iM30537b != 0) {
            return m30540e(iM30537b);
        }
        return 0;
    }

    /* JADX INFO: renamed from: l */
    public int m30535l() {
        int iM30537b = m30537b(4);
        if (iM30537b != 0) {
            return this.f27159b.getInt(iM30537b + this.f27158a);
        }
        return 0;
    }
}
