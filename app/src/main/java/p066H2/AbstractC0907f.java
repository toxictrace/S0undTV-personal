package p066H2;

import p030D2.C0313f;
import p030D2.InterfaceC0322o;
import p039E2.C0376b;
import p075I2.AbstractC1111c;
import p447w2.C7698i;

/* JADX INFO: renamed from: H2.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0907f {

    /* JADX INFO: renamed from: a */
    private static final AbstractC1111c.a f3555a = AbstractC1111c.a.m4974a("nm", "p", "s", "hd", "d");

    /* JADX INFO: renamed from: a */
    static C0376b m3998a(AbstractC1111c abstractC1111c, C7698i c7698i, int i8) {
        boolean z8 = i8 == 3;
        boolean zMo4971r = false;
        String strMo4959V = null;
        InterfaceC0322o interfaceC0322oM3973b = null;
        C0313f c0313fM3993i = null;
        while (abstractC1111c.mo4970n()) {
            int iMo4964c0 = abstractC1111c.mo4964c0(f3555a);
            if (iMo4964c0 == 0) {
                strMo4959V = abstractC1111c.mo4959V();
            } else if (iMo4964c0 == 1) {
                interfaceC0322oM3973b = AbstractC0902a.m3973b(abstractC1111c, c7698i);
            } else if (iMo4964c0 == 2) {
                c0313fM3993i = AbstractC0905d.m3993i(abstractC1111c, c7698i);
            } else if (iMo4964c0 == 3) {
                zMo4971r = abstractC1111c.mo4971r();
            } else if (iMo4964c0 != 4) {
                abstractC1111c.mo4965d0();
                abstractC1111c.mo4968k0();
            } else {
                z8 = abstractC1111c.mo4957J() == 3;
            }
        }
        return new C0376b(strMo4959V, interfaceC0322oM3973b, c0313fM3993i, z8, zMo4971r);
    }
}
