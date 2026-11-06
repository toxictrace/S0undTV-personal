package p066H2;

import p030D2.C0308a;
import p030D2.C0309b;
import p075I2.AbstractC1111c;
import p447w2.C7698i;

/* JADX INFO: renamed from: H2.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0912k {

    /* JADX INFO: renamed from: f */
    private static final AbstractC1111c.a f3565f = AbstractC1111c.a.m4974a("ef");

    /* JADX INFO: renamed from: g */
    private static final AbstractC1111c.a f3566g = AbstractC1111c.a.m4974a("nm", "v");

    /* JADX INFO: renamed from: a */
    private C0308a f3567a;

    /* JADX INFO: renamed from: b */
    private C0309b f3568b;

    /* JADX INFO: renamed from: c */
    private C0309b f3569c;

    /* JADX INFO: renamed from: d */
    private C0309b f3570d;

    /* JADX INFO: renamed from: e */
    private C0309b f3571e;

    /* JADX INFO: renamed from: a */
    private void m4007a(AbstractC1111c abstractC1111c, C7698i c7698i) {
        abstractC1111c.mo4963c();
        String strMo4959V = "";
        while (abstractC1111c.mo4970n()) {
            int iMo4964c0 = abstractC1111c.mo4964c0(f3566g);
            if (iMo4964c0 != 0) {
                if (iMo4964c0 == 1) {
                    strMo4959V.getClass();
                    switch (strMo4959V) {
                        case "Distance":
                            this.f3570d = AbstractC0905d.m3989e(abstractC1111c, c7698i);
                            break;
                        case "Opacity":
                            this.f3568b = AbstractC0905d.m3990f(abstractC1111c, c7698i, false);
                            break;
                        case "Direction":
                            this.f3569c = AbstractC0905d.m3990f(abstractC1111c, c7698i, false);
                            break;
                        case "Shadow Color":
                            this.f3567a = AbstractC0905d.m3987c(abstractC1111c, c7698i);
                            break;
                        case "Softness":
                            this.f3571e = AbstractC0905d.m3989e(abstractC1111c, c7698i);
                            break;
                        default:
                            abstractC1111c.mo4968k0();
                            break;
                    }
                } else {
                    abstractC1111c.mo4965d0();
                    abstractC1111c.mo4968k0();
                }
            } else {
                strMo4959V = abstractC1111c.mo4959V();
            }
        }
        abstractC1111c.mo4969m();
    }

    /* JADX INFO: renamed from: b */
    C0911j m4008b(AbstractC1111c abstractC1111c, C7698i c7698i) {
        C0309b c0309b;
        C0309b c0309b2;
        C0309b c0309b3;
        C0309b c0309b4;
        while (abstractC1111c.mo4970n()) {
            if (abstractC1111c.mo4964c0(f3565f) != 0) {
                abstractC1111c.mo4965d0();
                abstractC1111c.mo4968k0();
            } else {
                abstractC1111c.mo4962b();
                while (abstractC1111c.mo4970n()) {
                    m4007a(abstractC1111c, c7698i);
                }
                abstractC1111c.mo4967k();
            }
        }
        C0308a c0308a = this.f3567a;
        if (c0308a == null || (c0309b = this.f3568b) == null || (c0309b2 = this.f3569c) == null || (c0309b3 = this.f3570d) == null || (c0309b4 = this.f3571e) == null) {
            return null;
        }
        return new C0911j(c0308a, c0309b, c0309b2, c0309b3, c0309b4);
    }
}
