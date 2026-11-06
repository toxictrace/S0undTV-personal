package androidx.datastore.preferences.protobuf;

import java.util.List;
import java.util.Map;
import org.joda.time.DateTimeConstants;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3528h implements InterfaceC3511X {

    /* JADX INFO: renamed from: a */
    private final AbstractC3526g f15240a;

    /* JADX INFO: renamed from: b */
    private int f15241b;

    /* JADX INFO: renamed from: c */
    private int f15242c;

    /* JADX INFO: renamed from: d */
    private int f15243d = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f15244a;

        static {
            int[] iArr = new int[AbstractC3535k0.b.values().length];
            f15244a = iArr;
            try {
                iArr[AbstractC3535k0.b.f15300w.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15244a[AbstractC3535k0.b.f15285A.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15244a[AbstractC3535k0.b.f15293p.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15244a[AbstractC3535k0.b.f15287C.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15244a[AbstractC3535k0.b.f15299v.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f15244a[AbstractC3535k0.b.f15298u.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f15244a[AbstractC3535k0.b.f15294q.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f15244a[AbstractC3535k0.b.f15297t.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f15244a[AbstractC3535k0.b.f15295r.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f15244a[AbstractC3535k0.b.f15303z.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f15244a[AbstractC3535k0.b.f15288D.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f15244a[AbstractC3535k0.b.f15289E.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f15244a[AbstractC3535k0.b.f15290F.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f15244a[AbstractC3535k0.b.f15291G.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f15244a[AbstractC3535k0.b.f15301x.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f15244a[AbstractC3535k0.b.f15286B.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f15244a[AbstractC3535k0.b.f15296s.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private C3528h(AbstractC3526g abstractC3526g) {
        AbstractC3526g abstractC3526g2 = (AbstractC3526g) AbstractC3546u.m16795b(abstractC3526g, "input");
        this.f15240a = abstractC3526g2;
        abstractC3526g2.f15215d = this;
    }

    /* JADX INFO: renamed from: O */
    public static C3528h m16422O(AbstractC3526g abstractC3526g) {
        C3528h c3528h = abstractC3526g.f15215d;
        return c3528h != null ? c3528h : new C3528h(abstractC3526g);
    }

    /* JADX INFO: renamed from: P */
    private void m16423P(Object obj, InterfaceC3512Y interfaceC3512Y, C3538m c3538m) {
        int i8 = this.f15242c;
        this.f15242c = AbstractC3535k0.m16706c(AbstractC3535k0.m16704a(this.f15241b), 4);
        try {
            interfaceC3512Y.mo16123b(obj, this, c3538m);
            if (this.f15241b != this.f15242c) {
                throw C3547v.m16808h();
            }
            this.f15242c = i8;
        } catch (Throwable th) {
            this.f15242c = i8;
            throw th;
        }
    }

    /* JADX INFO: renamed from: Q */
    private void m16424Q(Object obj, InterfaceC3512Y interfaceC3512Y, C3538m c3538m) throws C3547v {
        int iMo16348D = this.f15240a.mo16348D();
        AbstractC3526g abstractC3526g = this.f15240a;
        if (abstractC3526g.f15212a >= abstractC3526g.f15213b) {
            throw C3547v.m16809i();
        }
        int iMo16357m = abstractC3526g.mo16357m(iMo16348D);
        this.f15240a.f15212a++;
        interfaceC3512Y.mo16123b(obj, this, c3538m);
        this.f15240a.mo16352a(0);
        AbstractC3526g abstractC3526g2 = this.f15240a;
        abstractC3526g2.f15212a--;
        abstractC3526g2.mo16356l(iMo16357m);
    }

    /* JADX INFO: renamed from: R */
    private Object m16425R(AbstractC3535k0.b bVar, Class cls, C3538m c3538m) {
        switch (a.f15244a[bVar.ordinal()]) {
            case 1:
                return Boolean.valueOf(mo16174i());
            case 2:
                return mo16154C();
            case 3:
                return Double.valueOf(readDouble());
            case 4:
                return Integer.valueOf(mo16184s());
            case 5:
                return Integer.valueOf(mo16173h());
            case 6:
                return Long.valueOf(mo16169d());
            case 7:
                return Float.valueOf(readFloat());
            case 8:
                return Integer.valueOf(mo16156E());
            case DateTimeConstants.SEPTEMBER /* 9 */:
                return Long.valueOf(mo16163L());
            case DateTimeConstants.OCTOBER /* 10 */:
                return m16432U(cls, c3538m);
            case DateTimeConstants.NOVEMBER /* 11 */:
                return Integer.valueOf(mo16159H());
            case DateTimeConstants.DECEMBER /* 12 */:
                return Long.valueOf(mo16175j());
            case 13:
                return Integer.valueOf(mo16187v());
            case 14:
                return Long.valueOf(mo16188w());
            case 15:
                return mo16164M();
            case 16:
                return Integer.valueOf(mo16177l());
            case 17:
                return Long.valueOf(mo16168c());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    /* JADX INFO: renamed from: S */
    private Object m16426S(InterfaceC3512Y interfaceC3512Y, C3538m c3538m) {
        Object objMo16129h = interfaceC3512Y.mo16129h();
        m16423P(objMo16129h, interfaceC3512Y, c3538m);
        interfaceC3512Y.mo16124c(objMo16129h);
        return objMo16129h;
    }

    /* JADX INFO: renamed from: T */
    private Object m16427T(InterfaceC3512Y interfaceC3512Y, C3538m c3538m) throws C3547v {
        Object objMo16129h = interfaceC3512Y.mo16129h();
        m16424Q(objMo16129h, interfaceC3512Y, c3538m);
        interfaceC3512Y.mo16124c(objMo16129h);
        return objMo16129h;
    }

    /* JADX INFO: renamed from: W */
    private void m16428W(int i8) throws C3547v {
        if (this.f15240a.mo16354e() != i8) {
            throw C3547v.m16811m();
        }
    }

    /* JADX INFO: renamed from: X */
    private void m16429X(int i8) throws C3547v.a {
        if (AbstractC3535k0.m16705b(this.f15241b) != i8) {
            throw C3547v.m16805e();
        }
    }

    /* JADX INFO: renamed from: Y */
    private void m16430Y(int i8) throws C3547v {
        if ((i8 & 3) != 0) {
            throw C3547v.m16808h();
        }
    }

    /* JADX INFO: renamed from: Z */
    private void m16431Z(int i8) throws C3547v {
        if ((i8 & 7) != 0) {
            throw C3547v.m16808h();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: A */
    public void mo16152A(List list) throws C3547v.a {
        m16433V(list, false);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: B */
    public void mo16153B(List list) throws C3547v.a {
        m16433V(list, true);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: C */
    public AbstractC3524f mo16154C() throws C3547v.a {
        m16429X(2);
        return this.f15240a.mo16359o();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: D */
    public void mo16155D(List list) throws C3547v {
        int iMo16347C;
        int iM16705b = AbstractC3535k0.m16705b(this.f15241b);
        if (iM16705b == 2) {
            int iMo16348D = this.f15240a.mo16348D();
            m16430Y(iMo16348D);
            int iMo16354e = this.f15240a.mo16354e() + iMo16348D;
            do {
                list.add(Float.valueOf(this.f15240a.mo16364t()));
            } while (this.f15240a.mo16354e() < iMo16354e);
            return;
        }
        if (iM16705b != 5) {
            throw C3547v.m16805e();
        }
        do {
            list.add(Float.valueOf(this.f15240a.mo16364t()));
            if (this.f15240a.mo16355f()) {
                return;
            } else {
                iMo16347C = this.f15240a.mo16347C();
            }
        } while (iMo16347C == this.f15241b);
        this.f15243d = iMo16347C;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: E */
    public int mo16156E() throws C3547v.a {
        m16429X(0);
        return this.f15240a.mo16365u();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: F */
    public void mo16157F(List list, InterfaceC3512Y interfaceC3512Y, C3538m c3538m) throws C3547v.a {
        int iMo16347C;
        if (AbstractC3535k0.m16705b(this.f15241b) != 3) {
            throw C3547v.m16805e();
        }
        int i8 = this.f15241b;
        do {
            list.add(m16426S(interfaceC3512Y, c3538m));
            if (this.f15240a.mo16355f() || this.f15243d != 0) {
                return;
            } else {
                iMo16347C = this.f15240a.mo16347C();
            }
        } while (iMo16347C == i8);
        this.f15243d = iMo16347C;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: G */
    public boolean mo16158G() {
        int i8;
        if (this.f15240a.mo16355f() || (i8 = this.f15241b) == this.f15242c) {
            return false;
        }
        return this.f15240a.mo16350F(i8);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: H */
    public int mo16159H() throws C3547v.a {
        m16429X(5);
        return this.f15240a.mo16367w();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: I */
    public void mo16160I(List list) throws C3547v.a {
        int iMo16347C;
        if (AbstractC3535k0.m16705b(this.f15241b) != 2) {
            throw C3547v.m16805e();
        }
        do {
            list.add(mo16154C());
            if (this.f15240a.mo16355f()) {
                return;
            } else {
                iMo16347C = this.f15240a.mo16347C();
            }
        } while (iMo16347C == this.f15241b);
        this.f15243d = iMo16347C;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: J */
    public void mo16161J(List list) throws C3547v {
        int iMo16347C;
        int iM16705b = AbstractC3535k0.m16705b(this.f15241b);
        if (iM16705b == 1) {
            do {
                list.add(Double.valueOf(this.f15240a.mo16360p()));
                if (this.f15240a.mo16355f()) {
                    return;
                } else {
                    iMo16347C = this.f15240a.mo16347C();
                }
            } while (iMo16347C == this.f15241b);
            this.f15243d = iMo16347C;
            return;
        }
        if (iM16705b != 2) {
            throw C3547v.m16805e();
        }
        int iMo16348D = this.f15240a.mo16348D();
        m16431Z(iMo16348D);
        int iMo16354e = this.f15240a.mo16354e() + iMo16348D;
        do {
            list.add(Double.valueOf(this.f15240a.mo16360p()));
        } while (this.f15240a.mo16354e() < iMo16354e);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: K */
    public void mo16162K(List list, InterfaceC3512Y interfaceC3512Y, C3538m c3538m) throws C3547v.a {
        int iMo16347C;
        if (AbstractC3535k0.m16705b(this.f15241b) != 2) {
            throw C3547v.m16805e();
        }
        int i8 = this.f15241b;
        do {
            list.add(m16427T(interfaceC3512Y, c3538m));
            if (this.f15240a.mo16355f() || this.f15243d != 0) {
                return;
            } else {
                iMo16347C = this.f15240a.mo16347C();
            }
        } while (iMo16347C == i8);
        this.f15243d = iMo16347C;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: L */
    public long mo16163L() throws C3547v.a {
        m16429X(0);
        return this.f15240a.mo16366v();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: M */
    public String mo16164M() throws C3547v.a {
        m16429X(2);
        return this.f15240a.mo16346B();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: N */
    public void mo16165N(List list) throws C3547v {
        int iMo16347C;
        int iM16705b = AbstractC3535k0.m16705b(this.f15241b);
        if (iM16705b == 1) {
            do {
                list.add(Long.valueOf(this.f15240a.mo16363s()));
                if (this.f15240a.mo16355f()) {
                    return;
                } else {
                    iMo16347C = this.f15240a.mo16347C();
                }
            } while (iMo16347C == this.f15241b);
            this.f15243d = iMo16347C;
            return;
        }
        if (iM16705b != 2) {
            throw C3547v.m16805e();
        }
        int iMo16348D = this.f15240a.mo16348D();
        m16431Z(iMo16348D);
        int iMo16354e = this.f15240a.mo16354e() + iMo16348D;
        do {
            list.add(Long.valueOf(this.f15240a.mo16363s()));
        } while (this.f15240a.mo16354e() < iMo16354e);
    }

    /* JADX INFO: renamed from: U */
    public Object m16432U(Class cls, C3538m c3538m) throws C3547v.a {
        m16429X(2);
        return m16427T(C3508U.m16140a().m16142c(cls), c3538m);
    }

    /* JADX INFO: renamed from: V */
    public void m16433V(List list, boolean z8) throws C3547v.a {
        int iMo16347C;
        if (AbstractC3535k0.m16705b(this.f15241b) != 2) {
            throw C3547v.m16805e();
        }
        do {
            list.add(z8 ? mo16164M() : mo16190y());
            if (this.f15240a.mo16355f()) {
                return;
            } else {
                iMo16347C = this.f15240a.mo16347C();
            }
        } while (iMo16347C == this.f15241b);
        this.f15243d = iMo16347C;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: a */
    public int mo16166a() {
        return this.f15241b;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: b */
    public void mo16167b(List list) throws C3547v {
        int iMo16347C;
        int iM16705b = AbstractC3535k0.m16705b(this.f15241b);
        if (iM16705b == 0) {
            do {
                list.add(Integer.valueOf(this.f15240a.mo16369y()));
                if (this.f15240a.mo16355f()) {
                    return;
                } else {
                    iMo16347C = this.f15240a.mo16347C();
                }
            } while (iMo16347C == this.f15241b);
            this.f15243d = iMo16347C;
            return;
        }
        if (iM16705b != 2) {
            throw C3547v.m16805e();
        }
        int iMo16354e = this.f15240a.mo16354e() + this.f15240a.mo16348D();
        do {
            list.add(Integer.valueOf(this.f15240a.mo16369y()));
        } while (this.f15240a.mo16354e() < iMo16354e);
        m16428W(iMo16354e);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: c */
    public long mo16168c() throws C3547v.a {
        m16429X(0);
        return this.f15240a.mo16349E();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: d */
    public long mo16169d() throws C3547v.a {
        m16429X(1);
        return this.f15240a.mo16363s();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: e */
    public void mo16170e(List list) throws C3547v {
        int iMo16347C;
        int iM16705b = AbstractC3535k0.m16705b(this.f15241b);
        if (iM16705b == 2) {
            int iMo16348D = this.f15240a.mo16348D();
            m16430Y(iMo16348D);
            int iMo16354e = this.f15240a.mo16354e() + iMo16348D;
            do {
                list.add(Integer.valueOf(this.f15240a.mo16367w()));
            } while (this.f15240a.mo16354e() < iMo16354e);
            return;
        }
        if (iM16705b != 5) {
            throw C3547v.m16805e();
        }
        do {
            list.add(Integer.valueOf(this.f15240a.mo16367w()));
            if (this.f15240a.mo16355f()) {
                return;
            } else {
                iMo16347C = this.f15240a.mo16347C();
            }
        } while (iMo16347C == this.f15241b);
        this.f15243d = iMo16347C;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: f */
    public void mo16171f(List list) throws C3547v {
        int iMo16347C;
        int iM16705b = AbstractC3535k0.m16705b(this.f15241b);
        if (iM16705b == 0) {
            do {
                list.add(Long.valueOf(this.f15240a.mo16370z()));
                if (this.f15240a.mo16355f()) {
                    return;
                } else {
                    iMo16347C = this.f15240a.mo16347C();
                }
            } while (iMo16347C == this.f15241b);
            this.f15243d = iMo16347C;
            return;
        }
        if (iM16705b != 2) {
            throw C3547v.m16805e();
        }
        int iMo16354e = this.f15240a.mo16354e() + this.f15240a.mo16348D();
        do {
            list.add(Long.valueOf(this.f15240a.mo16370z()));
        } while (this.f15240a.mo16354e() < iMo16354e);
        m16428W(iMo16354e);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: g */
    public void mo16172g(List list) throws C3547v {
        int iMo16347C;
        int iM16705b = AbstractC3535k0.m16705b(this.f15241b);
        if (iM16705b == 0) {
            do {
                list.add(Integer.valueOf(this.f15240a.mo16348D()));
                if (this.f15240a.mo16355f()) {
                    return;
                } else {
                    iMo16347C = this.f15240a.mo16347C();
                }
            } while (iMo16347C == this.f15241b);
            this.f15243d = iMo16347C;
            return;
        }
        if (iM16705b != 2) {
            throw C3547v.m16805e();
        }
        int iMo16354e = this.f15240a.mo16354e() + this.f15240a.mo16348D();
        do {
            list.add(Integer.valueOf(this.f15240a.mo16348D()));
        } while (this.f15240a.mo16354e() < iMo16354e);
        m16428W(iMo16354e);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: h */
    public int mo16173h() throws C3547v.a {
        m16429X(5);
        return this.f15240a.mo16362r();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: i */
    public boolean mo16174i() throws C3547v.a {
        m16429X(0);
        return this.f15240a.mo16358n();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: j */
    public long mo16175j() throws C3547v.a {
        m16429X(1);
        return this.f15240a.mo16368x();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: k */
    public void mo16176k(List list) throws C3547v {
        int iMo16347C;
        int iM16705b = AbstractC3535k0.m16705b(this.f15241b);
        if (iM16705b == 0) {
            do {
                list.add(Long.valueOf(this.f15240a.mo16349E()));
                if (this.f15240a.mo16355f()) {
                    return;
                } else {
                    iMo16347C = this.f15240a.mo16347C();
                }
            } while (iMo16347C == this.f15241b);
            this.f15243d = iMo16347C;
            return;
        }
        if (iM16705b != 2) {
            throw C3547v.m16805e();
        }
        int iMo16354e = this.f15240a.mo16354e() + this.f15240a.mo16348D();
        do {
            list.add(Long.valueOf(this.f15240a.mo16349E()));
        } while (this.f15240a.mo16354e() < iMo16354e);
        m16428W(iMo16354e);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: l */
    public int mo16177l() throws C3547v.a {
        m16429X(0);
        return this.f15240a.mo16348D();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: m */
    public void mo16178m(List list) throws C3547v {
        int iMo16347C;
        int iM16705b = AbstractC3535k0.m16705b(this.f15241b);
        if (iM16705b == 0) {
            do {
                list.add(Long.valueOf(this.f15240a.mo16366v()));
                if (this.f15240a.mo16355f()) {
                    return;
                } else {
                    iMo16347C = this.f15240a.mo16347C();
                }
            } while (iMo16347C == this.f15241b);
            this.f15243d = iMo16347C;
            return;
        }
        if (iM16705b != 2) {
            throw C3547v.m16805e();
        }
        int iMo16354e = this.f15240a.mo16354e() + this.f15240a.mo16348D();
        do {
            list.add(Long.valueOf(this.f15240a.mo16366v()));
        } while (this.f15240a.mo16354e() < iMo16354e);
        m16428W(iMo16354e);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: n */
    public void mo16179n(List list) throws C3547v {
        int iMo16347C;
        int iM16705b = AbstractC3535k0.m16705b(this.f15241b);
        if (iM16705b == 1) {
            do {
                list.add(Long.valueOf(this.f15240a.mo16368x()));
                if (this.f15240a.mo16355f()) {
                    return;
                } else {
                    iMo16347C = this.f15240a.mo16347C();
                }
            } while (iMo16347C == this.f15241b);
            this.f15243d = iMo16347C;
            return;
        }
        if (iM16705b != 2) {
            throw C3547v.m16805e();
        }
        int iMo16348D = this.f15240a.mo16348D();
        m16431Z(iMo16348D);
        int iMo16354e = this.f15240a.mo16354e() + iMo16348D;
        do {
            list.add(Long.valueOf(this.f15240a.mo16368x()));
        } while (this.f15240a.mo16354e() < iMo16354e);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: o */
    public void mo16180o(Object obj, InterfaceC3512Y interfaceC3512Y, C3538m c3538m) throws C3547v {
        m16429X(2);
        m16424Q(obj, interfaceC3512Y, c3538m);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: p */
    public void mo16181p(List list) throws C3547v {
        int iMo16347C;
        int iM16705b = AbstractC3535k0.m16705b(this.f15241b);
        if (iM16705b == 0) {
            do {
                list.add(Integer.valueOf(this.f15240a.mo16365u()));
                if (this.f15240a.mo16355f()) {
                    return;
                } else {
                    iMo16347C = this.f15240a.mo16347C();
                }
            } while (iMo16347C == this.f15241b);
            this.f15243d = iMo16347C;
            return;
        }
        if (iM16705b != 2) {
            throw C3547v.m16805e();
        }
        int iMo16354e = this.f15240a.mo16354e() + this.f15240a.mo16348D();
        do {
            list.add(Integer.valueOf(this.f15240a.mo16365u()));
        } while (this.f15240a.mo16354e() < iMo16354e);
        m16428W(iMo16354e);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: q */
    public void mo16182q(List list) throws C3547v {
        int iMo16347C;
        int iM16705b = AbstractC3535k0.m16705b(this.f15241b);
        if (iM16705b == 0) {
            do {
                list.add(Integer.valueOf(this.f15240a.mo16361q()));
                if (this.f15240a.mo16355f()) {
                    return;
                } else {
                    iMo16347C = this.f15240a.mo16347C();
                }
            } while (iMo16347C == this.f15241b);
            this.f15243d = iMo16347C;
            return;
        }
        if (iM16705b != 2) {
            throw C3547v.m16805e();
        }
        int iMo16354e = this.f15240a.mo16354e() + this.f15240a.mo16348D();
        do {
            list.add(Integer.valueOf(this.f15240a.mo16361q()));
        } while (this.f15240a.mo16354e() < iMo16354e);
        m16428W(iMo16354e);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: r */
    public void mo16183r(Map map, C3491C.a aVar, C3538m c3538m) throws C3547v.a {
        m16429X(2);
        int iMo16357m = this.f15240a.mo16357m(this.f15240a.mo16348D());
        Object objM16425R = aVar.f15124b;
        Object objM16425R2 = aVar.f15126d;
        while (true) {
            try {
                int iMo16191z = mo16191z();
                if (iMo16191z == Integer.MAX_VALUE || this.f15240a.mo16355f()) {
                    break;
                }
                if (iMo16191z == 1) {
                    objM16425R = m16425R(aVar.f15123a, null, null);
                } else if (iMo16191z != 2) {
                    try {
                        if (!mo16158G()) {
                            throw new C3547v("Unable to parse map entry.");
                        }
                    } catch (C3547v.a unused) {
                        if (!mo16158G()) {
                            throw new C3547v("Unable to parse map entry.");
                        }
                    }
                } else {
                    objM16425R2 = m16425R(aVar.f15125c, aVar.f15126d.getClass(), c3538m);
                }
            } catch (Throwable th) {
                this.f15240a.mo16356l(iMo16357m);
                throw th;
            }
        }
        map.put(objM16425R, objM16425R2);
        this.f15240a.mo16356l(iMo16357m);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    public double readDouble() throws C3547v.a {
        m16429X(1);
        return this.f15240a.mo16360p();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    public float readFloat() throws C3547v.a {
        m16429X(5);
        return this.f15240a.mo16364t();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: s */
    public int mo16184s() throws C3547v.a {
        m16429X(0);
        return this.f15240a.mo16361q();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: t */
    public void mo16185t(Object obj, InterfaceC3512Y interfaceC3512Y, C3538m c3538m) throws C3547v.a {
        m16429X(3);
        m16423P(obj, interfaceC3512Y, c3538m);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: u */
    public void mo16186u(List list) throws C3547v {
        int iMo16347C;
        int iM16705b = AbstractC3535k0.m16705b(this.f15241b);
        if (iM16705b == 2) {
            int iMo16348D = this.f15240a.mo16348D();
            m16430Y(iMo16348D);
            int iMo16354e = this.f15240a.mo16354e() + iMo16348D;
            do {
                list.add(Integer.valueOf(this.f15240a.mo16362r()));
            } while (this.f15240a.mo16354e() < iMo16354e);
            return;
        }
        if (iM16705b != 5) {
            throw C3547v.m16805e();
        }
        do {
            list.add(Integer.valueOf(this.f15240a.mo16362r()));
            if (this.f15240a.mo16355f()) {
                return;
            } else {
                iMo16347C = this.f15240a.mo16347C();
            }
        } while (iMo16347C == this.f15241b);
        this.f15243d = iMo16347C;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: v */
    public int mo16187v() throws C3547v.a {
        m16429X(0);
        return this.f15240a.mo16369y();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: w */
    public long mo16188w() throws C3547v.a {
        m16429X(0);
        return this.f15240a.mo16370z();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: x */
    public void mo16189x(List list) throws C3547v {
        int iMo16347C;
        int iM16705b = AbstractC3535k0.m16705b(this.f15241b);
        if (iM16705b == 0) {
            do {
                list.add(Boolean.valueOf(this.f15240a.mo16358n()));
                if (this.f15240a.mo16355f()) {
                    return;
                } else {
                    iMo16347C = this.f15240a.mo16347C();
                }
            } while (iMo16347C == this.f15241b);
            this.f15243d = iMo16347C;
            return;
        }
        if (iM16705b != 2) {
            throw C3547v.m16805e();
        }
        int iMo16354e = this.f15240a.mo16354e() + this.f15240a.mo16348D();
        do {
            list.add(Boolean.valueOf(this.f15240a.mo16358n()));
        } while (this.f15240a.mo16354e() < iMo16354e);
        m16428W(iMo16354e);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: y */
    public String mo16190y() throws C3547v.a {
        m16429X(2);
        return this.f15240a.mo16345A();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3511X
    /* JADX INFO: renamed from: z */
    public int mo16191z() {
        int i8 = this.f15243d;
        if (i8 != 0) {
            this.f15241b = i8;
            this.f15243d = 0;
        } else {
            this.f15241b = this.f15240a.mo16347C();
        }
        int i9 = this.f15241b;
        if (i9 == 0 || i9 == this.f15242c) {
            return Integer.MAX_VALUE;
        }
        return AbstractC3535k0.m16704a(i9);
    }
}
