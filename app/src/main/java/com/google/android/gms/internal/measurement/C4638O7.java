package com.google.android.gms.internal.measurement;

import java.util.List;
import org.joda.time.DateTimeConstants;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.O7 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4638O7 extends AbstractC4820k {

    /* JADX INFO: renamed from: p */
    private final C4673S7 f21121p;

    public C4638O7(C4673S7 c4673s7) {
        super("internal.registerCallback");
        this.f21121p = c4673s7;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4820k
    /* JADX INFO: renamed from: a */
    public final InterfaceC4883r mo23789a(C4676T1 c4676t1, List list) {
        AbstractC4913u2.m24962a(this.f21445n, 3, list);
        String strMo24541b = c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24541b();
        InterfaceC4883r interfaceC4883rM23996a = c4676t1.m23996a((InterfaceC4883r) list.get(1));
        if (!(interfaceC4883rM23996a instanceof C4874q)) {
            throw new IllegalArgumentException("Invalid callback type");
        }
        InterfaceC4883r interfaceC4883rM23996a2 = c4676t1.m23996a((InterfaceC4883r) list.get(2));
        if (!(interfaceC4883rM23996a2 instanceof C4856o)) {
            throw new IllegalArgumentException("Invalid callback params");
        }
        C4856o c4856o = (C4856o) interfaceC4883rM23996a2;
        if (!c4856o.mo24549r("type")) {
            throw new IllegalArgumentException("Undefined rule type");
        }
        this.f21121p.m23993a(strMo24541b, c4856o.mo24549r("priority") ? AbstractC4913u2.m24968g(c4856o.mo24545l("priority").mo24542d().doubleValue()) : DateTimeConstants.MILLIS_PER_SECOND, (C4874q) interfaceC4883rM23996a, c4856o.mo24545l("type").mo24541b());
        return InterfaceC4883r.f21544c;
    }
}
