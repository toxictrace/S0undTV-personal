package androidx.leanback.widget;

import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import p354m0.AbstractC6593d;
import p354m0.AbstractC6596g;
import p354m0.AbstractC6598i;

/* JADX INFO: renamed from: androidx.leanback.widget.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3764u extends AbstractC3747n0 {

    /* JADX INFO: renamed from: B */
    static final Handler f17067B = new Handler();

    /* JADX INFO: renamed from: A */
    private int f17068A;

    /* JADX INFO: renamed from: r */
    protected int f17069r;

    /* JADX INFO: renamed from: s */
    final AbstractC3727d0 f17070s;

    /* JADX INFO: renamed from: t */
    final C3736i f17071t;

    /* JADX INFO: renamed from: u */
    private int f17072u;

    /* JADX INFO: renamed from: v */
    private int f17073v;

    /* JADX INFO: renamed from: w */
    private boolean f17074w;

    /* JADX INFO: renamed from: x */
    private boolean f17075x;

    /* JADX INFO: renamed from: y */
    private c f17076y;

    /* JADX INFO: renamed from: z */
    private boolean f17077z;

    /* JADX INFO: renamed from: androidx.leanback.widget.u$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements AbstractC3728e.f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ d f17078a;

        a(d dVar) {
            this.f17078a = dVar;
        }

        @Override // androidx.leanback.widget.AbstractC3728e.f
        /* JADX INFO: renamed from: a */
        public boolean mo18409a(KeyEvent keyEvent) {
            if (this.f17078a.m18664e() != null) {
                return this.f17078a.m18664e().onKey(this.f17078a.f16892n, keyEvent.getKeyCode(), keyEvent);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.u$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends C3685M {

        /* JADX INFO: renamed from: k */
        d f17080k;

        /* JADX INFO: renamed from: androidx.leanback.widget.u$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements View.OnClickListener {

            /* JADX INFO: renamed from: n */
            final /* synthetic */ C3685M.d f17082n;

            a(C3685M.d dVar) {
                this.f17082n = dVar;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (b.this.f17080k.m18662c() != null) {
                    InterfaceC3730f interfaceC3730fM18662c = b.this.f17080k.m18662c();
                    AbstractC3727d0.a aVarM18370R = this.f17082n.m18370R();
                    Object objM18368P = this.f17082n.m18368P();
                    d dVar = b.this.f17080k;
                    interfaceC3730fM18662c.mo17868a(aVarM18370R, objM18368P, dVar, dVar.m18665f());
                }
                AbstractC3764u.this.getClass();
            }
        }

        b(d dVar) {
            this.f17080k = dVar;
        }

        @Override // androidx.leanback.widget.C3685M
        /* JADX INFO: renamed from: Q */
        public void mo18350Q(C3685M.d dVar) {
            dVar.f18936n.removeOnLayoutChangeListener(this.f17080k.f17095N);
            dVar.f18936n.addOnLayoutChangeListener(this.f17080k.f17095N);
        }

        @Override // androidx.leanback.widget.C3685M
        /* JADX INFO: renamed from: R */
        public void mo18351R(C3685M.d dVar) {
            if (this.f17080k.m18662c() == null) {
                AbstractC3764u.this.getClass();
            } else {
                dVar.m18369Q().m18571j(dVar.m18370R(), new a(dVar));
            }
        }

        @Override // androidx.leanback.widget.C3685M
        /* JADX INFO: renamed from: T */
        public void mo18353T(C3685M.d dVar) {
            dVar.f18936n.removeOnLayoutChangeListener(this.f17080k.f17095N);
            this.f17080k.m18749q(false);
        }

        @Override // androidx.leanback.widget.C3685M
        /* JADX INFO: renamed from: U */
        public void mo18354U(C3685M.d dVar) {
            if (this.f17080k.m18662c() == null) {
                AbstractC3764u.this.getClass();
            } else {
                dVar.m18369Q().m18571j(dVar.m18370R(), null);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.u$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class c {
        /* JADX INFO: renamed from: a */
        public abstract void mo18746a(d dVar);
    }

    public AbstractC3764u(AbstractC3727d0 abstractC3727d0) {
        this(abstractC3727d0, new C3736i());
    }

    @Override // androidx.leanback.widget.AbstractC3747n0
    /* JADX INFO: renamed from: B */
    protected void mo4196B(AbstractC3747n0.b bVar) {
        super.mo4196B(bVar);
        if (m18654p()) {
            d dVar = (d) bVar;
            ((ColorDrawable) dVar.f17086E.getForeground().mutate()).setColor(dVar.f16984y.m32409b().getColor());
        }
    }

    @Override // androidx.leanback.widget.AbstractC3747n0
    /* JADX INFO: renamed from: C */
    protected void mo18386C(AbstractC3747n0.b bVar) {
        d dVar = (d) bVar;
        dVar.m18758z();
        this.f17070s.mo4195f(dVar.f17089H);
        this.f17071t.mo4195f(dVar.f17090I);
        super.mo18386C(bVar);
    }

    @Override // androidx.leanback.widget.AbstractC3747n0
    /* JADX INFO: renamed from: D */
    public void mo18387D(AbstractC3747n0.b bVar, boolean z8) {
        super.mo18387D(bVar, z8);
        if (this.f17077z) {
            bVar.f16892n.setVisibility(z8 ? 0 : 4);
        }
    }

    /* JADX INFO: renamed from: L */
    public final int m18737L() {
        return this.f17073v;
    }

    /* JADX INFO: renamed from: M */
    public final int m18738M() {
        return this.f17072u;
    }

    /* JADX INFO: renamed from: N */
    protected int m18739N() {
        return AbstractC6598i.f29185g;
    }

    /* JADX INFO: renamed from: O */
    public final void m18740O(d dVar) {
        mo4197Q(dVar, dVar.m18756x(), true);
        m18741P(dVar, dVar.m18756x(), true);
        c cVar = this.f17076y;
        if (cVar != null) {
            cVar.mo18746a(dVar);
        }
    }

    /* JADX INFO: renamed from: P */
    protected void m18741P(d dVar, int i8, boolean z8) {
        View view = dVar.m18754v().f16892n;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (this.f17068A != 1) {
            marginLayoutParams.setMarginStart(view.getResources().getDimensionPixelSize(AbstractC6593d.f29048t));
        } else {
            marginLayoutParams.setMarginStart(view.getResources().getDimensionPixelSize(AbstractC6593d.f29047s) - marginLayoutParams.width);
        }
        int iM18756x = dVar.m18756x();
        if (iM18756x == 0) {
            marginLayoutParams.topMargin = view.getResources().getDimensionPixelSize(AbstractC6593d.f29045q) + view.getResources().getDimensionPixelSize(AbstractC6593d.f29042n) + view.getResources().getDimensionPixelSize(AbstractC6593d.f29046r);
        } else if (iM18756x != 2) {
            marginLayoutParams.topMargin = view.getResources().getDimensionPixelSize(AbstractC6593d.f29045q) - (marginLayoutParams.height / 2);
        } else {
            marginLayoutParams.topMargin = 0;
        }
        view.setLayoutParams(marginLayoutParams);
    }

    /* JADX INFO: renamed from: Q */
    protected void mo4197Q(d dVar, int i8, boolean z8) {
        int dimensionPixelSize;
        boolean z9 = i8 == 2;
        boolean z10 = dVar.m18756x() == 2;
        if (z9 != z10 || z8) {
            Resources resources = dVar.f16892n.getResources();
            int dimensionPixelSize2 = this.f17071t.m18600k(dVar.m18754v(), (C3738j) dVar.m18665f()) ? dVar.m18754v().f16892n.getLayoutParams().width : 0;
            if (this.f17068A != 1) {
                if (z10) {
                    dimensionPixelSize = resources.getDimensionPixelSize(AbstractC6593d.f29048t);
                } else {
                    dimensionPixelSize2 += resources.getDimensionPixelSize(AbstractC6593d.f29048t);
                    dimensionPixelSize = 0;
                }
            } else if (z10) {
                dimensionPixelSize = resources.getDimensionPixelSize(AbstractC6593d.f29047s) - dimensionPixelSize2;
            } else {
                dimensionPixelSize2 = resources.getDimensionPixelSize(AbstractC6593d.f29047s);
                dimensionPixelSize = 0;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) dVar.m18755w().getLayoutParams();
            marginLayoutParams.topMargin = z10 ? 0 : resources.getDimensionPixelSize(AbstractC6593d.f29045q);
            marginLayoutParams.rightMargin = dimensionPixelSize;
            marginLayoutParams.leftMargin = dimensionPixelSize;
            dVar.m18755w().setLayoutParams(marginLayoutParams);
            ViewGroup viewGroupM18753u = dVar.m18753u();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) viewGroupM18753u.getLayoutParams();
            marginLayoutParams2.setMarginStart(dimensionPixelSize2);
            viewGroupM18753u.setLayoutParams(marginLayoutParams2);
            ViewGroup viewGroupM18752t = dVar.m18752t();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) viewGroupM18752t.getLayoutParams();
            marginLayoutParams3.setMarginStart(dimensionPixelSize2);
            marginLayoutParams3.height = z10 ? 0 : resources.getDimensionPixelSize(AbstractC6593d.f29042n);
            viewGroupM18752t.setLayoutParams(marginLayoutParams3);
        }
    }

    /* JADX INFO: renamed from: R */
    protected void m18742R(d dVar, int i8) {
        mo4197Q(dVar, i8, false);
        m18741P(dVar, i8, false);
    }

    /* JADX INFO: renamed from: S */
    public final void m18743S(c cVar) {
        this.f17076y = cVar;
    }

    /* JADX INFO: renamed from: T */
    public final void m18744T(boolean z8) {
        this.f17077z = z8;
    }

    /* JADX INFO: renamed from: U */
    public final void m18745U(d dVar, int i8) {
        if (dVar.m18756x() != i8) {
            int iM18756x = dVar.m18756x();
            dVar.f17093L = i8;
            m18742R(dVar, iM18756x);
        }
    }

    @Override // androidx.leanback.widget.AbstractC3747n0
    /* JADX INFO: renamed from: k */
    protected AbstractC3747n0.b mo18326k(ViewGroup viewGroup) {
        d dVar = new d(LayoutInflater.from(viewGroup.getContext()).inflate(m18739N(), viewGroup, false), this.f17070s, this.f17071t);
        this.f17071t.m18602m(dVar.f17090I, dVar, this);
        m18745U(dVar, this.f17069r);
        dVar.f17092K = new b(dVar);
        FrameLayout frameLayout = dVar.f17086E;
        if (this.f17074w) {
            frameLayout.setBackgroundColor(this.f17072u);
        }
        if (this.f17075x) {
            frameLayout.findViewById(AbstractC6596g.f29149w).setBackgroundColor(this.f17073v);
        }
        AbstractC3737i0.m18605a(frameLayout, true);
        if (!m18654p()) {
            dVar.f17086E.setForeground(null);
        }
        dVar.f17088G.setOnUnhandledKeyListener(new a(dVar));
        return dVar;
    }

    @Override // androidx.leanback.widget.AbstractC3747n0
    /* JADX INFO: renamed from: s */
    protected boolean mo18656s() {
        return true;
    }

    @Override // androidx.leanback.widget.AbstractC3747n0
    /* JADX INFO: renamed from: t */
    public final boolean mo18406t() {
        return false;
    }

    @Override // androidx.leanback.widget.AbstractC3747n0
    /* JADX INFO: renamed from: w */
    protected void mo4198w(AbstractC3747n0.b bVar, Object obj) {
        super.mo4198w(bVar, obj);
        C3738j c3738j = (C3738j) obj;
        d dVar = (d) bVar;
        this.f17071t.mo4192c(dVar.f17090I, c3738j);
        this.f17070s.mo4192c(dVar.f17089H, c3738j.m18612j());
        dVar.m18757y();
    }

    @Override // androidx.leanback.widget.AbstractC3747n0
    /* JADX INFO: renamed from: x */
    protected void mo18659x(AbstractC3747n0.b bVar) {
        super.mo18659x(bVar);
        d dVar = (d) bVar;
        this.f17070s.mo4218g(dVar.f17089H);
        this.f17071t.mo4218g(dVar.f17090I);
    }

    @Override // androidx.leanback.widget.AbstractC3747n0
    /* JADX INFO: renamed from: y */
    protected void mo18660y(AbstractC3747n0.b bVar) {
        super.mo18660y(bVar);
        d dVar = (d) bVar;
        this.f17070s.mo18569h(dVar.f17089H);
        this.f17071t.mo18569h(dVar.f17090I);
    }

    public AbstractC3764u(AbstractC3727d0 abstractC3727d0, C3736i c3736i) {
        this.f17069r = 0;
        this.f17072u = 0;
        this.f17073v = 0;
        m18647E(null);
        m18650H(false);
        this.f17070s = abstractC3727d0;
        this.f17071t = c3736i;
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.u$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public class d extends AbstractC3747n0.b {

        /* JADX INFO: renamed from: C */
        protected final C3738j.a f17084C;

        /* JADX INFO: renamed from: D */
        final ViewGroup f17085D;

        /* JADX INFO: renamed from: E */
        final FrameLayout f17086E;

        /* JADX INFO: renamed from: F */
        final ViewGroup f17087F;

        /* JADX INFO: renamed from: G */
        final HorizontalGridView f17088G;

        /* JADX INFO: renamed from: H */
        final AbstractC3727d0.a f17089H;

        /* JADX INFO: renamed from: I */
        final C3736i.a f17090I;

        /* JADX INFO: renamed from: J */
        int f17091J;

        /* JADX INFO: renamed from: K */
        C3685M f17092K;

        /* JADX INFO: renamed from: L */
        int f17093L;

        /* JADX INFO: renamed from: M */
        final Runnable f17094M;

        /* JADX INFO: renamed from: N */
        final View.OnLayoutChangeListener f17095N;

        /* JADX INFO: renamed from: O */
        final InterfaceC3715V f17096O;

        /* JADX INFO: renamed from: P */
        final RecyclerView.AbstractC4096u f17097P;

        /* JADX INFO: renamed from: androidx.leanback.widget.u$d$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AbstractC3741k0 abstractC3741k0M18665f = d.this.m18665f();
                if (abstractC3741k0M18665f == null) {
                    return;
                }
                d dVar = d.this;
                AbstractC3764u.this.f17071t.mo4192c(dVar.f17090I, abstractC3741k0M18665f);
            }
        }

        /* JADX INFO: renamed from: androidx.leanback.widget.u$d$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class b implements View.OnLayoutChangeListener {
            b() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
                d.this.m18749q(false);
            }
        }

        /* JADX INFO: renamed from: androidx.leanback.widget.u$d$c */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class c implements InterfaceC3715V {
            c() {
            }

            @Override // androidx.leanback.widget.InterfaceC3715V
            /* JADX INFO: renamed from: a */
            public void mo18408a(ViewGroup viewGroup, View view, int i8, long j8) {
                d.this.m18751s(view);
            }
        }

        /* JADX INFO: renamed from: androidx.leanback.widget.u$d$e */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public class e extends C3738j.a {
            public e() {
            }

            @Override // androidx.leanback.widget.C3738j.a
            /* JADX INFO: renamed from: a */
            public void mo18618a(C3738j c3738j) {
                d.this.m18748p(c3738j.m18610h());
            }

            @Override // androidx.leanback.widget.C3738j.a
            /* JADX INFO: renamed from: b */
            public void mo18619b(C3738j c3738j) {
                Handler handler = AbstractC3764u.f17067B;
                handler.removeCallbacks(d.this.f17094M);
                handler.post(d.this.f17094M);
            }
        }

        public d(View view, AbstractC3727d0 abstractC3727d0, C3736i c3736i) {
            super(view);
            this.f17084C = m18750r();
            this.f17093L = 0;
            this.f17094M = new a();
            this.f17095N = new b();
            c cVar = new c();
            this.f17096O = cVar;
            C8093d c8093d = new C8093d();
            this.f17097P = c8093d;
            ViewGroup viewGroup = (ViewGroup) view.findViewById(AbstractC6596g.f29153y);
            this.f17085D = viewGroup;
            FrameLayout frameLayout = (FrameLayout) view.findViewById(AbstractC6596g.f29145u);
            this.f17086E = frameLayout;
            ViewGroup viewGroup2 = (ViewGroup) view.findViewById(AbstractC6596g.f29151x);
            this.f17087F = viewGroup2;
            HorizontalGridView horizontalGridView = (HorizontalGridView) frameLayout.findViewById(AbstractC6596g.f29147v);
            this.f17088G = horizontalGridView;
            horizontalGridView.setHasOverlappingRendering(false);
            horizontalGridView.setOnScrollListener(c8093d);
            horizontalGridView.setAdapter(this.f17092K);
            horizontalGridView.setOnChildSelectedListener(cVar);
            int dimensionPixelSize = view.getResources().getDimensionPixelSize(AbstractC6593d.f29040l);
            horizontalGridView.setFadingRightEdgeLength(dimensionPixelSize);
            horizontalGridView.setFadingLeftEdgeLength(dimensionPixelSize);
            AbstractC3727d0.a aVarMo4194e = abstractC3727d0.mo4194e(viewGroup2);
            this.f17089H = aVarMo4194e;
            viewGroup2.addView(aVarMo4194e.f16892n);
            C3736i.a aVar = (C3736i.a) c3736i.mo4194e(viewGroup);
            this.f17090I = aVar;
            viewGroup.addView(aVar.f16892n);
        }

        /* JADX INFO: renamed from: A */
        void m18747A() {
            this.f17092K.m18355V(null);
            this.f17088G.setAdapter(null);
            this.f17091J = 0;
        }

        /* JADX INFO: renamed from: p */
        void m18748p(AbstractC3712T abstractC3712T) {
            this.f17092K.m18355V(abstractC3712T);
            this.f17088G.setAdapter(this.f17092K);
            this.f17091J = this.f17092K.mo5153m();
        }

        /* JADX INFO: renamed from: q */
        void m18749q(boolean z8) {
            RecyclerView.AbstractC4075F abstractC4075FM20933e0 = this.f17088G.m20933e0(this.f17091J - 1);
            if (abstractC4075FM20933e0 != null) {
                abstractC4075FM20933e0.f18936n.getRight();
                this.f17088G.getWidth();
            }
            RecyclerView.AbstractC4075F abstractC4075FM20933e1 = this.f17088G.m20933e0(0);
            if (abstractC4075FM20933e1 != null) {
                abstractC4075FM20933e1.f18936n.getLeft();
            }
        }

        /* JADX INFO: renamed from: r */
        protected C3738j.a m18750r() {
            return new e();
        }

        /* JADX INFO: renamed from: s */
        void m18751s(View view) {
            RecyclerView.AbstractC4075F abstractC4075FM20933e0;
            if (m18668k()) {
                if (view != null) {
                    abstractC4075FM20933e0 = this.f17088G.m20952n0(view);
                } else {
                    HorizontalGridView horizontalGridView = this.f17088G;
                    abstractC4075FM20933e0 = horizontalGridView.m20933e0(horizontalGridView.getSelectedPosition());
                }
                C3685M.d dVar = (C3685M.d) abstractC4075FM20933e0;
                if (dVar == null) {
                    if (m18663d() != null) {
                        m18663d().mo17703a(null, null, this, m18665f());
                    }
                } else if (m18663d() != null) {
                    m18663d().mo17703a(dVar.m18370R(), dVar.m18368P(), this, m18665f());
                }
            }
        }

        /* JADX INFO: renamed from: t */
        public final ViewGroup m18752t() {
            return this.f17088G;
        }

        /* JADX INFO: renamed from: u */
        public final ViewGroup m18753u() {
            return this.f17087F;
        }

        /* JADX INFO: renamed from: v */
        public final C3736i.a m18754v() {
            return this.f17090I;
        }

        /* JADX INFO: renamed from: w */
        public final ViewGroup m18755w() {
            return this.f17086E;
        }

        /* JADX INFO: renamed from: x */
        public final int m18756x() {
            return this.f17093L;
        }

        /* JADX INFO: renamed from: y */
        void m18757y() {
            C3738j c3738j = (C3738j) m18665f();
            m18748p(c3738j.m18610h());
            c3738j.m18609g(this.f17084C);
        }

        /* JADX INFO: renamed from: z */
        void m18758z() {
            m18747A();
            ((C3738j) m18665f()).m18615m(this.f17084C);
            AbstractC3764u.f17067B.removeCallbacks(this.f17094M);
        }

        /* JADX INFO: renamed from: androidx.leanback.widget.u$d$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class C8093d extends RecyclerView.AbstractC4096u {
            C8093d() {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4096u
            /* JADX INFO: renamed from: b */
            public void mo9354b(RecyclerView recyclerView, int i8, int i9) {
                d.this.m18749q(true);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4096u
            /* JADX INFO: renamed from: a */
            public void mo9353a(RecyclerView recyclerView, int i8) {
            }
        }
    }
}
