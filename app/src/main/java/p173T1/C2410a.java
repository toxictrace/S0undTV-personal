package p173T1;

import p205W6.InterfaceC2721i;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: T1.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2410a implements InterfaceC2721i.b {

    /* JADX INFO: renamed from: n */
    private final InterfaceC2721i.c f9997n;

    /* JADX INFO: renamed from: o */
    private final C2425p f9998o;

    public C2410a(InterfaceC2721i.c cVar, C2425p c2425p) {
        AbstractC6232n.m31003e(cVar, "key");
        AbstractC6232n.m31003e(c2425p, "connectionWrapper");
        this.f9997n = cVar;
        this.f9998o = c2425p;
    }

    @Override // p205W6.InterfaceC2721i
    /* JADX INFO: renamed from: W0 */
    public InterfaceC2721i mo10364W0(InterfaceC2721i interfaceC2721i) {
        return InterfaceC2721i.b.a.m12806d(this, interfaceC2721i);
    }

    @Override // p205W6.InterfaceC2721i
    /* JADX INFO: renamed from: X */
    public Object mo10365X(Object obj, InterfaceC6127p interfaceC6127p) {
        return InterfaceC2721i.b.a.m12803a(this, obj, interfaceC6127p);
    }

    @Override // p205W6.InterfaceC2721i
    /* JADX INFO: renamed from: Y */
    public InterfaceC2721i mo10366Y(InterfaceC2721i.c cVar) {
        return InterfaceC2721i.b.a.m12805c(this, cVar);
    }

    /* JADX INFO: renamed from: b */
    public final C2425p m11315b() {
        return this.f9998o;
    }

    @Override // p205W6.InterfaceC2721i.b, p205W6.InterfaceC2721i
    /* JADX INFO: renamed from: c */
    public InterfaceC2721i.b mo10367c(InterfaceC2721i.c cVar) {
        return InterfaceC2721i.b.a.m12804b(this, cVar);
    }

    @Override // p205W6.InterfaceC2721i.b
    public InterfaceC2721i.c getKey() {
        return this.f9997n;
    }
}
