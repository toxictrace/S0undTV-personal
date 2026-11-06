package p428u1;

import p010B0.C0118I;
import p086J4.AbstractC1315o;
import p226Z0.AbstractC3035v;
import p226Z0.InterfaceC3033t;
import p463y0.C7849G;

/* JADX INFO: renamed from: u1.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C7423f {

    /* JADX INFO: renamed from: a */
    public int f32191a;

    /* JADX INFO: renamed from: b */
    public int f32192b;

    /* JADX INFO: renamed from: c */
    public long f32193c;

    /* JADX INFO: renamed from: d */
    public long f32194d;

    /* JADX INFO: renamed from: e */
    public long f32195e;

    /* JADX INFO: renamed from: f */
    public long f32196f;

    /* JADX INFO: renamed from: g */
    public int f32197g;

    /* JADX INFO: renamed from: h */
    public int f32198h;

    /* JADX INFO: renamed from: i */
    public int f32199i;

    /* JADX INFO: renamed from: j */
    public final int[] f32200j = new int[255];

    /* JADX INFO: renamed from: k */
    private final C0118I f32201k = new C0118I(255);

    C7423f() {
    }

    /* JADX INFO: renamed from: a */
    public boolean m34965a(InterfaceC3033t interfaceC3033t, boolean z8) throws C7849G {
        m34966b();
        this.f32201k.m173e0(27);
        if (!AbstractC3035v.m14007c(interfaceC3033t, this.f32201k.m175g(), 0, 27, z8) || this.f32201k.m161V() != 1332176723) {
            return false;
        }
        int iM159T = this.f32201k.m159T();
        this.f32191a = iM159T;
        if (iM159T != 0) {
            if (z8) {
                return false;
            }
            throw C7849G.m36774e("unsupported bit stream revision");
        }
        this.f32192b = this.f32201k.m159T();
        this.f32193c = this.f32201k.m147H();
        this.f32194d = this.f32201k.m149J();
        this.f32195e = this.f32201k.m149J();
        this.f32196f = this.f32201k.m149J();
        int iM159T2 = this.f32201k.m159T();
        this.f32197g = iM159T2;
        this.f32198h = iM159T2 + 27;
        this.f32201k.m173e0(iM159T2);
        if (!AbstractC3035v.m14007c(interfaceC3033t, this.f32201k.m175g(), 0, this.f32197g, z8)) {
            return false;
        }
        for (int i8 = 0; i8 < this.f32197g; i8++) {
            this.f32200j[i8] = this.f32201k.m159T();
            this.f32199i += this.f32200j[i8];
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m34966b() {
        this.f32191a = 0;
        this.f32192b = 0;
        this.f32193c = 0L;
        this.f32194d = 0L;
        this.f32195e = 0L;
        this.f32196f = 0L;
        this.f32197g = 0;
        this.f32198h = 0;
        this.f32199i = 0;
    }

    /* JADX INFO: renamed from: c */
    public boolean m34967c(InterfaceC3033t interfaceC3033t) {
        return m34968d(interfaceC3033t, -1L);
    }

    /* JADX INFO: renamed from: d */
    public boolean m34968d(InterfaceC3033t interfaceC3033t, long j8) {
        AbstractC1315o.m5650d(interfaceC3033t.getPosition() == interfaceC3033t.mo13830f());
        this.f32201k.m173e0(4);
        while (true) {
            if ((j8 != -1 && interfaceC3033t.getPosition() + 4 >= j8) || !AbstractC3035v.m14007c(interfaceC3033t, this.f32201k.m175g(), 0, 4, true)) {
                break;
            }
            this.f32201k.m179i0(0);
            if (this.f32201k.m161V() == 1332176723) {
                interfaceC3033t.mo13833j();
                return true;
            }
            interfaceC3033t.mo13834k(1);
        }
        do {
            if (j8 != -1 && interfaceC3033t.getPosition() >= j8) {
                break;
            }
        } while (interfaceC3033t.mo13825a(1) != -1);
        return false;
    }
}
