package p145Q0;

import android.net.Uri;
import p086J4.AbstractC1315o;
import p463y0.AbstractC7856N;
import p463y0.C7843A;
import p463y0.C7867b;

/* JADX INFO: renamed from: Q0.k0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2079k0 extends AbstractC7856N {

    /* JADX INFO: renamed from: r */
    private static final Object f8901r = new Object();

    /* JADX INFO: renamed from: s */
    private static final C7843A f8902s = new C7843A.c().m36601c("SinglePeriodTimeline").m36604f(Uri.EMPTY).m36599a();

    /* JADX INFO: renamed from: e */
    private final long f8903e;

    /* JADX INFO: renamed from: f */
    private final long f8904f;

    /* JADX INFO: renamed from: g */
    private final long f8905g;

    /* JADX INFO: renamed from: h */
    private final long f8906h;

    /* JADX INFO: renamed from: i */
    private final long f8907i;

    /* JADX INFO: renamed from: j */
    private final long f8908j;

    /* JADX INFO: renamed from: k */
    private final long f8909k;

    /* JADX INFO: renamed from: l */
    private final boolean f8910l;

    /* JADX INFO: renamed from: m */
    private final boolean f8911m;

    /* JADX INFO: renamed from: n */
    private final boolean f8912n;

    /* JADX INFO: renamed from: o */
    private final Object f8913o;

    /* JADX INFO: renamed from: p */
    private final C7843A f8914p;

    /* JADX INFO: renamed from: q */
    private final C7843A.g f8915q;

    public C2079k0(long j8, boolean z8, boolean z9, boolean z10, Object obj, C7843A c7843a) {
        this(j8, j8, 0L, 0L, z8, z9, z10, obj, c7843a);
    }

    @Override // p463y0.AbstractC7856N
    /* JADX INFO: renamed from: b */
    public int mo2856b(Object obj) {
        return f8901r.equals(obj) ? 0 : -1;
    }

    @Override // p463y0.AbstractC7856N
    /* JADX INFO: renamed from: g */
    public AbstractC7856N.b mo2859g(int i8, AbstractC7856N.b bVar, boolean z8) {
        AbstractC1315o.m5660n(i8, 1);
        return bVar.m36867t(null, z8 ? f8901r : null, 0, this.f8906h, -this.f8908j, C7867b.f34697g, false);
    }

    @Override // p463y0.AbstractC7856N
    /* JADX INFO: renamed from: i */
    public int mo9639i() {
        return 1;
    }

    @Override // p463y0.AbstractC7856N
    /* JADX INFO: renamed from: m */
    public Object mo2862m(int i8) {
        AbstractC1315o.m5660n(i8, 1);
        return f8901r;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d A[PHI: r1
      0x002d: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v6 long) binds: [B:3:0x000c, B:5:0x0010, B:7:0x0016, B:12:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p463y0.AbstractC7856N
    /* JADX INFO: renamed from: o */
    public AbstractC7856N.c mo2863o(int i8, AbstractC7856N.c cVar, long j8) {
        long j9;
        AbstractC1315o.m5660n(i8, 1);
        long j10 = this.f8909k;
        boolean z8 = this.f8911m;
        if (!z8 || this.f8912n || j8 == 0) {
            j9 = j10;
        } else {
            long j11 = this.f8907i;
            if (j11 != -9223372036854775807L) {
                j10 += j8;
                if (j10 <= j11) {
                    j9 = j10;
                }
            }
            j9 = -9223372036854775807L;
        }
        return cVar.m36874g(AbstractC7856N.c.f34512q, this.f8914p, this.f8913o, this.f8903e, this.f8904f, this.f8905g, this.f8910l, z8, this.f8915q, j9, this.f8907i, 0, 0, this.f8908j);
    }

    @Override // p463y0.AbstractC7856N
    /* JADX INFO: renamed from: p */
    public int mo9640p() {
        return 1;
    }

    public C2079k0(long j8, long j9, long j10, long j11, boolean z8, boolean z9, boolean z10, Object obj, C7843A c7843a) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j8, j9, j10, j11, z8, z9, false, obj, c7843a, z10 ? c7843a.f34191d : null);
    }

    public C2079k0(long j8, long j9, long j10, long j11, long j12, long j13, long j14, boolean z8, boolean z9, boolean z10, Object obj, C7843A c7843a, C7843A.g gVar) {
        this.f8903e = j8;
        this.f8904f = j9;
        this.f8905g = j10;
        this.f8906h = j11;
        this.f8907i = j12;
        this.f8908j = j13;
        this.f8909k = j14;
        this.f8910l = z8;
        this.f8911m = z9;
        this.f8912n = z10;
        this.f8913o = obj;
        this.f8914p = (C7843A) AbstractC1315o.m5662p(c7843a);
        this.f8915q = gVar;
    }
}
