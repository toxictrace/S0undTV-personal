package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.F */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4549F extends AbstractC4946y {
    protected C4549F() {
        this.f21690a.add(EnumC4630O.AND);
        this.f21690a.add(EnumC4630O.NOT);
        this.f21690a.add(EnumC4630O.OR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4946y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4883r mo23505a(String str, C4676T1 c4676t1, List list) {
        EnumC4630O enumC4630O = EnumC4630O.ADD;
        int iOrdinal = AbstractC4913u2.m24966e(str).ordinal();
        if (iOrdinal == 1) {
            AbstractC4913u2.m24962a(EnumC4630O.AND.name(), 2, list);
            InterfaceC4883r interfaceC4883rM23996a = c4676t1.m23996a((InterfaceC4883r) list.get(0));
            return interfaceC4883rM23996a.mo24544f().booleanValue() ? c4676t1.m23996a((InterfaceC4883r) list.get(1)) : interfaceC4883rM23996a;
        }
        if (iOrdinal == 47) {
            AbstractC4913u2.m24962a(EnumC4630O.NOT.name(), 1, list);
            return new C4784g(Boolean.valueOf(!c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24544f().booleanValue()));
        }
        if (iOrdinal != 50) {
            return super.m25080b(str);
        }
        AbstractC4913u2.m24962a(EnumC4630O.OR.name(), 2, list);
        InterfaceC4883r interfaceC4883rM23996a2 = c4676t1.m23996a((InterfaceC4883r) list.get(0));
        return !interfaceC4883rM23996a2.mo24544f().booleanValue() ? c4676t1.m23996a((InterfaceC4883r) list.get(1)) : interfaceC4883rM23996a2;
    }
}
