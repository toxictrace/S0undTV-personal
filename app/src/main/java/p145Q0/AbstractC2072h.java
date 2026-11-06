package p145Q0;

import android.os.Handler;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import p010B0.AbstractC0144e0;
import p028D0.InterfaceC0279A;
import p082J0.AbstractC1219o;
import p082J0.C1199Q;
import p082J0.InterfaceC1226v;
import p086J4.AbstractC1315o;
import p463y0.AbstractC7856N;

/* JADX INFO: renamed from: Q0.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2072h extends AbstractC2058a {

    /* JADX INFO: renamed from: i */
    private final HashMap f8885i = new HashMap();

    /* JADX INFO: renamed from: j */
    private Handler f8886j;

    /* JADX INFO: renamed from: Q0.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class a implements InterfaceC2047O, InterfaceC1226v {

        /* JADX INFO: renamed from: n */
        private final Object f8887n;

        /* JADX INFO: renamed from: o */
        private InterfaceC2047O.a f8888o;

        /* JADX INFO: renamed from: p */
        private InterfaceC1226v.a f8889p;

        public a(Object obj) {
            this.f8888o = AbstractC2072h.this.m9824u(null);
            this.f8889p = AbstractC2072h.this.m9822s(null);
            this.f8887n = obj;
        }

        /* JADX INFO: renamed from: a */
        private boolean m9948a(int i8, InterfaceC2039G.b bVar) {
            InterfaceC2039G.b bVarMo9726E;
            if (bVar != null) {
                bVarMo9726E = AbstractC2072h.this.mo9726E(this.f8887n, bVar);
                if (bVarMo9726E == null) {
                    return false;
                }
            } else {
                bVarMo9726E = null;
            }
            int iMo9946G = AbstractC2072h.this.mo9946G(this.f8887n, i8);
            InterfaceC2047O.a aVar = this.f8888o;
            if (aVar.f8633a != iMo9946G || !Objects.equals(aVar.f8634b, bVarMo9726E)) {
                this.f8888o = AbstractC2072h.this.m9823t(iMo9946G, bVarMo9726E);
            }
            InterfaceC1226v.a aVar2 = this.f8889p;
            if (aVar2.f4846a == iMo9946G && Objects.equals(aVar2.f4847b, bVarMo9726E)) {
                return true;
            }
            this.f8889p = AbstractC2072h.this.m9821r(iMo9946G, bVarMo9726E);
            return true;
        }

        /* JADX INFO: renamed from: e */
        private C2034B m9949e(C2034B c2034b, InterfaceC2039G.b bVar) {
            long jMo9945F = AbstractC2072h.this.mo9945F(this.f8887n, c2034b.f8604f, bVar);
            long jMo9945F2 = AbstractC2072h.this.mo9945F(this.f8887n, c2034b.f8605g, bVar);
            return (jMo9945F == c2034b.f8604f && jMo9945F2 == c2034b.f8605g) ? c2034b : new C2034B(c2034b.f8599a, c2034b.f8600b, c2034b.f8601c, c2034b.f8602d, c2034b.f8603e, jMo9945F, jMo9945F2);
        }

        @Override // p145Q0.InterfaceC2047O
        /* JADX INFO: renamed from: G */
        public void mo3871G(int i8, InterfaceC2039G.b bVar, C2102y c2102y, C2034B c2034b, int i9) {
            if (m9948a(i8, bVar)) {
                this.f8888o.m9712w(c2102y, m9949e(c2034b, bVar), i9);
            }
        }

        @Override // p082J0.InterfaceC1226v
        /* JADX INFO: renamed from: R */
        public /* synthetic */ void mo3875R(int i8, InterfaceC2039G.b bVar) {
            AbstractC1219o.m5392a(this, i8, bVar);
        }

        @Override // p145Q0.InterfaceC2047O
        /* JADX INFO: renamed from: W */
        public void mo3877W(int i8, InterfaceC2039G.b bVar, C2102y c2102y, C2034B c2034b, IOException iOException, boolean z8) {
            if (m9948a(i8, bVar)) {
                this.f8888o.m9709t(c2102y, m9949e(c2034b, bVar), iOException, z8);
            }
        }

        @Override // p082J0.InterfaceC1226v
        /* JADX INFO: renamed from: b0 */
        public void mo3878b0(int i8, InterfaceC2039G.b bVar, C1199Q c1199q) {
            if (m9948a(i8, bVar)) {
                this.f8889p.m5400h(c1199q);
            }
        }

        @Override // p145Q0.InterfaceC2047O
        /* JADX INFO: renamed from: c0 */
        public void mo3879c0(int i8, InterfaceC2039G.b bVar, C2102y c2102y, C2034B c2034b) {
            if (m9948a(i8, bVar)) {
                this.f8888o.m9706q(c2102y, m9949e(c2034b, bVar));
            }
        }

        @Override // p082J0.InterfaceC1226v
        /* JADX INFO: renamed from: f0 */
        public void mo3880f0(int i8, InterfaceC2039G.b bVar) {
            if (m9948a(i8, bVar)) {
                this.f8889p.m5402j();
            }
        }

        @Override // p082J0.InterfaceC1226v
        /* JADX INFO: renamed from: i0 */
        public void mo3881i0(int i8, InterfaceC2039G.b bVar, Exception exc) {
            if (m9948a(i8, bVar)) {
                this.f8889p.m5404l(exc);
            }
        }

        @Override // p082J0.InterfaceC1226v
        /* JADX INFO: renamed from: k0 */
        public void mo3882k0(int i8, InterfaceC2039G.b bVar, int i9) {
            if (m9948a(i8, bVar)) {
                this.f8889p.m5403k(i9);
            }
        }

        @Override // p082J0.InterfaceC1226v
        /* JADX INFO: renamed from: l0 */
        public void mo3883l0(int i8, InterfaceC2039G.b bVar) {
            if (m9948a(i8, bVar)) {
                this.f8889p.m5405m();
            }
        }

        @Override // p145Q0.InterfaceC2047O
        /* JADX INFO: renamed from: m0 */
        public void mo3884m0(int i8, InterfaceC2039G.b bVar, C2034B c2034b) {
            if (m9948a(i8, bVar)) {
                this.f8888o.m9700k(m9949e(c2034b, bVar));
            }
        }

        @Override // p145Q0.InterfaceC2047O
        /* JADX INFO: renamed from: n0 */
        public void mo3885n0(int i8, InterfaceC2039G.b bVar, C2034B c2034b) {
            if (m9948a(i8, bVar)) {
                this.f8888o.m9715z(m9949e(c2034b, bVar));
            }
        }

        @Override // p145Q0.InterfaceC2047O
        /* JADX INFO: renamed from: o0 */
        public void mo3886o0(int i8, InterfaceC2039G.b bVar, C2102y c2102y, C2034B c2034b) {
            if (m9948a(i8, bVar)) {
                this.f8888o.m9703n(c2102y, m9949e(c2034b, bVar));
            }
        }

        @Override // p082J0.InterfaceC1226v
        /* JADX INFO: renamed from: r0 */
        public void mo3887r0(int i8, InterfaceC2039G.b bVar) {
            if (m9948a(i8, bVar)) {
                this.f8889p.m5401i();
            }
        }
    }

    /* JADX INFO: renamed from: Q0.h$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC2039G f8891a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC2039G.c f8892b;

        /* JADX INFO: renamed from: c */
        public final a f8893c;

        public b(InterfaceC2039G interfaceC2039G, InterfaceC2039G.c cVar, a aVar) {
            this.f8891a = interfaceC2039G;
            this.f8892b = cVar;
            this.f8893c = aVar;
        }
    }

    protected AbstractC2072h() {
    }

    @Override // p145Q0.AbstractC2058a
    /* JADX INFO: renamed from: A */
    protected void mo9725A(InterfaceC0279A interfaceC0279A) {
        this.f8886j = AbstractC0144e0.m318A();
    }

    @Override // p145Q0.AbstractC2058a
    /* JADX INFO: renamed from: C */
    protected void mo9626C() {
        for (b bVar : this.f8885i.values()) {
            bVar.f8891a.mo9669f(bVar.f8892b);
            bVar.f8891a.mo9672j(bVar.f8893c);
            bVar.f8891a.mo9666b(bVar.f8893c);
        }
        this.f8885i.clear();
    }

    /* JADX INFO: renamed from: E */
    protected abstract InterfaceC2039G.b mo9726E(Object obj, InterfaceC2039G.b bVar);

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: H */
    public abstract void mo9727H(Object obj, InterfaceC2039G interfaceC2039G, AbstractC7856N abstractC7856N);

    /* JADX INFO: renamed from: I */
    protected final void m9947I(final Object obj, InterfaceC2039G interfaceC2039G) {
        AbstractC1315o.m5650d(!this.f8885i.containsKey(obj));
        InterfaceC2039G.c cVar = new InterfaceC2039G.c() { // from class: Q0.g
            @Override // p145Q0.InterfaceC2039G.c
            /* JADX INFO: renamed from: a */
            public final void mo9688a(InterfaceC2039G interfaceC2039G2, AbstractC7856N abstractC7856N) {
                this.f8883a.mo9727H(obj, interfaceC2039G2, abstractC7856N);
            }
        };
        a aVar = new a(obj);
        this.f8885i.put(obj, new b(interfaceC2039G, cVar, aVar));
        interfaceC2039G.mo9667d((Handler) AbstractC1315o.m5662p(this.f8886j), aVar);
        interfaceC2039G.mo9668e((Handler) AbstractC1315o.m5662p(this.f8886j), aVar);
        interfaceC2039G.mo9677q(cVar, m9828y(), m9827x());
        if (m9829z()) {
            return;
        }
        interfaceC2039G.mo9671h(cVar);
    }

    @Override // p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: k */
    public void mo9673k() {
        Iterator it = this.f8885i.values().iterator();
        while (it.hasNext()) {
            ((b) it.next()).f8891a.mo9673k();
        }
    }

    @Override // p145Q0.AbstractC2058a
    /* JADX INFO: renamed from: v */
    protected void mo9825v() {
        for (b bVar : this.f8885i.values()) {
            bVar.f8891a.mo9671h(bVar.f8892b);
        }
    }

    @Override // p145Q0.AbstractC2058a
    /* JADX INFO: renamed from: w */
    protected void mo9826w() {
        for (b bVar : this.f8885i.values()) {
            bVar.f8891a.mo9676p(bVar.f8892b);
        }
    }

    /* JADX INFO: renamed from: G */
    protected int mo9946G(Object obj, int i8) {
        return i8;
    }

    /* JADX INFO: renamed from: F */
    protected long mo9945F(Object obj, long j8, InterfaceC2039G.b bVar) {
        return j8;
    }
}
