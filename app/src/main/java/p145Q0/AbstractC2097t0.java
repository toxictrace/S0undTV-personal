package p145Q0;

import p028D0.InterfaceC0279A;
import p181U0.InterfaceC2507b;
import p463y0.AbstractC7856N;
import p463y0.C7843A;

/* JADX INFO: renamed from: Q0.t0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2097t0 extends AbstractC2072h {

    /* JADX INFO: renamed from: l */
    private static final Void f9006l = null;

    /* JADX INFO: renamed from: k */
    protected final InterfaceC2039G f9007k;

    protected AbstractC2097t0(InterfaceC2039G interfaceC2039G) {
        this.f9007k = interfaceC2039G;
    }

    @Override // p145Q0.AbstractC2072h, p145Q0.AbstractC2058a
    /* JADX INFO: renamed from: A */
    protected final void mo9725A(InterfaceC0279A interfaceC0279A) {
        super.mo9725A(interfaceC0279A);
        mo9629S();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p145Q0.AbstractC2072h
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final InterfaceC2039G.b mo9726E(Void r8, InterfaceC2039G.b bVar) {
        return mo9627J(bVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p145Q0.AbstractC2072h
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final long mo9945F(Void r8, long j8, InterfaceC2039G.b bVar) {
        return m10021L(j8, bVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p145Q0.AbstractC2072h
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public final int mo9946G(Void r8, int i8) {
        return m10023N(i8);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p145Q0.AbstractC2072h
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public final void mo9727H(Void r8, InterfaceC2039G interfaceC2039G, AbstractC7856N abstractC7856N) {
        mo9628Q(abstractC7856N);
    }

    /* JADX INFO: renamed from: Q */
    protected abstract void mo9628Q(AbstractC7856N abstractC7856N);

    /* JADX INFO: renamed from: R */
    protected final void m10026R() {
        m9947I(f9006l, this.f9007k);
    }

    /* JADX INFO: renamed from: S */
    protected void mo9629S() {
        m10026R();
    }

    @Override // p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: a */
    public void mo9632a(InterfaceC2036D interfaceC2036D) {
        this.f9007k.mo9632a(interfaceC2036D);
    }

    @Override // p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: g */
    public C7843A mo9670g() {
        return this.f9007k.mo9670g();
    }

    @Override // p145Q0.AbstractC2058a, p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: l */
    public boolean mo9674l() {
        return this.f9007k.mo9674l();
    }

    @Override // p145Q0.AbstractC2058a, p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: m */
    public AbstractC7856N mo9675m() {
        return this.f9007k.mo9675m();
    }

    @Override // p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: n */
    public InterfaceC2036D mo9633n(InterfaceC2039G.b bVar, InterfaceC2507b interfaceC2507b, long j8) {
        return this.f9007k.mo9633n(bVar, interfaceC2507b, j8);
    }

    @Override // p145Q0.AbstractC2058a, p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: o */
    public void mo9634o(C7843A c7843a) {
        this.f9007k.mo9634o(c7843a);
    }

    /* JADX INFO: renamed from: J */
    protected InterfaceC2039G.b mo9627J(InterfaceC2039G.b bVar) {
        return bVar;
    }

    /* JADX INFO: renamed from: N */
    protected int m10023N(int i8) {
        return i8;
    }

    /* JADX INFO: renamed from: L */
    protected long m10021L(long j8, InterfaceC2039G.b bVar) {
        return j8;
    }
}
