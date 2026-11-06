package p160R6;

import java.io.Serializable;
import p295f7.InterfaceC6112a;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: R6.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2268B implements InterfaceC2275g, Serializable {

    /* JADX INFO: renamed from: n */
    private InterfaceC6112a f9605n;

    /* JADX INFO: renamed from: o */
    private Object f9606o;

    public C2268B(InterfaceC6112a interfaceC6112a) {
        AbstractC6232n.m31003e(interfaceC6112a, "initializer");
        this.f9605n = interfaceC6112a;
        this.f9606o = C2292x.f9634a;
    }

    @Override // p160R6.InterfaceC2275g
    /* JADX INFO: renamed from: a */
    public boolean mo10680a() {
        return this.f9606o != C2292x.f9634a;
    }

    @Override // p160R6.InterfaceC2275g
    public Object getValue() {
        if (this.f9606o == C2292x.f9634a) {
            InterfaceC6112a interfaceC6112a = this.f9605n;
            AbstractC6232n.m31000b(interfaceC6112a);
            this.f9606o = interfaceC6112a.mo1354c();
            this.f9605n = null;
        }
        return this.f9606o;
    }

    public String toString() {
        return mo10680a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
