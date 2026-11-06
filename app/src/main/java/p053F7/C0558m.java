package p053F7;

import p017B7.InterfaceC0207b;
import p035D7.InterfaceC0368d;
import p044E7.InterfaceC0434e;
import p044E7.InterfaceC0435f;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: F7.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0558m implements InterfaceC0207b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0207b f2384a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC0368d f2385b;

    public C0558m(InterfaceC0207b interfaceC0207b) {
        AbstractC6232n.m31003e(interfaceC0207b, "serializer");
        this.f2384a = interfaceC0207b;
        this.f2385b = new C0569x(interfaceC0207b.mo758a());
    }

    @Override // p017B7.InterfaceC0207b, p017B7.InterfaceC0210e, p017B7.InterfaceC0206a
    /* JADX INFO: renamed from: a */
    public InterfaceC0368d mo758a() {
        return this.f2385b;
    }

    @Override // p017B7.InterfaceC0210e
    /* JADX INFO: renamed from: b */
    public void mo761b(InterfaceC0435f interfaceC0435f, Object obj) {
        AbstractC6232n.m31003e(interfaceC0435f, "encoder");
        if (obj == null) {
            interfaceC0435f.mo1981c();
        } else {
            interfaceC0435f.mo1957i();
            interfaceC0435f.mo1962o(this.f2384a, obj);
        }
    }

    @Override // p017B7.InterfaceC0206a
    /* JADX INFO: renamed from: c */
    public Object mo759c(InterfaceC0434e interfaceC0434e) {
        AbstractC6232n.m31003e(interfaceC0434e, "decoder");
        return interfaceC0434e.mo1978l() ? interfaceC0434e.mo1948j(this.f2384a) : interfaceC0434e.mo1977g();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C0558m.class == obj.getClass() && AbstractC6232n.m30999a(this.f2384a, ((C0558m) obj).f2384a);
    }

    public int hashCode() {
        return this.f2384a.hashCode();
    }
}
