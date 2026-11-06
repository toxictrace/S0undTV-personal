package p138P2;

import android.widget.AbsListView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: P2.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1946a extends RecyclerView.AbstractC4096u {

    /* JADX INFO: renamed from: a */
    private final AbsListView.OnScrollListener f8332a;

    /* JADX INFO: renamed from: b */
    private int f8333b = -1;

    /* JADX INFO: renamed from: c */
    private int f8334c = -1;

    /* JADX INFO: renamed from: d */
    private int f8335d = -1;

    public C1946a(AbsListView.OnScrollListener onScrollListener) {
        this.f8332a = onScrollListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4096u
    /* JADX INFO: renamed from: a */
    public void mo9353a(RecyclerView recyclerView, int i8) {
        int i9;
        if (i8 != 0) {
            i9 = 1;
            if (i8 != 1) {
                i9 = 2;
                if (i8 != 2) {
                    i9 = Integer.MIN_VALUE;
                }
            }
        } else {
            i9 = 0;
        }
        this.f8332a.onScrollStateChanged(null, i9);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4096u
    /* JADX INFO: renamed from: b */
    public void mo9354b(RecyclerView recyclerView, int i8, int i9) {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
        int iM20801g2 = linearLayoutManager.m20801g2();
        int iAbs = Math.abs(iM20801g2 - linearLayoutManager.m20802i2());
        int iMo5153m = recyclerView.getAdapter().mo5153m();
        if (iM20801g2 == this.f8333b && iAbs == this.f8334c && iMo5153m == this.f8335d) {
            return;
        }
        this.f8332a.onScroll(null, iM20801g2, iAbs, iMo5153m);
        this.f8333b = iM20801g2;
        this.f8334c = iAbs;
        this.f8335d = iMo5153m;
    }
}
