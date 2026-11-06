package p428u1;

import java.util.Arrays;
import p010B0.C0118I;
import p086J4.AbstractC1315o;
import p226Z0.AbstractC3035v;
import p226Z0.InterfaceC3033t;

/* JADX INFO: renamed from: u1.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C7422e {

    /* JADX INFO: renamed from: a */
    private final C7423f f32186a = new C7423f();

    /* JADX INFO: renamed from: b */
    private final C0118I f32187b = new C0118I(new byte[65025], 0);

    /* JADX INFO: renamed from: c */
    private int f32188c = -1;

    /* JADX INFO: renamed from: d */
    private int f32189d;

    /* JADX INFO: renamed from: e */
    private boolean f32190e;

    C7422e() {
    }

    /* JADX INFO: renamed from: a */
    private int m34959a(int i8) {
        int i9;
        int i10 = 0;
        this.f32189d = 0;
        do {
            int i11 = this.f32189d;
            int i12 = i8 + i11;
            C7423f c7423f = this.f32186a;
            if (i12 >= c7423f.f32197g) {
                break;
            }
            int[] iArr = c7423f.f32200j;
            this.f32189d = i11 + 1;
            i9 = iArr[i11 + i8];
            i10 += i9;
        } while (i9 == 255);
        return i10;
    }

    /* JADX INFO: renamed from: b */
    public C7423f m34960b() {
        return this.f32186a;
    }

    /* JADX INFO: renamed from: c */
    public C0118I m34961c() {
        return this.f32187b;
    }

    /* JADX INFO: renamed from: d */
    public boolean m34962d(InterfaceC3033t interfaceC3033t) {
        int i8;
        AbstractC1315o.m5667u(interfaceC3033t != null);
        if (this.f32190e) {
            this.f32190e = false;
            this.f32187b.m173e0(0);
        }
        while (!this.f32190e) {
            if (this.f32188c < 0) {
                if (!this.f32186a.m34967c(interfaceC3033t) || !this.f32186a.m34965a(interfaceC3033t, true)) {
                    return false;
                }
                C7423f c7423f = this.f32186a;
                int iM34959a = c7423f.f32198h;
                if ((c7423f.f32192b & 1) == 1 && this.f32187b.m182l() == 0) {
                    iM34959a += m34959a(0);
                    i8 = this.f32189d;
                } else {
                    i8 = 0;
                }
                if (!AbstractC3035v.m14010f(interfaceC3033t, iM34959a)) {
                    return false;
                }
                this.f32188c = i8;
            }
            int iM34959a2 = m34959a(this.f32188c);
            int i9 = this.f32188c + this.f32189d;
            if (iM34959a2 > 0) {
                C0118I c0118i = this.f32187b;
                c0118i.m172e(c0118i.m182l() + iM34959a2);
                if (!AbstractC3035v.m14009e(interfaceC3033t, this.f32187b.m175g(), this.f32187b.m182l(), iM34959a2)) {
                    return false;
                }
                C0118I c0118i2 = this.f32187b;
                c0118i2.m178h0(c0118i2.m182l() + iM34959a2);
                this.f32190e = this.f32186a.f32200j[i9 + (-1)] != 255;
            }
            if (i9 == this.f32186a.f32197g) {
                i9 = -1;
            }
            this.f32188c = i9;
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public void m34963e() {
        this.f32186a.m34966b();
        this.f32187b.m173e0(0);
        this.f32188c = -1;
        this.f32190e = false;
    }

    /* JADX INFO: renamed from: f */
    public void m34964f() {
        if (this.f32187b.m175g().length == 65025) {
            return;
        }
        C0118I c0118i = this.f32187b;
        c0118i.m176g0(Arrays.copyOf(c0118i.m175g(), Math.max(65025, this.f32187b.m182l())), this.f32187b.m182l());
    }
}
