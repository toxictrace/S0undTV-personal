package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;

/* JADX INFO: renamed from: androidx.cardview.widget.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C3431a implements InterfaceC3433c {
    C3431a() {
    }

    /* JADX INFO: renamed from: o */
    private C3434d m15560o(InterfaceC3432b interfaceC3432b) {
        return (C3434d) interfaceC3432b.mo15557d();
    }

    @Override // androidx.cardview.widget.InterfaceC3433c
    /* JADX INFO: renamed from: a */
    public void mo15561a(InterfaceC3432b interfaceC3432b, Context context, ColorStateList colorStateList, float f9, float f10, float f11) {
        interfaceC3432b.mo15554a(new C3434d(colorStateList, f9));
        View viewMo15558e = interfaceC3432b.mo15558e();
        viewMo15558e.setClipToOutline(true);
        viewMo15558e.setElevation(f10);
        mo15574n(interfaceC3432b, f11);
    }

    @Override // androidx.cardview.widget.InterfaceC3433c
    /* JADX INFO: renamed from: b */
    public void mo15562b(InterfaceC3432b interfaceC3432b, float f9) {
        m15560o(interfaceC3432b).m15584h(f9);
    }

    @Override // androidx.cardview.widget.InterfaceC3433c
    /* JADX INFO: renamed from: c */
    public float mo15563c(InterfaceC3432b interfaceC3432b) {
        return interfaceC3432b.mo15558e().getElevation();
    }

    @Override // androidx.cardview.widget.InterfaceC3433c
    /* JADX INFO: renamed from: d */
    public float mo15564d(InterfaceC3432b interfaceC3432b) {
        return m15560o(interfaceC3432b).m15581d();
    }

    @Override // androidx.cardview.widget.InterfaceC3433c
    /* JADX INFO: renamed from: e */
    public void mo15565e(InterfaceC3432b interfaceC3432b) {
        mo15574n(interfaceC3432b, mo15567g(interfaceC3432b));
    }

    @Override // androidx.cardview.widget.InterfaceC3433c
    /* JADX INFO: renamed from: f */
    public void mo15566f(InterfaceC3432b interfaceC3432b, float f9) {
        interfaceC3432b.mo15558e().setElevation(f9);
    }

    @Override // androidx.cardview.widget.InterfaceC3433c
    /* JADX INFO: renamed from: g */
    public float mo15567g(InterfaceC3432b interfaceC3432b) {
        return m15560o(interfaceC3432b).m15580c();
    }

    @Override // androidx.cardview.widget.InterfaceC3433c
    /* JADX INFO: renamed from: h */
    public ColorStateList mo15568h(InterfaceC3432b interfaceC3432b) {
        return m15560o(interfaceC3432b).m15579b();
    }

    @Override // androidx.cardview.widget.InterfaceC3433c
    /* JADX INFO: renamed from: j */
    public float mo15570j(InterfaceC3432b interfaceC3432b) {
        return mo15564d(interfaceC3432b) * 2.0f;
    }

    @Override // androidx.cardview.widget.InterfaceC3433c
    /* JADX INFO: renamed from: k */
    public float mo15571k(InterfaceC3432b interfaceC3432b) {
        return mo15564d(interfaceC3432b) * 2.0f;
    }

    @Override // androidx.cardview.widget.InterfaceC3433c
    /* JADX INFO: renamed from: l */
    public void mo15572l(InterfaceC3432b interfaceC3432b) {
        mo15574n(interfaceC3432b, mo15567g(interfaceC3432b));
    }

    @Override // androidx.cardview.widget.InterfaceC3433c
    /* JADX INFO: renamed from: m */
    public void mo15573m(InterfaceC3432b interfaceC3432b, ColorStateList colorStateList) {
        m15560o(interfaceC3432b).m15582f(colorStateList);
    }

    @Override // androidx.cardview.widget.InterfaceC3433c
    /* JADX INFO: renamed from: n */
    public void mo15574n(InterfaceC3432b interfaceC3432b, float f9) {
        m15560o(interfaceC3432b).m15583g(f9, interfaceC3432b.mo15556c(), interfaceC3432b.mo15555b());
        m15575p(interfaceC3432b);
    }

    /* JADX INFO: renamed from: p */
    public void m15575p(InterfaceC3432b interfaceC3432b) {
        if (!interfaceC3432b.mo15556c()) {
            interfaceC3432b.mo15559f(0, 0, 0, 0);
            return;
        }
        float fMo15567g = mo15567g(interfaceC3432b);
        float fMo15564d = mo15564d(interfaceC3432b);
        int iCeil = (int) Math.ceil(AbstractC3435e.m15585a(fMo15567g, fMo15564d, interfaceC3432b.mo15555b()));
        int iCeil2 = (int) Math.ceil(AbstractC3435e.m15586b(fMo15567g, fMo15564d, interfaceC3432b.mo15555b()));
        interfaceC3432b.mo15559f(iCeil, iCeil2, iCeil, iCeil2);
    }

    @Override // androidx.cardview.widget.InterfaceC3433c
    /* JADX INFO: renamed from: i */
    public void mo15569i() {
    }
}
