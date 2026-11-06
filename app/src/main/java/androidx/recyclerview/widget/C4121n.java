package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;

/* JADX INFO: renamed from: androidx.recyclerview.widget.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4121n extends AbstractC4125r {

    /* JADX INFO: renamed from: d */
    private AbstractC4120m f19247d;

    /* JADX INFO: renamed from: e */
    private AbstractC4120m f19248e;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.n$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends C4117j {
        a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.C4117j, androidx.recyclerview.widget.RecyclerView.AbstractC4070A
        /* JADX INFO: renamed from: o */
        protected void mo18260o(View view, RecyclerView.C4071B c4071b, RecyclerView.AbstractC4070A.a aVar) {
            C4121n c4121n = C4121n.this;
            int[] iArrMo21583c = c4121n.mo21583c(c4121n.f19255a.getLayoutManager(), view);
            int i8 = iArrMo21583c[0];
            int i9 = iArrMo21583c[1];
            int iM21549w = m21549w(Math.max(Math.abs(i8), Math.abs(i9)));
            if (iM21549w > 0) {
                aVar.m20990d(i8, i9, iM21549w, this.f19236j);
            }
        }

        @Override // androidx.recyclerview.widget.C4117j
        /* JADX INFO: renamed from: v */
        protected float mo18261v(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.C4117j
        /* JADX INFO: renamed from: x */
        protected int mo18262x(int i8) {
            return Math.min(100, super.mo18262x(i8));
        }
    }

    /* JADX INFO: renamed from: k */
    private int m21576k(View view, AbstractC4120m abstractC4120m) {
        return (abstractC4120m.mo21563g(view) + (abstractC4120m.mo21561e(view) / 2)) - (abstractC4120m.mo21569m() + (abstractC4120m.mo21570n() / 2));
    }

    /* JADX INFO: renamed from: l */
    private View m21577l(RecyclerView.AbstractC4092q abstractC4092q, AbstractC4120m abstractC4120m) {
        int iM21172P = abstractC4092q.m21172P();
        View view = null;
        if (iM21172P == 0) {
            return null;
        }
        int iMo21569m = abstractC4120m.mo21569m() + (abstractC4120m.mo21570n() / 2);
        int i8 = Integer.MAX_VALUE;
        for (int i9 = 0; i9 < iM21172P; i9++) {
            View viewM21170O = abstractC4092q.m21170O(i9);
            int iAbs = Math.abs((abstractC4120m.mo21563g(viewM21170O) + (abstractC4120m.mo21561e(viewM21170O) / 2)) - iMo21569m);
            if (iAbs < i8) {
                view = viewM21170O;
                i8 = iAbs;
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: m */
    private AbstractC4120m m21578m(RecyclerView.AbstractC4092q abstractC4092q) {
        AbstractC4120m abstractC4120m = this.f19248e;
        if (abstractC4120m == null || abstractC4120m.f19244a != abstractC4092q) {
            this.f19248e = AbstractC4120m.m21557a(abstractC4092q);
        }
        return this.f19248e;
    }

    /* JADX INFO: renamed from: n */
    private AbstractC4120m m21579n(RecyclerView.AbstractC4092q abstractC4092q) {
        if (abstractC4092q.mo18225q()) {
            return m21580o(abstractC4092q);
        }
        if (abstractC4092q.mo18220p()) {
            return m21578m(abstractC4092q);
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    private AbstractC4120m m21580o(RecyclerView.AbstractC4092q abstractC4092q) {
        AbstractC4120m abstractC4120m = this.f19247d;
        if (abstractC4120m == null || abstractC4120m.f19244a != abstractC4092q) {
            this.f19247d = AbstractC4120m.m21559c(abstractC4092q);
        }
        return this.f19247d;
    }

    /* JADX INFO: renamed from: p */
    private boolean m21581p(RecyclerView.AbstractC4092q abstractC4092q, int i8, int i9) {
        if (abstractC4092q.mo18220p()) {
            return i8 > 0;
        }
        return i9 > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q */
    private boolean m21582q(RecyclerView.AbstractC4092q abstractC4092q) {
        PointF pointFMo20797c;
        int iM21184e = abstractC4092q.m21184e();
        if (!(abstractC4092q instanceof RecyclerView.AbstractC4070A.b) || (pointFMo20797c = ((RecyclerView.AbstractC4070A.b) abstractC4092q).mo20797c(iM21184e - 1)) == null) {
            return false;
        }
        return pointFMo20797c.x < 0.0f || pointFMo20797c.y < 0.0f;
    }

    @Override // androidx.recyclerview.widget.AbstractC4125r
    /* JADX INFO: renamed from: c */
    public int[] mo21583c(RecyclerView.AbstractC4092q abstractC4092q, View view) {
        int[] iArr = new int[2];
        if (abstractC4092q.mo18220p()) {
            iArr[0] = m21576k(view, m21578m(abstractC4092q));
        } else {
            iArr[0] = 0;
        }
        if (abstractC4092q.mo18225q()) {
            iArr[1] = m21576k(view, m21580o(abstractC4092q));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.AbstractC4125r
    /* JADX INFO: renamed from: d */
    protected RecyclerView.AbstractC4070A mo21584d(RecyclerView.AbstractC4092q abstractC4092q) {
        if (abstractC4092q instanceof RecyclerView.AbstractC4070A.b) {
            return new a(this.f19255a.getContext());
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.AbstractC4125r
    /* JADX INFO: renamed from: f */
    public View mo21585f(RecyclerView.AbstractC4092q abstractC4092q) {
        if (abstractC4092q.mo18225q()) {
            return m21577l(abstractC4092q, m21580o(abstractC4092q));
        }
        if (abstractC4092q.mo18220p()) {
            return m21577l(abstractC4092q, m21578m(abstractC4092q));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.AbstractC4125r
    /* JADX INFO: renamed from: g */
    public int mo21586g(RecyclerView.AbstractC4092q abstractC4092q, int i8, int i9) {
        AbstractC4120m abstractC4120mM21579n;
        int iM21184e = abstractC4092q.m21184e();
        if (iM21184e == 0 || (abstractC4120mM21579n = m21579n(abstractC4092q)) == null) {
            return -1;
        }
        int iM21172P = abstractC4092q.m21172P();
        View view = null;
        int i10 = Integer.MAX_VALUE;
        int i11 = Integer.MIN_VALUE;
        View view2 = null;
        for (int i12 = 0; i12 < iM21172P; i12++) {
            View viewM21170O = abstractC4092q.m21170O(i12);
            if (viewM21170O != null) {
                int iM21576k = m21576k(viewM21170O, abstractC4120mM21579n);
                if (iM21576k <= 0 && iM21576k > i11) {
                    view2 = viewM21170O;
                    i11 = iM21576k;
                }
                if (iM21576k >= 0 && iM21576k < i10) {
                    view = viewM21170O;
                    i10 = iM21576k;
                }
            }
        }
        boolean zM21581p = m21581p(abstractC4092q, i8, i9);
        if (zM21581p && view != null) {
            return abstractC4092q.m21200m0(view);
        }
        if (!zM21581p && view2 != null) {
            return abstractC4092q.m21200m0(view2);
        }
        if (zM21581p) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int iM21200m0 = abstractC4092q.m21200m0(view) + (m21582q(abstractC4092q) == zM21581p ? -1 : 1);
        if (iM21200m0 < 0 || iM21200m0 >= iM21184e) {
            return -1;
        }
        return iM21200m0;
    }
}
