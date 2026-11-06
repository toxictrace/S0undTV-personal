package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.recyclerview.widget.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4120m {

    /* JADX INFO: renamed from: a */
    protected final RecyclerView.AbstractC4092q f19244a;

    /* JADX INFO: renamed from: b */
    private int f19245b;

    /* JADX INFO: renamed from: c */
    final Rect f19246c;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.m$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC4120m {
        a(RecyclerView.AbstractC4092q abstractC4092q) {
            super(abstractC4092q, null);
        }

        @Override // androidx.recyclerview.widget.AbstractC4120m
        /* JADX INFO: renamed from: d */
        public int mo21560d(View view) {
            return this.f19244a.mo18173Z(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C4093r) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC4120m
        /* JADX INFO: renamed from: e */
        public int mo21561e(View view) {
            RecyclerView.C4093r c4093r = (RecyclerView.C4093r) view.getLayoutParams();
            return this.f19244a.m21180Y(view) + ((ViewGroup.MarginLayoutParams) c4093r).leftMargin + ((ViewGroup.MarginLayoutParams) c4093r).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC4120m
        /* JADX INFO: renamed from: f */
        public int mo21562f(View view) {
            RecyclerView.C4093r c4093r = (RecyclerView.C4093r) view.getLayoutParams();
            return this.f19244a.m21179X(view) + ((ViewGroup.MarginLayoutParams) c4093r).topMargin + ((ViewGroup.MarginLayoutParams) c4093r).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC4120m
        /* JADX INFO: renamed from: g */
        public int mo21563g(View view) {
            return this.f19244a.mo18162W(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C4093r) view.getLayoutParams())).leftMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC4120m
        /* JADX INFO: renamed from: h */
        public int mo21564h() {
            return this.f19244a.m21211t0();
        }

        @Override // androidx.recyclerview.widget.AbstractC4120m
        /* JADX INFO: renamed from: i */
        public int mo21565i() {
            return this.f19244a.m21211t0() - this.f19244a.m21196k0();
        }

        @Override // androidx.recyclerview.widget.AbstractC4120m
        /* JADX INFO: renamed from: j */
        public int mo21566j() {
            return this.f19244a.m21196k0();
        }

        @Override // androidx.recyclerview.widget.AbstractC4120m
        /* JADX INFO: renamed from: k */
        public int mo21567k() {
            return this.f19244a.m21213u0();
        }

        @Override // androidx.recyclerview.widget.AbstractC4120m
        /* JADX INFO: renamed from: l */
        public int mo21568l() {
            return this.f19244a.m21183d0();
        }

        @Override // androidx.recyclerview.widget.AbstractC4120m
        /* JADX INFO: renamed from: m */
        public int mo21569m() {
            return this.f19244a.m21195j0();
        }

        @Override // androidx.recyclerview.widget.AbstractC4120m
        /* JADX INFO: renamed from: n */
        public int mo21570n() {
            return (this.f19244a.m21211t0() - this.f19244a.m21195j0()) - this.f19244a.m21196k0();
        }

        @Override // androidx.recyclerview.widget.AbstractC4120m
        /* JADX INFO: renamed from: p */
        public int mo21572p(View view) {
            this.f19244a.m21209s0(view, true, this.f19246c);
            return this.f19246c.right;
        }

        @Override // androidx.recyclerview.widget.AbstractC4120m
        /* JADX INFO: renamed from: q */
        public int mo21573q(View view) {
            this.f19244a.m21209s0(view, true, this.f19246c);
            return this.f19246c.left;
        }

        @Override // androidx.recyclerview.widget.AbstractC4120m
        /* JADX INFO: renamed from: r */
        public void mo21574r(int i8) {
            this.f19244a.mo21161J0(i8);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.m$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends AbstractC4120m {
        b(RecyclerView.AbstractC4092q abstractC4092q) {
            super(abstractC4092q, null);
        }

        @Override // androidx.recyclerview.widget.AbstractC4120m
        /* JADX INFO: renamed from: d */
        public int mo21560d(View view) {
            return this.f19244a.mo18155U(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C4093r) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC4120m
        /* JADX INFO: renamed from: e */
        public int mo21561e(View view) {
            RecyclerView.C4093r c4093r = (RecyclerView.C4093r) view.getLayoutParams();
            return this.f19244a.m21179X(view) + ((ViewGroup.MarginLayoutParams) c4093r).topMargin + ((ViewGroup.MarginLayoutParams) c4093r).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC4120m
        /* JADX INFO: renamed from: f */
        public int mo21562f(View view) {
            RecyclerView.C4093r c4093r = (RecyclerView.C4093r) view.getLayoutParams();
            return this.f19244a.m21180Y(view) + ((ViewGroup.MarginLayoutParams) c4093r).leftMargin + ((ViewGroup.MarginLayoutParams) c4093r).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC4120m
        /* JADX INFO: renamed from: g */
        public int mo21563g(View view) {
            return this.f19244a.mo18178a0(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C4093r) view.getLayoutParams())).topMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC4120m
        /* JADX INFO: renamed from: h */
        public int mo21564h() {
            return this.f19244a.m21182c0();
        }

        @Override // androidx.recyclerview.widget.AbstractC4120m
        /* JADX INFO: renamed from: i */
        public int mo21565i() {
            return this.f19244a.m21182c0() - this.f19244a.m21193i0();
        }

        @Override // androidx.recyclerview.widget.AbstractC4120m
        /* JADX INFO: renamed from: j */
        public int mo21566j() {
            return this.f19244a.m21193i0();
        }

        @Override // androidx.recyclerview.widget.AbstractC4120m
        /* JADX INFO: renamed from: k */
        public int mo21567k() {
            return this.f19244a.m21183d0();
        }

        @Override // androidx.recyclerview.widget.AbstractC4120m
        /* JADX INFO: renamed from: l */
        public int mo21568l() {
            return this.f19244a.m21213u0();
        }

        @Override // androidx.recyclerview.widget.AbstractC4120m
        /* JADX INFO: renamed from: m */
        public int mo21569m() {
            return this.f19244a.m21197l0();
        }

        @Override // androidx.recyclerview.widget.AbstractC4120m
        /* JADX INFO: renamed from: n */
        public int mo21570n() {
            return (this.f19244a.m21182c0() - this.f19244a.m21197l0()) - this.f19244a.m21193i0();
        }

        @Override // androidx.recyclerview.widget.AbstractC4120m
        /* JADX INFO: renamed from: p */
        public int mo21572p(View view) {
            this.f19244a.m21209s0(view, true, this.f19246c);
            return this.f19246c.bottom;
        }

        @Override // androidx.recyclerview.widget.AbstractC4120m
        /* JADX INFO: renamed from: q */
        public int mo21573q(View view) {
            this.f19244a.m21209s0(view, true, this.f19246c);
            return this.f19246c.top;
        }

        @Override // androidx.recyclerview.widget.AbstractC4120m
        /* JADX INFO: renamed from: r */
        public void mo21574r(int i8) {
            this.f19244a.mo21163K0(i8);
        }
    }

    /* synthetic */ AbstractC4120m(RecyclerView.AbstractC4092q abstractC4092q, a aVar) {
        this(abstractC4092q);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC4120m m21557a(RecyclerView.AbstractC4092q abstractC4092q) {
        return new a(abstractC4092q);
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC4120m m21558b(RecyclerView.AbstractC4092q abstractC4092q, int i8) {
        if (i8 == 0) {
            return m21557a(abstractC4092q);
        }
        if (i8 == 1) {
            return m21559c(abstractC4092q);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC4120m m21559c(RecyclerView.AbstractC4092q abstractC4092q) {
        return new b(abstractC4092q);
    }

    /* JADX INFO: renamed from: d */
    public abstract int mo21560d(View view);

    /* JADX INFO: renamed from: e */
    public abstract int mo21561e(View view);

    /* JADX INFO: renamed from: f */
    public abstract int mo21562f(View view);

    /* JADX INFO: renamed from: g */
    public abstract int mo21563g(View view);

    /* JADX INFO: renamed from: h */
    public abstract int mo21564h();

    /* JADX INFO: renamed from: i */
    public abstract int mo21565i();

    /* JADX INFO: renamed from: j */
    public abstract int mo21566j();

    /* JADX INFO: renamed from: k */
    public abstract int mo21567k();

    /* JADX INFO: renamed from: l */
    public abstract int mo21568l();

    /* JADX INFO: renamed from: m */
    public abstract int mo21569m();

    /* JADX INFO: renamed from: n */
    public abstract int mo21570n();

    /* JADX INFO: renamed from: o */
    public int m21571o() {
        if (Integer.MIN_VALUE == this.f19245b) {
            return 0;
        }
        return mo21570n() - this.f19245b;
    }

    /* JADX INFO: renamed from: p */
    public abstract int mo21572p(View view);

    /* JADX INFO: renamed from: q */
    public abstract int mo21573q(View view);

    /* JADX INFO: renamed from: r */
    public abstract void mo21574r(int i8);

    /* JADX INFO: renamed from: s */
    public void m21575s() {
        this.f19245b = mo21570n();
    }

    private AbstractC4120m(RecyclerView.AbstractC4092q abstractC4092q) {
        this.f19245b = Integer.MIN_VALUE;
        this.f19246c = new Rect();
        this.f19244a = abstractC4092q;
    }
}
