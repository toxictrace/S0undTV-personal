package p289f1;

import p010B0.C0118I;
import p019C0.AbstractC0235h;
import p226Z0.C3018e;
import p226Z0.InterfaceC3010Z;
import p463y0.C7849G;
import p463y0.C7889x;

/* JADX INFO: renamed from: f1.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6060f extends AbstractC6059e {

    /* JADX INFO: renamed from: b */
    private final C0118I f27189b;

    /* JADX INFO: renamed from: c */
    private final C0118I f27190c;

    /* JADX INFO: renamed from: d */
    private int f27191d;

    /* JADX INFO: renamed from: e */
    private boolean f27192e;

    /* JADX INFO: renamed from: f */
    private boolean f27193f;

    /* JADX INFO: renamed from: g */
    private int f27194g;

    public C6060f(InterfaceC3010Z interfaceC3010Z) {
        super(interfaceC3010Z);
        this.f27189b = new C0118I(AbstractC0235h.f760a);
        this.f27190c = new C0118I(4);
    }

    @Override // p289f1.AbstractC6059e
    /* JADX INFO: renamed from: b */
    protected boolean mo30542b(C0118I c0118i) throws AbstractC6059e.a {
        int iM159T = c0118i.m159T();
        int i8 = (iM159T >> 4) & 15;
        int i9 = iM159T & 15;
        if (i9 == 7) {
            this.f27194g = i8;
            return i8 != 5;
        }
        throw new AbstractC6059e.a("Video format not supported: " + i9);
    }

    @Override // p289f1.AbstractC6059e
    /* JADX INFO: renamed from: c */
    protected boolean mo30543c(C0118I c0118i, long j8) throws C7849G {
        int iM159T = c0118i.m159T();
        long jM143D = j8 + (((long) c0118i.m143D()) * 1000);
        if (iM159T == 0 && !this.f27192e) {
            C0118I c0118i2 = new C0118I(new byte[c0118i.m167b()]);
            c0118i.m189x(c0118i2.m175g(), 0, c0118i.m167b());
            C3018e c3018eM13912b = C3018e.m13912b(c0118i2);
            this.f27191d = c3018eM13912b.f12608b;
            this.f27188a.mo9917c(new C7889x.b().m37112c0("video/x-flv").m37095G0("video/avc").m37110a0(c3018eM13912b.f12618l).m37103O0(c3018eM13912b.f12609c).m37123n0(c3018eM13912b.f12610d).m37090B0(c3018eM13912b.f12617k).m37126q0(c3018eM13912b.f12607a).m37104U());
            this.f27192e = true;
            return false;
        }
        if (iM159T != 1 || !this.f27192e) {
            return false;
        }
        int i8 = this.f27194g == 1 ? 1 : 0;
        if (!this.f27193f && i8 == 0) {
            return false;
        }
        byte[] bArrM175g = this.f27190c.m175g();
        bArrM175g[0] = 0;
        bArrM175g[1] = 0;
        bArrM175g[2] = 0;
        int i9 = 4 - this.f27191d;
        int i10 = 0;
        while (c0118i.m167b() > 0) {
            c0118i.m189x(this.f27190c.m175g(), i9, this.f27191d);
            this.f27190c.m179i0(0);
            int iM163X = this.f27190c.m163X();
            this.f27189b.m179i0(0);
            this.f27188a.mo9803e(this.f27189b, 4);
            this.f27188a.mo9803e(c0118i, iM163X);
            i10 = i10 + 4 + iM163X;
        }
        this.f27188a.mo9804f(jM143D, i8, i10, 0, null);
        this.f27193f = true;
        return true;
    }
}
