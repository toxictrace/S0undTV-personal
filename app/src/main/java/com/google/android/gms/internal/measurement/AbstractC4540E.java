package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.E */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4540E {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    public static InterfaceC4883r m23583a(String str, C4775f c4775f, C4676T1 c4676t1, List list) {
        double dM24552w;
        Double dValueOf = Double.valueOf(-1.0d);
        String strMo24541b = ",";
        double dM24552w2 = 0.0d;
        AbstractC4820k abstractC4820k = null;
        int i8 = 0;
        switch (str.hashCode()) {
            case -1776922004:
                if (str.equals("toString")) {
                    AbstractC4913u2.m24962a("toString", 0, list);
                    return new C4919v(c4775f.m24540E(","));
                }
                throw new IllegalArgumentException("Command not supported");
            case -1354795244:
                if (str.equals("concat")) {
                    C4775f c4775f2 = (C4775f) c4775f.mo24546m();
                    if (!list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            InterfaceC4883r interfaceC4883rM23996a = c4676t1.m23996a((InterfaceC4883r) it.next());
                            if (interfaceC4883rM23996a instanceof C4793h) {
                                throw new IllegalStateException("Failed evaluation of arguments");
                            }
                            int iM24552w = c4775f2.m24552w();
                            if (interfaceC4883rM23996a instanceof C4775f) {
                                C4775f c4775f3 = (C4775f) interfaceC4883rM23996a;
                                Iterator itM24551v = c4775f3.m24551v();
                                while (itM24551v.hasNext()) {
                                    Integer num = (Integer) itM24551v.next();
                                    c4775f2.m24555z(num.intValue() + iM24552w, c4775f3.m24554y(num.intValue()));
                                }
                            } else {
                                c4775f2.m24555z(iM24552w, interfaceC4883rM23996a);
                            }
                        }
                    }
                    return c4775f2;
                }
                throw new IllegalArgumentException("Command not supported");
            case -1274492040:
                if (str.equals("filter")) {
                    AbstractC4913u2.m24962a("filter", 1, list);
                    InterfaceC4883r interfaceC4883rM23996a2 = c4676t1.m23996a((InterfaceC4883r) list.get(0));
                    if (!(interfaceC4883rM23996a2 instanceof C4874q)) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (c4775f.m24553x() == 0) {
                        return new C4775f();
                    }
                    C4775f c4775f4 = (C4775f) c4775f.mo24546m();
                    C4775f c4775fM23585c = m23585c(c4775f, c4676t1, (C4874q) interfaceC4883rM23996a2, null, Boolean.TRUE);
                    C4775f c4775f5 = new C4775f();
                    Iterator itM24551v2 = c4775fM23585c.m24551v();
                    while (itM24551v2.hasNext()) {
                        c4775f5.m24555z(c4775f5.m24552w(), c4775f4.m24554y(((Integer) itM24551v2.next()).intValue()));
                    }
                    return c4775f5;
                }
                throw new IllegalArgumentException("Command not supported");
            case -934873754:
                if (str.equals("reduce")) {
                    return m23584b(c4775f, c4676t1, list, true);
                }
                throw new IllegalArgumentException("Command not supported");
            case -895859076:
                if (str.equals("splice")) {
                    if (list.isEmpty()) {
                        return new C4775f();
                    }
                    int iM24970i = (int) AbstractC4913u2.m24970i(c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24542d().doubleValue());
                    if (iM24970i < 0) {
                        iM24970i = Math.max(0, iM24970i + c4775f.m24552w());
                    } else if (iM24970i > c4775f.m24552w()) {
                        iM24970i = c4775f.m24552w();
                    }
                    int iM24552w2 = c4775f.m24552w();
                    C4775f c4775f6 = new C4775f();
                    if (list.size() > 1) {
                        int iMax = Math.max(0, (int) AbstractC4913u2.m24970i(c4676t1.m23996a((InterfaceC4883r) list.get(1)).mo24542d().doubleValue()));
                        if (iMax > 0) {
                            for (int i9 = iM24970i; i9 < Math.min(iM24552w2, iM24970i + iMax); i9++) {
                                c4775f6.m24555z(c4775f6.m24552w(), c4775f.m24554y(iM24970i));
                                c4775f.m24539D(iM24970i);
                            }
                        }
                        if (list.size() > 2) {
                            for (int i10 = 2; i10 < list.size(); i10++) {
                                InterfaceC4883r interfaceC4883rM23996a3 = c4676t1.m23996a((InterfaceC4883r) list.get(i10));
                                if (interfaceC4883rM23996a3 instanceof C4793h) {
                                    throw new IllegalArgumentException("Failed to parse elements to add");
                                }
                                c4775f.m24538C((iM24970i + i10) - 2, interfaceC4883rM23996a3);
                            }
                        }
                    } else {
                        while (iM24970i < iM24552w2) {
                            c4775f6.m24555z(c4775f6.m24552w(), c4775f.m24554y(iM24970i));
                            c4775f.m24555z(iM24970i, null);
                            iM24970i++;
                        }
                    }
                    return c4775f6;
                }
                throw new IllegalArgumentException("Command not supported");
            case -678635926:
                if (str.equals("forEach")) {
                    AbstractC4913u2.m24962a("forEach", 1, list);
                    InterfaceC4883r interfaceC4883rM23996a4 = c4676t1.m23996a((InterfaceC4883r) list.get(0));
                    if (!(interfaceC4883rM23996a4 instanceof C4874q)) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (c4775f.m24553x() == 0) {
                        return InterfaceC4883r.f21544c;
                    }
                    m23585c(c4775f, c4676t1, (C4874q) interfaceC4883rM23996a4, null, null);
                    return InterfaceC4883r.f21544c;
                }
                throw new IllegalArgumentException("Command not supported");
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    AbstractC4913u2.m24964c("lastIndexOf", 2, list);
                    InterfaceC4883r interfaceC4883rM23996a5 = InterfaceC4883r.f21544c;
                    if (!list.isEmpty()) {
                        interfaceC4883rM23996a5 = c4676t1.m23996a((InterfaceC4883r) list.get(0));
                    }
                    int iM24552w3 = c4775f.m24552w() - 1;
                    if (list.size() > 1) {
                        InterfaceC4883r interfaceC4883rM23996a6 = c4676t1.m23996a((InterfaceC4883r) list.get(1));
                        dM24552w = Double.isNaN(interfaceC4883rM23996a6.mo24542d().doubleValue()) ? c4775f.m24552w() - 1 : AbstractC4913u2.m24970i(interfaceC4883rM23996a6.mo24542d().doubleValue());
                        if (dM24552w < 0.0d) {
                            dM24552w += (double) c4775f.m24552w();
                        }
                    } else {
                        dM24552w = iM24552w3;
                    }
                    if (dM24552w < 0.0d) {
                        return new C4811j(dValueOf);
                    }
                    for (int iMin = (int) Math.min(c4775f.m24552w(), dM24552w); iMin >= 0; iMin--) {
                        if (c4775f.m24536A(iMin) && AbstractC4913u2.m24967f(c4775f.m24554y(iMin), interfaceC4883rM23996a5)) {
                            return new C4811j(Double.valueOf(iMin));
                        }
                    }
                    return new C4811j(dValueOf);
                }
                throw new IllegalArgumentException("Command not supported");
            case -277637751:
                if (str.equals("unshift")) {
                    if (!list.isEmpty()) {
                        C4775f c4775f7 = new C4775f();
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            InterfaceC4883r interfaceC4883rM23996a7 = c4676t1.m23996a((InterfaceC4883r) it2.next());
                            if (interfaceC4883rM23996a7 instanceof C4793h) {
                                throw new IllegalStateException("Argument evaluation failed");
                            }
                            c4775f7.m24555z(c4775f7.m24552w(), interfaceC4883rM23996a7);
                        }
                        int iM24552w4 = c4775f7.m24552w();
                        Iterator itM24551v3 = c4775f.m24551v();
                        while (itM24551v3.hasNext()) {
                            Integer num2 = (Integer) itM24551v3.next();
                            c4775f7.m24555z(num2.intValue() + iM24552w4, c4775f.m24554y(num2.intValue()));
                        }
                        c4775f.m24537B();
                        Iterator itM24551v4 = c4775f7.m24551v();
                        while (itM24551v4.hasNext()) {
                            Integer num3 = (Integer) itM24551v4.next();
                            c4775f.m24555z(num3.intValue(), c4775f7.m24554y(num3.intValue()));
                        }
                    }
                    return new C4811j(Double.valueOf(c4775f.m24552w()));
                }
                throw new IllegalArgumentException("Command not supported");
            case 107868:
                if (str.equals("map")) {
                    AbstractC4913u2.m24962a("map", 1, list);
                    InterfaceC4883r interfaceC4883rM23996a8 = c4676t1.m23996a((InterfaceC4883r) list.get(0));
                    if (interfaceC4883rM23996a8 instanceof C4874q) {
                        return c4775f.m24552w() == 0 ? new C4775f() : m23585c(c4775f, c4676t1, (C4874q) interfaceC4883rM23996a8, null, null);
                    }
                    throw new IllegalArgumentException("Callback should be a method");
                }
                throw new IllegalArgumentException("Command not supported");
            case 111185:
                if (str.equals("pop")) {
                    AbstractC4913u2.m24962a("pop", 0, list);
                    int iM24552w5 = c4775f.m24552w();
                    if (iM24552w5 == 0) {
                        return InterfaceC4883r.f21544c;
                    }
                    int i11 = iM24552w5 - 1;
                    InterfaceC4883r interfaceC4883rM24554y = c4775f.m24554y(i11);
                    c4775f.m24539D(i11);
                    return interfaceC4883rM24554y;
                }
                throw new IllegalArgumentException("Command not supported");
            case 3267882:
                if (str.equals("join")) {
                    AbstractC4913u2.m24964c("join", 1, list);
                    if (c4775f.m24552w() == 0) {
                        return InterfaceC4883r.f21551j;
                    }
                    if (!list.isEmpty()) {
                        InterfaceC4883r interfaceC4883rM23996a9 = c4676t1.m23996a((InterfaceC4883r) list.get(0));
                        strMo24541b = ((interfaceC4883rM23996a9 instanceof C4865p) || (interfaceC4883rM23996a9 instanceof C4928w)) ? "" : interfaceC4883rM23996a9.mo24541b();
                    }
                    return new C4919v(c4775f.m24540E(strMo24541b));
                }
                throw new IllegalArgumentException("Command not supported");
            case 3452698:
                if (str.equals("push")) {
                    if (!list.isEmpty()) {
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            c4775f.m24555z(c4775f.m24552w(), c4676t1.m23996a((InterfaceC4883r) it3.next()));
                        }
                    }
                    return new C4811j(Double.valueOf(c4775f.m24552w()));
                }
                throw new IllegalArgumentException("Command not supported");
            case 3536116:
                if (str.equals("some")) {
                    AbstractC4913u2.m24962a("some", 1, list);
                    InterfaceC4883r interfaceC4883rM23996a10 = c4676t1.m23996a((InterfaceC4883r) list.get(0));
                    if (!(interfaceC4883rM23996a10 instanceof AbstractC4820k)) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (c4775f.m24552w() == 0) {
                        return InterfaceC4883r.f21550i;
                    }
                    AbstractC4820k abstractC4820k2 = (AbstractC4820k) interfaceC4883rM23996a10;
                    Iterator itM24551v5 = c4775f.m24551v();
                    while (itM24551v5.hasNext()) {
                        int iIntValue = ((Integer) itM24551v5.next()).intValue();
                        if (c4775f.m24536A(iIntValue) && abstractC4820k2.mo23789a(c4676t1, Arrays.asList(c4775f.m24554y(iIntValue), new C4811j(Double.valueOf(iIntValue)), c4775f)).mo24544f().booleanValue()) {
                            return InterfaceC4883r.f21549h;
                        }
                    }
                    return InterfaceC4883r.f21550i;
                }
                throw new IllegalArgumentException("Command not supported");
            case 3536286:
                if (str.equals("sort")) {
                    AbstractC4913u2.m24964c("sort", 1, list);
                    if (c4775f.m24552w() >= 2) {
                        List listM24550u = c4775f.m24550u();
                        if (!list.isEmpty()) {
                            InterfaceC4883r interfaceC4883rM23996a11 = c4676t1.m23996a((InterfaceC4883r) list.get(0));
                            if (!(interfaceC4883rM23996a11 instanceof AbstractC4820k)) {
                                throw new IllegalArgumentException("Comparator should be a method");
                            }
                            abstractC4820k = (AbstractC4820k) interfaceC4883rM23996a11;
                        }
                        Collections.sort(listM24550u, new C4522C(abstractC4820k, c4676t1));
                        c4775f.m24537B();
                        Iterator it4 = listM24550u.iterator();
                        while (it4.hasNext()) {
                            c4775f.m24555z(i8, (InterfaceC4883r) it4.next());
                            i8++;
                        }
                    }
                    return c4775f;
                }
                throw new IllegalArgumentException("Command not supported");
            case 96891675:
                if (str.equals("every")) {
                    AbstractC4913u2.m24962a("every", 1, list);
                    InterfaceC4883r interfaceC4883rM23996a12 = c4676t1.m23996a((InterfaceC4883r) list.get(0));
                    if (!(interfaceC4883rM23996a12 instanceof C4874q)) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (c4775f.m24552w() != 0 && m23585c(c4775f, c4676t1, (C4874q) interfaceC4883rM23996a12, Boolean.FALSE, Boolean.TRUE).m24552w() != c4775f.m24552w()) {
                        return InterfaceC4883r.f21550i;
                    }
                    return InterfaceC4883r.f21549h;
                }
                throw new IllegalArgumentException("Command not supported");
            case 109407362:
                if (str.equals("shift")) {
                    AbstractC4913u2.m24962a("shift", 0, list);
                    if (c4775f.m24552w() == 0) {
                        return InterfaceC4883r.f21544c;
                    }
                    InterfaceC4883r interfaceC4883rM24554y2 = c4775f.m24554y(0);
                    c4775f.m24539D(0);
                    return interfaceC4883rM24554y2;
                }
                throw new IllegalArgumentException("Command not supported");
            case 109526418:
                if (str.equals("slice")) {
                    AbstractC4913u2.m24964c("slice", 2, list);
                    if (list.isEmpty()) {
                        return c4775f.mo24546m();
                    }
                    double dM24552w3 = c4775f.m24552w();
                    double dM24970i = AbstractC4913u2.m24970i(c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24542d().doubleValue());
                    double dMax = dM24970i < 0.0d ? Math.max(dM24970i + dM24552w3, 0.0d) : Math.min(dM24970i, dM24552w3);
                    if (list.size() == 2) {
                        double dM24970i2 = AbstractC4913u2.m24970i(c4676t1.m23996a((InterfaceC4883r) list.get(1)).mo24542d().doubleValue());
                        dM24552w3 = dM24970i2 < 0.0d ? Math.max(dM24552w3 + dM24970i2, 0.0d) : Math.min(dM24552w3, dM24970i2);
                    }
                    C4775f c4775f8 = new C4775f();
                    for (int i12 = (int) dMax; i12 < dM24552w3; i12++) {
                        c4775f8.m24555z(c4775f8.m24552w(), c4775f.m24554y(i12));
                    }
                    return c4775f8;
                }
                throw new IllegalArgumentException("Command not supported");
            case 965561430:
                if (str.equals("reduceRight")) {
                    return m23584b(c4775f, c4676t1, list, false);
                }
                throw new IllegalArgumentException("Command not supported");
            case 1099846370:
                if (str.equals("reverse")) {
                    AbstractC4913u2.m24962a("reverse", 0, list);
                    int iM24552w6 = c4775f.m24552w();
                    if (iM24552w6 != 0) {
                        while (i8 < iM24552w6 / 2) {
                            if (c4775f.m24536A(i8)) {
                                InterfaceC4883r interfaceC4883rM24554y3 = c4775f.m24554y(i8);
                                c4775f.m24555z(i8, null);
                                int i13 = (iM24552w6 - 1) - i8;
                                if (c4775f.m24536A(i13)) {
                                    c4775f.m24555z(i8, c4775f.m24554y(i13));
                                }
                                c4775f.m24555z(i13, interfaceC4883rM24554y3);
                            }
                            i8++;
                        }
                    }
                    return c4775f;
                }
                throw new IllegalArgumentException("Command not supported");
            case 1943291465:
                if (str.equals("indexOf")) {
                    AbstractC4913u2.m24964c("indexOf", 2, list);
                    InterfaceC4883r interfaceC4883rM23996a13 = InterfaceC4883r.f21544c;
                    if (!list.isEmpty()) {
                        interfaceC4883rM23996a13 = c4676t1.m23996a((InterfaceC4883r) list.get(0));
                    }
                    if (list.size() > 1) {
                        double dM24970i3 = AbstractC4913u2.m24970i(c4676t1.m23996a((InterfaceC4883r) list.get(1)).mo24542d().doubleValue());
                        if (dM24970i3 >= c4775f.m24552w()) {
                            return new C4811j(dValueOf);
                        }
                        dM24552w2 = dM24970i3 < 0.0d ? ((double) c4775f.m24552w()) + dM24970i3 : dM24970i3;
                    }
                    Iterator itM24551v6 = c4775f.m24551v();
                    while (itM24551v6.hasNext()) {
                        int iIntValue2 = ((Integer) itM24551v6.next()).intValue();
                        double d9 = iIntValue2;
                        if (d9 >= dM24552w2 && AbstractC4913u2.m24967f(c4775f.m24554y(iIntValue2), interfaceC4883rM23996a13)) {
                            return new C4811j(Double.valueOf(d9));
                        }
                    }
                    return new C4811j(dValueOf);
                }
                throw new IllegalArgumentException("Command not supported");
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    /* JADX INFO: renamed from: b */
    private static InterfaceC4883r m23584b(C4775f c4775f, C4676T1 c4676t1, List list, boolean z8) {
        InterfaceC4883r interfaceC4883rMo23789a;
        AbstractC4913u2.m24963b("reduce", 1, list);
        AbstractC4913u2.m24964c("reduce", 2, list);
        InterfaceC4883r interfaceC4883rM23996a = c4676t1.m23996a((InterfaceC4883r) list.get(0));
        if (!(interfaceC4883rM23996a instanceof AbstractC4820k)) {
            throw new IllegalArgumentException("Callback should be a method");
        }
        if (list.size() == 2) {
            interfaceC4883rMo23789a = c4676t1.m23996a((InterfaceC4883r) list.get(1));
            if (interfaceC4883rMo23789a instanceof C4793h) {
                throw new IllegalArgumentException("Failed to parse initial value");
            }
        } else {
            if (c4775f.m24552w() == 0) {
                throw new IllegalStateException("Empty array with no initial value error");
            }
            interfaceC4883rMo23789a = null;
        }
        AbstractC4820k abstractC4820k = (AbstractC4820k) interfaceC4883rM23996a;
        int iM24552w = c4775f.m24552w();
        int i8 = z8 ? 0 : iM24552w - 1;
        int i9 = z8 ? iM24552w - 1 : 0;
        int i10 = true == z8 ? 1 : -1;
        if (interfaceC4883rMo23789a == null) {
            interfaceC4883rMo23789a = c4775f.m24554y(i8);
            i8 += i10;
        }
        while ((i9 - i8) * i10 >= 0) {
            if (c4775f.m24536A(i8)) {
                interfaceC4883rMo23789a = abstractC4820k.mo23789a(c4676t1, Arrays.asList(interfaceC4883rMo23789a, c4775f.m24554y(i8), new C4811j(Double.valueOf(i8)), c4775f));
                if (interfaceC4883rMo23789a instanceof C4793h) {
                    throw new IllegalStateException("Reduce operation failed");
                }
                i8 += i10;
            } else {
                i8 += i10;
            }
        }
        return interfaceC4883rMo23789a;
    }

    /* JADX INFO: renamed from: c */
    private static C4775f m23585c(C4775f c4775f, C4676T1 c4676t1, AbstractC4820k abstractC4820k, Boolean bool, Boolean bool2) {
        C4775f c4775f2 = new C4775f();
        Iterator itM24551v = c4775f.m24551v();
        while (itM24551v.hasNext()) {
            int iIntValue = ((Integer) itM24551v.next()).intValue();
            if (c4775f.m24536A(iIntValue)) {
                InterfaceC4883r interfaceC4883rMo23789a = abstractC4820k.mo23789a(c4676t1, Arrays.asList(c4775f.m24554y(iIntValue), new C4811j(Double.valueOf(iIntValue)), c4775f));
                if (interfaceC4883rMo23789a.mo24544f().equals(bool)) {
                    break;
                }
                if (bool2 == null || interfaceC4883rMo23789a.mo24544f().equals(bool2)) {
                    c4775f2.m24555z(iIntValue, interfaceC4883rMo23789a);
                }
            }
        }
        return c4775f2;
    }
}
