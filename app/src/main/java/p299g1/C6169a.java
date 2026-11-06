package p299g1;

import java.util.List;
import p010B0.C0118I;
import p086J4.AbstractC1315o;
import p226Z0.AbstractC3031r;
import p226Z0.C3000O;
import p226Z0.C3007W;
import p226Z0.C3008X;
import p226Z0.InterfaceC3002Q;
import p226Z0.InterfaceC3032s;
import p226Z0.InterfaceC3033t;
import p226Z0.InterfaceC3034u;
import p319i1.C6293e;
import p419t1.C7319r;
import p446w1.InterfaceC7679t;
import p463y0.C7847E;
import p463y0.C7889x;

/* JADX INFO: renamed from: g1.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6169a implements InterfaceC3032s {

    /* JADX INFO: renamed from: b */
    private InterfaceC3034u f27739b;

    /* JADX INFO: renamed from: c */
    private C6293e f27740c;

    /* JADX INFO: renamed from: d */
    private InterfaceC3033t f27741d;

    /* JADX INFO: renamed from: e */
    private C3007W f27742e;

    /* JADX INFO: renamed from: f */
    private C7319r f27743f;

    /* JADX INFO: renamed from: h */
    private int f27745h;

    /* JADX INFO: renamed from: i */
    private long f27746i;

    /* JADX INFO: renamed from: j */
    private int f27747j;

    /* JADX INFO: renamed from: a */
    private final C0118I f27738a = new C0118I(16);

    /* JADX INFO: renamed from: k */
    private long f27748k = -1;

    /* JADX INFO: renamed from: g */
    private int f27744g = 0;

    /* JADX INFO: renamed from: h */
    private void m30798h() {
        ((InterfaceC3034u) AbstractC1315o.m5662p(this.f27739b)).mo9798q();
        this.f27739b.mo9797n(new InterfaceC3002Q.b(-9223372036854775807L));
        this.f27744g = 4;
    }

    /* JADX INFO: renamed from: i */
    private void m30799i(C6293e c6293e) {
        ((InterfaceC3034u) AbstractC1315o.m5662p(this.f27739b)).mo9799v(1024, 4).mo9917c(new C7889x.b().m37112c0("image/heic").m37133x0(new C7847E(c6293e)).m37104U());
    }

    /* JADX INFO: renamed from: j */
    private boolean m30800j(InterfaceC3033t interfaceC3033t) {
        if (this.f27747j == 0) {
            if (!interfaceC3033t.mo13827c(this.f27738a.m175g(), 0, 8, true)) {
                return false;
            }
            this.f27747j = 8;
            this.f27738a.m179i0(0);
            this.f27746i = this.f27738a.m161V();
            this.f27745h = this.f27738a.m142C();
        }
        if (this.f27746i == 1) {
            interfaceC3033t.readFully(this.f27738a.m175g(), 8, 8);
            this.f27747j += 8;
            this.f27746i = this.f27738a.m166a0();
        }
        if (this.f27745h == 1836086884) {
            long position = interfaceC3033t.getPosition();
            this.f27748k = position;
            int i8 = this.f27747j;
            C6293e c6293e = new C6293e(0L, position - ((long) i8), -9223372036854775807L, position, this.f27746i - ((long) i8));
            this.f27740c = c6293e;
            m30799i(c6293e);
            this.f27744g = 2;
        } else {
            this.f27744g = 1;
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    private void m30801k(InterfaceC3033t interfaceC3033t) {
        interfaceC3033t.mo13834k((int) (this.f27746i - ((long) this.f27747j)));
        this.f27747j = 0;
        this.f27744g = 0;
    }

    /* JADX INFO: renamed from: l */
    private int m30802l(InterfaceC3033t interfaceC3033t, C3000O c3000o) {
        if (this.f27742e == null || interfaceC3033t != this.f27741d) {
            this.f27741d = interfaceC3033t;
            this.f27742e = new C3007W(interfaceC3033t, this.f27748k);
        }
        int iMo2936e = ((C7319r) AbstractC1315o.m5662p(this.f27743f)).mo2936e(this.f27742e, c3000o);
        if (iMo2936e == 1) {
            c3000o.f12529a += this.f27748k;
        }
        return iMo2936e;
    }

    /* JADX INFO: renamed from: m */
    private void m30803m(InterfaceC3033t interfaceC3033t) {
        if (this.f27743f == null) {
            this.f27743f = new C7319r(InterfaceC7679t.a.f32964a, 8);
        }
        C3007W c3007w = new C3007W(interfaceC3033t, this.f27748k);
        this.f27742e = c3007w;
        if (!this.f27743f.mo2937f(c3007w)) {
            m30798h();
        } else {
            this.f27743f.mo2934c(new C3008X(this.f27748k, (InterfaceC3034u) AbstractC1315o.m5662p(this.f27739b)));
            this.f27744g = 3;
        }
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: a */
    public void mo2932a(long j8, long j9) {
        if (j8 != 0) {
            if (this.f27744g == 3) {
                ((C7319r) AbstractC1315o.m5662p(this.f27743f)).mo2932a(j8, j9);
                return;
            }
            return;
        }
        this.f27744g = 0;
        this.f27747j = 0;
        this.f27748k = -1L;
        C7319r c7319r = this.f27743f;
        if (c7319r != null) {
            c7319r.mo2933b();
            this.f27743f = null;
        }
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: b */
    public void mo2933b() {
        C7319r c7319r = this.f27743f;
        if (c7319r != null) {
            c7319r.mo2933b();
            this.f27743f = null;
        }
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: c */
    public void mo2934c(InterfaceC3034u interfaceC3034u) {
        this.f27739b = interfaceC3034u;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: d */
    public /* synthetic */ InterfaceC3032s mo2935d() {
        return AbstractC3031r.m14004b(this);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: e */
    public int mo2936e(InterfaceC3033t interfaceC3033t, C3000O c3000o) {
        while (true) {
            int i8 = this.f27744g;
            if (i8 != 0) {
                if (i8 == 1) {
                    m30801k(interfaceC3033t);
                } else {
                    if (i8 != 2) {
                        if (i8 == 3) {
                            return m30802l(interfaceC3033t, c3000o);
                        }
                        if (i8 == 4) {
                            return -1;
                        }
                        throw new IllegalStateException();
                    }
                    m30803m(interfaceC3033t);
                }
            } else if (!m30800j(interfaceC3033t)) {
                m30798h();
                return -1;
            }
        }
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: f */
    public boolean mo2937f(InterfaceC3033t interfaceC3033t) {
        return AbstractC6171c.m30805a(interfaceC3033t, true);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: g */
    public /* synthetic */ List mo2938g() {
        return AbstractC3031r.m14003a(this);
    }
}
