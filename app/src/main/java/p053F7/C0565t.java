package p053F7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p017B7.InterfaceC0207b;
import p035D7.AbstractC0370f;
import p035D7.AbstractC0371g;
import p035D7.InterfaceC0368d;
import p160R6.AbstractC2276h;
import p160R6.EnumC2279k;
import p160R6.InterfaceC2275g;
import p169S6.AbstractC2345G;
import p169S6.AbstractC2370p;
import p295f7.InterfaceC6112a;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6232n;
import p352l7.AbstractC6584d;

/* JADX INFO: renamed from: F7.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C0565t implements InterfaceC0368d, InterfaceC0548c {

    /* JADX INFO: renamed from: a */
    private final String f2391a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC0551f f2392b;

    /* JADX INFO: renamed from: c */
    private final int f2393c;

    /* JADX INFO: renamed from: d */
    private int f2394d;

    /* JADX INFO: renamed from: e */
    private final String[] f2395e;

    /* JADX INFO: renamed from: f */
    private final List[] f2396f;

    /* JADX INFO: renamed from: g */
    private List f2397g;

    /* JADX INFO: renamed from: h */
    private final boolean[] f2398h;

    /* JADX INFO: renamed from: i */
    private Map f2399i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC2275g f2400j;

    /* JADX INFO: renamed from: k */
    private final InterfaceC2275g f2401k;

    /* JADX INFO: renamed from: l */
    private final InterfaceC2275g f2402l;

    public C0565t(String str, InterfaceC0551f interfaceC0551f, int i8) {
        AbstractC6232n.m31003e(str, "serialName");
        this.f2391a = str;
        this.f2392b = interfaceC0551f;
        this.f2393c = i8;
        this.f2394d = -1;
        String[] strArr = new String[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            strArr[i9] = "[UNINITIALIZED]";
        }
        this.f2395e = strArr;
        int i10 = this.f2393c;
        this.f2396f = new List[i10];
        this.f2398h = new boolean[i10];
        this.f2399i = AbstractC2345G.m10924i();
        EnumC2279k enumC2279k = EnumC2279k.PUBLICATION;
        this.f2400j = AbstractC2276h.m10686a(enumC2279k, new InterfaceC6112a() { // from class: F7.q
            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: c */
            public final Object mo1354c() {
                return C0565t.m2664s(this.f2388n);
            }
        });
        this.f2401k = AbstractC2276h.m10686a(enumC2279k, new InterfaceC6112a() { // from class: F7.r
            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: c */
            public final Object mo1354c() {
                return C0565t.m2668x(this.f2389n);
            }
        });
        this.f2402l = AbstractC2276h.m10686a(enumC2279k, new InterfaceC6112a() { // from class: F7.s
            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: c */
            public final Object mo1354c() {
                return Integer.valueOf(C0565t.m2662p(this.f2390n));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final int m2662p(C0565t c0565t) {
        return AbstractC0566u.m2671a(c0565t, c0565t.m2670u());
    }

    /* JADX INFO: renamed from: r */
    private final Map m2663r() {
        HashMap map = new HashMap();
        int length = this.f2395e.length;
        for (int i8 = 0; i8 < length; i8++) {
            map.put(this.f2395e[i8], Integer.valueOf(i8));
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final InterfaceC0207b[] m2664s(C0565t c0565t) {
        InterfaceC0207b[] interfaceC0207bArrMo2482e;
        InterfaceC0551f interfaceC0551f = c0565t.f2392b;
        return (interfaceC0551f == null || (interfaceC0207bArrMo2482e = interfaceC0551f.mo2482e()) == null) ? AbstractC0567v.f2403a : interfaceC0207bArrMo2482e;
    }

    /* JADX INFO: renamed from: t */
    private final InterfaceC0207b[] m2665t() {
        return (InterfaceC0207b[]) this.f2400j.getValue();
    }

    /* JADX INFO: renamed from: v */
    private final int m2666v() {
        return ((Number) this.f2402l.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final CharSequence m2667w(C0565t c0565t, int i8) {
        return c0565t.mo1629g(i8) + ": " + c0565t.mo1632j(i8).mo1624a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final InterfaceC0368d[] m2668x(C0565t c0565t) {
        ArrayList arrayList;
        InterfaceC0207b[] interfaceC0207bArrMo2481d;
        InterfaceC0551f interfaceC0551f = c0565t.f2392b;
        if (interfaceC0551f == null || (interfaceC0207bArrMo2481d = interfaceC0551f.mo2481d()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(interfaceC0207bArrMo2481d.length);
            for (InterfaceC0207b interfaceC0207b : interfaceC0207bArrMo2481d) {
                arrayList.add(interfaceC0207b.mo758a());
            }
        }
        return AbstractC0559n.m2656b(arrayList);
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: a */
    public String mo1624a() {
        return this.f2391a;
    }

    @Override // p053F7.InterfaceC0548c
    /* JADX INFO: renamed from: b */
    public Set mo2631b() {
        return this.f2399i.keySet();
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: c */
    public boolean mo1625c() {
        return InterfaceC0368d.a.m1636c(this);
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: d */
    public int mo1626d(String str) {
        AbstractC6232n.m31003e(str, "name");
        Integer num = (Integer) this.f2399i.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: e */
    public AbstractC0370f mo1627e() {
        return AbstractC0371g.a.f1429a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0565t)) {
            return false;
        }
        InterfaceC0368d interfaceC0368d = (InterfaceC0368d) obj;
        if (!AbstractC6232n.m30999a(mo1624a(), interfaceC0368d.mo1624a()) || !Arrays.equals(m2670u(), ((C0565t) obj).m2670u()) || mo1628f() != interfaceC0368d.mo1628f()) {
            return false;
        }
        int iMo1628f = mo1628f();
        for (int i8 = 0; i8 < iMo1628f; i8++) {
            if (!AbstractC6232n.m30999a(mo1632j(i8).mo1624a(), interfaceC0368d.mo1632j(i8).mo1624a()) || !AbstractC6232n.m30999a(mo1632j(i8).mo1627e(), interfaceC0368d.mo1632j(i8).mo1627e())) {
                return false;
            }
        }
        return true;
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: f */
    public final int mo1628f() {
        return this.f2393c;
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: g */
    public String mo1629g(int i8) {
        return this.f2395e[i8];
    }

    @Override // p035D7.InterfaceC0368d
    public List getAnnotations() {
        List list = this.f2397g;
        return list == null ? AbstractC2370p.m11036j() : list;
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: h */
    public boolean mo1630h() {
        return InterfaceC0368d.a.m1635b(this);
    }

    public int hashCode() {
        return m2666v();
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: i */
    public List mo1631i(int i8) {
        List list = this.f2396f[i8];
        return list == null ? AbstractC2370p.m11036j() : list;
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: j */
    public InterfaceC0368d mo1632j(int i8) {
        return m2665t()[i8].mo758a();
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: k */
    public boolean mo1633k(int i8) {
        return this.f2398h[i8];
    }

    /* JADX INFO: renamed from: q */
    public final void m2669q(String str, boolean z8) {
        AbstractC6232n.m31003e(str, "name");
        String[] strArr = this.f2395e;
        int i8 = this.f2394d + 1;
        this.f2394d = i8;
        strArr[i8] = str;
        this.f2398h[i8] = z8;
        this.f2396f[i8] = null;
        if (i8 == this.f2393c - 1) {
            this.f2399i = m2663r();
        }
    }

    public String toString() {
        return AbstractC2370p.m11073U(AbstractC6584d.m32097k(0, this.f2393c), ", ", mo1624a() + '(', ")", 0, null, new InterfaceC6123l() { // from class: F7.p
            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: a */
            public final Object mo103a(Object obj) {
                return C0565t.m2667w(this.f2387n, ((Integer) obj).intValue());
            }
        }, 24, null);
    }

    /* JADX INFO: renamed from: u */
    public final InterfaceC0368d[] m2670u() {
        return (InterfaceC0368d[]) this.f2401k.getValue();
    }
}
