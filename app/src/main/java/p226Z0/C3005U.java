package p226Z0;

/* JADX INFO: renamed from: Z0.U */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3005U implements InterfaceC3002Q {

    /* JADX INFO: renamed from: a */
    private final long f12544a;

    /* JADX INFO: renamed from: b */
    private final long f12545b;

    public C3005U(long j8) {
        this(j8, 0L);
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
        return new InterfaceC3002Q.a(new C3003S(j8, this.f12545b));
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: h */
    public long mo3957h() {
        return this.f12544a;
    }

    public C3005U(long j8, long j9) {
        this.f12544a = j8;
        this.f12545b = j9;
    }
}
