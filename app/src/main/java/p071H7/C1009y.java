package p071H7;

import p017B7.InterfaceC0210e;
import p035D7.AbstractC0370f;
import p035D7.AbstractC0371g;
import p035D7.InterfaceC0368d;
import p044E7.AbstractC0431b;
import p044E7.InterfaceC0433d;
import p062G7.AbstractC0739b;
import p062G7.C0741d;
import p062G7.InterfaceC0742e;
import p080I7.AbstractC1179b;
import p160R6.C2280l;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: H7.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1009y extends AbstractC0431b implements InterfaceC0742e {

    /* JADX INFO: renamed from: a */
    private final C0991g f3955a;

    /* JADX INFO: renamed from: b */
    private final AbstractC0739b f3956b;

    /* JADX INFO: renamed from: c */
    private final EnumC0983D f3957c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC0742e[] f3958d;

    /* JADX INFO: renamed from: e */
    private final AbstractC1179b f3959e;

    /* JADX INFO: renamed from: f */
    private final C0741d f3960f;

    /* JADX INFO: renamed from: g */
    private boolean f3961g;

    /* JADX INFO: renamed from: h */
    private String f3962h;

    /* JADX INFO: renamed from: i */
    private String f3963i;

    /* JADX INFO: renamed from: H7.y$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f3964a;

        static {
            int[] iArr = new int[EnumC0983D.values().length];
            try {
                iArr[EnumC0983D.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0983D.MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0983D.POLY_OBJ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f3964a = iArr;
        }
    }

    public C1009y(C0991g c0991g, AbstractC0739b abstractC0739b, EnumC0983D enumC0983D, InterfaceC0742e[] interfaceC0742eArr) {
        AbstractC6232n.m31003e(c0991g, "composer");
        AbstractC6232n.m31003e(abstractC0739b, "json");
        AbstractC6232n.m31003e(enumC0983D, "mode");
        this.f3955a = c0991g;
        this.f3956b = abstractC0739b;
        this.f3957c = enumC0983D;
        this.f3958d = interfaceC0742eArr;
        this.f3959e = mo3507m().m3488d();
        this.f3960f = mo3507m().m3487c();
        int iOrdinal = enumC0983D.ordinal();
        if (interfaceC0742eArr != null) {
            InterfaceC0742e interfaceC0742e = interfaceC0742eArr[iOrdinal];
            if (interfaceC0742e == null && interfaceC0742e == this) {
                return;
            }
            interfaceC0742eArr[iOrdinal] = this;
        }
    }

    /* JADX INFO: renamed from: u */
    private final void m4389u(String str, String str2) {
        this.f3955a.mo4322c();
        mo1965r(str);
        this.f3955a.m4324e(':');
        this.f3955a.mo4332m();
        mo1965r(str2);
    }

    @Override // p044E7.InterfaceC0435f
    /* JADX INFO: renamed from: a */
    public InterfaceC0433d mo1980a(InterfaceC0368d interfaceC0368d) {
        InterfaceC0742e interfaceC0742e;
        AbstractC6232n.m31003e(interfaceC0368d, "descriptor");
        EnumC0983D enumC0983DM4270b = AbstractC0984E.m4270b(mo3507m(), interfaceC0368d);
        char c9 = enumC0983DM4270b.f3914n;
        if (c9 != 0) {
            this.f3955a.m4324e(c9);
            this.f3955a.mo4321b();
        }
        String str = this.f3962h;
        if (str != null) {
            String strMo1624a = this.f3963i;
            if (strMo1624a == null) {
                strMo1624a = interfaceC0368d.mo1624a();
            }
            m4389u(str, strMo1624a);
            this.f3962h = null;
            this.f3963i = null;
        }
        if (this.f3957c == enumC0983DM4270b) {
            return this;
        }
        InterfaceC0742e[] interfaceC0742eArr = this.f3958d;
        return (interfaceC0742eArr == null || (interfaceC0742e = interfaceC0742eArr[enumC0983DM4270b.ordinal()]) == null) ? new C1009y(this.f3955a, mo3507m(), enumC0983DM4270b, this.f3958d) : interfaceC0742e;
    }

    @Override // p044E7.InterfaceC0433d
    /* JADX INFO: renamed from: b */
    public void mo1973b(InterfaceC0368d interfaceC0368d) {
        AbstractC6232n.m31003e(interfaceC0368d, "descriptor");
        if (this.f3957c.f3915o != 0) {
            this.f3955a.mo4333n();
            this.f3955a.mo4323d();
            this.f3955a.m4324e(this.f3957c.f3915o);
        }
    }

    @Override // p044E7.InterfaceC0435f
    /* JADX INFO: renamed from: c */
    public void mo1981c() {
        this.f3955a.m4328i("null");
    }

    @Override // p044E7.InterfaceC0435f
    /* JADX INFO: renamed from: e */
    public void mo1982e(double d9) {
        if (this.f3961g) {
            mo1965r(String.valueOf(d9));
        } else {
            this.f3955a.m4325f(d9);
        }
        if (this.f3960f.m3491b()) {
            return;
        }
        if (Double.isInfinite(d9) || Double.isNaN(d9)) {
            throw AbstractC1001q.m4348a(Double.valueOf(d9), this.f3955a.f3927a.toString());
        }
    }

    @Override // p044E7.InterfaceC0435f
    /* JADX INFO: renamed from: f */
    public void mo1983f(boolean z8) {
        if (this.f3961g) {
            mo1965r(String.valueOf(z8));
        } else {
            this.f3955a.m4329j(z8);
        }
    }

    @Override // p044E7.InterfaceC0433d
    /* JADX INFO: renamed from: g */
    public boolean mo1974g(InterfaceC0368d interfaceC0368d, int i8) {
        AbstractC6232n.m31003e(interfaceC0368d, "descriptor");
        return this.f3960f.m3498i();
    }

    @Override // p044E7.AbstractC0431b, p044E7.InterfaceC0433d
    /* JADX INFO: renamed from: h */
    public void mo1956h(InterfaceC0368d interfaceC0368d, int i8, InterfaceC0210e interfaceC0210e, Object obj) {
        AbstractC6232n.m31003e(interfaceC0368d, "descriptor");
        AbstractC6232n.m31003e(interfaceC0210e, "serializer");
        if (obj != null || this.f3960f.m3499j()) {
            super.mo1956h(interfaceC0368d, i8, interfaceC0210e, obj);
        }
    }

    @Override // p062G7.InterfaceC0742e
    /* JADX INFO: renamed from: m */
    public AbstractC0739b mo3507m() {
        return this.f3956b;
    }

    @Override // p044E7.AbstractC0431b, p044E7.InterfaceC0435f
    /* JADX INFO: renamed from: n */
    public void mo1961n(int i8) {
        if (this.f3961g) {
            mo1965r(String.valueOf(i8));
        } else {
            this.f3955a.m4326g(i8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005f  */
    @Override // p044E7.AbstractC0431b, p044E7.InterfaceC0435f
    /* JADX INFO: renamed from: o */
    public void mo1962o(InterfaceC0210e interfaceC0210e, Object obj) {
        String strM4379a;
        AbstractC6232n.m31003e(interfaceC0210e, "serializer");
        if (mo3507m().m3487c().m3505p()) {
            interfaceC0210e.mo761b(this, obj);
            return;
        }
        int i8 = AbstractC1007w.a.f3944a[mo3507m().m3487c().m3495f().ordinal()];
        if (i8 == 1 || i8 == 2) {
            strM4379a = null;
        } else {
            if (i8 != 3) {
                throw new C2280l();
            }
            AbstractC0370f abstractC0370fMo1627e = interfaceC0210e.mo758a().mo1627e();
            if (AbstractC6232n.m30999a(abstractC0370fMo1627e, AbstractC0371g.a.f1429a) || AbstractC6232n.m30999a(abstractC0370fMo1627e, AbstractC0371g.d.f1432a)) {
                strM4379a = AbstractC1007w.m4379a(interfaceC0210e.mo758a(), mo3507m());
            } else {
                strM4379a = null;
            }
        }
        if (strM4379a != null) {
            String strMo1624a = interfaceC0210e.mo758a().mo1624a();
            this.f3962h = strM4379a;
            this.f3963i = strMo1624a;
        }
        interfaceC0210e.mo761b(this, obj);
    }

    @Override // p044E7.AbstractC0431b, p044E7.InterfaceC0435f
    /* JADX INFO: renamed from: p */
    public void mo1963p(long j8) {
        if (this.f3961g) {
            mo1965r(String.valueOf(j8));
        } else {
            this.f3955a.m4327h(j8);
        }
    }

    @Override // p044E7.AbstractC0431b, p044E7.InterfaceC0435f
    /* JADX INFO: renamed from: r */
    public void mo1965r(String str) {
        AbstractC6232n.m31003e(str, "value");
        this.f3955a.m4330k(str);
    }

    @Override // p044E7.AbstractC0431b
    /* JADX INFO: renamed from: s */
    public boolean mo1966s(InterfaceC0368d interfaceC0368d, int i8) {
        AbstractC6232n.m31003e(interfaceC0368d, "descriptor");
        int i9 = a.f3964a[this.f3957c.ordinal()];
        if (i9 != 1) {
            boolean z8 = false;
            if (i9 != 2) {
                if (i9 != 3) {
                    if (!this.f3955a.m4320a()) {
                        this.f3955a.m4324e(',');
                    }
                    this.f3955a.mo4322c();
                    mo1965r(AbstractC1003s.m4363g(interfaceC0368d, mo3507m(), i8));
                    this.f3955a.m4324e(':');
                    this.f3955a.mo4332m();
                } else {
                    if (i8 == 0) {
                        this.f3961g = true;
                    }
                    if (i8 == 1) {
                        this.f3955a.m4324e(',');
                        this.f3955a.mo4332m();
                        this.f3961g = false;
                    }
                }
            } else if (this.f3955a.m4320a()) {
                this.f3961g = true;
                this.f3955a.mo4322c();
            } else {
                if (i8 % 2 == 0) {
                    this.f3955a.m4324e(',');
                    this.f3955a.mo4322c();
                    z8 = true;
                } else {
                    this.f3955a.m4324e(':');
                    this.f3955a.mo4332m();
                }
                this.f3961g = z8;
            }
        } else {
            if (!this.f3955a.m4320a()) {
                this.f3955a.m4324e(',');
            }
            this.f3955a.mo4322c();
        }
        return true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1009y(InterfaceC0996l interfaceC0996l, AbstractC0739b abstractC0739b, EnumC0983D enumC0983D, InterfaceC0742e[] interfaceC0742eArr) {
        this(AbstractC0993i.m4334a(interfaceC0996l, abstractC0739b), abstractC0739b, enumC0983D, interfaceC0742eArr);
        AbstractC6232n.m31003e(interfaceC0996l, "output");
        AbstractC6232n.m31003e(abstractC0739b, "json");
        AbstractC6232n.m31003e(enumC0983D, "mode");
        AbstractC6232n.m31003e(interfaceC0742eArr, "modeReuseCache");
    }
}
