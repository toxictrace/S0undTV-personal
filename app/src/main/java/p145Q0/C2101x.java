package p145Q0;

import android.net.Uri;
import java.util.Map;
import p010B0.C0118I;
import p028D0.C0291k;
import p028D0.InterfaceC0279A;
import p028D0.InterfaceC0287g;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: Q0.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2101x implements InterfaceC0287g {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0287g f9021a;

    /* JADX INFO: renamed from: b */
    private final int f9022b;

    /* JADX INFO: renamed from: c */
    private final a f9023c;

    /* JADX INFO: renamed from: d */
    private final byte[] f9024d;

    /* JADX INFO: renamed from: e */
    private int f9025e;

    /* JADX INFO: renamed from: Q0.x$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: b */
        void mo9816b(C0118I c0118i);
    }

    public C2101x(InterfaceC0287g interfaceC0287g, int i8, a aVar) {
        AbstractC1315o.m5650d(i8 > 0);
        this.f9021a = interfaceC0287g;
        this.f9022b = i8;
        this.f9023c = aVar;
        this.f9024d = new byte[1];
        this.f9025e = i8;
    }

    /* JADX INFO: renamed from: q */
    private boolean m10034q() {
        if (this.f9021a.read(this.f9024d, 0, 1) == -1) {
            return false;
        }
        int i8 = (this.f9024d[0] & 255) << 4;
        if (i8 == 0) {
            return true;
        }
        byte[] bArr = new byte[i8];
        int i9 = i8;
        int i10 = 0;
        while (i9 > 0) {
            int i11 = this.f9021a.read(bArr, i10, i9);
            if (i11 == -1) {
                return false;
            }
            i10 += i11;
            i9 -= i11;
        }
        while (i8 > 0 && bArr[i8 - 1] == 0) {
            i8--;
        }
        if (i8 > 0) {
            this.f9023c.mo9816b(new C0118I(bArr, i8));
        }
        return true;
    }

    @Override // p028D0.InterfaceC0287g
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: i */
    public Map mo1222i() {
        return this.f9021a.mo1222i();
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: m */
    public Uri mo1220m() {
        return this.f9021a.mo1220m();
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: n */
    public void mo1223n(InterfaceC0279A interfaceC0279A) {
        AbstractC1315o.m5662p(interfaceC0279A);
        this.f9021a.mo1223n(interfaceC0279A);
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: o */
    public long mo1221o(C0291k c0291k) {
        throw new UnsupportedOperationException();
    }

    @Override // p463y0.InterfaceC7880o
    public int read(byte[] bArr, int i8, int i9) {
        if (this.f9025e == 0) {
            if (!m10034q()) {
                return -1;
            }
            this.f9025e = this.f9022b;
        }
        int i10 = this.f9021a.read(bArr, i8, Math.min(this.f9025e, i9));
        if (i10 != -1) {
            this.f9025e -= i10;
        }
        return i10;
    }
}
