package p056G1;

import java.util.List;
import p010B0.C0118I;
import p019C0.C0239l;
import p086J4.AbstractC1315o;
import p226Z0.AbstractC3021h;
import p226Z0.InterfaceC3010Z;
import p226Z0.InterfaceC3034u;
import p463y0.C7889x;

/* JADX INFO: renamed from: G1.H */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0658H {

    /* JADX INFO: renamed from: a */
    private final List f2593a;

    /* JADX INFO: renamed from: b */
    private final String f2594b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC3010Z[] f2595c;

    /* JADX INFO: renamed from: d */
    private final C0239l f2596d = new C0239l(new C0239l.b() { // from class: G1.G
        @Override // p019C0.C0239l.b
        /* JADX INFO: renamed from: a */
        public final void mo956a(long j8, C0118I c0118i) {
            AbstractC3021h.m13952a(j8, c0118i, this.f2592a.f2595c);
        }
    });

    public C0658H(List list, String str) {
        this.f2593a = list;
        this.f2594b = str;
        this.f2595c = new InterfaceC3010Z[list.size()];
    }

    /* JADX INFO: renamed from: b */
    public void m2951b() {
        this.f2596d.m951d();
    }

    /* JADX INFO: renamed from: c */
    public void m2952c(long j8, C0118I c0118i) {
        this.f2596d.m949a(j8, c0118i);
    }

    /* JADX INFO: renamed from: d */
    public void m2953d(InterfaceC3034u interfaceC3034u, InterfaceC0663M.d dVar) {
        for (int i8 = 0; i8 < this.f2595c.length; i8++) {
            dVar.m2992a();
            InterfaceC3010Z interfaceC3010ZMo9799v = interfaceC3034u.mo9799v(dVar.m2994c(), 3);
            C7889x c7889x = (C7889x) this.f2593a.get(i8);
            String str = c7889x.f34893q;
            AbstractC1315o.m5657k("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: %s", str);
            String strM2993b = c7889x.f34877a;
            if (strM2993b == null) {
                strM2993b = dVar.m2993b();
            }
            interfaceC3010ZMo9799v.mo9917c(new C7889x.b().m37125p0(strM2993b).m37112c0(this.f2594b).m37095G0(str).m37097I0(c7889x.f34881e).m37129t0(c7889x.f34880d).m37105V(c7889x.f34871Q).m37126q0(c7889x.f34896t).m37104U());
            this.f2595c[i8] = interfaceC3010ZMo9799v;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m2954e() {
        this.f2596d.m951d();
    }

    /* JADX INFO: renamed from: f */
    public void m2955f(int i8) {
        this.f2596d.m953g(i8);
    }
}
