package p191V1;

import java.io.File;
import java.util.concurrent.Callable;
import p237a2.InterfaceC3146e;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: V1.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2593n implements InterfaceC3146e.c {

    /* JADX INFO: renamed from: a */
    private final String f11007a;

    /* JADX INFO: renamed from: b */
    private final File f11008b;

    /* JADX INFO: renamed from: c */
    private final Callable f11009c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC3146e.c f11010d;

    public C2593n(String str, File file, Callable callable, InterfaceC3146e.c cVar) {
        AbstractC6232n.m31003e(cVar, "delegate");
        this.f11007a = str;
        this.f11008b = file;
        this.f11009c = callable;
        this.f11010d = cVar;
    }

    @Override // p237a2.InterfaceC3146e.c
    /* JADX INFO: renamed from: a */
    public InterfaceC3146e mo12259a(InterfaceC3146e.b bVar) {
        AbstractC6232n.m31003e(bVar, "configuration");
        return new C2592m(bVar.f12952a, this.f11007a, this.f11008b, this.f11009c, bVar.f12954c.f12950a, this.f11010d.mo12259a(bVar));
    }
}
