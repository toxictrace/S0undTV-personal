package p044E7;

import p017B7.InterfaceC0206a;
import p035D7.InterfaceC0368d;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: E7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0430a implements InterfaceC0434e, InterfaceC0432c {
    @Override // p044E7.InterfaceC0432c
    /* JADX INFO: renamed from: c */
    public final String mo1943c(InterfaceC0368d interfaceC0368d, int i8) {
        AbstractC6232n.m31003e(interfaceC0368d, "descriptor");
        return mo1947i();
    }

    @Override // p044E7.InterfaceC0434e
    /* JADX INFO: renamed from: e */
    public abstract int mo1944e();

    @Override // p044E7.InterfaceC0432c
    /* JADX INFO: renamed from: f */
    public int mo1945f(InterfaceC0368d interfaceC0368d) {
        return InterfaceC0432c.a.m1970a(this, interfaceC0368d);
    }

    @Override // p044E7.InterfaceC0432c
    /* JADX INFO: renamed from: h */
    public final long mo1946h(InterfaceC0368d interfaceC0368d, int i8) {
        AbstractC6232n.m31003e(interfaceC0368d, "descriptor");
        return mo1949k();
    }

    @Override // p044E7.InterfaceC0434e
    /* JADX INFO: renamed from: i */
    public abstract String mo1947i();

    @Override // p044E7.InterfaceC0434e
    /* JADX INFO: renamed from: j */
    public abstract Object mo1948j(InterfaceC0206a interfaceC0206a);

    @Override // p044E7.InterfaceC0434e
    /* JADX INFO: renamed from: k */
    public abstract long mo1949k();

    @Override // p044E7.InterfaceC0432c
    /* JADX INFO: renamed from: m */
    public final Object mo1950m(InterfaceC0368d interfaceC0368d, int i8, InterfaceC0206a interfaceC0206a, Object obj) {
        AbstractC6232n.m31003e(interfaceC0368d, "descriptor");
        AbstractC6232n.m31003e(interfaceC0206a, "deserializer");
        return (interfaceC0206a.mo758a().mo1625c() || mo1978l()) ? m1954s(interfaceC0206a, obj) : mo1977g();
    }

    @Override // p044E7.InterfaceC0432c
    /* JADX INFO: renamed from: n */
    public final int mo1951n(InterfaceC0368d interfaceC0368d, int i8) {
        AbstractC6232n.m31003e(interfaceC0368d, "descriptor");
        return mo1944e();
    }

    @Override // p044E7.InterfaceC0432c
    /* JADX INFO: renamed from: o */
    public boolean mo1952o() {
        return InterfaceC0432c.a.m1971b(this);
    }

    @Override // p044E7.InterfaceC0432c
    /* JADX INFO: renamed from: q */
    public Object mo1953q(InterfaceC0368d interfaceC0368d, int i8, InterfaceC0206a interfaceC0206a, Object obj) {
        AbstractC6232n.m31003e(interfaceC0368d, "descriptor");
        AbstractC6232n.m31003e(interfaceC0206a, "deserializer");
        return m1954s(interfaceC0206a, obj);
    }

    /* JADX INFO: renamed from: s */
    public Object m1954s(InterfaceC0206a interfaceC0206a, Object obj) {
        AbstractC6232n.m31003e(interfaceC0206a, "deserializer");
        return mo1948j(interfaceC0206a);
    }
}
