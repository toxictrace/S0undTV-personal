package androidx.lifecycle;

import p209X1.C2786f;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: androidx.lifecycle.K */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3786K implements InterfaceC3818o, AutoCloseable {

    /* JADX INFO: renamed from: n */
    private final String f17230n;

    /* JADX INFO: renamed from: o */
    private final C3784I f17231o;

    /* JADX INFO: renamed from: p */
    private boolean f17232p;

    public C3786K(String str, C3784I c3784i) {
        AbstractC6232n.m31003e(str, "key");
        AbstractC6232n.m31003e(c3784i, "handle");
        this.f17230n = str;
        this.f17231o = c3784i;
    }

    @Override // androidx.lifecycle.InterfaceC3818o
    /* JADX INFO: renamed from: c */
    public void mo13172c(InterfaceC3820q interfaceC3820q, AbstractC3816m.a aVar) {
        AbstractC6232n.m31003e(interfaceC3820q, "source");
        AbstractC6232n.m31003e(aVar, "event");
        if (aVar == AbstractC3816m.a.ON_DESTROY) {
            this.f17232p = false;
            interfaceC3820q.mo14807s().mo19019c(this);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m18930m(C2786f c2786f, AbstractC3816m abstractC3816m) {
        AbstractC6232n.m31003e(c2786f, "registry");
        AbstractC6232n.m31003e(abstractC3816m, "lifecycle");
        if (this.f17232p) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f17232p = true;
        abstractC3816m.mo19017a(this);
        c2786f.m13186c(this.f17230n, this.f17231o.m18928a());
    }

    /* JADX INFO: renamed from: n */
    public final C3784I m18931n() {
        return this.f17231o;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m18932r() {
        return this.f17232p;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
    }
}
