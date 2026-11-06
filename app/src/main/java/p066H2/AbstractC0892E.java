package p066H2;

import p030D2.C0309b;
import p030D2.C0321n;
import p039E2.C0387m;
import p075I2.AbstractC1111c;
import p447w2.C7698i;

/* JADX INFO: renamed from: H2.E */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0892E {

    /* JADX INFO: renamed from: a */
    private static final AbstractC1111c.a f3536a = AbstractC1111c.a.m4974a("nm", "c", "o", "tr", "hd");

    /* JADX INFO: renamed from: a */
    static C0387m m3963a(AbstractC1111c abstractC1111c, C7698i c7698i) {
        String strMo4959V = null;
        C0309b c0309bM3990f = null;
        C0309b c0309bM3990f2 = null;
        C0321n c0321nM3984h = null;
        boolean zMo4971r = false;
        while (abstractC1111c.mo4970n()) {
            int iMo4964c0 = abstractC1111c.mo4964c0(f3536a);
            if (iMo4964c0 == 0) {
                strMo4959V = abstractC1111c.mo4959V();
            } else if (iMo4964c0 == 1) {
                c0309bM3990f = AbstractC0905d.m3990f(abstractC1111c, c7698i, false);
            } else if (iMo4964c0 == 2) {
                c0309bM3990f2 = AbstractC0905d.m3990f(abstractC1111c, c7698i, false);
            } else if (iMo4964c0 == 3) {
                c0321nM3984h = AbstractC0904c.m3984h(abstractC1111c, c7698i);
            } else if (iMo4964c0 != 4) {
                abstractC1111c.mo4968k0();
            } else {
                zMo4971r = abstractC1111c.mo4971r();
            }
        }
        return new C0387m(strMo4959V, c0309bM3990f, c0309bM3990f2, c0321nM3984h, zMo4971r);
    }
}
