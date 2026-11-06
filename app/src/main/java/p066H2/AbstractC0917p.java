package p066H2;

import android.graphics.Path;
import java.util.Collections;
import p030D2.C0310c;
import p030D2.C0311d;
import p030D2.C0313f;
import p039E2.C0379e;
import p039E2.EnumC0381g;
import p075I2.AbstractC1111c;
import p093K2.C1387a;
import p447w2.C7698i;

/* JADX INFO: renamed from: H2.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0917p {

    /* JADX INFO: renamed from: a */
    private static final AbstractC1111c.a f3577a = AbstractC1111c.a.m4974a("nm", "g", "o", "t", "s", "e", "r", "hd");

    /* JADX INFO: renamed from: b */
    private static final AbstractC1111c.a f3578b = AbstractC1111c.a.m4974a("p", "k");

    /* JADX INFO: renamed from: a */
    static C0379e m4017a(AbstractC1111c abstractC1111c, C7698i c7698i) {
        C0311d c0311d = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strMo4959V = null;
        EnumC0381g enumC0381g = null;
        C0310c c0310cM3991g = null;
        C0313f c0313fM3993i = null;
        C0313f c0313fM3993i2 = null;
        boolean zMo4971r = false;
        while (abstractC1111c.mo4970n()) {
            switch (abstractC1111c.mo4964c0(f3577a)) {
                case 0:
                    strMo4959V = abstractC1111c.mo4959V();
                    break;
                case 1:
                    abstractC1111c.mo4963c();
                    int iMo4957J = -1;
                    while (abstractC1111c.mo4970n()) {
                        int iMo4964c0 = abstractC1111c.mo4964c0(f3578b);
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
                    break;
                case 2:
                    c0311d = AbstractC0905d.m3992h(abstractC1111c, c7698i);
                    break;
                case 3:
                    enumC0381g = abstractC1111c.mo4957J() == 1 ? EnumC0381g.LINEAR : EnumC0381g.RADIAL;
                    break;
                case 4:
                    c0313fM3993i = AbstractC0905d.m3993i(abstractC1111c, c7698i);
                    break;
                case 5:
                    c0313fM3993i2 = AbstractC0905d.m3993i(abstractC1111c, c7698i);
                    break;
                case 6:
                    fillType = abstractC1111c.mo4957J() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 7:
                    zMo4971r = abstractC1111c.mo4971r();
                    break;
                default:
                    abstractC1111c.mo4965d0();
                    abstractC1111c.mo4968k0();
                    break;
            }
        }
        if (c0311d == null) {
            c0311d = new C0311d(Collections.singletonList(new C1387a(100)));
        }
        return new C0379e(strMo4959V, enumC0381g, fillType, c0310cM3991g, c0311d, c0313fM3993i, c0313fM3993i2, null, null, zMo4971r);
    }
}
