package androidx.leanback.widget;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import p354m0.AbstractC6598i;

/* JADX INFO: renamed from: androidx.leanback.widget.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3746n extends AbstractC3727d0 {

    /* JADX INFO: renamed from: o */
    private final int f16968o;

    public C3746n() {
        this(AbstractC6598i.f29184f);
    }

    @Override // androidx.leanback.widget.AbstractC3727d0
    /* JADX INFO: renamed from: e */
    public AbstractC3727d0.a mo4194e(ViewGroup viewGroup) {
        return new AbstractC3727d0.a(LayoutInflater.from(viewGroup.getContext()).inflate(this.f16968o, viewGroup, false));
    }

    public C3746n(int i8) {
        this.f16968o = i8;
    }

    @Override // androidx.leanback.widget.AbstractC3727d0
    /* JADX INFO: renamed from: f */
    public void mo4195f(AbstractC3727d0.a aVar) {
    }

    @Override // androidx.leanback.widget.AbstractC3727d0
    /* JADX INFO: renamed from: c */
    public void mo4192c(AbstractC3727d0.a aVar, Object obj) {
    }
}
