package p066H2;

import java.util.ArrayList;
import p030D2.C0309b;
import p030D2.C0312e;
import p030D2.C0316i;
import p030D2.InterfaceC0322o;
import p075I2.AbstractC1111c;
import p084J2.AbstractC1287z;
import p093K2.C1387a;
import p447w2.C7698i;

/* JADX INFO: renamed from: H2.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0902a {

    /* JADX INFO: renamed from: a */
    private static final AbstractC1111c.a f3547a = AbstractC1111c.a.m4974a("k", "x", "y");

    /* JADX INFO: renamed from: a */
    public static C0312e m3972a(AbstractC1111c abstractC1111c, C7698i c7698i) {
        ArrayList arrayList = new ArrayList();
        if (abstractC1111c.mo4960Y() == AbstractC1111c.b.BEGIN_ARRAY) {
            abstractC1111c.mo4962b();
            while (abstractC1111c.mo4970n()) {
                arrayList.add(AbstractC0927z.m4047a(abstractC1111c, c7698i));
            }
            abstractC1111c.mo4967k();
            AbstractC0922u.m4036b(arrayList);
        } else {
            arrayList.add(new C1387a(AbstractC0920s.m4024e(abstractC1111c, AbstractC1287z.m5538e())));
        }
        return new C0312e(arrayList);
    }

    /* JADX INFO: renamed from: b */
    static InterfaceC0322o m3973b(AbstractC1111c abstractC1111c, C7698i c7698i) {
        abstractC1111c.mo4963c();
        C0312e c0312eM3972a = null;
        C0309b c0309bM3989e = null;
        boolean z8 = false;
        C0309b c0309bM3989e2 = null;
        while (abstractC1111c.mo4960Y() != AbstractC1111c.b.END_OBJECT) {
            int iMo4964c0 = abstractC1111c.mo4964c0(f3547a);
            if (iMo4964c0 == 0) {
                c0312eM3972a = m3972a(abstractC1111c, c7698i);
            } else if (iMo4964c0 != 1) {
                if (iMo4964c0 != 2) {
                    abstractC1111c.mo4965d0();
                    abstractC1111c.mo4968k0();
                } else if (abstractC1111c.mo4960Y() == AbstractC1111c.b.STRING) {
                    abstractC1111c.mo4968k0();
                    z8 = true;
                } else {
                    c0309bM3989e = AbstractC0905d.m3989e(abstractC1111c, c7698i);
                }
            } else if (abstractC1111c.mo4960Y() == AbstractC1111c.b.STRING) {
                abstractC1111c.mo4968k0();
                z8 = true;
            } else {
                c0309bM3989e2 = AbstractC0905d.m3989e(abstractC1111c, c7698i);
            }
        }
        abstractC1111c.mo4969m();
        if (z8) {
            c7698i.m35380a("Lottie doesn't support expressions.");
        }
        return c0312eM3972a != null ? c0312eM3972a : new C0316i(c0309bM3989e2, c0309bM3989e);
    }
}
