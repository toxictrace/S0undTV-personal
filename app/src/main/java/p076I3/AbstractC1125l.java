package p076I3;

import p058G3.EnumC0705e;
import p058G3.InterfaceC0708h;
import p112M3.AbstractC1604a;

/* JADX INFO: renamed from: I3.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1125l {
    /* JADX INFO: renamed from: a */
    public static void m5061a(InterfaceC0708h interfaceC0708h, EnumC0705e enumC0705e) {
        if (!(interfaceC0708h instanceof C1132s)) {
            AbstractC1604a.m7519g("ForcedSender", "Expected instance of `TransportImpl`, got `%s`.", interfaceC0708h);
        } else {
            C1134u.m5072c().m5075e().m9391l(((C1132s) interfaceC0708h).m5069d().m5067f(enumC0705e), 1);
        }
    }
}
