package p288f0;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: f0.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6050a extends AbstractC6052c {
    /* JADX INFO: renamed from: f */
    public C6050a m30520f(int i8, ByteBuffer byteBuffer) {
        m30521g(i8, byteBuffer);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public void m30521g(int i8, ByteBuffer byteBuffer) {
        m30538c(i8, byteBuffer);
    }

    /* JADX INFO: renamed from: h */
    public int m30522h(int i8) {
        int iM30537b = m30537b(16);
        if (iM30537b != 0) {
            return this.f27159b.getInt(m30539d(iM30537b) + (i8 * 4));
        }
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public int m30523i() {
        int iM30537b = m30537b(16);
        if (iM30537b != 0) {
            return m30540e(iM30537b);
        }
        return 0;
    }

    /* JADX INFO: renamed from: j */
    public boolean m30524j() {
        int iM30537b = m30537b(6);
        return (iM30537b == 0 || this.f27159b.get(iM30537b + this.f27158a) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: k */
    public short m30525k() {
        int iM30537b = m30537b(14);
        if (iM30537b != 0) {
            return this.f27159b.getShort(iM30537b + this.f27158a);
        }
        return (short) 0;
    }

    /* JADX INFO: renamed from: l */
    public int m30526l() {
        int iM30537b = m30537b(4);
        if (iM30537b != 0) {
            return this.f27159b.getInt(iM30537b + this.f27158a);
        }
        return 0;
    }

    /* JADX INFO: renamed from: m */
    public short m30527m() {
        int iM30537b = m30537b(8);
        if (iM30537b != 0) {
            return this.f27159b.getShort(iM30537b + this.f27158a);
        }
        return (short) 0;
    }

    /* JADX INFO: renamed from: n */
    public short m30528n() {
        int iM30537b = m30537b(12);
        if (iM30537b != 0) {
            return this.f27159b.getShort(iM30537b + this.f27158a);
        }
        return (short) 0;
    }
}
