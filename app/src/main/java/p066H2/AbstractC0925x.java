package p066H2;

import p030D2.C0311d;
import p030D2.C0315h;
import p039E2.C0383i;
import p075I2.AbstractC1111c;
import p084J2.AbstractC1268g;
import p447w2.C7698i;

/* JADX INFO: renamed from: H2.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0925x {
    /* JADX INFO: renamed from: a */
    static C0383i m4045a(AbstractC1111c abstractC1111c, C7698i c7698i) {
        abstractC1111c.mo4963c();
        C0383i.a aVar = null;
        C0315h c0315hM3995k = null;
        C0311d c0311dM3992h = null;
        boolean zMo4971r = false;
        while (abstractC1111c.mo4970n()) {
            String strMo4958O = abstractC1111c.mo4958O();
            strMo4958O.getClass();
            switch (strMo4958O) {
                case "o":
                    c0311dM3992h = AbstractC0905d.m3992h(abstractC1111c, c7698i);
                    break;
                case "pt":
                    c0315hM3995k = AbstractC0905d.m3995k(abstractC1111c, c7698i);
                    break;
                case "inv":
                    zMo4971r = abstractC1111c.mo4971r();
                    break;
                case "mode":
                    String strMo4959V = abstractC1111c.mo4959V();
                    strMo4959V.getClass();
                    switch (strMo4959V) {
                        case "a":
                            aVar = C0383i.a.MASK_MODE_ADD;
                            break;
                        case "i":
                            c7698i.m35380a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            aVar = C0383i.a.MASK_MODE_INTERSECT;
                            break;
                        case "n":
                            aVar = C0383i.a.MASK_MODE_NONE;
                            break;
                        case "s":
                            aVar = C0383i.a.MASK_MODE_SUBTRACT;
                            break;
                        default:
                            AbstractC1268g.m5461c("Unknown mask mode " + strMo4958O + ". Defaulting to Add.");
                            aVar = C0383i.a.MASK_MODE_ADD;
                            break;
                    }
                    break;
                default:
                    abstractC1111c.mo4968k0();
                    break;
            }
        }
        abstractC1111c.mo4969m();
        return new C0383i(aVar, c0315hM3995k, c0311dM3992h, zMo4971r);
    }
}
