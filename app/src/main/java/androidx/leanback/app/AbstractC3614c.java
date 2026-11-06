package androidx.leanback.app;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ComponentCallbacksC3594i;
import androidx.leanback.widget.AbstractC3712T;
import androidx.leanback.widget.AbstractC3716W;
import androidx.leanback.widget.AbstractC3729e0;
import androidx.leanback.widget.C3685M;
import androidx.leanback.widget.VerticalGridView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: androidx.leanback.app.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3614c extends ComponentCallbacksC3594i {

    /* JADX INFO: renamed from: q0 */
    private AbstractC3712T f15970q0;

    /* JADX INFO: renamed from: r0 */
    VerticalGridView f15971r0;

    /* JADX INFO: renamed from: s0 */
    private AbstractC3729e0 f15972s0;

    /* JADX INFO: renamed from: v0 */
    private boolean f15975v0;

    /* JADX INFO: renamed from: t0 */
    final C3685M f15973t0 = new C3685M();

    /* JADX INFO: renamed from: u0 */
    int f15974u0 = -1;

    /* JADX INFO: renamed from: w0 */
    b f15976w0 = new b();

    /* JADX INFO: renamed from: x0 */
    private final AbstractC3716W f15977x0 = new a();

    /* JADX INFO: renamed from: androidx.leanback.app.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC3716W {
        a() {
        }

        @Override // androidx.leanback.widget.AbstractC3716W
        /* JADX INFO: renamed from: a */
        public void mo17597a(RecyclerView recyclerView, RecyclerView.AbstractC4075F abstractC4075F, int i8, int i9) {
            AbstractC3614c abstractC3614c = AbstractC3614c.this;
            if (abstractC3614c.f15976w0.f15979a) {
                return;
            }
            abstractC3614c.f15974u0 = i8;
            abstractC3614c.mo17586c2(recyclerView, abstractC4075F, i8, i9);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    final class b extends RecyclerView.AbstractC4085j {

        /* JADX INFO: renamed from: a */
        boolean f15979a = false;

        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4085j
        /* JADX INFO: renamed from: a */
        public void mo17598a() {
            m17601h();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4085j
        /* JADX INFO: renamed from: d */
        public void mo17599d(int i8, int i9) {
            m17601h();
        }

        /* JADX INFO: renamed from: g */
        void m17600g() {
            if (this.f15979a) {
                this.f15979a = false;
                AbstractC3614c.this.f15973t0.m21076M(this);
            }
        }

        /* JADX INFO: renamed from: h */
        void m17601h() {
            m17600g();
            AbstractC3614c abstractC3614c = AbstractC3614c.this;
            VerticalGridView verticalGridView = abstractC3614c.f15971r0;
            if (verticalGridView != null) {
                verticalGridView.setSelectedPosition(abstractC3614c.f15974u0);
            }
        }

        /* JADX INFO: renamed from: i */
        void m17602i() {
            this.f15979a = true;
            AbstractC3614c.this.f15973t0.m21074K(this);
        }
    }

    AbstractC3614c() {
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: D0 */
    public View mo17149D0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(mo17583Z1(), viewGroup, false);
        this.f15971r0 = mo17580W1(viewInflate);
        if (this.f15975v0) {
            this.f15975v0 = false;
            mo17588e2();
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: G0 */
    public void mo17112G0() {
        super.mo17112G0();
        this.f15976w0.m17600g();
        VerticalGridView verticalGridView = this.f15971r0;
        if (verticalGridView != null) {
            verticalGridView.m20909O1(null, true);
            this.f15971r0 = null;
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: V0 */
    public void mo14118V0(Bundle bundle) {
        super.mo14118V0(bundle);
        bundle.putInt("currentSelectedPosition", this.f15974u0);
    }

    /* JADX INFO: renamed from: W1 */
    abstract VerticalGridView mo17580W1(View view);

    /* JADX INFO: renamed from: X1 */
    public AbstractC3712T m17581X1() {
        return this.f15970q0;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: Y0 */
    public void mo17200Y0(View view, Bundle bundle) {
        if (bundle != null) {
            this.f15974u0 = bundle.getInt("currentSelectedPosition", -1);
        }
        m17591h2();
        this.f15971r0.setOnChildViewHolderSelectedListener(this.f15977x0);
    }

    /* JADX INFO: renamed from: Y1 */
    public final C3685M m17582Y1() {
        return this.f15973t0;
    }

    /* JADX INFO: renamed from: Z1 */
    abstract int mo17583Z1();

    /* JADX INFO: renamed from: a2 */
    public int mo17584a2() {
        return this.f15974u0;
    }

    /* JADX INFO: renamed from: b2 */
    public VerticalGridView m17585b2() {
        return this.f15971r0;
    }

    /* JADX INFO: renamed from: c2 */
    abstract void mo17586c2(RecyclerView recyclerView, RecyclerView.AbstractC4075F abstractC4075F, int i8, int i9);

    /* JADX INFO: renamed from: d2 */
    public void mo17587d2() {
        VerticalGridView verticalGridView = this.f15971r0;
        if (verticalGridView != null) {
            verticalGridView.setLayoutFrozen(false);
            this.f15971r0.setAnimateChildLayout(true);
            this.f15971r0.setPruneChild(true);
            this.f15971r0.setFocusSearchDisabled(false);
            this.f15971r0.setScrollEnabled(true);
        }
    }

    /* JADX INFO: renamed from: e2 */
    public boolean mo17588e2() {
        VerticalGridView verticalGridView = this.f15971r0;
        if (verticalGridView == null) {
            this.f15975v0 = true;
            return false;
        }
        verticalGridView.setAnimateChildLayout(false);
        this.f15971r0.setScrollEnabled(false);
        return true;
    }

    /* JADX INFO: renamed from: f2 */
    public void mo17589f2() {
        VerticalGridView verticalGridView = this.f15971r0;
        if (verticalGridView != null) {
            verticalGridView.setPruneChild(false);
            this.f15971r0.setLayoutFrozen(true);
            this.f15971r0.setFocusSearchDisabled(true);
        }
    }

    /* JADX INFO: renamed from: g2 */
    public void m17590g2(AbstractC3712T abstractC3712T) {
        if (this.f15970q0 != abstractC3712T) {
            this.f15970q0 = abstractC3712T;
            mo17596m2();
        }
    }

    /* JADX INFO: renamed from: h2 */
    void m17591h2() {
        if (this.f15970q0 == null) {
            return;
        }
        RecyclerView.AbstractC4083h adapter = this.f15971r0.getAdapter();
        C3685M c3685m = this.f15973t0;
        if (adapter != c3685m) {
            this.f15971r0.setAdapter(c3685m);
        }
        if (this.f15973t0.mo5153m() == 0 && this.f15974u0 >= 0) {
            this.f15976w0.m17602i();
            return;
        }
        int i8 = this.f15974u0;
        if (i8 >= 0) {
            this.f15971r0.setSelectedPosition(i8);
        }
    }

    /* JADX INFO: renamed from: i2 */
    public void mo17592i2(int i8) {
        VerticalGridView verticalGridView = this.f15971r0;
        if (verticalGridView != null) {
            verticalGridView.setItemAlignmentOffset(0);
            this.f15971r0.setItemAlignmentOffsetPercent(-1.0f);
            this.f15971r0.setWindowAlignmentOffset(i8);
            this.f15971r0.setWindowAlignmentOffsetPercent(-1.0f);
            this.f15971r0.setWindowAlignment(0);
        }
    }

    /* JADX INFO: renamed from: j2 */
    public final void m17593j2(AbstractC3729e0 abstractC3729e0) {
        if (this.f15972s0 != abstractC3729e0) {
            this.f15972s0 = abstractC3729e0;
            mo17596m2();
        }
    }

    /* JADX INFO: renamed from: k2 */
    public void mo17594k2(int i8) {
        mo17595l2(i8, true);
    }

    /* JADX INFO: renamed from: l2 */
    public void mo17595l2(int i8, boolean z8) {
        if (this.f15974u0 == i8) {
            return;
        }
        this.f15974u0 = i8;
        VerticalGridView verticalGridView = this.f15971r0;
        if (verticalGridView == null || this.f15976w0.f15979a) {
            return;
        }
        if (z8) {
            verticalGridView.setSelectedPositionSmooth(i8);
        } else {
            verticalGridView.setSelectedPosition(i8);
        }
    }

    /* JADX INFO: renamed from: m2 */
    void mo17596m2() {
        this.f15973t0.m18355V(this.f15970q0);
        this.f15973t0.m18358Y(this.f15972s0);
        if (this.f15971r0 != null) {
            m17591h2();
        }
    }
}
