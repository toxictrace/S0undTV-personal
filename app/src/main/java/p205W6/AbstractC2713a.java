package p205W6;

import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: W6.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2713a implements InterfaceC2721i.b {

    /* JADX INFO: renamed from: n */
    private final InterfaceC2721i.c f11414n;

    public AbstractC2713a(InterfaceC2721i.c cVar) {
        AbstractC6232n.m31003e(cVar, "key");
        this.f11414n = cVar;
    }

    @Override // p205W6.InterfaceC2721i
    /* JADX INFO: renamed from: W0 */
    public /* bridge */ InterfaceC2721i mo10364W0(InterfaceC2721i interfaceC2721i) {
        return InterfaceC2721i.b.a.m12806d(this, interfaceC2721i);
    }

    @Override // p205W6.InterfaceC2721i
    /* JADX INFO: renamed from: X */
    public /* bridge */ Object mo10365X(Object obj, InterfaceC6127p interfaceC6127p) {
        return InterfaceC2721i.b.a.m12803a(this, obj, interfaceC6127p);
    }

    @Override // p205W6.InterfaceC2721i
    /* JADX INFO: renamed from: Y */
    public /* bridge */ InterfaceC2721i mo10366Y(InterfaceC2721i.c cVar) {
        return InterfaceC2721i.b.a.m12805c(this, cVar);
    }

    @Override // p205W6.InterfaceC2721i.b, p205W6.InterfaceC2721i
    /* JADX INFO: renamed from: c */
    public /* bridge */ InterfaceC2721i.b mo10367c(InterfaceC2721i.c cVar) {
        return InterfaceC2721i.b.a.m12804b(this, cVar);
    }

    @Override // p205W6.InterfaceC2721i.b
    public InterfaceC2721i.c getKey() {
        return this.f11414n;
    }
}
