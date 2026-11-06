package p160R6;

import java.io.Serializable;
import p295f7.InterfaceC6112a;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: R6.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C2286r implements InterfaceC2275g, Serializable {

    /* JADX INFO: renamed from: n */
    private InterfaceC6112a f9630n;

    /* JADX INFO: renamed from: o */
    private volatile Object f9631o;

    /* JADX INFO: renamed from: p */
    private final Object f9632p;

    public C2286r(InterfaceC6112a interfaceC6112a, Object obj) {
        AbstractC6232n.m31003e(interfaceC6112a, "initializer");
        this.f9630n = interfaceC6112a;
        this.f9631o = C2292x.f9634a;
        this.f9632p = obj == null ? this : obj;
    }

    @Override // p160R6.InterfaceC2275g
    /* JADX INFO: renamed from: a */
    public boolean mo10680a() {
        return this.f9631o != C2292x.f9634a;
    }

    @Override // p160R6.InterfaceC2275g
    public Object getValue() {
        Object objMo1354c;
        Object obj = this.f9631o;
        C2292x c2292x = C2292x.f9634a;
        if (obj != c2292x) {
            return obj;
        }
        synchronized (this.f9632p) {
            objMo1354c = this.f9631o;
            if (objMo1354c == c2292x) {
                InterfaceC6112a interfaceC6112a = this.f9630n;
                AbstractC6232n.m31000b(interfaceC6112a);
                objMo1354c = interfaceC6112a.mo1354c();
                this.f9631o = objMo1354c;
                this.f9630n = null;
            }
        }
        return objMo1354c;
    }

    public String toString() {
        return mo10680a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ C2286r(InterfaceC6112a interfaceC6112a, Object obj, int i8, AbstractC6226h abstractC6226h) {
        this(interfaceC6112a, (i8 & 2) != 0 ? null : obj);
    }
}
