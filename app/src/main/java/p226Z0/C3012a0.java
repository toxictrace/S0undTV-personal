package p226Z0;

import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: Z0.a0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3012a0 {

    /* JADX INFO: renamed from: a */
    private final byte[] f12560a = new byte[10];

    /* JADX INFO: renamed from: b */
    private boolean f12561b;

    /* JADX INFO: renamed from: c */
    private int f12562c;

    /* JADX INFO: renamed from: d */
    private long f12563d;

    /* JADX INFO: renamed from: e */
    private int f12564e;

    /* JADX INFO: renamed from: f */
    private int f12565f;

    /* JADX INFO: renamed from: g */
    private int f12566g;

    /* JADX INFO: renamed from: a */
    public void m13878a(InterfaceC3010Z interfaceC3010Z, InterfaceC3010Z.a aVar) {
        if (this.f12562c > 0) {
            interfaceC3010Z.mo9804f(this.f12563d, this.f12564e, this.f12565f, this.f12566g, aVar);
            this.f12562c = 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m13879b() {
        this.f12561b = false;
        this.f12562c = 0;
    }

    /* JADX INFO: renamed from: c */
    public void m13880c(InterfaceC3010Z interfaceC3010Z, long j8, int i8, int i9, int i10, InterfaceC3010Z.a aVar) {
        AbstractC1315o.m5668v(this.f12566g <= i9 + i10, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.f12561b) {
            int i11 = this.f12562c;
            int i12 = i11 + 1;
            this.f12562c = i12;
            if (i11 == 0) {
                this.f12563d = j8;
                this.f12564e = i8;
                this.f12565f = 0;
            }
            this.f12565f += i9;
            this.f12566g = i10;
            if (i12 >= 16) {
                m13878a(interfaceC3010Z, aVar);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m13881d(InterfaceC3033t interfaceC3033t) {
        if (this.f12561b) {
            return;
        }
        interfaceC3033t.mo13836p(this.f12560a, 0, 10);
        interfaceC3033t.mo13833j();
        if (AbstractC3013b.m13891j(this.f12560a) == 0) {
            return;
        }
        this.f12561b = true;
    }
}
