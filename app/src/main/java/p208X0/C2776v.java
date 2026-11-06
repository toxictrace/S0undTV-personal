package p208X0;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.support.v4.media.session.AbstractC3307b;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0165p;
import p010B0.AbstractC0172u;
import p010B0.C0120K;
import p010B0.C0127S;
import p010B0.InterfaceC0149h;
import p010B0.InterfaceC0167q;
import p055G0.ExecutorC0611K;
import p086J4.AbstractC1315o;
import p086J4.AbstractC1322v;
import p086J4.InterfaceC1321u;
import p095K4.AbstractC1451w;
import p463y0.C7879n;
import p463y0.C7889x;
import p463y0.InterfaceC7861T;
import p463y0.InterfaceC7862U;
import p463y0.InterfaceC7863V;
import p463y0.InterfaceC7882q;

/* JADX INFO: renamed from: X0.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2776v implements InterfaceC7863V.b {

    /* JADX INFO: renamed from: C */
    private static final Executor f11644C = new Executor() { // from class: X0.u
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            C2776v.m13121a(runnable);
        }
    };

    /* JADX INFO: renamed from: A */
    private int f11645A;

    /* JADX INFO: renamed from: B */
    private int f11646B;

    /* JADX INFO: renamed from: a */
    private final Context f11647a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC7863V.a f11648b;

    /* JADX INFO: renamed from: c */
    private final SparseArray f11649c;

    /* JADX INFO: renamed from: d */
    private final boolean f11650d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC2754Z f11651e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC2754Z.b f11652f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC0149h f11653g;

    /* JADX INFO: renamed from: h */
    private final CopyOnWriteArraySet f11654h;

    /* JADX INFO: renamed from: i */
    private final long f11655i;

    /* JADX INFO: renamed from: j */
    private final C2731B f11656j;

    /* JADX INFO: renamed from: k */
    private C0127S f11657k;

    /* JADX INFO: renamed from: l */
    private C7889x f11658l;

    /* JADX INFO: renamed from: m */
    private InterfaceC7861T f11659m;

    /* JADX INFO: renamed from: n */
    private AbstractC1451w f11660n;

    /* JADX INFO: renamed from: o */
    private InterfaceC0167q f11661o;

    /* JADX INFO: renamed from: p */
    private InterfaceC2780z f11662p;

    /* JADX INFO: renamed from: q */
    private boolean f11663q;

    /* JADX INFO: renamed from: r */
    private boolean f11664r;

    /* JADX INFO: renamed from: s */
    private long f11665s;

    /* JADX INFO: renamed from: t */
    private int f11666t;

    /* JADX INFO: renamed from: u */
    private Pair f11667u;

    /* JADX INFO: renamed from: v */
    private int f11668v;

    /* JADX INFO: renamed from: w */
    private int f11669w;

    /* JADX INFO: renamed from: x */
    private long f11670x;

    /* JADX INFO: renamed from: y */
    private long f11671y;

    /* JADX INFO: renamed from: z */
    private boolean f11672z;

    /* JADX INFO: renamed from: X0.v$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements InterfaceC2754Z.b {
        a() {
        }

        @Override // p208X0.InterfaceC2754Z.b
        /* JADX INFO: renamed from: a */
        public void mo12957a(long j8) {
            C2776v.m13146z(C2776v.this);
            AbstractC3307b.m14783a(AbstractC1315o.m5662p(null));
            throw null;
        }

        @Override // p208X0.InterfaceC2754Z.b
        /* JADX INFO: renamed from: b */
        public void mo12958b() {
            C2776v.m13146z(C2776v.this);
            AbstractC3307b.m14783a(AbstractC1315o.m5662p(null));
            throw null;
        }
    }

    /* JADX INFO: renamed from: X0.v$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final Context f11674a;

        /* JADX INFO: renamed from: b */
        private final C2730A f11675b;

        /* JADX INFO: renamed from: c */
        private InterfaceC7863V.a f11676c;

        /* JADX INFO: renamed from: d */
        private boolean f11677d;

        /* JADX INFO: renamed from: f */
        private boolean f11679f;

        /* JADX INFO: renamed from: g */
        private boolean f11680g;

        /* JADX INFO: renamed from: h */
        private long f11681h = 15000;

        /* JADX INFO: renamed from: i */
        private C2731B f11682i = new C2731B(1.0f);

        /* JADX INFO: renamed from: e */
        private InterfaceC0149h f11678e = InterfaceC0149h.f495a;

        public b(Context context, C2730A c2730a) {
            this.f11674a = context.getApplicationContext();
            this.f11675b = c2730a;
        }

        /* JADX INFO: renamed from: h */
        public C2776v m13162h() {
            AbstractC1315o.m5667u(!this.f11679f);
            if (this.f11676c == null) {
                this.f11676c = new f(this.f11680g);
            }
            C2776v c2776v = new C2776v(this, null);
            this.f11679f = true;
            return c2776v;
        }

        /* JADX INFO: renamed from: i */
        public b m13163i(long j8) {
            this.f11681h = j8;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public b m13164j(InterfaceC0149h interfaceC0149h) {
            this.f11678e = interfaceC0149h;
            return this;
        }

        /* JADX INFO: renamed from: k */
        public b m13165k(boolean z8) {
            this.f11677d = z8;
            return this;
        }
    }

    /* JADX INFO: renamed from: X0.v$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class c implements InterfaceC2754Z, d {

        /* JADX INFO: renamed from: a */
        private final int f11683a;

        /* JADX INFO: renamed from: b */
        private final int f11684b;

        /* JADX INFO: renamed from: d */
        private C7889x f11686d;

        /* JADX INFO: renamed from: e */
        private int f11687e;

        /* JADX INFO: renamed from: f */
        private long f11688f;

        /* JADX INFO: renamed from: h */
        private int f11690h;

        /* JADX INFO: renamed from: k */
        private boolean f11693k;

        /* JADX INFO: renamed from: l */
        private boolean f11694l;

        /* JADX INFO: renamed from: c */
        private AbstractC1451w f11685c = AbstractC1451w.m6715B();

        /* JADX INFO: renamed from: g */
        private long f11689g = -9223372036854775807L;

        /* JADX INFO: renamed from: i */
        private InterfaceC2754Z.a f11691i = InterfaceC2754Z.a.f11510a;

        /* JADX INFO: renamed from: j */
        private Executor f11692j = C2776v.f11644C;

        public c(Context context, int i8) {
            this.f11684b = i8;
            this.f11683a = AbstractC0144e0.m403k0(context);
        }

        /* JADX INFO: renamed from: d */
        private void m13166d(C7889x c7889x) {
            c7889x.m37038b().m37111b0(C2776v.this.m13107E(c7889x.f34863I)).m37104U();
            C2776v.m13146z(C2776v.this);
            AbstractC3307b.m14783a(AbstractC1315o.m5662p(null));
            throw null;
        }

        @Override // p208X0.InterfaceC2754Z
        /* JADX INFO: renamed from: A */
        public void mo12929A() {
            if (C2776v.this.f11657k.m281l() == 0) {
                C2776v.this.m13105B();
                return;
            }
            C0127S c0127s = new C0127S();
            boolean z8 = true;
            while (C2776v.this.f11657k.m281l() > 0) {
                g gVar = (g) AbstractC1315o.m5662p((g) C2776v.this.f11657k.m279i());
                if (z8) {
                    int i8 = gVar.f11700b;
                    if (i8 == 0 || i8 == 1) {
                        gVar = new g(gVar.f11699a, 0, gVar.f11701c);
                    } else {
                        C2776v.this.m13105B();
                    }
                    z8 = false;
                }
                c0127s.m276a(gVar.f11701c, gVar);
            }
            C2776v.this.f11657k = c0127s;
        }

        @Override // p208X0.InterfaceC2754Z
        /* JADX INFO: renamed from: B */
        public boolean mo12930B(C7889x c7889x) throws InterfaceC2754Z.c {
            AbstractC1315o.m5667u(!mo12931a());
            boolean zM13114M = C2776v.this.m13114M(c7889x, this.f11684b);
            this.f11694l = zM13114M;
            return zM13114M;
        }

        @Override // p208X0.InterfaceC2754Z
        /* JADX INFO: renamed from: a */
        public boolean mo12931a() {
            return this.f11694l;
        }

        @Override // p208X0.InterfaceC2754Z
        /* JADX INFO: renamed from: b */
        public void mo12932b() {
            C2776v.this.m13150N();
        }

        @Override // p208X0.InterfaceC2754Z
        /* JADX INFO: renamed from: c */
        public boolean mo12933c() {
            return mo12931a() && C2776v.this.m13108G();
        }

        @Override // p208X0.InterfaceC2754Z
        /* JADX INFO: renamed from: h */
        public void mo12934h(float f9) {
            if (this.f11684b == 0) {
                C2776v.this.m13117R(f9);
            }
        }

        @Override // p208X0.InterfaceC2754Z
        /* JADX INFO: renamed from: i */
        public void mo12935i(long j8, long j9) {
            C2776v.this.m13115O(j8 + this.f11688f, j9);
        }

        @Override // p208X0.InterfaceC2754Z
        /* JADX INFO: renamed from: j */
        public Surface mo12936j() {
            AbstractC1315o.m5667u(mo12931a());
            C2776v.m13146z(C2776v.this);
            AbstractC3307b.m14783a(AbstractC1315o.m5662p(null));
            throw null;
        }

        @Override // p208X0.InterfaceC2754Z
        /* JADX INFO: renamed from: k */
        public void mo12937k() {
            if (C2776v.this.f11650d) {
                C2776v.this.m13154X();
            }
        }

        @Override // p208X0.InterfaceC2754Z
        /* JADX INFO: renamed from: l */
        public void mo12938l(int i8, C7889x c7889x, long j8, int i9, List list) {
            AbstractC1315o.m5667u(mo12931a());
            this.f11685c = AbstractC1451w.m6729x(list);
            this.f11687e = i8;
            this.f11686d = c7889x;
            C2776v.this.f11671y = -9223372036854775807L;
            C2776v.this.f11672z = false;
            m13166d(c7889x);
            boolean z8 = this.f11689g == -9223372036854775807L;
            if (C2776v.this.f11650d || (this.f11684b == 0 && z8)) {
                long j9 = z8 ? -4611686018427387904L : this.f11689g + 1;
                C2776v.this.f11657k.m276a(j9, new g(this.f11688f + j8, i9, j9));
            }
        }

        @Override // p208X0.InterfaceC2754Z
        /* JADX INFO: renamed from: m */
        public void mo12939m() {
            if (C2776v.this.f11650d) {
                C2776v.this.m13153W();
            }
        }

        @Override // p208X0.InterfaceC2754Z
        /* JADX INFO: renamed from: n */
        public void mo12940n(long j8) {
            this.f11688f = j8;
        }

        @Override // p208X0.InterfaceC2754Z
        /* JADX INFO: renamed from: o */
        public void mo12941o(InterfaceC2754Z.a aVar, Executor executor) {
            this.f11691i = aVar;
            this.f11692j = executor;
        }

        @Override // p208X0.InterfaceC2754Z
        /* JADX INFO: renamed from: p */
        public void mo12942p(InterfaceC2780z interfaceC2780z) {
            if (this.f11684b == 0) {
                C2776v.this.m13118T(interfaceC2780z);
            }
        }

        @Override // p208X0.InterfaceC2754Z
        /* JADX INFO: renamed from: q */
        public void mo12943q() {
            C2776v.this.f11671y = this.f11689g;
            if (C2776v.this.f11670x >= C2776v.this.f11671y) {
                C2776v.this.m13120V();
            }
        }

        @Override // p208X0.InterfaceC2754Z
        /* JADX INFO: renamed from: r */
        public void mo12944r(int i8) {
            if (this.f11684b == 0) {
                C2776v.this.m13116P(i8);
            }
        }

        @Override // p208X0.InterfaceC2754Z
        /* JADX INFO: renamed from: s */
        public void mo12945s() {
            C2776v.this.m13148C();
        }

        @Override // p208X0.InterfaceC2754Z
        /* JADX INFO: renamed from: t */
        public void mo12946t(boolean z8) {
            if (mo12931a()) {
                C2776v.m13146z(C2776v.this);
                AbstractC3307b.m14783a(AbstractC1315o.m5662p(null));
                throw null;
            }
            this.f11689g = -9223372036854775807L;
            C2776v.this.m13106D(z8);
            this.f11693k = false;
        }

        @Override // p208X0.InterfaceC2754Z
        /* JADX INFO: renamed from: u */
        public void mo12947u(List list) {
            if (this.f11685c.equals(list)) {
                return;
            }
            this.f11685c = AbstractC1451w.m6729x(list);
            C7889x c7889x = this.f11686d;
            if (c7889x != null) {
                m13166d(c7889x);
            }
        }

        @Override // p208X0.InterfaceC2754Z
        /* JADX INFO: renamed from: v */
        public void mo12948v(boolean z8) {
            if (C2776v.this.f11650d) {
                C2776v.this.m13111J(z8);
            }
        }

        @Override // p208X0.InterfaceC2754Z
        /* JADX INFO: renamed from: w */
        public boolean mo12949w(boolean z8) {
            return C2776v.this.m13110I(z8 && mo12931a());
        }

        @Override // p208X0.InterfaceC2754Z
        /* JADX INFO: renamed from: x */
        public void mo12950x(Surface surface, C0120K c0120k) {
            C2776v.this.m13151Q(surface, c0120k);
        }

        @Override // p208X0.InterfaceC2754Z
        /* JADX INFO: renamed from: y */
        public void mo12951y() {
            if (mo12931a()) {
                long unused = C2776v.this.f11670x;
                C2776v.this.m13106D(false);
                C2776v.m13146z(C2776v.this);
                AbstractC3307b.m14783a(AbstractC1315o.m5662p(null));
                throw null;
            }
        }

        @Override // p208X0.InterfaceC2754Z
        /* JADX INFO: renamed from: z */
        public boolean mo12952z(long j8, InterfaceC2754Z.b bVar) {
            int i8;
            AbstractC1315o.m5667u(mo12931a());
            long jM12848c = C2776v.this.f11656j.m12848c(j8 + this.f11688f);
            if (jM12848c != -9223372036854775807L && C2776v.this.f11655i != -9223372036854775807L && jM12848c < C2776v.this.f11655i && (i8 = this.f11690h) < 2) {
                this.f11690h = i8 + 1;
                bVar.mo12958b();
                return true;
            }
            if (!C2776v.this.m13119U()) {
                return false;
            }
            C2776v.m13146z(C2776v.this);
            AbstractC3307b.m14783a(AbstractC1315o.m5662p(null));
            throw null;
        }
    }

    /* JADX INFO: renamed from: X0.v$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface d {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X0.v$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class e implements InterfaceC7862U.b {

        /* JADX INFO: renamed from: b */
        private static final InterfaceC1321u f11696b = AbstractC1322v.m5699a(new InterfaceC1321u() { // from class: X0.w
            @Override // p086J4.InterfaceC1321u
            public final Object get() {
                return C2776v.e.m13167a();
            }
        });

        /* JADX INFO: renamed from: a */
        private final boolean f11697a;

        public e(boolean z8) {
            this.f11697a = z8;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Class m13167a() {
            try {
                return Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
            } catch (Exception e9) {
                throw new IllegalStateException(e9);
            }
        }
    }

    /* JADX INFO: renamed from: X0.v$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class f implements InterfaceC7863V.a {

        /* JADX INFO: renamed from: a */
        private final InterfaceC7862U.b f11698a;

        public f(boolean z8) {
            this.f11698a = new e(z8);
        }

        @Override // p463y0.InterfaceC7863V.a
        /* JADX INFO: renamed from: a */
        public InterfaceC7863V mo13168a(Context context, C7879n c7879n, InterfaceC7882q interfaceC7882q, InterfaceC7863V.b bVar, Executor executor, long j8, boolean z8) {
            try {
                ((InterfaceC7863V.a) Class.forName("androidx.media3.effect.SingleInputVideoGraph$Factory").getConstructor(InterfaceC7862U.b.class).newInstance(this.f11698a)).mo13168a(context, c7879n, interfaceC7882q, bVar, executor, j8, z8);
                return null;
            } catch (Exception e9) {
                throw new IllegalStateException(e9);
            }
        }
    }

    /* JADX INFO: renamed from: X0.v$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class g {

        /* JADX INFO: renamed from: a */
        public final long f11699a;

        /* JADX INFO: renamed from: b */
        public final int f11700b;

        /* JADX INFO: renamed from: c */
        public final long f11701c;

        public g(long j8, int i8, long j9) {
            this.f11699a = j8;
            this.f11700b = i8;
            this.f11701c = j9;
        }
    }

    /* synthetic */ C2776v(b bVar, a aVar) {
        this(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public void m13105B() {
        this.f11651e.mo12929A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public void m13106D(boolean z8) {
        if (m13109H()) {
            this.f11668v++;
            this.f11651e.mo12946t(z8);
            while (this.f11657k.m281l() > 1) {
                this.f11657k.m279i();
            }
            if (this.f11657k.m281l() == 1) {
                g gVar = (g) AbstractC1315o.m5662p((g) this.f11657k.m279i());
                this.f11665s = gVar.f11699a;
                this.f11666t = gVar.f11700b;
                m13113L();
            }
            this.f11670x = -9223372036854775807L;
            if (z8) {
                this.f11671y = -9223372036854775807L;
                this.f11672z = false;
            }
            ((InterfaceC0167q) AbstractC1315o.m5662p(this.f11661o)).mo252a(new Runnable() { // from class: X0.t
                @Override // java.lang.Runnable
                public final void run() {
                    C2776v.m13122b(this.f11643n);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public C7879n m13107E(C7879n c7879n) {
        return (c7879n == null || !c7879n.m36992g() || this.f11664r) ? C7879n.f34765h : c7879n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public boolean m13108G() {
        return this.f11668v == 0 && this.f11672z && this.f11651e.mo12933c();
    }

    /* JADX INFO: renamed from: H */
    private boolean m13109H() {
        return this.f11669w == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public boolean m13110I(boolean z8) {
        return this.f11651e.mo12949w(z8 && this.f11668v == 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public void m13111J(boolean z8) {
        this.f11651e.mo12948v(z8);
    }

    /* JADX INFO: renamed from: L */
    private void m13113L() {
        this.f11651e.mo12938l(1, this.f11658l, this.f11665s, this.f11666t, AbstractC1451w.m6715B());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public boolean m13114M(C7889x c7889x, int i8) throws InterfaceC2754Z.c {
        if (i8 != 0) {
            if (!m13109H()) {
                return false;
            }
            AbstractC3307b.m14783a(AbstractC1315o.m5662p(null));
            throw null;
        }
        AbstractC1315o.m5667u(this.f11669w == 0);
        C7879n c7879nM13107E = m13107E(c7889x.f34863I);
        try {
            if (this.f11663q) {
                c7879nM13107E = C7879n.f34765h;
            } else if (c7879nM13107E.f34775c == 7 && Build.VERSION.SDK_INT < 34 && AbstractC0165p.m563k()) {
                c7879nM13107E = c7879nM13107E.m36990a().m36999e(6).m36995a();
            } else if (AbstractC0165p.m564l(c7879nM13107E.f34775c) || Build.VERSION.SDK_INT < 29) {
                int i9 = c7879nM13107E.f34775c;
                if (i9 == 2 || i9 == 10) {
                    c7879nM13107E = C7879n.f34765h;
                }
            } else {
                AbstractC0172u.m613h("PlaybackVidGraphWrapper", AbstractC0144e0.m332G("Color transfer %d is not supported. Falling back to OpenGl tone mapping.", Integer.valueOf(c7879nM13107E.f34775c)));
                c7879nM13107E = C7879n.f34765h;
            }
            C7879n c7879n = c7879nM13107E;
            InterfaceC0167q interfaceC0167qMo247e = this.f11653g.mo247e((Looper) AbstractC1315o.m5662p(Looper.myLooper()), null);
            this.f11661o = interfaceC0167qMo247e;
            InterfaceC7863V.a aVar = this.f11648b;
            Context context = this.f11647a;
            InterfaceC7882q interfaceC7882q = InterfaceC7882q.f34786a;
            Objects.requireNonNull(interfaceC0167qMo247e);
            aVar.mo13168a(context, c7879n, interfaceC7882q, this, new ExecutorC0611K(interfaceC0167qMo247e), 0L, false);
            throw null;
        } catch (AbstractC0165p.a e9) {
            throw new InterfaceC2754Z.c(e9, c7889x);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public void m13115O(long j8, long j9) {
        this.f11651e.mo12935i(j8, j9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public void m13116P(int i8) {
        this.f11651e.mo12944r(i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public void m13117R(float f9) {
        this.f11656j.m12850e(f9);
        this.f11651e.mo12934h(f9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public void m13118T(InterfaceC2780z interfaceC2780z) {
        this.f11662p = interfaceC2780z;
        this.f11651e.mo12942p(interfaceC2780z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public boolean m13119U() {
        int i8 = this.f11645A;
        return i8 != -1 && i8 == this.f11646B;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public void m13120V() {
        this.f11651e.mo12943q();
        this.f11672z = true;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m13122b(C2776v c2776v) {
        c2776v.f11668v--;
    }

    /* JADX INFO: renamed from: z */
    static /* synthetic */ InterfaceC7863V m13146z(C2776v c2776v) {
        c2776v.getClass();
        return null;
    }

    /* JADX INFO: renamed from: A */
    public void m13147A(d dVar) {
        this.f11654h.add(dVar);
    }

    /* JADX INFO: renamed from: C */
    public void m13148C() {
        C0120K c0120k = C0120K.f393c;
        m13112K(null, c0120k.m194b(), c0120k.m193a());
        this.f11667u = null;
    }

    /* JADX INFO: renamed from: F */
    public InterfaceC2754Z m13149F(int i8) {
        if (AbstractC0144e0.m423r(this.f11649c, i8)) {
            return (InterfaceC2754Z) this.f11649c.get(i8);
        }
        c cVar = new c(this.f11647a, i8);
        if (i8 == 0) {
            m13147A(cVar);
        }
        this.f11649c.put(i8, cVar);
        return cVar;
    }

    /* JADX INFO: renamed from: N */
    public void m13150N() {
        if (this.f11669w == 2) {
            return;
        }
        InterfaceC0167q interfaceC0167q = this.f11661o;
        if (interfaceC0167q != null) {
            interfaceC0167q.mo264m(null);
        }
        this.f11667u = null;
        this.f11669w = 2;
    }

    /* JADX INFO: renamed from: Q */
    public void m13151Q(Surface surface, C0120K c0120k) {
        Pair pair = this.f11667u;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((C0120K) this.f11667u.second).equals(c0120k)) {
            return;
        }
        this.f11667u = Pair.create(surface, c0120k);
        m13112K(surface, c0120k.m194b(), c0120k.m193a());
    }

    /* JADX INFO: renamed from: S */
    public void m13152S(int i8) {
        if (i8 < this.f11645A) {
            return;
        }
        this.f11645A = i8;
    }

    /* JADX INFO: renamed from: W */
    public void m13153W() {
        this.f11651e.mo12939m();
    }

    /* JADX INFO: renamed from: X */
    public void m13154X() {
        this.f11651e.mo12937k();
    }

    private C2776v(b bVar) {
        this.f11647a = bVar.f11674a;
        this.f11657k = new C0127S();
        this.f11648b = (InterfaceC7863V.a) AbstractC1315o.m5662p(bVar.f11676c);
        this.f11649c = new SparseArray();
        this.f11660n = AbstractC1451w.m6715B();
        this.f11659m = InterfaceC7861T.f34681a;
        this.f11650d = bVar.f11677d;
        InterfaceC0149h interfaceC0149h = bVar.f11678e;
        this.f11653g = interfaceC0149h;
        this.f11655i = bVar.f11681h != -9223372036854775807L ? -bVar.f11681h : -9223372036854775807L;
        C2731B c2731b = bVar.f11682i;
        this.f11656j = c2731b;
        this.f11651e = new C2761g(bVar.f11675b, c2731b, interfaceC0149h);
        this.f11652f = new a();
        this.f11654h = new CopyOnWriteArraySet();
        this.f11658l = new C7889x.b().m37104U();
        this.f11665s = -9223372036854775807L;
        this.f11670x = -9223372036854775807L;
        this.f11671y = -9223372036854775807L;
        this.f11645A = -1;
        this.f11669w = 0;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m13121a(Runnable runnable) {
    }

    /* JADX INFO: renamed from: K */
    private void m13112K(Surface surface, int i8, int i9) {
    }
}
