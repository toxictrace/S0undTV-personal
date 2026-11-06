package p035D7;

import p017B7.InterfaceC0207b;
import p053F7.C0569x;
import p080I7.AbstractC1179b;
import p305g7.AbstractC6232n;
import p361m7.InterfaceC6677b;

/* JADX INFO: renamed from: D7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0365a {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC6677b m1622a(InterfaceC0368d interfaceC0368d) {
        AbstractC6232n.m31003e(interfaceC0368d, "<this>");
        if (interfaceC0368d instanceof C0569x) {
            return m1622a(((C0569x) interfaceC0368d).m2674l());
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC0368d m1623b(AbstractC1179b abstractC1179b, InterfaceC0368d interfaceC0368d) {
        InterfaceC0207b interfaceC0207bM5225b;
        AbstractC6232n.m31003e(abstractC1179b, "<this>");
        AbstractC6232n.m31003e(interfaceC0368d, "descriptor");
        InterfaceC6677b interfaceC6677bM1622a = m1622a(interfaceC0368d);
        if (interfaceC6677bM1622a == null || (interfaceC0207bM5225b = AbstractC1179b.m5225b(abstractC1179b, interfaceC6677bM1622a, null, 2, null)) == null) {
            return null;
        }
        return interfaceC0207bM5225b.mo758a();
    }
}
