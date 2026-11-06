package p066H2;

import android.graphics.Color;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.joda.time.DateTimeConstants;
import p030D2.C0309b;
import p030D2.C0317j;
import p030D2.C0318k;
import p030D2.C0321n;
import p039E2.C0375a;
import p039E2.EnumC0382h;
import p039E2.InterfaceC0377c;
import p048F2.C0477e;
import p075I2.AbstractC1111c;
import p084J2.AbstractC1287z;
import p093K2.C1387a;
import p447w2.C7698i;

/* JADX INFO: renamed from: H2.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0923v {

    /* JADX INFO: renamed from: a */
    private static final AbstractC1111c.a f3590a = AbstractC1111c.a.m4974a("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd", "ao", "bm");

    /* JADX INFO: renamed from: b */
    private static final AbstractC1111c.a f3591b = AbstractC1111c.a.m4974a("d", "a");

    /* JADX INFO: renamed from: c */
    private static final AbstractC1111c.a f3592c = AbstractC1111c.a.m4974a("ty", "nm");

    /* JADX INFO: renamed from: H2.v$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f3593a;

        static {
            int[] iArr = new int[C0477e.b.values().length];
            f3593a = iArr;
            try {
                iArr[C0477e.b.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3593a[C0477e.b.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C0477e m4037a(AbstractC1111c abstractC1111c, C7698i c7698i) {
        float f9;
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        C0477e.b bVar = C0477e.b.NONE;
        EnumC0382h enumC0382h = EnumC0382h.NORMAL;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        abstractC1111c.mo4963c();
        boolean z8 = false;
        C0477e.b bVar2 = bVar;
        EnumC0382h enumC0382h2 = enumC0382h;
        float fMo4972v = 0.0f;
        float fM35385f = 0.0f;
        float fMo4972v2 = 0.0f;
        float fMo4972v3 = 0.0f;
        float fMo4972v4 = 0.0f;
        String strMo4959V = null;
        C0317j c0317jM3988d = null;
        C0318k c0318kM3974a = null;
        C0309b c0309bM3990f = null;
        C0375a c0375aM3997b = null;
        C0911j c0911jM4008b = null;
        long jMo4957J = 0;
        int iMo4957J = 0;
        int iMo4957J2 = 0;
        int color = 0;
        boolean zMo4971r = false;
        long jMo4957J2 = -1;
        float fMo4972v5 = 1.0f;
        String strMo4959V2 = "UNSET";
        String strMo4959V3 = null;
        C0321n c0321n = null;
        C0477e.a aVar = null;
        boolean z9 = false;
        while (abstractC1111c.mo4970n()) {
            switch (abstractC1111c.mo4964c0(f3590a)) {
                case 0:
                    strMo4959V2 = abstractC1111c.mo4959V();
                    z8 = false;
                    break;
                case 1:
                    jMo4957J = abstractC1111c.mo4957J();
                    z8 = false;
                    break;
                case 2:
                    strMo4959V = abstractC1111c.mo4959V();
                    z8 = false;
                    break;
                case 3:
                    f9 = fMo4972v5;
                    int iMo4957J3 = abstractC1111c.mo4957J();
                    aVar = C0477e.a.UNKNOWN;
                    if (iMo4957J3 < aVar.ordinal()) {
                        aVar = C0477e.a.values()[iMo4957J3];
                    }
                    fMo4972v5 = f9;
                    z8 = false;
                    break;
                case 4:
                    jMo4957J2 = abstractC1111c.mo4957J();
                    z8 = false;
                    break;
                case 5:
                    iMo4957J = (int) (abstractC1111c.mo4957J() * AbstractC1287z.m5538e());
                    z8 = false;
                    break;
                case 6:
                    iMo4957J2 = (int) (abstractC1111c.mo4957J() * AbstractC1287z.m5538e());
                    z8 = false;
                    break;
                case 7:
                    color = Color.parseColor(abstractC1111c.mo4959V());
                    z8 = false;
                    break;
                case 8:
                    c0321n = AbstractC0904c.m3984h(abstractC1111c, c7698i);
                    z8 = false;
                    break;
                case DateTimeConstants.SEPTEMBER /* 9 */:
                    f9 = fMo4972v5;
                    int iMo4957J4 = abstractC1111c.mo4957J();
                    if (iMo4957J4 >= C0477e.b.values().length) {
                        c7698i.m35380a("Unsupported matte type: " + iMo4957J4);
                    } else {
                        bVar2 = C0477e.b.values()[iMo4957J4];
                        int i8 = a.f3593a[bVar2.ordinal()];
                        if (i8 == 1) {
                            c7698i.m35380a("Unsupported matte type: Luma");
                        } else if (i8 == 2) {
                            c7698i.m35380a("Unsupported matte type: Luma Inverted");
                        }
                        c7698i.m35397r(1);
                    }
                    fMo4972v5 = f9;
                    z8 = false;
                    break;
                case DateTimeConstants.OCTOBER /* 10 */:
                    f9 = fMo4972v5;
                    abstractC1111c.mo4962b();
                    while (abstractC1111c.mo4970n()) {
                        arrayList.add(AbstractC0925x.m4045a(abstractC1111c, c7698i));
                    }
                    c7698i.m35397r(arrayList.size());
                    abstractC1111c.mo4967k();
                    fMo4972v5 = f9;
                    z8 = false;
                    break;
                case DateTimeConstants.NOVEMBER /* 11 */:
                    f9 = fMo4972v5;
                    abstractC1111c.mo4962b();
                    while (abstractC1111c.mo4970n()) {
                        InterfaceC0377c interfaceC0377cM4000a = AbstractC0909h.m4000a(abstractC1111c, c7698i);
                        if (interfaceC0377cM4000a != null) {
                            arrayList2.add(interfaceC0377cM4000a);
                        }
                    }
                    abstractC1111c.mo4967k();
                    fMo4972v5 = f9;
                    z8 = false;
                    break;
                case DateTimeConstants.DECEMBER /* 12 */:
                    f9 = fMo4972v5;
                    abstractC1111c.mo4963c();
                    while (abstractC1111c.mo4970n()) {
                        int iMo4964c0 = abstractC1111c.mo4964c0(f3591b);
                        if (iMo4964c0 == 0) {
                            c0317jM3988d = AbstractC0905d.m3988d(abstractC1111c, c7698i);
                        } else if (iMo4964c0 != 1) {
                            abstractC1111c.mo4965d0();
                            abstractC1111c.mo4968k0();
                        } else {
                            abstractC1111c.mo4962b();
                            if (abstractC1111c.mo4970n()) {
                                c0318kM3974a = AbstractC0903b.m3974a(abstractC1111c, c7698i);
                            }
                            while (abstractC1111c.mo4970n()) {
                                abstractC1111c.mo4968k0();
                            }
                            abstractC1111c.mo4967k();
                        }
                    }
                    abstractC1111c.mo4969m();
                    fMo4972v5 = f9;
                    z8 = false;
                    break;
                case 13:
                    f9 = fMo4972v5;
                    abstractC1111c.mo4962b();
                    ArrayList arrayList3 = new ArrayList();
                    while (abstractC1111c.mo4970n()) {
                        abstractC1111c.mo4963c();
                        while (abstractC1111c.mo4970n()) {
                            int iMo4964c1 = abstractC1111c.mo4964c0(f3592c);
                            if (iMo4964c1 == 0) {
                                int iMo4957J5 = abstractC1111c.mo4957J();
                                if (iMo4957J5 == 29) {
                                    c0375aM3997b = AbstractC0906e.m3997b(abstractC1111c, c7698i);
                                } else if (iMo4957J5 == 25) {
                                    c0911jM4008b = new C0912k().m4008b(abstractC1111c, c7698i);
                                }
                            } else if (iMo4964c1 != 1) {
                                abstractC1111c.mo4965d0();
                                abstractC1111c.mo4968k0();
                            } else {
                                arrayList3.add(abstractC1111c.mo4959V());
                            }
                        }
                        abstractC1111c.mo4969m();
                    }
                    abstractC1111c.mo4967k();
                    c7698i.m35380a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    fMo4972v5 = f9;
                    z8 = false;
                    break;
                case 14:
                    fMo4972v5 = (float) abstractC1111c.mo4972v();
                    z8 = false;
                    break;
                case 15:
                    fMo4972v4 = (float) abstractC1111c.mo4972v();
                    z8 = false;
                    break;
                case 16:
                    f9 = fMo4972v5;
                    fMo4972v2 = (float) (abstractC1111c.mo4972v() * ((double) AbstractC1287z.m5538e()));
                    fMo4972v5 = f9;
                    z8 = false;
                    break;
                case 17:
                    f9 = fMo4972v5;
                    fMo4972v3 = (float) (abstractC1111c.mo4972v() * ((double) AbstractC1287z.m5538e()));
                    fMo4972v5 = f9;
                    z8 = false;
                    break;
                case 18:
                    fMo4972v = (float) abstractC1111c.mo4972v();
                    break;
                case 19:
                    fM35385f = (float) abstractC1111c.mo4972v();
                    break;
                case 20:
                    c0309bM3990f = AbstractC0905d.m3990f(abstractC1111c, c7698i, z8);
                    break;
                case 21:
                    strMo4959V3 = abstractC1111c.mo4959V();
                    break;
                case 22:
                    zMo4971r = abstractC1111c.mo4971r();
                    break;
                case 23:
                    z9 = abstractC1111c.mo4957J() != 1 ? z8 : true;
                    break;
                case DateTimeConstants.HOURS_PER_DAY /* 24 */:
                    int iMo4957J6 = abstractC1111c.mo4957J();
                    if (iMo4957J6 < EnumC0382h.values().length) {
                        enumC0382h2 = EnumC0382h.values()[iMo4957J6];
                    } else {
                        c7698i.m35380a("Unsupported Blend Mode: " + iMo4957J6);
                        enumC0382h2 = EnumC0382h.NORMAL;
                    }
                    break;
                default:
                    abstractC1111c.mo4965d0();
                    abstractC1111c.mo4968k0();
                    f9 = fMo4972v5;
                    fMo4972v5 = f9;
                    z8 = false;
                    break;
            }
        }
        float f10 = fMo4972v5;
        abstractC1111c.mo4969m();
        ArrayList arrayList4 = new ArrayList();
        if (fMo4972v > 0.0f) {
            arrayList4.add(new C1387a(c7698i, fValueOf, fValueOf, null, 0.0f, Float.valueOf(fMo4972v)));
        }
        if (fM35385f <= 0.0f) {
            fM35385f = c7698i.m35385f();
        }
        arrayList4.add(new C1387a(c7698i, fValueOf2, fValueOf2, null, fMo4972v, Float.valueOf(fM35385f)));
        arrayList4.add(new C1387a(c7698i, fValueOf, fValueOf, null, fM35385f, Float.valueOf(Float.MAX_VALUE)));
        if (strMo4959V2.endsWith(".ai") || "ai".equals(strMo4959V3)) {
            c7698i.m35380a("Convert your Illustrator layers to shape layers.");
        }
        if (z9 != 0) {
            if (c0321n == null) {
                c0321n = new C0321n();
            }
            c0321n.m1321p(z9);
        }
        return new C0477e(arrayList2, c7698i, strMo4959V2, jMo4957J, aVar, jMo4957J2, strMo4959V, arrayList, c0321n, iMo4957J, iMo4957J2, color, f10, fMo4972v4, fMo4972v2, fMo4972v3, c0317jM3988d, c0318kM3974a, arrayList4, bVar2, c0309bM3990f, zMo4971r, c0375aM3997b, c0911jM4008b, enumC0382h2);
    }

    /* JADX INFO: renamed from: b */
    public static C0477e m4038b(C7698i c7698i) {
        Rect rectM35381b = c7698i.m35381b();
        List list = Collections.EMPTY_LIST;
        return new C0477e(list, c7698i, "__container", -1L, C0477e.a.PRE_COMP, -1L, null, list, new C0321n(), 0, 0, 0, 0.0f, 0.0f, rectM35381b.width(), rectM35381b.height(), null, null, list, C0477e.b.NONE, null, false, null, null, EnumC0382h.NORMAL);
    }
}
