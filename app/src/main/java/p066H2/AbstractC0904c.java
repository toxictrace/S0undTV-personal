package p066H2;

import android.graphics.PointF;
import org.joda.time.DateTimeConstants;
import p030D2.C0309b;
import p030D2.C0311d;
import p030D2.C0312e;
import p030D2.C0314g;
import p030D2.C0316i;
import p030D2.C0321n;
import p030D2.InterfaceC0322o;
import p075I2.AbstractC1111c;
import p093K2.C1387a;
import p093K2.C1390d;
import p447w2.C7698i;

/* JADX INFO: renamed from: H2.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0904c {

    /* JADX INFO: renamed from: a */
    private static final AbstractC1111c.a f3551a = AbstractC1111c.a.m4974a("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa", "rx", "ry");

    /* JADX INFO: renamed from: b */
    private static final AbstractC1111c.a f3552b = AbstractC1111c.a.m4974a("k");

    /* JADX INFO: renamed from: a */
    private static void m3977a(C0309b c0309b, C7698i c7698i) {
        Float fValueOf = Float.valueOf(0.0f);
        if (c0309b.mo1298b().isEmpty()) {
            c0309b.mo1298b().add(new C1387a(c7698i, fValueOf, fValueOf, null, 0.0f, Float.valueOf(c7698i.m35385f())));
        } else if (((C1387a) c0309b.mo1298b().get(0)).f5779b == null) {
            c0309b.mo1298b().set(0, new C1387a(c7698i, fValueOf, fValueOf, null, 0.0f, Float.valueOf(c7698i.m35385f())));
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m3978b(C0312e c0312e) {
        if (c0312e != null) {
            return c0312e.mo1299c() && ((PointF) ((C1387a) c0312e.mo1298b().get(0)).f5779b).equals(0.0f, 0.0f);
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m3979c(InterfaceC0322o interfaceC0322o) {
        if (interfaceC0322o != null) {
            return !(interfaceC0322o instanceof C0316i) && interfaceC0322o.mo1299c() && ((PointF) ((C1387a) interfaceC0322o.mo1298b().get(0)).f5779b).equals(0.0f, 0.0f);
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    private static boolean m3980d(C0309b c0309b) {
        if (c0309b != null) {
            return c0309b.mo1299c() && ((Float) ((C1387a) c0309b.mo1298b().get(0)).f5779b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    private static boolean m3981e(C0314g c0314g) {
        if (c0314g != null) {
            return c0314g.mo1299c() && ((C1390d) ((C1387a) c0314g.mo1298b().get(0)).f5779b).m6333a(1.0f, 1.0f);
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    private static boolean m3982f(C0309b c0309b) {
        if (c0309b != null) {
            return c0309b.mo1299c() && ((Float) ((C1387a) c0309b.mo1298b().get(0)).f5779b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    private static boolean m3983g(C0309b c0309b) {
        if (c0309b != null) {
            return c0309b.mo1299c() && ((Float) ((C1387a) c0309b.mo1298b().get(0)).f5779b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public static C0321n m3984h(AbstractC1111c abstractC1111c, C7698i c7698i) {
        boolean z8 = abstractC1111c.mo4960Y() == AbstractC1111c.b.BEGIN_OBJECT;
        if (z8) {
            abstractC1111c.mo4963c();
        }
        C0312e c0312eM3972a = null;
        InterfaceC0322o interfaceC0322oM3973b = null;
        C0309b c0309bM3990f = null;
        C0314g c0314gM3994j = null;
        C0309b c0309bM3990f2 = null;
        C0309b c0309bM3990f3 = null;
        C0309b c0309bM3990f4 = null;
        C0309b c0309bM3990f5 = null;
        C0309b c0309bM3990f6 = null;
        C0311d c0311dM3992h = null;
        C0309b c0309bM3990f7 = null;
        C0309b c0309bM3990f8 = null;
        while (abstractC1111c.mo4970n()) {
            switch (abstractC1111c.mo4964c0(f3551a)) {
                case 0:
                    abstractC1111c.mo4963c();
                    while (abstractC1111c.mo4970n()) {
                        if (abstractC1111c.mo4964c0(f3552b) != 0) {
                            abstractC1111c.mo4965d0();
                            abstractC1111c.mo4968k0();
                        } else {
                            c0312eM3972a = AbstractC0902a.m3972a(abstractC1111c, c7698i);
                        }
                    }
                    abstractC1111c.mo4969m();
                    break;
                case 1:
                    interfaceC0322oM3973b = AbstractC0902a.m3973b(abstractC1111c, c7698i);
                    break;
                case 2:
                    c0314gM3994j = AbstractC0905d.m3994j(abstractC1111c, c7698i);
                    break;
                case 3:
                    c0309bM3990f6 = AbstractC0905d.m3990f(abstractC1111c, c7698i, false);
                    m3977a(c0309bM3990f6, c7698i);
                    break;
                case 4:
                    c0309bM3990f = AbstractC0905d.m3990f(abstractC1111c, c7698i, false);
                    m3977a(c0309bM3990f, c7698i);
                    break;
                case 5:
                    c0311dM3992h = AbstractC0905d.m3992h(abstractC1111c, c7698i);
                    break;
                case 6:
                    c0309bM3990f7 = AbstractC0905d.m3990f(abstractC1111c, c7698i, false);
                    break;
                case 7:
                    c0309bM3990f8 = AbstractC0905d.m3990f(abstractC1111c, c7698i, false);
                    break;
                case 8:
                    c0309bM3990f2 = AbstractC0905d.m3990f(abstractC1111c, c7698i, false);
                    break;
                case DateTimeConstants.SEPTEMBER /* 9 */:
                    c0309bM3990f3 = AbstractC0905d.m3990f(abstractC1111c, c7698i, false);
                    break;
                case DateTimeConstants.OCTOBER /* 10 */:
                    c0309bM3990f4 = AbstractC0905d.m3990f(abstractC1111c, c7698i, false);
                    m3977a(c0309bM3990f4, c7698i);
                    break;
                case DateTimeConstants.NOVEMBER /* 11 */:
                    c0309bM3990f5 = AbstractC0905d.m3990f(abstractC1111c, c7698i, false);
                    m3977a(c0309bM3990f5, c7698i);
                    break;
                default:
                    abstractC1111c.mo4965d0();
                    abstractC1111c.mo4968k0();
                    break;
            }
        }
        if (z8) {
            abstractC1111c.mo4969m();
        }
        return new C0321n(m3978b(c0312eM3972a) ? null : c0312eM3972a, m3979c(interfaceC0322oM3973b) ? null : interfaceC0322oM3973b, m3981e(c0314gM3994j) ? null : c0314gM3994j, m3980d(c0309bM3990f) ? null : c0309bM3990f, c0311dM3992h, c0309bM3990f7, c0309bM3990f8, m3983g(c0309bM3990f2) ? null : c0309bM3990f2, m3982f(c0309bM3990f3) ? null : c0309bM3990f3, m3980d(c0309bM3990f4) ? null : c0309bM3990f4, m3980d(c0309bM3990f5) ? null : c0309bM3990f5, m3980d(c0309bM3990f6) ? null : c0309bM3990f6);
    }
}
