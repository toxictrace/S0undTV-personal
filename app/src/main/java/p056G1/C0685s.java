package p056G1;

import p010B0.AbstractC0172u;
import p010B0.C0118I;
import p086J4.AbstractC1315o;
import p226Z0.InterfaceC3010Z;
import p226Z0.InterfaceC3034u;
import p463y0.C7889x;

/* JADX INFO: renamed from: G1.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0685s implements InterfaceC0680n {

    /* JADX INFO: renamed from: a */
    private final String f2892a;

    /* JADX INFO: renamed from: c */
    private InterfaceC3010Z f2894c;

    /* JADX INFO: renamed from: d */
    private boolean f2895d;

    /* JADX INFO: renamed from: f */
    private int f2897f;

    /* JADX INFO: renamed from: g */
    private int f2898g;

    /* JADX INFO: renamed from: b */
    private final C0118I f2893b = new C0118I(10);

    /* JADX INFO: renamed from: e */
    private long f2896e = -9223372036854775807L;

    public C0685s(String str) {
        this.f2892a = str;
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: a */
    public void mo3006a(C0118I c0118i) {
        AbstractC1315o.m5662p(this.f2894c);
        if (this.f2895d) {
            int iM167b = c0118i.m167b();
            int i8 = this.f2898g;
            if (i8 < 10) {
                int iMin = Math.min(iM167b, 10 - i8);
                System.arraycopy(c0118i.m175g(), c0118i.m177h(), this.f2893b.m175g(), this.f2898g, iMin);
                if (this.f2898g + iMin == 10) {
                    this.f2893b.m179i0(0);
                    if (73 != this.f2893b.m159T() || 68 != this.f2893b.m159T() || 51 != this.f2893b.m159T()) {
                        AbstractC0172u.m613h("Id3Reader", "Discarding invalid ID3 tag");
                        this.f2895d = false;
                        return;
                    } else {
                        this.f2893b.m180j0(3);
                        this.f2897f = this.f2893b.m158S() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iM167b, this.f2897f - this.f2898g);
            this.f2894c.mo9803e(c0118i, iMin2);
            this.f2898g += iMin2;
        }
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: b */
    public void mo3007b() {
        this.f2895d = false;
        this.f2896e = -9223372036854775807L;
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: c */
    public void mo3008c() {
        int i8;
        AbstractC1315o.m5662p(this.f2894c);
        if (this.f2895d && (i8 = this.f2897f) != 0 && this.f2898g == i8) {
            AbstractC1315o.m5667u(this.f2896e != -9223372036854775807L);
            this.f2894c.mo9804f(this.f2896e, 1, this.f2897f, 0, null);
            this.f2895d = false;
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
        this.f2895d = true;
        this.f2896e = j8;
        this.f2897f = 0;
        this.f2898g = 0;
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: f */
    public void mo3011f(InterfaceC3034u interfaceC3034u, InterfaceC0663M.d dVar) {
        dVar.m2992a();
        InterfaceC3010Z interfaceC3010ZMo9799v = interfaceC3034u.mo9799v(dVar.m2994c(), 5);
        this.f2894c = interfaceC3010ZMo9799v;
        interfaceC3010ZMo9799v.mo9917c(new C7889x.b().m37125p0(dVar.m2993b()).m37112c0(this.f2892a).m37095G0("application/id3").m37104U());
    }
}
