package p056G1;

import java.util.Collections;
import p010B0.C0115F;
import p010B0.C0118I;
import p086J4.AbstractC1315o;
import p226Z0.AbstractC3011a;
import p226Z0.InterfaceC3010Z;
import p226Z0.InterfaceC3034u;
import p463y0.C7849G;
import p463y0.C7889x;

/* JADX INFO: renamed from: G1.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0686t implements InterfaceC0680n {

    /* JADX INFO: renamed from: a */
    private final String f2899a;

    /* JADX INFO: renamed from: b */
    private final int f2900b;

    /* JADX INFO: renamed from: c */
    private final String f2901c;

    /* JADX INFO: renamed from: d */
    private final C0118I f2902d;

    /* JADX INFO: renamed from: e */
    private final C0115F f2903e;

    /* JADX INFO: renamed from: f */
    private InterfaceC3010Z f2904f;

    /* JADX INFO: renamed from: g */
    private String f2905g;

    /* JADX INFO: renamed from: h */
    private C7889x f2906h;

    /* JADX INFO: renamed from: i */
    private int f2907i;

    /* JADX INFO: renamed from: j */
    private int f2908j;

    /* JADX INFO: renamed from: k */
    private int f2909k;

    /* JADX INFO: renamed from: l */
    private int f2910l;

    /* JADX INFO: renamed from: m */
    private long f2911m;

    /* JADX INFO: renamed from: n */
    private boolean f2912n;

    /* JADX INFO: renamed from: o */
    private int f2913o;

    /* JADX INFO: renamed from: p */
    private int f2914p;

    /* JADX INFO: renamed from: q */
    private int f2915q;

    /* JADX INFO: renamed from: r */
    private boolean f2916r;

    /* JADX INFO: renamed from: s */
    private long f2917s;

    /* JADX INFO: renamed from: t */
    private int f2918t;

    /* JADX INFO: renamed from: u */
    private long f2919u;

    /* JADX INFO: renamed from: v */
    private int f2920v;

    /* JADX INFO: renamed from: w */
    private String f2921w;

    public C0686t(String str, int i8, String str2) {
        this.f2899a = str;
        this.f2900b = i8;
        this.f2901c = str2;
        C0118I c0118i = new C0118I(1024);
        this.f2902d = c0118i;
        this.f2903e = new C0115F(c0118i.m175g());
        this.f2911m = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: g */
    private static long m3097g(C0115F c0115f) {
        return c0115f.m115h((c0115f.m115h(2) + 1) * 8);
    }

    /* JADX INFO: renamed from: h */
    private void m3098h(C0115F c0115f) throws C7849G {
        if (!c0115f.m114g()) {
            this.f2912n = true;
            m3103m(c0115f);
        } else if (!this.f2912n) {
            return;
        }
        if (this.f2913o != 0) {
            throw C7849G.m36770a(null, null);
        }
        if (this.f2914p != 0) {
            throw C7849G.m36770a(null, null);
        }
        m3102l(c0115f, m3101k(c0115f));
        if (this.f2916r) {
            c0115f.m125r((int) this.f2917s);
        }
    }

    /* JADX INFO: renamed from: i */
    private int m3099i(C0115F c0115f) throws C7849G {
        int iM109b = c0115f.m109b();
        AbstractC3011a.b bVarM13875d = AbstractC3011a.m13875d(c0115f, true);
        this.f2921w = bVarM13875d.f12559c;
        this.f2918t = bVarM13875d.f12557a;
        this.f2920v = bVarM13875d.f12558b;
        return iM109b - c0115f.m109b();
    }

    /* JADX INFO: renamed from: j */
    private void m3100j(C0115F c0115f) {
        int iM115h = c0115f.m115h(3);
        this.f2915q = iM115h;
        if (iM115h == 0) {
            c0115f.m125r(8);
            return;
        }
        if (iM115h == 1) {
            c0115f.m125r(9);
            return;
        }
        if (iM115h == 3 || iM115h == 4 || iM115h == 5) {
            c0115f.m125r(6);
        } else {
            if (iM115h != 6 && iM115h != 7) {
                throw new IllegalStateException();
            }
            c0115f.m125r(1);
        }
    }

    /* JADX INFO: renamed from: k */
    private int m3101k(C0115F c0115f) throws C7849G {
        int iM115h;
        if (this.f2915q != 0) {
            throw C7849G.m36770a(null, null);
        }
        int i8 = 0;
        do {
            iM115h = c0115f.m115h(8);
            i8 += iM115h;
        } while (iM115h == 255);
        return i8;
    }

    /* JADX INFO: renamed from: l */
    private void m3102l(C0115F c0115f, int i8) {
        int iM112e = c0115f.m112e();
        if ((iM112e & 7) == 0) {
            this.f2902d.m179i0(iM112e >> 3);
        } else {
            c0115f.m116i(this.f2902d.m175g(), 0, i8 * 8);
            this.f2902d.m179i0(0);
        }
        this.f2904f.mo9803e(this.f2902d, i8);
        AbstractC1315o.m5667u(this.f2911m != -9223372036854775807L);
        this.f2904f.mo9804f(this.f2911m, 1, i8, 0, null);
        this.f2911m += this.f2919u;
    }

    /* JADX INFO: renamed from: m */
    private void m3103m(C0115F c0115f) throws C7849G {
        boolean zM114g;
        int iM115h = c0115f.m115h(1);
        int iM115h2 = iM115h == 1 ? c0115f.m115h(1) : 0;
        this.f2913o = iM115h2;
        if (iM115h2 != 0) {
            throw C7849G.m36770a(null, null);
        }
        if (iM115h == 1) {
            m3097g(c0115f);
        }
        if (!c0115f.m114g()) {
            throw C7849G.m36770a(null, null);
        }
        this.f2914p = c0115f.m115h(6);
        int iM115h3 = c0115f.m115h(4);
        int iM115h4 = c0115f.m115h(3);
        if (iM115h3 != 0 || iM115h4 != 0) {
            throw C7849G.m36770a(null, null);
        }
        if (iM115h == 0) {
            int iM112e = c0115f.m112e();
            int iM3099i = m3099i(c0115f);
            c0115f.m123p(iM112e);
            byte[] bArr = new byte[(iM3099i + 7) / 8];
            c0115f.m116i(bArr, 0, iM3099i);
            C7889x c7889xM37104U = new C7889x.b().m37125p0(this.f2905g).m37112c0(this.f2901c).m37095G0("audio/mp4a-latm").m37110a0(this.f2921w).m37108Y(this.f2920v).m37096H0(this.f2918t).m37126q0(Collections.singletonList(bArr)).m37129t0(this.f2899a).m37093E0(this.f2900b).m37104U();
            if (!c7889xM37104U.equals(this.f2906h)) {
                this.f2906h = c7889xM37104U;
                this.f2919u = 1024000000 / ((long) c7889xM37104U.f34867M);
                this.f2904f.mo9917c(c7889xM37104U);
            }
        } else {
            c0115f.m125r(((int) m3097g(c0115f)) - m3099i(c0115f));
        }
        m3100j(c0115f);
        boolean zM114g2 = c0115f.m114g();
        this.f2916r = zM114g2;
        this.f2917s = 0L;
        if (zM114g2) {
            if (iM115h == 1) {
                this.f2917s = m3097g(c0115f);
            } else {
                do {
                    zM114g = c0115f.m114g();
                    this.f2917s = (this.f2917s << 8) + ((long) c0115f.m115h(8));
                } while (zM114g);
            }
        }
        if (c0115f.m114g()) {
            c0115f.m125r(8);
        }
    }

    /* JADX INFO: renamed from: n */
    private void m3104n(int i8) {
        this.f2902d.m173e0(i8);
        this.f2903e.m121n(this.f2902d.m175g());
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: a */
    public void mo3006a(C0118I c0118i) throws C7849G {
        AbstractC1315o.m5662p(this.f2904f);
        while (c0118i.m167b() > 0) {
            int i8 = this.f2907i;
            if (i8 != 0) {
                if (i8 == 1) {
                    int iM159T = c0118i.m159T();
                    if ((iM159T & 224) == 224) {
                        this.f2910l = iM159T;
                        this.f2907i = 2;
                    } else if (iM159T != 86) {
                        this.f2907i = 0;
                    }
                } else if (i8 == 2) {
                    int iM159T2 = ((this.f2910l & (-225)) << 8) | c0118i.m159T();
                    this.f2909k = iM159T2;
                    if (iM159T2 > this.f2902d.m175g().length) {
                        m3104n(this.f2909k);
                    }
                    this.f2908j = 0;
                    this.f2907i = 3;
                } else {
                    if (i8 != 3) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(c0118i.m167b(), this.f2909k - this.f2908j);
                    c0118i.m189x(this.f2903e.f381a, this.f2908j, iMin);
                    int i9 = this.f2908j + iMin;
                    this.f2908j = i9;
                    if (i9 == this.f2909k) {
                        this.f2903e.m123p(0);
                        m3098h(this.f2903e);
                        this.f2907i = 0;
                    }
                }
            } else if (c0118i.m159T() == 86) {
                this.f2907i = 1;
            }
        }
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: b */
    public void mo3007b() {
        this.f2907i = 0;
        this.f2911m = -9223372036854775807L;
        this.f2912n = false;
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void mo3008c() {
        AbstractC0679m.m3053b(this);
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void mo3009d() {
        AbstractC0679m.m3052a(this);
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: e */
    public void mo3010e(long j8, int i8) {
        this.f2911m = j8;
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: f */
    public void mo3011f(InterfaceC3034u interfaceC3034u, InterfaceC0663M.d dVar) {
        dVar.m2992a();
        this.f2904f = interfaceC3034u.mo9799v(dVar.m2994c(), 1);
        this.f2905g = dVar.m2993b();
    }
}
