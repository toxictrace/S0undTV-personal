package p145Q0;

import p028D0.InterfaceC0279A;
import p082J0.InterfaceC1183A;
import p086J4.AbstractC1315o;
import p086J4.InterfaceC1321u;
import p181U0.InterfaceC2507b;
import p181U0.InterfaceC2518m;
import p446w1.InterfaceC7679t;
import p463y0.C7843A;

/* JADX INFO: renamed from: Q0.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2099v extends AbstractC2058a {

    /* JADX INFO: renamed from: i */
    private final long f9017i;

    /* JADX INFO: renamed from: j */
    private C7843A f9018j;

    @Override // p145Q0.AbstractC2058a
    /* JADX INFO: renamed from: A */
    protected void mo9725A(InterfaceC0279A interfaceC0279A) {
        m9820B(new C2079k0(this.f9017i, true, false, false, null, mo9670g()));
    }

    @Override // p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: a */
    public void mo9632a(InterfaceC2036D interfaceC2036D) {
        ((C2098u) interfaceC2036D).m10031q();
    }

    @Override // p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: g */
    public synchronized C7843A mo9670g() {
        return this.f9018j;
    }

    @Override // p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: n */
    public InterfaceC2036D mo9633n(InterfaceC2039G.b bVar, InterfaceC2507b interfaceC2507b, long j8) {
        C7843A c7843aMo9670g = mo9670g();
        AbstractC1315o.m5662p(c7843aMo9670g.f34189b);
        AbstractC1315o.m5663q(c7843aMo9670g.f34189b.f34285b, "Externally loaded mediaItems require a MIME type.");
        C7843A.h hVar = c7843aMo9670g.f34189b;
        return new C2098u(hVar.f34284a, hVar.f34285b, null);
    }

    @Override // p145Q0.AbstractC2058a, p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: o */
    public synchronized void mo9634o(C7843A c7843a) {
        this.f9018j = c7843a;
    }

    private C2099v(C7843A c7843a, long j8, InterfaceC2096t interfaceC2096t) {
        this.f9018j = c7843a;
        this.f9017i = j8;
    }

    @Override // p145Q0.AbstractC2058a
    /* JADX INFO: renamed from: C */
    protected void mo9626C() {
    }

    @Override // p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: k */
    public void mo9673k() {
    }

    /* JADX INFO: renamed from: Q0.v$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b implements InterfaceC2039G.a {

        /* JADX INFO: renamed from: a */
        private final long f9019a;

        public b(long j8, InterfaceC2096t interfaceC2096t) {
            this.f9019a = j8;
        }

        @Override // p145Q0.InterfaceC2039G.a
        /* JADX INFO: renamed from: a */
        public /* synthetic */ InterfaceC2039G.a mo9678a(InterfaceC7679t.a aVar) {
            return AbstractC2038F.m9665d(this, aVar);
        }

        @Override // p145Q0.InterfaceC2039G.a
        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC2039G.a mo9679b(int i8) {
            return AbstractC2038F.m9663b(this, i8);
        }

        @Override // p145Q0.InterfaceC2039G.a
        /* JADX INFO: renamed from: c */
        public /* synthetic */ InterfaceC2039G.a mo9680c(boolean z8) {
            return AbstractC2038F.m9662a(this, z8);
        }

        @Override // p145Q0.InterfaceC2039G.a
        /* JADX INFO: renamed from: f */
        public /* synthetic */ InterfaceC2039G.a mo9683f(InterfaceC1321u interfaceC1321u) {
            return AbstractC2038F.m9664c(this, interfaceC1321u);
        }

        @Override // p145Q0.InterfaceC2039G.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public C2099v mo9681d(C7843A c7843a) {
            return new C2099v(c7843a, this.f9019a, null);
        }

        @Override // p145Q0.InterfaceC2039G.a
        /* JADX INFO: renamed from: e */
        public InterfaceC2039G.a mo9682e(InterfaceC1183A interfaceC1183A) {
            return this;
        }

        @Override // p145Q0.InterfaceC2039G.a
        /* JADX INFO: renamed from: g */
        public InterfaceC2039G.a mo9684g(InterfaceC2518m interfaceC2518m) {
            return this;
        }
    }
}
