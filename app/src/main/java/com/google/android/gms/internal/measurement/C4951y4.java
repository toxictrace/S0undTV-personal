package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4951y4 extends C4856o {

    /* JADX INFO: renamed from: o */
    private final C4748c f21691o;

    public C4951y4(C4748c c4748c) {
        this.f21691o = c4748c;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.measurement.C4856o, com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: o */
    public final InterfaceC4883r mo24548o(String str, C4676T1 c4676t1, List list) {
        switch (str.hashCode()) {
            case 21624207:
                if (str.equals("getEventName")) {
                    AbstractC4913u2.m24962a("getEventName", 0, list);
                    return new C4919v(this.f21691o.m24423c().m24383b());
                }
                break;
            case 45521504:
                if (str.equals("getTimestamp")) {
                    AbstractC4913u2.m24962a("getTimestamp", 0, list);
                    return new C4811j(Double.valueOf(this.f21691o.m24423c().m24382a()));
                }
                break;
            case 146575578:
                if (str.equals("getParamValue")) {
                    AbstractC4913u2.m24962a("getParamValue", 1, list);
                    return AbstractC4693V2.m24043a(this.f21691o.m24423c().m24386e(c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24541b()));
                }
                break;
            case 700587132:
                if (str.equals("getParams")) {
                    AbstractC4913u2.m24962a("getParams", 0, list);
                    Map mapM24387f = this.f21691o.m24423c().m24387f();
                    C4856o c4856o = new C4856o();
                    for (String str2 : mapM24387f.keySet()) {
                        c4856o.mo24547n(str2, AbstractC4693V2.m24043a(mapM24387f.get(str2)));
                    }
                    return c4856o;
                }
                break;
            case 920706790:
                if (str.equals("setParamValue")) {
                    AbstractC4913u2.m24962a("setParamValue", 2, list);
                    String strMo24541b = c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24541b();
                    InterfaceC4883r interfaceC4883rM23996a = c4676t1.m23996a((InterfaceC4883r) list.get(1));
                    this.f21691o.m24423c().m24385d(strMo24541b, AbstractC4913u2.m24971j(interfaceC4883rM23996a));
                    return interfaceC4883rM23996a;
                }
                break;
            case 1570616835:
                if (str.equals("setEventName")) {
                    AbstractC4913u2.m24962a("setEventName", 1, list);
                    InterfaceC4883r interfaceC4883rM23996a2 = c4676t1.m23996a((InterfaceC4883r) list.get(0));
                    if (InterfaceC4883r.f21544c.equals(interfaceC4883rM23996a2) || InterfaceC4883r.f21545d.equals(interfaceC4883rM23996a2)) {
                        throw new IllegalArgumentException("Illegal event name");
                    }
                    this.f21691o.m24423c().m24384c(interfaceC4883rM23996a2.mo24541b());
                    return new C4919v(interfaceC4883rM23996a2.mo24541b());
                }
                break;
        }
        return super.mo24548o(str, c4676t1, list);
    }
}
