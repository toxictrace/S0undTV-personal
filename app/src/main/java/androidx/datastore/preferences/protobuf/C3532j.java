package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.joda.time.DateTimeConstants;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3532j implements InterfaceC3537l0 {

    /* JADX INFO: renamed from: a */
    private final AbstractC3530i f15278a;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f15279a;

        static {
            int[] iArr = new int[AbstractC3535k0.b.values().length];
            f15279a = iArr;
            try {
                iArr[AbstractC3535k0.b.f15300w.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15279a[AbstractC3535k0.b.f15299v.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15279a[AbstractC3535k0.b.f15297t.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15279a[AbstractC3535k0.b.f15288D.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15279a[AbstractC3535k0.b.f15290F.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f15279a[AbstractC3535k0.b.f15286B.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f15279a[AbstractC3535k0.b.f15298u.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f15279a[AbstractC3535k0.b.f15295r.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f15279a[AbstractC3535k0.b.f15289E.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f15279a[AbstractC3535k0.b.f15291G.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f15279a[AbstractC3535k0.b.f15296s.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f15279a[AbstractC3535k0.b.f15301x.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private C3532j(AbstractC3530i abstractC3530i) {
        AbstractC3530i abstractC3530i2 = (AbstractC3530i) AbstractC3546u.m16795b(abstractC3530i, "output");
        this.f15278a = abstractC3530i2;
        abstractC3530i2.f15247a = this;
    }

    /* JADX INFO: renamed from: P */
    public static C3532j m16618P(AbstractC3530i abstractC3530i) {
        C3532j c3532j = abstractC3530i.f15247a;
        return c3532j != null ? c3532j : new C3532j(abstractC3530i);
    }

    /* JADX INFO: renamed from: Q */
    private void m16619Q(int i8, List list, boolean z8) {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f15278a.mo16518a0(i8, ((Boolean) list.get(i9)).booleanValue());
                i9++;
            }
            return;
        }
        this.f15278a.mo16509M0(i8, 2);
        int iM16474d = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iM16474d += AbstractC3530i.m16474d(((Boolean) list.get(i10)).booleanValue());
        }
        this.f15278a.mo16511O0(iM16474d);
        while (i9 < list.size()) {
            this.f15278a.m16519b0(((Boolean) list.get(i9)).booleanValue());
            i9++;
        }
    }

    /* JADX INFO: renamed from: R */
    private void m16620R(int i8, boolean z8, Object obj, C3491C.a aVar) {
        this.f15278a.mo16509M0(i8, 2);
        this.f15278a.mo16511O0(C3491C.m16020b(aVar, Boolean.valueOf(z8), obj));
        C3491C.m16022e(this.f15278a, aVar, Boolean.valueOf(z8), obj);
    }

    /* JADX INFO: renamed from: S */
    private void m16621S(int i8, C3491C.a aVar, Map map) {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator it = map.keySet().iterator();
        int i9 = 0;
        while (it.hasNext()) {
            iArr[i9] = ((Integer) it.next()).intValue();
            i9++;
        }
        Arrays.sort(iArr);
        for (int i10 = 0; i10 < size; i10++) {
            int i11 = iArr[i10];
            Object obj = map.get(Integer.valueOf(i11));
            this.f15278a.mo16509M0(i8, 2);
            this.f15278a.mo16511O0(C3491C.m16020b(aVar, Integer.valueOf(i11), obj));
            C3491C.m16022e(this.f15278a, aVar, Integer.valueOf(i11), obj);
        }
    }

    /* JADX INFO: renamed from: T */
    private void m16622T(int i8, C3491C.a aVar, Map map) {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator it = map.keySet().iterator();
        int i9 = 0;
        while (it.hasNext()) {
            jArr[i9] = ((Long) it.next()).longValue();
            i9++;
        }
        Arrays.sort(jArr);
        for (int i10 = 0; i10 < size; i10++) {
            long j8 = jArr[i10];
            Object obj = map.get(Long.valueOf(j8));
            this.f15278a.mo16509M0(i8, 2);
            this.f15278a.mo16511O0(C3491C.m16020b(aVar, Long.valueOf(j8), obj));
            C3491C.m16022e(this.f15278a, aVar, Long.valueOf(j8), obj);
        }
    }

    /* JADX INFO: renamed from: U */
    private void m16623U(int i8, C3491C.a aVar, Map map) {
        switch (a.f15279a[aVar.f15123a.ordinal()]) {
            case 1:
                Object obj = map.get(Boolean.FALSE);
                if (obj != null) {
                    m16620R(i8, false, obj, aVar);
                }
                Object obj2 = map.get(Boolean.TRUE);
                if (obj2 != null) {
                    m16620R(i8, true, obj2, aVar);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                m16621S(i8, aVar, map);
                return;
            case 7:
            case 8:
            case DateTimeConstants.SEPTEMBER /* 9 */:
            case DateTimeConstants.OCTOBER /* 10 */:
            case DateTimeConstants.NOVEMBER /* 11 */:
                m16622T(i8, aVar, map);
                return;
            case DateTimeConstants.DECEMBER /* 12 */:
                m16624V(i8, aVar, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + aVar.f15123a);
        }
    }

    /* JADX INFO: renamed from: V */
    private void m16624V(int i8, C3491C.a aVar, Map map) {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator it = map.keySet().iterator();
        int i9 = 0;
        while (it.hasNext()) {
            strArr[i9] = (String) it.next();
            i9++;
        }
        Arrays.sort(strArr);
        for (int i10 = 0; i10 < size; i10++) {
            String str = strArr[i10];
            Object obj = map.get(str);
            this.f15278a.mo16509M0(i8, 2);
            this.f15278a.mo16511O0(C3491C.m16020b(aVar, str, obj));
            C3491C.m16022e(this.f15278a, aVar, str, obj);
        }
    }

    /* JADX INFO: renamed from: W */
    private void m16625W(int i8, List list, boolean z8) {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f15278a.m16524g0(i8, ((Double) list.get(i9)).doubleValue());
                i9++;
            }
            return;
        }
        this.f15278a.mo16509M0(i8, 2);
        int iM16479i = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iM16479i += AbstractC3530i.m16479i(((Double) list.get(i10)).doubleValue());
        }
        this.f15278a.mo16511O0(iM16479i);
        while (i9 < list.size()) {
            this.f15278a.m16525h0(((Double) list.get(i9)).doubleValue());
            i9++;
        }
    }

    /* JADX INFO: renamed from: X */
    private void m16626X(int i8, List list, boolean z8) {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f15278a.m16526i0(i8, ((Integer) list.get(i9)).intValue());
                i9++;
            }
            return;
        }
        this.f15278a.mo16509M0(i8, 2);
        int iM16481k = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iM16481k += AbstractC3530i.m16481k(((Integer) list.get(i10)).intValue());
        }
        this.f15278a.mo16511O0(iM16481k);
        while (i9 < list.size()) {
            this.f15278a.m16527j0(((Integer) list.get(i9)).intValue());
            i9++;
        }
    }

    /* JADX INFO: renamed from: Y */
    private void m16627Y(int i8, List list, boolean z8) {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f15278a.mo16528k0(i8, ((Integer) list.get(i9)).intValue());
                i9++;
            }
            return;
        }
        this.f15278a.mo16509M0(i8, 2);
        int iM16483m = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iM16483m += AbstractC3530i.m16483m(((Integer) list.get(i10)).intValue());
        }
        this.f15278a.mo16511O0(iM16483m);
        while (i9 < list.size()) {
            this.f15278a.mo16529l0(((Integer) list.get(i9)).intValue());
            i9++;
        }
    }

    /* JADX INFO: renamed from: Z */
    private void m16628Z(int i8, List list, boolean z8) {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f15278a.mo16530m0(i8, ((Long) list.get(i9)).longValue());
                i9++;
            }
            return;
        }
        this.f15278a.mo16509M0(i8, 2);
        int iM16485o = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iM16485o += AbstractC3530i.m16485o(((Long) list.get(i10)).longValue());
        }
        this.f15278a.mo16511O0(iM16485o);
        while (i9 < list.size()) {
            this.f15278a.mo16531n0(((Long) list.get(i9)).longValue());
            i9++;
        }
    }

    /* JADX INFO: renamed from: a0 */
    private void m16629a0(int i8, List list, boolean z8) {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f15278a.m16532o0(i8, ((Float) list.get(i9)).floatValue());
                i9++;
            }
            return;
        }
        this.f15278a.mo16509M0(i8, 2);
        int iM16487q = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iM16487q += AbstractC3530i.m16487q(((Float) list.get(i10)).floatValue());
        }
        this.f15278a.mo16511O0(iM16487q);
        while (i9 < list.size()) {
            this.f15278a.m16533p0(((Float) list.get(i9)).floatValue());
            i9++;
        }
    }

    /* JADX INFO: renamed from: b0 */
    private void m16630b0(int i8, List list, boolean z8) {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f15278a.mo16538u0(i8, ((Integer) list.get(i9)).intValue());
                i9++;
            }
            return;
        }
        this.f15278a.mo16509M0(i8, 2);
        int iM16492v = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iM16492v += AbstractC3530i.m16492v(((Integer) list.get(i10)).intValue());
        }
        this.f15278a.mo16511O0(iM16492v);
        while (i9 < list.size()) {
            this.f15278a.mo16539v0(((Integer) list.get(i9)).intValue());
            i9++;
        }
    }

    /* JADX INFO: renamed from: c0 */
    private void m16631c0(int i8, List list, boolean z8) {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f15278a.m16540w0(i8, ((Long) list.get(i9)).longValue());
                i9++;
            }
            return;
        }
        this.f15278a.mo16509M0(i8, 2);
        int iM16494x = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iM16494x += AbstractC3530i.m16494x(((Long) list.get(i10)).longValue());
        }
        this.f15278a.mo16511O0(iM16494x);
        while (i9 < list.size()) {
            this.f15278a.m16541x0(((Long) list.get(i9)).longValue());
            i9++;
        }
    }

    /* JADX INFO: renamed from: d0 */
    private void m16632d0(int i8, List list, boolean z8) {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f15278a.m16499C0(i8, ((Integer) list.get(i9)).intValue());
                i9++;
            }
            return;
        }
        this.f15278a.mo16509M0(i8, 2);
        int iM16455F = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iM16455F += AbstractC3530i.m16455F(((Integer) list.get(i10)).intValue());
        }
        this.f15278a.mo16511O0(iM16455F);
        while (i9 < list.size()) {
            this.f15278a.m16500D0(((Integer) list.get(i9)).intValue());
            i9++;
        }
    }

    /* JADX INFO: renamed from: e0 */
    private void m16633e0(int i8, List list, boolean z8) {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f15278a.m16501E0(i8, ((Long) list.get(i9)).longValue());
                i9++;
            }
            return;
        }
        this.f15278a.mo16509M0(i8, 2);
        int iM16457H = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iM16457H += AbstractC3530i.m16457H(((Long) list.get(i10)).longValue());
        }
        this.f15278a.mo16511O0(iM16457H);
        while (i9 < list.size()) {
            this.f15278a.m16502F0(((Long) list.get(i9)).longValue());
            i9++;
        }
    }

    /* JADX INFO: renamed from: g0 */
    private void m16634g0(int i8, List list, boolean z8) {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f15278a.m16505I0(i8, ((Long) list.get(i9)).longValue());
                i9++;
            }
            return;
        }
        this.f15278a.mo16509M0(i8, 2);
        int iM16461L = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iM16461L += AbstractC3530i.m16461L(((Long) list.get(i10)).longValue());
        }
        this.f15278a.mo16511O0(iM16461L);
        while (i9 < list.size()) {
            this.f15278a.m16506J0(((Long) list.get(i9)).longValue());
            i9++;
        }
    }

    /* JADX INFO: renamed from: i0 */
    private void m16635i0(int i8, List list, boolean z8) {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f15278a.mo16512P0(i8, ((Long) list.get(i9)).longValue());
                i9++;
            }
            return;
        }
        this.f15278a.mo16509M0(i8, 2);
        int iM16468S = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iM16468S += AbstractC3530i.m16468S(((Long) list.get(i10)).longValue());
        }
        this.f15278a.mo16511O0(iM16468S);
        while (i9 < list.size()) {
            this.f15278a.mo16513Q0(((Long) list.get(i9)).longValue());
            i9++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: A */
    public void mo16636A(int i8, List list, boolean z8) {
        m16619Q(i8, list, z8);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: B */
    public void mo16637B(int i8, List list, boolean z8) {
        m16660h0(i8, list, z8);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: C */
    public void mo16638C(int i8, List list, boolean z8) {
        m16634g0(i8, list, z8);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: D */
    public void mo16639D(int i8, long j8) {
        this.f15278a.m16505I0(i8, j8);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: E */
    public void mo16640E(int i8, float f9) {
        this.f15278a.m16532o0(i8, f9);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: F */
    public void mo16641F(int i8) {
        this.f15278a.mo16509M0(i8, 4);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: G */
    public void mo16642G(int i8, List list, boolean z8) {
        m16657f0(i8, list, z8);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: H */
    public void mo16643H(int i8, int i9) {
        this.f15278a.m16526i0(i8, i9);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: I */
    public void mo16644I(int i8, List list, boolean z8) {
        m16631c0(i8, list, z8);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: J */
    public void mo16645J(int i8, List list, boolean z8) {
        m16626X(i8, list, z8);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: K */
    public void mo16646K(int i8, List list, boolean z8) {
        m16625W(i8, list, z8);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: L */
    public void mo16647L(int i8, C3491C.a aVar, Map map) {
        if (this.f15278a.m16516X()) {
            m16623U(i8, aVar, map);
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            this.f15278a.mo16509M0(i8, 2);
            this.f15278a.mo16511O0(C3491C.m16020b(aVar, entry.getKey(), entry.getValue()));
            C3491C.m16022e(this.f15278a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: M */
    public void mo16648M(int i8, int i9) {
        this.f15278a.m16503G0(i8, i9);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: N */
    public void mo16649N(int i8, List list) {
        for (int i9 = 0; i9 < list.size(); i9++) {
            this.f15278a.mo16522e0(i8, (AbstractC3524f) list.get(i9));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: O */
    public void mo16650O(int i8, Object obj, InterfaceC3512Y interfaceC3512Y) {
        this.f15278a.m16535r0(i8, (InterfaceC3498J) obj, interfaceC3512Y);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: a */
    public void mo16651a(int i8, List list, boolean z8) {
        m16629a0(i8, list, z8);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: b */
    public void mo16652b(int i8, int i9) {
        this.f15278a.mo16510N0(i8, i9);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: c */
    public final void mo16653c(int i8, Object obj) {
        if (obj instanceof AbstractC3524f) {
            this.f15278a.mo16498B0(i8, (AbstractC3524f) obj);
        } else {
            this.f15278a.mo16497A0(i8, (InterfaceC3498J) obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: d */
    public void mo16654d(int i8, int i9) {
        this.f15278a.mo16528k0(i8, i9);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: e */
    public void mo16655e(int i8, double d9) {
        this.f15278a.m16524g0(i8, d9);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: f */
    public void mo16656f(int i8, List list, boolean z8) {
        m16633e0(i8, list, z8);
    }

    /* JADX INFO: renamed from: f0 */
    public void m16657f0(int i8, List list, boolean z8) {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f15278a.m16503G0(i8, ((Integer) list.get(i9)).intValue());
                i9++;
            }
            return;
        }
        this.f15278a.mo16509M0(i8, 2);
        int iM16459J = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iM16459J += AbstractC3530i.m16459J(((Integer) list.get(i10)).intValue());
        }
        this.f15278a.mo16511O0(iM16459J);
        while (i9 < list.size()) {
            this.f15278a.m16504H0(((Integer) list.get(i9)).intValue());
            i9++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: g */
    public void mo16658g(int i8, List list, boolean z8) {
        m16635i0(i8, list, z8);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: h */
    public void mo16659h(int i8, long j8) {
        this.f15278a.mo16530m0(i8, j8);
    }

    /* JADX INFO: renamed from: h0 */
    public void m16660h0(int i8, List list, boolean z8) {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f15278a.mo16510N0(i8, ((Integer) list.get(i9)).intValue());
                i9++;
            }
            return;
        }
        this.f15278a.mo16509M0(i8, 2);
        int iM16466Q = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iM16466Q += AbstractC3530i.m16466Q(((Integer) list.get(i10)).intValue());
        }
        this.f15278a.mo16511O0(iM16466Q);
        while (i9 < list.size()) {
            this.f15278a.mo16511O0(((Integer) list.get(i9)).intValue());
            i9++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: i */
    public InterfaceC3537l0.a mo16661i() {
        return InterfaceC3537l0.a.ASCENDING;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: j */
    public void mo16662j(int i8, List list, InterfaceC3512Y interfaceC3512Y) {
        for (int i9 = 0; i9 < list.size(); i9++) {
            mo16678z(i8, list.get(i9), interfaceC3512Y);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: k */
    public void mo16663k(int i8, List list) {
        for (int i9 = 0; i9 < list.size(); i9++) {
            this.f15278a.mo16507K0(i8, (String) list.get(i9));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: l */
    public void mo16664l(int i8, List list, InterfaceC3512Y interfaceC3512Y) {
        for (int i9 = 0; i9 < list.size(); i9++) {
            mo16650O(i8, list.get(i9), interfaceC3512Y);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: m */
    public void mo16665m(int i8, String str) {
        this.f15278a.mo16507K0(i8, str);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: n */
    public void mo16666n(int i8, long j8) {
        this.f15278a.mo16512P0(i8, j8);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: o */
    public void mo16667o(int i8, List list, boolean z8) {
        m16630b0(i8, list, z8);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: p */
    public void mo16668p(int i8, long j8) {
        this.f15278a.m16540w0(i8, j8);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: q */
    public void mo16669q(int i8, boolean z8) {
        this.f15278a.mo16518a0(i8, z8);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: r */
    public void mo16670r(int i8, int i9) {
        this.f15278a.m16499C0(i8, i9);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: s */
    public void mo16671s(int i8) {
        this.f15278a.mo16509M0(i8, 3);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: t */
    public void mo16672t(int i8, int i9) {
        this.f15278a.mo16538u0(i8, i9);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: u */
    public void mo16673u(int i8, List list, boolean z8) {
        m16628Z(i8, list, z8);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: v */
    public void mo16674v(int i8, List list, boolean z8) {
        m16632d0(i8, list, z8);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: w */
    public void mo16675w(int i8, AbstractC3524f abstractC3524f) {
        this.f15278a.mo16522e0(i8, abstractC3524f);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: x */
    public void mo16676x(int i8, long j8) {
        this.f15278a.m16501E0(i8, j8);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: y */
    public void mo16677y(int i8, List list, boolean z8) {
        m16627Y(i8, list, z8);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3537l0
    /* JADX INFO: renamed from: z */
    public void mo16678z(int i8, Object obj, InterfaceC3512Y interfaceC3512Y) {
        this.f15278a.mo16542y0(i8, (InterfaceC3498J) obj, interfaceC3512Y);
    }
}
