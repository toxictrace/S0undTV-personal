package androidx.fragment.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import p126O.AbstractC1770h;

/* JADX INFO: renamed from: androidx.fragment.app.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3597l {

    /* JADX INFO: renamed from: a */
    private final AbstractC3599n f15760a;

    private C3597l(AbstractC3599n abstractC3599n) {
        this.f15760a = abstractC3599n;
    }

    /* JADX INFO: renamed from: b */
    public static C3597l m17279b(AbstractC3599n abstractC3599n) {
        return new C3597l((AbstractC3599n) AbstractC1770h.m8444h(abstractC3599n, "callbacks == null"));
    }

    /* JADX INFO: renamed from: a */
    public void m17280a(ComponentCallbacksC3594i componentCallbacksC3594i) {
        AbstractC3599n abstractC3599n = this.f15760a;
        abstractC3599n.f15766r.m17414l(abstractC3599n, abstractC3599n, componentCallbacksC3594i);
    }

    /* JADX INFO: renamed from: c */
    public void m17281c() {
        this.f15760a.f15766r.m17428w();
    }

    /* JADX INFO: renamed from: d */
    public boolean m17282d(MenuItem menuItem) {
        return this.f15760a.f15766r.m17434z(menuItem);
    }

    /* JADX INFO: renamed from: e */
    public void m17283e() {
        this.f15760a.f15766r.m17354A();
    }

    /* JADX INFO: renamed from: f */
    public void m17284f() {
        this.f15760a.f15766r.m17357C();
    }

    /* JADX INFO: renamed from: g */
    public void m17285g() {
        this.f15760a.f15766r.m17371L();
    }

    /* JADX INFO: renamed from: h */
    public void m17286h() {
        this.f15760a.f15766r.m17379P();
    }

    /* JADX INFO: renamed from: i */
    public void m17287i() {
        this.f15760a.f15766r.m17381Q();
    }

    /* JADX INFO: renamed from: j */
    public void m17288j() {
        this.f15760a.f15766r.m17384S();
    }

    /* JADX INFO: renamed from: k */
    public boolean m17289k() {
        return this.f15760a.f15766r.m17394Z(true);
    }

    /* JADX INFO: renamed from: l */
    public AbstractC3602q m17290l() {
        return this.f15760a.f15766r;
    }

    /* JADX INFO: renamed from: m */
    public void m17291m() {
        this.f15760a.f15766r.m17385S0();
    }

    /* JADX INFO: renamed from: n */
    public View m17292n(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f15760a.f15766r.m17427v0().onCreateView(view, str, context, attributeSet);
    }
}
