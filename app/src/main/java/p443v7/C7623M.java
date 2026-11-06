package p443v7;

import p205W6.C2722j;
import p205W6.InterfaceC2721i;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;
import p398q7.InterfaceC7017W0;

/* JADX INFO: renamed from: v7.M */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7623M implements InterfaceC7017W0 {

    /* JADX INFO: renamed from: n */
    private final Object f32857n;

    /* JADX INFO: renamed from: o */
    private final ThreadLocal f32858o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC2721i.c f32859p;

    public C7623M(Object obj, ThreadLocal threadLocal) {
        this.f32857n = obj;
        this.f32858o = threadLocal;
        this.f32859p = new C7624N(threadLocal);
    }

    @Override // p398q7.InterfaceC7017W0
    /* JADX INFO: renamed from: L0 */
    public void mo33223L0(InterfaceC2721i interfaceC2721i, Object obj) {
        this.f32858o.set(obj);
    }

    @Override // p205W6.InterfaceC2721i
    /* JADX INFO: renamed from: W0 */
    public InterfaceC2721i mo10364W0(InterfaceC2721i interfaceC2721i) {
        return InterfaceC7017W0.a.m33226b(this, interfaceC2721i);
    }

    @Override // p205W6.InterfaceC2721i
    /* JADX INFO: renamed from: X */
    public Object mo10365X(Object obj, InterfaceC6127p interfaceC6127p) {
        return InterfaceC7017W0.a.m33225a(this, obj, interfaceC6127p);
    }

    @Override // p205W6.InterfaceC2721i
    /* JADX INFO: renamed from: Y */
    public InterfaceC2721i mo10366Y(InterfaceC2721i.c cVar) {
        return AbstractC6232n.m30999a(getKey(), cVar) ? C2722j.f11421n : this;
    }

    @Override // p205W6.InterfaceC2721i.b, p205W6.InterfaceC2721i
    /* JADX INFO: renamed from: c */
    public InterfaceC2721i.b mo10367c(InterfaceC2721i.c cVar) {
        if (!AbstractC6232n.m30999a(getKey(), cVar)) {
            return null;
        }
        AbstractC6232n.m31001c(this, "null cannot be cast to non-null type E of kotlinx.coroutines.internal.ThreadLocalElement.get");
        return this;
    }

    @Override // p205W6.InterfaceC2721i.b
    public InterfaceC2721i.c getKey() {
        return this.f32859p;
    }

    @Override // p398q7.InterfaceC7017W0
    /* JADX INFO: renamed from: r */
    public Object mo33224r(InterfaceC2721i interfaceC2721i) {
        Object obj = this.f32858o.get();
        this.f32858o.set(this.f32857n);
        return obj;
    }

    public String toString() {
        return "ThreadLocal(value=" + this.f32857n + ", threadLocal = " + this.f32858o + ')';
    }
}
