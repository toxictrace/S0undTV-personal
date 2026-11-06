package androidx.leanback.app;

import android.animation.AnimatorSet;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.AbstractActivityC3595j;
import androidx.fragment.app.AbstractC3602q;
import androidx.fragment.app.AbstractC3609x;
import androidx.fragment.app.ComponentCallbacksC3594i;
import androidx.leanback.transition.AbstractC3650d;
import androidx.leanback.widget.C3653A;
import androidx.leanback.widget.C3661D;
import androidx.leanback.widget.C3770x;
import androidx.leanback.widget.C3772y;
import androidx.leanback.widget.C3774z;
import androidx.leanback.widget.NonOverlappingLinearLayout;
import java.util.ArrayList;
import java.util.List;
import p354m0.AbstractC6591b;
import p354m0.AbstractC6596g;
import p354m0.AbstractC6598i;

/* JADX INFO: renamed from: androidx.leanback.app.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3621j extends ComponentCallbacksC3594i implements C3774z.i {

    /* JADX INFO: renamed from: q0 */
    private ContextThemeWrapper f16167q0;

    /* JADX INFO: renamed from: r0 */
    private C3770x f16168r0;

    /* JADX INFO: renamed from: s0 */
    C3661D f16169s0;

    /* JADX INFO: renamed from: t0 */
    private C3661D f16170t0;

    /* JADX INFO: renamed from: u0 */
    private C3774z f16171u0;

    /* JADX INFO: renamed from: v0 */
    private C3774z f16172v0;

    /* JADX INFO: renamed from: w0 */
    private C3774z f16173w0;

    /* JADX INFO: renamed from: x0 */
    private C3653A f16174x0;

    /* JADX INFO: renamed from: y0 */
    private List f16175y0 = new ArrayList();

    /* JADX INFO: renamed from: z0 */
    private List f16176z0 = new ArrayList();

    /* JADX INFO: renamed from: A0 */
    private int f16166A0 = 0;

    /* JADX INFO: renamed from: androidx.leanback.app.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements C3774z.h {
        a() {
        }

        @Override // androidx.leanback.widget.C3774z.h
        /* JADX INFO: renamed from: a */
        public long mo17792a(C3772y c3772y) {
            return C3621j.this.m17785t2(c3772y);
        }

        @Override // androidx.leanback.widget.C3774z.h
        /* JADX INFO: renamed from: b */
        public void mo17793b() {
            C3621j.this.m17764C2(true);
        }

        @Override // androidx.leanback.widget.C3774z.h
        /* JADX INFO: renamed from: c */
        public void mo17794c(C3772y c3772y) {
            C3621j.this.m17783r2(c3772y);
        }

        @Override // androidx.leanback.widget.C3774z.h
        /* JADX INFO: renamed from: d */
        public void mo17795d() {
            C3621j.this.m17764C2(false);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.j$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements C3774z.g {
        b() {
        }

        @Override // androidx.leanback.widget.C3774z.g
        /* JADX INFO: renamed from: a */
        public void mo17796a(C3772y c3772y) {
            C3621j.this.mo94q2(c3772y);
            if (C3621j.this.m17774e2()) {
                C3621j.this.m17768X1(true);
            } else if (c3772y.m18865w() || c3772y.m18862t()) {
                C3621j.this.m17770Z1(c3772y, true);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.j$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c implements C3774z.g {
        c() {
        }

        @Override // androidx.leanback.widget.C3774z.g
        /* JADX INFO: renamed from: a */
        public void mo17796a(C3772y c3772y) {
            C3621j.this.mo94q2(c3772y);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.j$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class d implements C3774z.g {
        d() {
        }

        @Override // androidx.leanback.widget.C3774z.g
        /* JADX INFO: renamed from: a */
        public void mo17796a(C3772y c3772y) {
            if (!C3621j.this.f16169s0.m18011p() && C3621j.this.m17763A2(c3772y)) {
                C3621j.this.m17769Y1();
            }
        }
    }

    public C3621j() {
        m17786u2();
    }

    /* JADX INFO: renamed from: B2 */
    private void m17758B2() {
        Context contextM17145C = m17145C();
        int iM17787v2 = m17787v2();
        if (iM17787v2 != -1 || m17761h2(contextM17145C)) {
            if (iM17787v2 != -1) {
                this.f16167q0 = new ContextThemeWrapper(contextM17145C, iM17787v2);
                return;
            }
            return;
        }
        int i8 = AbstractC6591b.f28980n;
        TypedValue typedValue = new TypedValue();
        boolean zResolveAttribute = contextM17145C.getTheme().resolveAttribute(i8, typedValue, true);
        if (zResolveAttribute) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(contextM17145C, typedValue.resourceId);
            if (m17761h2(contextThemeWrapper)) {
                this.f16167q0 = contextThemeWrapper;
            } else {
                this.f16167q0 = null;
                zResolveAttribute = false;
            }
        }
        if (zResolveAttribute) {
            return;
        }
        Log.e("GuidedStepF", "GuidedStepSupportFragment does not have an appropriate theme set.");
    }

    /* JADX INFO: renamed from: W1 */
    public static int m17759W1(AbstractActivityC3595j abstractActivityC3595j, C3621j c3621j, int i8) {
        abstractActivityC3595j.getWindow().getDecorView();
        AbstractC3602q abstractC3602qM17264M = abstractActivityC3595j.m17264M();
        if (abstractC3602qM17264M.m17403g0("leanBackGuidedStepSupportFragment") != null) {
            Log.w("GuidedStepF", "Fragment is already exists, likely calling addAsRoot() when savedInstanceState is not null in Activity.onCreate().");
            return -1;
        }
        AbstractC3609x abstractC3609xM17417n = abstractC3602qM17264M.m17417n();
        c3621j.m17767F2(2);
        return abstractC3609xM17417n.m17525o(i8, c3621j, "leanBackGuidedStepSupportFragment").mo17051g();
    }

    /* JADX INFO: renamed from: c2 */
    private LayoutInflater m17760c2(LayoutInflater layoutInflater) {
        ContextThemeWrapper contextThemeWrapper = this.f16167q0;
        return contextThemeWrapper == null ? layoutInflater : layoutInflater.cloneInContext(contextThemeWrapper);
    }

    /* JADX INFO: renamed from: h2 */
    private static boolean m17761h2(Context context) {
        int i8 = AbstractC6591b.f28981o;
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(i8, typedValue, true) && typedValue.type == 18 && typedValue.data != 0;
    }

    /* JADX INFO: renamed from: i2 */
    static boolean m17762i2(C3772y c3772y) {
        return c3772y.m18868z() && c3772y.m18527b() != -1;
    }

    /* JADX INFO: renamed from: A2 */
    public boolean m17763A2(C3772y c3772y) {
        return true;
    }

    /* JADX INFO: renamed from: C2 */
    void m17764C2(boolean z8) {
        ArrayList arrayList = new ArrayList();
        if (z8) {
            this.f16168r0.m18828c(arrayList);
            this.f16169s0.m17987F(arrayList);
            this.f16170t0.m17987F(arrayList);
        } else {
            this.f16168r0.m18829d(arrayList);
            this.f16169s0.m17988G(arrayList);
            this.f16170t0.m17988G(arrayList);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.start();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: D0 */
    public View mo17149D0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        m17758B2();
        LayoutInflater layoutInflaterM17760c2 = m17760c2(layoutInflater);
        GuidedStepRootLayout guidedStepRootLayout = (GuidedStepRootLayout) layoutInflaterM17760c2.inflate(AbstractC6598i.f29193o, viewGroup, false);
        guidedStepRootLayout.m17534b(m17776g2());
        guidedStepRootLayout.m17533a(m17775f2());
        ViewGroup viewGroup2 = (ViewGroup) guidedStepRootLayout.findViewById(AbstractC6596g.f29137q);
        ViewGroup viewGroup3 = (ViewGroup) guidedStepRootLayout.findViewById(AbstractC6596g.f29105a);
        ((NonOverlappingLinearLayout) viewGroup3).setFocusableViewAvailableFixEnabled(true);
        viewGroup2.addView(this.f16168r0.m18826a(layoutInflaterM17760c2, viewGroup2, mo93o2(bundle)));
        viewGroup3.addView(this.f16169s0.m18020y(layoutInflaterM17760c2, viewGroup3));
        View viewM18020y = this.f16170t0.m18020y(layoutInflaterM17760c2, viewGroup3);
        viewGroup3.addView(viewM18020y);
        a aVar = new a();
        this.f16171u0 = new C3774z(this.f16175y0, new b(), this, this.f16169s0, false);
        this.f16173w0 = new C3774z(this.f16176z0, new c(), this, this.f16170t0, false);
        this.f16172v0 = new C3774z(null, new d(), this, this.f16169s0, true);
        C3653A c3653a = new C3653A();
        this.f16174x0 = c3653a;
        c3653a.m17942a(this.f16171u0, this.f16173w0);
        this.f16174x0.m17942a(this.f16172v0, null);
        this.f16174x0.m17949h(aVar);
        this.f16169s0.m17996O(aVar);
        this.f16169s0.m18003c().setAdapter(this.f16171u0);
        if (this.f16169s0.m18006k() != null) {
            this.f16169s0.m18006k().setAdapter(this.f16172v0);
        }
        this.f16170t0.m18003c().setAdapter(this.f16173w0);
        if (this.f16176z0.size() == 0) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewM18020y.getLayoutParams();
            layoutParams.weight = 0.0f;
            viewM18020y.setLayoutParams(layoutParams);
        } else {
            Context contextM17145C = this.f16167q0;
            if (contextM17145C == null) {
                contextM17145C = m17145C();
            }
            TypedValue typedValue = new TypedValue();
            if (contextM17145C.getTheme().resolveAttribute(AbstractC6591b.f28971e, typedValue, true)) {
                View viewFindViewById = guidedStepRootLayout.findViewById(AbstractC6596g.f29107b);
                float f9 = typedValue.getFloat();
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) viewFindViewById.getLayoutParams();
                layoutParams2.weight = f9;
                viewFindViewById.setLayoutParams(layoutParams2);
            }
        }
        View viewM17779l2 = m17779l2(layoutInflaterM17760c2, guidedStepRootLayout, bundle);
        if (viewM17779l2 != null) {
            ((FrameLayout) guidedStepRootLayout.findViewById(AbstractC6596g.f29100V)).addView(viewM17779l2, 0);
        }
        return guidedStepRootLayout;
    }

    /* JADX INFO: renamed from: D2 */
    public void m17765D2(List list) {
        this.f16175y0 = list;
        C3774z c3774z = this.f16171u0;
        if (c3774z != null) {
            c3774z.m18892U(list);
        }
    }

    /* JADX INFO: renamed from: E2 */
    public void m17766E2(List list) {
        this.f16176z0 = list;
        C3774z c3774z = this.f16173w0;
        if (c3774z != null) {
            c3774z.m18892U(list);
        }
    }

    /* JADX INFO: renamed from: F2 */
    public void m17767F2(int i8) {
        boolean z8;
        int iM17773d2 = m17773d2();
        Bundle bundleM17140A = m17140A();
        if (bundleM17140A == null) {
            bundleM17140A = new Bundle();
            z8 = true;
        } else {
            z8 = false;
        }
        bundleM17140A.putInt("uiStyle", i8);
        if (z8) {
            m17163J1(bundleM17140A);
        }
        if (i8 != iM17773d2) {
            m17786u2();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: G0 */
    public void mo17112G0() {
        this.f16168r0.m18827b();
        this.f16169s0.m17983B();
        this.f16170t0.m17983B();
        this.f16171u0 = null;
        this.f16172v0 = null;
        this.f16173w0 = null;
        this.f16174x0 = null;
        super.mo17112G0();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: U0 */
    public void mo14117U0() {
        super.mo14117U0();
        m17209e0().findViewById(AbstractC6596g.f29105a).requestFocus();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: V0 */
    public void mo14118V0(Bundle bundle) {
        super.mo14118V0(bundle);
        m17790y2(this.f16175y0, bundle);
        m17791z2(this.f16176z0, bundle);
    }

    /* JADX INFO: renamed from: X1 */
    public void m17768X1(boolean z8) {
        C3661D c3661d = this.f16169s0;
        if (c3661d == null || c3661d.m18003c() == null) {
            return;
        }
        this.f16169s0.m18001a(z8);
    }

    /* JADX INFO: renamed from: Y1 */
    public void m17769Y1() {
        m17768X1(true);
    }

    /* JADX INFO: renamed from: Z1 */
    public void m17770Z1(C3772y c3772y, boolean z8) {
        this.f16169s0.m18002b(c3772y, z8);
    }

    /* JADX INFO: renamed from: a2 */
    final String m17771a2(C3772y c3772y) {
        return "action_" + c3772y.m18527b();
    }

    /* JADX INFO: renamed from: b2 */
    final String m17772b2(C3772y c3772y) {
        return "buttonaction_" + c3772y.m18527b();
    }

    /* JADX INFO: renamed from: d2 */
    public int m17773d2() {
        Bundle bundleM17140A = m17140A();
        if (bundleM17140A == null) {
            return 1;
        }
        return bundleM17140A.getInt("uiStyle", 1);
    }

    /* JADX INFO: renamed from: e2 */
    public boolean m17774e2() {
        return this.f16169s0.m18010o();
    }

    /* JADX INFO: renamed from: f2 */
    public boolean m17775f2() {
        return false;
    }

    /* JADX INFO: renamed from: g2 */
    public boolean m17776g2() {
        return false;
    }

    /* JADX INFO: renamed from: k2 */
    public C3661D m17778k2() {
        return new C3661D();
    }

    /* JADX INFO: renamed from: l2 */
    public View m17779l2(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(AbstractC6598i.f29192n, viewGroup, false);
    }

    /* JADX INFO: renamed from: n2 */
    public C3661D m17781n2() {
        C3661D c3661d = new C3661D();
        c3661d.m17995N();
        return c3661d;
    }

    /* JADX INFO: renamed from: o2 */
    public C3770x.a mo93o2(Bundle bundle) {
        return new C3770x.a("", "", "", null);
    }

    /* JADX INFO: renamed from: p2 */
    public C3770x m17782p2() {
        return new C3770x();
    }

    /* JADX INFO: renamed from: r2 */
    public void m17783r2(C3772y c3772y) {
        m17784s2(c3772y);
    }

    /* JADX INFO: renamed from: t2 */
    public long m17785t2(C3772y c3772y) {
        m17784s2(c3772y);
        return -2L;
    }

    /* JADX INFO: renamed from: u2 */
    protected void m17786u2() {
        int iM17773d2 = m17773d2();
        if (iM17773d2 == 0) {
            Object objM17917f = AbstractC3650d.m17917f(8388613);
            AbstractC3650d.m17922k(objM17917f, AbstractC6596g.f29099U, true);
            AbstractC3650d.m17922k(objM17917f, AbstractC6596g.f29098T, true);
            m17166K1(objM17917f);
            Object objM17919h = AbstractC3650d.m17919h(3);
            AbstractC3650d.m17928q(objM17919h, AbstractC6596g.f29098T);
            Object objM17915d = AbstractC3650d.m17915d(false);
            Object objM17921j = AbstractC3650d.m17921j(false);
            AbstractC3650d.m17912a(objM17921j, objM17919h);
            AbstractC3650d.m17912a(objM17921j, objM17915d);
            m17183Q1(objM17921j);
        } else if (iM17773d2 == 1) {
            if (this.f16166A0 == 0) {
                Object objM17919h2 = AbstractC3650d.m17919h(3);
                AbstractC3650d.m17928q(objM17919h2, AbstractC6596g.f29099U);
                Object objM17917f2 = AbstractC3650d.m17917f(8388615);
                AbstractC3650d.m17928q(objM17917f2, AbstractC6596g.f29137q);
                AbstractC3650d.m17928q(objM17917f2, AbstractC6596g.f29107b);
                Object objM17921j2 = AbstractC3650d.m17921j(false);
                AbstractC3650d.m17912a(objM17921j2, objM17919h2);
                AbstractC3650d.m17912a(objM17921j2, objM17917f2);
                m17166K1(objM17921j2);
            } else {
                Object objM17917f3 = AbstractC3650d.m17917f(80);
                AbstractC3650d.m17928q(objM17917f3, AbstractC6596g.f29100V);
                Object objM17921j3 = AbstractC3650d.m17921j(false);
                AbstractC3650d.m17912a(objM17921j3, objM17917f3);
                m17166K1(objM17921j3);
            }
            m17183Q1(null);
        } else if (iM17773d2 == 2) {
            m17166K1(null);
            m17183Q1(null);
        }
        Object objM17917f4 = AbstractC3650d.m17917f(8388611);
        AbstractC3650d.m17922k(objM17917f4, AbstractC6596g.f29099U, true);
        AbstractC3650d.m17922k(objM17917f4, AbstractC6596g.f29098T, true);
        m17169L1(objM17917f4);
    }

    /* JADX INFO: renamed from: v2 */
    public int m17787v2() {
        return -1;
    }

    /* JADX INFO: renamed from: w2 */
    final void m17788w2(List list, Bundle bundle) {
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            C3772y c3772y = (C3772y) list.get(i8);
            if (m17762i2(c3772y)) {
                c3772y.m18844I(bundle, m17771a2(c3772y));
            }
        }
    }

    /* JADX INFO: renamed from: x2 */
    final void m17789x2(List list, Bundle bundle) {
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            C3772y c3772y = (C3772y) list.get(i8);
            if (m17762i2(c3772y)) {
                c3772y.m18844I(bundle, m17772b2(c3772y));
            }
        }
    }

    /* JADX INFO: renamed from: y2 */
    final void m17790y2(List list, Bundle bundle) {
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            C3772y c3772y = (C3772y) list.get(i8);
            if (m17762i2(c3772y)) {
                c3772y.m18845J(bundle, m17771a2(c3772y));
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: z0 */
    public void mo14123z0(Bundle bundle) {
        super.mo14123z0(bundle);
        this.f16168r0 = m17782p2();
        this.f16169s0 = m17778k2();
        this.f16170t0 = m17781n2();
        m17786u2();
        ArrayList arrayList = new ArrayList();
        mo92j2(arrayList, bundle);
        if (bundle != null) {
            m17788w2(arrayList, bundle);
        }
        m17765D2(arrayList);
        ArrayList arrayList2 = new ArrayList();
        m17780m2(arrayList2, bundle);
        if (bundle != null) {
            m17789x2(arrayList2, bundle);
        }
        m17766E2(arrayList2);
    }

    /* JADX INFO: renamed from: z2 */
    final void m17791z2(List list, Bundle bundle) {
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            C3772y c3772y = (C3772y) list.get(i8);
            if (m17762i2(c3772y)) {
                c3772y.m18845J(bundle, m17772b2(c3772y));
            }
        }
    }

    @Override // androidx.leanback.widget.C3774z.i
    /* JADX INFO: renamed from: j */
    public void mo17777j(C3772y c3772y) {
    }

    /* JADX INFO: renamed from: q2 */
    public void mo94q2(C3772y c3772y) {
    }

    /* JADX INFO: renamed from: s2 */
    public void m17784s2(C3772y c3772y) {
    }

    /* JADX INFO: renamed from: j2 */
    public void mo92j2(List list, Bundle bundle) {
    }

    /* JADX INFO: renamed from: m2 */
    public void m17780m2(List list, Bundle bundle) {
    }
}
