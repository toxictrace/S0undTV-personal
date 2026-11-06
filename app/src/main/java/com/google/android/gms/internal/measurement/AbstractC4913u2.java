package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4913u2 {
    /* JADX INFO: renamed from: a */
    public static void m24962a(String str, int i8, List list) {
        if (list.size() != i8) {
            throw new IllegalArgumentException(String.format("%s operation requires %s parameters found %s", str, Integer.valueOf(i8), Integer.valueOf(list.size())));
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m24963b(String str, int i8, List list) {
        if (list.size() < i8) {
            throw new IllegalArgumentException(String.format("%s operation requires at least %s parameters found %s", str, Integer.valueOf(i8), Integer.valueOf(list.size())));
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m24964c(String str, int i8, List list) {
        if (list.size() > i8) {
            throw new IllegalArgumentException(String.format("%s operation requires at most %s parameters found %s", str, Integer.valueOf(i8), Integer.valueOf(list.size())));
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m24965d(InterfaceC4883r interfaceC4883r) {
        if (interfaceC4883r == null) {
            return false;
        }
        Double dMo24542d = interfaceC4883r.mo24542d();
        return !dMo24542d.isNaN() && dMo24542d.doubleValue() >= 0.0d && dMo24542d.equals(Double.valueOf(Math.floor(dMo24542d.doubleValue())));
    }

    /* JADX INFO: renamed from: e */
    public static EnumC4630O m24966e(String str) {
        EnumC4630O enumC4630OM23878b = null;
        if (str != null && !str.isEmpty()) {
            enumC4630OM23878b = EnumC4630O.m23878b(Integer.parseInt(str));
        }
        if (enumC4630OM23878b != null) {
            return enumC4630OM23878b;
        }
        throw new IllegalArgumentException(String.format("Unsupported commandId %s", str));
    }

    /* JADX INFO: renamed from: f */
    public static boolean m24967f(InterfaceC4883r interfaceC4883r, InterfaceC4883r interfaceC4883r2) {
        if (!interfaceC4883r.getClass().equals(interfaceC4883r2.getClass())) {
            return false;
        }
        if ((interfaceC4883r instanceof C4928w) || (interfaceC4883r instanceof C4865p)) {
            return true;
        }
        if (interfaceC4883r instanceof C4811j) {
            if (Double.isNaN(interfaceC4883r.mo24542d().doubleValue()) || Double.isNaN(interfaceC4883r2.mo24542d().doubleValue())) {
                return false;
            }
            return interfaceC4883r.mo24542d().equals(interfaceC4883r2.mo24542d());
        }
        if (interfaceC4883r instanceof C4919v) {
            return interfaceC4883r.mo24541b().equals(interfaceC4883r2.mo24541b());
        }
        if (interfaceC4883r instanceof C4784g) {
            return interfaceC4883r.mo24544f().equals(interfaceC4883r2.mo24544f());
        }
        return interfaceC4883r == interfaceC4883r2;
    }

    /* JADX INFO: renamed from: g */
    public static int m24968g(double d9) {
        if (Double.isNaN(d9) || Double.isInfinite(d9) || d9 == 0.0d) {
            return 0;
        }
        return (int) ((((double) (d9 > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d9))) % 4.294967296E9d);
    }

    /* JADX INFO: renamed from: h */
    public static long m24969h(double d9) {
        return ((long) m24968g(d9)) & 4294967295L;
    }

    /* JADX INFO: renamed from: i */
    public static double m24970i(double d9) {
        if (Double.isNaN(d9)) {
            return 0.0d;
        }
        if (Double.isInfinite(d9) || d9 == 0.0d || d9 == 0.0d) {
            return d9;
        }
        return ((double) (d9 > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d9));
    }

    /* JADX INFO: renamed from: j */
    public static Object m24971j(InterfaceC4883r interfaceC4883r) {
        if (InterfaceC4883r.f21545d.equals(interfaceC4883r)) {
            return null;
        }
        if (InterfaceC4883r.f21544c.equals(interfaceC4883r)) {
            return "";
        }
        if (interfaceC4883r instanceof C4856o) {
            return m24972k((C4856o) interfaceC4883r);
        }
        if (!(interfaceC4883r instanceof C4775f)) {
            return !interfaceC4883r.mo24542d().isNaN() ? interfaceC4883r.mo24542d() : interfaceC4883r.mo24541b();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((C4775f) interfaceC4883r).iterator();
        while (it.hasNext()) {
            Object objM24971j = m24971j((InterfaceC4883r) it.next());
            if (objM24971j != null) {
                arrayList.add(objM24971j);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    public static Map m24972k(C4856o c4856o) {
        HashMap map = new HashMap();
        for (String str : c4856o.m24678a()) {
            Object objM24971j = m24971j(c4856o.mo24545l(str));
            if (objM24971j != null) {
                map.put(str, objM24971j);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: l */
    public static int m24973l(C4676T1 c4676t1) {
        int iM24968g = m24968g(c4676t1.m24003h("runtime.counter").mo24542d().doubleValue() + 1.0d);
        if (iM24968g > 1000000) {
            throw new IllegalStateException("Instructions allowed exceeded");
        }
        c4676t1.m24000e("runtime.counter", new C4811j(Double.valueOf(iM24968g)));
        return iM24968g;
    }
}
