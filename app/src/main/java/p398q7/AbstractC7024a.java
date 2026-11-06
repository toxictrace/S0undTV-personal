package p398q7;

import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p295f7.InterfaceC6127p;

/* JADX INFO: renamed from: q7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7024a extends C6988H0 implements InterfaceC6976B0, InterfaceC2717e, InterfaceC7001O {

    /* JADX INFO: renamed from: p */
    private final InterfaceC2721i f30714p;

    public AbstractC7024a(InterfaceC2721i interfaceC2721i, boolean z8, boolean z9) {
        super(z9);
        if (z8) {
            m33134h0((InterfaceC6976B0) interfaceC2721i.mo10367c(InterfaceC6976B0.f30661l));
        }
        this.f30714p = interfaceC2721i.mo10364W0(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p398q7.C6988H0
    /* JADX INFO: renamed from: I */
    public String mo33124I() {
        return AbstractC7010T.m33204a(this) + " was cancelled";
    }

    /* JADX INFO: renamed from: Q0 */
    protected void mo33237Q0(Object obj) {
        mo33117A(obj);
    }

    /* JADX INFO: renamed from: U0 */
    public final void m33240U0(EnumC7005Q enumC7005Q, Object obj, InterfaceC6127p interfaceC6127p) {
        enumC7005Q.m33202f(interfaceC6127p, obj, this);
    }

    @Override // p398q7.C6988H0, p398q7.InterfaceC6976B0
    /* JADX INFO: renamed from: a */
    public boolean mo33048a() {
        return super.mo33048a();
    }

    @Override // p398q7.C6988H0
    /* JADX INFO: renamed from: g0 */
    public final void mo33133g0(Throwable th) {
        AbstractC6997M.m33191a(this.f30714p, th);
    }

    @Override // p205W6.InterfaceC2717e
    public final InterfaceC2721i getContext() {
        return this.f30714p;
    }

    @Override // p398q7.InterfaceC7001O
    /* JADX INFO: renamed from: h */
    public InterfaceC2721i mo33193h() {
        return this.f30714p;
    }

    @Override // p398q7.C6988H0
    /* JADX INFO: renamed from: o0 */
    public String mo33139o0() {
        String strM33167g = AbstractC6989I.m33167g(this.f30714p);
        if (strM33167g == null) {
            return super.mo33139o0();
        }
        return '\"' + strM33167g + "\":" + super.mo33139o0();
    }

    @Override // p205W6.InterfaceC2717e
    public final void resumeWith(Object obj) {
        Object objM33138n0 = m33138n0(AbstractC6981E.m33065b(obj));
        if (objM33138n0 == AbstractC6990I0.f30682b) {
            return;
        }
        mo33237Q0(objM33138n0);
    }

    @Override // p398q7.C6988H0
    /* JADX INFO: renamed from: t0 */
    protected final void mo33141t0(Object obj) {
        if (!(obj instanceof C6977C)) {
            mo33239T0(obj);
        } else {
            C6977C c6977c = (C6977C) obj;
            mo33238R0(c6977c.f30664a, c6977c.m33058a());
        }
    }

    /* JADX INFO: renamed from: T0 */
    protected void mo33239T0(Object obj) {
    }

    /* JADX INFO: renamed from: R0 */
    protected void mo33238R0(Throwable th, boolean z8) {
    }
}
