package p010B0;

import android.os.Handler;
import android.os.Message;
import java.util.List;
import java.util.Objects;
import p001A0.C0005c;
import p463y0.AbstractC7850H;
import p463y0.AbstractC7853K;
import p463y0.AbstractC7856N;
import p463y0.C7843A;
import p463y0.C7845C;
import p463y0.C7847E;
import p463y0.C7851I;
import p463y0.C7859Q;
import p463y0.C7860S;
import p463y0.C7864W;
import p463y0.C7883r;
import p463y0.InterfaceC7852J;

/* JADX INFO: renamed from: B0.M */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0122M {

    /* JADX INFO: renamed from: a */
    private final InterfaceC7852J f400a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC7852J.d f401b;

    /* JADX INFO: renamed from: c */
    private final b f402c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC0149h f403d;

    /* JADX INFO: renamed from: e */
    private final AbstractC7856N.b f404e = new AbstractC7856N.b();

    /* JADX INFO: renamed from: f */
    private final InterfaceC0167q f405f;

    /* JADX INFO: renamed from: g */
    private final c f406g;

    /* JADX INFO: renamed from: h */
    private final d f407h;

    /* JADX INFO: renamed from: i */
    private final e f408i;

    /* JADX INFO: renamed from: j */
    private final f f409j;

    /* JADX INFO: renamed from: B0.M$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements InterfaceC7852J.d {
        a() {
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: C */
        public /* synthetic */ void mo205C(int i8) {
            AbstractC7853K.m36828q(this, i8);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: E */
        public /* synthetic */ void mo206E(boolean z8) {
            AbstractC7853K.m36821j(this, z8);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: F */
        public /* synthetic */ void mo207F(int i8) {
            AbstractC7853K.m36832u(this, i8);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: H */
        public /* synthetic */ void mo208H(C7883r c7883r) {
            AbstractC7853K.m36816e(this, c7883r);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: I */
        public /* synthetic */ void mo209I(AbstractC7856N abstractC7856N, int i8) {
            AbstractC7853K.m36807B(this, abstractC7856N, i8);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: J */
        public /* synthetic */ void mo210J(boolean z8) {
            AbstractC7853K.m36819h(this, z8);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: K */
        public /* synthetic */ void mo211K(float f9) {
            AbstractC7853K.m36811F(this, f9);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: L */
        public /* synthetic */ void mo212L(InterfaceC7852J.e eVar, InterfaceC7852J.e eVar2, int i8) {
            AbstractC7853K.m36833v(this, eVar, eVar2, i8);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: M */
        public /* synthetic */ void mo213M(int i8) {
            AbstractC7853K.m36827p(this, i8);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: Q */
        public /* synthetic */ void mo214Q(boolean z8) {
            AbstractC7853K.m36836y(this, z8);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: T */
        public /* synthetic */ void mo215T(C7843A c7843a, int i8) {
            AbstractC7853K.m36822k(this, c7843a, i8);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: V */
        public /* synthetic */ void mo216V(C7845C c7845c) {
            AbstractC7853K.m36823l(this, c7845c);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: X */
        public void mo217X(InterfaceC7852J interfaceC7852J, InterfaceC7852J.c cVar) {
            C0122M.this.m203i();
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: Y */
        public /* synthetic */ void mo218Y(int i8, boolean z8) {
            AbstractC7853K.m36817f(this, i8, z8);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: Z */
        public /* synthetic */ void mo219Z(boolean z8, int i8) {
            AbstractC7853K.m36831t(this, z8, i8);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo220a(C7864W c7864w) {
            AbstractC7853K.m36810E(this, c7864w);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: a0 */
        public /* synthetic */ void mo221a0(AbstractC7850H abstractC7850H) {
            AbstractC7853K.m36829r(this, abstractC7850H);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: d0 */
        public /* synthetic */ void mo222d0(InterfaceC7852J.b bVar) {
            AbstractC7853K.m36813b(this, bVar);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void mo223e(int i8) {
            AbstractC7853K.m36812a(this, i8);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: e0 */
        public /* synthetic */ void mo224e0(C7860S c7860s) {
            AbstractC7853K.m36809D(this, c7860s);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: f */
        public /* synthetic */ void mo225f(boolean z8) {
            AbstractC7853K.m36837z(this, z8);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: g0 */
        public /* synthetic */ void mo226g0(int i8) {
            AbstractC7853K.m36835x(this, i8);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: h0 */
        public /* synthetic */ void mo227h0() {
            AbstractC7853K.m36834w(this);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: i */
        public /* synthetic */ void mo228i(C7851I c7851i) {
            AbstractC7853K.m36826o(this, c7851i);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: j */
        public /* synthetic */ void mo229j(C7847E c7847e) {
            AbstractC7853K.m36824m(this, c7847e);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: j0 */
        public /* synthetic */ void mo230j0(AbstractC7850H abstractC7850H) {
            AbstractC7853K.m36830s(this, abstractC7850H);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: p0 */
        public /* synthetic */ void mo231p0(boolean z8, int i8) {
            AbstractC7853K.m36825n(this, z8, i8);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: s */
        public /* synthetic */ void mo232s(List list) {
            AbstractC7853K.m36815d(this, list);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: s0 */
        public /* synthetic */ void mo233s0(C7859Q c7859q) {
            AbstractC7853K.m36808C(this, c7859q);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: t0 */
        public /* synthetic */ void mo234t0(int i8, int i9) {
            AbstractC7853K.m36806A(this, i8, i9);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: u */
        public /* synthetic */ void mo235u(C0005c c0005c) {
            AbstractC7853K.m36814c(this, c0005c);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: v0 */
        public /* synthetic */ void mo236v0(boolean z8) {
            AbstractC7853K.m36820i(this, z8);
        }
    }

    /* JADX INFO: renamed from: B0.M$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: F */
        void mo237F(C0123N c0123n);
    }

    /* JADX INFO: renamed from: B0.M$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class c {

        /* JADX INFO: renamed from: a */
        private final int f411a;

        /* JADX INFO: renamed from: b */
        private Object f412b;

        /* JADX INFO: renamed from: c */
        private int f413c;

        /* JADX INFO: renamed from: d */
        private int f414d;

        /* JADX INFO: renamed from: e */
        private long f415e;

        /* JADX INFO: renamed from: f */
        private long f416f;

        /* JADX INFO: renamed from: g */
        private boolean f417g;

        /* JADX INFO: renamed from: h */
        private long f418h;

        public c(int i8) {
            this.f411a = i8;
        }

        /* JADX INFO: renamed from: a */
        public void m238a() {
            if (C0122M.this.f400a.mo19366Q() != 2 || !C0122M.this.f400a.mo19393n() || C0122M.this.f400a.mo19376b0() != 0) {
                if (this.f417g) {
                    C0122M.this.f405f.mo262k(1);
                }
                this.f417g = false;
                return;
            }
            AbstractC7856N abstractC7856NMo19383e0 = C0122M.this.f400a.mo19383e0();
            Object objMo2862m = abstractC7856NMo19383e0.m36846q() ? null : abstractC7856NMo19383e0.mo2862m(C0122M.this.f400a.mo19400v());
            int iMo19370V = C0122M.this.f400a.mo19370V();
            int iMo19354D = C0122M.this.f400a.mo19354D();
            long jMo19364N = C0122M.this.f400a.mo19364N();
            long jMax = Math.max(0L, C0122M.this.f400a.mo19390j() - Math.max(0L, jMo19364N - C0122M.this.f400a.getCurrentPosition()));
            if (objMo2862m != null && iMo19370V == -1) {
                jMo19364N -= abstractC7856NMo19383e0.mo2860h(objMo2862m, C0122M.this.f404e).m36861n();
            }
            long jMo245c = C0122M.this.f403d.mo245c();
            if (this.f417g && Objects.equals(objMo2862m, this.f412b) && iMo19370V == this.f413c && iMo19354D == this.f414d && jMo19364N == this.f415e && jMax == this.f416f) {
                if (jMo245c - this.f418h >= this.f411a) {
                    C0122M.this.f402c.mo237F(new C0123N(1, this.f411a));
                    return;
                }
                return;
            }
            this.f417g = true;
            this.f418h = jMo245c;
            this.f412b = objMo2862m;
            this.f413c = iMo19370V;
            this.f414d = iMo19354D;
            this.f415e = jMo19364N;
            this.f416f = jMax;
            C0122M.this.f405f.mo262k(1);
            C0122M.this.f405f.mo254c(1, this.f411a);
        }
    }

    /* JADX INFO: renamed from: B0.M$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class d {

        /* JADX INFO: renamed from: a */
        private final int f420a;

        /* JADX INFO: renamed from: b */
        private Object f421b;

        /* JADX INFO: renamed from: c */
        private int f422c;

        /* JADX INFO: renamed from: d */
        private int f423d;

        /* JADX INFO: renamed from: e */
        private long f424e;

        /* JADX INFO: renamed from: f */
        private boolean f425f;

        /* JADX INFO: renamed from: g */
        private long f426g;

        public d(int i8) {
            this.f420a = i8;
        }

        /* JADX INFO: renamed from: a */
        public void m239a() {
            if (!C0122M.this.f400a.isPlaying()) {
                if (this.f425f) {
                    C0122M.this.f405f.mo262k(2);
                }
                this.f425f = false;
                return;
            }
            AbstractC7856N abstractC7856NMo19383e0 = C0122M.this.f400a.mo19383e0();
            Object objMo2862m = abstractC7856NMo19383e0.m36846q() ? null : abstractC7856NMo19383e0.mo2862m(C0122M.this.f400a.mo19400v());
            int iMo19370V = C0122M.this.f400a.mo19370V();
            int iMo19354D = C0122M.this.f400a.mo19354D();
            long currentPosition = C0122M.this.f400a.getCurrentPosition();
            if (objMo2862m != null && iMo19370V == -1) {
                currentPosition -= abstractC7856NMo19383e0.mo2860h(objMo2862m, C0122M.this.f404e).m36861n();
            }
            long jMo245c = C0122M.this.f403d.mo245c();
            if (this.f425f && Objects.equals(objMo2862m, this.f421b) && iMo19370V == this.f422c && iMo19354D == this.f423d && currentPosition == this.f424e) {
                if (jMo245c - this.f426g >= this.f420a) {
                    C0122M.this.f402c.mo237F(new C0123N(2, this.f420a));
                    return;
                }
                return;
            }
            this.f425f = true;
            this.f426g = jMo245c;
            this.f421b = objMo2862m;
            this.f422c = iMo19370V;
            this.f423d = iMo19354D;
            this.f424e = currentPosition;
            C0122M.this.f405f.mo262k(2);
            C0122M.this.f405f.mo254c(2, this.f420a);
        }
    }

    /* JADX INFO: renamed from: B0.M$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class e {

        /* JADX INFO: renamed from: a */
        private final int f428a;

        /* JADX INFO: renamed from: b */
        private Object f429b;

        /* JADX INFO: renamed from: c */
        private int f430c;

        /* JADX INFO: renamed from: d */
        private int f431d;

        /* JADX INFO: renamed from: e */
        private boolean f432e;

        /* JADX INFO: renamed from: f */
        private long f433f;

        public e(int i8) {
            this.f428a = i8;
        }

        /* JADX INFO: renamed from: a */
        public void m240a() {
            long duration;
            AbstractC7856N abstractC7856NMo19383e0 = C0122M.this.f400a.mo19383e0();
            Object objMo2862m = abstractC7856NMo19383e0.m36846q() ? null : abstractC7856NMo19383e0.mo2862m(C0122M.this.f400a.mo19400v());
            int iMo19370V = C0122M.this.f400a.mo19370V();
            int iMo19354D = C0122M.this.f400a.mo19354D();
            long currentPosition = C0122M.this.f400a.getCurrentPosition();
            if (objMo2862m == null || iMo19370V != -1) {
                duration = iMo19370V != -1 ? C0122M.this.f400a.getDuration() : -9223372036854775807L;
            } else {
                abstractC7856NMo19383e0.mo2860h(objMo2862m, C0122M.this.f404e);
                currentPosition -= C0122M.this.f404e.m36861n();
                duration = C0122M.this.f404e.m36857j();
            }
            boolean zIsPlaying = C0122M.this.f400a.isPlaying();
            if (!zIsPlaying || duration == -9223372036854775807L || currentPosition < duration) {
                C0122M.this.f405f.mo262k(3);
                if (zIsPlaying && duration != -9223372036854775807L) {
                    C0122M.this.f405f.mo254c(3, (int) Math.ceil((duration - currentPosition) / C0122M.this.f400a.mo19382e().f34455a));
                }
                this.f432e = false;
                return;
            }
            long jMo245c = C0122M.this.f403d.mo245c();
            if (this.f432e && Objects.equals(objMo2862m, this.f429b) && iMo19370V == this.f430c && iMo19354D == this.f431d) {
                if (jMo245c - this.f433f >= this.f428a) {
                    C0122M.this.f402c.mo237F(new C0123N(3, this.f428a));
                    return;
                }
                return;
            }
            this.f432e = true;
            this.f433f = jMo245c;
            this.f429b = objMo2862m;
            this.f430c = iMo19370V;
            this.f431d = iMo19354D;
            C0122M.this.f405f.mo262k(3);
            C0122M.this.f405f.mo254c(3, this.f428a);
        }
    }

    /* JADX INFO: renamed from: B0.M$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class f {

        /* JADX INFO: renamed from: a */
        private final int f435a;

        /* JADX INFO: renamed from: b */
        private int f436b;

        /* JADX INFO: renamed from: c */
        private boolean f437c;

        /* JADX INFO: renamed from: d */
        private long f438d;

        public f(int i8) {
            this.f435a = i8;
        }

        /* JADX INFO: renamed from: a */
        public void m241a() {
            int iMo19376b0 = C0122M.this.f400a.mo19376b0();
            if (!C0122M.this.f400a.mo19393n() || C0122M.this.f400a.mo19366Q() == 1 || C0122M.this.f400a.mo19366Q() == 4 || iMo19376b0 == 0 || iMo19376b0 == 1) {
                if (this.f437c) {
                    C0122M.this.f405f.mo262k(4);
                }
                this.f437c = false;
                return;
            }
            long jMo245c = C0122M.this.f403d.mo245c();
            if (this.f437c && this.f436b == iMo19376b0) {
                if (jMo245c - this.f438d >= this.f435a) {
                    C0122M.this.f402c.mo237F(new C0123N(4, this.f435a));
                }
            } else {
                this.f437c = true;
                this.f438d = jMo245c;
                this.f436b = iMo19376b0;
                C0122M.this.f405f.mo262k(4);
                C0122M.this.f405f.mo254c(4, this.f435a);
            }
        }
    }

    public C0122M(InterfaceC7852J interfaceC7852J, b bVar, InterfaceC0149h interfaceC0149h, int i8, int i9, int i10, int i11) {
        this.f400a = interfaceC7852J;
        this.f402c = bVar;
        this.f403d = interfaceC0149h;
        this.f405f = interfaceC0149h.mo247e(interfaceC7852J.mo19385f0(), new Handler.Callback() { // from class: B0.L
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f399n.m202h(message);
            }
        });
        this.f406g = new c(i8);
        this.f407h = new d(i9);
        this.f408i = new e(i10);
        this.f409j = new f(i11);
        a aVar = new a();
        this.f401b = aVar;
        interfaceC7852J.mo19399t(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public boolean m202h(Message message) {
        int i8 = message.what;
        if (i8 == 1) {
            this.f406g.m238a();
            return true;
        }
        if (i8 == 2) {
            this.f407h.m239a();
            return true;
        }
        if (i8 == 3) {
            this.f408i.m240a();
            return true;
        }
        if (i8 != 4) {
            return false;
        }
        this.f409j.m241a();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m203i() {
        this.f406g.m238a();
        this.f407h.m239a();
        this.f408i.m240a();
        this.f409j.m241a();
    }

    /* JADX INFO: renamed from: j */
    public void m204j() {
        this.f405f.mo264m(null);
        this.f400a.mo19362M(this.f401b);
    }
}
