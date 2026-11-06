package p454x0;

import androidx.lifecycle.AbstractC3795U;
import androidx.lifecycle.C3796V;
import androidx.lifecycle.C3798X;
import p305g7.AbstractC6232n;
import p361m7.InterfaceC6677b;
import p445w0.AbstractC7657a;
import p445w0.C7658b;

/* JADX INFO: renamed from: x0.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7755f {

    /* JADX INFO: renamed from: a */
    private final C3798X f33555a;

    /* JADX INFO: renamed from: b */
    private final C3796V.c f33556b;

    /* JADX INFO: renamed from: c */
    private final AbstractC7657a f33557c;

    /* JADX INFO: renamed from: d */
    private final C7753d f33558d;

    public C7755f(C3798X c3798x, C3796V.c cVar, AbstractC7657a abstractC7657a) {
        AbstractC6232n.m31003e(c3798x, "store");
        AbstractC6232n.m31003e(cVar, "factory");
        AbstractC6232n.m31003e(abstractC7657a, "defaultExtras");
        this.f33555a = c3798x;
        this.f33556b = cVar;
        this.f33557c = abstractC7657a;
        this.f33558d = new C7753d();
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ AbstractC3795U m35931e(C7755f c7755f, InterfaceC6677b interfaceC6677b, String str, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            str = C7757h.f33559a.m35934a(interfaceC6677b);
        }
        return c7755f.m35932d(interfaceC6677b, str);
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC3795U m35932d(InterfaceC6677b interfaceC6677b, String str) {
        AbstractC3795U abstractC3795UM18976b;
        AbstractC6232n.m31003e(interfaceC6677b, "modelClass");
        AbstractC6232n.m31003e(str, "key");
        synchronized (this.f33558d) {
            try {
                abstractC3795UM18976b = this.f33555a.m18976b(str);
                if (interfaceC6677b.mo30988c(abstractC3795UM18976b)) {
                    if (this.f33556b instanceof C3796V.e) {
                        C3796V.e eVar = (C3796V.e) this.f33556b;
                        AbstractC6232n.m31000b(abstractC3795UM18976b);
                        eVar.mo18944d(abstractC3795UM18976b);
                    }
                    AbstractC6232n.m31001c(abstractC3795UM18976b, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.internal.ViewModelProviderImpl.getViewModel");
                } else {
                    C7658b c7658b = new C7658b(this.f33557c);
                    c7658b.m35327c(C3796V.f17258c, str);
                    abstractC3795UM18976b = AbstractC7756g.m35933a(this.f33556b, interfaceC6677b, c7658b);
                    this.f33555a.m18978d(str, abstractC3795UM18976b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return abstractC3795UM18976b;
    }
}
