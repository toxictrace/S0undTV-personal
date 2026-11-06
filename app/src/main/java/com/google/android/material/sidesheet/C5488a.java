package com.google.android.material.sidesheet;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: renamed from: com.google.android.material.sidesheet.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5488a extends AbstractC5490c {

    /* JADX INFO: renamed from: a */
    final SideSheetBehavior f23800a;

    C5488a(SideSheetBehavior sideSheetBehavior) {
        this.f23800a = sideSheetBehavior;
    }

    @Override // com.google.android.material.sidesheet.AbstractC5490c
    /* JADX INFO: renamed from: a */
    int mo27314a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.leftMargin;
    }

    @Override // com.google.android.material.sidesheet.AbstractC5490c
    /* JADX INFO: renamed from: b */
    float mo27315b(int i8) {
        float fMo27317d = mo27317d();
        return (i8 - fMo27317d) / (mo27316c() - fMo27317d);
    }

    @Override // com.google.android.material.sidesheet.AbstractC5490c
    /* JADX INFO: renamed from: c */
    int mo27316c() {
        return Math.max(0, this.f23800a.m27301f0() + this.f23800a.m27299d0());
    }

    @Override // com.google.android.material.sidesheet.AbstractC5490c
    /* JADX INFO: renamed from: d */
    int mo27317d() {
        return (-this.f23800a.m27294Y()) - this.f23800a.m27299d0();
    }

    @Override // com.google.android.material.sidesheet.AbstractC5490c
    /* JADX INFO: renamed from: e */
    int mo27318e() {
        return this.f23800a.m27299d0();
    }

    @Override // com.google.android.material.sidesheet.AbstractC5490c
    /* JADX INFO: renamed from: f */
    int mo27319f() {
        return -this.f23800a.m27294Y();
    }

    @Override // com.google.android.material.sidesheet.AbstractC5490c
    /* JADX INFO: renamed from: g */
    int mo27320g(View view) {
        return view.getRight() + this.f23800a.m27299d0();
    }

    @Override // com.google.android.material.sidesheet.AbstractC5490c
    /* JADX INFO: renamed from: h */
    public int mo27321h(CoordinatorLayout coordinatorLayout) {
        return coordinatorLayout.getLeft();
    }

    @Override // com.google.android.material.sidesheet.AbstractC5490c
    /* JADX INFO: renamed from: i */
    int mo27322i() {
        return 1;
    }

    @Override // com.google.android.material.sidesheet.AbstractC5490c
    /* JADX INFO: renamed from: j */
    boolean mo27323j(float f9) {
        return f9 > 0.0f;
    }

    @Override // com.google.android.material.sidesheet.AbstractC5490c
    /* JADX INFO: renamed from: k */
    boolean mo27324k(View view) {
        return view.getRight() < (mo27316c() - mo27317d()) / 2;
    }

    @Override // com.google.android.material.sidesheet.AbstractC5490c
    /* JADX INFO: renamed from: l */
    boolean mo27325l(float f9, float f10) {
        return AbstractC5491d.m27328a(f9, f10) && Math.abs(f9) > ((float) this.f23800a.m27303h0());
    }

    @Override // com.google.android.material.sidesheet.AbstractC5490c
    /* JADX INFO: renamed from: m */
    boolean mo27326m(View view, float f9) {
        return Math.abs(((float) view.getLeft()) + (f9 * this.f23800a.m27297b0())) > this.f23800a.m27298c0();
    }

    @Override // com.google.android.material.sidesheet.AbstractC5490c
    /* JADX INFO: renamed from: n */
    void mo27327n(ViewGroup.MarginLayoutParams marginLayoutParams, int i8, int i9) {
        if (i8 <= this.f23800a.m27302g0()) {
            marginLayoutParams.leftMargin = i9;
        }
    }
}
