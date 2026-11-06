package p226Z0;

import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: Z0.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2987B implements InterfaceC3002Q {

    /* JADX INFO: renamed from: a */
    private final C2988C f12472a;

    /* JADX INFO: renamed from: b */
    private final long f12473b;

    public C2987B(C2988C c2988c, long j8) {
        this.f12472a = c2988c;
        this.f12473b = j8;
    }

    /* JADX INFO: renamed from: i */
    private C3003S m13814i(long j8, long j9) {
        return new C3003S((j8 * 1000000) / ((long) this.f12472a.f12478e), this.f12473b + j9);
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
        AbstractC1315o.m5662p(this.f12472a.f12484k);
        C2988C c2988c = this.f12472a;
        C2988C.a aVar = c2988c.f12484k;
        long[] jArr = aVar.f12486a;
        long[] jArr2 = aVar.f12487b;
        int iM393h = AbstractC0144e0.m393h(jArr, c2988c.m13824i(j8), true, false);
        C3003S c3003sM13814i = m13814i(iM393h == -1 ? 0L : jArr[iM393h], iM393h != -1 ? jArr2[iM393h] : 0L);
        if (c3003sM13814i.f12535a == j8 || iM393h == jArr.length - 1) {
            return new InterfaceC3002Q.a(c3003sM13814i);
        }
        int i8 = iM393h + 1;
        return new InterfaceC3002Q.a(c3003sM13814i, m13814i(jArr[i8], jArr2[i8]));
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: h */
    public long mo3957h() {
        return this.f12472a.m13821f();
    }
}
