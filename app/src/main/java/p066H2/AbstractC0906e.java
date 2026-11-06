package p066H2;

import p039E2.C0375a;
import p075I2.AbstractC1111c;
import p447w2.C7698i;

/* JADX INFO: renamed from: H2.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0906e {

    /* JADX INFO: renamed from: a */
    private static final AbstractC1111c.a f3553a = AbstractC1111c.a.m4974a("ef");

    /* JADX INFO: renamed from: b */
    private static final AbstractC1111c.a f3554b = AbstractC1111c.a.m4974a("ty", "v");

    /* JADX INFO: renamed from: a */
    private static C0375a m3996a(AbstractC1111c abstractC1111c, C7698i c7698i) {
        abstractC1111c.mo4963c();
        C0375a c0375a = null;
        while (true) {
            boolean z8 = false;
            while (true) {
                if (!abstractC1111c.mo4970n()) {
                    abstractC1111c.mo4969m();
                    return c0375a;
                }
                int iMo4964c0 = abstractC1111c.mo4964c0(f3554b);
                if (iMo4964c0 != 0) {
                    if (iMo4964c0 != 1) {
                        abstractC1111c.mo4965d0();
                        abstractC1111c.mo4968k0();
                    } else if (z8) {
                        c0375a = new C0375a(AbstractC0905d.m3989e(abstractC1111c, c7698i));
                    } else {
                        abstractC1111c.mo4968k0();
                    }
                } else if (abstractC1111c.mo4957J() == 0) {
                    z8 = true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    static C0375a m3997b(AbstractC1111c abstractC1111c, C7698i c7698i) {
        C0375a c0375a = null;
        while (abstractC1111c.mo4970n()) {
            if (abstractC1111c.mo4964c0(f3553a) != 0) {
                abstractC1111c.mo4965d0();
                abstractC1111c.mo4968k0();
            } else {
                abstractC1111c.mo4962b();
                while (abstractC1111c.mo4970n()) {
                    C0375a c0375aM3996a = m3996a(abstractC1111c, c7698i);
                    if (c0375aM3996a != null) {
                        c0375a = c0375aM3996a;
                    }
                }
                abstractC1111c.mo4967k();
            }
        }
        return c0375a;
    }
}
