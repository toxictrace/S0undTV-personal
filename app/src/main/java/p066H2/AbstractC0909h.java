package p066H2;

import org.joda.time.DateTimeConstants;
import p039E2.InterfaceC0377c;
import p075I2.AbstractC1111c;
import p084J2.AbstractC1268g;
import p447w2.C7698i;

/* JADX INFO: renamed from: H2.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0909h {

    /* JADX INFO: renamed from: a */
    private static final AbstractC1111c.a f3557a = AbstractC1111c.a.m4974a("ty", "d");

    /* JADX INFO: renamed from: a */
    static InterfaceC0377c m4000a(AbstractC1111c abstractC1111c, C7698i c7698i) {
        InterfaceC0377c interfaceC0377cM3998a;
        String strMo4959V;
        abstractC1111c.mo4963c();
        byte b9 = 2;
        int iMo4957J = 2;
        while (true) {
            interfaceC0377cM3998a = null;
            if (!abstractC1111c.mo4970n()) {
                strMo4959V = null;
                break;
            }
            int iMo4964c0 = abstractC1111c.mo4964c0(f3557a);
            if (iMo4964c0 == 0) {
                strMo4959V = abstractC1111c.mo4959V();
                break;
            }
            if (iMo4964c0 != 1) {
                abstractC1111c.mo4965d0();
                abstractC1111c.mo4968k0();
            } else {
                iMo4957J = abstractC1111c.mo4957J();
            }
        }
        if (strMo4959V == null) {
            return null;
        }
        switch (strMo4959V.hashCode()) {
            case 3239:
                b9 = !strMo4959V.equals("el") ? (byte) -1 : (byte) 0;
                break;
            case 3270:
                b9 = !strMo4959V.equals("fl") ? (byte) -1 : (byte) 1;
                break;
            case 3295:
                if (!strMo4959V.equals("gf")) {
                    b9 = -1;
                }
                break;
            case 3307:
                b9 = !strMo4959V.equals("gr") ? (byte) -1 : (byte) 3;
                break;
            case 3308:
                b9 = !strMo4959V.equals("gs") ? (byte) -1 : (byte) 4;
                break;
            case 3488:
                b9 = !strMo4959V.equals("mm") ? (byte) -1 : (byte) 5;
                break;
            case 3633:
                b9 = !strMo4959V.equals("rc") ? (byte) -1 : (byte) 6;
                break;
            case 3634:
                b9 = !strMo4959V.equals("rd") ? (byte) -1 : (byte) 7;
                break;
            case 3646:
                b9 = !strMo4959V.equals("rp") ? (byte) -1 : (byte) 8;
                break;
            case 3669:
                b9 = !strMo4959V.equals("sh") ? (byte) -1 : (byte) 9;
                break;
            case 3679:
                b9 = !strMo4959V.equals("sr") ? (byte) -1 : (byte) 10;
                break;
            case 3681:
                b9 = !strMo4959V.equals("st") ? (byte) -1 : (byte) 11;
                break;
            case 3705:
                b9 = !strMo4959V.equals("tm") ? (byte) -1 : (byte) 12;
                break;
            case 3710:
                b9 = !strMo4959V.equals("tr") ? (byte) -1 : (byte) 13;
                break;
            default:
                b9 = -1;
                break;
        }
        switch (b9) {
            case 0:
                interfaceC0377cM3998a = AbstractC0907f.m3998a(abstractC1111c, c7698i, iMo4957J);
                break;
            case 1:
                interfaceC0377cM3998a = AbstractC0896I.m3967a(abstractC1111c, c7698i);
                break;
            case 2:
                interfaceC0377cM3998a = AbstractC0917p.m4017a(abstractC1111c, c7698i);
                break;
            case 3:
                interfaceC0377cM3998a = AbstractC0897J.m3968a(abstractC1111c, c7698i);
                break;
            case 4:
                interfaceC0377cM3998a = AbstractC0918q.m4018a(abstractC1111c, c7698i);
                break;
            case 5:
                interfaceC0377cM3998a = AbstractC0926y.m4046a(abstractC1111c);
                c7698i.m35380a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case 6:
                interfaceC0377cM3998a = AbstractC0891D.m3962a(abstractC1111c, c7698i);
                break;
            case 7:
                interfaceC0377cM3998a = AbstractC0893F.m3964a(abstractC1111c, c7698i);
                break;
            case 8:
                interfaceC0377cM3998a = AbstractC0892E.m3963a(abstractC1111c, c7698i);
                break;
            case DateTimeConstants.SEPTEMBER /* 9 */:
                interfaceC0377cM3998a = AbstractC0898K.m3969a(abstractC1111c, c7698i);
                break;
            case DateTimeConstants.OCTOBER /* 10 */:
                interfaceC0377cM3998a = AbstractC0890C.m3961a(abstractC1111c, c7698i, iMo4957J);
                break;
            case DateTimeConstants.NOVEMBER /* 11 */:
                interfaceC0377cM3998a = AbstractC0899L.m3970a(abstractC1111c, c7698i);
                break;
            case DateTimeConstants.DECEMBER /* 12 */:
                interfaceC0377cM3998a = AbstractC0900M.m3971a(abstractC1111c, c7698i);
                break;
            case 13:
                interfaceC0377cM3998a = AbstractC0904c.m3984h(abstractC1111c, c7698i);
                break;
            default:
                AbstractC1268g.m5461c("Unknown shape type " + strMo4959V);
                break;
        }
        while (abstractC1111c.mo4970n()) {
            abstractC1111c.mo4968k0();
        }
        abstractC1111c.mo4969m();
        return interfaceC0377cM3998a;
    }
}
