package androidx.recyclerview.widget;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;

/* JADX INFO: renamed from: androidx.recyclerview.widget.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4125r extends RecyclerView.AbstractC4094s {

    /* JADX INFO: renamed from: a */
    RecyclerView f19255a;

    /* JADX INFO: renamed from: b */
    private Scroller f19256b;

    /* JADX INFO: renamed from: c */
    private final RecyclerView.AbstractC4096u f19257c = new a();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.r$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends RecyclerView.AbstractC4096u {

        /* JADX INFO: renamed from: a */
        boolean f19258a = false;

        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4096u
        /* JADX INFO: renamed from: a */
        public void mo9353a(RecyclerView recyclerView, int i8) {
            super.mo9353a(recyclerView, i8);
            if (i8 == 0 && this.f19258a) {
                this.f19258a = false;
                AbstractC4125r.this.m21614j();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4096u
        /* JADX INFO: renamed from: b */
        public void mo9354b(RecyclerView recyclerView, int i8, int i9) {
            if (i8 == 0 && i9 == 0) {
                return;
            }
            this.f19258a = true;
        }
    }

    /* JADX INFO: renamed from: e */
    private void m21610e() {
        this.f19255a.m20953n1(this.f19257c);
        this.f19255a.setOnFlingListener(null);
    }

    /* JADX INFO: renamed from: h */
    private void m21611h() {
        if (this.f19255a.getOnFlingListener() != null) {
            throw new IllegalStateException("An instance of OnFlingListener already set.");
        }
        this.f19255a.m20945l(this.f19257c);
        this.f19255a.setOnFlingListener(this);
    }

    /* JADX INFO: renamed from: i */
    private boolean m21612i(RecyclerView.AbstractC4092q abstractC4092q, int i8, int i9) {
        RecyclerView.AbstractC4070A abstractC4070AMo21584d;
        int iMo21586g;
        if (!(abstractC4092q instanceof RecyclerView.AbstractC4070A.b) || (abstractC4070AMo21584d = mo21584d(abstractC4092q)) == null || (iMo21586g = mo21586g(abstractC4092q, i8, i9)) == -1) {
            return false;
        }
        abstractC4070AMo21584d.m20983p(iMo21586g);
        abstractC4092q.mo18148R1(abstractC4070AMo21584d);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4094s
    /* JADX INFO: renamed from: a */
    public boolean mo21234a(int i8, int i9) {
        RecyclerView.AbstractC4092q layoutManager = this.f19255a.getLayoutManager();
        if (layoutManager == null || this.f19255a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f19255a.getMinFlingVelocity();
        return (Math.abs(i9) > minFlingVelocity || Math.abs(i8) > minFlingVelocity) && m21612i(layoutManager, i8, i9);
    }

    /* JADX INFO: renamed from: b */
    public void m21613b(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f19255a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            m21610e();
        }
        this.f19255a = recyclerView;
        if (recyclerView != null) {
            m21611h();
            this.f19256b = new Scroller(this.f19255a.getContext(), new DecelerateInterpolator());
            m21614j();
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract int[] mo21583c(RecyclerView.AbstractC4092q abstractC4092q, View view);

    /* JADX INFO: renamed from: d */
    protected abstract RecyclerView.AbstractC4070A mo21584d(RecyclerView.AbstractC4092q abstractC4092q);

    /* JADX INFO: renamed from: f */
    public abstract View mo21585f(RecyclerView.AbstractC4092q abstractC4092q);

    /* JADX INFO: renamed from: g */
    public abstract int mo21586g(RecyclerView.AbstractC4092q abstractC4092q, int i8, int i9);

    /* JADX INFO: renamed from: j */
    void m21614j() {
        RecyclerView.AbstractC4092q layoutManager;
        View viewMo21585f;
        RecyclerView recyclerView = this.f19255a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewMo21585f = mo21585f(layoutManager)) == null) {
            return;
        }
        int[] iArrMo21583c = mo21583c(layoutManager, viewMo21585f);
        int i8 = iArrMo21583c[0];
        if (i8 == 0 && iArrMo21583c[1] == 0) {
            return;
        }
        this.f19255a.mo18572B1(i8, iArrMo21583c[1]);
    }
}
