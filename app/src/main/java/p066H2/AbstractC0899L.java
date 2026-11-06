package p066H2;

import java.util.ArrayList;
import java.util.Collections;
import p030D2.C0308a;
import p030D2.C0309b;
import p030D2.C0311d;
import p039E2.C0393s;
import p075I2.AbstractC1111c;
import p093K2.C1387a;
import p447w2.C7698i;

/* JADX INFO: renamed from: H2.L */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0899L {

    /* JADX INFO: renamed from: a */
    private static final AbstractC1111c.a f3544a = AbstractC1111c.a.m4974a("nm", "c", "w", "o", "lc", "lj", "ml", "hd", "d");

    /* JADX INFO: renamed from: b */
    private static final AbstractC1111c.a f3545b = AbstractC1111c.a.m4974a("n", "v");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    static C0393s m3970a(AbstractC1111c abstractC1111c, C7698i c7698i) {
        ArrayList arrayList = new ArrayList();
        String strMo4959V = null;
        C0393s.b bVar = null;
        C0393s.c cVar = null;
        Object obj = null;
        C0308a c0308aM3987c = null;
        C0309b c0309bM3989e = null;
        String str = null;
        float fMo4972v = 0.0f;
        boolean zMo4971r = false;
        C0311d c0311d = null;
        while (abstractC1111c.mo4970n()) {
            switch (abstractC1111c.mo4964c0(f3544a)) {
                case 0:
                    strMo4959V = abstractC1111c.mo4959V();
                    break;
                case 1:
                    c0308aM3987c = AbstractC0905d.m3987c(abstractC1111c, c7698i);
                    break;
                case 2:
                    c0309bM3989e = AbstractC0905d.m3989e(abstractC1111c, c7698i);
                    break;
                case 3:
                    c0311d = AbstractC0905d.m3992h(abstractC1111c, c7698i);
                    break;
                case 4:
                    bVar = C0393s.b.values()[abstractC1111c.mo4957J() - 1];
                    break;
                case 5:
                    cVar = C0393s.c.values()[abstractC1111c.mo4957J() - 1];
                    break;
                case 6:
                    fMo4972v = (float) abstractC1111c.mo4972v();
                    break;
                case 7:
                    zMo4971r = abstractC1111c.mo4971r();
                    break;
                case 8:
                    abstractC1111c.mo4962b();
                    while (abstractC1111c.mo4970n()) {
                        abstractC1111c.mo4963c();
                        String strMo4959V2 = str;
                        Object objM3989e = strMo4959V2;
                        while (abstractC1111c.mo4970n()) {
                            int iMo4964c0 = abstractC1111c.mo4964c0(f3545b);
                            if (iMo4964c0 == 0) {
                                strMo4959V2 = abstractC1111c.mo4959V();
                            } else if (iMo4964c0 != 1) {
                                abstractC1111c.mo4965d0();
                                abstractC1111c.mo4968k0();
                            } else {
                                objM3989e = AbstractC0905d.m3989e(abstractC1111c, c7698i);
                            }
                        }
                        abstractC1111c.mo4969m();
                        strMo4959V2.getClass();
                        switch (strMo4959V2) {
                            case "d":
                            case "g":
                                c7698i.m35400u(true);
                                arrayList.add(objM3989e);
                                break;
                            case "o":
                                obj = objM3989e;
                                break;
                        }
                        str = null;
                    }
                    abstractC1111c.mo4967k();
                    if (arrayList.size() == 1) {
                        arrayList.add((C0309b) arrayList.get(0));
                    }
                    break;
                default:
                    abstractC1111c.mo4968k0();
                    continue;
            }
            str = null;
        }
        if (c0311d == null) {
            c0311d = new C0311d(Collections.singletonList(new C1387a(100)));
        }
        if (bVar == null) {
            bVar = C0393s.b.BUTT;
        }
        if (cVar == null) {
            cVar = C0393s.c.MITER;
        }
        return new C0393s(strMo4959V, obj, arrayList, c0308aM3987c, c0311d, c0309bM3989e, bVar, cVar, fMo4972v, zMo4971r);
    }
}
