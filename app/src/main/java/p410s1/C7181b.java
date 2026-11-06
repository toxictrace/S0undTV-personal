package p410s1;

import p226Z0.AbstractC3001P;
import p226Z0.C2997L;
import p226Z0.InterfaceC3002Q;

/* JADX INFO: renamed from: s1.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C7181b implements InterfaceC7189j {

    /* JADX INFO: renamed from: a */
    private final long f31263a;

    /* JADX INFO: renamed from: b */
    private final long f31264b;

    /* JADX INFO: renamed from: c */
    private final int f31265c;

    /* JADX INFO: renamed from: d */
    private final C2997L f31266d;

    public C7181b(long j8, long j9, long j10) {
        this.f31266d = new C2997L(new long[]{j9}, new long[]{0}, j8);
        this.f31263a = j9;
        this.f31264b = j10;
        this.f31265c = AbstractC7188i.m33940a(j10 - j9, j8);
    }

    @Override // p410s1.InterfaceC7189j
    /* JADX INFO: renamed from: a */
    public long mo33906a() {
        return this.f31264b;
    }

    @Override // p410s1.InterfaceC7189j
    /* JADX INFO: renamed from: b */
    public long mo33907b() {
        return this.f31263a;
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: c */
    public boolean mo3954c() {
        return this.f31266d.mo3954c();
    }

    @Override // p410s1.InterfaceC7189j
    /* JADX INFO: renamed from: d */
    public long mo33908d(long j8) {
        return this.f31266d.m13847d(j8);
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: e */
    public /* synthetic */ boolean mo3955e() {
        return AbstractC3001P.m13865a(this);
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: f */
    public InterfaceC3002Q.a mo3956f(long j8) {
        return this.f31266d.mo3956f(j8);
    }

    @Override // p410s1.InterfaceC7189j
    /* JADX INFO: renamed from: g */
    public int mo33909g() {
        return this.f31265c;
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: h */
    public long mo3957h() {
        return this.f31266d.mo3957h();
    }

    /* JADX INFO: renamed from: i */
    public boolean m33911i(long j8) {
        return this.f31266d.m13849j(j8, 100000L);
    }

    /* JADX INFO: renamed from: j */
    public void m33912j(long j8, long j9) {
        if (m33911i(j8)) {
            return;
        }
        this.f31266d.m13848i(j8, j9);
    }

    /* JADX INFO: renamed from: k */
    void m33913k(long j8) {
        this.f31266d.m13850k(j8);
    }
}
