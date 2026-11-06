package p056G1;

import java.util.Collections;
import java.util.List;
import p010B0.C0118I;
import p086J4.AbstractC1315o;
import p226Z0.InterfaceC3010Z;
import p226Z0.InterfaceC3034u;
import p463y0.C7889x;

/* JADX INFO: renamed from: G1.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0678l implements InterfaceC0680n {

    /* JADX INFO: renamed from: a */
    private final List f2756a;

    /* JADX INFO: renamed from: b */
    private final String f2757b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC3010Z[] f2758c;

    /* JADX INFO: renamed from: d */
    private boolean f2759d;

    /* JADX INFO: renamed from: e */
    private int f2760e;

    /* JADX INFO: renamed from: f */
    private int f2761f;

    /* JADX INFO: renamed from: g */
    private long f2762g = -9223372036854775807L;

    public C0678l(List list, String str) {
        this.f2756a = list;
        this.f2757b = str;
        this.f2758c = new InterfaceC3010Z[list.size()];
    }

    /* JADX INFO: renamed from: g */
    private boolean m3051g(C0118I c0118i, int i8) {
        if (c0118i.m167b() == 0) {
            return false;
        }
        if (c0118i.m159T() != i8) {
            this.f2759d = false;
        }
        this.f2760e--;
        return this.f2759d;
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: a */
    public void mo3006a(C0118I c0118i) {
        if (this.f2759d) {
            if (this.f2760e != 2 || m3051g(c0118i, 32)) {
                if (this.f2760e != 1 || m3051g(c0118i, 0)) {
                    int iM177h = c0118i.m177h();
                    int iM167b = c0118i.m167b();
                    for (InterfaceC3010Z interfaceC3010Z : this.f2758c) {
                        c0118i.m179i0(iM177h);
                        interfaceC3010Z.mo9803e(c0118i, iM167b);
                    }
                    this.f2761f += iM167b;
                }
            }
        }
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: b */
    public void mo3007b() {
        this.f2759d = false;
        this.f2762g = -9223372036854775807L;
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: c */
    public void mo3008c() {
        if (this.f2759d) {
            AbstractC1315o.m5667u(this.f2762g != -9223372036854775807L);
            for (InterfaceC3010Z interfaceC3010Z : this.f2758c) {
                interfaceC3010Z.mo9804f(this.f2762g, 1, this.f2761f, 0, null);
            }
            this.f2759d = false;
        }
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void mo3009d() {
        AbstractC0679m.m3052a(this);
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: e */
    public void mo3010e(long j8, int i8) {
        if ((i8 & 4) == 0) {
            return;
        }
        this.f2759d = true;
        this.f2762g = j8;
        this.f2761f = 0;
        this.f2760e = 2;
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: f */
    public void mo3011f(InterfaceC3034u interfaceC3034u, InterfaceC0663M.d dVar) {
        for (int i8 = 0; i8 < this.f2758c.length; i8++) {
            InterfaceC0663M.a aVar = (InterfaceC0663M.a) this.f2756a.get(i8);
            dVar.m2992a();
            InterfaceC3010Z interfaceC3010ZMo9799v = interfaceC3034u.mo9799v(dVar.m2994c(), 3);
            interfaceC3010ZMo9799v.mo9917c(new C7889x.b().m37125p0(dVar.m2993b()).m37112c0(this.f2757b).m37095G0("application/dvbsubs").m37126q0(Collections.singletonList(aVar.f2641c)).m37129t0(aVar.f2639a).m37104U());
            this.f2758c[i8] = interfaceC3010ZMo9799v;
        }
    }
}
