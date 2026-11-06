package p226Z0;

import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: Z0.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3019f {

    /* JADX INFO: renamed from: a */
    protected final a f12619a;

    /* JADX INFO: renamed from: b */
    protected final f f12620b;

    /* JADX INFO: renamed from: c */
    protected c f12621c;

    /* JADX INFO: renamed from: d */
    private final int f12622d;

    /* JADX INFO: renamed from: Z0.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a implements InterfaceC3002Q {

        /* JADX INFO: renamed from: a */
        private final d f12623a;

        /* JADX INFO: renamed from: b */
        private final long f12624b;

        /* JADX INFO: renamed from: c */
        private final long f12625c;

        /* JADX INFO: renamed from: d */
        private final long f12626d;

        /* JADX INFO: renamed from: e */
        private final long f12627e;

        /* JADX INFO: renamed from: f */
        private final long f12628f;

        /* JADX INFO: renamed from: g */
        private final long f12629g;

        public a(d dVar, long j8, long j9, long j10, long j11, long j12, long j13) {
            this.f12623a = dVar;
            this.f12624b = j8;
            this.f12625c = j9;
            this.f12626d = j10;
            this.f12627e = j11;
            this.f12628f = j12;
            this.f12629g = j13;
        }

        @Override // p226Z0.InterfaceC3002Q
        /* JADX INFO: renamed from: c */
        public boolean mo3954c() {
            return true;
        }

        @Override // p226Z0.InterfaceC3002Q
        /* JADX INFO: renamed from: e */
        public /* synthetic */ boolean mo3955e() {
            return AbstractC3001P.m13865a(this);
        }

        @Override // p226Z0.InterfaceC3002Q
        /* JADX INFO: renamed from: f */
        public InterfaceC3002Q.a mo3956f(long j8) {
            return new InterfaceC3002Q.a(new C3003S(j8, c.m13936h(this.f12623a.mo13928a(j8), this.f12625c, this.f12626d, this.f12627e, this.f12628f, this.f12629g)));
        }

        @Override // p226Z0.InterfaceC3002Q
        /* JADX INFO: renamed from: h */
        public long mo3957h() {
            return this.f12624b;
        }

        /* JADX INFO: renamed from: n */
        public long m13927n(long j8) {
            return this.f12623a.mo13928a(j8);
        }
    }

    /* JADX INFO: renamed from: Z0.f$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    protected static class c {

        /* JADX INFO: renamed from: a */
        private final long f12630a;

        /* JADX INFO: renamed from: b */
        private final long f12631b;

        /* JADX INFO: renamed from: c */
        private final long f12632c;

        /* JADX INFO: renamed from: d */
        private long f12633d;

        /* JADX INFO: renamed from: e */
        private long f12634e;

        /* JADX INFO: renamed from: f */
        private long f12635f;

        /* JADX INFO: renamed from: g */
        private long f12636g;

        /* JADX INFO: renamed from: h */
        private long f12637h;

        protected c(long j8, long j9, long j10, long j11, long j12, long j13, long j14) {
            this.f12630a = j8;
            this.f12631b = j9;
            this.f12633d = j10;
            this.f12634e = j11;
            this.f12635f = j12;
            this.f12636g = j13;
            this.f12632c = j14;
            this.f12637h = m13936h(j9, j10, j11, j12, j13, j14);
        }

        /* JADX INFO: renamed from: h */
        protected static long m13936h(long j8, long j9, long j10, long j11, long j12, long j13) {
            if (j11 + 1 >= j12 || j9 + 1 >= j10) {
                return j11;
            }
            long j14 = (long) ((j8 - j9) * ((j12 - j11) / (j10 - j9)));
            return AbstractC0144e0.m420q(((j14 + j11) - j13) - (j14 / 20), j11, j12 - 1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public long m13937i() {
            return this.f12636g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public long m13938j() {
            return this.f12635f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public long m13939k() {
            return this.f12637h;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l */
        public long m13940l() {
            return this.f12630a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public long m13941m() {
            return this.f12631b;
        }

        /* JADX INFO: renamed from: n */
        private void m13942n() {
            this.f12637h = m13936h(this.f12631b, this.f12633d, this.f12634e, this.f12635f, this.f12636g, this.f12632c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public void m13943o(long j8, long j9) {
            this.f12634e = j8;
            this.f12636g = j9;
            m13942n();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public void m13944p(long j8, long j9) {
            this.f12633d = j8;
            this.f12635f = j9;
            m13942n();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: Z0.f$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface d {
        /* JADX INFO: renamed from: a */
        long mo13928a(long j8);
    }

    /* JADX INFO: renamed from: Z0.f$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class e {

        /* JADX INFO: renamed from: d */
        public static final e f12638d = new e(-3, -9223372036854775807L, -1);

        /* JADX INFO: renamed from: a */
        private final int f12639a;

        /* JADX INFO: renamed from: b */
        private final long f12640b;

        /* JADX INFO: renamed from: c */
        private final long f12641c;

        private e(int i8, long j8, long j9) {
            this.f12639a = i8;
            this.f12640b = j8;
            this.f12641c = j9;
        }

        /* JADX INFO: renamed from: d */
        public static e m13948d(long j8, long j9) {
            return new e(-1, j8, j9);
        }

        /* JADX INFO: renamed from: e */
        public static e m13949e(long j8) {
            return new e(0, -9223372036854775807L, j8);
        }

        /* JADX INFO: renamed from: f */
        public static e m13950f(long j8, long j9) {
            return new e(-2, j8, j9);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: Z0.f$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface f {
        /* JADX INFO: renamed from: a */
        e mo2909a(InterfaceC3033t interfaceC3033t, long j8);

        /* JADX INFO: renamed from: b */
        void mo2910b();
    }

    protected AbstractC3019f(d dVar, f fVar, long j8, long j9, long j10, long j11, long j12, long j13, int i8) {
        this.f12620b = fVar;
        this.f12622d = i8;
        this.f12619a = new a(dVar, j8, j9, j10, j11, j12, j13);
    }

    /* JADX INFO: renamed from: a */
    protected c m13913a(long j8) {
        return new c(j8, this.f12619a.m13927n(j8), this.f12619a.f12625c, this.f12619a.f12626d, this.f12619a.f12627e, this.f12619a.f12628f, this.f12619a.f12629g);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC3002Q m13914b() {
        return this.f12619a;
    }

    /* JADX INFO: renamed from: c */
    public int m13915c(InterfaceC3033t interfaceC3033t, C3000O c3000o) {
        while (true) {
            c cVar = (c) AbstractC1315o.m5662p(this.f12621c);
            long jM13938j = cVar.m13938j();
            long jM13937i = cVar.m13937i();
            long jM13939k = cVar.m13939k();
            if (jM13937i - jM13938j <= this.f12622d) {
                m13917e(false, jM13938j);
                return m13919g(interfaceC3033t, jM13938j, c3000o);
            }
            if (!m13921i(interfaceC3033t, jM13939k)) {
                return m13919g(interfaceC3033t, jM13939k, c3000o);
            }
            interfaceC3033t.mo13833j();
            e eVarMo2909a = this.f12620b.mo2909a(interfaceC3033t, cVar.m13941m());
            int i8 = eVarMo2909a.f12639a;
            if (i8 == -3) {
                m13917e(false, jM13939k);
                return m13919g(interfaceC3033t, jM13939k, c3000o);
            }
            if (i8 == -2) {
                cVar.m13944p(eVarMo2909a.f12640b, eVarMo2909a.f12641c);
            } else {
                if (i8 != -1) {
                    if (i8 != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    m13921i(interfaceC3033t, eVarMo2909a.f12641c);
                    m13917e(true, eVarMo2909a.f12641c);
                    return m13919g(interfaceC3033t, eVarMo2909a.f12641c, c3000o);
                }
                cVar.m13943o(eVarMo2909a.f12640b, eVarMo2909a.f12641c);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m13916d() {
        return this.f12621c != null;
    }

    /* JADX INFO: renamed from: e */
    protected final void m13917e(boolean z8, long j8) {
        this.f12621c = null;
        this.f12620b.mo2910b();
        m13918f(z8, j8);
    }

    /* JADX INFO: renamed from: g */
    protected final int m13919g(InterfaceC3033t interfaceC3033t, long j8, C3000O c3000o) {
        if (j8 == interfaceC3033t.getPosition()) {
            return 0;
        }
        c3000o.f12529a = j8;
        return 1;
    }

    /* JADX INFO: renamed from: h */
    public final void m13920h(long j8) {
        c cVar = this.f12621c;
        if (cVar == null || cVar.m13940l() != j8) {
            this.f12621c = m13913a(j8);
        }
    }

    /* JADX INFO: renamed from: i */
    protected final boolean m13921i(InterfaceC3033t interfaceC3033t, long j8) {
        long position = j8 - interfaceC3033t.getPosition();
        if (position < 0 || position > 262144) {
            return false;
        }
        interfaceC3033t.mo13834k((int) position);
        return true;
    }

    /* JADX INFO: renamed from: Z0.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b implements d {
        @Override // p226Z0.AbstractC3019f.d
        /* JADX INFO: renamed from: a */
        public long mo13928a(long j8) {
            return j8;
        }
    }

    /* JADX INFO: renamed from: f */
    protected void m13918f(boolean z8, long j8) {
    }
}
