package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.L */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4603L extends AbstractC4946y {
    protected C4603L() {
        this.f21690a.add(EnumC4630O.ADD);
        this.f21690a.add(EnumC4630O.DIVIDE);
        this.f21690a.add(EnumC4630O.MODULUS);
        this.f21690a.add(EnumC4630O.MULTIPLY);
        this.f21690a.add(EnumC4630O.NEGATE);
        this.f21690a.add(EnumC4630O.POST_DECREMENT);
        this.f21690a.add(EnumC4630O.POST_INCREMENT);
        this.f21690a.add(EnumC4630O.PRE_DECREMENT);
        this.f21690a.add(EnumC4630O.PRE_INCREMENT);
        this.f21690a.add(EnumC4630O.SUBTRACT);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4946y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4883r mo23505a(String str, C4676T1 c4676t1, List list) {
        EnumC4630O enumC4630O = EnumC4630O.ADD;
        int iOrdinal = AbstractC4913u2.m24966e(str).ordinal();
        if (iOrdinal == 0) {
            AbstractC4913u2.m24962a(EnumC4630O.ADD.name(), 2, list);
            InterfaceC4883r interfaceC4883rM23996a = c4676t1.m23996a((InterfaceC4883r) list.get(0));
            InterfaceC4883r interfaceC4883rM23996a2 = c4676t1.m23996a((InterfaceC4883r) list.get(1));
            if (!(interfaceC4883rM23996a instanceof InterfaceC4847n) && !(interfaceC4883rM23996a instanceof C4919v) && !(interfaceC4883rM23996a2 instanceof InterfaceC4847n) && !(interfaceC4883rM23996a2 instanceof C4919v)) {
                return new C4811j(Double.valueOf(interfaceC4883rM23996a.mo24542d().doubleValue() + interfaceC4883rM23996a2.mo24542d().doubleValue()));
            }
            return new C4919v(String.valueOf(interfaceC4883rM23996a.mo24541b()).concat(String.valueOf(interfaceC4883rM23996a2.mo24541b())));
        }
        if (iOrdinal == 21) {
            AbstractC4913u2.m24962a(EnumC4630O.DIVIDE.name(), 2, list);
            return new C4811j(Double.valueOf(c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24542d().doubleValue() / c4676t1.m23996a((InterfaceC4883r) list.get(1)).mo24542d().doubleValue()));
        }
        if (iOrdinal == 59) {
            AbstractC4913u2.m24962a(EnumC4630O.SUBTRACT.name(), 2, list);
            return new C4811j(Double.valueOf(c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24542d().doubleValue() + new C4811j(Double.valueOf(-c4676t1.m23996a((InterfaceC4883r) list.get(1)).mo24542d().doubleValue())).mo24542d().doubleValue()));
        }
        if (iOrdinal == 52 || iOrdinal == 53) {
            AbstractC4913u2.m24962a(str, 2, list);
            InterfaceC4883r interfaceC4883rM23996a3 = c4676t1.m23996a((InterfaceC4883r) list.get(0));
            c4676t1.m23996a((InterfaceC4883r) list.get(1));
            return interfaceC4883rM23996a3;
        }
        if (iOrdinal == 55 || iOrdinal == 56) {
            AbstractC4913u2.m24962a(str, 1, list);
            return c4676t1.m23996a((InterfaceC4883r) list.get(0));
        }
        switch (iOrdinal) {
            case 44:
                AbstractC4913u2.m24962a(EnumC4630O.MODULUS.name(), 2, list);
                return new C4811j(Double.valueOf(c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24542d().doubleValue() % c4676t1.m23996a((InterfaceC4883r) list.get(1)).mo24542d().doubleValue()));
            case 45:
                AbstractC4913u2.m24962a(EnumC4630O.MULTIPLY.name(), 2, list);
                return new C4811j(Double.valueOf(c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24542d().doubleValue() * c4676t1.m23996a((InterfaceC4883r) list.get(1)).mo24542d().doubleValue()));
            case 46:
                AbstractC4913u2.m24962a(EnumC4630O.NEGATE.name(), 1, list);
                return new C4811j(Double.valueOf(-c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24542d().doubleValue()));
            default:
                return super.m25080b(str);
        }
    }
}
