package p066H2;

import java.util.Collections;
import p030D2.C0308a;
import p030D2.C0309b;
import p030D2.C0311d;
import p030D2.C0318k;
import p030D2.C0319l;
import p030D2.C0320m;
import p039E2.EnumC0395u;
import p075I2.AbstractC1111c;
import p093K2.C1387a;
import p447w2.C7698i;

/* JADX INFO: renamed from: H2.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0903b {

    /* JADX INFO: renamed from: a */
    private static final AbstractC1111c.a f3548a = AbstractC1111c.a.m4974a("s", "a");

    /* JADX INFO: renamed from: b */
    private static final AbstractC1111c.a f3549b = AbstractC1111c.a.m4974a("s", "e", "o", "r");

    /* JADX INFO: renamed from: c */
    private static final AbstractC1111c.a f3550c = AbstractC1111c.a.m4974a("fc", "sc", "sw", "t", "o");

    /* JADX INFO: renamed from: a */
    public static C0318k m3974a(AbstractC1111c abstractC1111c, C7698i c7698i) {
        abstractC1111c.mo4963c();
        C0320m c0320mM3976c = null;
        C0319l c0319lM3975b = null;
        while (abstractC1111c.mo4970n()) {
            int iMo4964c0 = abstractC1111c.mo4964c0(f3548a);
            if (iMo4964c0 == 0) {
                c0319lM3975b = m3975b(abstractC1111c, c7698i);
            } else if (iMo4964c0 != 1) {
                abstractC1111c.mo4965d0();
                abstractC1111c.mo4968k0();
            } else {
                c0320mM3976c = m3976c(abstractC1111c, c7698i);
            }
        }
        abstractC1111c.mo4969m();
        return new C0318k(c0320mM3976c, c0319lM3975b);
    }

    /* JADX INFO: renamed from: b */
    private static C0319l m3975b(AbstractC1111c abstractC1111c, C7698i c7698i) {
        abstractC1111c.mo4963c();
        C0311d c0311d = null;
        C0311d c0311dM3992h = null;
        C0311d c0311dM3992h2 = null;
        EnumC0395u enumC0395u = null;
        while (abstractC1111c.mo4970n()) {
            int iMo4964c0 = abstractC1111c.mo4964c0(f3549b);
            if (iMo4964c0 == 0) {
                c0311d = AbstractC0905d.m3992h(abstractC1111c, c7698i);
            } else if (iMo4964c0 == 1) {
                c0311dM3992h = AbstractC0905d.m3992h(abstractC1111c, c7698i);
            } else if (iMo4964c0 == 2) {
                c0311dM3992h2 = AbstractC0905d.m3992h(abstractC1111c, c7698i);
            } else if (iMo4964c0 != 3) {
                abstractC1111c.mo4965d0();
                abstractC1111c.mo4968k0();
            } else {
                int iMo4957J = abstractC1111c.mo4957J();
                if (iMo4957J == 1 || iMo4957J == 2) {
                    enumC0395u = iMo4957J == 1 ? EnumC0395u.PERCENT : EnumC0395u.INDEX;
                } else {
                    c7698i.m35380a("Unsupported text range units: " + iMo4957J);
                    enumC0395u = EnumC0395u.INDEX;
                }
            }
        }
        abstractC1111c.mo4969m();
        if (c0311d == null && c0311dM3992h != null) {
            c0311d = new C0311d(Collections.singletonList(new C1387a(0)));
        }
        return new C0319l(c0311d, c0311dM3992h, c0311dM3992h2, enumC0395u);
    }

    /* JADX INFO: renamed from: c */
    private static C0320m m3976c(AbstractC1111c abstractC1111c, C7698i c7698i) {
        abstractC1111c.mo4963c();
        C0308a c0308aM3987c = null;
        C0308a c0308aM3987c2 = null;
        C0309b c0309bM3989e = null;
        C0309b c0309bM3989e2 = null;
        C0311d c0311dM3992h = null;
        while (abstractC1111c.mo4970n()) {
            int iMo4964c0 = abstractC1111c.mo4964c0(f3550c);
            if (iMo4964c0 == 0) {
                c0308aM3987c = AbstractC0905d.m3987c(abstractC1111c, c7698i);
            } else if (iMo4964c0 == 1) {
                c0308aM3987c2 = AbstractC0905d.m3987c(abstractC1111c, c7698i);
            } else if (iMo4964c0 == 2) {
                c0309bM3989e = AbstractC0905d.m3989e(abstractC1111c, c7698i);
            } else if (iMo4964c0 == 3) {
                c0309bM3989e2 = AbstractC0905d.m3989e(abstractC1111c, c7698i);
            } else if (iMo4964c0 != 4) {
                abstractC1111c.mo4965d0();
                abstractC1111c.mo4968k0();
            } else {
                c0311dM3992h = AbstractC0905d.m3992h(abstractC1111c, c7698i);
            }
        }
        abstractC1111c.mo4969m();
        return new C0320m(c0308aM3987c, c0308aM3987c2, c0309bM3989e, c0309bM3989e2, c0311dM3992h);
    }
}
