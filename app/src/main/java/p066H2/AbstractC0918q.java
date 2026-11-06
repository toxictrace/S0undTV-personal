package p066H2;

import java.util.ArrayList;
import java.util.Collections;
import org.joda.time.DateTimeConstants;
import p030D2.C0309b;
import p030D2.C0310c;
import p030D2.C0311d;
import p030D2.C0313f;
import p039E2.C0380f;
import p039E2.C0393s;
import p039E2.EnumC0381g;
import p075I2.AbstractC1111c;
import p093K2.C1387a;
import p447w2.C7698i;

/* JADX INFO: renamed from: H2.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0918q {

    /* JADX INFO: renamed from: a */
    private static final AbstractC1111c.a f3579a = AbstractC1111c.a.m4974a("nm", "g", "o", "t", "s", "e", "w", "lc", "lj", "ml", "hd", "d");

    /* JADX INFO: renamed from: b */
    private static final AbstractC1111c.a f3580b = AbstractC1111c.a.m4974a("p", "k");

    /* JADX INFO: renamed from: c */
    private static final AbstractC1111c.a f3581c = AbstractC1111c.a.m4974a("n", "v");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0027. Please report as an issue. */
    /* JADX INFO: renamed from: a */
    static C0380f m4018a(AbstractC1111c abstractC1111c, C7698i c7698i) {
        C0311d c0311d;
        ArrayList arrayList = new ArrayList();
        EnumC0381g enumC0381g = null;
        String strMo4959V = null;
        C0310c c0310cM3991g = null;
        C0313f c0313fM3993i = null;
        C0313f c0313fM3993i2 = null;
        C0309b c0309bM3989e = null;
        C0393s.b bVar = null;
        C0393s.c cVar = null;
        C0309b c0309b = null;
        float fMo4972v = 0.0f;
        boolean zMo4971r = false;
        C0311d c0311dM3992h = null;
        while (abstractC1111c.mo4970n()) {
            EnumC0381g enumC0381g2 = enumC0381g;
            switch (abstractC1111c.mo4964c0(f3579a)) {
                case 0:
                    strMo4959V = abstractC1111c.mo4959V();
                    enumC0381g = enumC0381g2;
                    break;
                case 1:
                    c0311d = c0311dM3992h;
                    abstractC1111c.mo4963c();
                    int iMo4957J = -1;
                    while (abstractC1111c.mo4970n()) {
                        int iMo4964c0 = abstractC1111c.mo4964c0(f3580b);
                        if (iMo4964c0 == 0) {
                            iMo4957J = abstractC1111c.mo4957J();
                        } else if (iMo4964c0 != 1) {
                            abstractC1111c.mo4965d0();
                            abstractC1111c.mo4968k0();
                        } else {
                            c0310cM3991g = AbstractC0905d.m3991g(abstractC1111c, c7698i, iMo4957J);
                        }
                    }
                    abstractC1111c.mo4969m();
                    enumC0381g = enumC0381g2;
                    c0311dM3992h = c0311d;
                    break;
                case 2:
                    c0311dM3992h = AbstractC0905d.m3992h(abstractC1111c, c7698i);
                    enumC0381g = enumC0381g2;
                    break;
                case 3:
                    c0311d = c0311dM3992h;
                    enumC0381g = abstractC1111c.mo4957J() == 1 ? EnumC0381g.LINEAR : EnumC0381g.RADIAL;
                    c0311dM3992h = c0311d;
                    break;
                case 4:
                    c0313fM3993i = AbstractC0905d.m3993i(abstractC1111c, c7698i);
                    enumC0381g = enumC0381g2;
                    break;
                case 5:
                    c0313fM3993i2 = AbstractC0905d.m3993i(abstractC1111c, c7698i);
                    enumC0381g = enumC0381g2;
                    break;
                case 6:
                    c0309bM3989e = AbstractC0905d.m3989e(abstractC1111c, c7698i);
                    enumC0381g = enumC0381g2;
                    break;
                case 7:
                    c0311d = c0311dM3992h;
                    bVar = C0393s.b.values()[abstractC1111c.mo4957J() - 1];
                    enumC0381g = enumC0381g2;
                    c0311dM3992h = c0311d;
                    break;
                case 8:
                    c0311d = c0311dM3992h;
                    cVar = C0393s.c.values()[abstractC1111c.mo4957J() - 1];
                    enumC0381g = enumC0381g2;
                    c0311dM3992h = c0311d;
                    break;
                case DateTimeConstants.SEPTEMBER /* 9 */:
                    c0311d = c0311dM3992h;
                    fMo4972v = (float) abstractC1111c.mo4972v();
                    enumC0381g = enumC0381g2;
                    c0311dM3992h = c0311d;
                    break;
                case DateTimeConstants.OCTOBER /* 10 */:
                    zMo4971r = abstractC1111c.mo4971r();
                    enumC0381g = enumC0381g2;
                    break;
                case DateTimeConstants.NOVEMBER /* 11 */:
                    abstractC1111c.mo4962b();
                    while (abstractC1111c.mo4970n()) {
                        abstractC1111c.mo4963c();
                        String strMo4959V2 = null;
                        C0309b c0309bM3989e2 = null;
                        while (abstractC1111c.mo4970n()) {
                            int iMo4964c1 = abstractC1111c.mo4964c0(f3581c);
                            if (iMo4964c1 != 0) {
                                C0311d c0311d2 = c0311dM3992h;
                                if (iMo4964c1 != 1) {
                                    abstractC1111c.mo4965d0();
                                    abstractC1111c.mo4968k0();
                                } else {
                                    c0309bM3989e2 = AbstractC0905d.m3989e(abstractC1111c, c7698i);
                                }
                                c0311dM3992h = c0311d2;
                            } else {
                                strMo4959V2 = abstractC1111c.mo4959V();
                            }
                        }
                        C0311d c0311d3 = c0311dM3992h;
                        abstractC1111c.mo4969m();
                        if (strMo4959V2.equals("o")) {
                            c0309b = c0309bM3989e2;
                        } else {
                            if (strMo4959V2.equals("d") || strMo4959V2.equals("g")) {
                                c7698i.m35400u(true);
                                arrayList.add(c0309bM3989e2);
                            }
                            c0311dM3992h = c0311d3;
                        }
                        c0311dM3992h = c0311d3;
                    }
                    c0311d = c0311dM3992h;
                    abstractC1111c.mo4967k();
                    if (arrayList.size() == 1) {
                        arrayList.add((C0309b) arrayList.get(0));
                    }
                    enumC0381g = enumC0381g2;
                    c0311dM3992h = c0311d;
                    break;
                default:
                    abstractC1111c.mo4965d0();
                    abstractC1111c.mo4968k0();
                    enumC0381g = enumC0381g2;
                    break;
            }
        }
        C0311d c0311d4 = c0311dM3992h;
        return new C0380f(strMo4959V, enumC0381g, c0310cM3991g, c0311d4 == null ? new C0311d(Collections.singletonList(new C1387a(100))) : c0311d4, c0313fM3993i, c0313fM3993i2, c0309bM3989e, bVar, cVar, fMo4972v, arrayList, c0309b, zMo4971r);
    }
}
