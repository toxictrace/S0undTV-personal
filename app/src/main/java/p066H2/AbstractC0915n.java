package p066H2;

import p021C2.C0252c;
import p075I2.AbstractC1111c;

/* JADX INFO: renamed from: H2.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0915n {

    /* JADX INFO: renamed from: a */
    private static final AbstractC1111c.a f3575a = AbstractC1111c.a.m4974a("fFamily", "fName", "fStyle", "ascent");

    /* JADX INFO: renamed from: a */
    static C0252c m4011a(AbstractC1111c abstractC1111c) {
        abstractC1111c.mo4963c();
        String strMo4959V = null;
        String strMo4959V2 = null;
        float fMo4972v = 0.0f;
        String strMo4959V3 = null;
        while (abstractC1111c.mo4970n()) {
            int iMo4964c0 = abstractC1111c.mo4964c0(f3575a);
            if (iMo4964c0 == 0) {
                strMo4959V = abstractC1111c.mo4959V();
            } else if (iMo4964c0 == 1) {
                strMo4959V3 = abstractC1111c.mo4959V();
            } else if (iMo4964c0 == 2) {
                strMo4959V2 = abstractC1111c.mo4959V();
            } else if (iMo4964c0 != 3) {
                abstractC1111c.mo4965d0();
                abstractC1111c.mo4968k0();
            } else {
                fMo4972v = (float) abstractC1111c.mo4972v();
            }
        }
        abstractC1111c.mo4969m();
        return new C0252c(strMo4959V, strMo4959V3, strMo4959V2, fMo4972v);
    }
}
