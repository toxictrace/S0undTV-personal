package androidx.leanback.widget;

import android.view.View;
import android.view.ViewGroup;
import p372o0.C6759b;

/* JADX INFO: renamed from: androidx.leanback.widget.n0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3747n0 extends AbstractC3727d0 {

    /* JADX INFO: renamed from: o */
    private C3745m0 f16969o;

    /* JADX INFO: renamed from: p */
    boolean f16970p;

    /* JADX INFO: renamed from: q */
    int f16971q;

    /* JADX INFO: renamed from: androidx.leanback.widget.n0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a extends AbstractC3727d0.a {

        /* JADX INFO: renamed from: p */
        final b f16972p;

        public a(C3743l0 c3743l0, b bVar) {
            super(c3743l0);
            c3743l0.m18635b(bVar.f16892n);
            C3745m0.a aVar = bVar.f16976q;
            if (aVar != null) {
                c3743l0.m18634a(aVar.f16892n);
            }
            this.f16972p = bVar;
            bVar.f16975p = this;
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.n0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b extends AbstractC3727d0.a {

        /* JADX INFO: renamed from: A */
        InterfaceC3732g f16973A;

        /* JADX INFO: renamed from: B */
        private InterfaceC3730f f16974B;

        /* JADX INFO: renamed from: p */
        a f16975p;

        /* JADX INFO: renamed from: q */
        C3745m0.a f16976q;

        /* JADX INFO: renamed from: r */
        AbstractC3741k0 f16977r;

        /* JADX INFO: renamed from: s */
        Object f16978s;

        /* JADX INFO: renamed from: t */
        int f16979t;

        /* JADX INFO: renamed from: u */
        boolean f16980u;

        /* JADX INFO: renamed from: v */
        boolean f16981v;

        /* JADX INFO: renamed from: w */
        boolean f16982w;

        /* JADX INFO: renamed from: x */
        float f16983x;

        /* JADX INFO: renamed from: y */
        protected final C6759b f16984y;

        /* JADX INFO: renamed from: z */
        private View.OnKeyListener f16985z;

        public b(View view) {
            super(view);
            this.f16979t = 0;
            this.f16983x = 0.0f;
            this.f16984y = C6759b.m32408a(view.getContext());
        }

        /* JADX INFO: renamed from: b */
        public final C3745m0.a m18661b() {
            return this.f16976q;
        }

        /* JADX INFO: renamed from: c */
        public final InterfaceC3730f m18662c() {
            return this.f16974B;
        }

        /* JADX INFO: renamed from: d */
        public final InterfaceC3732g m18663d() {
            return this.f16973A;
        }

        /* JADX INFO: renamed from: e */
        public View.OnKeyListener m18664e() {
            return this.f16985z;
        }

        /* JADX INFO: renamed from: f */
        public final AbstractC3741k0 m18665f() {
            return this.f16977r;
        }

        /* JADX INFO: renamed from: g */
        public final Object m18666g() {
            return this.f16978s;
        }

        /* JADX INFO: renamed from: h */
        public Object mo18410h() {
            return null;
        }

        /* JADX INFO: renamed from: i */
        public AbstractC3727d0.a mo18411i() {
            return null;
        }

        /* JADX INFO: renamed from: j */
        public final boolean m18667j() {
            return this.f16981v;
        }

        /* JADX INFO: renamed from: k */
        public final boolean m18668k() {
            return this.f16980u;
        }

        /* JADX INFO: renamed from: l */
        public final void m18669l(boolean z8) {
            this.f16979t = z8 ? 1 : 2;
        }

        /* JADX INFO: renamed from: m */
        public final void m18670m(InterfaceC3730f interfaceC3730f) {
            this.f16974B = interfaceC3730f;
        }

        /* JADX INFO: renamed from: n */
        public final void m18671n(InterfaceC3732g interfaceC3732g) {
            this.f16973A = interfaceC3732g;
        }

        /* JADX INFO: renamed from: o */
        public final void m18672o(View view) {
            int i8 = this.f16979t;
            if (i8 == 1) {
                view.setActivated(true);
            } else if (i8 == 2) {
                view.setActivated(false);
            }
        }
    }

    public AbstractC3747n0() {
        C3745m0 c3745m0 = new C3745m0();
        this.f16969o = c3745m0;
        this.f16970p = true;
        this.f16971q = 1;
        c3745m0.m18642n(true);
    }

    /* JADX INFO: renamed from: J */
    private void m18645J(b bVar, View view) {
        int i8 = this.f16971q;
        if (i8 == 1) {
            bVar.m18669l(bVar.m18667j());
        } else if (i8 == 2) {
            bVar.m18669l(bVar.m18668k());
        } else if (i8 == 3) {
            bVar.m18669l(bVar.m18667j() && bVar.m18668k());
        }
        bVar.m18672o(view);
    }

    /* JADX INFO: renamed from: K */
    private void m18646K(b bVar) {
        if (this.f16969o == null || bVar.f16976q == null) {
            return;
        }
        ((C3743l0) bVar.f16975p.f16892n).m18637d(bVar.m18667j());
    }

    /* JADX INFO: renamed from: A */
    protected void mo18385A(b bVar, boolean z8) {
        mo18403l(bVar, z8);
        m18646K(bVar);
        m18645J(bVar, bVar.f16892n);
    }

    /* JADX INFO: renamed from: B */
    protected void mo4196B(b bVar) {
        if (m18654p()) {
            bVar.f16984y.m32410c(bVar.f16983x);
            C3745m0.a aVar = bVar.f16976q;
            if (aVar != null) {
                this.f16969o.m18643o(aVar, bVar.f16983x);
            }
            if (mo18406t()) {
                ((C3743l0) bVar.f16975p.f16892n).m18636c(bVar.f16984y.m32409b().getColor());
            }
        }
    }

    /* JADX INFO: renamed from: C */
    protected void mo18386C(b bVar) {
        C3745m0.a aVar = bVar.f16976q;
        if (aVar != null) {
            this.f16969o.mo4195f(aVar);
        }
        bVar.f16977r = null;
        bVar.f16978s = null;
    }

    /* JADX INFO: renamed from: D */
    public void mo18387D(b bVar, boolean z8) {
        C3745m0.a aVar = bVar.f16976q;
        if (aVar == null || aVar.f16892n.getVisibility() == 8) {
            return;
        }
        bVar.f16976q.f16892n.setVisibility(z8 ? 0 : 4);
    }

    /* JADX INFO: renamed from: E */
    public final void m18647E(C3745m0 c3745m0) {
        this.f16969o = c3745m0;
    }

    /* JADX INFO: renamed from: F */
    public final void m18648F(AbstractC3727d0.a aVar, boolean z8) {
        b bVarM18653o = m18653o(aVar);
        bVarM18653o.f16981v = z8;
        mo18407z(bVarM18653o, z8);
    }

    /* JADX INFO: renamed from: G */
    public final void m18649G(AbstractC3727d0.a aVar, boolean z8) {
        b bVarM18653o = m18653o(aVar);
        bVarM18653o.f16980u = z8;
        mo18385A(bVarM18653o, z8);
    }

    /* JADX INFO: renamed from: H */
    public final void m18650H(boolean z8) {
        this.f16970p = z8;
    }

    /* JADX INFO: renamed from: I */
    public final void m18651I(AbstractC3727d0.a aVar, float f9) {
        b bVarM18653o = m18653o(aVar);
        bVarM18653o.f16983x = f9;
        mo4196B(bVarM18653o);
    }

    @Override // androidx.leanback.widget.AbstractC3727d0
    /* JADX INFO: renamed from: c */
    public final void mo4192c(AbstractC3727d0.a aVar, Object obj) {
        mo4198w(m18653o(aVar), obj);
    }

    @Override // androidx.leanback.widget.AbstractC3727d0
    /* JADX INFO: renamed from: e */
    public final AbstractC3727d0.a mo4194e(ViewGroup viewGroup) {
        AbstractC3727d0.a aVar;
        b bVarMo18326k = mo18326k(viewGroup);
        bVarMo18326k.f16982w = false;
        if (m18658v()) {
            C3743l0 c3743l0 = new C3743l0(viewGroup.getContext());
            C3745m0 c3745m0 = this.f16969o;
            if (c3745m0 != null) {
                bVarMo18326k.f16976q = (C3745m0.a) c3745m0.mo4194e((ViewGroup) bVarMo18326k.f16892n);
            }
            aVar = new a(c3743l0, bVarMo18326k);
        } else {
            aVar = bVarMo18326k;
        }
        mo18405r(bVarMo18326k);
        if (bVarMo18326k.f16982w) {
            return aVar;
        }
        throw new RuntimeException("super.initializeRowViewHolder() must be called");
    }

    @Override // androidx.leanback.widget.AbstractC3727d0
    /* JADX INFO: renamed from: f */
    public final void mo4195f(AbstractC3727d0.a aVar) {
        mo18386C(m18653o(aVar));
    }

    @Override // androidx.leanback.widget.AbstractC3727d0
    /* JADX INFO: renamed from: g */
    public final void mo4218g(AbstractC3727d0.a aVar) {
        mo18659x(m18653o(aVar));
    }

    @Override // androidx.leanback.widget.AbstractC3727d0
    /* JADX INFO: renamed from: h */
    public final void mo18569h(AbstractC3727d0.a aVar) {
        mo18660y(m18653o(aVar));
    }

    /* JADX INFO: renamed from: k */
    protected abstract b mo18326k(ViewGroup viewGroup);

    /* JADX INFO: renamed from: l */
    protected void mo18403l(b bVar, boolean z8) {
        InterfaceC3732g interfaceC3732g;
        if (!z8 || (interfaceC3732g = bVar.f16973A) == null) {
            return;
        }
        interfaceC3732g.mo17703a(null, null, bVar, bVar.m18666g());
    }

    /* JADX INFO: renamed from: n */
    public final C3745m0 m18652n() {
        return this.f16969o;
    }

    /* JADX INFO: renamed from: o */
    public final b m18653o(AbstractC3727d0.a aVar) {
        return aVar instanceof a ? ((a) aVar).f16972p : (b) aVar;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m18654p() {
        return this.f16970p;
    }

    /* JADX INFO: renamed from: q */
    public final float m18655q(AbstractC3727d0.a aVar) {
        return m18653o(aVar).f16983x;
    }

    /* JADX INFO: renamed from: r */
    protected void mo18405r(b bVar) {
        bVar.f16982w = true;
        if (mo18656s()) {
            return;
        }
        View view = bVar.f16892n;
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).setClipChildren(false);
        }
        a aVar = bVar.f16975p;
        if (aVar != null) {
            ((ViewGroup) aVar.f16892n).setClipChildren(false);
        }
    }

    /* JADX INFO: renamed from: s */
    protected boolean mo18656s() {
        return false;
    }

    /* JADX INFO: renamed from: t */
    public boolean mo18406t() {
        return true;
    }

    /* JADX INFO: renamed from: u */
    final boolean m18657u() {
        return mo18406t() && m18654p();
    }

    /* JADX INFO: renamed from: v */
    final boolean m18658v() {
        return this.f16969o != null || m18657u();
    }

    /* JADX INFO: renamed from: w */
    protected void mo4198w(b bVar, Object obj) {
        bVar.f16978s = obj;
        bVar.f16977r = obj instanceof AbstractC3741k0 ? (AbstractC3741k0) obj : null;
        if (bVar.f16976q == null || bVar.m18665f() == null) {
            return;
        }
        this.f16969o.mo4192c(bVar.f16976q, obj);
    }

    /* JADX INFO: renamed from: x */
    protected void mo18659x(b bVar) {
        C3745m0.a aVar = bVar.f16976q;
        if (aVar != null) {
            this.f16969o.mo4218g(aVar);
        }
    }

    /* JADX INFO: renamed from: y */
    protected void mo18660y(b bVar) {
        C3745m0.a aVar = bVar.f16976q;
        if (aVar != null) {
            this.f16969o.mo18569h(aVar);
        }
        AbstractC3727d0.m18568b(bVar.f16892n);
    }

    /* JADX INFO: renamed from: z */
    protected void mo18407z(b bVar, boolean z8) {
        m18646K(bVar);
        m18645J(bVar, bVar.f16892n);
    }

    /* JADX INFO: renamed from: m */
    public void mo18404m(b bVar, boolean z8) {
    }
}
