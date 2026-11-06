package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.N */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4621N extends AbstractC4946y {
    protected C4621N() {
        this.f21690a.add(EnumC4630O.ASSIGN);
        this.f21690a.add(EnumC4630O.CONST);
        this.f21690a.add(EnumC4630O.CREATE_ARRAY);
        this.f21690a.add(EnumC4630O.CREATE_OBJECT);
        this.f21690a.add(EnumC4630O.EXPRESSION_LIST);
        this.f21690a.add(EnumC4630O.GET);
        this.f21690a.add(EnumC4630O.GET_INDEX);
        this.f21690a.add(EnumC4630O.GET_PROPERTY);
        this.f21690a.add(EnumC4630O.NULL);
        this.f21690a.add(EnumC4630O.SET_PROPERTY);
        this.f21690a.add(EnumC4630O.TYPEOF);
        this.f21690a.add(EnumC4630O.UNDEFINED);
        this.f21690a.add(EnumC4630O.VAR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4946y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4883r mo23505a(String str, C4676T1 c4676t1, List list) {
        String str2;
        EnumC4630O enumC4630O = EnumC4630O.ADD;
        int iOrdinal = AbstractC4913u2.m24966e(str).ordinal();
        int i8 = 0;
        if (iOrdinal == 3) {
            AbstractC4913u2.m24962a(EnumC4630O.ASSIGN.name(), 2, list);
            InterfaceC4883r interfaceC4883rM23996a = c4676t1.m23996a((InterfaceC4883r) list.get(0));
            if (!(interfaceC4883rM23996a instanceof C4919v)) {
                throw new IllegalArgumentException(String.format("Expected string for assign var. got %s", interfaceC4883rM23996a.getClass().getCanonicalName()));
            }
            if (!c4676t1.m23999d(interfaceC4883rM23996a.mo24541b())) {
                throw new IllegalArgumentException(String.format("Attempting to assign undefined value %s", interfaceC4883rM23996a.mo24541b()));
            }
            InterfaceC4883r interfaceC4883rM23996a2 = c4676t1.m23996a((InterfaceC4883r) list.get(1));
            c4676t1.m24000e(interfaceC4883rM23996a.mo24541b(), interfaceC4883rM23996a2);
            return interfaceC4883rM23996a2;
        }
        if (iOrdinal == 14) {
            AbstractC4913u2.m24963b(EnumC4630O.CONST.name(), 2, list);
            if (list.size() % 2 != 0) {
                throw new IllegalArgumentException(String.format("CONST requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
            for (int i9 = 0; i9 < list.size() - 1; i9 += 2) {
                InterfaceC4883r interfaceC4883rM23996a3 = c4676t1.m23996a((InterfaceC4883r) list.get(i9));
                if (!(interfaceC4883rM23996a3 instanceof C4919v)) {
                    throw new IllegalArgumentException(String.format("Expected string for const name. got %s", interfaceC4883rM23996a3.getClass().getCanonicalName()));
                }
                c4676t1.m24002g(interfaceC4883rM23996a3.mo24541b(), c4676t1.m23996a((InterfaceC4883r) list.get(i9 + 1)));
            }
            return InterfaceC4883r.f21544c;
        }
        if (iOrdinal == 24) {
            AbstractC4913u2.m24963b(EnumC4630O.EXPRESSION_LIST.name(), 1, list);
            InterfaceC4883r interfaceC4883rM23996a4 = InterfaceC4883r.f21544c;
            while (i8 < list.size()) {
                interfaceC4883rM23996a4 = c4676t1.m23996a((InterfaceC4883r) list.get(i8));
                if (interfaceC4883rM23996a4 instanceof C4793h) {
                    throw new IllegalStateException("ControlValue cannot be in an expression list");
                }
                i8++;
            }
            return interfaceC4883rM23996a4;
        }
        if (iOrdinal == 33) {
            AbstractC4913u2.m24962a(EnumC4630O.GET.name(), 1, list);
            InterfaceC4883r interfaceC4883rM23996a5 = c4676t1.m23996a((InterfaceC4883r) list.get(0));
            if (interfaceC4883rM23996a5 instanceof C4919v) {
                return c4676t1.m24003h(interfaceC4883rM23996a5.mo24541b());
            }
            throw new IllegalArgumentException(String.format("Expected string for get var. got %s", interfaceC4883rM23996a5.getClass().getCanonicalName()));
        }
        if (iOrdinal == 49) {
            AbstractC4913u2.m24962a(EnumC4630O.NULL.name(), 0, list);
            return InterfaceC4883r.f21545d;
        }
        if (iOrdinal == 58) {
            AbstractC4913u2.m24962a(EnumC4630O.SET_PROPERTY.name(), 3, list);
            InterfaceC4883r interfaceC4883rM23996a6 = c4676t1.m23996a((InterfaceC4883r) list.get(0));
            InterfaceC4883r interfaceC4883rM23996a7 = c4676t1.m23996a((InterfaceC4883r) list.get(1));
            InterfaceC4883r interfaceC4883rM23996a8 = c4676t1.m23996a((InterfaceC4883r) list.get(2));
            if (interfaceC4883rM23996a6 == InterfaceC4883r.f21544c || interfaceC4883rM23996a6 == InterfaceC4883r.f21545d) {
                throw new IllegalStateException(String.format("Can't set property %s of %s", interfaceC4883rM23996a7.mo24541b(), interfaceC4883rM23996a6.mo24541b()));
            }
            if ((interfaceC4883rM23996a6 instanceof C4775f) && (interfaceC4883rM23996a7 instanceof C4811j)) {
                ((C4775f) interfaceC4883rM23996a6).m24555z(interfaceC4883rM23996a7.mo24542d().intValue(), interfaceC4883rM23996a8);
                return interfaceC4883rM23996a8;
            }
            if (!(interfaceC4883rM23996a6 instanceof InterfaceC4847n)) {
                return interfaceC4883rM23996a8;
            }
            ((InterfaceC4847n) interfaceC4883rM23996a6).mo24547n(interfaceC4883rM23996a7.mo24541b(), interfaceC4883rM23996a8);
            return interfaceC4883rM23996a8;
        }
        if (iOrdinal == 17) {
            if (list.isEmpty()) {
                return new C4775f();
            }
            C4775f c4775f = new C4775f();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                InterfaceC4883r interfaceC4883rM23996a9 = c4676t1.m23996a((InterfaceC4883r) it.next());
                if (interfaceC4883rM23996a9 instanceof C4793h) {
                    throw new IllegalStateException("Failed to evaluate array element");
                }
                c4775f.m24555z(i8, interfaceC4883rM23996a9);
                i8++;
            }
            return c4775f;
        }
        if (iOrdinal == 18) {
            if (list.isEmpty()) {
                return new C4856o();
            }
            if (list.size() % 2 != 0) {
                throw new IllegalArgumentException(String.format("CREATE_OBJECT requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
            C4856o c4856o = new C4856o();
            while (i8 < list.size() - 1) {
                InterfaceC4883r interfaceC4883rM23996a10 = c4676t1.m23996a((InterfaceC4883r) list.get(i8));
                InterfaceC4883r interfaceC4883rM23996a11 = c4676t1.m23996a((InterfaceC4883r) list.get(i8 + 1));
                if ((interfaceC4883rM23996a10 instanceof C4793h) || (interfaceC4883rM23996a11 instanceof C4793h)) {
                    throw new IllegalStateException("Failed to evaluate map entry");
                }
                c4856o.mo24547n(interfaceC4883rM23996a10.mo24541b(), interfaceC4883rM23996a11);
                i8 += 2;
            }
            return c4856o;
        }
        if (iOrdinal == 35 || iOrdinal == 36) {
            AbstractC4913u2.m24962a(EnumC4630O.GET_PROPERTY.name(), 2, list);
            InterfaceC4883r interfaceC4883rM23996a12 = c4676t1.m23996a((InterfaceC4883r) list.get(0));
            InterfaceC4883r interfaceC4883rM23996a13 = c4676t1.m23996a((InterfaceC4883r) list.get(1));
            if ((interfaceC4883rM23996a12 instanceof C4775f) && AbstractC4913u2.m24965d(interfaceC4883rM23996a13)) {
                return ((C4775f) interfaceC4883rM23996a12).m24554y(interfaceC4883rM23996a13.mo24542d().intValue());
            }
            if (interfaceC4883rM23996a12 instanceof InterfaceC4847n) {
                return ((InterfaceC4847n) interfaceC4883rM23996a12).mo24545l(interfaceC4883rM23996a13.mo24541b());
            }
            if (interfaceC4883rM23996a12 instanceof C4919v) {
                if ("length".equals(interfaceC4883rM23996a13.mo24541b())) {
                    return new C4811j(Double.valueOf(interfaceC4883rM23996a12.mo24541b().length()));
                }
                if (AbstractC4913u2.m24965d(interfaceC4883rM23996a13) && interfaceC4883rM23996a13.mo24542d().doubleValue() < interfaceC4883rM23996a12.mo24541b().length()) {
                    return new C4919v(String.valueOf(interfaceC4883rM23996a12.mo24541b().charAt(interfaceC4883rM23996a13.mo24542d().intValue())));
                }
            }
            return InterfaceC4883r.f21544c;
        }
        switch (iOrdinal) {
            case 62:
                AbstractC4913u2.m24962a(EnumC4630O.TYPEOF.name(), 1, list);
                InterfaceC4883r interfaceC4883rM23996a14 = c4676t1.m23996a((InterfaceC4883r) list.get(0));
                if (interfaceC4883rM23996a14 instanceof C4928w) {
                    str2 = "undefined";
                } else if (interfaceC4883rM23996a14 instanceof C4784g) {
                    str2 = "boolean";
                } else if (interfaceC4883rM23996a14 instanceof C4811j) {
                    str2 = "number";
                } else if (interfaceC4883rM23996a14 instanceof C4919v) {
                    str2 = "string";
                } else if (interfaceC4883rM23996a14 instanceof C4874q) {
                    str2 = "function";
                } else {
                    if ((interfaceC4883rM23996a14 instanceof C4892s) || (interfaceC4883rM23996a14 instanceof C4793h)) {
                        throw new IllegalArgumentException(String.format("Unsupported value type %s in typeof", interfaceC4883rM23996a14));
                    }
                    str2 = "object";
                }
                return new C4919v(str2);
            case 63:
                AbstractC4913u2.m24962a(EnumC4630O.UNDEFINED.name(), 0, list);
                return InterfaceC4883r.f21544c;
            case 64:
                AbstractC4913u2.m24963b(EnumC4630O.VAR.name(), 1, list);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    InterfaceC4883r interfaceC4883rM23996a15 = c4676t1.m23996a((InterfaceC4883r) it2.next());
                    if (!(interfaceC4883rM23996a15 instanceof C4919v)) {
                        throw new IllegalArgumentException(String.format("Expected string for var name. got %s", interfaceC4883rM23996a15.getClass().getCanonicalName()));
                    }
                    c4676t1.m24001f(interfaceC4883rM23996a15.mo24541b(), InterfaceC4883r.f21544c);
                }
                return InterfaceC4883r.f21544c;
            default:
                return super.m25080b(str);
        }
    }
}
