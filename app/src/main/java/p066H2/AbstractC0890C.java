package p066H2;

import org.joda.time.DateTimeConstants;
import p030D2.C0309b;
import p030D2.InterfaceC0322o;
import p039E2.C0385k;
import p075I2.AbstractC1111c;
import p447w2.C7698i;

/* JADX INFO: renamed from: H2.C */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0890C {

    /* JADX INFO: renamed from: a */
    private static final AbstractC1111c.a f3534a = AbstractC1111c.a.m4974a("nm", "sy", "pt", "p", "r", "or", "os", "ir", "is", "hd", "d");

    /* JADX INFO: renamed from: a */
    static C0385k m3961a(AbstractC1111c abstractC1111c, C7698i c7698i, int i8) {
        boolean zMo4971r = false;
        boolean z8 = i8 == 3;
        String strMo4959V = null;
        C0385k.a aVarM1729f = null;
        C0309b c0309bM3990f = null;
        InterfaceC0322o interfaceC0322oM3973b = null;
        C0309b c0309bM3990f2 = null;
        C0309b c0309bM3989e = null;
        C0309b c0309bM3989e2 = null;
        C0309b c0309bM3990f3 = null;
        C0309b c0309bM3990f4 = null;
        while (abstractC1111c.mo4970n()) {
            switch (abstractC1111c.mo4964c0(f3534a)) {
                case 0:
                    strMo4959V = abstractC1111c.mo4959V();
                    break;
                case 1:
                    aVarM1729f = C0385k.a.m1729f(abstractC1111c.mo4957J());
                    break;
                case 2:
                    c0309bM3990f = AbstractC0905d.m3990f(abstractC1111c, c7698i, false);
                    break;
                case 3:
                    interfaceC0322oM3973b = AbstractC0902a.m3973b(abstractC1111c, c7698i);
                    break;
                case 4:
                    c0309bM3990f2 = AbstractC0905d.m3990f(abstractC1111c, c7698i, false);
                    break;
                case 5:
                    c0309bM3989e2 = AbstractC0905d.m3989e(abstractC1111c, c7698i);
                    break;
                case 6:
                    c0309bM3990f4 = AbstractC0905d.m3990f(abstractC1111c, c7698i, false);
                    break;
                case 7:
                    c0309bM3989e = AbstractC0905d.m3989e(abstractC1111c, c7698i);
                    break;
                case 8:
                    c0309bM3990f3 = AbstractC0905d.m3990f(abstractC1111c, c7698i, false);
                    break;
                case DateTimeConstants.SEPTEMBER /* 9 */:
                    zMo4971r = abstractC1111c.mo4971r();
                    break;
                case DateTimeConstants.OCTOBER /* 10 */:
                    z8 = abstractC1111c.mo4957J() == 3;
                    break;
                default:
                    abstractC1111c.mo4965d0();
                    abstractC1111c.mo4968k0();
                    break;
            }
        }
        return new C0385k(strMo4959V, aVarM1729f, c0309bM3990f, interfaceC0322oM3973b, c0309bM3990f2, c0309bM3989e, c0309bM3989e2, c0309bM3990f3, c0309bM3990f4, zMo4971r, z8);
    }
}
