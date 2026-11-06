package p208X0;

import android.media.MediaFormat;
import android.view.Surface;
import androidx.media3.exoplayer.C3917m;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Executor;
import p010B0.C0120K;
import p010B0.InterfaceC0149h;
import p086J4.AbstractC1315o;
import p463y0.C7864W;
import p463y0.C7889x;

/* JADX INFO: renamed from: X0.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2761g implements InterfaceC2754Z {

    /* JADX INFO: renamed from: a */
    private final C2730A f11517a;

    /* JADX INFO: renamed from: b */
    private final C2731B f11518b;

    /* JADX INFO: renamed from: c */
    private final C2740K f11519c;

    /* JADX INFO: renamed from: d */
    private final Queue f11520d;

    /* JADX INFO: renamed from: e */
    private final C2765k f11521e;

    /* JADX INFO: renamed from: f */
    private Surface f11522f;

    /* JADX INFO: renamed from: g */
    private C7889x f11523g;

    /* JADX INFO: renamed from: h */
    private long f11524h;

    /* JADX INFO: renamed from: i */
    private InterfaceC2754Z.a f11525i;

    /* JADX INFO: renamed from: j */
    private Executor f11526j;

    /* JADX INFO: renamed from: k */
    private InterfaceC2780z f11527k;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X0.g$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    final class b implements C2740K.a {

        /* JADX INFO: renamed from: a */
        private C7889x f11528a;

        private b() {
        }

        @Override // p208X0.C2740K.a
        /* JADX INFO: renamed from: a */
        public void mo12889a(final C7864W c7864w) {
            this.f11528a = new C7889x.b().m37103O0(c7864w.f34687a).m37123n0(c7864w.f34688b).m37095G0("video/raw").m37104U();
            C2761g.this.f11526j.execute(new Runnable() { // from class: X0.j
                @Override // java.lang.Runnable
                public final void run() {
                    C2761g.this.f11525i.mo12953a(c7864w);
                }
            });
        }

        @Override // p208X0.C2740K.a
        /* JADX INFO: renamed from: b */
        public void mo12890b() {
            C2761g.this.f11526j.execute(new Runnable() { // from class: X0.i
                @Override // java.lang.Runnable
                public final void run() {
                    C2761g.this.f11525i.mo12955c();
                }
            });
            ((InterfaceC2754Z.b) C2761g.this.f11520d.remove()).mo12958b();
        }

        @Override // p208X0.C2740K.a
        /* JADX INFO: renamed from: c */
        public void mo12891c(long j8, long j9, boolean z8) {
            if (z8 && C2761g.this.f11522f != null) {
                C2761g.this.f11526j.execute(new Runnable() { // from class: X0.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2761g.this.f11525i.mo12954b();
                    }
                });
            }
            C7889x c7889xM37104U = this.f11528a;
            if (c7889xM37104U == null) {
                c7889xM37104U = new C7889x.b().m37104U();
            }
            C2761g.this.f11527k.mo12970d(j9, j8, c7889xM37104U, null);
            ((InterfaceC2754Z.b) C2761g.this.f11520d.remove()).mo12957a(j8);
        }
    }

    public C2761g(final C2730A c2730a, C2731B c2731b, InterfaceC0149h interfaceC0149h) {
        this.f11517a = c2730a;
        this.f11518b = c2731b;
        c2730a.m12829n(interfaceC0149h);
        C2765k c2765k = new C2765k(new C2765k.a() { // from class: X0.c
            @Override // p208X0.C2765k.a
            /* JADX INFO: renamed from: a */
            public final void mo12969a(float f9) {
                c2730a.m12833r(f9);
            }
        });
        this.f11521e = c2765k;
        this.f11519c = new C2740K(new b(), c2730a, c2731b, c2765k);
        this.f11520d = new ArrayDeque();
        this.f11523g = new C7889x.b().m37104U();
        this.f11524h = -9223372036854775807L;
        this.f11525i = InterfaceC2754Z.a.f11510a;
        this.f11526j = new Executor() { // from class: X0.d
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                C2761g.m12978f(runnable);
            }
        };
        this.f11527k = new InterfaceC2780z() { // from class: X0.e
            @Override // p208X0.InterfaceC2780z
            /* JADX INFO: renamed from: d */
            public final void mo12970d(long j8, long j9, C7889x c7889x, MediaFormat mediaFormat) {
                C2761g.m12977e(j8, j9, c7889x, mediaFormat);
            }
        };
    }

    @Override // p208X0.InterfaceC2754Z
    /* JADX INFO: renamed from: A */
    public void mo12929A() {
        this.f11517a.m12818a();
    }

    @Override // p208X0.InterfaceC2754Z
    /* JADX INFO: renamed from: B */
    public boolean mo12930B(C7889x c7889x) {
        return true;
    }

    @Override // p208X0.InterfaceC2754Z
    /* JADX INFO: renamed from: a */
    public boolean mo12931a() {
        return true;
    }

    @Override // p208X0.InterfaceC2754Z
    /* JADX INFO: renamed from: c */
    public boolean mo12933c() {
        return this.f11519c.m12883d();
    }

    @Override // p208X0.InterfaceC2754Z
    /* JADX INFO: renamed from: h */
    public void mo12934h(float f9) {
        this.f11517a.m12832q(f9);
    }

    @Override // p208X0.InterfaceC2754Z
    /* JADX INFO: renamed from: i */
    public void mo12935i(long j8, long j9) throws InterfaceC2754Z.c {
        try {
            this.f11519c.m12887j(j8, j9);
        } catch (C3917m e9) {
            throw new InterfaceC2754Z.c(e9, this.f11523g);
        }
    }

    @Override // p208X0.InterfaceC2754Z
    /* JADX INFO: renamed from: j */
    public Surface mo12936j() {
        return (Surface) AbstractC1315o.m5662p(this.f11522f);
    }

    @Override // p208X0.InterfaceC2754Z
    /* JADX INFO: renamed from: k */
    public void mo12937k() {
        this.f11518b.m12849d();
        this.f11517a.m12825j();
    }

    @Override // p208X0.InterfaceC2754Z
    /* JADX INFO: renamed from: l */
    public void mo12938l(int i8, C7889x c7889x, long j8, int i9, List list) {
        AbstractC1315o.m5667u(list.isEmpty());
        int i10 = c7889x.f34900x;
        C7889x c7889x2 = this.f11523g;
        if (i10 != c7889x2.f34900x || c7889x.f34901y != c7889x2.f34901y) {
            this.f11519c.m12886i(i10, c7889x.f34901y);
        }
        float f9 = c7889x.f34857C;
        if (f9 != this.f11523g.f34857C) {
            this.f11521e.m12986c(f9);
        }
        this.f11523g = c7889x;
        if (j8 != this.f11524h) {
            this.f11519c.m12885h(i9, j8);
            this.f11524h = j8;
        }
    }

    @Override // p208X0.InterfaceC2754Z
    /* JADX INFO: renamed from: m */
    public void mo12939m() {
        this.f11518b.m12849d();
        this.f11517a.m12824i();
    }

    @Override // p208X0.InterfaceC2754Z
    /* JADX INFO: renamed from: n */
    public void mo12940n(long j8) {
        throw new UnsupportedOperationException();
    }

    @Override // p208X0.InterfaceC2754Z
    /* JADX INFO: renamed from: o */
    public void mo12941o(InterfaceC2754Z.a aVar, Executor executor) {
        this.f11525i = aVar;
        this.f11526j = executor;
    }

    @Override // p208X0.InterfaceC2754Z
    /* JADX INFO: renamed from: p */
    public void mo12942p(InterfaceC2780z interfaceC2780z) {
        this.f11527k = interfaceC2780z;
    }

    @Override // p208X0.InterfaceC2754Z
    /* JADX INFO: renamed from: q */
    public void mo12943q() {
        this.f11519c.m12888l();
    }

    @Override // p208X0.InterfaceC2754Z
    /* JADX INFO: renamed from: r */
    public void mo12944r(int i8) {
        this.f11517a.m12828m(i8);
    }

    @Override // p208X0.InterfaceC2754Z
    /* JADX INFO: renamed from: s */
    public void mo12945s() {
        this.f11522f = null;
        this.f11517a.m12831p(null);
    }

    @Override // p208X0.InterfaceC2754Z
    /* JADX INFO: renamed from: t */
    public void mo12946t(boolean z8) {
        if (z8) {
            this.f11517a.m12827l();
        }
        this.f11518b.m12849d();
        this.f11519c.m12882b();
        this.f11520d.clear();
    }

    @Override // p208X0.InterfaceC2754Z
    /* JADX INFO: renamed from: u */
    public void mo12947u(List list) {
        throw new UnsupportedOperationException();
    }

    @Override // p208X0.InterfaceC2754Z
    /* JADX INFO: renamed from: v */
    public void mo12948v(boolean z8) {
        this.f11517a.m12822f(z8);
    }

    @Override // p208X0.InterfaceC2754Z
    /* JADX INFO: renamed from: w */
    public boolean mo12949w(boolean z8) {
        return this.f11517a.m12821e(z8);
    }

    @Override // p208X0.InterfaceC2754Z
    /* JADX INFO: renamed from: x */
    public void mo12950x(Surface surface, C0120K c0120k) {
        this.f11522f = surface;
        this.f11517a.m12831p(surface);
    }

    @Override // p208X0.InterfaceC2754Z
    /* JADX INFO: renamed from: y */
    public void mo12951y() {
        throw new UnsupportedOperationException();
    }

    @Override // p208X0.InterfaceC2754Z
    /* JADX INFO: renamed from: z */
    public boolean mo12952z(long j8, InterfaceC2754Z.b bVar) {
        this.f11520d.add(bVar);
        this.f11519c.m12884g(j8);
        this.f11526j.execute(new Runnable() { // from class: X0.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f11516n.f11525i.mo12956d();
            }
        });
        return true;
    }

    @Override // p208X0.InterfaceC2754Z
    /* JADX INFO: renamed from: b */
    public void mo12932b() {
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m12978f(Runnable runnable) {
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m12977e(long j8, long j9, C7889x c7889x, MediaFormat mediaFormat) {
    }
}
