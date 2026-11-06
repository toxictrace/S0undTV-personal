package p118N0;

import java.nio.ByteBuffer;
import p046F0.C0459i;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: N0.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1729n extends C0459i {

    /* JADX INFO: renamed from: w */
    private long f7568w;

    /* JADX INFO: renamed from: x */
    private int f7569x;

    /* JADX INFO: renamed from: y */
    private int f7570y;

    public C1729n() {
        super(2);
        this.f7570y = 32;
    }

    /* JADX INFO: renamed from: C */
    private boolean m8265C(C0459i c0459i) {
        ByteBuffer byteBuffer;
        if (!m8270G()) {
            return true;
        }
        if (this.f7569x >= this.f7570y) {
            return false;
        }
        ByteBuffer byteBuffer2 = c0459i.f1841q;
        return byteBuffer2 == null || (byteBuffer = this.f1841q) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000;
    }

    /* JADX INFO: renamed from: B */
    public boolean m8266B(C0459i c0459i) {
        AbstractC1315o.m5650d(!c0459i.m2138y());
        AbstractC1315o.m5650d(!c0459i.m2113o());
        AbstractC1315o.m5650d(!c0459i.m2114p());
        if (!m8265C(c0459i)) {
            return false;
        }
        int i8 = this.f7569x;
        this.f7569x = i8 + 1;
        if (i8 == 0) {
            this.f1843s = c0459i.f1843s;
            if (c0459i.m2116r()) {
                m2119u(1);
            }
        }
        ByteBuffer byteBuffer = c0459i.f1841q;
        if (byteBuffer != null) {
            m2136w(byteBuffer.remaining());
            this.f1841q.put(byteBuffer);
        }
        this.f7568w = c0459i.f1843s;
        return true;
    }

    /* JADX INFO: renamed from: D */
    public long m8267D() {
        return this.f1843s;
    }

    /* JADX INFO: renamed from: E */
    public long m8268E() {
        return this.f7568w;
    }

    /* JADX INFO: renamed from: F */
    public int m8269F() {
        return this.f7569x;
    }

    /* JADX INFO: renamed from: G */
    public boolean m8270G() {
        return this.f7569x > 0;
    }

    /* JADX INFO: renamed from: H */
    public void m8271H(int i8) {
        AbstractC1315o.m5650d(i8 > 0);
        this.f7570y = i8;
    }

    @Override // p046F0.C0459i, p046F0.AbstractC0451a
    /* JADX INFO: renamed from: m */
    public void mo2111m() {
        super.mo2111m();
        this.f7569x = 0;
    }
}
