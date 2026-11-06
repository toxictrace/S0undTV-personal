package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: renamed from: androidx.recyclerview.widget.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C4116i {

    /* JADX INFO: renamed from: b */
    int f19227b;

    /* JADX INFO: renamed from: c */
    int f19228c;

    /* JADX INFO: renamed from: d */
    int f19229d;

    /* JADX INFO: renamed from: e */
    int f19230e;

    /* JADX INFO: renamed from: h */
    boolean f19233h;

    /* JADX INFO: renamed from: i */
    boolean f19234i;

    /* JADX INFO: renamed from: a */
    boolean f19226a = true;

    /* JADX INFO: renamed from: f */
    int f19231f = 0;

    /* JADX INFO: renamed from: g */
    int f19232g = 0;

    C4116i() {
    }

    /* JADX INFO: renamed from: a */
    boolean m21540a(RecyclerView.C4071B c4071b) {
        int i8 = this.f19228c;
        return i8 >= 0 && i8 < c4071b.m20993c();
    }

    /* JADX INFO: renamed from: b */
    View m21541b(RecyclerView.C4098w c4098w) {
        View viewM21288o = c4098w.m21288o(this.f19228c);
        this.f19228c += this.f19229d;
        return viewM21288o;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f19227b + ", mCurrentPosition=" + this.f19228c + ", mItemDirection=" + this.f19229d + ", mLayoutDirection=" + this.f19230e + ", mStartLine=" + this.f19231f + ", mEndLine=" + this.f19232g + '}';
    }
}
