package p066H2;

import android.graphics.Path;
import java.util.Collections;
import p030D2.C0308a;
import p030D2.C0311d;
import p039E2.C0390p;
import p075I2.AbstractC1111c;
import p093K2.C1387a;
import p447w2.C7698i;

/* JADX INFO: renamed from: H2.I */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0896I {

    /* JADX INFO: renamed from: a */
    private static final AbstractC1111c.a f3541a = AbstractC1111c.a.m4974a("nm", "c", "o", "fillEnabled", "r", "hd");

    /* JADX INFO: renamed from: a */
    static C0390p m3967a(AbstractC1111c abstractC1111c, C7698i c7698i) {
        C0311d c0311d = null;
        String strMo4959V = null;
        C0308a c0308aM3987c = null;
        boolean zMo4971r = false;
        boolean zMo4971r2 = false;
        int iMo4957J = 1;
        while (abstractC1111c.mo4970n()) {
            int iMo4964c0 = abstractC1111c.mo4964c0(f3541a);
            if (iMo4964c0 == 0) {
                strMo4959V = abstractC1111c.mo4959V();
            } else if (iMo4964c0 == 1) {
                c0308aM3987c = AbstractC0905d.m3987c(abstractC1111c, c7698i);
            } else if (iMo4964c0 == 2) {
                c0311d = AbstractC0905d.m3992h(abstractC1111c, c7698i);
            } else if (iMo4964c0 == 3) {
                zMo4971r = abstractC1111c.mo4971r();
            } else if (iMo4964c0 == 4) {
                iMo4957J = abstractC1111c.mo4957J();
            } else if (iMo4964c0 != 5) {
                abstractC1111c.mo4965d0();
                abstractC1111c.mo4968k0();
            } else {
                zMo4971r2 = abstractC1111c.mo4971r();
            }
        }
        if (c0311d == null) {
            c0311d = new C0311d(Collections.singletonList(new C1387a(100)));
        }
        return new C0390p(strMo4959V, zMo4971r, iMo4957J == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, c0308aM3987c, c0311d, zMo4971r2);
    }
}
