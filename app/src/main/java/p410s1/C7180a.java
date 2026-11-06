package p410s1;

import p226Z0.AbstractC2998M;
import p226Z0.C3003S;
import p226Z0.C3024k;
import p226Z0.InterfaceC3002Q;

/* JADX INFO: renamed from: s1.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C7180a extends C3024k implements InterfaceC7189j {

    /* JADX INFO: renamed from: i */
    private final long f31261i;

    /* JADX INFO: renamed from: j */
    private final long f31262j;

    public C7180a(long j8, long j9, AbstractC2998M.a aVar, boolean z8) {
        this(j8, j9, aVar.f12527f, aVar.f12524c, z8, -9223372036854775807L);
    }

    @Override // p410s1.InterfaceC7189j
    /* JADX INFO: renamed from: a */
    public long mo33906a() {
        return this.f31262j;
    }

    @Override // p410s1.InterfaceC7189j
    /* JADX INFO: renamed from: b */
    public long mo33907b() {
        return m13962j();
    }

    @Override // p410s1.InterfaceC7189j
    /* JADX INFO: renamed from: d */
    public long mo33908d(long j8) {
        return m13964m(j8);
    }

    @Override // p226Z0.C3024k, p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: f */
    public InterfaceC3002Q.a mo3956f(long j8) {
        long j9 = this.f31261i;
        if (j9 == -9223372036854775807L || j8 < j9 || this.f31262j == -1) {
            return super.mo3956f(j8);
        }
        return new InterfaceC3002Q.a(new C3003S(Math.max(0L, this.f31261i - m13964m(m13962j() + ((long) m13963l()))), Math.max(m13962j(), this.f31262j - ((long) m13963l()))));
    }

    @Override // p410s1.InterfaceC7189j
    /* JADX INFO: renamed from: g */
    public int mo33909g() {
        return m13961i();
    }

    @Override // p226Z0.C3024k, p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: h */
    public long mo3957h() {
        long j8 = this.f31261i;
        return j8 != -9223372036854775807L ? j8 : super.mo3957h();
    }

    /* JADX INFO: renamed from: p */
    public C7180a m33910p(long j8) {
        return new C7180a(j8, m13962j(), mo33909g(), m13963l(), m13965o(), false, this.f31261i);
    }

    public C7180a(long j8, long j9, int i8, int i9, boolean z8, long j10) {
        this(j8, j9, i8, i9, z8, true, j10);
    }

    private C7180a(long j8, long j9, int i8, int i9, boolean z8, boolean z9, long j10) {
        super(j8, j9, i8, i9, z8, z9);
        long j11 = j8;
        this.f31261i = j10;
        this.f31262j = j11 == -1 ? -1L : j11;
    }
}
