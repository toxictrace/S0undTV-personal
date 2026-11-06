package p428u1;

import p010B0.AbstractC0144e0;
import p010B0.C0118I;
import p086J4.AbstractC1315o;
import p226Z0.C3000O;
import p226Z0.InterfaceC3002Q;
import p226Z0.InterfaceC3010Z;
import p226Z0.InterfaceC3033t;
import p226Z0.InterfaceC3034u;
import p463y0.C7889x;

/* JADX INFO: renamed from: u1.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC7426i {

    /* JADX INFO: renamed from: b */
    private InterfaceC3010Z f32206b;

    /* JADX INFO: renamed from: c */
    private InterfaceC3034u f32207c;

    /* JADX INFO: renamed from: d */
    private InterfaceC7424g f32208d;

    /* JADX INFO: renamed from: e */
    private long f32209e;

    /* JADX INFO: renamed from: f */
    private long f32210f;

    /* JADX INFO: renamed from: g */
    private long f32211g;

    /* JADX INFO: renamed from: h */
    private int f32212h;

    /* JADX INFO: renamed from: i */
    private int f32213i;

    /* JADX INFO: renamed from: k */
    private long f32215k;

    /* JADX INFO: renamed from: l */
    private boolean f32216l;

    /* JADX INFO: renamed from: m */
    private boolean f32217m;

    /* JADX INFO: renamed from: a */
    private final C7422e f32205a = new C7422e();

    /* JADX INFO: renamed from: j */
    private b f32214j = new b();

    /* JADX INFO: renamed from: u1.i$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b {

        /* JADX INFO: renamed from: a */
        C7889x f32218a;

        /* JADX INFO: renamed from: b */
        InterfaceC7424g f32219b;

        b() {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m34971a() {
        AbstractC1315o.m5662p(this.f32206b);
        AbstractC0144e0.m396i(this.f32207c);
    }

    /* JADX INFO: renamed from: i */
    private boolean m34972i(InterfaceC3033t interfaceC3033t) {
        while (this.f32205a.m34962d(interfaceC3033t)) {
            this.f32215k = interfaceC3033t.getPosition() - this.f32210f;
            if (!mo34953h(this.f32205a.m34961c(), this.f32210f, this.f32214j)) {
                return true;
            }
            this.f32210f = interfaceC3033t.getPosition();
        }
        this.f32212h = 3;
        return false;
    }

    /* JADX INFO: renamed from: j */
    private int m34973j(InterfaceC3033t interfaceC3033t) {
        if (!m34972i(interfaceC3033t)) {
            return -1;
        }
        C7889x c7889x = this.f32214j.f32218a;
        this.f32213i = c7889x.f34867M;
        if (!this.f32217m) {
            this.f32206b.mo9917c(c7889x);
            this.f32217m = true;
        }
        InterfaceC7424g interfaceC7424g = this.f32214j.f32219b;
        if (interfaceC7424g != null) {
            this.f32208d = interfaceC7424g;
        } else if (interfaceC3033t.mo13826b() == -1) {
            this.f32208d = new c();
        } else {
            C7423f c7423fM34960b = this.f32205a.m34960b();
            this.f32208d = new C7418a(this, this.f32210f, interfaceC3033t.mo13826b(), c7423fM34960b.f32198h + c7423fM34960b.f32199i, c7423fM34960b.f32193c, (c7423fM34960b.f32192b & 4) != 0);
        }
        this.f32212h = 2;
        this.f32205a.m34964f();
        return 0;
    }

    /* JADX INFO: renamed from: k */
    private int m34974k(InterfaceC3033t interfaceC3033t, C3000O c3000o) {
        long jMo34944a = this.f32208d.mo34944a(interfaceC3033t);
        if (jMo34944a >= 0) {
            c3000o.f12529a = jMo34944a;
            return 1;
        }
        if (jMo34944a < -1) {
            mo34978e(-(jMo34944a + 2));
        }
        if (!this.f32216l) {
            InterfaceC3002Q interfaceC3002Q = (InterfaceC3002Q) AbstractC1315o.m5662p(this.f32208d.mo34945b());
            this.f32207c.mo9797n(interfaceC3002Q);
            this.f32206b.mo9915b(interfaceC3002Q.mo3957h());
            this.f32216l = true;
        }
        if (this.f32215k <= 0 && !this.f32205a.m34962d(interfaceC3033t)) {
            this.f32212h = 3;
            return -1;
        }
        this.f32215k = 0L;
        C0118I c0118iM34961c = this.f32205a.m34961c();
        long jMo34952f = mo34952f(c0118iM34961c);
        if (jMo34952f >= 0) {
            long j8 = this.f32211g;
            if (j8 + jMo34952f >= this.f32209e) {
                long jM34975b = m34975b(j8);
                this.f32206b.mo9803e(c0118iM34961c, c0118iM34961c.m182l());
                this.f32206b.mo9804f(jM34975b, 1, c0118iM34961c.m182l(), 0, null);
                this.f32209e = -1L;
            }
        }
        this.f32211g += jMo34952f;
        return 0;
    }

    /* JADX INFO: renamed from: b */
    protected long m34975b(long j8) {
        return (j8 * 1000000) / ((long) this.f32213i);
    }

    /* JADX INFO: renamed from: c */
    protected long m34976c(long j8) {
        return (((long) this.f32213i) * j8) / 1000000;
    }

    /* JADX INFO: renamed from: d */
    void m34977d(InterfaceC3034u interfaceC3034u, InterfaceC3010Z interfaceC3010Z) {
        this.f32207c = interfaceC3034u;
        this.f32206b = interfaceC3010Z;
        mo34954l(true);
    }

    /* JADX INFO: renamed from: e */
    protected void mo34978e(long j8) {
        this.f32211g = j8;
    }

    /* JADX INFO: renamed from: f */
    protected abstract long mo34952f(C0118I c0118i);

    /* JADX INFO: renamed from: g */
    final int m34979g(InterfaceC3033t interfaceC3033t, C3000O c3000o) {
        m34971a();
        int i8 = this.f32212h;
        if (i8 == 0) {
            return m34973j(interfaceC3033t);
        }
        if (i8 == 1) {
            interfaceC3033t.mo13834k((int) this.f32210f);
            this.f32212h = 2;
            return 0;
        }
        if (i8 == 2) {
            AbstractC0144e0.m396i(this.f32208d);
            return m34974k(interfaceC3033t, c3000o);
        }
        if (i8 == 3) {
            return -1;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: h */
    protected abstract boolean mo34953h(C0118I c0118i, long j8, b bVar);

    /* JADX INFO: renamed from: l */
    protected void mo34954l(boolean z8) {
        if (z8) {
            this.f32214j = new b();
            this.f32210f = 0L;
            this.f32212h = 0;
        } else {
            this.f32212h = 1;
        }
        this.f32209e = -1L;
        this.f32211g = 0L;
    }

    /* JADX INFO: renamed from: m */
    final void m34980m(long j8, long j9) {
        this.f32205a.m34963e();
        if (j8 == 0) {
            mo34954l(!this.f32216l);
        } else if (this.f32212h != 0) {
            this.f32209e = m34976c(j9);
            ((InterfaceC7424g) AbstractC0144e0.m396i(this.f32208d)).mo34946c(this.f32209e);
            this.f32212h = 2;
        }
    }

    /* JADX INFO: renamed from: u1.i$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c implements InterfaceC7424g {
        private c() {
        }

        @Override // p428u1.InterfaceC7424g
        /* JADX INFO: renamed from: a */
        public long mo34944a(InterfaceC3033t interfaceC3033t) {
            return -1L;
        }

        @Override // p428u1.InterfaceC7424g
        /* JADX INFO: renamed from: b */
        public InterfaceC3002Q mo34945b() {
            return new InterfaceC3002Q.b(-9223372036854775807L);
        }

        @Override // p428u1.InterfaceC7424g
        /* JADX INFO: renamed from: c */
        public void mo34946c(long j8) {
        }
    }
}
