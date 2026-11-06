package p066H2;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.joda.time.DateTimeConstants;
import p021C2.C0252c;
import p021C2.C0253d;
import p021C2.C0257h;
import p048F2.C0477e;
import p075I2.AbstractC1111c;
import p084J2.AbstractC1268g;
import p084J2.AbstractC1287z;
import p408s.C7169i;
import p408s.C7177q;
import p447w2.C7698i;
import p447w2.C7711v;

/* JADX INFO: renamed from: H2.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0924w {

    /* JADX INFO: renamed from: a */
    private static final AbstractC1111c.a f3594a = AbstractC1111c.a.m4974a("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");

    /* JADX INFO: renamed from: b */
    static AbstractC1111c.a f3595b = AbstractC1111c.a.m4974a("id", "layers", "w", "h", "p", "u");

    /* JADX INFO: renamed from: c */
    private static final AbstractC1111c.a f3596c = AbstractC1111c.a.m4974a("list");

    /* JADX INFO: renamed from: d */
    private static final AbstractC1111c.a f3597d = AbstractC1111c.a.m4974a("cm", "tm", "dr");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0044. Please report as an issue. */
    /* JADX INFO: renamed from: a */
    public static C7698i m4039a(AbstractC1111c abstractC1111c) {
        abstractC1111c = abstractC1111c;
        float fM5538e = AbstractC1287z.m5538e();
        C7169i c7169i = new C7169i();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        C7177q c7177q = new C7177q();
        C7698i c7698i = new C7698i();
        abstractC1111c.mo4963c();
        float fMo4972v = 0.0f;
        float fMo4972v2 = 0.0f;
        float fMo4972v3 = 0.0f;
        int iMo4972v = 0;
        int iMo4972v2 = 0;
        while (abstractC1111c.mo4970n()) {
            switch (abstractC1111c.mo4964c0(f3594a)) {
                case 0:
                    iMo4972v2 = (int) abstractC1111c.mo4972v();
                    fM5538e = fM5538e;
                    break;
                case 1:
                    iMo4972v = (int) abstractC1111c.mo4972v();
                    fM5538e = fM5538e;
                    break;
                case 2:
                    fMo4972v = (float) abstractC1111c.mo4972v();
                    fM5538e = fM5538e;
                    break;
                case 3:
                    fMo4972v2 = ((float) abstractC1111c.mo4972v()) - 0.01f;
                    fM5538e = fM5538e;
                    break;
                case 4:
                    fMo4972v3 = (float) abstractC1111c.mo4972v();
                    fM5538e = fM5538e;
                    break;
                case 5:
                    String[] strArrSplit = abstractC1111c.mo4959V().split("\\.");
                    if (!AbstractC1287z.m5543j(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        c7698i.m35380a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    break;
                case 6:
                    m4043e(abstractC1111c, c7698i, arrayList, c7169i);
                    break;
                case 7:
                    m4040b(abstractC1111c, c7698i, map, map2);
                    break;
                case 8:
                    m4042d(abstractC1111c, map3);
                    break;
                case DateTimeConstants.SEPTEMBER /* 9 */:
                    m4041c(abstractC1111c, c7698i, c7177q);
                    break;
                case DateTimeConstants.OCTOBER /* 10 */:
                    m4044f(abstractC1111c, arrayList2);
                    break;
                default:
                    abstractC1111c.mo4965d0();
                    abstractC1111c.mo4968k0();
                    break;
            }
        }
        float f9 = fM5538e;
        c7698i.m35398s(new Rect(0, 0, (int) (iMo4972v2 * f9), (int) (iMo4972v * f9)), fMo4972v, fMo4972v2, fMo4972v3, arrayList, c7169i, map, map2, AbstractC1287z.m5538e(), c7177q, map3, arrayList2, iMo4972v2, iMo4972v);
        return c7698i;
    }

    /* JADX INFO: renamed from: b */
    private static void m4040b(AbstractC1111c abstractC1111c, C7698i c7698i, Map map, Map map2) {
        abstractC1111c.mo4962b();
        while (abstractC1111c.mo4970n()) {
            ArrayList arrayList = new ArrayList();
            C7169i c7169i = new C7169i();
            abstractC1111c.mo4963c();
            int iMo4957J = 0;
            int iMo4957J2 = 0;
            String strMo4959V = null;
            String strMo4959V2 = null;
            String strMo4959V3 = null;
            while (abstractC1111c.mo4970n()) {
                int iMo4964c0 = abstractC1111c.mo4964c0(f3595b);
                if (iMo4964c0 == 0) {
                    strMo4959V = abstractC1111c.mo4959V();
                } else if (iMo4964c0 == 1) {
                    abstractC1111c.mo4962b();
                    while (abstractC1111c.mo4970n()) {
                        C0477e c0477eM4037a = AbstractC0923v.m4037a(abstractC1111c, c7698i);
                        c7169i.m33835j(c0477eM4037a.m2292e(), c0477eM4037a);
                        arrayList.add(c0477eM4037a);
                    }
                    abstractC1111c.mo4967k();
                } else if (iMo4964c0 == 2) {
                    iMo4957J = abstractC1111c.mo4957J();
                } else if (iMo4964c0 == 3) {
                    iMo4957J2 = abstractC1111c.mo4957J();
                } else if (iMo4964c0 == 4) {
                    strMo4959V2 = abstractC1111c.mo4959V();
                } else if (iMo4964c0 != 5) {
                    abstractC1111c.mo4965d0();
                    abstractC1111c.mo4968k0();
                } else {
                    strMo4959V3 = abstractC1111c.mo4959V();
                }
            }
            abstractC1111c.mo4969m();
            if (strMo4959V2 != null) {
                C7711v c7711v = new C7711v(iMo4957J, iMo4957J2, strMo4959V, strMo4959V2, strMo4959V3);
                map2.put(c7711v.m35443e(), c7711v);
            } else {
                map.put(strMo4959V, arrayList);
            }
        }
        abstractC1111c.mo4967k();
    }

    /* JADX INFO: renamed from: c */
    private static void m4041c(AbstractC1111c abstractC1111c, C7698i c7698i, C7177q c7177q) {
        abstractC1111c.mo4962b();
        while (abstractC1111c.mo4970n()) {
            C0253d c0253dM4010a = AbstractC0914m.m4010a(abstractC1111c, c7698i);
            c7177q.m33886i(c0253dM4010a.hashCode(), c0253dM4010a);
        }
        abstractC1111c.mo4967k();
    }

    /* JADX INFO: renamed from: d */
    private static void m4042d(AbstractC1111c abstractC1111c, Map map) {
        abstractC1111c.mo4963c();
        while (abstractC1111c.mo4970n()) {
            if (abstractC1111c.mo4964c0(f3596c) != 0) {
                abstractC1111c.mo4965d0();
                abstractC1111c.mo4968k0();
            } else {
                abstractC1111c.mo4962b();
                while (abstractC1111c.mo4970n()) {
                    C0252c c0252cM4011a = AbstractC0915n.m4011a(abstractC1111c);
                    map.put(c0252cM4011a.m1072b(), c0252cM4011a);
                }
                abstractC1111c.mo4967k();
            }
        }
        abstractC1111c.mo4969m();
    }

    /* JADX INFO: renamed from: e */
    private static void m4043e(AbstractC1111c abstractC1111c, C7698i c7698i, List list, C7169i c7169i) {
        abstractC1111c.mo4962b();
        int i8 = 0;
        while (abstractC1111c.mo4970n()) {
            C0477e c0477eM4037a = AbstractC0923v.m4037a(abstractC1111c, c7698i);
            if (c0477eM4037a.m2294g() == C0477e.a.IMAGE) {
                i8++;
            }
            list.add(c0477eM4037a);
            c7169i.m33835j(c0477eM4037a.m2292e(), c0477eM4037a);
            if (i8 > 4) {
                AbstractC1268g.m5461c("You have " + i8 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        abstractC1111c.mo4967k();
    }

    /* JADX INFO: renamed from: f */
    private static void m4044f(AbstractC1111c abstractC1111c, List list) {
        abstractC1111c.mo4962b();
        while (abstractC1111c.mo4970n()) {
            abstractC1111c.mo4963c();
            float fMo4972v = 0.0f;
            String strMo4959V = null;
            float fMo4972v2 = 0.0f;
            while (abstractC1111c.mo4970n()) {
                int iMo4964c0 = abstractC1111c.mo4964c0(f3597d);
                if (iMo4964c0 == 0) {
                    strMo4959V = abstractC1111c.mo4959V();
                } else if (iMo4964c0 == 1) {
                    fMo4972v = (float) abstractC1111c.mo4972v();
                } else if (iMo4964c0 != 2) {
                    abstractC1111c.mo4965d0();
                    abstractC1111c.mo4968k0();
                } else {
                    fMo4972v2 = (float) abstractC1111c.mo4972v();
                }
            }
            abstractC1111c.mo4969m();
            list.add(new C0257h(strMo4959V, fMo4972v, fMo4972v2));
        }
        abstractC1111c.mo4967k();
    }
}
