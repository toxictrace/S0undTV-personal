package p145Q0;

import android.util.Pair;
import java.util.Objects;
import p086J4.AbstractC1315o;
import p181U0.InterfaceC2507b;
import p463y0.AbstractC7856N;
import p463y0.C7843A;
import p463y0.C7867b;

/* JADX INFO: renamed from: Q0.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2033A extends AbstractC2097t0 {

    /* JADX INFO: renamed from: m */
    private final boolean f8587m;

    /* JADX INFO: renamed from: n */
    private final AbstractC7856N.c f8588n;

    /* JADX INFO: renamed from: o */
    private final AbstractC7856N.b f8589o;

    /* JADX INFO: renamed from: p */
    private a f8590p;

    /* JADX INFO: renamed from: q */
    private C2103z f8591q;

    /* JADX INFO: renamed from: r */
    private boolean f8592r;

    /* JADX INFO: renamed from: s */
    private boolean f8593s;

    /* JADX INFO: renamed from: t */
    private boolean f8594t;

    /* JADX INFO: renamed from: Q0.A$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a extends AbstractC2100w {

        /* JADX INFO: renamed from: h */
        public static final Object f8595h = new Object();

        /* JADX INFO: renamed from: f */
        private final Object f8596f;

        /* JADX INFO: renamed from: g */
        private final Object f8597g;

        private a(AbstractC7856N abstractC7856N, Object obj, Object obj2) {
            super(abstractC7856N);
            this.f8596f = obj;
            this.f8597g = obj2;
        }

        /* JADX INFO: renamed from: u */
        public static a m9636u(C7843A c7843a) {
            return new a(new b(c7843a), AbstractC7856N.c.f34512q, f8595h);
        }

        /* JADX INFO: renamed from: v */
        public static a m9637v(AbstractC7856N abstractC7856N, Object obj, Object obj2) {
            return new a(abstractC7856N, obj, obj2);
        }

        @Override // p145Q0.AbstractC2100w, p463y0.AbstractC7856N
        /* JADX INFO: renamed from: b */
        public int mo2856b(Object obj) {
            Object obj2;
            AbstractC7856N abstractC7856N = this.f9020e;
            if (f8595h.equals(obj) && (obj2 = this.f8597g) != null) {
                obj = obj2;
            }
            return abstractC7856N.mo2856b(obj);
        }

        @Override // p145Q0.AbstractC2100w, p463y0.AbstractC7856N
        /* JADX INFO: renamed from: g */
        public AbstractC7856N.b mo2859g(int i8, AbstractC7856N.b bVar, boolean z8) {
            this.f9020e.mo2859g(i8, bVar, z8);
            if (Objects.equals(bVar.f34500b, this.f8597g) && z8) {
                bVar.f34500b = f8595h;
            }
            return bVar;
        }

        @Override // p145Q0.AbstractC2100w, p463y0.AbstractC7856N
        /* JADX INFO: renamed from: m */
        public Object mo2862m(int i8) {
            Object objMo2862m = this.f9020e.mo2862m(i8);
            return Objects.equals(objMo2862m, this.f8597g) ? f8595h : objMo2862m;
        }

        @Override // p145Q0.AbstractC2100w, p463y0.AbstractC7856N
        /* JADX INFO: renamed from: o */
        public AbstractC7856N.c mo2863o(int i8, AbstractC7856N.c cVar, long j8) {
            this.f9020e.mo2863o(i8, cVar, j8);
            if (Objects.equals(cVar.f34522a, this.f8596f)) {
                cVar.f34522a = AbstractC7856N.c.f34512q;
            }
            return cVar;
        }

        /* JADX INFO: renamed from: t */
        public a m9638t(AbstractC7856N abstractC7856N) {
            return new a(abstractC7856N, this.f8596f, this.f8597g);
        }
    }

    /* JADX INFO: renamed from: Q0.A$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b extends AbstractC7856N {

        /* JADX INFO: renamed from: e */
        private final C7843A f8598e;

        public b(C7843A c7843a) {
            this.f8598e = c7843a;
        }

        @Override // p463y0.AbstractC7856N
        /* JADX INFO: renamed from: b */
        public int mo2856b(Object obj) {
            return obj == a.f8595h ? 0 : -1;
        }

        @Override // p463y0.AbstractC7856N
        /* JADX INFO: renamed from: g */
        public AbstractC7856N.b mo2859g(int i8, AbstractC7856N.b bVar, boolean z8) {
            bVar.m36867t(z8 ? 0 : null, z8 ? a.f8595h : null, 0, -9223372036854775807L, 0L, C7867b.f34697g, true);
            return bVar;
        }

        @Override // p463y0.AbstractC7856N
        /* JADX INFO: renamed from: i */
        public int mo9639i() {
            return 1;
        }

        @Override // p463y0.AbstractC7856N
        /* JADX INFO: renamed from: m */
        public Object mo2862m(int i8) {
            return a.f8595h;
        }

        @Override // p463y0.AbstractC7856N
        /* JADX INFO: renamed from: o */
        public AbstractC7856N.c mo2863o(int i8, AbstractC7856N.c cVar, long j8) {
            cVar.m36874g(AbstractC7856N.c.f34512q, this.f8598e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
            cVar.f34532k = true;
            return cVar;
        }

        @Override // p463y0.AbstractC7856N
        /* JADX INFO: renamed from: p */
        public int mo9640p() {
            return 1;
        }
    }

    public C2033A(InterfaceC2039G interfaceC2039G, boolean z8) {
        super(interfaceC2039G);
        this.f8587m = z8 && interfaceC2039G.mo9674l();
        this.f8588n = new AbstractC7856N.c();
        this.f8589o = new AbstractC7856N.b();
        AbstractC7856N abstractC7856NMo9675m = interfaceC2039G.mo9675m();
        if (abstractC7856NMo9675m == null) {
            this.f8590p = a.m9636u(interfaceC2039G.mo9670g());
        } else {
            this.f8590p = a.m9637v(abstractC7856NMo9675m, null, null);
            this.f8594t = true;
        }
    }

    /* JADX INFO: renamed from: U */
    private Object m9623U(Object obj) {
        return (this.f8590p.f8597g == null || !this.f8590p.f8597g.equals(obj)) ? obj : a.f8595h;
    }

    /* JADX INFO: renamed from: V */
    private Object m9624V(Object obj) {
        return (this.f8590p.f8597g == null || !obj.equals(a.f8595h)) ? obj : this.f8590p.f8597g;
    }

    /* JADX INFO: renamed from: X */
    private boolean m9625X(long j8) {
        C2103z c2103z = this.f8591q;
        int iMo2856b = this.f8590p.mo2856b(c2103z.f9043n.f8606a);
        if (iMo2856b == -1) {
            return false;
        }
        long j9 = this.f8590p.m36842f(iMo2856b, this.f8589o).f34502d;
        if (j9 != -9223372036854775807L && j8 >= j9) {
            j8 = Math.max(0L, j9 - 1);
        }
        c2103z.m10058y(j8);
        return true;
    }

    @Override // p145Q0.AbstractC2072h, p145Q0.AbstractC2058a
    /* JADX INFO: renamed from: C */
    public void mo9626C() {
        this.f8593s = false;
        this.f8592r = false;
        super.mo9626C();
    }

    @Override // p145Q0.AbstractC2097t0
    /* JADX INFO: renamed from: J */
    protected InterfaceC2039G.b mo9627J(InterfaceC2039G.b bVar) {
        return bVar.m9685a(m9623U(bVar.f8606a));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x00be  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // p145Q0.AbstractC2097t0
    /* JADX INFO: renamed from: Q */
    protected void mo9628Q(AbstractC7856N abstractC7856N) {
        long j8;
        InterfaceC2039G.b bVarM9685a;
        if (this.f8593s) {
            this.f8590p = this.f8590p.m9638t(abstractC7856N);
            C2103z c2103z = this.f8591q;
            if (c2103z != null) {
                m9625X(c2103z.m10055r());
            }
        } else {
            if (!abstractC7856N.m36846q()) {
                abstractC7856N.m36845n(0, this.f8588n);
                long jM36870c = this.f8588n.m36870c();
                Object obj = this.f8588n.f34522a;
                C2103z c2103z2 = this.f8591q;
                if (c2103z2 != null) {
                    long jM10056s = c2103z2.m10056s();
                    this.f8590p.mo2860h(this.f8591q.f9043n.f8606a, this.f8589o);
                    long jM36862o = this.f8589o.m36862o() + jM10056s;
                    if (jM36862o != this.f8590p.m36845n(0, this.f8588n).m36870c()) {
                        j8 = jM36862o;
                    } else {
                        j8 = jM36870c;
                    }
                } else {
                    j8 = jM36870c;
                }
                Pair pairM36843j = abstractC7856N.m36843j(this.f8588n, this.f8589o, 0, j8);
                Object obj2 = pairM36843j.first;
                long jLongValue = ((Long) pairM36843j.second).longValue();
                this.f8590p = this.f8594t ? this.f8590p.m9638t(abstractC7856N) : a.m9637v(abstractC7856N, obj, obj2);
                C2103z c2103z3 = this.f8591q;
                if (c2103z3 != null && m9625X(jLongValue)) {
                    InterfaceC2039G.b bVar = c2103z3.f9043n;
                    bVarM9685a = bVar.m9685a(m9624V(bVar.f8606a));
                }
                this.f8594t = true;
                this.f8593s = true;
                m9820B(this.f8590p);
                if (bVarM9685a != null) {
                    ((C2103z) AbstractC1315o.m5662p(this.f8591q)).m10054q(bVarM9685a);
                }
            }
            this.f8590p = this.f8594t ? this.f8590p.m9638t(abstractC7856N) : a.m9637v(abstractC7856N, AbstractC7856N.c.f34512q, a.f8595h);
        }
        bVarM9685a = null;
        this.f8594t = true;
        this.f8593s = true;
        m9820B(this.f8590p);
        if (bVarM9685a != null) {
            ((C2103z) AbstractC1315o.m5662p(this.f8591q)).m10054q(bVarM9685a);
        }
    }

    @Override // p145Q0.AbstractC2097t0
    /* JADX INFO: renamed from: S */
    public void mo9629S() {
        if (this.f8587m) {
            return;
        }
        this.f8592r = true;
        m10026R();
    }

    @Override // p145Q0.AbstractC2097t0, p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public C2103z mo9633n(InterfaceC2039G.b bVar, InterfaceC2507b interfaceC2507b, long j8) {
        C2103z c2103z = new C2103z(bVar, interfaceC2507b, j8);
        c2103z.m10053A(this.f9007k);
        if (this.f8593s) {
            c2103z.m10054q(bVar.m9685a(m9624V(bVar.f8606a)));
            return c2103z;
        }
        this.f8591q = c2103z;
        if (!this.f8592r) {
            this.f8592r = true;
            m10026R();
        }
        return c2103z;
    }

    /* JADX INFO: renamed from: W */
    public AbstractC7856N m9631W() {
        return this.f8590p;
    }

    @Override // p145Q0.AbstractC2097t0, p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: a */
    public void mo9632a(InterfaceC2036D interfaceC2036D) {
        ((C2103z) interfaceC2036D).m10059z();
        if (interfaceC2036D == this.f8591q) {
            this.f8591q = null;
        }
    }

    @Override // p145Q0.AbstractC2097t0, p145Q0.AbstractC2058a, p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: o */
    public void mo9634o(C7843A c7843a) {
        if (this.f8594t) {
            a aVar = this.f8590p;
            this.f8590p = aVar.m9638t(C2089p0.m9985s(aVar.f9020e, c7843a));
        } else {
            this.f8590p = a.m9636u(c7843a);
        }
        this.f9007k.mo9634o(c7843a);
    }
}
