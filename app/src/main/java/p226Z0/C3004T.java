package p226Z0;

import java.util.List;
import p010B0.C0118I;
import p086J4.AbstractC1315o;
import p463y0.C7889x;

/* JADX INFO: renamed from: Z0.T */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3004T implements InterfaceC3032s {

    /* JADX INFO: renamed from: a */
    private final int f12537a;

    /* JADX INFO: renamed from: b */
    private final int f12538b;

    /* JADX INFO: renamed from: c */
    private final String f12539c;

    /* JADX INFO: renamed from: d */
    private int f12540d;

    /* JADX INFO: renamed from: e */
    private int f12541e;

    /* JADX INFO: renamed from: f */
    private InterfaceC3034u f12542f;

    /* JADX INFO: renamed from: g */
    private InterfaceC3010Z f12543g;

    public C3004T(int i8, int i9, String str) {
        this.f12537a = i8;
        this.f12538b = i9;
        this.f12539c = str;
    }

    /* JADX INFO: renamed from: h */
    private void m13866h(String str) {
        InterfaceC3010Z interfaceC3010ZMo9799v = this.f12542f.mo9799v(1024, 4);
        this.f12543g = interfaceC3010ZMo9799v;
        interfaceC3010ZMo9799v.mo9917c(new C7889x.b().m37112c0(str).m37095G0(str).m37104U());
        this.f12542f.mo9798q();
        this.f12542f.mo9797n(new C3005U(-9223372036854775807L));
        this.f12541e = 1;
    }

    /* JADX INFO: renamed from: i */
    private void m13867i(InterfaceC3033t interfaceC3033t) {
        int iMo9805g = ((InterfaceC3010Z) AbstractC1315o.m5662p(this.f12543g)).mo9805g(interfaceC3033t, 1024, true);
        if (iMo9805g != -1) {
            this.f12540d += iMo9805g;
            return;
        }
        this.f12541e = 2;
        this.f12543g.mo9804f(0L, 1, this.f12540d, 0, null);
        this.f12540d = 0;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: a */
    public void mo2932a(long j8, long j9) {
        if (j8 == 0 || this.f12541e == 1) {
            this.f12541e = 1;
            this.f12540d = 0;
        }
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: c */
    public void mo2934c(InterfaceC3034u interfaceC3034u) {
        this.f12542f = interfaceC3034u;
        m13866h(this.f12539c);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: d */
    public /* synthetic */ InterfaceC3032s mo2935d() {
        return AbstractC3031r.m14004b(this);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: e */
    public int mo2936e(InterfaceC3033t interfaceC3033t, C3000O c3000o) {
        int i8 = this.f12541e;
        if (i8 == 1) {
            m13867i(interfaceC3033t);
            return 0;
        }
        if (i8 == 2) {
            return -1;
        }
        throw new IllegalStateException();
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: f */
    public boolean mo2937f(InterfaceC3033t interfaceC3033t) {
        AbstractC1315o.m5667u((this.f12537a == -1 || this.f12538b == -1) ? false : true);
        C0118I c0118i = new C0118I(this.f12538b);
        interfaceC3033t.mo13836p(c0118i.m175g(), 0, this.f12538b);
        return c0118i.m168b0() == this.f12537a;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: g */
    public /* synthetic */ List mo2938g() {
        return AbstractC3031r.m14003a(this);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: b */
    public void mo2933b() {
    }
}
