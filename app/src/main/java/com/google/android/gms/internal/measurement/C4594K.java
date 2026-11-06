package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.K */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4594K extends AbstractC4946y {
    protected C4594K() {
        this.f21690a.add(EnumC4630O.FOR_IN);
        this.f21690a.add(EnumC4630O.FOR_IN_CONST);
        this.f21690a.add(EnumC4630O.FOR_IN_LET);
        this.f21690a.add(EnumC4630O.FOR_LET);
        this.f21690a.add(EnumC4630O.FOR_OF);
        this.f21690a.add(EnumC4630O.FOR_OF_CONST);
        this.f21690a.add(EnumC4630O.FOR_OF_LET);
        this.f21690a.add(EnumC4630O.WHILE);
    }

    /* JADX INFO: renamed from: c */
    private static InterfaceC4883r m23730c(InterfaceC4576I interfaceC4576I, InterfaceC4883r interfaceC4883r, InterfaceC4883r interfaceC4883r2) {
        return m23732e(interfaceC4576I, interfaceC4883r.mo24543e(), interfaceC4883r2);
    }

    /* JADX INFO: renamed from: d */
    private static InterfaceC4883r m23731d(InterfaceC4576I interfaceC4576I, InterfaceC4883r interfaceC4883r, InterfaceC4883r interfaceC4883r2) {
        if (interfaceC4883r instanceof Iterable) {
            return m23732e(interfaceC4576I, ((Iterable) interfaceC4883r).iterator(), interfaceC4883r2);
        }
        throw new IllegalArgumentException("Non-iterable type in for...of loop.");
    }

    /* JADX INFO: renamed from: e */
    private static InterfaceC4883r m23732e(InterfaceC4576I interfaceC4576I, Iterator it, InterfaceC4883r interfaceC4883r) {
        if (it != null) {
            while (it.hasNext()) {
                InterfaceC4883r interfaceC4883rM23997b = interfaceC4576I.mo23659a((InterfaceC4883r) it.next()).m23997b((C4775f) interfaceC4883r);
                if (interfaceC4883rM23997b instanceof C4793h) {
                    C4793h c4793h = (C4793h) interfaceC4883rM23997b;
                    if ("break".equals(c4793h.m24620c())) {
                        return InterfaceC4883r.f21544c;
                    }
                    if ("return".equals(c4793h.m24620c())) {
                        return c4793h;
                    }
                }
            }
        }
        return InterfaceC4883r.f21544c;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4946y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4883r mo23505a(String str, C4676T1 c4676t1, List list) {
        EnumC4630O enumC4630O = EnumC4630O.ADD;
        int iOrdinal = AbstractC4913u2.m24966e(str).ordinal();
        if (iOrdinal == 65) {
            AbstractC4913u2.m24962a(EnumC4630O.WHILE.name(), 4, list);
            InterfaceC4883r interfaceC4883r = (InterfaceC4883r) list.get(0);
            InterfaceC4883r interfaceC4883r2 = (InterfaceC4883r) list.get(1);
            InterfaceC4883r interfaceC4883r3 = (InterfaceC4883r) list.get(2);
            InterfaceC4883r interfaceC4883rM23996a = c4676t1.m23996a((InterfaceC4883r) list.get(3));
            if (c4676t1.m23996a(interfaceC4883r3).mo24544f().booleanValue()) {
                InterfaceC4883r interfaceC4883rM23997b = c4676t1.m23997b((C4775f) interfaceC4883rM23996a);
                if (interfaceC4883rM23997b instanceof C4793h) {
                    C4793h c4793h = (C4793h) interfaceC4883rM23997b;
                    if ("break".equals(c4793h.m24620c())) {
                        return InterfaceC4883r.f21544c;
                    }
                    if ("return".equals(c4793h.m24620c())) {
                        return c4793h;
                    }
                }
            }
            while (c4676t1.m23996a(interfaceC4883r).mo24544f().booleanValue()) {
                InterfaceC4883r interfaceC4883rM23997b2 = c4676t1.m23997b((C4775f) interfaceC4883rM23996a);
                if (interfaceC4883rM23997b2 instanceof C4793h) {
                    C4793h c4793h2 = (C4793h) interfaceC4883rM23997b2;
                    if ("break".equals(c4793h2.m24620c())) {
                        return InterfaceC4883r.f21544c;
                    }
                    if ("return".equals(c4793h2.m24620c())) {
                        return c4793h2;
                    }
                }
                c4676t1.m23996a(interfaceC4883r2);
            }
            return InterfaceC4883r.f21544c;
        }
        switch (iOrdinal) {
            case 26:
                AbstractC4913u2.m24962a(EnumC4630O.FOR_IN.name(), 3, list);
                if (!(list.get(0) instanceof C4919v)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN must be a string");
                }
                return m23730c(new C4585J(c4676t1, ((InterfaceC4883r) list.get(0)).mo24541b()), c4676t1.m23996a((InterfaceC4883r) list.get(1)), c4676t1.m23996a((InterfaceC4883r) list.get(2)));
            case 27:
                AbstractC4913u2.m24962a(EnumC4630O.FOR_IN_CONST.name(), 3, list);
                if (!(list.get(0) instanceof C4919v)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_CONST must be a string");
                }
                return m23730c(new C4558G(c4676t1, ((InterfaceC4883r) list.get(0)).mo24541b()), c4676t1.m23996a((InterfaceC4883r) list.get(1)), c4676t1.m23996a((InterfaceC4883r) list.get(2)));
            case 28:
                AbstractC4913u2.m24962a(EnumC4630O.FOR_IN_LET.name(), 3, list);
                if (!(list.get(0) instanceof C4919v)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_LET must be a string");
                }
                return m23730c(new C4567H(c4676t1, ((InterfaceC4883r) list.get(0)).mo24541b()), c4676t1.m23996a((InterfaceC4883r) list.get(1)), c4676t1.m23996a((InterfaceC4883r) list.get(2)));
            case 29:
                AbstractC4913u2.m24962a(EnumC4630O.FOR_LET.name(), 4, list);
                InterfaceC4883r interfaceC4883rM23996a2 = c4676t1.m23996a((InterfaceC4883r) list.get(0));
                if (!(interfaceC4883rM23996a2 instanceof C4775f)) {
                    throw new IllegalArgumentException("Initializer variables in FOR_LET must be an ArrayList");
                }
                C4775f c4775f = (C4775f) interfaceC4883rM23996a2;
                InterfaceC4883r interfaceC4883r4 = (InterfaceC4883r) list.get(1);
                InterfaceC4883r interfaceC4883r5 = (InterfaceC4883r) list.get(2);
                InterfaceC4883r interfaceC4883rM23996a3 = c4676t1.m23996a((InterfaceC4883r) list.get(3));
                C4676T1 c4676t1M23998c = c4676t1.m23998c();
                for (int i8 = 0; i8 < c4775f.m24552w(); i8++) {
                    String strMo24541b = c4775f.m24554y(i8).mo24541b();
                    c4676t1M23998c.m24000e(strMo24541b, c4676t1.m24003h(strMo24541b));
                }
                while (c4676t1.m23996a(interfaceC4883r4).mo24544f().booleanValue()) {
                    InterfaceC4883r interfaceC4883rM23997b3 = c4676t1.m23997b((C4775f) interfaceC4883rM23996a3);
                    if (interfaceC4883rM23997b3 instanceof C4793h) {
                        C4793h c4793h3 = (C4793h) interfaceC4883rM23997b3;
                        if ("break".equals(c4793h3.m24620c())) {
                            return InterfaceC4883r.f21544c;
                        }
                        if ("return".equals(c4793h3.m24620c())) {
                            return c4793h3;
                        }
                    }
                    C4676T1 c4676t1M23998c2 = c4676t1.m23998c();
                    for (int i9 = 0; i9 < c4775f.m24552w(); i9++) {
                        String strMo24541b2 = c4775f.m24554y(i9).mo24541b();
                        c4676t1M23998c2.m24000e(strMo24541b2, c4676t1M23998c.m24003h(strMo24541b2));
                    }
                    c4676t1M23998c2.m23996a(interfaceC4883r5);
                    c4676t1M23998c = c4676t1M23998c2;
                }
                return InterfaceC4883r.f21544c;
            case 30:
                AbstractC4913u2.m24962a(EnumC4630O.FOR_OF.name(), 3, list);
                if (!(list.get(0) instanceof C4919v)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF must be a string");
                }
                return m23731d(new C4585J(c4676t1, ((InterfaceC4883r) list.get(0)).mo24541b()), c4676t1.m23996a((InterfaceC4883r) list.get(1)), c4676t1.m23996a((InterfaceC4883r) list.get(2)));
            case 31:
                AbstractC4913u2.m24962a(EnumC4630O.FOR_OF_CONST.name(), 3, list);
                if (!(list.get(0) instanceof C4919v)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_CONST must be a string");
                }
                return m23731d(new C4558G(c4676t1, ((InterfaceC4883r) list.get(0)).mo24541b()), c4676t1.m23996a((InterfaceC4883r) list.get(1)), c4676t1.m23996a((InterfaceC4883r) list.get(2)));
            case 32:
                AbstractC4913u2.m24962a(EnumC4630O.FOR_OF_LET.name(), 3, list);
                if (!(list.get(0) instanceof C4919v)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_LET must be a string");
                }
                return m23731d(new C4567H(c4676t1, ((InterfaceC4883r) list.get(0)).mo24541b()), c4676t1.m23996a((InterfaceC4883r) list.get(1)), c4676t1.m23996a((InterfaceC4883r) list.get(2)));
            default:
                return super.m25080b(str);
        }
    }
}
