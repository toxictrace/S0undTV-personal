package p056G1;

import java.util.Objects;
import p010B0.C0115F;
import p010B0.C0118I;
import p086J4.AbstractC1315o;
import p226Z0.AbstractC3013b;
import p226Z0.InterfaceC3010Z;
import p226Z0.InterfaceC3034u;
import p463y0.C7889x;

/* JADX INFO: renamed from: G1.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0669c implements InterfaceC0680n {

    /* JADX INFO: renamed from: a */
    private final C0115F f2661a;

    /* JADX INFO: renamed from: b */
    private final C0118I f2662b;

    /* JADX INFO: renamed from: c */
    private final String f2663c;

    /* JADX INFO: renamed from: d */
    private final int f2664d;

    /* JADX INFO: renamed from: e */
    private final String f2665e;

    /* JADX INFO: renamed from: f */
    private String f2666f;

    /* JADX INFO: renamed from: g */
    private InterfaceC3010Z f2667g;

    /* JADX INFO: renamed from: h */
    private int f2668h;

    /* JADX INFO: renamed from: i */
    private int f2669i;

    /* JADX INFO: renamed from: j */
    private boolean f2670j;

    /* JADX INFO: renamed from: k */
    private long f2671k;

    /* JADX INFO: renamed from: l */
    private C7889x f2672l;

    /* JADX INFO: renamed from: m */
    private int f2673m;

    /* JADX INFO: renamed from: n */
    private long f2674n;

    public C0669c(String str) {
        this(null, 0, str);
    }

    /* JADX INFO: renamed from: g */
    private boolean m3003g(C0118I c0118i, byte[] bArr, int i8) {
        int iMin = Math.min(c0118i.m167b(), i8 - this.f2669i);
        c0118i.m189x(bArr, this.f2669i, iMin);
        int i9 = this.f2669i + iMin;
        this.f2669i = i9;
        return i9 == i8;
    }

    /* JADX INFO: renamed from: h */
    private void m3004h() {
        this.f2661a.m123p(0);
        AbstractC3013b.b bVarM13887f = AbstractC3013b.m13887f(this.f2661a);
        C7889x c7889x = this.f2672l;
        if (c7889x == null || bVarM13887f.f12576d != c7889x.f34865K || bVarM13887f.f12575c != c7889x.f34867M || !Objects.equals(bVarM13887f.f12573a, c7889x.f34893q)) {
            C7889x.b bVarM37089A0 = new C7889x.b().m37125p0(this.f2666f).m37112c0(this.f2665e).m37095G0(bVarM13887f.f12573a).m37108Y(bVarM13887f.f12576d).m37096H0(bVarM13887f.f12575c).m37129t0(this.f2663c).m37093E0(this.f2664d).m37089A0(bVarM13887f.f12579g);
            if ("audio/ac3".equals(bVarM13887f.f12573a)) {
                bVarM37089A0.m37107X(bVarM13887f.f12579g);
            }
            C7889x c7889xM37104U = bVarM37089A0.m37104U();
            this.f2672l = c7889xM37104U;
            this.f2667g.mo9917c(c7889xM37104U);
        }
        this.f2673m = bVarM13887f.f12577e;
        this.f2671k = (((long) bVarM13887f.f12578f) * 1000000) / ((long) this.f2672l.f34867M);
    }

    /* JADX INFO: renamed from: i */
    private boolean m3005i(C0118I c0118i) {
        while (true) {
            if (c0118i.m167b() <= 0) {
                return false;
            }
            if (this.f2670j) {
                int iM159T = c0118i.m159T();
                if (iM159T == 119) {
                    this.f2670j = false;
                    return true;
                }
                this.f2670j = iM159T == 11;
            } else {
                this.f2670j = c0118i.m159T() == 11;
            }
        }
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: a */
    public void mo3006a(C0118I c0118i) {
        AbstractC1315o.m5662p(this.f2667g);
        while (c0118i.m167b() > 0) {
            int i8 = this.f2668h;
            if (i8 != 0) {
                if (i8 != 1) {
                    if (i8 == 2) {
                        int iMin = Math.min(c0118i.m167b(), this.f2673m - this.f2669i);
                        this.f2667g.mo9803e(c0118i, iMin);
                        int i9 = this.f2669i + iMin;
                        this.f2669i = i9;
                        if (i9 == this.f2673m) {
                            AbstractC1315o.m5667u(this.f2674n != -9223372036854775807L);
                            this.f2667g.mo9804f(this.f2674n, 1, this.f2673m, 0, null);
                            this.f2674n += this.f2671k;
                            this.f2668h = 0;
                        }
                    }
                } else if (m3003g(c0118i, this.f2662b.m175g(), 128)) {
                    m3004h();
                    this.f2662b.m179i0(0);
                    this.f2667g.mo9803e(this.f2662b, 128);
                    this.f2668h = 2;
                }
            } else if (m3005i(c0118i)) {
                this.f2668h = 1;
                this.f2662b.m175g()[0] = 11;
                this.f2662b.m175g()[1] = 119;
                this.f2669i = 2;
            }
        }
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: b */
    public void mo3007b() {
        this.f2668h = 0;
        this.f2669i = 0;
        this.f2670j = false;
        this.f2674n = -9223372036854775807L;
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
        this.f2674n = j8;
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: f */
    public void mo3011f(InterfaceC3034u interfaceC3034u, InterfaceC0663M.d dVar) {
        dVar.m2992a();
        this.f2666f = dVar.m2993b();
        this.f2667g = interfaceC3034u.mo9799v(dVar.m2994c(), 1);
    }

    public C0669c(String str, int i8, String str2) {
        C0115F c0115f = new C0115F(new byte[128]);
        this.f2661a = c0115f;
        this.f2662b = new C0118I(c0115f.f381a);
        this.f2668h = 0;
        this.f2674n = -9223372036854775807L;
        this.f2663c = str;
        this.f2664d = i8;
        this.f2665e = str2;
    }
}
