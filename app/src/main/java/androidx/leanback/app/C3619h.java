package androidx.leanback.app;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.AbstractActivityC3595j;
import androidx.fragment.app.AbstractC3609x;
import androidx.fragment.app.ComponentCallbacksC3594i;
import androidx.leanback.transition.AbstractC3650d;
import androidx.leanback.transition.AbstractC3651e;
import androidx.leanback.widget.AbstractC3712T;
import androidx.leanback.widget.AbstractC3727d0;
import androidx.leanback.widget.AbstractC3747n0;
import androidx.leanback.widget.AbstractC3764u;
import androidx.leanback.widget.BrowseFrameLayout;
import androidx.leanback.widget.C3683K;
import androidx.leanback.widget.C3685M;
import androidx.leanback.widget.C3740k;
import androidx.leanback.widget.InterfaceC3730f;
import androidx.leanback.widget.InterfaceC3732g;
import androidx.leanback.widget.VerticalGridView;
import java.lang.ref.WeakReference;
import p354m0.AbstractC6593d;
import p354m0.AbstractC6596g;
import p354m0.AbstractC6598i;
import p354m0.AbstractC6603n;
import p409s0.C7179a;

/* JADX INFO: renamed from: androidx.leanback.app.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3619h extends AbstractC3615d {

    /* JADX INFO: renamed from: e1 */
    BrowseFrameLayout f16124e1;

    /* JADX INFO: renamed from: f1 */
    View f16125f1;

    /* JADX INFO: renamed from: g1 */
    Drawable f16126g1;

    /* JADX INFO: renamed from: h1 */
    ComponentCallbacksC3594i f16127h1;

    /* JADX INFO: renamed from: i1 */
    C3740k f16128i1;

    /* JADX INFO: renamed from: j1 */
    C3627p f16129j1;

    /* JADX INFO: renamed from: k1 */
    AbstractC3712T f16130k1;

    /* JADX INFO: renamed from: l1 */
    int f16131l1;

    /* JADX INFO: renamed from: m1 */
    InterfaceC3732g f16132m1;

    /* JADX INFO: renamed from: n1 */
    InterfaceC3730f f16133n1;

    /* JADX INFO: renamed from: o1 */
    C3620i f16134o1;

    /* JADX INFO: renamed from: q1 */
    p f16136q1;

    /* JADX INFO: renamed from: r1 */
    Object f16137r1;

    /* JADX INFO: renamed from: P0 */
    final C7179a.c f16109P0 = new d("STATE_SET_ENTRANCE_START_STATE");

    /* JADX INFO: renamed from: Q0 */
    final C7179a.c f16110Q0 = new C7179a.c("STATE_ENTER_TRANSIITON_INIT");

    /* JADX INFO: renamed from: R0 */
    final C7179a.c f16111R0 = new e("STATE_SWITCH_TO_VIDEO_IN_ON_CREATE", false, false);

    /* JADX INFO: renamed from: S0 */
    final C7179a.c f16112S0 = new f("STATE_ENTER_TRANSITION_CANCEL", false, false);

    /* JADX INFO: renamed from: T0 */
    final C7179a.c f16113T0 = new C7179a.c("STATE_ENTER_TRANSIITON_COMPLETE", true, false);

    /* JADX INFO: renamed from: U0 */
    final C7179a.c f16114U0 = new g("STATE_ENTER_TRANSITION_PENDING");

    /* JADX INFO: renamed from: V0 */
    final C7179a.c f16115V0 = new h("STATE_ENTER_TRANSITION_PENDING");

    /* JADX INFO: renamed from: W0 */
    final C7179a.c f16116W0 = new i("STATE_ON_SAFE_START");

    /* JADX INFO: renamed from: X0 */
    final C7179a.b f16117X0 = new C7179a.b("onStart");

    /* JADX INFO: renamed from: Y0 */
    final C7179a.b f16118Y0 = new C7179a.b("EVT_NO_ENTER_TRANSITION");

    /* JADX INFO: renamed from: Z0 */
    final C7179a.b f16119Z0 = new C7179a.b("onFirstRowLoaded");

    /* JADX INFO: renamed from: a1 */
    final C7179a.b f16120a1 = new C7179a.b("onEnterTransitionDone");

    /* JADX INFO: renamed from: b1 */
    final C7179a.b f16121b1 = new C7179a.b("switchToVideo");

    /* JADX INFO: renamed from: c1 */
    final AbstractC3651e f16122c1 = new m(this);

    /* JADX INFO: renamed from: d1 */
    final AbstractC3651e f16123d1 = new n(this);

    /* JADX INFO: renamed from: p1 */
    boolean f16135p1 = false;

    /* JADX INFO: renamed from: s1 */
    final o f16138s1 = new o();

    /* JADX INFO: renamed from: t1 */
    final InterfaceC3732g f16139t1 = new j();

    /* JADX INFO: renamed from: androidx.leanback.app.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements BrowseFrameLayout.InterfaceC3657a {
        a() {
        }

        @Override // androidx.leanback.widget.BrowseFrameLayout.InterfaceC3657a
        /* JADX INFO: renamed from: a */
        public boolean mo17676a(int i8, Rect rect) {
            return false;
        }

        @Override // androidx.leanback.widget.BrowseFrameLayout.InterfaceC3657a
        /* JADX INFO: renamed from: b */
        public void mo17677b(View view, View view2) {
            if (view != C3619h.this.f16124e1.getFocusedChild()) {
                if (view.getId() == AbstractC6596g.f29143t) {
                    C3619h c3619h = C3619h.this;
                    if (c3619h.f16135p1) {
                        return;
                    }
                    c3619h.m17735K2();
                    C3619h.this.m17628g2(true);
                    return;
                }
                if (view.getId() != AbstractC6596g.f29085G0) {
                    C3619h.this.m17628g2(true);
                } else {
                    C3619h.this.m17736L2();
                    C3619h.this.m17628g2(false);
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.h$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements BrowseFrameLayout.InterfaceC3658b {
        b() {
        }

        @Override // androidx.leanback.widget.BrowseFrameLayout.InterfaceC3658b
        /* JADX INFO: renamed from: a */
        public View mo17675a(View view, int i8) {
            ComponentCallbacksC3594i componentCallbacksC3594i;
            if (C3619h.this.f16129j1.m17585b2() == null || !C3619h.this.f16129j1.m17585b2().hasFocus()) {
                return (C3619h.this.m17618W1() == null || !C3619h.this.m17618W1().hasFocus() || i8 != 130 || C3619h.this.f16129j1.m17585b2() == null) ? view : C3619h.this.f16129j1.m17585b2();
            }
            if (i8 != 33) {
                return view;
            }
            C3620i c3620i = C3619h.this.f16134o1;
            if (c3620i == null || !c3620i.m17747a() || (componentCallbacksC3594i = C3619h.this.f16127h1) == null || componentCallbacksC3594i.m17209e0() == null) {
                return (C3619h.this.m17618W1() == null || !C3619h.this.m17618W1().hasFocusable()) ? view : C3619h.this.m17618W1();
            }
            return C3619h.this.f16127h1.m17209e0();
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.h$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c implements View.OnKeyListener {
        c() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i8, KeyEvent keyEvent) {
            ComponentCallbacksC3594i componentCallbacksC3594i = C3619h.this.f16127h1;
            if (componentCallbacksC3594i == null || componentCallbacksC3594i.m17209e0() == null || !C3619h.this.f16127h1.m17209e0().hasFocus()) {
                return false;
            }
            if ((i8 != 4 && i8 != 111) || C3619h.this.m17740v2().getChildCount() <= 0) {
                return false;
            }
            C3619h.this.m17740v2().requestFocus();
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.h$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class d extends C7179a.c {
        d(String str) {
            super(str);
        }

        @Override // p409s0.C7179a.c
        /* JADX INFO: renamed from: d */
        public void mo17615d() {
            C3619h.this.f16129j1.m17882r2(false);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.h$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class e extends C7179a.c {
        e(String str, boolean z8, boolean z9) {
            super(str, z8, z9);
        }

        @Override // p409s0.C7179a.c
        /* JADX INFO: renamed from: d */
        public void mo17615d() {
            C3619h.this.m17737M2();
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.h$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class f extends C7179a.c {
        f(String str, boolean z8, boolean z9) {
            super(str, z8, z9);
        }

        @Override // p409s0.C7179a.c
        /* JADX INFO: renamed from: d */
        public void mo17615d() {
            p pVar = C3619h.this.f16136q1;
            if (pVar != null) {
                pVar.f16157n.clear();
            }
            if (C3619h.this.m17243w() != null) {
                Window window = C3619h.this.m17243w().getWindow();
                Object objM17925n = AbstractC3650d.m17925n(window);
                Object objM17927p = AbstractC3650d.m17927p(window);
                AbstractC3650d.m17933v(window, null);
                AbstractC3650d.m17936y(window, null);
                AbstractC3650d.m17935x(window, objM17925n);
                AbstractC3650d.m17937z(window, objM17927p);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.h$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class g extends C7179a.c {
        g(String str) {
            super(str);
        }

        @Override // p409s0.C7179a.c
        /* JADX INFO: renamed from: d */
        public void mo17615d() {
            AbstractC3650d.m17913b(AbstractC3650d.m17924m(C3619h.this.m17243w().getWindow()), C3619h.this.f16122c1);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.h$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class h extends C7179a.c {
        h(String str) {
            super(str);
        }

        @Override // p409s0.C7179a.c
        /* JADX INFO: renamed from: d */
        public void mo17615d() {
            C3619h c3619h = C3619h.this;
            if (c3619h.f16136q1 == null) {
                new p(c3619h);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.h$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class i extends C7179a.c {
        i(String str) {
            super(str);
        }

        @Override // p409s0.C7179a.c
        /* JADX INFO: renamed from: d */
        public void mo17615d() {
            C3619h.this.m17744z2();
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.h$j */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class j implements InterfaceC3732g {
        j() {
        }

        @Override // androidx.leanback.widget.InterfaceC3732g
        /* JADX INFO: renamed from: a */
        public void mo17703a(AbstractC3727d0.a aVar, Object obj, AbstractC3747n0.b bVar, Object obj2) {
            C3619h.this.m17743y2(C3619h.this.f16129j1.m17585b2().getSelectedPosition(), C3619h.this.f16129j1.m17585b2().getSelectedSubPosition());
            InterfaceC3732g interfaceC3732g = C3619h.this.f16132m1;
            if (interfaceC3732g != null) {
                interfaceC3732g.mo17703a(aVar, obj, bVar, obj2);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.h$k */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class k implements Runnable {
        k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3619h.this.f16129j1.m17882r2(true);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.h$l */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class l extends C3685M.b {
        l() {
        }

        @Override // androidx.leanback.widget.C3685M.b
        /* JADX INFO: renamed from: e */
        public void mo17745e(C3685M.d dVar) {
            if (C3619h.this.f16128i1 == null || !(dVar.m18370R() instanceof AbstractC3764u.d)) {
                return;
            }
            ((AbstractC3764u.d) dVar.m18370R()).m18755w().setTag(AbstractC6596g.f29106a0, C3619h.this.f16128i1);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.h$m */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class m extends AbstractC3651e {

        /* JADX INFO: renamed from: b */
        final WeakReference f16152b;

        m(C3619h c3619h) {
            this.f16152b = new WeakReference(c3619h);
        }

        @Override // androidx.leanback.transition.AbstractC3651e
        /* JADX INFO: renamed from: a */
        public void mo17746a(Object obj) {
            C3619h c3619h = (C3619h) this.f16152b.get();
            if (c3619h == null) {
                return;
            }
            c3619h.f15993M0.m33898e(c3619h.f16120a1);
        }

        @Override // androidx.leanback.transition.AbstractC3651e
        /* JADX INFO: renamed from: b */
        public void mo17617b(Object obj) {
            C3619h c3619h = (C3619h) this.f16152b.get();
            if (c3619h == null) {
                return;
            }
            c3619h.f15993M0.m33898e(c3619h.f16120a1);
        }

        @Override // androidx.leanback.transition.AbstractC3651e
        /* JADX INFO: renamed from: e */
        public void mo17678e(Object obj) {
            p pVar;
            C3619h c3619h = (C3619h) this.f16152b.get();
            if (c3619h == null || (pVar = c3619h.f16136q1) == null) {
                return;
            }
            pVar.f16157n.clear();
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.h$n */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class n extends AbstractC3651e {

        /* JADX INFO: renamed from: b */
        final WeakReference f16153b;

        n(C3619h c3619h) {
            this.f16153b = new WeakReference(c3619h);
        }

        @Override // androidx.leanback.transition.AbstractC3651e
        /* JADX INFO: renamed from: e */
        public void mo17678e(Object obj) {
            C3619h c3619h = (C3619h) this.f16153b.get();
            if (c3619h == null) {
                return;
            }
            c3619h.m17742x2();
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.h$o */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class o implements Runnable {

        /* JADX INFO: renamed from: n */
        int f16154n;

        /* JADX INFO: renamed from: o */
        boolean f16155o = true;

        o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3627p c3627p = C3619h.this.f16129j1;
            if (c3627p == null) {
                return;
            }
            c3627p.mo17595l2(this.f16154n, this.f16155o);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.h$p */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class p implements Runnable {

        /* JADX INFO: renamed from: n */
        final WeakReference f16157n;

        p(C3619h c3619h) {
            this.f16157n = new WeakReference(c3619h);
            c3619h.m17209e0().postDelayed(this, 200L);
        }

        @Override // java.lang.Runnable
        public void run() {
            C3619h c3619h = (C3619h) this.f16157n.get();
            if (c3619h != null) {
                c3619h.f15993M0.m33898e(c3619h.f16120a1);
            }
        }
    }

    /* JADX INFO: renamed from: G2 */
    private void m17725G2() {
        m17731F2(this.f16129j1.m17585b2());
    }

    /* JADX INFO: renamed from: A2 */
    protected void mo17726A2(AbstractC3764u abstractC3764u, AbstractC3764u.d dVar, int i8, int i9, int i10) {
        if (i9 > i8) {
            abstractC3764u.m18745U(dVar, 0);
            return;
        }
        if (i9 == i8 && i10 == 1) {
            abstractC3764u.m18745U(dVar, 0);
        } else if (i9 == i8 && i10 == 0) {
            abstractC3764u.m18745U(dVar, 1);
        } else {
            abstractC3764u.m18745U(dVar, 2);
        }
    }

    /* JADX INFO: renamed from: B2 */
    protected void m17727B2(AbstractC3747n0 abstractC3747n0, AbstractC3747n0.b bVar, int i8, int i9, int i10) {
        if (abstractC3747n0 instanceof AbstractC3764u) {
            mo17726A2((AbstractC3764u) abstractC3747n0, (AbstractC3764u.d) bVar, i8, i9, i10);
        }
    }

    /* JADX INFO: renamed from: C2 */
    public void m17728C2(AbstractC3712T abstractC3712T) {
        this.f16130k1 = abstractC3712T;
        AbstractC3727d0[] abstractC3727d0ArrMo17674b = abstractC3712T.m18477d().mo17674b();
        if (abstractC3727d0ArrMo17674b != null) {
            for (AbstractC3727d0 abstractC3727d0 : abstractC3727d0ArrMo17674b) {
                m17734J2(abstractC3727d0);
            }
        } else {
            Log.e("DetailsSupportFragment", "PresenterSelector.getPresenters() not implemented");
        }
        C3627p c3627p = this.f16129j1;
        if (c3627p != null) {
            c3627p.m17590g2(abstractC3712T);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: D0 */
    public View mo17149D0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        BrowseFrameLayout browseFrameLayout = (BrowseFrameLayout) layoutInflater.inflate(AbstractC6598i.f29183e, viewGroup, false);
        this.f16124e1 = browseFrameLayout;
        View viewFindViewById = browseFrameLayout.findViewById(AbstractC6596g.f29141s);
        this.f16125f1 = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setBackground(this.f16126g1);
        }
        C3627p c3627p = (C3627p) m17142B().m17401f0(AbstractC6596g.f29155z);
        this.f16129j1 = c3627p;
        if (c3627p == null) {
            this.f16129j1 = new C3627p();
            m17142B().m17417n().m17524n(AbstractC6596g.f29155z, this.f16129j1).mo17051g();
        }
        m17620Y1(layoutInflater, this.f16124e1, bundle);
        this.f16129j1.m17590g2(this.f16130k1);
        this.f16129j1.m17886v2(this.f16139t1);
        this.f16129j1.m17885u2(this.f16133n1);
        this.f16137r1 = AbstractC3650d.m17920i(this.f16124e1, new k());
        m17733I2();
        this.f16129j1.m17884t2(new l());
        return this.f16124e1;
    }

    /* JADX INFO: renamed from: D2 */
    void m17729D2(Drawable drawable) {
        View view = this.f16125f1;
        if (view != null) {
            view.setBackground(drawable);
        }
        this.f16126g1 = drawable;
    }

    /* JADX INFO: renamed from: E2 */
    public void mo17730E2(InterfaceC3730f interfaceC3730f) {
        if (this.f16133n1 != interfaceC3730f) {
            this.f16133n1 = interfaceC3730f;
            C3627p c3627p = this.f16129j1;
            if (c3627p != null) {
                c3627p.m17885u2(interfaceC3730f);
            }
        }
    }

    /* JADX INFO: renamed from: F2 */
    void m17731F2(VerticalGridView verticalGridView) {
        verticalGridView.setItemAlignmentOffset(-this.f16131l1);
        verticalGridView.setItemAlignmentOffsetPercent(-1.0f);
        verticalGridView.setWindowAlignmentOffset(0);
        verticalGridView.setWindowAlignmentOffsetPercent(-1.0f);
        verticalGridView.setWindowAlignment(0);
    }

    @Override // androidx.leanback.app.AbstractC3615d, androidx.leanback.app.C3616e, androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: G0 */
    public void mo17112G0() {
        C3740k c3740k = this.f16128i1;
        if (c3740k != null) {
            c3740k.m18595n(null);
        }
        this.f16124e1 = null;
        this.f16125f1 = null;
        this.f16129j1 = null;
        this.f16127h1 = null;
        this.f16137r1 = null;
        super.mo17112G0();
    }

    /* JADX INFO: renamed from: H2 */
    protected void m17732H2(AbstractC3764u abstractC3764u) {
        C3683K c3683k = new C3683K();
        C3683K.a aVar = new C3683K.a();
        aVar.m18342k(AbstractC6596g.f29145u);
        aVar.m18339h(-m17197W().getDimensionPixelSize(AbstractC6593d.f29043o));
        aVar.m18340i(0.0f);
        C3683K.a aVar2 = new C3683K.a();
        aVar2.m18342k(AbstractC6596g.f29145u);
        aVar2.m18338g(AbstractC6596g.f29151x);
        aVar2.m18339h(-m17197W().getDimensionPixelSize(AbstractC6593d.f29044p));
        aVar2.m18340i(0.0f);
        c3683k.m18331b(new C3683K.a[]{aVar, aVar2});
        abstractC3764u.m18570i(C3683K.class, c3683k);
    }

    /* JADX INFO: renamed from: I2 */
    void m17733I2() {
        this.f16124e1.setOnChildFocusListener(new a());
        this.f16124e1.setOnFocusSearchListener(new b());
        this.f16124e1.setOnDispatchKeyListener(new c());
    }

    /* JADX INFO: renamed from: J2 */
    protected void m17734J2(AbstractC3727d0 abstractC3727d0) {
        if (abstractC3727d0 instanceof AbstractC3764u) {
            m17732H2((AbstractC3764u) abstractC3727d0);
        }
    }

    /* JADX INFO: renamed from: K2 */
    void m17735K2() {
        if (m17740v2() != null) {
            m17740v2().m18576R1();
        }
    }

    /* JADX INFO: renamed from: L2 */
    void m17736L2() {
        if (m17740v2() != null) {
            m17740v2().m18577S1();
        }
    }

    /* JADX INFO: renamed from: M2 */
    void m17737M2() {
        this.f16134o1.m17757k();
        m17628g2(false);
        this.f16135p1 = true;
        m17736L2();
    }

    @Override // androidx.leanback.app.C3616e, androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: W0 */
    public void mo14119W0() {
        super.mo14119W0();
        m17725G2();
        this.f15993M0.m33898e(this.f16117X0);
        C3740k c3740k = this.f16128i1;
        if (c3740k != null) {
            c3740k.m18595n(this.f16129j1.m17585b2());
        }
        if (this.f16135p1) {
            m17736L2();
        } else {
            if (m17209e0().hasFocus()) {
                return;
            }
            this.f16129j1.m17585b2().requestFocus();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: X0 */
    public void mo14120X0() {
        C3620i c3620i = this.f16134o1;
        if (c3620i != null) {
            c3620i.m17754h();
        }
        super.mo14120X0();
    }

    @Override // androidx.leanback.app.C3616e
    /* JADX INFO: renamed from: Z1 */
    public View mo17621Z1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return m17741w2(layoutInflater, viewGroup, bundle);
    }

    @Override // androidx.leanback.app.AbstractC3615d
    /* JADX INFO: renamed from: h2 */
    protected Object mo17603h2() {
        return AbstractC3650d.m17930s(m17145C(), AbstractC6603n.f29278d);
    }

    @Override // androidx.leanback.app.AbstractC3615d
    /* JADX INFO: renamed from: i2 */
    void mo17604i2() {
        super.mo17604i2();
        this.f15993M0.m33894a(this.f16109P0);
        this.f15993M0.m33894a(this.f16116W0);
        this.f15993M0.m33894a(this.f16111R0);
        this.f15993M0.m33894a(this.f16110Q0);
        this.f15993M0.m33894a(this.f16114U0);
        this.f15993M0.m33894a(this.f16112S0);
        this.f15993M0.m33894a(this.f16115V0);
        this.f15993M0.m33894a(this.f16113T0);
    }

    @Override // androidx.leanback.app.AbstractC3615d
    /* JADX INFO: renamed from: j2 */
    void mo17605j2() {
        super.mo17605j2();
        this.f15993M0.m33897d(this.f15996z0, this.f16110Q0, this.f15987G0);
        this.f15993M0.m33896c(this.f16110Q0, this.f16113T0, this.f15992L0);
        this.f15993M0.m33897d(this.f16110Q0, this.f16113T0, this.f16118Y0);
        this.f15993M0.m33897d(this.f16110Q0, this.f16112S0, this.f16121b1);
        this.f15993M0.m33895b(this.f16112S0, this.f16113T0);
        this.f15993M0.m33897d(this.f16110Q0, this.f16114U0, this.f15988H0);
        this.f15993M0.m33897d(this.f16114U0, this.f16113T0, this.f16120a1);
        this.f15993M0.m33897d(this.f16114U0, this.f16115V0, this.f16119Z0);
        this.f15993M0.m33897d(this.f16115V0, this.f16113T0, this.f16120a1);
        this.f15993M0.m33895b(this.f16113T0, this.f15984D0);
        this.f15993M0.m33897d(this.f15981A0, this.f16111R0, this.f16121b1);
        this.f15993M0.m33895b(this.f16111R0, this.f15986F0);
        this.f15993M0.m33897d(this.f15986F0, this.f16111R0, this.f16121b1);
        this.f15993M0.m33897d(this.f15982B0, this.f16109P0, this.f16117X0);
        this.f15993M0.m33897d(this.f15996z0, this.f16116W0, this.f16117X0);
        this.f15993M0.m33895b(this.f15986F0, this.f16116W0);
        this.f15993M0.m33895b(this.f16113T0, this.f16116W0);
    }

    @Override // androidx.leanback.app.AbstractC3615d
    /* JADX INFO: renamed from: m2 */
    protected void mo17608m2() {
        this.f16129j1.mo17587d2();
    }

    @Override // androidx.leanback.app.AbstractC3615d
    /* JADX INFO: renamed from: n2 */
    protected void mo17609n2() {
        this.f16129j1.mo17588e2();
    }

    @Override // androidx.leanback.app.AbstractC3615d
    /* JADX INFO: renamed from: o2 */
    protected void mo17610o2() {
        this.f16129j1.mo17589f2();
    }

    @Override // androidx.leanback.app.AbstractC3615d
    /* JADX INFO: renamed from: r2 */
    protected void mo17613r2(Object obj) {
        AbstractC3650d.m17932u(this.f16137r1, obj);
    }

    /* JADX INFO: renamed from: t2 */
    public AbstractC3712T m17738t2() {
        return this.f16130k1;
    }

    /* JADX INFO: renamed from: u2 */
    public C3740k m17739u2() {
        if (this.f16128i1 == null) {
            this.f16128i1 = new C3740k();
            C3627p c3627p = this.f16129j1;
            if (c3627p != null && c3627p.m17209e0() != null) {
                this.f16128i1.m18595n(this.f16129j1.m17585b2());
            }
        }
        return this.f16128i1;
    }

    /* JADX INFO: renamed from: v2 */
    VerticalGridView m17740v2() {
        C3627p c3627p = this.f16129j1;
        if (c3627p == null) {
            return null;
        }
        return c3627p.m17585b2();
    }

    /* JADX INFO: renamed from: w2 */
    protected View m17741w2(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return super.mo17621Z1(layoutInflater, viewGroup, bundle);
    }

    /* JADX INFO: renamed from: x2 */
    void m17742x2() {
        C3620i c3620i = this.f16134o1;
        if (c3620i == null || c3620i.m17748b() || this.f16127h1 == null) {
            return;
        }
        AbstractC3609x abstractC3609xM17417n = m17142B().m17417n();
        abstractC3609xM17417n.mo17056m(this.f16127h1);
        abstractC3609xM17417n.mo17051g();
        this.f16127h1 = null;
    }

    /* JADX INFO: renamed from: y2 */
    void m17743y2(int i8, int i9) {
        AbstractC3712T abstractC3712TM17738t2 = m17738t2();
        C3627p c3627p = this.f16129j1;
        if (c3627p == null || c3627p.m17209e0() == null || !this.f16129j1.m17209e0().hasFocus() || this.f16135p1 || !(abstractC3712TM17738t2 == null || abstractC3712TM17738t2.mo5194p() == 0 || (m17740v2().getSelectedPosition() == 0 && m17740v2().getSelectedSubPosition() == 0))) {
            m17628g2(false);
        } else {
            m17628g2(true);
        }
        if (abstractC3712TM17738t2 == null || abstractC3712TM17738t2.mo5194p() <= i8) {
            return;
        }
        VerticalGridView verticalGridViewM17740v2 = m17740v2();
        int childCount = verticalGridViewM17740v2.getChildCount();
        if (childCount > 0) {
            this.f15993M0.m33898e(this.f16119Z0);
        }
        for (int i10 = 0; i10 < childCount; i10++) {
            C3685M.d dVar = (C3685M.d) verticalGridViewM17740v2.m20952n0(verticalGridViewM17740v2.getChildAt(i10));
            AbstractC3747n0 abstractC3747n0 = (AbstractC3747n0) dVar.m18369Q();
            m17727B2(abstractC3747n0, abstractC3747n0.m18653o(dVar.m18370R()), dVar.m21031k(), i8, i9);
        }
    }

    @Override // androidx.leanback.app.AbstractC3615d, androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: z0 */
    public void mo14123z0(Bundle bundle) {
        super.mo14123z0(bundle);
        this.f16131l1 = m17197W().getDimensionPixelSize(AbstractC6593d.f29041m);
        AbstractActivityC3595j abstractActivityC3595jM17243w = m17243w();
        if (abstractActivityC3595jM17243w == null) {
            this.f15993M0.m33898e(this.f16118Y0);
            return;
        }
        if (AbstractC3650d.m17924m(abstractActivityC3595jM17243w.getWindow()) == null) {
            this.f15993M0.m33898e(this.f16118Y0);
        }
        Object objM17925n = AbstractC3650d.m17925n(abstractActivityC3595jM17243w.getWindow());
        if (objM17925n != null) {
            AbstractC3650d.m17913b(objM17925n, this.f16123d1);
        }
    }

    /* JADX INFO: renamed from: z2 */
    void m17744z2() {
        C3620i c3620i = this.f16134o1;
        if (c3620i != null) {
            c3620i.m17753g();
        }
    }
}
