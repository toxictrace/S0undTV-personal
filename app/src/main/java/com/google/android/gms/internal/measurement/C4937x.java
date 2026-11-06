package com.google.android.gms.internal.measurement;

import java.util.List;
import org.joda.time.DateTimeConstants;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4937x extends AbstractC4946y {
    public C4937x() {
        this.f21690a.add(EnumC4630O.BITWISE_AND);
        this.f21690a.add(EnumC4630O.BITWISE_LEFT_SHIFT);
        this.f21690a.add(EnumC4630O.BITWISE_NOT);
        this.f21690a.add(EnumC4630O.BITWISE_OR);
        this.f21690a.add(EnumC4630O.BITWISE_RIGHT_SHIFT);
        this.f21690a.add(EnumC4630O.BITWISE_UNSIGNED_RIGHT_SHIFT);
        this.f21690a.add(EnumC4630O.BITWISE_XOR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4946y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4883r mo23505a(String str, C4676T1 c4676t1, List list) {
        EnumC4630O enumC4630O = EnumC4630O.ADD;
        switch (AbstractC4913u2.m24966e(str).ordinal()) {
            case 4:
                AbstractC4913u2.m24962a(EnumC4630O.BITWISE_AND.name(), 2, list);
                return new C4811j(Double.valueOf(AbstractC4913u2.m24968g(c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24542d().doubleValue()) & AbstractC4913u2.m24968g(c4676t1.m23996a((InterfaceC4883r) list.get(1)).mo24542d().doubleValue())));
            case 5:
                AbstractC4913u2.m24962a(EnumC4630O.BITWISE_LEFT_SHIFT.name(), 2, list);
                return new C4811j(Double.valueOf(AbstractC4913u2.m24968g(c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24542d().doubleValue()) << ((int) (AbstractC4913u2.m24969h(c4676t1.m23996a((InterfaceC4883r) list.get(1)).mo24542d().doubleValue()) & 31))));
            case 6:
                AbstractC4913u2.m24962a(EnumC4630O.BITWISE_NOT.name(), 1, list);
                return new C4811j(Double.valueOf(~AbstractC4913u2.m24968g(c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24542d().doubleValue())));
            case 7:
                AbstractC4913u2.m24962a(EnumC4630O.BITWISE_OR.name(), 2, list);
                return new C4811j(Double.valueOf(AbstractC4913u2.m24968g(c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24542d().doubleValue()) | AbstractC4913u2.m24968g(c4676t1.m23996a((InterfaceC4883r) list.get(1)).mo24542d().doubleValue())));
            case 8:
                AbstractC4913u2.m24962a(EnumC4630O.BITWISE_RIGHT_SHIFT.name(), 2, list);
                return new C4811j(Double.valueOf(AbstractC4913u2.m24968g(c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24542d().doubleValue()) >> ((int) (AbstractC4913u2.m24969h(c4676t1.m23996a((InterfaceC4883r) list.get(1)).mo24542d().doubleValue()) & 31))));
            case DateTimeConstants.SEPTEMBER /* 9 */:
                AbstractC4913u2.m24962a(EnumC4630O.BITWISE_UNSIGNED_RIGHT_SHIFT.name(), 2, list);
                return new C4811j(Double.valueOf(AbstractC4913u2.m24969h(c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24542d().doubleValue()) >>> ((int) (AbstractC4913u2.m24969h(c4676t1.m23996a((InterfaceC4883r) list.get(1)).mo24542d().doubleValue()) & 31))));
            case DateTimeConstants.OCTOBER /* 10 */:
                AbstractC4913u2.m24962a(EnumC4630O.BITWISE_XOR.name(), 2, list);
                return new C4811j(Double.valueOf(AbstractC4913u2.m24968g(c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24542d().doubleValue()) ^ AbstractC4913u2.m24968g(c4676t1.m23996a((InterfaceC4883r) list.get(1)).mo24542d().doubleValue())));
            default:
                return super.m25080b(str);
        }
    }
}
