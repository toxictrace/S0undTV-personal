package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.Z3 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4726Z3 extends AbstractC4820k {

    /* JADX INFO: renamed from: p */
    private final C4748c f21282p;

    public C4726Z3(C4748c c4748c) {
        super("internal.eventLogger");
        this.f21282p = c4748c;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4820k
    /* JADX INFO: renamed from: a */
    public final InterfaceC4883r mo23789a(C4676T1 c4676t1, List list) {
        AbstractC4913u2.m24962a(this.f21445n, 3, list);
        String strMo24541b = c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24541b();
        long jM24970i = (long) AbstractC4913u2.m24970i(c4676t1.m23996a((InterfaceC4883r) list.get(1)).mo24542d().doubleValue());
        InterfaceC4883r interfaceC4883rM23996a = c4676t1.m23996a((InterfaceC4883r) list.get(2));
        this.f21282p.m24425e(strMo24541b, jM24970i, interfaceC4883rM23996a instanceof C4856o ? AbstractC4913u2.m24972k((C4856o) interfaceC4883rM23996a) : new HashMap());
        return InterfaceC4883r.f21544c;
    }
}
