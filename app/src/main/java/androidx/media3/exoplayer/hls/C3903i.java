package androidx.media3.exoplayer.hls;

import p046F0.C0459i;
import p055G0.C0613M;
import p086J4.AbstractC1315o;
import p091K0.C1381l;
import p145Q0.AbstractC2069f0;
import p145Q0.InterfaceC2071g0;

/* JADX INFO: renamed from: androidx.media3.exoplayer.hls.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3903i implements InterfaceC2071g0 {

    /* JADX INFO: renamed from: a */
    private final int f17879a;

    /* JADX INFO: renamed from: b */
    private final C3907m f17880b;

    /* JADX INFO: renamed from: c */
    private int f17881c = -1;

    public C3903i(C3907m c3907m, int i8) {
        this.f17880b = c3907m;
        this.f17879a = i8;
    }

    /* JADX INFO: renamed from: g */
    private boolean m19631g() {
        int i8 = this.f17881c;
        return (i8 == -1 || i8 == -3 || i8 == -2) ? false : true;
    }

    @Override // p145Q0.InterfaceC2071g0
    /* JADX INFO: renamed from: a */
    public int mo9737a(C0613M c0613m, C0459i c0459i, int i8) {
        if (this.f17881c == -3) {
            c0459i.m2110k(4);
            return -4;
        }
        if (m19631g()) {
            return this.f17880b.m19677k0(this.f17881c, c0613m, c0459i, i8);
        }
        return -3;
    }

    @Override // p145Q0.InterfaceC2071g0
    /* JADX INFO: renamed from: b */
    public /* synthetic */ int mo9738b() {
        return AbstractC2069f0.m9943a(this);
    }

    @Override // p145Q0.InterfaceC2071g0
    /* JADX INFO: renamed from: c */
    public void mo9739c() throws C1381l {
        int i8 = this.f17881c;
        if (i8 == -2) {
            throw new C1381l(this.f17880b.m19685u().m10017b(this.f17879a).m36879a(0).f34893q);
        }
        if (i8 == -1) {
            this.f17880b.m19666Z();
        } else if (i8 != -3) {
            this.f17880b.m19667a0(i8);
        }
    }

    @Override // p145Q0.InterfaceC2071g0
    /* JADX INFO: renamed from: d */
    public int mo9740d(long j8) {
        if (m19631g()) {
            return this.f17880b.m19687v0(this.f17881c, j8);
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public void m19632e() {
        AbstractC1315o.m5650d(this.f17881c == -1);
        this.f17881c = this.f17880b.m19662C(this.f17879a);
    }

    @Override // p145Q0.InterfaceC2071g0
    /* JADX INFO: renamed from: f */
    public boolean mo9741f() {
        if (this.f17881c != -3) {
            return m19631g() && this.f17880b.m19664U(this.f17881c);
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public void m19633h() {
        if (this.f17881c != -1) {
            this.f17880b.m19688w0(this.f17879a);
            this.f17881c = -1;
        }
    }
}
