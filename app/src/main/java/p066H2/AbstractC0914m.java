package p066H2;

import java.util.ArrayList;
import p021C2.C0253d;
import p039E2.C0391q;
import p075I2.AbstractC1111c;
import p447w2.C7698i;

/* JADX INFO: renamed from: H2.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0914m {

    /* JADX INFO: renamed from: a */
    private static final AbstractC1111c.a f3573a = AbstractC1111c.a.m4974a("ch", "size", "w", "style", "fFamily", "data");

    /* JADX INFO: renamed from: b */
    private static final AbstractC1111c.a f3574b = AbstractC1111c.a.m4974a("shapes");

    /* JADX INFO: renamed from: a */
    static C0253d m4010a(AbstractC1111c abstractC1111c, C7698i c7698i) {
        ArrayList arrayList = new ArrayList();
        abstractC1111c.mo4963c();
        double dMo4972v = 0.0d;
        String strMo4959V = null;
        String strMo4959V2 = null;
        char cCharAt = 0;
        double dMo4972v2 = 0.0d;
        while (abstractC1111c.mo4970n()) {
            int iMo4964c0 = abstractC1111c.mo4964c0(f3573a);
            if (iMo4964c0 == 0) {
                cCharAt = abstractC1111c.mo4959V().charAt(0);
            } else if (iMo4964c0 == 1) {
                dMo4972v2 = abstractC1111c.mo4972v();
            } else if (iMo4964c0 == 2) {
                dMo4972v = abstractC1111c.mo4972v();
            } else if (iMo4964c0 == 3) {
                strMo4959V = abstractC1111c.mo4959V();
            } else if (iMo4964c0 == 4) {
                strMo4959V2 = abstractC1111c.mo4959V();
            } else if (iMo4964c0 != 5) {
                abstractC1111c.mo4965d0();
                abstractC1111c.mo4968k0();
            } else {
                abstractC1111c.mo4963c();
                while (abstractC1111c.mo4970n()) {
                    if (abstractC1111c.mo4964c0(f3574b) != 0) {
                        abstractC1111c.mo4965d0();
                        abstractC1111c.mo4968k0();
                    } else {
                        abstractC1111c.mo4962b();
                        while (abstractC1111c.mo4970n()) {
                            arrayList.add((C0391q) AbstractC0909h.m4000a(abstractC1111c, c7698i));
                        }
                        abstractC1111c.mo4967k();
                    }
                }
                abstractC1111c.mo4969m();
            }
        }
        abstractC1111c.mo4969m();
        return new C0253d(arrayList, cCharAt, dMo4972v2, dMo4972v, strMo4959V, strMo4959V2);
    }
}
