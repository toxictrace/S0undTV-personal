package p145Q0;

import android.os.Handler;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
import p010B0.AbstractC0144e0;
import p010B0.InterfaceC0157l;
import p086J4.AbstractC1315o;
import p463y0.C7889x;

/* JADX INFO: renamed from: Q0.O */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2047O {

    /* JADX INFO: renamed from: Q0.O$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f8633a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC2039G.b f8634b;

        /* JADX INFO: renamed from: c */
        private final CopyOnWriteArrayList f8635c;

        /* JADX INFO: renamed from: Q0.O$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        private static final class C8050a {

            /* JADX INFO: renamed from: a */
            public Handler f8636a;

            /* JADX INFO: renamed from: b */
            public InterfaceC2047O f8637b;

            public C8050a(Handler handler, InterfaceC2047O interfaceC2047O) {
                this.f8636a = handler;
                this.f8637b = interfaceC2047O;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        /* JADX INFO: renamed from: A */
        public a m9696A(int i8, InterfaceC2039G.b bVar) {
            return new a(this.f8635c, i8, bVar);
        }

        /* JADX INFO: renamed from: h */
        public void m9697h(Handler handler, InterfaceC2047O interfaceC2047O) {
            AbstractC1315o.m5662p(handler);
            AbstractC1315o.m5662p(interfaceC2047O);
            this.f8635c.add(new C8050a(handler, interfaceC2047O));
        }

        /* JADX INFO: renamed from: i */
        public void m9698i(final InterfaceC0157l interfaceC0157l) {
            for (C8050a c8050a : this.f8635c) {
                final InterfaceC2047O interfaceC2047O = c8050a.f8637b;
                AbstractC0144e0.m395h1(c8050a.f8636a, new Runnable() { // from class: Q0.N
                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC0157l.accept(interfaceC2047O);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: j */
        public void m9699j(int i8, C7889x c7889x, int i9, Object obj, long j8) {
            m9700k(new C2034B(1, i8, c7889x, i9, obj, AbstractC0144e0.m323B1(j8), -9223372036854775807L));
        }

        /* JADX INFO: renamed from: k */
        public void m9700k(final C2034B c2034b) {
            m9698i(new InterfaceC0157l() { // from class: Q0.L
                @Override // p010B0.InterfaceC0157l
                public final void accept(Object obj) {
                    InterfaceC2047O.a aVar = this.f8626a;
                    ((InterfaceC2047O) obj).mo3884m0(aVar.f8633a, aVar.f8634b, c2034b);
                }
            });
        }

        /* JADX INFO: renamed from: l */
        public void m9701l(C2102y c2102y, int i8) {
            m9702m(c2102y, i8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        /* JADX INFO: renamed from: m */
        public void m9702m(C2102y c2102y, int i8, int i9, C7889x c7889x, int i10, Object obj, long j8, long j9) {
            m9703n(c2102y, new C2034B(i8, i9, c7889x, i10, obj, AbstractC0144e0.m323B1(j8), AbstractC0144e0.m323B1(j9)));
        }

        /* JADX INFO: renamed from: n */
        public void m9703n(final C2102y c2102y, final C2034B c2034b) {
            m9698i(new InterfaceC0157l() { // from class: Q0.K
                @Override // p010B0.InterfaceC0157l
                public final void accept(Object obj) {
                    InterfaceC2047O.a aVar = this.f8623a;
                    ((InterfaceC2047O) obj).mo3886o0(aVar.f8633a, aVar.f8634b, c2102y, c2034b);
                }
            });
        }

        /* JADX INFO: renamed from: o */
        public void m9704o(C2102y c2102y, int i8) {
            m9705p(c2102y, i8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        /* JADX INFO: renamed from: p */
        public void m9705p(C2102y c2102y, int i8, int i9, C7889x c7889x, int i10, Object obj, long j8, long j9) {
            m9706q(c2102y, new C2034B(i8, i9, c7889x, i10, obj, AbstractC0144e0.m323B1(j8), AbstractC0144e0.m323B1(j9)));
        }

        /* JADX INFO: renamed from: q */
        public void m9706q(final C2102y c2102y, final C2034B c2034b) {
            m9698i(new InterfaceC0157l() { // from class: Q0.I
                @Override // p010B0.InterfaceC0157l
                public final void accept(Object obj) {
                    InterfaceC2047O.a aVar = this.f8615a;
                    ((InterfaceC2047O) obj).mo3879c0(aVar.f8633a, aVar.f8634b, c2102y, c2034b);
                }
            });
        }

        /* JADX INFO: renamed from: r */
        public void m9707r(C2102y c2102y, int i8, int i9, C7889x c7889x, int i10, Object obj, long j8, long j9, IOException iOException, boolean z8) {
            m9709t(c2102y, new C2034B(i8, i9, c7889x, i10, obj, AbstractC0144e0.m323B1(j8), AbstractC0144e0.m323B1(j9)), iOException, z8);
        }

        /* JADX INFO: renamed from: s */
        public void m9708s(C2102y c2102y, int i8, IOException iOException, boolean z8) {
            m9707r(c2102y, i8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z8);
        }

        /* JADX INFO: renamed from: t */
        public void m9709t(final C2102y c2102y, final C2034B c2034b, final IOException iOException, final boolean z8) {
            m9698i(new InterfaceC0157l() { // from class: Q0.J
                @Override // p010B0.InterfaceC0157l
                public final void accept(Object obj) {
                    InterfaceC2047O.a aVar = this.f8618a;
                    ((InterfaceC2047O) obj).mo3877W(aVar.f8633a, aVar.f8634b, c2102y, c2034b, iOException, z8);
                }
            });
        }

        /* JADX INFO: renamed from: u */
        public void m9710u(C2102y c2102y, int i8, int i9) {
            m9711v(c2102y, i8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i9);
        }

        /* JADX INFO: renamed from: v */
        public void m9711v(C2102y c2102y, int i8, int i9, C7889x c7889x, int i10, Object obj, long j8, long j9, int i11) {
            m9712w(c2102y, new C2034B(i8, i9, c7889x, i10, obj, AbstractC0144e0.m323B1(j8), AbstractC0144e0.m323B1(j9)), i11);
        }

        /* JADX INFO: renamed from: w */
        public void m9712w(final C2102y c2102y, final C2034B c2034b, final int i8) {
            m9698i(new InterfaceC0157l() { // from class: Q0.H
                @Override // p010B0.InterfaceC0157l
                public final void accept(Object obj) {
                    InterfaceC2047O.a aVar = this.f8611a;
                    ((InterfaceC2047O) obj).mo3871G(aVar.f8633a, aVar.f8634b, c2102y, c2034b, i8);
                }
            });
        }

        /* JADX INFO: renamed from: x */
        public void m9713x(InterfaceC2047O interfaceC2047O) {
            for (C8050a c8050a : this.f8635c) {
                if (c8050a.f8637b == interfaceC2047O) {
                    this.f8635c.remove(c8050a);
                }
            }
        }

        /* JADX INFO: renamed from: y */
        public void m9714y(int i8, long j8, long j9) {
            m9715z(new C2034B(1, i8, null, 3, null, AbstractC0144e0.m323B1(j8), AbstractC0144e0.m323B1(j9)));
        }

        /* JADX INFO: renamed from: z */
        public void m9715z(final C2034B c2034b) {
            final InterfaceC2039G.b bVar = (InterfaceC2039G.b) AbstractC1315o.m5662p(this.f8634b);
            m9698i(new InterfaceC0157l() { // from class: Q0.M
                @Override // p010B0.InterfaceC0157l
                public final void accept(Object obj) {
                    InterfaceC2047O interfaceC2047O = (InterfaceC2047O) obj;
                    interfaceC2047O.mo3885n0(this.f8628a.f8633a, bVar, c2034b);
                }
            });
        }

        private a(CopyOnWriteArrayList copyOnWriteArrayList, int i8, InterfaceC2039G.b bVar) {
            this.f8635c = copyOnWriteArrayList;
            this.f8633a = i8;
            this.f8634b = bVar;
        }
    }

    /* JADX INFO: renamed from: G */
    void mo3871G(int i8, InterfaceC2039G.b bVar, C2102y c2102y, C2034B c2034b, int i9);

    /* JADX INFO: renamed from: W */
    void mo3877W(int i8, InterfaceC2039G.b bVar, C2102y c2102y, C2034B c2034b, IOException iOException, boolean z8);

    /* JADX INFO: renamed from: c0 */
    void mo3879c0(int i8, InterfaceC2039G.b bVar, C2102y c2102y, C2034B c2034b);

    /* JADX INFO: renamed from: m0 */
    void mo3884m0(int i8, InterfaceC2039G.b bVar, C2034B c2034b);

    /* JADX INFO: renamed from: n0 */
    void mo3885n0(int i8, InterfaceC2039G.b bVar, C2034B c2034b);

    /* JADX INFO: renamed from: o0 */
    void mo3886o0(int i8, InterfaceC2039G.b bVar, C2102y c2102y, C2034B c2034b);
}
