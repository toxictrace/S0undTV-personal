package p309h1;

import java.util.List;
import java.util.Objects;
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

/* JADX INFO: renamed from: h1.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6253b implements InterfaceC3032s {

    /* JADX INFO: renamed from: b */
    private InterfaceC3034u f27986b;

    /* JADX INFO: renamed from: c */
    private int f27987c;

    /* JADX INFO: renamed from: d */
    private int f27988d;

    /* JADX INFO: renamed from: e */
    private int f27989e;

    /* JADX INFO: renamed from: g */
    private C6293e f27991g;

    /* JADX INFO: renamed from: h */
    private InterfaceC3033t f27992h;

    /* JADX INFO: renamed from: i */
    private C3007W f27993i;

    /* JADX INFO: renamed from: j */
    private C7319r f27994j;

    /* JADX INFO: renamed from: a */
    private final C0118I f27985a = new C0118I(2);

    /* JADX INFO: renamed from: f */
    private long f27990f = -1;

    /* JADX INFO: renamed from: h */
    private void m31093h() {
        ((InterfaceC3034u) AbstractC1315o.m5662p(this.f27986b)).mo9798q();
        this.f27986b.mo9797n(new InterfaceC3002Q.b(-9223372036854775807L));
        this.f27987c = 6;
    }

    /* JADX INFO: renamed from: i */
    private static C6293e m31094i(String str, long j8) {
        C6254c c6254cM31106b;
        if (j8 == -1 || (c6254cM31106b = AbstractC6255d.m31106b(str)) == null) {
            return null;
        }
        return c6254cM31106b.m31104a(j8);
    }

    /* JADX INFO: renamed from: j */
    private boolean m31095j(C0118I c0118i) {
        if (Objects.equals(c0118i.m153N(), "http://ns.adobe.com/xap/1.0/")) {
            return AbstractC6255d.m31105a(c0118i.m153N());
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    private void m31096k(C6293e c6293e) {
        ((InterfaceC3034u) AbstractC1315o.m5662p(this.f27986b)).mo9799v(1024, 4).mo9917c(new C7889x.b().m37112c0("image/jpeg").m37133x0(new C7847E(c6293e)).m37104U());
    }

    /* JADX INFO: renamed from: l */
    private int m31097l(InterfaceC3033t interfaceC3033t) {
        this.f27985a.m173e0(2);
        interfaceC3033t.mo13836p(this.f27985a.m175g(), 0, 2);
        return this.f27985a.m168b0();
    }

    /* JADX INFO: renamed from: m */
    private int m31098m(InterfaceC3033t interfaceC3033t) {
        this.f27985a.m173e0(2);
        interfaceC3033t.mo13836p(this.f27985a.m175g(), 0, 2);
        return this.f27985a.m168b0() - 2;
    }

    /* JADX INFO: renamed from: n */
    private void m31099n(InterfaceC3033t interfaceC3033t) {
        this.f27985a.m173e0(2);
        interfaceC3033t.readFully(this.f27985a.m175g(), 0, 2);
        int iM168b0 = this.f27985a.m168b0();
        this.f27988d = iM168b0;
        if (iM168b0 == 65498) {
            if (this.f27990f != -1) {
                this.f27987c = 4;
                return;
            } else {
                m31093h();
                return;
            }
        }
        if ((iM168b0 < 65488 || iM168b0 > 65497) && iM168b0 != 65281) {
            this.f27987c = 1;
        }
    }

    /* JADX INFO: renamed from: o */
    private void m31100o(InterfaceC3033t interfaceC3033t) {
        String strM153N;
        if (this.f27988d == 65505) {
            C0118I c0118i = new C0118I(this.f27989e);
            interfaceC3033t.readFully(c0118i.m175g(), 0, this.f27989e);
            if (this.f27991g == null && "http://ns.adobe.com/xap/1.0/".equals(c0118i.m153N()) && (strM153N = c0118i.m153N()) != null) {
                C6293e c6293eM31094i = m31094i(strM153N, interfaceC3033t.mo13826b());
                this.f27991g = c6293eM31094i;
                if (c6293eM31094i != null) {
                    this.f27990f = c6293eM31094i.f28069d;
                }
            }
        } else {
            interfaceC3033t.mo13834k(this.f27989e);
        }
        this.f27987c = 0;
    }

    /* JADX INFO: renamed from: p */
    private void m31101p(InterfaceC3033t interfaceC3033t) {
        this.f27989e = m31098m(interfaceC3033t);
        interfaceC3033t.mo13834k(2);
        this.f27987c = 2;
    }

    /* JADX INFO: renamed from: q */
    private void m31102q(InterfaceC3033t interfaceC3033t) {
        if (!interfaceC3033t.mo13829e(this.f27985a.m175g(), 0, 1, true)) {
            m31093h();
            return;
        }
        interfaceC3033t.mo13833j();
        if (this.f27994j == null) {
            this.f27994j = new C7319r(InterfaceC7679t.a.f32964a, 8);
        }
        C3007W c3007w = new C3007W(interfaceC3033t, this.f27990f);
        this.f27993i = c3007w;
        if (!this.f27994j.mo2937f(c3007w)) {
            m31093h();
        } else {
            this.f27994j.mo2934c(new C3008X(this.f27990f, (InterfaceC3034u) AbstractC1315o.m5662p(this.f27986b)));
            m31103r();
        }
    }

    /* JADX INFO: renamed from: r */
    private void m31103r() {
        m31096k((C6293e) AbstractC1315o.m5662p(this.f27991g));
        this.f27987c = 5;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: a */
    public void mo2932a(long j8, long j9) {
        if (j8 == 0) {
            this.f27987c = 0;
            this.f27994j = null;
        } else if (this.f27987c == 5) {
            ((C7319r) AbstractC1315o.m5662p(this.f27994j)).mo2932a(j8, j9);
        }
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: b */
    public void mo2933b() {
        C7319r c7319r = this.f27994j;
        if (c7319r != null) {
            c7319r.mo2933b();
        }
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: c */
    public void mo2934c(InterfaceC3034u interfaceC3034u) {
        this.f27986b = interfaceC3034u;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: d */
    public /* synthetic */ InterfaceC3032s mo2935d() {
        return AbstractC3031r.m14004b(this);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: e */
    public int mo2936e(InterfaceC3033t interfaceC3033t, C3000O c3000o) {
        int i8 = this.f27987c;
        if (i8 == 0) {
            m31099n(interfaceC3033t);
            return 0;
        }
        if (i8 == 1) {
            m31101p(interfaceC3033t);
            return 0;
        }
        if (i8 == 2) {
            m31100o(interfaceC3033t);
            return 0;
        }
        if (i8 == 4) {
            long position = interfaceC3033t.getPosition();
            long j8 = this.f27990f;
            if (position != j8) {
                c3000o.f12529a = j8;
                return 1;
            }
            m31102q(interfaceC3033t);
            return 0;
        }
        if (i8 != 5) {
            if (i8 == 6) {
                return -1;
            }
            throw new IllegalStateException();
        }
        if (this.f27993i == null || interfaceC3033t != this.f27992h) {
            this.f27992h = interfaceC3033t;
            this.f27993i = new C3007W(interfaceC3033t, this.f27990f);
        }
        int iMo2936e = ((C7319r) AbstractC1315o.m5662p(this.f27994j)).mo2936e(this.f27993i, c3000o);
        if (iMo2936e == 1) {
            c3000o.f12529a += this.f27990f;
        }
        return iMo2936e;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: f */
    public boolean mo2937f(InterfaceC3033t interfaceC3033t) {
        int iM31098m;
        if (m31097l(interfaceC3033t) != 65496) {
            return false;
        }
        while (true) {
            int iM31097l = m31097l(interfaceC3033t);
            this.f27988d = iM31097l;
            if (iM31097l == 65498 || (iM31098m = m31098m(interfaceC3033t)) < 0) {
                break;
            }
            if (this.f27988d != 65505) {
                interfaceC3033t.mo13831g(iM31098m);
            } else {
                this.f27985a.m173e0(iM31098m);
                interfaceC3033t.mo13836p(this.f27985a.m175g(), 0, iM31098m);
                if (m31095j(this.f27985a)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: g */
    public /* synthetic */ List mo2938g() {
        return AbstractC3031r.m14003a(this);
    }
}
