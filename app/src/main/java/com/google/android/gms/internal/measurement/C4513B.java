package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;
import org.joda.time.DateTimeConstants;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4513B extends AbstractC4946y {
    protected C4513B() {
        this.f21690a.add(EnumC4630O.APPLY);
        this.f21690a.add(EnumC4630O.BLOCK);
        this.f21690a.add(EnumC4630O.BREAK);
        this.f21690a.add(EnumC4630O.CASE);
        this.f21690a.add(EnumC4630O.DEFAULT);
        this.f21690a.add(EnumC4630O.CONTINUE);
        this.f21690a.add(EnumC4630O.DEFINE_FUNCTION);
        this.f21690a.add(EnumC4630O.FN);
        this.f21690a.add(EnumC4630O.IF);
        this.f21690a.add(EnumC4630O.QUOTE);
        this.f21690a.add(EnumC4630O.RETURN);
        this.f21690a.add(EnumC4630O.SWITCH);
        this.f21690a.add(EnumC4630O.TERNARY);
    }

    /* JADX INFO: renamed from: c */
    private static InterfaceC4883r m23530c(C4676T1 c4676t1, List list) {
        AbstractC4913u2.m24963b(EnumC4630O.FN.name(), 2, list);
        InterfaceC4883r interfaceC4883rM23996a = c4676t1.m23996a((InterfaceC4883r) list.get(0));
        InterfaceC4883r interfaceC4883rM23996a2 = c4676t1.m23996a((InterfaceC4883r) list.get(1));
        if (!(interfaceC4883rM23996a2 instanceof C4775f)) {
            throw new IllegalArgumentException(String.format("FN requires an ArrayValue of parameter names found %s", interfaceC4883rM23996a2.getClass().getCanonicalName()));
        }
        List listM24550u = ((C4775f) interfaceC4883rM23996a2).m24550u();
        List arrayList = new ArrayList();
        if (list.size() > 2) {
            arrayList = list.subList(2, list.size());
        }
        return new C4874q(interfaceC4883rM23996a.mo24541b(), listM24550u, arrayList, c4676t1);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4946y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4883r mo23505a(String str, C4676T1 c4676t1, List list) {
        EnumC4630O enumC4630O = EnumC4630O.ADD;
        int iOrdinal = AbstractC4913u2.m24966e(str).ordinal();
        if (iOrdinal == 2) {
            AbstractC4913u2.m24962a(EnumC4630O.APPLY.name(), 3, list);
            InterfaceC4883r interfaceC4883rM23996a = c4676t1.m23996a((InterfaceC4883r) list.get(0));
            String strMo24541b = c4676t1.m23996a((InterfaceC4883r) list.get(1)).mo24541b();
            InterfaceC4883r interfaceC4883rM23996a2 = c4676t1.m23996a((InterfaceC4883r) list.get(2));
            if (!(interfaceC4883rM23996a2 instanceof C4775f)) {
                throw new IllegalArgumentException(String.format("Function arguments for Apply are not a list found %s", interfaceC4883rM23996a2.getClass().getCanonicalName()));
            }
            if (strMo24541b.isEmpty()) {
                throw new IllegalArgumentException("Function name for apply is undefined");
            }
            return interfaceC4883rM23996a.mo24548o(strMo24541b, c4676t1, ((C4775f) interfaceC4883rM23996a2).m24550u());
        }
        if (iOrdinal == 15) {
            AbstractC4913u2.m24962a(EnumC4630O.BREAK.name(), 0, list);
            return InterfaceC4883r.f21546e;
        }
        if (iOrdinal == 25) {
            return m23530c(c4676t1, list);
        }
        if (iOrdinal == 41) {
            AbstractC4913u2.m24963b(EnumC4630O.IF.name(), 2, list);
            InterfaceC4883r interfaceC4883rM23996a3 = c4676t1.m23996a((InterfaceC4883r) list.get(0));
            InterfaceC4883r interfaceC4883rM23996a4 = c4676t1.m23996a((InterfaceC4883r) list.get(1));
            InterfaceC4883r interfaceC4883rM23996a5 = list.size() > 2 ? c4676t1.m23996a((InterfaceC4883r) list.get(2)) : null;
            InterfaceC4883r interfaceC4883r = InterfaceC4883r.f21544c;
            InterfaceC4883r interfaceC4883rM23997b = interfaceC4883rM23996a3.mo24544f().booleanValue() ? c4676t1.m23997b((C4775f) interfaceC4883rM23996a4) : interfaceC4883rM23996a5 != null ? c4676t1.m23997b((C4775f) interfaceC4883rM23996a5) : interfaceC4883r;
            return true != (interfaceC4883rM23997b instanceof C4793h) ? interfaceC4883r : interfaceC4883rM23997b;
        }
        if (iOrdinal == 54) {
            return new C4775f(list);
        }
        if (iOrdinal == 57) {
            if (list.isEmpty()) {
                return InterfaceC4883r.f21548g;
            }
            AbstractC4913u2.m24962a(EnumC4630O.RETURN.name(), 1, list);
            return new C4793h("return", c4676t1.m23996a((InterfaceC4883r) list.get(0)));
        }
        if (iOrdinal != 19) {
            if (iOrdinal == 20) {
                AbstractC4913u2.m24963b(EnumC4630O.DEFINE_FUNCTION.name(), 2, list);
                C4874q c4874q = (C4874q) m23530c(c4676t1, list);
                if (c4874q.m24655c() == null) {
                    c4676t1.m24000e("", c4874q);
                    return c4874q;
                }
                c4676t1.m24000e(c4874q.m24655c(), c4874q);
                return c4874q;
            }
            if (iOrdinal == 60) {
                AbstractC4913u2.m24962a(EnumC4630O.SWITCH.name(), 3, list);
                InterfaceC4883r interfaceC4883rM23996a6 = c4676t1.m23996a((InterfaceC4883r) list.get(0));
                InterfaceC4883r interfaceC4883rM23996a7 = c4676t1.m23996a((InterfaceC4883r) list.get(1));
                InterfaceC4883r interfaceC4883rM23996a8 = c4676t1.m23996a((InterfaceC4883r) list.get(2));
                if (!(interfaceC4883rM23996a7 instanceof C4775f)) {
                    throw new IllegalArgumentException("Malformed SWITCH statement, cases are not a list");
                }
                if (!(interfaceC4883rM23996a8 instanceof C4775f)) {
                    throw new IllegalArgumentException("Malformed SWITCH statement, case statements are not a list");
                }
                C4775f c4775f = (C4775f) interfaceC4883rM23996a7;
                C4775f c4775f2 = (C4775f) interfaceC4883rM23996a8;
                boolean z8 = false;
                for (int i8 = 0; i8 < c4775f.m24552w(); i8++) {
                    if (z8 || interfaceC4883rM23996a6.equals(c4676t1.m23996a(c4775f.m24554y(i8)))) {
                        InterfaceC4883r interfaceC4883rM23996a9 = c4676t1.m23996a(c4775f2.m24554y(i8));
                        if (interfaceC4883rM23996a9 instanceof C4793h) {
                            return ((C4793h) interfaceC4883rM23996a9).m24620c().equals("break") ? InterfaceC4883r.f21544c : interfaceC4883rM23996a9;
                        }
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                }
                if (c4775f.m24552w() + 1 == c4775f2.m24552w()) {
                    InterfaceC4883r interfaceC4883rM23996a10 = c4676t1.m23996a(c4775f2.m24554y(c4775f.m24552w()));
                    if (interfaceC4883rM23996a10 instanceof C4793h) {
                        String strM24620c = ((C4793h) interfaceC4883rM23996a10).m24620c();
                        if (strM24620c.equals("return") || strM24620c.equals("continue")) {
                            return interfaceC4883rM23996a10;
                        }
                    }
                }
                return InterfaceC4883r.f21544c;
            }
            if (iOrdinal == 61) {
                AbstractC4913u2.m24962a(EnumC4630O.TERNARY.name(), 3, list);
                return c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24544f().booleanValue() ? c4676t1.m23996a((InterfaceC4883r) list.get(1)) : c4676t1.m23996a((InterfaceC4883r) list.get(2));
            }
            switch (iOrdinal) {
                case DateTimeConstants.NOVEMBER /* 11 */:
                    return c4676t1.m23998c().m23997b(new C4775f(list));
                case DateTimeConstants.DECEMBER /* 12 */:
                    AbstractC4913u2.m24962a(EnumC4630O.BREAK.name(), 0, list);
                    return InterfaceC4883r.f21547f;
                case 13:
                    break;
                default:
                    return super.m25080b(str);
            }
        }
        if (list.isEmpty()) {
            return InterfaceC4883r.f21544c;
        }
        InterfaceC4883r interfaceC4883rM23996a11 = c4676t1.m23996a((InterfaceC4883r) list.get(0));
        return interfaceC4883rM23996a11 instanceof C4775f ? c4676t1.m23997b((C4775f) interfaceC4883rM23996a11) : InterfaceC4883r.f21544c;
    }
}
