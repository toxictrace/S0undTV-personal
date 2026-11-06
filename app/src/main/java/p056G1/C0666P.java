package p056G1;

import java.util.List;
import p010B0.C0118I;
import p019C0.C0239l;
import p086J4.AbstractC1315o;
import p226Z0.AbstractC3021h;
import p226Z0.InterfaceC3010Z;
import p226Z0.InterfaceC3034u;
import p463y0.C7889x;

/* JADX INFO: renamed from: G1.P */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0666P {

    /* JADX INFO: renamed from: a */
    private final List f2653a;

    /* JADX INFO: renamed from: b */
    private final String f2654b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC3010Z[] f2655c;

    /* JADX INFO: renamed from: d */
    private final C0239l f2656d;

    public C0666P(List list, String str) {
        this.f2653a = list;
        this.f2654b = str;
        this.f2655c = new InterfaceC3010Z[list.size()];
        C0239l c0239l = new C0239l(new C0239l.b() { // from class: G1.O
            @Override // p019C0.C0239l.b
            /* JADX INFO: renamed from: a */
            public final void mo956a(long j8, C0118I c0118i) {
                AbstractC3021h.m13953b(j8, c0118i, this.f2652a.f2655c);
            }
        });
        this.f2656d = c0239l;
        c0239l.m953g(3);
    }

    /* JADX INFO: renamed from: b */
    public void m3000b(long j8, C0118I c0118i) {
        if (c0118i.m167b() < 9) {
            return;
        }
        int iM142C = c0118i.m142C();
        int iM142C2 = c0118i.m142C();
        int iM159T = c0118i.m159T();
        if (iM142C == 434 && iM142C2 == 1195456820 && iM159T == 3) {
            this.f2656d.m949a(j8, c0118i);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m3001c(InterfaceC3034u interfaceC3034u, InterfaceC0663M.d dVar) {
        for (int i8 = 0; i8 < this.f2655c.length; i8++) {
            dVar.m2992a();
            InterfaceC3010Z interfaceC3010ZMo9799v = interfaceC3034u.mo9799v(dVar.m2994c(), 3);
            C7889x c7889x = (C7889x) this.f2653a.get(i8);
            String str = c7889x.f34893q;
            AbstractC1315o.m5657k("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: %s", str);
            interfaceC3010ZMo9799v.mo9917c(new C7889x.b().m37125p0(dVar.m2993b()).m37112c0(this.f2654b).m37095G0(str).m37097I0(c7889x.f34881e).m37129t0(c7889x.f34880d).m37105V(c7889x.f34871Q).m37126q0(c7889x.f34896t).m37104U());
            this.f2655c[i8] = interfaceC3010ZMo9799v;
        }
    }
}
