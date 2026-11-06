package p145Q0;

import android.util.LongSparseArray;
import java.nio.ByteBuffer;
import p046F0.C0459i;
import p055G0.C0613M;
import p463y0.C7889x;

/* JADX INFO: renamed from: Q0.T */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2051T implements InterfaceC2071g0 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC2071g0 f8668a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2071g0 f8669b;

    /* JADX INFO: renamed from: f */
    private final int f8673f;

    /* JADX INFO: renamed from: g */
    private byte[] f8674g;

    /* JADX INFO: renamed from: i */
    private boolean f8676i;

    /* JADX INFO: renamed from: j */
    private boolean f8677j;

    /* JADX INFO: renamed from: c */
    private final C0613M f8670c = new C0613M();

    /* JADX INFO: renamed from: d */
    private final C0459i f8671d = new C0459i(1);

    /* JADX INFO: renamed from: e */
    private final LongSparseArray f8672e = new LongSparseArray();

    /* JADX INFO: renamed from: h */
    private long f8675h = -9223372036854775807L;

    C2051T(InterfaceC2071g0 interfaceC2071g0, InterfaceC2071g0 interfaceC2071g1, C7889x c7889x) {
        this.f8668a = interfaceC2071g0;
        this.f8669b = interfaceC2071g1;
        this.f8673f = m9735i(c7889x);
    }

    /* JADX INFO: renamed from: e */
    private static void m9732e(C0459i c0459i, byte[] bArr) {
        c0459i.m2135A(bArr.length);
        c0459i.f1844t.put(bArr);
        c0459i.m2110k(268435456);
    }

    /* JADX INFO: renamed from: g */
    private void m9733g() {
        while (this.f8672e.size() > this.f8673f) {
            this.f8672e.removeAt(0);
        }
    }

    /* JADX INFO: renamed from: h */
    private byte[] m9734h(long j8) {
        byte[] bArr;
        int size = this.f8672e.size() - 1;
        while (true) {
            if (size < 0) {
                bArr = null;
                break;
            }
            if (this.f8672e.keyAt(size) <= j8) {
                bArr = (byte[]) this.f8672e.valueAt(size);
                break;
            }
            size--;
        }
        if (bArr != null) {
            this.f8674g = bArr;
        }
        return this.f8674g;
    }

    /* JADX INFO: renamed from: i */
    private static int m9735i(C7889x c7889x) {
        int i8 = c7889x.f34895s;
        if (i8 != -1) {
            return i8 + 2;
        }
        return 18;
    }

    /* JADX INFO: renamed from: l */
    private void m9736l(long j8) {
        int length;
        if (this.f8677j) {
            return;
        }
        while (true) {
            this.f8671d.mo2111m();
            int i8 = 0;
            int iMo9737a = this.f8669b.mo9737a(this.f8670c, this.f8671d, 0);
            if (iMo9737a == -3) {
                return;
            }
            if (iMo9737a != -5) {
                if (this.f8671d.m2114p()) {
                    this.f8677j = true;
                    return;
                }
                long j9 = this.f8671d.f1843s;
                long j10 = this.f8675h;
                if (j10 != -9223372036854775807L && j9 < j10) {
                    this.f8676i = true;
                    this.f8672e.clear();
                    this.f8674g = null;
                }
                this.f8675h = j9;
                C0459i c0459i = this.f8671d;
                ByteBuffer byteBuffer = c0459i.f1841q;
                if (!this.f8676i && byteBuffer != null) {
                    c0459i.m2137x();
                    C7889x c7889x = this.f8670c.f2482b;
                    if (c7889x != null) {
                        length = 0;
                        for (int i9 = 0; i9 < c7889x.f34896t.size(); i9++) {
                            length += ((byte[]) c7889x.f34896t.get(i9)).length;
                        }
                    } else {
                        length = 0;
                    }
                    byte[] bArr = new byte[length + byteBuffer.remaining()];
                    if (c7889x != null) {
                        int length2 = 0;
                        for (int i10 = 0; i10 < c7889x.f34896t.size(); i10++) {
                            byte[] bArr2 = (byte[]) c7889x.f34896t.get(i10);
                            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
                            length2 += bArr2.length;
                        }
                        i8 = length2;
                    }
                    byteBuffer.get(bArr, i8, byteBuffer.remaining());
                    this.f8672e.put(j9, bArr);
                    m9733g();
                }
                if (j9 > j8) {
                    return;
                }
            }
        }
    }

    @Override // p145Q0.InterfaceC2071g0
    /* JADX INFO: renamed from: a */
    public int mo9737a(C0613M c0613m, C0459i c0459i, int i8) {
        int iMo9737a = this.f8668a.mo9737a(c0613m, c0459i, i8);
        if (iMo9737a == -4 && !c0459i.m2114p() && (i8 & 4) == 0 && (i8 & 1) == 0 && !this.f8676i) {
            m9736l(c0459i.f1843s);
            byte[] bArrM9734h = m9734h(c0459i.f1843s);
            if (bArrM9734h != null) {
                m9732e(c0459i, bArrM9734h);
            }
        }
        return iMo9737a;
    }

    @Override // p145Q0.InterfaceC2071g0
    /* JADX INFO: renamed from: b */
    public int mo9738b() {
        return this.f8668a.mo9738b();
    }

    @Override // p145Q0.InterfaceC2071g0
    /* JADX INFO: renamed from: c */
    public void mo9739c() {
        this.f8668a.mo9739c();
        if (this.f8676i) {
            return;
        }
        this.f8669b.mo9739c();
    }

    @Override // p145Q0.InterfaceC2071g0
    /* JADX INFO: renamed from: d */
    public int mo9740d(long j8) {
        return this.f8668a.mo9740d(j8);
    }

    @Override // p145Q0.InterfaceC2071g0
    /* JADX INFO: renamed from: f */
    public boolean mo9741f() {
        return this.f8668a.mo9741f();
    }

    /* JADX INFO: renamed from: j */
    InterfaceC2071g0 m9742j() {
        return this.f8669b;
    }

    /* JADX INFO: renamed from: k */
    InterfaceC2071g0 m9743k() {
        return this.f8668a;
    }

    /* JADX INFO: renamed from: m */
    void m9744m() {
        this.f8672e.clear();
        this.f8674g = null;
        this.f8675h = -9223372036854775807L;
        this.f8676i = false;
        this.f8677j = false;
        this.f8671d.mo2111m();
    }
}
