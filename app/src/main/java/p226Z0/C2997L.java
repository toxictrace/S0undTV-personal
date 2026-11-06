package p226Z0;

import p010B0.AbstractC0144e0;
import p010B0.C0173v;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: Z0.L */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2997L implements InterfaceC3002Q {

    /* JADX INFO: renamed from: a */
    private final C0173v f12512a;

    /* JADX INFO: renamed from: b */
    private final C0173v f12513b;

    /* JADX INFO: renamed from: c */
    private long f12514c;

    public C2997L(long[] jArr, long[] jArr2, long j8) {
        AbstractC1315o.m5650d(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            this.f12512a = new C0173v(length);
            this.f12513b = new C0173v(length);
        } else {
            int i8 = length + 1;
            C0173v c0173v = new C0173v(i8);
            this.f12512a = c0173v;
            C0173v c0173v2 = new C0173v(i8);
            this.f12513b = c0173v2;
            c0173v.m619a(0L);
            c0173v2.m619a(0L);
        }
        this.f12512a.m620b(jArr);
        this.f12513b.m620b(jArr2);
        this.f12514c = j8;
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: c */
    public boolean mo3954c() {
        return this.f12513b.m622d() > 0;
    }

    /* JADX INFO: renamed from: d */
    public long m13847d(long j8) {
        if (this.f12513b.m622d() == 0) {
            return -9223372036854775807L;
        }
        return this.f12513b.m621c(AbstractC0144e0.m384e(this.f12512a, j8, true, true));
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: e */
    public /* synthetic */ boolean mo3955e() {
        return AbstractC3001P.m13865a(this);
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: f */
    public InterfaceC3002Q.a mo3956f(long j8) {
        if (this.f12513b.m622d() == 0) {
            return new InterfaceC3002Q.a(C3003S.f12534c);
        }
        int iM384e = AbstractC0144e0.m384e(this.f12513b, j8, true, true);
        C3003S c3003s = new C3003S(this.f12513b.m621c(iM384e), this.f12512a.m621c(iM384e));
        if (c3003s.f12535a == j8 || iM384e == this.f12513b.m622d() - 1) {
            return new InterfaceC3002Q.a(c3003s);
        }
        int i8 = iM384e + 1;
        return new InterfaceC3002Q.a(c3003s, new C3003S(this.f12513b.m621c(i8), this.f12512a.m621c(i8)));
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: h */
    public long mo3957h() {
        return this.f12514c;
    }

    /* JADX INFO: renamed from: i */
    public void m13848i(long j8, long j9) {
        if (this.f12513b.m622d() == 0 && j8 > 0) {
            this.f12512a.m619a(0L);
            this.f12513b.m619a(0L);
        }
        this.f12512a.m619a(j9);
        this.f12513b.m619a(j8);
    }

    /* JADX INFO: renamed from: j */
    public boolean m13849j(long j8, long j9) {
        if (this.f12513b.m622d() == 0) {
            return false;
        }
        C0173v c0173v = this.f12513b;
        return j8 - c0173v.m621c(c0173v.m622d() - 1) < j9;
    }

    /* JADX INFO: renamed from: k */
    public void m13850k(long j8) {
        this.f12514c = j8;
    }
}
