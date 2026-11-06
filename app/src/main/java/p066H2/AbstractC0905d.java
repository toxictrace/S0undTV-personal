package p066H2;

import java.util.List;
import p030D2.C0308a;
import p030D2.C0309b;
import p030D2.C0310c;
import p030D2.C0311d;
import p030D2.C0313f;
import p030D2.C0314g;
import p030D2.C0315h;
import p030D2.C0317j;
import p075I2.AbstractC1111c;
import p084J2.AbstractC1287z;
import p447w2.C7698i;

/* JADX INFO: renamed from: H2.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0905d {
    /* JADX INFO: renamed from: a */
    private static List m3985a(AbstractC1111c abstractC1111c, float f9, C7698i c7698i, InterfaceC0901N interfaceC0901N) {
        return AbstractC0922u.m4035a(abstractC1111c, c7698i, f9, interfaceC0901N, false);
    }

    /* JADX INFO: renamed from: b */
    private static List m3986b(AbstractC1111c abstractC1111c, C7698i c7698i, InterfaceC0901N interfaceC0901N) {
        return AbstractC0922u.m4035a(abstractC1111c, c7698i, 1.0f, interfaceC0901N, false);
    }

    /* JADX INFO: renamed from: c */
    static C0308a m3987c(AbstractC1111c abstractC1111c, C7698i c7698i) {
        return new C0308a(m3986b(abstractC1111c, c7698i, C0908g.f3556a));
    }

    /* JADX INFO: renamed from: d */
    static C0317j m3988d(AbstractC1111c abstractC1111c, C7698i c7698i) {
        return new C0317j(m3985a(abstractC1111c, AbstractC1287z.m5538e(), c7698i, C0910i.f3558a));
    }

    /* JADX INFO: renamed from: e */
    public static C0309b m3989e(AbstractC1111c abstractC1111c, C7698i c7698i) {
        return m3990f(abstractC1111c, c7698i, true);
    }

    /* JADX INFO: renamed from: f */
    public static C0309b m3990f(AbstractC1111c abstractC1111c, C7698i c7698i, boolean z8) {
        return new C0309b(m3985a(abstractC1111c, z8 ? AbstractC1287z.m5538e() : 1.0f, c7698i, C0913l.f3572a));
    }

    /* JADX INFO: renamed from: g */
    static C0310c m3991g(AbstractC1111c abstractC1111c, C7698i c7698i, int i8) {
        return new C0310c(m3986b(abstractC1111c, c7698i, new C0916o(i8)));
    }

    /* JADX INFO: renamed from: h */
    static C0311d m3992h(AbstractC1111c abstractC1111c, C7698i c7698i) {
        return new C0311d(m3986b(abstractC1111c, c7698i, C0919r.f3582a));
    }

    /* JADX INFO: renamed from: i */
    static C0313f m3993i(AbstractC1111c abstractC1111c, C7698i c7698i) {
        return new C0313f(AbstractC0922u.m4035a(abstractC1111c, c7698i, AbstractC1287z.m5538e(), C0889B.f3533a, true));
    }

    /* JADX INFO: renamed from: j */
    static C0314g m3994j(AbstractC1111c abstractC1111c, C7698i c7698i) {
        return new C0314g(m3986b(abstractC1111c, c7698i, C0894G.f3538a));
    }

    /* JADX INFO: renamed from: k */
    static C0315h m3995k(AbstractC1111c abstractC1111c, C7698i c7698i) {
        return new C0315h(m3985a(abstractC1111c, AbstractC1287z.m5538e(), c7698i, C0895H.f3539a));
    }
}
