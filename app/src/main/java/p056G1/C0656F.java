package p056G1;

import p010B0.AbstractC0144e0;
import p010B0.C0118I;
import p010B0.C0128T;
import p226Z0.InterfaceC3034u;

/* JADX INFO: renamed from: G1.F */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0656F implements InterfaceC0663M {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0655E f2586a;

    /* JADX INFO: renamed from: b */
    private final C0118I f2587b = new C0118I(32);

    /* JADX INFO: renamed from: c */
    private int f2588c;

    /* JADX INFO: renamed from: d */
    private int f2589d;

    /* JADX INFO: renamed from: e */
    private boolean f2590e;

    /* JADX INFO: renamed from: f */
    private boolean f2591f;

    public C0656F(InterfaceC0655E interfaceC0655E) {
        this.f2586a = interfaceC0655E;
    }

    @Override // p056G1.InterfaceC0663M
    /* JADX INFO: renamed from: a */
    public void mo2947a(C0118I c0118i, int i8) {
        int iM177h;
        boolean z8 = (i8 & 1) != 0;
        if (z8) {
            iM177h = c0118i.m177h() + c0118i.m159T();
        } else {
            iM177h = -1;
        }
        if (this.f2591f) {
            if (!z8) {
                return;
            }
            this.f2591f = false;
            c0118i.m179i0(iM177h);
            this.f2589d = 0;
        }
        while (c0118i.m167b() > 0) {
            int i9 = this.f2589d;
            if (i9 < 3) {
                if (i9 == 0) {
                    int iM159T = c0118i.m159T();
                    c0118i.m179i0(c0118i.m177h() - 1);
                    if (iM159T == 255) {
                        this.f2591f = true;
                        return;
                    }
                }
                int iMin = Math.min(c0118i.m167b(), 3 - this.f2589d);
                c0118i.m189x(this.f2587b.m175g(), this.f2589d, iMin);
                int i10 = this.f2589d + iMin;
                this.f2589d = i10;
                if (i10 == 3) {
                    this.f2587b.m179i0(0);
                    this.f2587b.m178h0(3);
                    this.f2587b.m180j0(1);
                    int iM159T2 = this.f2587b.m159T();
                    int iM159T3 = this.f2587b.m159T();
                    this.f2590e = (iM159T2 & 128) != 0;
                    this.f2588c = (((iM159T2 & 15) << 8) | iM159T3) + 3;
                    int iM169c = this.f2587b.m169c();
                    int i11 = this.f2588c;
                    if (iM169c < i11) {
                        this.f2587b.m172e(Math.min(4098, Math.max(i11, this.f2587b.m169c() * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(c0118i.m167b(), this.f2588c - this.f2589d);
                c0118i.m189x(this.f2587b.m175g(), this.f2589d, iMin2);
                int i12 = this.f2589d + iMin2;
                this.f2589d = i12;
                int i13 = this.f2588c;
                if (i12 != i13) {
                    continue;
                } else {
                    if (!this.f2590e) {
                        this.f2587b.m178h0(i13);
                    } else {
                        if (AbstractC0144e0.m441x(this.f2587b.m175g(), 0, this.f2588c, -1) != 0) {
                            this.f2591f = true;
                            return;
                        }
                        this.f2587b.m178h0(this.f2588c - 4);
                    }
                    this.f2587b.m179i0(0);
                    this.f2586a.mo2945a(this.f2587b);
                    this.f2589d = 0;
                }
            }
        }
    }

    @Override // p056G1.InterfaceC0663M
    /* JADX INFO: renamed from: b */
    public void mo2948b() {
        this.f2591f = true;
    }

    @Override // p056G1.InterfaceC0663M
    /* JADX INFO: renamed from: c */
    public void mo2949c(C0128T c0128t, InterfaceC3034u interfaceC3034u, InterfaceC0663M.d dVar) {
        this.f2586a.mo2946c(c0128t, interfaceC3034u, dVar);
        this.f2591f = true;
    }
}
