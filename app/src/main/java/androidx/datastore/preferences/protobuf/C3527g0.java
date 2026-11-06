package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3527g0 {

    /* JADX INFO: renamed from: f */
    private static final C3527g0 f15234f = new C3527g0(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    private int f15235a;

    /* JADX INFO: renamed from: b */
    private int[] f15236b;

    /* JADX INFO: renamed from: c */
    private Object[] f15237c;

    /* JADX INFO: renamed from: d */
    private int f15238d;

    /* JADX INFO: renamed from: e */
    private boolean f15239e;

    private C3527g0() {
        this(0, new int[8], new Object[8], true);
    }

    /* JADX INFO: renamed from: b */
    private void m16404b(int i8) {
        int[] iArr = this.f15236b;
        if (i8 > iArr.length) {
            int i9 = this.f15235a;
            int i10 = i9 + (i9 / 2);
            if (i10 >= i8) {
                i8 = i10;
            }
            if (i8 < 8) {
                i8 = 8;
            }
            this.f15236b = Arrays.copyOf(iArr, i8);
            this.f15237c = Arrays.copyOf(this.f15237c, i8);
        }
    }

    /* JADX INFO: renamed from: c */
    public static C3527g0 m16405c() {
        return f15234f;
    }

    /* JADX INFO: renamed from: f */
    private static int m16406f(int[] iArr, int i8) {
        int i9 = 17;
        for (int i10 = 0; i10 < i8; i10++) {
            i9 = (i9 * 31) + iArr[i10];
        }
        return i9;
    }

    /* JADX INFO: renamed from: g */
    private static int m16407g(Object[] objArr, int i8) {
        int iHashCode = 17;
        for (int i9 = 0; i9 < i8; i9++) {
            iHashCode = (iHashCode * 31) + objArr[i9].hashCode();
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: j */
    static C3527g0 m16408j(C3527g0 c3527g0, C3527g0 c3527g1) {
        int i8 = c3527g0.f15235a + c3527g1.f15235a;
        int[] iArrCopyOf = Arrays.copyOf(c3527g0.f15236b, i8);
        System.arraycopy(c3527g1.f15236b, 0, iArrCopyOf, c3527g0.f15235a, c3527g1.f15235a);
        Object[] objArrCopyOf = Arrays.copyOf(c3527g0.f15237c, i8);
        System.arraycopy(c3527g1.f15237c, 0, objArrCopyOf, c3527g0.f15235a, c3527g1.f15235a);
        return new C3527g0(i8, iArrCopyOf, objArrCopyOf, true);
    }

    /* JADX INFO: renamed from: k */
    static C3527g0 m16409k() {
        return new C3527g0();
    }

    /* JADX INFO: renamed from: l */
    private static boolean m16410l(Object[] objArr, Object[] objArr2, int i8) {
        for (int i9 = 0; i9 < i8; i9++) {
            if (!objArr[i9].equals(objArr2[i9])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    private static boolean m16411o(int[] iArr, int[] iArr2, int i8) {
        for (int i9 = 0; i9 < i8; i9++) {
            if (iArr[i9] != iArr2[i9]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    private static void m16412q(int i8, Object obj, InterfaceC3537l0 interfaceC3537l0) {
        int iM16704a = AbstractC3535k0.m16704a(i8);
        int iM16705b = AbstractC3535k0.m16705b(i8);
        if (iM16705b == 0) {
            interfaceC3537l0.mo16668p(iM16704a, ((Long) obj).longValue());
            return;
        }
        if (iM16705b == 1) {
            interfaceC3537l0.mo16659h(iM16704a, ((Long) obj).longValue());
            return;
        }
        if (iM16705b == 2) {
            interfaceC3537l0.mo16675w(iM16704a, (AbstractC3524f) obj);
            return;
        }
        if (iM16705b != 3) {
            if (iM16705b != 5) {
                throw new RuntimeException(C3547v.m16805e());
            }
            interfaceC3537l0.mo16654d(iM16704a, ((Integer) obj).intValue());
        } else if (interfaceC3537l0.mo16661i() == InterfaceC3537l0.a.ASCENDING) {
            interfaceC3537l0.mo16671s(iM16704a);
            ((C3527g0) obj).m16421r(interfaceC3537l0);
            interfaceC3537l0.mo16641F(iM16704a);
        } else {
            interfaceC3537l0.mo16641F(iM16704a);
            ((C3527g0) obj).m16421r(interfaceC3537l0);
            interfaceC3537l0.mo16671s(iM16704a);
        }
    }

    /* JADX INFO: renamed from: a */
    void m16413a() {
        if (!this.f15239e) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: d */
    public int m16414d() {
        int iM16467R;
        int i8 = this.f15238d;
        if (i8 != -1) {
            return i8;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < this.f15235a; i10++) {
            int i11 = this.f15236b[i10];
            int iM16704a = AbstractC3535k0.m16704a(i11);
            int iM16705b = AbstractC3535k0.m16705b(i11);
            if (iM16705b == 0) {
                iM16467R = AbstractC3530i.m16467R(iM16704a, ((Long) this.f15237c[i10]).longValue());
            } else if (iM16705b == 1) {
                iM16467R = AbstractC3530i.m16484n(iM16704a, ((Long) this.f15237c[i10]).longValue());
            } else if (iM16705b == 2) {
                iM16467R = AbstractC3530i.m16476f(iM16704a, (AbstractC3524f) this.f15237c[i10]);
            } else if (iM16705b == 3) {
                iM16467R = (AbstractC3530i.m16464O(iM16704a) * 2) + ((C3527g0) this.f15237c[i10]).m16414d();
            } else {
                if (iM16705b != 5) {
                    throw new IllegalStateException(C3547v.m16805e());
                }
                iM16467R = AbstractC3530i.m16482l(iM16704a, ((Integer) this.f15237c[i10]).intValue());
            }
            i9 += iM16467R;
        }
        this.f15238d = i9;
        return i9;
    }

    /* JADX INFO: renamed from: e */
    public int m16415e() {
        int i8 = this.f15238d;
        if (i8 != -1) {
            return i8;
        }
        int iM16453D = 0;
        for (int i9 = 0; i9 < this.f15235a; i9++) {
            iM16453D += AbstractC3530i.m16453D(AbstractC3535k0.m16704a(this.f15236b[i9]), (AbstractC3524f) this.f15237c[i9]);
        }
        this.f15238d = iM16453D;
        return iM16453D;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C3527g0)) {
            return false;
        }
        C3527g0 c3527g0 = (C3527g0) obj;
        int i8 = this.f15235a;
        return i8 == c3527g0.f15235a && m16411o(this.f15236b, c3527g0.f15236b, i8) && m16410l(this.f15237c, c3527g0.f15237c, this.f15235a);
    }

    /* JADX INFO: renamed from: h */
    public void m16416h() {
        if (this.f15239e) {
            this.f15239e = false;
        }
    }

    public int hashCode() {
        int i8 = this.f15235a;
        return ((((527 + i8) * 31) + m16406f(this.f15236b, i8)) * 31) + m16407g(this.f15237c, this.f15235a);
    }

    /* JADX INFO: renamed from: i */
    C3527g0 m16417i(C3527g0 c3527g0) {
        if (c3527g0.equals(m16405c())) {
            return this;
        }
        m16413a();
        int i8 = this.f15235a + c3527g0.f15235a;
        m16404b(i8);
        System.arraycopy(c3527g0.f15236b, 0, this.f15236b, this.f15235a, c3527g0.f15235a);
        System.arraycopy(c3527g0.f15237c, 0, this.f15237c, this.f15235a, c3527g0.f15235a);
        this.f15235a = i8;
        return this;
    }

    /* JADX INFO: renamed from: m */
    final void m16418m(StringBuilder sb, int i8) {
        for (int i9 = 0; i9 < this.f15235a; i9++) {
            AbstractC3500L.m16060d(sb, i8, String.valueOf(AbstractC3535k0.m16704a(this.f15236b[i9])), this.f15237c[i9]);
        }
    }

    /* JADX INFO: renamed from: n */
    void m16419n(int i8, Object obj) {
        m16413a();
        m16404b(this.f15235a + 1);
        int[] iArr = this.f15236b;
        int i9 = this.f15235a;
        iArr[i9] = i8;
        this.f15237c[i9] = obj;
        this.f15235a = i9 + 1;
    }

    /* JADX INFO: renamed from: p */
    void m16420p(InterfaceC3537l0 interfaceC3537l0) {
        if (interfaceC3537l0.mo16661i() == InterfaceC3537l0.a.DESCENDING) {
            for (int i8 = this.f15235a - 1; i8 >= 0; i8--) {
                interfaceC3537l0.mo16653c(AbstractC3535k0.m16704a(this.f15236b[i8]), this.f15237c[i8]);
            }
            return;
        }
        for (int i9 = 0; i9 < this.f15235a; i9++) {
            interfaceC3537l0.mo16653c(AbstractC3535k0.m16704a(this.f15236b[i9]), this.f15237c[i9]);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m16421r(InterfaceC3537l0 interfaceC3537l0) {
        if (this.f15235a == 0) {
            return;
        }
        if (interfaceC3537l0.mo16661i() == InterfaceC3537l0.a.ASCENDING) {
            for (int i8 = 0; i8 < this.f15235a; i8++) {
                m16412q(this.f15236b[i8], this.f15237c[i8], interfaceC3537l0);
            }
            return;
        }
        for (int i9 = this.f15235a - 1; i9 >= 0; i9--) {
            m16412q(this.f15236b[i9], this.f15237c[i9], interfaceC3537l0);
        }
    }

    private C3527g0(int i8, int[] iArr, Object[] objArr, boolean z8) {
        this.f15238d = -1;
        this.f15235a = i8;
        this.f15236b = iArr;
        this.f15237c = objArr;
        this.f15239e = z8;
    }
}
