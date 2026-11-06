package p226Z0;

/* JADX INFO: renamed from: Z0.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3024k implements InterfaceC3002Q {

    /* JADX INFO: renamed from: a */
    private final long f12649a;

    /* JADX INFO: renamed from: b */
    private final long f12650b;

    /* JADX INFO: renamed from: c */
    private final int f12651c;

    /* JADX INFO: renamed from: d */
    private final long f12652d;

    /* JADX INFO: renamed from: e */
    private final int f12653e;

    /* JADX INFO: renamed from: f */
    private final long f12654f;

    /* JADX INFO: renamed from: g */
    private final boolean f12655g;

    /* JADX INFO: renamed from: h */
    private final boolean f12656h;

    public C3024k(long j8, long j9, int i8, int i9, boolean z8) {
        this(j8, j9, i8, i9, z8, true);
    }

    /* JADX INFO: renamed from: k */
    private long m13959k(long j8) {
        long j9 = (j8 * ((long) this.f12653e)) / 8000000;
        int i8 = this.f12651c;
        long jMin = (j9 / ((long) i8)) * ((long) i8);
        long j10 = this.f12652d;
        if (j10 != -1) {
            jMin = Math.min(jMin, j10 - ((long) i8));
        }
        return this.f12650b + Math.max(jMin, 0L);
    }

    /* JADX INFO: renamed from: n */
    private static long m13960n(long j8, long j9, int i8) {
        return (Math.max(0L, j8 - j9) * 8000000) / ((long) i8);
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: c */
    public boolean mo3954c() {
        return this.f12652d != -1 || this.f12655g;
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: e */
    public boolean mo3955e() {
        return this.f12656h;
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: f */
    public InterfaceC3002Q.a mo3956f(long j8) {
        if (this.f12652d == -1 && !this.f12655g) {
            return new InterfaceC3002Q.a(new C3003S(0L, this.f12650b));
        }
        long jM13959k = m13959k(j8);
        long jM13964m = m13964m(jM13959k);
        C3003S c3003s = new C3003S(jM13964m, jM13959k);
        if (this.f12652d != -1 && jM13964m < j8) {
            int i8 = this.f12651c;
            if (((long) i8) + jM13959k < this.f12649a) {
                long j9 = jM13959k + ((long) i8);
                return new InterfaceC3002Q.a(c3003s, new C3003S(m13964m(j9), j9));
            }
        }
        return new InterfaceC3002Q.a(c3003s);
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: h */
    public long mo3957h() {
        return this.f12654f;
    }

    /* JADX INFO: renamed from: i */
    protected final int m13961i() {
        return this.f12653e;
    }

    /* JADX INFO: renamed from: j */
    protected final long m13962j() {
        return this.f12650b;
    }

    /* JADX INFO: renamed from: l */
    protected final int m13963l() {
        return this.f12651c;
    }

    /* JADX INFO: renamed from: m */
    public long m13964m(long j8) {
        return m13960n(j8, this.f12650b, this.f12653e);
    }

    /* JADX INFO: renamed from: o */
    protected final boolean m13965o() {
        return this.f12655g;
    }

    protected C3024k(long j8, long j9, int i8, int i9, boolean z8, boolean z9) {
        this.f12649a = j8;
        this.f12650b = j9;
        this.f12651c = i9 == -1 ? 1 : i9;
        this.f12653e = i8;
        this.f12655g = z8;
        this.f12656h = z9;
        if (j8 == -1) {
            this.f12652d = -1L;
            this.f12654f = -9223372036854775807L;
        } else {
            this.f12652d = j8 - j9;
            this.f12654f = m13960n(j8, j9, i8);
        }
    }
}
