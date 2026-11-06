package p056G1;

import p010B0.AbstractC0144e0;
import p010B0.C0118I;
import p010B0.C0128T;
import p086J4.AbstractC1315o;
import p226Z0.InterfaceC3010Z;
import p226Z0.InterfaceC3034u;
import p463y0.C7889x;

/* JADX INFO: renamed from: G1.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0691y implements InterfaceC0655E {

    /* JADX INFO: renamed from: a */
    private C7889x f2970a;

    /* JADX INFO: renamed from: b */
    private C0128T f2971b;

    /* JADX INFO: renamed from: c */
    private InterfaceC3010Z f2972c;

    public C0691y(String str, String str2) {
        this.f2970a = new C7889x.b().m37112c0(str2).m37095G0(str).m37104U();
    }

    /* JADX INFO: renamed from: b */
    private void m3136b() {
        AbstractC1315o.m5662p(this.f2971b);
        AbstractC0144e0.m396i(this.f2972c);
    }

    @Override // p056G1.InterfaceC0655E
    /* JADX INFO: renamed from: a */
    public void mo2945a(C0118I c0118i) {
        m3136b();
        long jM289e = this.f2971b.m289e();
        long jM290f = this.f2971b.m290f();
        if (jM289e == -9223372036854775807L || jM290f == -9223372036854775807L) {
            return;
        }
        C7889x c7889x = this.f2970a;
        if (jM290f != c7889x.f34898v) {
            C7889x c7889xM37104U = c7889x.m37038b().m37100L0(jM290f).m37104U();
            this.f2970a = c7889xM37104U;
            this.f2972c.mo9917c(c7889xM37104U);
        }
        int iM167b = c0118i.m167b();
        this.f2972c.mo9803e(c0118i, iM167b);
        this.f2972c.mo9804f(jM289e, 1, iM167b, 0, null);
    }

    @Override // p056G1.InterfaceC0655E
    /* JADX INFO: renamed from: c */
    public void mo2946c(C0128T c0128t, InterfaceC3034u interfaceC3034u, InterfaceC0663M.d dVar) {
        this.f2971b = c0128t;
        dVar.m2992a();
        InterfaceC3010Z interfaceC3010ZMo9799v = interfaceC3034u.mo9799v(dVar.m2994c(), 5);
        this.f2972c = interfaceC3010ZMo9799v;
        interfaceC3010ZMo9799v.mo9917c(this.f2970a);
    }
}
