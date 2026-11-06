package p454x0;

import androidx.lifecycle.AbstractC3795U;
import androidx.lifecycle.C3796V;
import p285e7.AbstractC6023a;
import p305g7.AbstractC6232n;
import p361m7.InterfaceC6677b;
import p445w0.AbstractC7657a;

/* JADX INFO: renamed from: x0.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7756g {
    /* JADX INFO: renamed from: a */
    public static final AbstractC3795U m35933a(C3796V.c cVar, InterfaceC6677b interfaceC6677b, AbstractC7657a abstractC7657a) {
        AbstractC6232n.m31003e(cVar, "factory");
        AbstractC6232n.m31003e(interfaceC6677b, "modelClass");
        AbstractC6232n.m31003e(abstractC7657a, "extras");
        try {
            try {
                return cVar.mo17465c(interfaceC6677b, abstractC7657a);
            } catch (AbstractMethodError unused) {
                return cVar.mo17463a(AbstractC6023a.m30409a(interfaceC6677b));
            }
        } catch (AbstractMethodError unused2) {
            return cVar.mo17464b(AbstractC6023a.m30409a(interfaceC6677b), abstractC7657a);
        }
    }
}
