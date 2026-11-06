package p066H2;

import java.util.ArrayList;
import p039E2.C0391q;
import p039E2.InterfaceC0377c;
import p075I2.AbstractC1111c;
import p447w2.C7698i;

/* JADX INFO: renamed from: H2.J */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0897J {

    /* JADX INFO: renamed from: a */
    private static final AbstractC1111c.a f3542a = AbstractC1111c.a.m4974a("nm", "hd", "it");

    /* JADX INFO: renamed from: a */
    static C0391q m3968a(AbstractC1111c abstractC1111c, C7698i c7698i) {
        ArrayList arrayList = new ArrayList();
        String strMo4959V = null;
        boolean zMo4971r = false;
        while (abstractC1111c.mo4970n()) {
            int iMo4964c0 = abstractC1111c.mo4964c0(f3542a);
            if (iMo4964c0 == 0) {
                strMo4959V = abstractC1111c.mo4959V();
            } else if (iMo4964c0 == 1) {
                zMo4971r = abstractC1111c.mo4971r();
            } else if (iMo4964c0 != 2) {
                abstractC1111c.mo4968k0();
            } else {
                abstractC1111c.mo4962b();
                while (abstractC1111c.mo4970n()) {
                    InterfaceC0377c interfaceC0377cM4000a = AbstractC0909h.m4000a(abstractC1111c, c7698i);
                    if (interfaceC0377cM4000a != null) {
                        arrayList.add(interfaceC0377cM4000a);
                    }
                }
                abstractC1111c.mo4967k();
            }
        }
        return new C0391q(strMo4959V, arrayList, zMo4971r);
    }
}
