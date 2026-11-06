package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import p404r4.C7136d;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class FabTransformationScrimBehavior extends ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: b */
    private final C7136d f24124b;

    /* JADX INFO: renamed from: c */
    private final C7136d f24125c;

    public FabTransformationScrimBehavior() {
        this.f24124b = new C7136d(75L, 150L);
        this.f24125c = new C7136d(0L, 150L);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: D */
    public boolean mo15760D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        return super.mo15760D(coordinatorLayout, view, motionEvent);
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: e */
    public boolean mo15765e(CoordinatorLayout coordinatorLayout, View view, View view2) {
        return false;
    }

    public FabTransformationScrimBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24124b = new C7136d(75L, 150L);
        this.f24125c = new C7136d(0L, 150L);
    }
}
