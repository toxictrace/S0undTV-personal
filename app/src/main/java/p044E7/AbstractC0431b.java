package p044E7;

import p017B7.InterfaceC0210e;
import p035D7.InterfaceC0368d;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: E7.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0431b implements InterfaceC0435f, InterfaceC0433d {
    @Override // p044E7.InterfaceC0435f
    /* JADX INFO: renamed from: d */
    public InterfaceC0433d mo1955d(InterfaceC0368d interfaceC0368d, int i8) {
        return InterfaceC0435f.a.m1984a(this, interfaceC0368d, i8);
    }

    @Override // p044E7.InterfaceC0433d
    /* JADX INFO: renamed from: h */
    public void mo1956h(InterfaceC0368d interfaceC0368d, int i8, InterfaceC0210e interfaceC0210e, Object obj) {
        AbstractC6232n.m31003e(interfaceC0368d, "descriptor");
        AbstractC6232n.m31003e(interfaceC0210e, "serializer");
        if (mo1966s(interfaceC0368d, i8)) {
            m1967t(interfaceC0210e, obj);
        }
    }

    @Override // p044E7.InterfaceC0435f
    /* JADX INFO: renamed from: i */
    public void mo1957i() {
        InterfaceC0435f.a.m1985b(this);
    }

    @Override // p044E7.InterfaceC0433d
    /* JADX INFO: renamed from: j */
    public final void mo1958j(InterfaceC0368d interfaceC0368d, int i8, long j8) {
        AbstractC6232n.m31003e(interfaceC0368d, "descriptor");
        if (mo1966s(interfaceC0368d, i8)) {
            mo1963p(j8);
        }
    }

    @Override // p044E7.InterfaceC0433d
    /* JADX INFO: renamed from: k */
    public final void mo1959k(InterfaceC0368d interfaceC0368d, int i8, int i9) {
        AbstractC6232n.m31003e(interfaceC0368d, "descriptor");
        if (mo1966s(interfaceC0368d, i8)) {
            mo1961n(i9);
        }
    }

    @Override // p044E7.InterfaceC0433d
    /* JADX INFO: renamed from: l */
    public void mo1960l(InterfaceC0368d interfaceC0368d, int i8, InterfaceC0210e interfaceC0210e, Object obj) {
        AbstractC6232n.m31003e(interfaceC0368d, "descriptor");
        AbstractC6232n.m31003e(interfaceC0210e, "serializer");
        if (mo1966s(interfaceC0368d, i8)) {
            mo1962o(interfaceC0210e, obj);
        }
    }

    @Override // p044E7.InterfaceC0435f
    /* JADX INFO: renamed from: n */
    public abstract void mo1961n(int i8);

    @Override // p044E7.InterfaceC0435f
    /* JADX INFO: renamed from: o */
    public abstract void mo1962o(InterfaceC0210e interfaceC0210e, Object obj);

    @Override // p044E7.InterfaceC0435f
    /* JADX INFO: renamed from: p */
    public abstract void mo1963p(long j8);

    @Override // p044E7.InterfaceC0433d
    /* JADX INFO: renamed from: q */
    public final void mo1964q(InterfaceC0368d interfaceC0368d, int i8, String str) {
        AbstractC6232n.m31003e(interfaceC0368d, "descriptor");
        AbstractC6232n.m31003e(str, "value");
        if (mo1966s(interfaceC0368d, i8)) {
            mo1965r(str);
        }
    }

    @Override // p044E7.InterfaceC0435f
    /* JADX INFO: renamed from: r */
    public abstract void mo1965r(String str);

    /* JADX INFO: renamed from: s */
    public abstract boolean mo1966s(InterfaceC0368d interfaceC0368d, int i8);

    /* JADX INFO: renamed from: t */
    public void m1967t(InterfaceC0210e interfaceC0210e, Object obj) {
        InterfaceC0435f.a.m1986c(this, interfaceC0210e, obj);
    }
}
