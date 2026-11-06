package com.google.android.gms.internal.measurement;

import android.support.v4.media.session.AbstractC3307b;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.O5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC4636O5 {

    /* JADX INFO: renamed from: a */
    private static final AbstractC4712X5 f21119a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f21120b = 0;

    static {
        int i8 = C4591J5.f20999d;
        f21119a = new C4728Z5();
    }

    /* JADX INFO: renamed from: A */
    static int m23882A(List list) {
        return list.size() * 4;
    }

    /* JADX INFO: renamed from: B */
    static int m23883B(int i8, List list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (AbstractC4608L4.m23771E(i8 << 3) + 4);
    }

    /* JADX INFO: renamed from: C */
    static int m23884C(List list) {
        return list.size() * 8;
    }

    /* JADX INFO: renamed from: D */
    static int m23885D(int i8, List list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (AbstractC4608L4.m23771E(i8 << 3) + 8);
    }

    /* JADX INFO: renamed from: E */
    static int m23886E(int i8, Object obj, InterfaceC4618M5 interfaceC4618M5) {
        return AbstractC4608L4.m23771E(i8 << 3) + AbstractC4608L4.m23775d((InterfaceC4519B5) obj, interfaceC4618M5);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC4712X5 m23887a() {
        return f21119a;
    }

    /* JADX INFO: renamed from: b */
    static boolean m23888b(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    static void m23889c(AbstractC4653Q4 abstractC4653Q4, Object obj, Object obj2) {
        AbstractC3307b.m14783a(obj2);
        throw null;
    }

    /* JADX INFO: renamed from: d */
    static void m23890d(AbstractC4712X5 abstractC4712X5, Object obj, Object obj2) {
        AbstractC4745b5 abstractC4745b5 = (AbstractC4745b5) obj;
        C4720Y5 c4720y5M24183c = abstractC4745b5.zzc;
        C4720Y5 c4720y5 = ((AbstractC4745b5) obj2).zzc;
        if (!C4720Y5.m24181a().equals(c4720y5)) {
            if (C4720Y5.m24181a().equals(c4720y5M24183c)) {
                c4720y5M24183c = C4720Y5.m24183c(c4720y5M24183c, c4720y5);
            } else {
                c4720y5M24183c.m24192k(c4720y5);
            }
        }
        abstractC4745b5.zzc = c4720y5M24183c;
    }

    /* JADX INFO: renamed from: e */
    static Object m23891e(Object obj, int i8, int i9, Object obj2, AbstractC4712X5 abstractC4712X5) {
        if (obj2 == null) {
            obj2 = abstractC4712X5.mo24072a(obj);
        }
        ((C4720Y5) obj2).m24191j(i8 << 3, Long.valueOf(i9));
        return obj2;
    }

    /* JADX INFO: renamed from: f */
    public static void m23892f(int i8, List list, InterfaceC4827k6 interfaceC4827k6, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC4827k6.mo23838s(i8, list, z8);
    }

    /* JADX INFO: renamed from: g */
    public static void m23893g(int i8, List list, InterfaceC4827k6 interfaceC4827k6, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC4827k6.mo23843x(i8, list, z8);
    }

    /* JADX INFO: renamed from: h */
    public static void m23894h(int i8, List list, InterfaceC4827k6 interfaceC4827k6, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC4827k6.mo23824e(i8, list, z8);
    }

    /* JADX INFO: renamed from: i */
    public static void m23895i(int i8, List list, InterfaceC4827k6 interfaceC4827k6, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC4827k6.mo23822c(i8, list, z8);
    }

    /* JADX INFO: renamed from: j */
    public static void m23896j(int i8, List list, InterfaceC4827k6 interfaceC4827k6, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC4827k6.mo23842w(i8, list, z8);
    }

    /* JADX INFO: renamed from: k */
    public static void m23897k(int i8, List list, InterfaceC4827k6 interfaceC4827k6, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC4827k6.mo23833n(i8, list, z8);
    }

    /* JADX INFO: renamed from: l */
    public static void m23898l(int i8, List list, InterfaceC4827k6 interfaceC4827k6, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC4827k6.mo23830k(i8, list, z8);
    }

    /* JADX INFO: renamed from: m */
    public static void m23899m(int i8, List list, InterfaceC4827k6 interfaceC4827k6, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC4827k6.mo23818J(i8, list, z8);
    }

    /* JADX INFO: renamed from: n */
    public static void m23900n(int i8, List list, InterfaceC4827k6 interfaceC4827k6, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC4827k6.mo23836q(i8, list, z8);
    }

    /* JADX INFO: renamed from: o */
    public static void m23901o(int i8, List list, InterfaceC4827k6 interfaceC4827k6, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC4827k6.mo23809A(i8, list, z8);
    }

    /* JADX INFO: renamed from: p */
    public static void m23902p(int i8, List list, InterfaceC4827k6 interfaceC4827k6, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC4827k6.mo23813E(i8, list, z8);
    }

    /* JADX INFO: renamed from: q */
    public static void m23903q(int i8, List list, InterfaceC4827k6 interfaceC4827k6, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC4827k6.mo23829j(i8, list, z8);
    }

    /* JADX INFO: renamed from: r */
    public static void m23904r(int i8, List list, InterfaceC4827k6 interfaceC4827k6, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC4827k6.mo23817I(i8, list, z8);
    }

    /* JADX INFO: renamed from: s */
    public static void m23905s(int i8, List list, InterfaceC4827k6 interfaceC4827k6, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC4827k6.mo23812D(i8, list, z8);
    }

    /* JADX INFO: renamed from: t */
    static int m23906t(List list) {
        int size = list.size();
        int i8 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C4871p5)) {
            int iM23772a = 0;
            while (i8 < size) {
                iM23772a += AbstractC4608L4.m23772a(((Long) list.get(i8)).longValue());
                i8++;
            }
            return iM23772a;
        }
        C4871p5 c4871p5 = (C4871p5) list;
        int iM23772a2 = 0;
        while (i8 < size) {
            iM23772a2 += AbstractC4608L4.m23772a(c4871p5.mo24608p(i8));
            i8++;
        }
        return iM23772a2;
    }

    /* JADX INFO: renamed from: u */
    static int m23907u(List list) {
        int size = list.size();
        int i8 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C4871p5)) {
            int iM23772a = 0;
            while (i8 < size) {
                iM23772a += AbstractC4608L4.m23772a(((Long) list.get(i8)).longValue());
                i8++;
            }
            return iM23772a;
        }
        C4871p5 c4871p5 = (C4871p5) list;
        int iM23772a2 = 0;
        while (i8 < size) {
            iM23772a2 += AbstractC4608L4.m23772a(c4871p5.mo24608p(i8));
            i8++;
        }
        return iM23772a2;
    }

    /* JADX INFO: renamed from: v */
    static int m23908v(List list) {
        int size = list.size();
        int i8 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C4871p5)) {
            int iM23772a = 0;
            while (i8 < size) {
                long jLongValue = ((Long) list.get(i8)).longValue();
                iM23772a += AbstractC4608L4.m23772a((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i8++;
            }
            return iM23772a;
        }
        C4871p5 c4871p5 = (C4871p5) list;
        int iM23772a2 = 0;
        while (i8 < size) {
            long jMo24608p = c4871p5.mo24608p(i8);
            iM23772a2 += AbstractC4608L4.m23772a((jMo24608p >> 63) ^ (jMo24608p + jMo24608p));
            i8++;
        }
        return iM23772a2;
    }

    /* JADX INFO: renamed from: w */
    static int m23909w(List list) {
        int size = list.size();
        int i8 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C4754c5)) {
            int iM23772a = 0;
            while (i8 < size) {
                iM23772a += AbstractC4608L4.m23772a(((Integer) list.get(i8)).intValue());
                i8++;
            }
            return iM23772a;
        }
        C4754c5 c4754c5 = (C4754c5) list;
        int iM23772a2 = 0;
        while (i8 < size) {
            iM23772a2 += AbstractC4608L4.m23772a(c4754c5.m24443e(i8));
            i8++;
        }
        return iM23772a2;
    }

    /* JADX INFO: renamed from: x */
    static int m23910x(List list) {
        int size = list.size();
        int i8 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C4754c5)) {
            int iM23772a = 0;
            while (i8 < size) {
                iM23772a += AbstractC4608L4.m23772a(((Integer) list.get(i8)).intValue());
                i8++;
            }
            return iM23772a;
        }
        C4754c5 c4754c5 = (C4754c5) list;
        int iM23772a2 = 0;
        while (i8 < size) {
            iM23772a2 += AbstractC4608L4.m23772a(c4754c5.m24443e(i8));
            i8++;
        }
        return iM23772a2;
    }

    /* JADX INFO: renamed from: y */
    static int m23911y(List list) {
        int size = list.size();
        int i8 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C4754c5)) {
            int iM23771E = 0;
            while (i8 < size) {
                iM23771E += AbstractC4608L4.m23771E(((Integer) list.get(i8)).intValue());
                i8++;
            }
            return iM23771E;
        }
        C4754c5 c4754c5 = (C4754c5) list;
        int iM23771E2 = 0;
        while (i8 < size) {
            iM23771E2 += AbstractC4608L4.m23771E(c4754c5.m24443e(i8));
            i8++;
        }
        return iM23771E2;
    }

    /* JADX INFO: renamed from: z */
    static int m23912z(List list) {
        int size = list.size();
        int i8 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C4754c5)) {
            int iM23771E = 0;
            while (i8 < size) {
                int iIntValue = ((Integer) list.get(i8)).intValue();
                iM23771E += AbstractC4608L4.m23771E((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i8++;
            }
            return iM23771E;
        }
        C4754c5 c4754c5 = (C4754c5) list;
        int iM23771E2 = 0;
        while (i8 < size) {
            int iM24443e = c4754c5.m24443e(i8);
            iM23771E2 += AbstractC4608L4.m23771E((iM24443e >> 31) ^ (iM24443e + iM24443e));
            i8++;
        }
        return iM23771E2;
    }
}
