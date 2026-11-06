package p411s2;

import p126O.InterfaceC1763a;
import p305g7.AbstractC6232n;
import p320i2.AbstractC6340v;
import p320i2.C6312Q;

/* JADX INFO: renamed from: s2.L */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7204L {
    /* JADX INFO: renamed from: a */
    public static final void m33965a(InterfaceC1763a interfaceC1763a, C6312Q c6312q, String str) {
        AbstractC6232n.m31003e(interfaceC1763a, "<this>");
        AbstractC6232n.m31003e(c6312q, "info");
        AbstractC6232n.m31003e(str, "tag");
        try {
            interfaceC1763a.accept(c6312q);
        } catch (Throwable th) {
            AbstractC6340v.m31329e().mo31335d(str, "Exception handler threw an exception", th);
        }
    }
}
