package androidx.lifecycle;

import android.os.Bundle;
import java.util.Iterator;
import p209X1.C2786f;
import p209X1.InterfaceC2789i;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: androidx.lifecycle.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3815l {

    /* JADX INFO: renamed from: a */
    public static final C3815l f17289a = new C3815l();

    /* JADX INFO: renamed from: androidx.lifecycle.l$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements C2786f.a {
        @Override // p209X1.C2786f.a
        /* JADX INFO: renamed from: a */
        public void mo13188a(InterfaceC2789i interfaceC2789i) {
            AbstractC6232n.m31003e(interfaceC2789i, "owner");
            if (!(interfaceC2789i instanceof InterfaceC3799Y)) {
                throw new IllegalStateException(("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: " + interfaceC2789i).toString());
            }
            C3798X c3798xMo14806k = ((InterfaceC3799Y) interfaceC2789i).mo14806k();
            C2786f c2786fMo13197m = interfaceC2789i.mo13197m();
            Iterator it = c3798xMo14806k.m18977c().iterator();
            while (it.hasNext()) {
                AbstractC3795U abstractC3795UM18976b = c3798xMo14806k.m18976b(it.next());
                if (abstractC3795UM18976b != null) {
                    C3815l.m19014a(abstractC3795UM18976b, c2786fMo13197m, interfaceC2789i.mo14807s());
                }
            }
            if (c3798xMo14806k.m18977c().isEmpty()) {
                return;
            }
            c2786fMo13197m.m13187d(a.class);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.l$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b implements InterfaceC3818o {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ AbstractC3816m f17290n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ C2786f f17291o;

        b(AbstractC3816m abstractC3816m, C2786f c2786f) {
            this.f17290n = abstractC3816m;
            this.f17291o = c2786f;
        }

        @Override // androidx.lifecycle.InterfaceC3818o
        /* JADX INFO: renamed from: c */
        public void mo13172c(InterfaceC3820q interfaceC3820q, AbstractC3816m.a aVar) {
            AbstractC6232n.m31003e(interfaceC3820q, "source");
            AbstractC6232n.m31003e(aVar, "event");
            if (aVar == AbstractC3816m.a.ON_START) {
                this.f17290n.mo19019c(this);
                this.f17291o.m13187d(a.class);
            }
        }
    }

    private C3815l() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m19014a(AbstractC3795U abstractC3795U, C2786f c2786f, AbstractC3816m abstractC3816m) {
        AbstractC6232n.m31003e(abstractC3795U, "viewModel");
        AbstractC6232n.m31003e(c2786f, "registry");
        AbstractC6232n.m31003e(abstractC3816m, "lifecycle");
        C3786K c3786k = (C3786K) abstractC3795U.m18959c("androidx.lifecycle.savedstate.vm.tag");
        if (c3786k == null || c3786k.m18932r()) {
            return;
        }
        c3786k.m18930m(c2786f, abstractC3816m);
        f17289a.m19016c(c2786f, abstractC3816m);
    }

    /* JADX INFO: renamed from: b */
    public static final C3786K m19015b(C2786f c2786f, AbstractC3816m abstractC3816m, String str, Bundle bundle) {
        AbstractC6232n.m31003e(c2786f, "registry");
        AbstractC6232n.m31003e(abstractC3816m, "lifecycle");
        AbstractC6232n.m31000b(str);
        C3786K c3786k = new C3786K(str, C3784I.f17226c.m18929a(c2786f.m13184a(str), bundle));
        c3786k.m18930m(c2786f, abstractC3816m);
        f17289a.m19016c(c2786f, abstractC3816m);
        return c3786k;
    }

    /* JADX INFO: renamed from: c */
    private final void m19016c(C2786f c2786f, AbstractC3816m abstractC3816m) {
        AbstractC3816m.b bVarMo19018b = abstractC3816m.mo19018b();
        if (bVarMo19018b == AbstractC3816m.b.INITIALIZED || bVarMo19018b.m19025f(AbstractC3816m.b.STARTED)) {
            c2786f.m13187d(a.class);
        } else {
            abstractC3816m.mo19017a(new b(abstractC3816m, c2786f));
        }
    }
}
