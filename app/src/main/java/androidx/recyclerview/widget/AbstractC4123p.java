package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: renamed from: androidx.recyclerview.widget.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC4123p {
    /* JADX INFO: renamed from: a */
    static int m21590a(RecyclerView.C4071B c4071b, AbstractC4120m abstractC4120m, View view, View view2, RecyclerView.AbstractC4092q abstractC4092q, boolean z8) {
        if (abstractC4092q.m21172P() == 0 || c4071b.m20993c() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z8) {
            return Math.abs(abstractC4092q.m21200m0(view) - abstractC4092q.m21200m0(view2)) + 1;
        }
        return Math.min(abstractC4120m.mo21570n(), abstractC4120m.mo21560d(view2) - abstractC4120m.mo21563g(view));
    }

    /* JADX INFO: renamed from: b */
    static int m21591b(RecyclerView.C4071B c4071b, AbstractC4120m abstractC4120m, View view, View view2, RecyclerView.AbstractC4092q abstractC4092q, boolean z8, boolean z9) {
        if (abstractC4092q.m21172P() == 0 || c4071b.m20993c() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z9 ? Math.max(0, (c4071b.m20993c() - Math.max(abstractC4092q.m21200m0(view), abstractC4092q.m21200m0(view2))) - 1) : Math.max(0, Math.min(abstractC4092q.m21200m0(view), abstractC4092q.m21200m0(view2)));
        if (z8) {
            return Math.round((iMax * (Math.abs(abstractC4120m.mo21560d(view2) - abstractC4120m.mo21563g(view)) / (Math.abs(abstractC4092q.m21200m0(view) - abstractC4092q.m21200m0(view2)) + 1))) + (abstractC4120m.mo21569m() - abstractC4120m.mo21563g(view)));
        }
        return iMax;
    }

    /* JADX INFO: renamed from: c */
    static int m21592c(RecyclerView.C4071B c4071b, AbstractC4120m abstractC4120m, View view, View view2, RecyclerView.AbstractC4092q abstractC4092q, boolean z8) {
        if (abstractC4092q.m21172P() == 0 || c4071b.m20993c() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z8) {
            return c4071b.m20993c();
        }
        return (int) (((abstractC4120m.mo21560d(view2) - abstractC4120m.mo21563g(view)) / (Math.abs(abstractC4092q.m21200m0(view) - abstractC4092q.m21200m0(view2)) + 1)) * c4071b.m20993c());
    }
}
