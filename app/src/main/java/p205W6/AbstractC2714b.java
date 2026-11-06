package p205W6;

import p295f7.InterfaceC6123l;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: W6.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2714b implements InterfaceC2721i.c {

    /* JADX INFO: renamed from: n */
    private final InterfaceC6123l f11415n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC2721i.c f11416o;

    public AbstractC2714b(InterfaceC2721i.c cVar, InterfaceC6123l interfaceC6123l) {
        AbstractC6232n.m31003e(cVar, "baseKey");
        AbstractC6232n.m31003e(interfaceC6123l, "safeCast");
        this.f11415n = interfaceC6123l;
        this.f11416o = cVar instanceof AbstractC2714b ? ((AbstractC2714b) cVar).f11416o : cVar;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12788a(InterfaceC2721i.c cVar) {
        AbstractC6232n.m31003e(cVar, "key");
        return cVar == this || this.f11416o == cVar;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC2721i.b m12789b(InterfaceC2721i.b bVar) {
        AbstractC6232n.m31003e(bVar, "element");
        return (InterfaceC2721i.b) this.f11415n.mo103a(bVar);
    }
}
