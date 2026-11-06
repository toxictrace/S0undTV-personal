package p145Q0;

import java.io.IOException;
import java.util.ArrayList;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;
import p181U0.InterfaceC2507b;
import p463y0.AbstractC7856N;
import p463y0.C7843A;
import p463y0.C7867b;

/* JADX INFO: renamed from: Q0.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2068f extends AbstractC2097t0 {

    /* JADX INFO: renamed from: m */
    private final boolean f8866m;

    /* JADX INFO: renamed from: n */
    private final ArrayList f8867n;

    /* JADX INFO: renamed from: o */
    private final AbstractC7856N.c f8868o;

    /* JADX INFO: renamed from: p */
    private C7843A.d f8869p;

    /* JADX INFO: renamed from: q */
    private c f8870q;

    /* JADX INFO: renamed from: r */
    private d f8871r;

    /* JADX INFO: renamed from: s */
    private long f8872s;

    /* JADX INFO: renamed from: t */
    private long f8873t;

    /* JADX INFO: renamed from: Q0.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final InterfaceC2039G f8874a;

        /* JADX INFO: renamed from: b */
        private C7843A.d.a f8875b = new C7843A.d.a();

        /* JADX INFO: renamed from: c */
        private boolean f8876c;

        /* JADX INFO: renamed from: d */
        private boolean f8877d;

        public b(InterfaceC2039G interfaceC2039G) {
            this.f8874a = (InterfaceC2039G) AbstractC1315o.m5662p(interfaceC2039G);
        }

        /* JADX INFO: renamed from: d */
        public C2068f m9939d() {
            this.f8877d = true;
            return new C2068f(this);
        }

        /* JADX INFO: renamed from: e */
        public b m9940e(C7843A.d dVar) {
            AbstractC1315o.m5667u(!this.f8877d);
            this.f8875b = dVar.m36606a();
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m9941f(boolean z8) {
            AbstractC1315o.m5667u(!this.f8877d);
            this.f8876c = z8;
            return this;
        }
    }

    /* JADX INFO: renamed from: Q0.f$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c extends AbstractC2100w {

        /* JADX INFO: renamed from: f */
        private final long f8878f;

        /* JADX INFO: renamed from: g */
        private final long f8879g;

        /* JADX INFO: renamed from: h */
        private final long f8880h;

        /* JADX INFO: renamed from: i */
        private final boolean f8881i;

        public c(AbstractC7856N abstractC7856N, long j8, long j9, boolean z8) throws d {
            super(abstractC7856N);
            if (j9 != Long.MIN_VALUE && j9 < j8) {
                throw new d(2, j8, j9);
            }
            boolean z9 = false;
            if (abstractC7856N.mo9639i() != 1) {
                throw new d(0);
            }
            AbstractC7856N.c cVarM36845n = abstractC7856N.m36845n(0, new AbstractC7856N.c());
            long jMax = Math.max(0L, j8);
            if (!z8 && !cVarM36845n.f34532k && jMax != 0 && !cVarM36845n.f34529h) {
                throw new d(1);
            }
            long jMax2 = j9 == Long.MIN_VALUE ? cVarM36845n.f34534m : Math.max(0L, j9);
            long j10 = cVarM36845n.f34534m;
            if (j10 != -9223372036854775807L) {
                jMax2 = jMax2 > j10 ? j10 : jMax2;
                if (jMax > jMax2) {
                    jMax = jMax2;
                }
            }
            this.f8878f = jMax;
            this.f8879g = jMax2;
            this.f8880h = jMax2 == -9223372036854775807L ? -9223372036854775807L : jMax2 - jMax;
            if (cVarM36845n.f34530i && (jMax2 == -9223372036854775807L || (j10 != -9223372036854775807L && jMax2 == j10))) {
                z9 = true;
            }
            this.f8881i = z9;
        }

        @Override // p145Q0.AbstractC2100w, p463y0.AbstractC7856N
        /* JADX INFO: renamed from: g */
        public AbstractC7856N.b mo2859g(int i8, AbstractC7856N.b bVar, boolean z8) {
            this.f9020e.mo2859g(0, bVar, z8);
            long jM36862o = bVar.m36862o() - this.f8878f;
            long j8 = this.f8880h;
            return bVar.m36867t(bVar.f34499a, bVar.f34500b, 0, j8 != -9223372036854775807L ? j8 - jM36862o : -9223372036854775807L, jM36862o, C7867b.f34697g, bVar.f34504f);
        }

        @Override // p145Q0.AbstractC2100w, p463y0.AbstractC7856N
        /* JADX INFO: renamed from: o */
        public AbstractC7856N.c mo2863o(int i8, AbstractC7856N.c cVar, long j8) {
            this.f9020e.mo2863o(0, cVar, 0L);
            long j9 = cVar.f34537p;
            long j10 = this.f8878f;
            cVar.f34537p = j9 + j10;
            cVar.f34534m = this.f8880h;
            cVar.f34530i = this.f8881i;
            long j11 = cVar.f34533l;
            if (j11 != -9223372036854775807L) {
                long jMax = Math.max(j11, j10);
                cVar.f34533l = jMax;
                long j12 = this.f8879g;
                if (j12 != -9223372036854775807L) {
                    jMax = Math.min(jMax, j12);
                }
                cVar.f34533l = jMax - this.f8878f;
            }
            long jM323B1 = AbstractC0144e0.m323B1(this.f8878f);
            long j13 = cVar.f34526e;
            if (j13 != -9223372036854775807L) {
                cVar.f34526e = j13 + jM323B1;
            }
            long j14 = cVar.f34527f;
            if (j14 != -9223372036854775807L) {
                cVar.f34527f = j14 + jM323B1;
            }
            return cVar;
        }
    }

    /* JADX INFO: renamed from: Q0.f$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class d extends IOException {

        /* JADX INFO: renamed from: n */
        public final int f8882n;

        public d(int i8) {
            this(i8, -9223372036854775807L, -9223372036854775807L);
        }

        /* JADX INFO: renamed from: a */
        private static String m9942a(int i8, long j8, long j9) {
            if (i8 == 0) {
                return "invalid period count";
            }
            if (i8 == 1) {
                return "not seekable to start";
            }
            if (i8 != 2) {
                return "unknown";
            }
            AbstractC1315o.m5667u((j8 == -9223372036854775807L || j9 == -9223372036854775807L) ? false : true);
            return "start exceeds end. Start time: " + j8 + ", End time: " + j9;
        }

        public d(int i8, long j8, long j9) {
            super("Illegal clipping: " + m9942a(i8, j8, j9));
            this.f8882n = i8;
        }
    }

    /* JADX INFO: renamed from: T */
    private void m9933T(AbstractC7856N abstractC7856N) {
        long j8;
        abstractC7856N.m36845n(0, this.f8868o);
        long jM36872e = this.f8868o.m36872e();
        long j9 = Long.MIN_VALUE;
        if (m9934U()) {
            j8 = this.f8872s - jM36872e;
            long j10 = this.f8873t;
            if (j10 != Long.MIN_VALUE) {
                j9 = j10 - jM36872e;
            }
        } else {
            C7843A.d dVar = this.f8869p;
            j8 = dVar.f34219b;
            long j11 = dVar.f34221d;
            if (dVar.f34223f) {
                long jM36870c = this.f8868o.m36870c();
                j8 += jM36870c;
                if (j11 != Long.MIN_VALUE) {
                    j11 += jM36870c;
                }
            }
            this.f8872s = jM36872e + j8;
            this.f8873t = this.f8869p.f34221d != Long.MIN_VALUE ? jM36872e + j11 : Long.MIN_VALUE;
            int size = this.f8867n.size();
            for (int i8 = 0; i8 < size; i8++) {
                ((C2066e) this.f8867n.get(i8)).m9871D(this.f8872s, this.f8873t);
            }
            j9 = j11;
        }
        try {
            c cVar = new c(abstractC7856N, j8, j9, this.f8869p.f34225h);
            this.f8870q = cVar;
            m9820B(cVar);
        } catch (d e9) {
            this.f8871r = e9;
            for (int i9 = 0; i9 < this.f8867n.size(); i9++) {
                ((C2066e) this.f8867n.get(i9)).m9870B(this.f8871r);
            }
        }
    }

    /* JADX INFO: renamed from: U */
    private boolean m9934U() {
        return (this.f8867n.isEmpty() || this.f8870q == null || this.f8869p.f34222e) ? false : true;
    }

    /* JADX INFO: renamed from: V */
    private void m9935V(C7843A.d dVar) {
        long jM36870c = this.f8870q.f9020e.m36845n(0, this.f8868o).m36870c();
        long j8 = dVar.f34223f ? -jM36870c : 0L;
        C7843A.d dVar2 = this.f8869p;
        if (!dVar2.f34223f) {
            jM36870c = 0;
        }
        long j9 = j8 + jM36870c;
        long j10 = this.f8872s;
        long j11 = dVar2.f34219b;
        long j12 = j10 + ((j9 + j11) - dVar.f34219b);
        this.f8872s = j12;
        long j13 = dVar2.f34221d;
        this.f8873t = j13 != Long.MIN_VALUE ? (j12 + j13) - j11 : Long.MIN_VALUE;
        int size = this.f8867n.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((C2066e) this.f8867n.get(i8)).m9871D(this.f8872s, this.f8873t);
        }
    }

    @Override // p145Q0.AbstractC2072h, p145Q0.AbstractC2058a
    /* JADX INFO: renamed from: C */
    protected void mo9626C() {
        super.mo9626C();
        this.f8871r = null;
        this.f8870q = null;
    }

    @Override // p145Q0.AbstractC2097t0
    /* JADX INFO: renamed from: Q */
    protected void mo9628Q(AbstractC7856N abstractC7856N) {
        if (this.f8871r != null) {
            return;
        }
        m9933T(abstractC7856N);
    }

    @Override // p145Q0.AbstractC2097t0, p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: a */
    public void mo9632a(InterfaceC2036D interfaceC2036D) {
        AbstractC1315o.m5667u(this.f8867n.remove(interfaceC2036D));
        this.f9007k.mo9632a(((C2066e) interfaceC2036D).f8809n);
        if (!this.f8867n.isEmpty() || this.f8869p.f34222e) {
            return;
        }
        m9933T(((c) AbstractC1315o.m5662p(this.f8870q)).f9020e);
    }

    @Override // p145Q0.AbstractC2072h, p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: k */
    public void mo9673k() throws d {
        d dVar = this.f8871r;
        if (dVar != null) {
            throw dVar;
        }
        super.mo9673k();
    }

    @Override // p145Q0.AbstractC2097t0, p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: n */
    public InterfaceC2036D mo9633n(InterfaceC2039G.b bVar, InterfaceC2507b interfaceC2507b, long j8) {
        C2066e c2066e = new C2066e(this.f9007k.mo9633n(bVar, interfaceC2507b, j8), !this.f8869p.f34224g, this.f8872s, this.f8873t, this.f8866m);
        this.f8867n.add(c2066e);
        return c2066e;
    }

    @Override // p145Q0.AbstractC2097t0, p145Q0.AbstractC2058a, p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: o */
    public void mo9634o(C7843A c7843a) {
        c cVar;
        if (this.f8866m) {
            C7843A.d dVar = this.f8869p;
            this.f8869p = c7843a.f34193f;
            if (this.f8870q != null && m9934U()) {
                m9935V(dVar);
            }
        }
        c cVar2 = this.f8870q;
        super.mo9634o(c7843a);
        if (this.f8866m && (cVar = this.f8870q) != null && cVar == cVar2) {
            m9933T(cVar.f9020e);
        }
    }

    private C2068f(b bVar) {
        super(bVar.f8874a);
        this.f8869p = bVar.f8875b.m36613g();
        this.f8866m = bVar.f8876c;
        this.f8867n = new ArrayList();
        this.f8868o = new AbstractC7856N.c();
    }
}
