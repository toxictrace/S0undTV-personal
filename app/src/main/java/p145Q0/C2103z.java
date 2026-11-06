package p145Q0;

import androidx.media3.exoplayer.C3916l0;
import java.io.IOException;
import p010B0.AbstractC0144e0;
import p055G0.C0623X;
import p086J4.AbstractC1315o;
import p172T0.InterfaceC2402s;
import p181U0.InterfaceC2507b;

/* JADX INFO: renamed from: Q0.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2103z implements InterfaceC2036D, InterfaceC2036D.a {

    /* JADX INFO: renamed from: n */
    public final InterfaceC2039G.b f9043n;

    /* JADX INFO: renamed from: o */
    private final long f9044o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC2507b f9045p;

    /* JADX INFO: renamed from: q */
    private InterfaceC2039G f9046q;

    /* JADX INFO: renamed from: r */
    private InterfaceC2036D f9047r;

    /* JADX INFO: renamed from: s */
    private InterfaceC2036D.a f9048s;

    /* JADX INFO: renamed from: t */
    private a f9049t;

    /* JADX INFO: renamed from: u */
    private boolean f9050u;

    /* JADX INFO: renamed from: v */
    private long f9051v = -9223372036854775807L;

    /* JADX INFO: renamed from: w */
    private boolean f9052w;

    /* JADX INFO: renamed from: Q0.z$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void m10060a(InterfaceC2039G.b bVar);

        /* JADX INFO: renamed from: b */
        void m10061b(InterfaceC2039G.b bVar, IOException iOException);
    }

    public C2103z(InterfaceC2039G.b bVar, InterfaceC2507b interfaceC2507b, long j8) {
        this.f9043n = bVar;
        this.f9045p = interfaceC2507b;
        this.f9044o = j8;
    }

    /* JADX INFO: renamed from: v */
    private long m10052v(long j8) {
        long j9 = this.f9051v;
        return j9 != -9223372036854775807L ? j9 : j8;
    }

    /* JADX INFO: renamed from: A */
    public void m10053A(InterfaceC2039G interfaceC2039G) {
        AbstractC1315o.m5667u(this.f9046q == null);
        this.f9046q = interfaceC2039G;
    }

    @Override // p145Q0.InterfaceC2036D, p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: a */
    public boolean mo9643a(C3916l0 c3916l0) {
        InterfaceC2036D interfaceC2036D = this.f9047r;
        return interfaceC2036D != null && interfaceC2036D.mo9643a(c3916l0);
    }

    @Override // p145Q0.InterfaceC2036D, p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: b */
    public long mo9644b() {
        return ((InterfaceC2036D) AbstractC0144e0.m396i(this.f9047r)).mo9644b();
    }

    @Override // p145Q0.InterfaceC2036D, p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: c */
    public boolean mo9645c() {
        InterfaceC2036D interfaceC2036D = this.f9047r;
        return interfaceC2036D != null && interfaceC2036D.mo9645c();
    }

    @Override // p145Q0.InterfaceC2036D, p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: d */
    public long mo9646d() {
        return ((InterfaceC2036D) AbstractC0144e0.m396i(this.f9047r)).mo9646d();
    }

    @Override // p145Q0.InterfaceC2036D, p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: e */
    public void mo9647e(long j8) {
        ((InterfaceC2036D) AbstractC0144e0.m396i(this.f9047r)).mo9647e(j8);
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: h */
    public long mo9648h(long j8) {
        InterfaceC2036D interfaceC2036D = this.f9047r;
        if (interfaceC2036D != null) {
            return interfaceC2036D.mo9648h(j8);
        }
        return Long.MIN_VALUE;
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: i */
    public long mo9649i(long j8, C0623X c0623x) {
        return ((InterfaceC2036D) AbstractC0144e0.m396i(this.f9047r)).mo9649i(j8, c0623x);
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: j */
    public void mo9650j() {
        this.f9052w = true;
        InterfaceC2036D interfaceC2036D = this.f9047r;
        if (interfaceC2036D != null) {
            interfaceC2036D.mo9650j();
        }
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: k */
    public long mo9651k(InterfaceC2402s[] interfaceC2402sArr, boolean[] zArr, InterfaceC2071g0[] interfaceC2071g0Arr, boolean[] zArr2, long j8) {
        long j9 = this.f9051v;
        long j10 = (j9 == -9223372036854775807L || j8 != this.f9044o) ? j8 : j9;
        this.f9051v = -9223372036854775807L;
        return ((InterfaceC2036D) AbstractC0144e0.m396i(this.f9047r)).mo9651k(interfaceC2402sArr, zArr, interfaceC2071g0Arr, zArr2, j10);
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: l */
    public void mo9652l() throws IOException {
        try {
            InterfaceC2036D interfaceC2036D = this.f9047r;
            if (interfaceC2036D != null) {
                interfaceC2036D.mo9652l();
                return;
            }
            InterfaceC2039G interfaceC2039G = this.f9046q;
            if (interfaceC2039G != null) {
                interfaceC2039G.mo9673k();
            }
        } catch (IOException e9) {
            a aVar = this.f9049t;
            if (aVar == null) {
                throw e9;
            }
            if (this.f9050u) {
                return;
            }
            this.f9050u = true;
            aVar.m10061b(this.f9043n, e9);
        }
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: m */
    public long mo9653m(long j8) {
        return ((InterfaceC2036D) AbstractC0144e0.m396i(this.f9047r)).mo9653m(j8);
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: o */
    public void mo9654o(InterfaceC2036D.a aVar, long j8) {
        this.f9048s = aVar;
        InterfaceC2036D interfaceC2036D = this.f9047r;
        if (interfaceC2036D != null) {
            interfaceC2036D.mo9654o(this, m10052v(this.f9044o));
        }
    }

    @Override // p145Q0.InterfaceC2036D.a
    /* JADX INFO: renamed from: p */
    public void mo9658p(InterfaceC2036D interfaceC2036D) {
        ((InterfaceC2036D.a) AbstractC0144e0.m396i(this.f9048s)).mo9658p(this);
        a aVar = this.f9049t;
        if (aVar != null) {
            aVar.m10060a(this.f9043n);
        }
    }

    /* JADX INFO: renamed from: q */
    public void m10054q(InterfaceC2039G.b bVar) {
        long jM10052v = m10052v(this.f9044o);
        InterfaceC2036D interfaceC2036DMo9633n = ((InterfaceC2039G) AbstractC1315o.m5662p(this.f9046q)).mo9633n(bVar, this.f9045p, jM10052v);
        this.f9047r = interfaceC2036DMo9633n;
        if (this.f9052w) {
            interfaceC2036DMo9633n.mo9650j();
        }
        if (this.f9048s != null) {
            this.f9047r.mo9654o(this, jM10052v);
        }
    }

    /* JADX INFO: renamed from: r */
    public long m10055r() {
        return this.f9051v;
    }

    /* JADX INFO: renamed from: s */
    public long m10056s() {
        return this.f9044o;
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: t */
    public long mo9655t() {
        return ((InterfaceC2036D) AbstractC0144e0.m396i(this.f9047r)).mo9655t();
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: u */
    public C2093r0 mo9656u() {
        return ((InterfaceC2036D) AbstractC0144e0.m396i(this.f9047r)).mo9656u();
    }

    @Override // p145Q0.InterfaceC2073h0.a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo9717f(InterfaceC2036D interfaceC2036D) {
        ((InterfaceC2036D.a) AbstractC0144e0.m396i(this.f9048s)).mo9717f(this);
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: x */
    public void mo9657x(long j8, boolean z8) {
        ((InterfaceC2036D) AbstractC0144e0.m396i(this.f9047r)).mo9657x(j8, z8);
    }

    /* JADX INFO: renamed from: y */
    public void m10058y(long j8) {
        this.f9051v = j8;
    }

    /* JADX INFO: renamed from: z */
    public void m10059z() {
        if (this.f9047r != null) {
            ((InterfaceC2039G) AbstractC1315o.m5662p(this.f9046q)).mo9632a(this.f9047r);
        }
    }
}
