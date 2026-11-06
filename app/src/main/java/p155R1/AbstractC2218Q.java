package p155R1;

import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p227Z1.InterfaceC3044e;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: R1.Q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2218Q {
    /* JADX INFO: renamed from: b */
    public static final Object m10427b(InterfaceC2238q interfaceC2238q, String str, InterfaceC2717e interfaceC2717e) {
        Object objMo10533b = interfaceC2238q.mo10533b(str, new InterfaceC6123l() { // from class: R1.P
            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: a */
            public final Object mo103a(Object obj) {
                return Boolean.valueOf(AbstractC2218Q.m10428c((InterfaceC3044e) obj));
            }
        }, interfaceC2717e);
        return objMo10533b == AbstractC2870b.m13422e() ? objMo10533b : C2267A.f9604a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final boolean m10428c(InterfaceC3044e interfaceC3044e) {
        AbstractC6232n.m31003e(interfaceC3044e, "it");
        return interfaceC3044e.mo11340U0();
    }
}
