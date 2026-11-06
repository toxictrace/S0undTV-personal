package p066H2;

import p030D2.C0315h;
import p039E2.C0392r;
import p075I2.AbstractC1111c;
import p447w2.C7698i;

/* JADX INFO: renamed from: H2.K */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0898K {

    /* JADX INFO: renamed from: a */
    static AbstractC1111c.a f3543a = AbstractC1111c.a.m4974a("nm", "ind", "ks", "hd");

    /* JADX INFO: renamed from: a */
    static C0392r m3969a(AbstractC1111c abstractC1111c, C7698i c7698i) {
        String strMo4959V = null;
        int iMo4957J = 0;
        boolean zMo4971r = false;
        C0315h c0315hM3995k = null;
        while (abstractC1111c.mo4970n()) {
            int iMo4964c0 = abstractC1111c.mo4964c0(f3543a);
            if (iMo4964c0 == 0) {
                strMo4959V = abstractC1111c.mo4959V();
            } else if (iMo4964c0 == 1) {
                iMo4957J = abstractC1111c.mo4957J();
            } else if (iMo4964c0 == 2) {
                c0315hM3995k = AbstractC0905d.m3995k(abstractC1111c, c7698i);
            } else if (iMo4964c0 != 3) {
                abstractC1111c.mo4968k0();
            } else {
                zMo4971r = abstractC1111c.mo4971r();
            }
        }
        return new C0392r(strMo4959V, iMo4957J, c0315hM3995k, zMo4971r);
    }
}
