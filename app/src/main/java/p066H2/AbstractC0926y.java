package p066H2;

import p039E2.C0384j;
import p075I2.AbstractC1111c;

/* JADX INFO: renamed from: H2.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0926y {

    /* JADX INFO: renamed from: a */
    private static final AbstractC1111c.a f3598a = AbstractC1111c.a.m4974a("nm", "mm", "hd");

    /* JADX INFO: renamed from: a */
    static C0384j m4046a(AbstractC1111c abstractC1111c) {
        String strMo4959V = null;
        boolean zMo4971r = false;
        C0384j.a aVarM1716f = null;
        while (abstractC1111c.mo4970n()) {
            int iMo4964c0 = abstractC1111c.mo4964c0(f3598a);
            if (iMo4964c0 == 0) {
                strMo4959V = abstractC1111c.mo4959V();
            } else if (iMo4964c0 == 1) {
                aVarM1716f = C0384j.a.m1716f(abstractC1111c.mo4957J());
            } else if (iMo4964c0 != 2) {
                abstractC1111c.mo4965d0();
                abstractC1111c.mo4968k0();
            } else {
                zMo4971r = abstractC1111c.mo4971r();
            }
        }
        return new C0384j(strMo4959V, aVarM1716f, zMo4971r);
    }
}
