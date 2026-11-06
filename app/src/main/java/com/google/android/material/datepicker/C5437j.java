package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Bundle;
import android.support.v4.media.session.AbstractC3307b;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.appcompat.widget.AbstractC3402d0;
import androidx.recyclerview.widget.C4121n;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import p135P.AbstractC1883a0;
import p135P.C1882a;
import p144Q.C2031y;
import p395q4.AbstractC6953c;
import p395q4.AbstractC6955e;
import p395q4.AbstractC6956f;
import p395q4.AbstractC6957g;
import p395q4.AbstractC6958h;

/* JADX INFO: renamed from: com.google.android.material.datepicker.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5437j<S> extends AbstractC5447t {

    /* JADX INFO: renamed from: G0 */
    static final Object f23455G0 = "MONTHS_VIEW_GROUP_TAG";

    /* JADX INFO: renamed from: H0 */
    static final Object f23456H0 = "NAVIGATION_PREV_TAG";

    /* JADX INFO: renamed from: I0 */
    static final Object f23457I0 = "NAVIGATION_NEXT_TAG";

    /* JADX INFO: renamed from: J0 */
    static final Object f23458J0 = "SELECTOR_TOGGLE_TAG";

    /* JADX INFO: renamed from: A0 */
    private View f23459A0;

    /* JADX INFO: renamed from: B0 */
    private View f23460B0;

    /* JADX INFO: renamed from: C0 */
    private MaterialButton f23461C0;

    /* JADX INFO: renamed from: D0 */
    private AccessibilityManager f23462D0;

    /* JADX INFO: renamed from: E0 */
    private C4121n f23463E0;

    /* JADX INFO: renamed from: F0 */
    private boolean f23464F0;

    /* JADX INFO: renamed from: r0 */
    private int f23465r0;

    /* JADX INFO: renamed from: s0 */
    private C5428a f23466s0;

    /* JADX INFO: renamed from: t0 */
    private C5442o f23467t0;

    /* JADX INFO: renamed from: u0 */
    private m f23468u0;

    /* JADX INFO: renamed from: v0 */
    private C5430c f23469v0;

    /* JADX INFO: renamed from: w0 */
    private RecyclerView f23470w0;

    /* JADX INFO: renamed from: x0 */
    private RecyclerView f23471x0;

    /* JADX INFO: renamed from: y0 */
    private View f23472y0;

    /* JADX INFO: renamed from: z0 */
    private View f23473z0;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ C5445r f23474n;

        a(C5445r c5445r) {
            this.f23474n = c5445r;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iM20801g2 = C5437j.this.m26920q2().m20801g2();
            this.f23474n.m26992W(2);
            C5437j.this.m26921u2(this.f23474n.m26987Q(iM20801g2 + 1));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements View.OnClickListener {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ C5445r f23476n;

        b(C5445r c5445r) {
            this.f23476n = c5445r;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iM20802i2 = C5437j.this.m26920q2().m20802i2();
            this.f23476n.m26992W(1);
            C5437j.this.m26921u2(this.f23476n.m26987Q(iM20802i2 - 1));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c implements Runnable {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ int f23478n;

        c(int i8) {
            this.f23478n = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5437j.this.f23471x0.mo18574F1(this.f23478n);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class d extends C1882a {
        d() {
        }

        @Override // p135P.C1882a
        /* JADX INFO: renamed from: g */
        public void mo7233g(View view, C2031y c2031y) {
            super.mo7233g(view, c2031y);
            c2031y.m9578s0(null);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class e extends AbstractC5448u {

        /* JADX INFO: renamed from: I */
        final /* synthetic */ int f23481I;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Context context, int i8, boolean z8, int i9) {
            super(context, i8, z8);
            this.f23481I = i9;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        /* JADX INFO: renamed from: U1 */
        protected void mo20793U1(RecyclerView.C4071B c4071b, int[] iArr) {
            if (this.f23481I == 0) {
                iArr[0] = C5437j.this.f23471x0.getWidth();
                iArr[1] = C5437j.this.f23471x0.getWidth();
            } else {
                iArr[0] = C5437j.this.f23471x0.getHeight();
                iArr[1] = C5437j.this.f23471x0.getHeight();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class f implements n {
        f() {
        }

        @Override // com.google.android.material.datepicker.C5437j.n
        /* JADX INFO: renamed from: a */
        public void mo26924a(long j8) {
            if (C5437j.this.f23466s0.m26862h().mo26873b(j8)) {
                C5437j.m26899c2(C5437j.this);
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class g implements o {
        g() {
        }

        @Override // com.google.android.material.datepicker.C5437j.o
        /* JADX INFO: renamed from: a */
        public boolean mo26925a() {
            return C5437j.this.m26909r2(true);
        }

        @Override // com.google.android.material.datepicker.C5437j.o
        /* JADX INFO: renamed from: b */
        public boolean mo26926b() {
            return C5437j.this.m26909r2(false);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class h extends C1882a {
        h() {
        }

        @Override // p135P.C1882a
        /* JADX INFO: renamed from: g */
        public void mo7233g(View view, C2031y c2031y) {
            super.mo7233g(view, c2031y);
            c2031y.m9531K0(false);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class i extends RecyclerView.AbstractC4091p {

        /* JADX INFO: renamed from: a */
        private final Calendar f23486a = AbstractC5425B.m26840k();

        /* JADX INFO: renamed from: b */
        private final Calendar f23487b = AbstractC5425B.m26840k();

        i() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4091p
        /* JADX INFO: renamed from: g */
        public void mo21132g(Canvas canvas, RecyclerView recyclerView, RecyclerView.C4071B c4071b) {
            if ((recyclerView.getAdapter() instanceof C5426C) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                C5437j.m26899c2(C5437j.this);
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$j */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class j extends C1882a {
        j() {
        }

        @Override // p135P.C1882a
        /* JADX INFO: renamed from: g */
        public void mo7233g(View view, C2031y c2031y) {
            super.mo7233g(view, c2031y);
            c2031y.m9555b(new C2031y.a(16, C5437j.this.f23460B0.getVisibility() == 0 ? C5437j.this.m17206c0(AbstractC6958h.f30224B) : C5437j.this.m17206c0(AbstractC6958h.f30251y)));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$k */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class k extends RecyclerView.AbstractC4096u {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5445r f23490a;

        k(C5445r c5445r) {
            this.f23490a = c5445r;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4096u
        /* JADX INFO: renamed from: a */
        public void mo9353a(RecyclerView recyclerView, int i8) {
            int iM20946l0;
            if (i8 != 0 || C5437j.this.f23463E0 == null) {
                return;
            }
            View viewMo21585f = C5437j.this.f23463E0.mo21585f(C5437j.this.m26920q2());
            if (viewMo21585f != null && (iM20946l0 = recyclerView.m20946l0(viewMo21585f)) != -1) {
                C5437j.this.f23467t0 = this.f23490a.m26987Q(iM20946l0);
                C5437j.this.f23461C0.setText(this.f23490a.m26988R(iM20946l0));
                C5437j.this.m26894A2(iM20946l0);
            }
            C5437j.this.m26914z2();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4096u
        /* JADX INFO: renamed from: b */
        public void mo9354b(RecyclerView recyclerView, int i8, int i9) {
            int iM20801g2 = i8 < 0 ? C5437j.this.m26920q2().m20801g2() : C5437j.this.m26920q2().m20802i2();
            if (C5437j.this.f23463E0 == null) {
                C5437j.this.f23467t0 = this.f23490a.m26987Q(iM20801g2);
            }
            C5437j.this.f23461C0.setText(this.f23490a.m26988R(iM20801g2));
            C5437j.this.m26894A2(iM20801g2);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$l */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class l implements View.OnClickListener {
        l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5437j.this.m26923x2();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$m */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    enum m {
        DAY,
        YEAR
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$n */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface n {
        /* JADX INFO: renamed from: a */
        void mo26924a(long j8);
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$o */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface o {
        /* JADX INFO: renamed from: a */
        boolean mo26925a();

        /* JADX INFO: renamed from: b */
        boolean mo26926b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A2 */
    public void m26894A2(int i8) {
        View view = this.f23473z0;
        if (view != null) {
            view.setEnabled(i8 + 1 < this.f23471x0.getAdapter().mo5153m());
        }
        View view2 = this.f23472y0;
        if (view2 != null) {
            view2.setEnabled(i8 - 1 >= 0);
        }
    }

    /* JADX INFO: renamed from: c2 */
    static /* synthetic */ InterfaceC5431d m26899c2(C5437j c5437j) {
        c5437j.getClass();
        return null;
    }

    /* JADX INFO: renamed from: i2 */
    private void m26905i2(View view, C5445r c5445r) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(AbstractC6955e.f30193p);
        this.f23461C0 = materialButton;
        materialButton.setTag(f23458J0);
        AbstractC1883a0.m8991d0(this.f23461C0, new j());
        View viewFindViewById = view.findViewById(AbstractC6955e.f30195r);
        this.f23472y0 = viewFindViewById;
        viewFindViewById.setTag(f23456H0);
        AbstractC3402d0.m15399a(this.f23472y0, m17206c0(AbstractC6958h.f30246t));
        View viewFindViewById2 = view.findViewById(AbstractC6955e.f30194q);
        this.f23473z0 = viewFindViewById2;
        viewFindViewById2.setTag(f23457I0);
        AbstractC3402d0.m15399a(this.f23473z0, m17206c0(AbstractC6958h.f30243q));
        this.f23459A0 = view.findViewById(AbstractC6955e.f30202y);
        this.f23460B0 = view.findViewById(AbstractC6955e.f30197t);
        m26922v2(m.DAY);
        this.f23461C0.setText(this.f23467t0.m26955q());
        this.f23471x0.m20945l(new k(c5445r));
        this.f23461C0.setOnClickListener(new l());
        this.f23473z0.setOnClickListener(new a(c5445r));
        this.f23472y0.setOnClickListener(new b(c5445r));
        m26894A2(c5445r.m26989S(this.f23467t0));
    }

    /* JADX INFO: renamed from: j2 */
    private RecyclerView.AbstractC4091p m26906j2() {
        return new i();
    }

    /* JADX INFO: renamed from: o2 */
    static int m26907o2(Context context) {
        return context.getResources().getDimensionPixelSize(AbstractC6953c.f30112K);
    }

    /* JADX INFO: renamed from: p2 */
    private static int m26908p2(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(AbstractC6953c.f30119R) + resources.getDimensionPixelOffset(AbstractC6953c.f30120S) + resources.getDimensionPixelOffset(AbstractC6953c.f30118Q);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(AbstractC6953c.f30114M);
        int i8 = C5443p.f23546e;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(AbstractC6953c.f30112K) * i8) + ((i8 - 1) * resources.getDimensionPixelOffset(AbstractC6953c.f30117P)) + resources.getDimensionPixelOffset(AbstractC6953c.f30110I);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r2 */
    public boolean m26909r2(boolean z8) {
        C5442o c5442o;
        if (this.f23464F0) {
            return false;
        }
        if (this.f23471x0.getScrollState() != 0) {
            return true;
        }
        C5445r c5445r = (C5445r) this.f23471x0.getAdapter();
        if (c5445r != null && (c5442o = this.f23467t0) != null) {
            int iM26989S = c5445r.m26989S(c5442o) + (z8 ? 1 : -1);
            if (iM26989S >= 0 && iM26989S < c5445r.mo5153m()) {
                c5445r.m26992W(z8 ? 2 : 1);
                m26921u2(c5445r.m26987Q(iM26989S));
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: s2 */
    public static C5437j m26910s2(InterfaceC5431d interfaceC5431d, int i8, C5428a c5428a, AbstractC5435h abstractC5435h) {
        C5437j c5437j = new C5437j();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i8);
        bundle.putParcelable("GRID_SELECTOR_KEY", interfaceC5431d);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c5428a);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", abstractC5435h);
        bundle.putParcelable("CURRENT_MONTH_KEY", c5428a.m26866l());
        c5437j.m17163J1(bundle);
        return c5437j;
    }

    /* JADX INFO: renamed from: t2 */
    private void m26911t2(int i8) {
        this.f23471x0.post(new c(i8));
    }

    /* JADX INFO: renamed from: w2 */
    private void m26912w2() {
        AbstractC1883a0.m8991d0(this.f23471x0, new h());
    }

    /* JADX INFO: renamed from: y2 */
    private void m26913y2(View view) {
        if (view == null) {
            return;
        }
        m mVar = this.f23468u0;
        if (mVar == m.YEAR) {
            AbstractC1883a0.m8995f0(view, m17206c0(AbstractC6958h.f30245s));
        } else if (mVar == m.DAY) {
            AbstractC1883a0.m8995f0(view, m17206c0(AbstractC6958h.f30244r));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z2 */
    public void m26914z2() {
        C5445r c5445r = (C5445r) this.f23471x0.getAdapter();
        if (c5445r == null || this.f23464F0) {
            return;
        }
        c5445r.m26993X(this.f23467t0);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: D0 */
    public View mo17149D0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i8;
        int i9;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(m17145C(), this.f23465r0);
        this.f23469v0 = new C5430c(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        this.f23462D0 = (AccessibilityManager) m17150D1().getSystemService("accessibility");
        C5442o c5442oM26867m = this.f23466s0.m26867m();
        boolean zM26940u2 = C5440m.m26940u2(contextThemeWrapper);
        this.f23464F0 = zM26940u2;
        if (zM26940u2) {
            i8 = AbstractC6957g.f30219o;
            i9 = 1;
        } else {
            i8 = AbstractC6957g.f30217m;
            i9 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i8, viewGroup, false);
        viewInflate.setMinimumHeight(m26908p2(m17150D1()));
        GridView gridView = (GridView) viewInflate.findViewById(AbstractC6955e.f30198u);
        AbstractC1883a0.m8991d0(gridView, new d());
        int iM26864j = this.f23466s0.m26864j();
        gridView.setAdapter((ListAdapter) (iM26864j > 0 ? new C5436i(iM26864j) : new C5436i()));
        gridView.setNumColumns(c5442oM26867m.f23542q);
        gridView.setEnabled(false);
        this.f23471x0 = (RecyclerView) viewInflate.findViewById(AbstractC6955e.f30201x);
        this.f23471x0.setLayoutManager(new e(m17145C(), i9, false, i9));
        this.f23471x0.setTag(f23455G0);
        C5445r c5445r = new C5445r(contextThemeWrapper, null, this.f23466s0, null, new f(), new g());
        this.f23471x0.setAdapter(c5445r);
        int integer = contextThemeWrapper.getResources().getInteger(AbstractC6956f.f30204a);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(AbstractC6955e.f30202y);
        this.f23470w0 = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f23470w0.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f23470w0.setAdapter(new C5426C(this));
            this.f23470w0.m20937i(m26906j2());
        }
        if (!this.f23464F0) {
            C4121n c4121n = new C4121n();
            this.f23463E0 = c4121n;
            c4121n.m21613b(this.f23471x0);
        }
        if (viewInflate.findViewById(AbstractC6955e.f30193p) != null) {
            m26905i2(viewInflate, c5445r);
        }
        this.f23471x0.mo18583w1(c5445r.m26989S(this.f23467t0));
        m26912w2();
        m26913y2(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: V0 */
    public void mo14118V0(Bundle bundle) {
        super.mo14118V0(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f23465r0);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f23466s0);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f23467t0);
    }

    @Override // com.google.android.material.datepicker.AbstractC5447t
    /* JADX INFO: renamed from: W1 */
    public boolean mo26915W1(AbstractC5446s abstractC5446s) {
        return super.mo26915W1(abstractC5446s);
    }

    /* JADX INFO: renamed from: k2 */
    C5428a m26916k2() {
        return this.f23466s0;
    }

    /* JADX INFO: renamed from: l2 */
    C5430c m26917l2() {
        return this.f23469v0;
    }

    /* JADX INFO: renamed from: m2 */
    C5442o m26918m2() {
        return this.f23467t0;
    }

    /* JADX INFO: renamed from: n2 */
    public InterfaceC5431d m26919n2() {
        return null;
    }

    /* JADX INFO: renamed from: q2 */
    LinearLayoutManager m26920q2() {
        return (LinearLayoutManager) this.f23471x0.getLayoutManager();
    }

    /* JADX INFO: renamed from: u2 */
    void m26921u2(C5442o c5442o) {
        C5445r c5445r = (C5445r) this.f23471x0.getAdapter();
        int iM26989S = c5445r.m26989S(c5442o);
        AccessibilityManager accessibilityManager = this.f23462D0;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            int iM26989S2 = iM26989S - c5445r.m26989S(this.f23467t0);
            boolean z8 = Math.abs(iM26989S2) > 3;
            boolean z9 = iM26989S2 > 0;
            this.f23467t0 = c5442o;
            if (z8 && z9) {
                this.f23471x0.mo18583w1(iM26989S - 3);
                m26911t2(iM26989S);
            } else if (z8) {
                this.f23471x0.mo18583w1(iM26989S + 3);
                m26911t2(iM26989S);
            } else {
                m26911t2(iM26989S);
            }
        } else {
            this.f23467t0 = c5442o;
            this.f23471x0.mo18583w1(iM26989S);
        }
        m26914z2();
        m26894A2(iM26989S);
    }

    /* JADX INFO: renamed from: v2 */
    void m26922v2(m mVar) {
        this.f23468u0 = mVar;
        if (mVar == m.YEAR) {
            this.f23470w0.getLayoutManager().mo18126E1(((C5426C) this.f23470w0.getAdapter()).m26844N(this.f23467t0.f23541p));
            this.f23459A0.setVisibility(0);
            this.f23460B0.setVisibility(8);
            this.f23472y0.setVisibility(8);
            this.f23473z0.setVisibility(8);
            return;
        }
        if (mVar == m.DAY) {
            this.f23459A0.setVisibility(8);
            this.f23460B0.setVisibility(0);
            this.f23472y0.setVisibility(0);
            this.f23473z0.setVisibility(0);
            m26921u2(this.f23467t0);
        }
    }

    /* JADX INFO: renamed from: x2 */
    void m26923x2() {
        m mVar = this.f23468u0;
        m mVar2 = m.YEAR;
        if (mVar == mVar2) {
            m26922v2(m.DAY);
        } else if (mVar == m.DAY) {
            m26922v2(mVar2);
        }
        m26913y2(m17209e0());
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: z0 */
    public void mo14123z0(Bundle bundle) {
        super.mo14123z0(bundle);
        if (bundle == null) {
            bundle = m17140A();
        }
        this.f23465r0 = bundle.getInt("THEME_RES_ID_KEY");
        AbstractC3307b.m14783a(bundle.getParcelable("GRID_SELECTOR_KEY"));
        this.f23466s0 = (C5428a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        AbstractC3307b.m14783a(bundle.getParcelable("DAY_VIEW_DECORATOR_KEY"));
        this.f23467t0 = (C5442o) bundle.getParcelable("CURRENT_MONTH_KEY");
    }
}
