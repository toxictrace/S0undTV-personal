package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4504A extends AbstractC4946y {
    public C4504A() {
        this.f21690a.add(EnumC4630O.EQUALS);
        this.f21690a.add(EnumC4630O.GREATER_THAN);
        this.f21690a.add(EnumC4630O.GREATER_THAN_EQUALS);
        this.f21690a.add(EnumC4630O.IDENTITY_EQUALS);
        this.f21690a.add(EnumC4630O.IDENTITY_NOT_EQUALS);
        this.f21690a.add(EnumC4630O.LESS_THAN);
        this.f21690a.add(EnumC4630O.LESS_THAN_EQUALS);
        this.f21690a.add(EnumC4630O.NOT_EQUALS);
    }

    /* JADX INFO: renamed from: c */
    private static boolean m23502c(InterfaceC4883r interfaceC4883r, InterfaceC4883r interfaceC4883r2) {
        if (interfaceC4883r instanceof InterfaceC4847n) {
            interfaceC4883r = new C4919v(interfaceC4883r.mo24541b());
        }
        if (interfaceC4883r2 instanceof InterfaceC4847n) {
            interfaceC4883r2 = new C4919v(interfaceC4883r2.mo24541b());
        }
        if ((interfaceC4883r instanceof C4919v) && (interfaceC4883r2 instanceof C4919v)) {
            return interfaceC4883r.mo24541b().compareTo(interfaceC4883r2.mo24541b()) < 0;
        }
        double dDoubleValue = interfaceC4883r.mo24542d().doubleValue();
        double dDoubleValue2 = interfaceC4883r2.mo24542d().doubleValue();
        return (Double.isNaN(dDoubleValue) || Double.isNaN(dDoubleValue2) || (dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || ((dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || Double.compare(dDoubleValue, dDoubleValue2) >= 0)) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    private static boolean m23503d(InterfaceC4883r interfaceC4883r, InterfaceC4883r interfaceC4883r2) {
        if (interfaceC4883r.getClass().equals(interfaceC4883r2.getClass())) {
            if ((interfaceC4883r instanceof C4928w) || (interfaceC4883r instanceof C4865p)) {
                return true;
            }
            if (interfaceC4883r instanceof C4811j) {
                return (Double.isNaN(interfaceC4883r.mo24542d().doubleValue()) || Double.isNaN(interfaceC4883r2.mo24542d().doubleValue()) || interfaceC4883r.mo24542d().doubleValue() != interfaceC4883r2.mo24542d().doubleValue()) ? false : true;
            }
            if (interfaceC4883r instanceof C4919v) {
                return interfaceC4883r.mo24541b().equals(interfaceC4883r2.mo24541b());
            }
            if (interfaceC4883r instanceof C4784g) {
                return interfaceC4883r.mo24544f().equals(interfaceC4883r2.mo24544f());
            }
            return interfaceC4883r == interfaceC4883r2;
        }
        if (((interfaceC4883r instanceof C4928w) || (interfaceC4883r instanceof C4865p)) && ((interfaceC4883r2 instanceof C4928w) || (interfaceC4883r2 instanceof C4865p))) {
            return true;
        }
        boolean z8 = interfaceC4883r instanceof C4811j;
        if (z8 && (interfaceC4883r2 instanceof C4919v)) {
            return m23503d(interfaceC4883r, new C4811j(interfaceC4883r2.mo24542d()));
        }
        boolean z9 = interfaceC4883r instanceof C4919v;
        if (z9 && (interfaceC4883r2 instanceof C4811j)) {
            return m23503d(new C4811j(interfaceC4883r.mo24542d()), interfaceC4883r2);
        }
        if (interfaceC4883r instanceof C4784g) {
            return m23503d(new C4811j(interfaceC4883r.mo24542d()), interfaceC4883r2);
        }
        if (interfaceC4883r2 instanceof C4784g) {
            return m23503d(interfaceC4883r, new C4811j(interfaceC4883r2.mo24542d()));
        }
        if ((z9 || z8) && (interfaceC4883r2 instanceof InterfaceC4847n)) {
            return m23503d(interfaceC4883r, new C4919v(interfaceC4883r2.mo24541b()));
        }
        if ((interfaceC4883r instanceof InterfaceC4847n) && ((interfaceC4883r2 instanceof C4919v) || (interfaceC4883r2 instanceof C4811j))) {
            return m23503d(new C4919v(interfaceC4883r.mo24541b()), interfaceC4883r2);
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    private static boolean m23504e(InterfaceC4883r interfaceC4883r, InterfaceC4883r interfaceC4883r2) {
        if (interfaceC4883r instanceof InterfaceC4847n) {
            interfaceC4883r = new C4919v(interfaceC4883r.mo24541b());
        }
        if (interfaceC4883r2 instanceof InterfaceC4847n) {
            interfaceC4883r2 = new C4919v(interfaceC4883r2.mo24541b());
        }
        return (((interfaceC4883r instanceof C4919v) && (interfaceC4883r2 instanceof C4919v)) || !(Double.isNaN(interfaceC4883r.mo24542d().doubleValue()) || Double.isNaN(interfaceC4883r2.mo24542d().doubleValue()))) && !m23502c(interfaceC4883r2, interfaceC4883r);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4946y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4883r mo23505a(String str, C4676T1 c4676t1, List list) {
        boolean zM23503d;
        boolean zM23503d2;
        AbstractC4913u2.m24962a(AbstractC4913u2.m24966e(str).name(), 2, list);
        InterfaceC4883r interfaceC4883rM23996a = c4676t1.m23996a((InterfaceC4883r) list.get(0));
        InterfaceC4883r interfaceC4883rM23996a2 = c4676t1.m23996a((InterfaceC4883r) list.get(1));
        int iOrdinal = AbstractC4913u2.m24966e(str).ordinal();
        if (iOrdinal != 23) {
            if (iOrdinal == 48) {
                zM23503d2 = m23503d(interfaceC4883rM23996a, interfaceC4883rM23996a2);
            } else if (iOrdinal == 42) {
                zM23503d = m23502c(interfaceC4883rM23996a, interfaceC4883rM23996a2);
            } else if (iOrdinal != 43) {
                switch (iOrdinal) {
                    case 37:
                        zM23503d = m23502c(interfaceC4883rM23996a2, interfaceC4883rM23996a);
                        break;
                    case 38:
                        zM23503d = m23504e(interfaceC4883rM23996a2, interfaceC4883rM23996a);
                        break;
                    case 39:
                        zM23503d = AbstractC4913u2.m24967f(interfaceC4883rM23996a, interfaceC4883rM23996a2);
                        break;
                    case 40:
                        zM23503d2 = AbstractC4913u2.m24967f(interfaceC4883rM23996a, interfaceC4883rM23996a2);
                        break;
                    default:
                        return super.m25080b(str);
                }
            } else {
                zM23503d = m23504e(interfaceC4883rM23996a, interfaceC4883rM23996a2);
            }
            zM23503d = !zM23503d2;
        } else {
            zM23503d = m23503d(interfaceC4883rM23996a, interfaceC4883rM23996a2);
        }
        return zM23503d ? InterfaceC4883r.f21549h : InterfaceC4883r.f21550i;
    }
}
