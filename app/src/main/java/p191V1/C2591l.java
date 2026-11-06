package p191V1;

import p237a2.InterfaceC3146e;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: V1.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2591l implements InterfaceC3146e.c {

    /* JADX INFO: renamed from: a */
    private final InterfaceC3146e.c f10997a;

    /* JADX INFO: renamed from: b */
    private final C2581b f10998b;

    public C2591l(InterfaceC3146e.c cVar, C2581b c2581b) {
        AbstractC6232n.m31003e(cVar, "delegate");
        AbstractC6232n.m31003e(c2581b, "autoCloser");
        this.f10997a = cVar;
        this.f10998b = c2581b;
    }

    @Override // p237a2.InterfaceC3146e.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C2586g mo12259a(InterfaceC3146e.b bVar) {
        AbstractC6232n.m31003e(bVar, "configuration");
        return new C2586g(this.f10997a.mo12259a(bVar), this.f10998b);
    }
}
