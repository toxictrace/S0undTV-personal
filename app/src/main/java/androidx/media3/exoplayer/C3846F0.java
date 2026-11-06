package androidx.media3.exoplayer;

import android.os.SystemClock;
import java.util.List;
import p010B0.AbstractC0144e0;
import p095K4.AbstractC1451w;
import p145Q0.C2093r0;
import p145Q0.InterfaceC2039G;
import p172T0.C2409z;
import p463y0.AbstractC7856N;
import p463y0.C7851I;

/* JADX INFO: renamed from: androidx.media3.exoplayer.F0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3846F0 {

    /* JADX INFO: renamed from: u */
    private static final InterfaceC2039G.b f17449u = new InterfaceC2039G.b(new Object());

    /* JADX INFO: renamed from: a */
    public final AbstractC7856N f17450a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2039G.b f17451b;

    /* JADX INFO: renamed from: c */
    public final long f17452c;

    /* JADX INFO: renamed from: d */
    public final long f17453d;

    /* JADX INFO: renamed from: e */
    public final int f17454e;

    /* JADX INFO: renamed from: f */
    public final C3917m f17455f;

    /* JADX INFO: renamed from: g */
    public final boolean f17456g;

    /* JADX INFO: renamed from: h */
    public final C2093r0 f17457h;

    /* JADX INFO: renamed from: i */
    public final C2409z f17458i;

    /* JADX INFO: renamed from: j */
    public final List f17459j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC2039G.b f17460k;

    /* JADX INFO: renamed from: l */
    public final boolean f17461l;

    /* JADX INFO: renamed from: m */
    public final int f17462m;

    /* JADX INFO: renamed from: n */
    public final int f17463n;

    /* JADX INFO: renamed from: o */
    public final C7851I f17464o;

    /* JADX INFO: renamed from: p */
    public final boolean f17465p;

    /* JADX INFO: renamed from: q */
    public volatile long f17466q;

    /* JADX INFO: renamed from: r */
    public volatile long f17467r;

    /* JADX INFO: renamed from: s */
    public volatile long f17468s;

    /* JADX INFO: renamed from: t */
    public volatile long f17469t;

    public C3846F0(AbstractC7856N abstractC7856N, InterfaceC2039G.b bVar, long j8, long j9, int i8, C3917m c3917m, boolean z8, C2093r0 c2093r0, C2409z c2409z, List list, InterfaceC2039G.b bVar2, boolean z9, int i9, int i10, C7851I c7851i, long j10, long j11, long j12, long j13, boolean z10) {
        this.f17450a = abstractC7856N;
        this.f17451b = bVar;
        this.f17452c = j8;
        this.f17453d = j9;
        this.f17454e = i8;
        this.f17455f = c3917m;
        this.f17456g = z8;
        this.f17457h = c2093r0;
        this.f17458i = c2409z;
        this.f17459j = list;
        this.f17460k = bVar2;
        this.f17461l = z9;
        this.f17462m = i9;
        this.f17463n = i10;
        this.f17464o = c7851i;
        this.f17466q = j10;
        this.f17467r = j11;
        this.f17468s = j12;
        this.f17469t = j13;
        this.f17465p = z10;
    }

    /* JADX INFO: renamed from: k */
    public static C3846F0 m19142k(C2409z c2409z) {
        AbstractC7856N abstractC7856N = AbstractC7856N.f34488a;
        InterfaceC2039G.b bVar = f17449u;
        return new C3846F0(abstractC7856N, bVar, -9223372036854775807L, 0L, 1, null, false, C2093r0.f8998d, c2409z, AbstractC1451w.m6715B(), bVar, false, 1, 0, C7851I.f34452d, 0L, 0L, 0L, 0L, false);
    }

    /* JADX INFO: renamed from: l */
    public static InterfaceC2039G.b m19143l() {
        return f17449u;
    }

    /* JADX INFO: renamed from: a */
    public C3846F0 m19144a() {
        return new C3846F0(this.f17450a, this.f17451b, this.f17452c, this.f17453d, this.f17454e, this.f17455f, this.f17456g, this.f17457h, this.f17458i, this.f17459j, this.f17460k, this.f17461l, this.f17462m, this.f17463n, this.f17464o, this.f17466q, this.f17467r, m19154m(), SystemClock.elapsedRealtime(), this.f17465p);
    }

    /* JADX INFO: renamed from: b */
    public C3846F0 m19145b(boolean z8) {
        return new C3846F0(this.f17450a, this.f17451b, this.f17452c, this.f17453d, this.f17454e, this.f17455f, z8, this.f17457h, this.f17458i, this.f17459j, this.f17460k, this.f17461l, this.f17462m, this.f17463n, this.f17464o, this.f17466q, this.f17467r, this.f17468s, this.f17469t, this.f17465p);
    }

    /* JADX INFO: renamed from: c */
    public C3846F0 m19146c(InterfaceC2039G.b bVar) {
        return new C3846F0(this.f17450a, this.f17451b, this.f17452c, this.f17453d, this.f17454e, this.f17455f, this.f17456g, this.f17457h, this.f17458i, this.f17459j, bVar, this.f17461l, this.f17462m, this.f17463n, this.f17464o, this.f17466q, this.f17467r, this.f17468s, this.f17469t, this.f17465p);
    }

    /* JADX INFO: renamed from: d */
    public C3846F0 m19147d(InterfaceC2039G.b bVar, long j8, long j9, long j10, long j11, C2093r0 c2093r0, C2409z c2409z, List list) {
        return new C3846F0(this.f17450a, bVar, j9, j10, this.f17454e, this.f17455f, this.f17456g, c2093r0, c2409z, list, this.f17460k, this.f17461l, this.f17462m, this.f17463n, this.f17464o, this.f17466q, j11, j8, SystemClock.elapsedRealtime(), this.f17465p);
    }

    /* JADX INFO: renamed from: e */
    public C3846F0 m19148e(boolean z8, int i8, int i9) {
        return new C3846F0(this.f17450a, this.f17451b, this.f17452c, this.f17453d, this.f17454e, this.f17455f, this.f17456g, this.f17457h, this.f17458i, this.f17459j, this.f17460k, z8, i8, i9, this.f17464o, this.f17466q, this.f17467r, this.f17468s, this.f17469t, this.f17465p);
    }

    /* JADX INFO: renamed from: f */
    public C3846F0 m19149f(C3917m c3917m) {
        return new C3846F0(this.f17450a, this.f17451b, this.f17452c, this.f17453d, this.f17454e, c3917m, this.f17456g, this.f17457h, this.f17458i, this.f17459j, this.f17460k, this.f17461l, this.f17462m, this.f17463n, this.f17464o, this.f17466q, this.f17467r, this.f17468s, this.f17469t, this.f17465p);
    }

    /* JADX INFO: renamed from: g */
    public C3846F0 m19150g(C7851I c7851i) {
        return new C3846F0(this.f17450a, this.f17451b, this.f17452c, this.f17453d, this.f17454e, this.f17455f, this.f17456g, this.f17457h, this.f17458i, this.f17459j, this.f17460k, this.f17461l, this.f17462m, this.f17463n, c7851i, this.f17466q, this.f17467r, this.f17468s, this.f17469t, this.f17465p);
    }

    /* JADX INFO: renamed from: h */
    public C3846F0 m19151h(int i8) {
        return new C3846F0(this.f17450a, this.f17451b, this.f17452c, this.f17453d, i8, this.f17455f, this.f17456g, this.f17457h, this.f17458i, this.f17459j, this.f17460k, this.f17461l, this.f17462m, this.f17463n, this.f17464o, this.f17466q, this.f17467r, this.f17468s, this.f17469t, this.f17465p);
    }

    /* JADX INFO: renamed from: i */
    public C3846F0 m19152i(boolean z8) {
        return new C3846F0(this.f17450a, this.f17451b, this.f17452c, this.f17453d, this.f17454e, this.f17455f, this.f17456g, this.f17457h, this.f17458i, this.f17459j, this.f17460k, this.f17461l, this.f17462m, this.f17463n, this.f17464o, this.f17466q, this.f17467r, this.f17468s, this.f17469t, z8);
    }

    /* JADX INFO: renamed from: j */
    public C3846F0 m19153j(AbstractC7856N abstractC7856N) {
        return new C3846F0(abstractC7856N, this.f17451b, this.f17452c, this.f17453d, this.f17454e, this.f17455f, this.f17456g, this.f17457h, this.f17458i, this.f17459j, this.f17460k, this.f17461l, this.f17462m, this.f17463n, this.f17464o, this.f17466q, this.f17467r, this.f17468s, this.f17469t, this.f17465p);
    }

    /* JADX INFO: renamed from: m */
    public long m19154m() {
        long j8;
        long j9;
        if (!m19155n()) {
            return this.f17468s;
        }
        do {
            j8 = this.f17469t;
            j9 = this.f17468s;
        } while (j8 != this.f17469t);
        return AbstractC0144e0.m365W0(AbstractC0144e0.m323B1(j9) + ((long) ((SystemClock.elapsedRealtime() - j8) * this.f17464o.f34455a)));
    }

    /* JADX INFO: renamed from: n */
    public boolean m19155n() {
        return this.f17454e == 3 && this.f17461l && this.f17463n == 0;
    }

    /* JADX INFO: renamed from: o */
    public void m19156o(long j8) {
        this.f17468s = j8;
        this.f17469t = SystemClock.elapsedRealtime();
    }
}
