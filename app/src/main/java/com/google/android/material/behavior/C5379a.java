package com.google.android.material.behavior;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;

/* JADX INFO: renamed from: com.google.android.material.behavior.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5379a extends AbstractC5382d {
    C5379a() {
    }

    @Override // com.google.android.material.behavior.AbstractC5382d
    /* JADX INFO: renamed from: a */
    int mo26262a(View view, ViewGroup.MarginLayoutParams marginLayoutParams) {
        return view.getMeasuredHeight() + marginLayoutParams.bottomMargin;
    }

    @Override // com.google.android.material.behavior.AbstractC5382d
    /* JADX INFO: renamed from: b */
    int mo26263b() {
        return 0;
    }

    @Override // com.google.android.material.behavior.AbstractC5382d
    /* JADX INFO: renamed from: c */
    int mo26264c() {
        return 1;
    }

    @Override // com.google.android.material.behavior.AbstractC5382d
    /* JADX INFO: renamed from: d */
    ViewPropertyAnimator mo26265d(View view, int i8) {
        return view.animate().translationY(i8);
    }

    @Override // com.google.android.material.behavior.AbstractC5382d
    /* JADX INFO: renamed from: e */
    void mo26266e(View view, int i8) {
        view.setTranslationY(i8);
    }
}
