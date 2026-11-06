package p056G1;

import p010B0.C0118I;
import p086J4.AbstractC1315o;
import p226Z0.AbstractC2998M;
import p226Z0.InterfaceC3010Z;
import p226Z0.InterfaceC3034u;
import p463y0.C7889x;

/* JADX INFO: renamed from: G1.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0687u implements InterfaceC0680n {

    /* JADX INFO: renamed from: a */
    private final C0118I f2922a;

    /* JADX INFO: renamed from: b */
    private final AbstractC2998M.a f2923b;

    /* JADX INFO: renamed from: c */
    private final String f2924c;

    /* JADX INFO: renamed from: d */
    private final int f2925d;

    /* JADX INFO: renamed from: e */
    private final String f2926e;

    /* JADX INFO: renamed from: f */
    private InterfaceC3010Z f2927f;

    /* JADX INFO: renamed from: g */
    private String f2928g;

    /* JADX INFO: renamed from: h */
    private int f2929h;

    /* JADX INFO: renamed from: i */
    private int f2930i;

    /* JADX INFO: renamed from: j */
    private boolean f2931j;

    /* JADX INFO: renamed from: k */
    private boolean f2932k;

    /* JADX INFO: renamed from: l */
    private long f2933l;

    /* JADX INFO: renamed from: m */
    private int f2934m;

    /* JADX INFO: renamed from: n */
    private long f2935n;

    public C0687u(String str) {
        this(null, 0, str);
    }

    /* JADX INFO: renamed from: g */
    private void m3105g(C0118I c0118i) {
        byte[] bArrM175g = c0118i.m175g();
        int iM182l = c0118i.m182l();
        for (int iM177h = c0118i.m177h(); iM177h < iM182l; iM177h++) {
            byte b9 = bArrM175g[iM177h];
            boolean z8 = (b9 & 255) == 255;
            boolean z9 = this.f2932k && (b9 & 224) == 224;
            this.f2932k = z8;
            if (z9) {
                c0118i.m179i0(iM177h + 1);
                this.f2932k = false;
                this.f2922a.m175g()[1] = bArrM175g[iM177h];
                this.f2930i = 2;
                this.f2929h = 1;
                return;
            }
        }
        c0118i.m179i0(iM182l);
    }

    /* JADX INFO: renamed from: h */
    private void m3106h(C0118I c0118i) {
        int iMin = Math.min(c0118i.m167b(), this.f2934m - this.f2930i);
        this.f2927f.mo9803e(c0118i, iMin);
        int i8 = this.f2930i + iMin;
        this.f2930i = i8;
        if (i8 < this.f2934m) {
            return;
        }
        AbstractC1315o.m5667u(this.f2935n != -9223372036854775807L);
        this.f2927f.mo9804f(this.f2935n, 1, this.f2934m, 0, null);
        this.f2935n += this.f2933l;
        this.f2930i = 0;
        this.f2929h = 0;
    }

    /* JADX INFO: renamed from: i */
    private void m3107i(C0118I c0118i) {
        int iMin = Math.min(c0118i.m167b(), 4 - this.f2930i);
        c0118i.m189x(this.f2922a.m175g(), this.f2930i, iMin);
        int i8 = this.f2930i + iMin;
        this.f2930i = i8;
        if (i8 < 4) {
            return;
        }
        this.f2922a.m179i0(0);
        if (!this.f2923b.m13864a(this.f2922a.m142C())) {
            this.f2930i = 0;
            this.f2929h = 1;
            return;
        }
        AbstractC2998M.a aVar = this.f2923b;
        this.f2934m = aVar.f12524c;
        if (!this.f2931j) {
            this.f2933l = (((long) aVar.f12528g) * 1000000) / ((long) aVar.f12525d);
            this.f2927f.mo9917c(new C7889x.b().m37125p0(this.f2928g).m37112c0(this.f2926e).m37095G0(this.f2923b.f12523b).m37130u0(4096).m37108Y(this.f2923b.f12526e).m37096H0(this.f2923b.f12525d).m37129t0(this.f2924c).m37093E0(this.f2925d).m37104U());
            this.f2931j = true;
        }
        this.f2922a.m179i0(0);
        this.f2927f.mo9803e(this.f2922a, 4);
        this.f2929h = 2;
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: a */
    public void mo3006a(C0118I c0118i) {
        AbstractC1315o.m5662p(this.f2927f);
        while (c0118i.m167b() > 0) {
            int i8 = this.f2929h;
            if (i8 == 0) {
                m3105g(c0118i);
            } else if (i8 == 1) {
                m3107i(c0118i);
            } else {
                if (i8 != 2) {
                    throw new IllegalStateException();
                }
                m3106h(c0118i);
            }
        }
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: b */
    public void mo3007b() {
        this.f2929h = 0;
        this.f2930i = 0;
        this.f2932k = false;
        this.f2935n = -9223372036854775807L;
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
        this.f2935n = j8;
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: f */
    public void mo3011f(InterfaceC3034u interfaceC3034u, InterfaceC0663M.d dVar) {
        dVar.m2992a();
        this.f2928g = dVar.m2993b();
        this.f2927f = interfaceC3034u.mo9799v(dVar.m2994c(), 1);
    }

    public C0687u(String str, int i8, String str2) {
        this.f2929h = 0;
        C0118I c0118i = new C0118I(4);
        this.f2922a = c0118i;
        c0118i.m175g()[0] = -1;
        this.f2923b = new AbstractC2998M.a();
        this.f2935n = -9223372036854775807L;
        this.f2924c = str;
        this.f2925d = i8;
        this.f2926e = str2;
    }
}
