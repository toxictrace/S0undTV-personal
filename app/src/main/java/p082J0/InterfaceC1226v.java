package p082J0;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;
import p145Q0.InterfaceC2039G;

/* JADX INFO: renamed from: J0.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1226v {

    /* JADX INFO: renamed from: J0.v$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f4846a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC2039G.b f4847b;

        /* JADX INFO: renamed from: c */
        private final CopyOnWriteArrayList f4848c;

        /* JADX INFO: renamed from: J0.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        private static final class C8029a {

            /* JADX INFO: renamed from: a */
            public Handler f4849a;

            /* JADX INFO: renamed from: b */
            public InterfaceC1226v f4850b;

            public C8029a(Handler handler, InterfaceC1226v interfaceC1226v) {
                this.f4849a = handler;
                this.f4850b = interfaceC1226v;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        /* JADX INFO: renamed from: f */
        public static /* synthetic */ void m5398f(a aVar, InterfaceC1226v interfaceC1226v, C1199Q c1199q) {
            interfaceC1226v.mo3875R(aVar.f4846a, aVar.f4847b);
            interfaceC1226v.mo3878b0(aVar.f4846a, aVar.f4847b, c1199q);
        }

        /* JADX INFO: renamed from: g */
        public void m5399g(Handler handler, InterfaceC1226v interfaceC1226v) {
            AbstractC1315o.m5662p(handler);
            AbstractC1315o.m5662p(interfaceC1226v);
            this.f4848c.add(new C8029a(handler, interfaceC1226v));
        }

        /* JADX INFO: renamed from: h */
        public void m5400h(final C1199Q c1199q) {
            for (C8029a c8029a : this.f4848c) {
                final InterfaceC1226v interfaceC1226v = c8029a.f4850b;
                AbstractC0144e0.m395h1(c8029a.f4849a, new Runnable() { // from class: J0.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1226v.a.m5398f(this.f4843n, interfaceC1226v, c1199q);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: i */
        public void m5401i() {
            for (C8029a c8029a : this.f4848c) {
                final InterfaceC1226v interfaceC1226v = c8029a.f4850b;
                AbstractC0144e0.m395h1(c8029a.f4849a, new Runnable() { // from class: J0.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1226v.a aVar = this.f4839n;
                        interfaceC1226v.mo3887r0(aVar.f4846a, aVar.f4847b);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: j */
        public void m5402j() {
            for (C8029a c8029a : this.f4848c) {
                final InterfaceC1226v interfaceC1226v = c8029a.f4850b;
                AbstractC0144e0.m395h1(c8029a.f4849a, new Runnable() { // from class: J0.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1226v.a aVar = this.f4841n;
                        interfaceC1226v.mo3880f0(aVar.f4846a, aVar.f4847b);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: k */
        public void m5403k(final int i8) {
            for (C8029a c8029a : this.f4848c) {
                final InterfaceC1226v interfaceC1226v = c8029a.f4850b;
                AbstractC0144e0.m395h1(c8029a.f4849a, new Runnable() { // from class: J0.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1226v.a aVar = this.f4834n;
                        interfaceC1226v.mo3882k0(aVar.f4846a, aVar.f4847b, i8);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: l */
        public void m5404l(final Exception exc) {
            for (C8029a c8029a : this.f4848c) {
                final InterfaceC1226v interfaceC1226v = c8029a.f4850b;
                AbstractC0144e0.m395h1(c8029a.f4849a, new Runnable() { // from class: J0.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1226v.a aVar = this.f4831n;
                        interfaceC1226v.mo3881i0(aVar.f4846a, aVar.f4847b, exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: m */
        public void m5405m() {
            for (C8029a c8029a : this.f4848c) {
                final InterfaceC1226v interfaceC1226v = c8029a.f4850b;
                AbstractC0144e0.m395h1(c8029a.f4849a, new Runnable() { // from class: J0.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1226v.a aVar = this.f4837n;
                        interfaceC1226v.mo3883l0(aVar.f4846a, aVar.f4847b);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: n */
        public void m5406n(InterfaceC1226v interfaceC1226v) {
            for (C8029a c8029a : this.f4848c) {
                if (c8029a.f4850b == interfaceC1226v) {
                    this.f4848c.remove(c8029a);
                }
            }
        }

        /* JADX INFO: renamed from: o */
        public a m5407o(int i8, InterfaceC2039G.b bVar) {
            return new a(this.f4848c, i8, bVar);
        }

        private a(CopyOnWriteArrayList copyOnWriteArrayList, int i8, InterfaceC2039G.b bVar) {
            this.f4848c = copyOnWriteArrayList;
            this.f4846a = i8;
            this.f4847b = bVar;
        }
    }

    /* JADX INFO: renamed from: R */
    void mo3875R(int i8, InterfaceC2039G.b bVar);

    /* JADX INFO: renamed from: b0 */
    void mo3878b0(int i8, InterfaceC2039G.b bVar, C1199Q c1199q);

    /* JADX INFO: renamed from: f0 */
    void mo3880f0(int i8, InterfaceC2039G.b bVar);

    /* JADX INFO: renamed from: i0 */
    void mo3881i0(int i8, InterfaceC2039G.b bVar, Exception exc);

    /* JADX INFO: renamed from: k0 */
    void mo3882k0(int i8, InterfaceC2039G.b bVar, int i9);

    /* JADX INFO: renamed from: l0 */
    void mo3883l0(int i8, InterfaceC2039G.b bVar);

    /* JADX INFO: renamed from: r0 */
    void mo3887r0(int i8, InterfaceC2039G.b bVar);
}
