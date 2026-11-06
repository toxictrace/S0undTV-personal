package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3515a0 {

    /* JADX INFO: renamed from: a */
    private static final Class f15172a = m16199A();

    /* JADX INFO: renamed from: b */
    private static final AbstractC3525f0 f15173b = m16200B();

    /* JADX INFO: renamed from: c */
    private static final AbstractC3525f0 f15174c = new C3529h0();

    /* JADX INFO: renamed from: A */
    private static Class m16199A() {
        if (C3508U.f15162d) {
            return null;
        }
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: B */
    private static AbstractC3525f0 m16200B() {
        try {
            Class clsM16201C = m16201C();
            if (clsM16201C == null) {
                return null;
            }
            return (AbstractC3525f0) clsM16201C.getConstructor(null).newInstance(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: C */
    private static Class m16201C() {
        if (C3508U.f15162d) {
            return null;
        }
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: D */
    static void m16202D(AbstractC3539n abstractC3539n, Object obj, Object obj2) {
        C3542q c3542qMo16716c = abstractC3539n.mo16716c(obj2);
        if (c3542qMo16716c.m16743j()) {
            return;
        }
        abstractC3539n.mo16717d(obj).m16747p(c3542qMo16716c);
    }

    /* JADX INFO: renamed from: E */
    static void m16203E(InterfaceC3493E interfaceC3493E, Object obj, Object obj2, long j8) {
        AbstractC3531i0.m16570O(obj, j8, interfaceC3493E.mo16036a(AbstractC3531i0.m16598z(obj, j8), AbstractC3531i0.m16598z(obj2, j8)));
    }

    /* JADX INFO: renamed from: F */
    static void m16204F(AbstractC3525f0 abstractC3525f0, Object obj, Object obj2) {
        abstractC3525f0.mo16333p(obj, abstractC3525f0.mo16329k(abstractC3525f0.mo16325g(obj), abstractC3525f0.mo16325g(obj2)));
    }

    /* JADX INFO: renamed from: G */
    public static void m16205G(Class cls) {
        Class cls2;
        if (!AbstractC3545t.class.isAssignableFrom(cls) && !C3508U.f15162d && (cls2 = f15172a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    /* JADX INFO: renamed from: H */
    static boolean m16206H(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: I */
    static Object m16207I(Object obj, int i8, int i9, Object obj2, AbstractC3525f0 abstractC3525f0) {
        if (obj2 == null) {
            obj2 = abstractC3525f0.mo16324f(obj);
        }
        abstractC3525f0.mo16323e(obj2, i8, i9);
        return obj2;
    }

    /* JADX INFO: renamed from: J */
    public static AbstractC3525f0 m16208J() {
        return f15173b;
    }

    /* JADX INFO: renamed from: K */
    public static AbstractC3525f0 m16209K() {
        return f15174c;
    }

    /* JADX INFO: renamed from: L */
    public static void m16210L(int i8, List list, InterfaceC3537l0 interfaceC3537l0, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3537l0.mo16636A(i8, list, z8);
    }

    /* JADX INFO: renamed from: M */
    public static void m16211M(int i8, List list, InterfaceC3537l0 interfaceC3537l0) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3537l0.mo16649N(i8, list);
    }

    /* JADX INFO: renamed from: N */
    public static void m16212N(int i8, List list, InterfaceC3537l0 interfaceC3537l0, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3537l0.mo16646K(i8, list, z8);
    }

    /* JADX INFO: renamed from: O */
    public static void m16213O(int i8, List list, InterfaceC3537l0 interfaceC3537l0, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3537l0.mo16645J(i8, list, z8);
    }

    /* JADX INFO: renamed from: P */
    public static void m16214P(int i8, List list, InterfaceC3537l0 interfaceC3537l0, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3537l0.mo16677y(i8, list, z8);
    }

    /* JADX INFO: renamed from: Q */
    public static void m16215Q(int i8, List list, InterfaceC3537l0 interfaceC3537l0, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3537l0.mo16673u(i8, list, z8);
    }

    /* JADX INFO: renamed from: R */
    public static void m16216R(int i8, List list, InterfaceC3537l0 interfaceC3537l0, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3537l0.mo16651a(i8, list, z8);
    }

    /* JADX INFO: renamed from: S */
    public static void m16217S(int i8, List list, InterfaceC3537l0 interfaceC3537l0, InterfaceC3512Y interfaceC3512Y) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3537l0.mo16664l(i8, list, interfaceC3512Y);
    }

    /* JADX INFO: renamed from: T */
    public static void m16218T(int i8, List list, InterfaceC3537l0 interfaceC3537l0, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3537l0.mo16667o(i8, list, z8);
    }

    /* JADX INFO: renamed from: U */
    public static void m16219U(int i8, List list, InterfaceC3537l0 interfaceC3537l0, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3537l0.mo16644I(i8, list, z8);
    }

    /* JADX INFO: renamed from: V */
    public static void m16220V(int i8, List list, InterfaceC3537l0 interfaceC3537l0, InterfaceC3512Y interfaceC3512Y) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3537l0.mo16662j(i8, list, interfaceC3512Y);
    }

    /* JADX INFO: renamed from: W */
    public static void m16221W(int i8, List list, InterfaceC3537l0 interfaceC3537l0, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3537l0.mo16674v(i8, list, z8);
    }

    /* JADX INFO: renamed from: X */
    public static void m16222X(int i8, List list, InterfaceC3537l0 interfaceC3537l0, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3537l0.mo16656f(i8, list, z8);
    }

    /* JADX INFO: renamed from: Y */
    public static void m16223Y(int i8, List list, InterfaceC3537l0 interfaceC3537l0, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3537l0.mo16642G(i8, list, z8);
    }

    /* JADX INFO: renamed from: Z */
    public static void m16224Z(int i8, List list, InterfaceC3537l0 interfaceC3537l0, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3537l0.mo16638C(i8, list, z8);
    }

    /* JADX INFO: renamed from: a */
    static int m16225a(int i8, List list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z8 ? AbstractC3530i.m16464O(i8) + AbstractC3530i.m16495y(size) : size * AbstractC3530i.m16473c(i8, true);
    }

    /* JADX INFO: renamed from: a0 */
    public static void m16226a0(int i8, List list, InterfaceC3537l0 interfaceC3537l0) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3537l0.mo16663k(i8, list);
    }

    /* JADX INFO: renamed from: b */
    static int m16227b(List list) {
        return list.size();
    }

    /* JADX INFO: renamed from: b0 */
    public static void m16228b0(int i8, List list, InterfaceC3537l0 interfaceC3537l0, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3537l0.mo16637B(i8, list, z8);
    }

    /* JADX INFO: renamed from: c */
    static int m16229c(int i8, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM16464O = size * AbstractC3530i.m16464O(i8);
        for (int i9 = 0; i9 < list.size(); i9++) {
            iM16464O += AbstractC3530i.m16477g((AbstractC3524f) list.get(i9));
        }
        return iM16464O;
    }

    /* JADX INFO: renamed from: c0 */
    public static void m16230c0(int i8, List list, InterfaceC3537l0 interfaceC3537l0, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3537l0.mo16658g(i8, list, z8);
    }

    /* JADX INFO: renamed from: d */
    static int m16231d(int i8, List list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM16232e = m16232e(list);
        return z8 ? AbstractC3530i.m16464O(i8) + AbstractC3530i.m16495y(iM16232e) : iM16232e + (size * AbstractC3530i.m16464O(i8));
    }

    /* JADX INFO: renamed from: e */
    static int m16232e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM16481k = 0;
        for (int i8 = 0; i8 < size; i8++) {
            iM16481k += AbstractC3530i.m16481k(((Integer) list.get(i8)).intValue());
        }
        return iM16481k;
    }

    /* JADX INFO: renamed from: f */
    static int m16233f(int i8, List list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z8 ? AbstractC3530i.m16464O(i8) + AbstractC3530i.m16495y(size * 4) : size * AbstractC3530i.m16482l(i8, 0);
    }

    /* JADX INFO: renamed from: g */
    static int m16234g(List list) {
        return list.size() * 4;
    }

    /* JADX INFO: renamed from: h */
    static int m16235h(int i8, List list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z8 ? AbstractC3530i.m16464O(i8) + AbstractC3530i.m16495y(size * 8) : size * AbstractC3530i.m16484n(i8, 0L);
    }

    /* JADX INFO: renamed from: i */
    static int m16236i(List list) {
        return list.size() * 8;
    }

    /* JADX INFO: renamed from: j */
    static int m16237j(int i8, List list, InterfaceC3512Y interfaceC3512Y) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM16488r = 0;
        for (int i9 = 0; i9 < size; i9++) {
            iM16488r += AbstractC3530i.m16488r(i8, (InterfaceC3498J) list.get(i9), interfaceC3512Y);
        }
        return iM16488r;
    }

    /* JADX INFO: renamed from: k */
    static int m16238k(int i8, List list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM16239l = m16239l(list);
        return z8 ? AbstractC3530i.m16464O(i8) + AbstractC3530i.m16495y(iM16239l) : iM16239l + (size * AbstractC3530i.m16464O(i8));
    }

    /* JADX INFO: renamed from: l */
    static int m16239l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM16492v = 0;
        for (int i8 = 0; i8 < size; i8++) {
            iM16492v += AbstractC3530i.m16492v(((Integer) list.get(i8)).intValue());
        }
        return iM16492v;
    }

    /* JADX INFO: renamed from: m */
    static int m16240m(int i8, List list, boolean z8) {
        if (list.size() == 0) {
            return 0;
        }
        int iM16241n = m16241n(list);
        return z8 ? AbstractC3530i.m16464O(i8) + AbstractC3530i.m16495y(iM16241n) : iM16241n + (list.size() * AbstractC3530i.m16464O(i8));
    }

    /* JADX INFO: renamed from: n */
    static int m16241n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM16494x = 0;
        for (int i8 = 0; i8 < size; i8++) {
            iM16494x += AbstractC3530i.m16494x(((Long) list.get(i8)).longValue());
        }
        return iM16494x;
    }

    /* JADX INFO: renamed from: o */
    static int m16242o(int i8, Object obj, InterfaceC3512Y interfaceC3512Y) {
        return AbstractC3530i.m16496z(i8, (InterfaceC3498J) obj, interfaceC3512Y);
    }

    /* JADX INFO: renamed from: p */
    static int m16243p(int i8, List list, InterfaceC3512Y interfaceC3512Y) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM16464O = AbstractC3530i.m16464O(i8) * size;
        for (int i9 = 0; i9 < size; i9++) {
            iM16464O += AbstractC3530i.m16451B((InterfaceC3498J) list.get(i9), interfaceC3512Y);
        }
        return iM16464O;
    }

    /* JADX INFO: renamed from: q */
    static int m16244q(int i8, List list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM16245r = m16245r(list);
        return z8 ? AbstractC3530i.m16464O(i8) + AbstractC3530i.m16495y(iM16245r) : iM16245r + (size * AbstractC3530i.m16464O(i8));
    }

    /* JADX INFO: renamed from: r */
    static int m16245r(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM16459J = 0;
        for (int i8 = 0; i8 < size; i8++) {
            iM16459J += AbstractC3530i.m16459J(((Integer) list.get(i8)).intValue());
        }
        return iM16459J;
    }

    /* JADX INFO: renamed from: s */
    static int m16246s(int i8, List list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM16247t = m16247t(list);
        return z8 ? AbstractC3530i.m16464O(i8) + AbstractC3530i.m16495y(iM16247t) : iM16247t + (size * AbstractC3530i.m16464O(i8));
    }

    /* JADX INFO: renamed from: t */
    static int m16247t(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM16461L = 0;
        for (int i8 = 0; i8 < size; i8++) {
            iM16461L += AbstractC3530i.m16461L(((Long) list.get(i8)).longValue());
        }
        return iM16461L;
    }

    /* JADX INFO: renamed from: u */
    static int m16248u(int i8, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM16464O = AbstractC3530i.m16464O(i8) * size;
        for (int i9 = 0; i9 < size; i9++) {
            Object obj = list.get(i9);
            iM16464O += obj instanceof AbstractC3524f ? AbstractC3530i.m16477g((AbstractC3524f) obj) : AbstractC3530i.m16463N((String) obj);
        }
        return iM16464O;
    }

    /* JADX INFO: renamed from: v */
    static int m16249v(int i8, List list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM16250w = m16250w(list);
        return z8 ? AbstractC3530i.m16464O(i8) + AbstractC3530i.m16495y(iM16250w) : iM16250w + (size * AbstractC3530i.m16464O(i8));
    }

    /* JADX INFO: renamed from: w */
    static int m16250w(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM16466Q = 0;
        for (int i8 = 0; i8 < size; i8++) {
            iM16466Q += AbstractC3530i.m16466Q(((Integer) list.get(i8)).intValue());
        }
        return iM16466Q;
    }

    /* JADX INFO: renamed from: x */
    static int m16251x(int i8, List list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM16252y = m16252y(list);
        return z8 ? AbstractC3530i.m16464O(i8) + AbstractC3530i.m16495y(iM16252y) : iM16252y + (size * AbstractC3530i.m16464O(i8));
    }

    /* JADX INFO: renamed from: y */
    static int m16252y(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM16468S = 0;
        for (int i8 = 0; i8 < size; i8++) {
            iM16468S += AbstractC3530i.m16468S(((Long) list.get(i8)).longValue());
        }
        return iM16468S;
    }

    /* JADX INFO: renamed from: z */
    static Object m16253z(Object obj, int i8, List list, AbstractC3546u.a aVar, Object obj2, AbstractC3525f0 abstractC3525f0) {
        if (aVar == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!aVar.m16801a(iIntValue)) {
                    obj2 = m16207I(obj, i8, iIntValue, obj2, abstractC3525f0);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            Integer num = (Integer) list.get(i10);
            int iIntValue2 = num.intValue();
            if (aVar.m16801a(iIntValue2)) {
                if (i10 != i9) {
                    list.set(i9, num);
                }
                i9++;
            } else {
                obj2 = m16207I(obj, i8, iIntValue2, obj2, abstractC3525f0);
            }
        }
        if (i9 != size) {
            list.subList(i9, size).clear();
        }
        return obj2;
    }
}
