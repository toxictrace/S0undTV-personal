package p145Q0;

import androidx.media3.exoplayer.C3916l0;
import p010B0.AbstractC0144e0;
import p046F0.C0459i;
import p055G0.C0613M;
import p055G0.C0623X;
import p086J4.AbstractC1315o;
import p172T0.InterfaceC2402s;

/* JADX INFO: renamed from: Q0.o0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2087o0 implements InterfaceC2036D, InterfaceC2036D.a {

    /* JADX INFO: renamed from: n */
    private final InterfaceC2036D f8964n;

    /* JADX INFO: renamed from: o */
    private final long f8965o;

    /* JADX INFO: renamed from: p */
    private InterfaceC2036D.a f8966p;

    /* JADX INFO: renamed from: Q0.o0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a implements InterfaceC2071g0 {

        /* JADX INFO: renamed from: a */
        private final InterfaceC2071g0 f8967a;

        /* JADX INFO: renamed from: b */
        private final long f8968b;

        public a(InterfaceC2071g0 interfaceC2071g0, long j8) {
            this.f8967a = interfaceC2071g0;
            this.f8968b = j8;
        }

        @Override // p145Q0.InterfaceC2071g0
        /* JADX INFO: renamed from: a */
        public int mo9737a(C0613M c0613m, C0459i c0459i, int i8) {
            int iMo9737a = this.f8967a.mo9737a(c0613m, c0459i, i8);
            if (iMo9737a == -4) {
                c0459i.f1843s += this.f8968b;
            }
            return iMo9737a;
        }

        @Override // p145Q0.InterfaceC2071g0
        /* JADX INFO: renamed from: b */
        public int mo9738b() {
            return this.f8967a.mo9738b();
        }

        @Override // p145Q0.InterfaceC2071g0
        /* JADX INFO: renamed from: c */
        public void mo9739c() {
            this.f8967a.mo9739c();
        }

        @Override // p145Q0.InterfaceC2071g0
        /* JADX INFO: renamed from: d */
        public int mo9740d(long j8) {
            return this.f8967a.mo9740d(j8 - this.f8968b);
        }

        /* JADX INFO: renamed from: e */
        public InterfaceC2071g0 m9984e() {
            return this.f8967a;
        }

        @Override // p145Q0.InterfaceC2071g0
        /* JADX INFO: renamed from: f */
        public boolean mo9741f() {
            return this.f8967a.mo9741f();
        }
    }

    public C2087o0(InterfaceC2036D interfaceC2036D, long j8) {
        this.f8964n = interfaceC2036D;
        this.f8965o = j8;
    }

    @Override // p145Q0.InterfaceC2036D, p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: a */
    public boolean mo9643a(C3916l0 c3916l0) {
        return this.f8964n.mo9643a(c3916l0.m19885a().m19891f(c3916l0.f18056a - this.f8965o).m19889d());
    }

    @Override // p145Q0.InterfaceC2036D, p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: b */
    public long mo9644b() {
        long jMo9644b = this.f8964n.mo9644b();
        if (jMo9644b == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMo9644b + this.f8965o;
    }

    @Override // p145Q0.InterfaceC2036D, p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: c */
    public boolean mo9645c() {
        return this.f8964n.mo9645c();
    }

    @Override // p145Q0.InterfaceC2036D, p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: d */
    public long mo9646d() {
        long jMo9646d = this.f8964n.mo9646d();
        if (jMo9646d == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMo9646d + this.f8965o;
    }

    @Override // p145Q0.InterfaceC2036D, p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: e */
    public void mo9647e(long j8) {
        this.f8964n.mo9647e(j8 - this.f8965o);
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: h */
    public long mo9648h(long j8) {
        long jMo9648h = this.f8964n.mo9648h(j8 == Long.MIN_VALUE ? Long.MIN_VALUE : j8 - this.f8965o);
        if (jMo9648h == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMo9648h + this.f8965o;
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: i */
    public long mo9649i(long j8, C0623X c0623x) {
        return this.f8964n.mo9649i(j8 - this.f8965o, c0623x) + this.f8965o;
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: j */
    public void mo9650j() {
        ((InterfaceC2036D) AbstractC0144e0.m396i(this.f8964n)).mo9650j();
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: k */
    public long mo9651k(InterfaceC2402s[] interfaceC2402sArr, boolean[] zArr, InterfaceC2071g0[] interfaceC2071g0Arr, boolean[] zArr2, long j8) {
        InterfaceC2071g0[] interfaceC2071g0Arr2 = new InterfaceC2071g0[interfaceC2071g0Arr.length];
        int i8 = 0;
        while (true) {
            InterfaceC2071g0 interfaceC2071g0M9984e = null;
            if (i8 >= interfaceC2071g0Arr.length) {
                break;
            }
            a aVar = (a) interfaceC2071g0Arr[i8];
            if (aVar != null) {
                interfaceC2071g0M9984e = aVar.m9984e();
            }
            interfaceC2071g0Arr2[i8] = interfaceC2071g0M9984e;
            i8++;
        }
        long jMo9651k = this.f8964n.mo9651k(interfaceC2402sArr, zArr, interfaceC2071g0Arr2, zArr2, j8 - this.f8965o);
        for (int i9 = 0; i9 < interfaceC2071g0Arr.length; i9++) {
            InterfaceC2071g0 interfaceC2071g0 = interfaceC2071g0Arr2[i9];
            if (interfaceC2071g0 == null) {
                interfaceC2071g0Arr[i9] = null;
            } else {
                InterfaceC2071g0 interfaceC2071g1 = interfaceC2071g0Arr[i9];
                if (interfaceC2071g1 == null || ((a) interfaceC2071g1).m9984e() != interfaceC2071g0) {
                    interfaceC2071g0Arr[i9] = new a(interfaceC2071g0, this.f8965o);
                }
            }
        }
        return jMo9651k + this.f8965o;
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: l */
    public void mo9652l() {
        this.f8964n.mo9652l();
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: m */
    public long mo9653m(long j8) {
        return this.f8964n.mo9653m(j8 - this.f8965o) + this.f8965o;
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: o */
    public void mo9654o(InterfaceC2036D.a aVar, long j8) {
        this.f8966p = aVar;
        this.f8964n.mo9654o(this, j8 - this.f8965o);
    }

    @Override // p145Q0.InterfaceC2036D.a
    /* JADX INFO: renamed from: p */
    public void mo9658p(InterfaceC2036D interfaceC2036D) {
        ((InterfaceC2036D.a) AbstractC1315o.m5662p(this.f8966p)).mo9658p(this);
    }

    /* JADX INFO: renamed from: q */
    public InterfaceC2036D m9982q() {
        return this.f8964n;
    }

    @Override // p145Q0.InterfaceC2073h0.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void mo9717f(InterfaceC2036D interfaceC2036D) {
        ((InterfaceC2036D.a) AbstractC1315o.m5662p(this.f8966p)).mo9717f(this);
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: t */
    public long mo9655t() {
        long jMo9655t = this.f8964n.mo9655t();
        if (jMo9655t == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return jMo9655t + this.f8965o;
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: u */
    public C2093r0 mo9656u() {
        return this.f8964n.mo9656u();
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: x */
    public void mo9657x(long j8, boolean z8) {
        this.f8964n.mo9657x(j8 - this.f8965o, z8);
    }
}
