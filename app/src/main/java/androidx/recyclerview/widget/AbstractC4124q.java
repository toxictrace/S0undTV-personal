package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: renamed from: androidx.recyclerview.widget.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4124q extends RecyclerView.AbstractC4089n {

    /* JADX INFO: renamed from: g */
    boolean f19254g = true;

    /* JADX INFO: renamed from: A */
    public final void m21593A(RecyclerView.AbstractC4075F abstractC4075F) {
        m21601I(abstractC4075F);
        m21112h(abstractC4075F);
    }

    /* JADX INFO: renamed from: B */
    public final void m21594B(RecyclerView.AbstractC4075F abstractC4075F) {
        m21602J(abstractC4075F);
    }

    /* JADX INFO: renamed from: C */
    public final void m21595C(RecyclerView.AbstractC4075F abstractC4075F, boolean z8) {
        m21603K(abstractC4075F, z8);
        m21112h(abstractC4075F);
    }

    /* JADX INFO: renamed from: D */
    public final void m21596D(RecyclerView.AbstractC4075F abstractC4075F, boolean z8) {
        m21604L(abstractC4075F, z8);
    }

    /* JADX INFO: renamed from: E */
    public final void m21597E(RecyclerView.AbstractC4075F abstractC4075F) {
        m21605M(abstractC4075F);
        m21112h(abstractC4075F);
    }

    /* JADX INFO: renamed from: F */
    public final void m21598F(RecyclerView.AbstractC4075F abstractC4075F) {
        m21606N(abstractC4075F);
    }

    /* JADX INFO: renamed from: G */
    public final void m21599G(RecyclerView.AbstractC4075F abstractC4075F) {
        m21607O(abstractC4075F);
        m21112h(abstractC4075F);
    }

    /* JADX INFO: renamed from: H */
    public final void m21600H(RecyclerView.AbstractC4075F abstractC4075F) {
        m21608P(abstractC4075F);
    }

    /* JADX INFO: renamed from: Q */
    public void m21609Q(boolean z8) {
        this.f19254g = z8;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4089n
    /* JADX INFO: renamed from: a */
    public boolean mo21106a(RecyclerView.AbstractC4075F abstractC4075F, RecyclerView.AbstractC4089n.b bVar, RecyclerView.AbstractC4089n.b bVar2) {
        int i8;
        int i9;
        return (bVar == null || ((i8 = bVar.f18968a) == (i9 = bVar2.f18968a) && bVar.f18969b == bVar2.f18969b)) ? mo21476w(abstractC4075F) : mo21478y(abstractC4075F, i8, bVar.f18969b, i9, bVar2.f18969b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4089n
    /* JADX INFO: renamed from: b */
    public boolean mo21107b(RecyclerView.AbstractC4075F abstractC4075F, RecyclerView.AbstractC4075F abstractC4075F2, RecyclerView.AbstractC4089n.b bVar, RecyclerView.AbstractC4089n.b bVar2) {
        int i8;
        int i9;
        int i10 = bVar.f18968a;
        int i11 = bVar.f18969b;
        if (abstractC4075F2.m21020L()) {
            int i12 = bVar.f18968a;
            i9 = bVar.f18969b;
            i8 = i12;
        } else {
            i8 = bVar2.f18968a;
            i9 = bVar2.f18969b;
        }
        return mo21477x(abstractC4075F, abstractC4075F2, i10, i11, i8, i9);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4089n
    /* JADX INFO: renamed from: c */
    public boolean mo21108c(RecyclerView.AbstractC4075F abstractC4075F, RecyclerView.AbstractC4089n.b bVar, RecyclerView.AbstractC4089n.b bVar2) {
        int i8 = bVar.f18968a;
        int i9 = bVar.f18969b;
        View view = abstractC4075F.f18936n;
        int left = bVar2 == null ? view.getLeft() : bVar2.f18968a;
        int top = bVar2 == null ? view.getTop() : bVar2.f18969b;
        if (abstractC4075F.m21044x() || (i8 == left && i9 == top)) {
            return mo21479z(abstractC4075F);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return mo21478y(abstractC4075F, i8, i9, left, top);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4089n
    /* JADX INFO: renamed from: d */
    public boolean mo21109d(RecyclerView.AbstractC4075F abstractC4075F, RecyclerView.AbstractC4089n.b bVar, RecyclerView.AbstractC4089n.b bVar2) {
        int i8 = bVar.f18968a;
        int i9 = bVar2.f18968a;
        if (i8 != i9 || bVar.f18969b != bVar2.f18969b) {
            return mo21478y(abstractC4075F, i8, bVar.f18969b, i9, bVar2.f18969b);
        }
        m21597E(abstractC4075F);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4089n
    /* JADX INFO: renamed from: f */
    public boolean mo21110f(RecyclerView.AbstractC4075F abstractC4075F) {
        return !this.f19254g || abstractC4075F.m21042v();
    }

    /* JADX INFO: renamed from: w */
    public abstract boolean mo21476w(RecyclerView.AbstractC4075F abstractC4075F);

    /* JADX INFO: renamed from: x */
    public abstract boolean mo21477x(RecyclerView.AbstractC4075F abstractC4075F, RecyclerView.AbstractC4075F abstractC4075F2, int i8, int i9, int i10, int i11);

    /* JADX INFO: renamed from: y */
    public abstract boolean mo21478y(RecyclerView.AbstractC4075F abstractC4075F, int i8, int i9, int i10, int i11);

    /* JADX INFO: renamed from: z */
    public abstract boolean mo21479z(RecyclerView.AbstractC4075F abstractC4075F);

    /* JADX INFO: renamed from: I */
    public void m21601I(RecyclerView.AbstractC4075F abstractC4075F) {
    }

    /* JADX INFO: renamed from: J */
    public void m21602J(RecyclerView.AbstractC4075F abstractC4075F) {
    }

    /* JADX INFO: renamed from: M */
    public void m21605M(RecyclerView.AbstractC4075F abstractC4075F) {
    }

    /* JADX INFO: renamed from: N */
    public void m21606N(RecyclerView.AbstractC4075F abstractC4075F) {
    }

    /* JADX INFO: renamed from: O */
    public void m21607O(RecyclerView.AbstractC4075F abstractC4075F) {
    }

    /* JADX INFO: renamed from: P */
    public void m21608P(RecyclerView.AbstractC4075F abstractC4075F) {
    }

    /* JADX INFO: renamed from: K */
    public void m21603K(RecyclerView.AbstractC4075F abstractC4075F, boolean z8) {
    }

    /* JADX INFO: renamed from: L */
    public void m21604L(RecyclerView.AbstractC4075F abstractC4075F, boolean z8) {
    }
}
