package p065H1;

import p010B0.AbstractC0144e0;
import p226Z0.AbstractC3001P;
import p226Z0.C3003S;
import p226Z0.InterfaceC3002Q;

/* JADX INFO: renamed from: H1.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0887e implements InterfaceC3002Q {

    /* JADX INFO: renamed from: a */
    private final C0885c f3527a;

    /* JADX INFO: renamed from: b */
    private final int f3528b;

    /* JADX INFO: renamed from: c */
    private final long f3529c;

    /* JADX INFO: renamed from: d */
    private final long f3530d;

    /* JADX INFO: renamed from: e */
    private final long f3531e;

    public C0887e(C0885c c0885c, int i8, long j8, long j9) {
        this.f3527a = c0885c;
        this.f3528b = i8;
        this.f3529c = j8;
        long j10 = (j9 - j8) / ((long) c0885c.f3519e);
        this.f3530d = j10;
        this.f3531e = m3953i(j10);
    }

    /* JADX INFO: renamed from: i */
    private long m3953i(long j8) {
        return AbstractC0144e0.m407l1(j8 * ((long) this.f3528b), 1000000L, this.f3527a.f3517c);
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: c */
    public boolean mo3954c() {
        return true;
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: e */
    public /* synthetic */ boolean mo3955e() {
        return AbstractC3001P.m13865a(this);
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: f */
    public InterfaceC3002Q.a mo3956f(long j8) {
        long jM420q = AbstractC0144e0.m420q((((long) this.f3527a.f3517c) * j8) / (((long) this.f3528b) * 1000000), 0L, this.f3530d - 1);
        long j9 = this.f3529c + (((long) this.f3527a.f3519e) * jM420q);
        long jM3953i = m3953i(jM420q);
        C3003S c3003s = new C3003S(jM3953i, j9);
        if (jM3953i >= j8 || jM420q == this.f3530d - 1) {
            return new InterfaceC3002Q.a(c3003s);
        }
        long j10 = jM420q + 1;
        return new InterfaceC3002Q.a(c3003s, new C3003S(m3953i(j10), this.f3529c + (((long) this.f3527a.f3519e) * j10)));
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: h */
    public long mo3957h() {
        return this.f3531e;
    }
}
