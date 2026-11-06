package androidx.leanback.widget;

import android.text.TextUtils;

/* JADX INFO: renamed from: androidx.leanback.widget.C */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3659C extends AbstractC3744m {

    /* JADX INFO: renamed from: a */
    static final C3659C f16400a = new C3659C();

    /* JADX INFO: renamed from: f */
    public static C3659C m17965f() {
        return f16400a;
    }

    @Override // androidx.leanback.widget.AbstractC3744m
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo17966a(C3772y c3772y, C3772y c3772y2) {
        if (c3772y == null) {
            return c3772y2 == null;
        }
        return c3772y2 != null && c3772y.m18852j() == c3772y2.m18852j() && c3772y.f17152f == c3772y2.f17152f && TextUtils.equals(c3772y.m18861s(), c3772y2.m18861s()) && TextUtils.equals(c3772y.m18853k(), c3772y2.m18853k()) && c3772y.m18859q() == c3772y2.m18859q() && TextUtils.equals(c3772y.m18858p(), c3772y2.m18858p()) && TextUtils.equals(c3772y.m18856n(), c3772y2.m18856n()) && c3772y.m18857o() == c3772y2.m18857o() && c3772y.m18854l() == c3772y2.m18854l();
    }

    @Override // androidx.leanback.widget.AbstractC3744m
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean mo17967b(C3772y c3772y, C3772y c3772y2) {
        if (c3772y == null) {
            return c3772y2 == null;
        }
        return c3772y2 != null && c3772y.m18527b() == c3772y2.m18527b();
    }
}
