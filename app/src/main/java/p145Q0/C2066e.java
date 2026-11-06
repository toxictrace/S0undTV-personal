package p145Q0;

import androidx.media3.exoplayer.C3916l0;
import p010B0.AbstractC0144e0;
import p046F0.C0459i;
import p055G0.C0613M;
import p055G0.C0623X;
import p086J4.AbstractC1315o;
import p172T0.InterfaceC2402s;
import p463y0.AbstractC7848F;
import p463y0.C7889x;

/* JADX INFO: renamed from: Q0.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2066e implements InterfaceC2036D, InterfaceC2036D.a {

    /* JADX INFO: renamed from: n */
    public final InterfaceC2036D f8809n;

    /* JADX INFO: renamed from: o */
    private final boolean f8810o;

    /* JADX INFO: renamed from: p */
    private InterfaceC2036D.a f8811p;

    /* JADX INFO: renamed from: q */
    private b[] f8812q = new b[0];

    /* JADX INFO: renamed from: r */
    private long f8813r;

    /* JADX INFO: renamed from: s */
    private boolean f8814s;

    /* JADX INFO: renamed from: t */
    private boolean f8815t;

    /* JADX INFO: renamed from: u */
    private long f8816u;

    /* JADX INFO: renamed from: v */
    long f8817v;

    /* JADX INFO: renamed from: w */
    long f8818w;

    /* JADX INFO: renamed from: x */
    private C2068f.d f8819x;

    /* JADX INFO: renamed from: y */
    private boolean f8820y;

    /* JADX INFO: renamed from: Q0.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class b implements InterfaceC2071g0 {

        /* JADX INFO: renamed from: a */
        public final InterfaceC2071g0 f8821a;

        /* JADX INFO: renamed from: b */
        private final boolean f8822b;

        /* JADX INFO: renamed from: c */
        private boolean f8823c;

        @Override // p145Q0.InterfaceC2071g0
        /* JADX INFO: renamed from: a */
        public int mo9737a(C0613M c0613m, C0459i c0459i, int i8) {
            if (C2066e.this.m9872z()) {
                return -3;
            }
            if (C2066e.this.f8820y) {
                int iMo9737a = this.f8821a.mo9737a(c0613m, c0459i, i8);
                if (iMo9737a != -5) {
                    return iMo9737a;
                }
                C2066e c2066e = C2066e.this;
                C2066e.m9862E(c0613m, c2066e.f8817v, c2066e.f8818w);
                return -5;
            }
            if (this.f8823c) {
                c0459i.m2119u(4);
                return -4;
            }
            long jMo9646d = C2066e.this.mo9646d();
            int iMo9737a2 = this.f8821a.mo9737a(c0613m, c0459i, i8);
            if (C2066e.this.f8816u != -9223372036854775807L && iMo9737a2 != -3) {
                C2066e.this.f8816u = -9223372036854775807L;
            }
            if (iMo9737a2 == -5) {
                C2066e c2066e2 = C2066e.this;
                C2066e.m9862E(c0613m, c2066e2.f8817v, c2066e2.f8818w);
                return -5;
            }
            long j8 = C2066e.this.f8818w;
            if (j8 == Long.MIN_VALUE || ((iMo9737a2 != -4 || c0459i.f1843s < j8) && !(iMo9737a2 == -3 && jMo9646d == Long.MIN_VALUE && !c0459i.f1842r))) {
                return iMo9737a2;
            }
            c0459i.mo2111m();
            c0459i.m2119u(4);
            this.f8823c = true;
            return -4;
        }

        @Override // p145Q0.InterfaceC2071g0
        /* JADX INFO: renamed from: b */
        public int mo9738b() {
            int iMo9738b = this.f8821a.mo9738b();
            if (C2066e.this.f8818w != Long.MIN_VALUE) {
                iMo9738b |= 1;
            }
            return this.f8822b ? (iMo9738b & (-3)) | 4 : iMo9738b;
        }

        @Override // p145Q0.InterfaceC2071g0
        /* JADX INFO: renamed from: c */
        public void mo9739c() {
            this.f8821a.mo9739c();
        }

        @Override // p145Q0.InterfaceC2071g0
        /* JADX INFO: renamed from: d */
        public int mo9740d(long j8) {
            if (C2066e.this.m9872z()) {
                return -3;
            }
            return this.f8821a.mo9740d(j8);
        }

        /* JADX INFO: renamed from: e */
        public void m9873e() {
            this.f8823c = false;
        }

        @Override // p145Q0.InterfaceC2071g0
        /* JADX INFO: renamed from: f */
        public boolean mo9741f() {
            return !C2066e.this.m9872z() && this.f8821a.mo9741f();
        }

        private b(InterfaceC2071g0 interfaceC2071g0, boolean z8) {
            this.f8821a = interfaceC2071g0;
            this.f8822b = z8;
        }
    }

    public C2066e(InterfaceC2036D interfaceC2036D, boolean z8, long j8, long j9, boolean z9) {
        this.f8809n = interfaceC2036D;
        this.f8813r = z8 ? j8 : -9223372036854775807L;
        this.f8816u = -9223372036854775807L;
        this.f8810o = z9;
        m9871D(j8, j9);
    }

    /* JADX INFO: renamed from: C */
    private static boolean m9861C(long j8, long j9, InterfaceC2402s[] interfaceC2402sArr, int i8) {
        InterfaceC2402s interfaceC2402s;
        if (j8 < j9) {
            return true;
        }
        if (j8 == 0 || (interfaceC2402s = interfaceC2402sArr[i8]) == null) {
            return false;
        }
        C7889x c7889xMo9722q = interfaceC2402s.mo9722q();
        return !AbstractC7848F.m36749a(c7889xMo9722q.f34893q, c7889xMo9722q.f34888l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public static void m9862E(C0613M c0613m, long j8, long j9) {
        C7889x c7889x = (C7889x) AbstractC1315o.m5662p(c0613m.f2482b);
        int i8 = c7889x.f34869O;
        if (i8 == 0 && c7889x.f34870P == 0) {
            return;
        }
        if (j8 != 0) {
            i8 = 0;
        }
        c0613m.f2482b = c7889x.m37038b().m37119j0(i8).m37120k0(j9 == Long.MIN_VALUE ? c7889x.f34870P : 0).m37104U();
    }

    /* JADX INFO: renamed from: w */
    private C0623X m9867w(long j8, C0623X c0623x) {
        long jM420q = AbstractC0144e0.m420q(c0623x.f2513a, 0L, j8 - this.f8817v);
        long j9 = c0623x.f2514b;
        long j10 = this.f8818w;
        long jM420q2 = AbstractC0144e0.m420q(j9, 0L, j10 == Long.MIN_VALUE ? Long.MAX_VALUE : j10 - j8);
        return (jM420q == c0623x.f2513a && jM420q2 == c0623x.f2514b) ? c0623x : new C0623X(jM420q, jM420q2);
    }

    /* JADX INFO: renamed from: y */
    private static long m9868y(long j8, long j9, long j10) {
        long jMax = Math.max(j8, j9);
        return j10 != Long.MIN_VALUE ? Math.min(jMax, j10) : jMax;
    }

    @Override // p145Q0.InterfaceC2073h0.a
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void mo9717f(InterfaceC2036D interfaceC2036D) {
        ((InterfaceC2036D.a) AbstractC1315o.m5662p(this.f8811p)).mo9717f(this);
    }

    /* JADX INFO: renamed from: B */
    public void m9870B(C2068f.d dVar) {
        this.f8819x = dVar;
    }

    /* JADX INFO: renamed from: D */
    public void m9871D(long j8, long j9) {
        this.f8817v = j8;
        this.f8818w = j9;
        if (this.f8810o) {
            long jMo9648h = this.f8809n.mo9648h(j9);
            AbstractC1315o.m5672z(jMo9648h == Long.MIN_VALUE || jMo9648h == j9, "Period updating end positions not supported, %s!=%s", jMo9648h, j9);
            this.f8820y = jMo9648h == j9;
        }
    }

    @Override // p145Q0.InterfaceC2036D, p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: a */
    public boolean mo9643a(C3916l0 c3916l0) {
        return this.f8809n.mo9643a(c3916l0);
    }

    @Override // p145Q0.InterfaceC2036D, p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: b */
    public long mo9644b() {
        long jMo9644b = this.f8809n.mo9644b();
        if (!this.f8820y) {
            if (jMo9644b != Long.MIN_VALUE) {
                long j8 = this.f8818w;
                if (j8 == Long.MIN_VALUE || jMo9644b < j8) {
                }
            }
            return Long.MIN_VALUE;
        }
        long j9 = this.f8818w;
        if (j9 != Long.MIN_VALUE && jMo9644b != Long.MIN_VALUE) {
            return Math.min(j9, jMo9644b);
        }
        return jMo9644b;
    }

    @Override // p145Q0.InterfaceC2036D, p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: c */
    public boolean mo9645c() {
        return this.f8809n.mo9645c();
    }

    @Override // p145Q0.InterfaceC2036D, p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: d */
    public long mo9646d() {
        long jMo9646d = this.f8809n.mo9646d();
        if (!this.f8820y) {
            if (jMo9646d != Long.MIN_VALUE) {
                long j8 = this.f8818w;
                if (j8 == Long.MIN_VALUE || jMo9646d < j8) {
                }
            }
            return Long.MIN_VALUE;
        }
        long j9 = this.f8818w;
        if (j9 != Long.MIN_VALUE && jMo9646d != Long.MIN_VALUE) {
            return Math.min(j9, jMo9646d);
        }
        return jMo9646d;
    }

    @Override // p145Q0.InterfaceC2036D, p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: e */
    public void mo9647e(long j8) {
        this.f8809n.mo9647e(j8);
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: h */
    public /* synthetic */ long mo9648h(long j8) {
        return AbstractC2035C.m9641a(this, j8);
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: i */
    public long mo9649i(long j8, C0623X c0623x) {
        long j9 = this.f8817v;
        if (j8 == j9) {
            return j9;
        }
        return this.f8809n.mo9649i(j8, m9867w(j8, c0623x));
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: j */
    public void mo9650j() {
        this.f8815t = true;
        this.f8809n.mo9650j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: k */
    public long mo9651k(InterfaceC2402s[] interfaceC2402sArr, boolean[] zArr, InterfaceC2071g0[] interfaceC2071g0Arr, boolean[] zArr2, long j8) {
        int i8;
        Object[] objArr;
        this.f8812q = new b[interfaceC2071g0Arr.length];
        InterfaceC2071g0[] interfaceC2071g0Arr2 = new InterfaceC2071g0[interfaceC2071g0Arr.length];
        int i9 = 0;
        while (true) {
            InterfaceC2071g0 interfaceC2071g0 = null;
            objArr = 0;
            if (i9 >= interfaceC2071g0Arr.length) {
                break;
            }
            b[] bVarArr = this.f8812q;
            b bVar = (b) interfaceC2071g0Arr[i9];
            bVarArr[i9] = bVar;
            if (bVar != null) {
                interfaceC2071g0 = bVar.f8821a;
            }
            interfaceC2071g0Arr2[i9] = interfaceC2071g0;
            i9++;
        }
        long jMo9651k = this.f8809n.mo9651k(interfaceC2402sArr, zArr, interfaceC2071g0Arr2, zArr2, j8);
        long jM9868y = m9868y(jMo9651k, j8, this.f8818w);
        int i10 = 0;
        boolean z8 = false;
        while (true) {
            boolean z9 = true;
            if (i10 >= interfaceC2071g0Arr.length) {
                break;
            }
            InterfaceC2071g0 interfaceC2071g1 = interfaceC2071g0Arr2[i10];
            if (interfaceC2071g1 == null) {
                this.f8812q[i10] = null;
            } else {
                b bVar2 = this.f8812q[i10];
                if (bVar2 == null || bVar2.f8821a != interfaceC2071g1) {
                    if (m9872z()) {
                        i8 = i10;
                        if (!m9861C(jMo9651k, j8, interfaceC2402sArr, i8)) {
                        }
                        this.f8812q[i8] = new b((InterfaceC2071g0) AbstractC1315o.m5662p(interfaceC2071g0Arr2[i8]), z9);
                        z8 |= z9;
                    } else {
                        i8 = i10;
                    }
                    z9 = false;
                    this.f8812q[i8] = new b((InterfaceC2071g0) AbstractC1315o.m5662p(interfaceC2071g0Arr2[i8]), z9);
                    z8 |= z9;
                }
                interfaceC2071g0Arr[i8] = this.f8812q[i8];
                i10 = i8 + 1;
            }
            i8 = i10;
            interfaceC2071g0Arr[i8] = this.f8812q[i8];
            i10 = i8 + 1;
        }
        this.f8813r = z8 ? jM9868y : -9223372036854775807L;
        if (this.f8815t) {
            this.f8814s = true;
        }
        return jM9868y;
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: l */
    public void mo9652l() throws C2068f.d {
        C2068f.d dVar = this.f8819x;
        if (dVar != null) {
            throw dVar;
        }
        this.f8809n.mo9652l();
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: m */
    public long mo9653m(long j8) {
        this.f8813r = -9223372036854775807L;
        for (b bVar : this.f8812q) {
            if (bVar != null) {
                bVar.m9873e();
            }
        }
        return m9868y(this.f8809n.mo9653m(j8), this.f8817v, this.f8818w);
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: o */
    public void mo9654o(InterfaceC2036D.a aVar, long j8) {
        this.f8811p = aVar;
        this.f8809n.mo9654o(this, j8);
    }

    @Override // p145Q0.InterfaceC2036D.a
    /* JADX INFO: renamed from: p */
    public void mo9658p(InterfaceC2036D interfaceC2036D) {
        if (this.f8819x != null) {
            return;
        }
        ((InterfaceC2036D.a) AbstractC1315o.m5662p(this.f8811p)).mo9658p(this);
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: t */
    public long mo9655t() {
        if (m9872z()) {
            this.f8814s = true;
            long j8 = this.f8813r;
            this.f8813r = -9223372036854775807L;
            this.f8816u = j8;
            long jMo9655t = mo9655t();
            return jMo9655t != -9223372036854775807L ? jMo9655t : j8;
        }
        long jMo9655t2 = this.f8809n.mo9655t();
        if (jMo9655t2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long jM9868y = m9868y(jMo9655t2, this.f8817v, this.f8818w);
        if (jM9868y == this.f8816u) {
            return -9223372036854775807L;
        }
        this.f8816u = jM9868y;
        return jM9868y;
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: u */
    public C2093r0 mo9656u() {
        return this.f8809n.mo9656u();
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: x */
    public void mo9657x(long j8, boolean z8) {
        this.f8809n.mo9657x(j8, z8);
    }

    /* JADX INFO: renamed from: z */
    boolean m9872z() {
        return (this.f8813r == -9223372036854775807L || this.f8814s) ? false : true;
    }
}
