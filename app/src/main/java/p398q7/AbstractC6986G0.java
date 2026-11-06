package p398q7;

import p305g7.AbstractC6232n;
import p443v7.C7645p;

/* JADX INFO: renamed from: q7.G0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6986G0 extends C7645p implements InterfaceC7046h0, InterfaceC7079x0 {

    /* JADX INFO: renamed from: q */
    public C6988H0 f30669q;

    @Override // p398q7.InterfaceC7079x0
    /* JADX INFO: renamed from: a */
    public boolean mo33084a() {
        return true;
    }

    @Override // p398q7.InterfaceC7079x0
    /* JADX INFO: renamed from: b */
    public C6998M0 mo33085b() {
        return null;
    }

    @Override // p398q7.InterfaceC7046h0
    /* JADX INFO: renamed from: j */
    public void mo13619j() {
        m33086v().m33143x0(this);
    }

    @Override // p443v7.C7645p
    public String toString() {
        return AbstractC7010T.m33204a(this) + '@' + AbstractC7010T.m33205b(this) + "[job@" + AbstractC7010T.m33205b(m33086v()) + ']';
    }

    /* JADX INFO: renamed from: v */
    public final C6988H0 m33086v() {
        C6988H0 c6988h0 = this.f30669q;
        if (c6988h0 != null) {
            return c6988h0;
        }
        AbstractC6232n.m31013o("job");
        return null;
    }

    /* JADX INFO: renamed from: w */
    public abstract boolean mo33039w();

    /* JADX INFO: renamed from: x */
    public abstract void mo33040x(Throwable th);

    /* JADX INFO: renamed from: y */
    public final void m33087y(C6988H0 c6988h0) {
        this.f30669q = c6988h0;
    }
}
