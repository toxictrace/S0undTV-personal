package com.google.android.material.transformation;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: b */
    private final Rect f24120b;

    /* JADX INFO: renamed from: c */
    private final RectF f24121c;

    /* JADX INFO: renamed from: d */
    private final RectF f24122d;

    /* JADX INFO: renamed from: e */
    private final int[] f24123e;

    public FabTransformationBehavior() {
        this.f24120b = new Rect();
        this.f24121c = new RectF();
        this.f24122d = new RectF();
        this.f24123e = new int[2];
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: e */
    public boolean mo15765e(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() != 8) {
            return false;
        }
        throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: g */
    public void mo15767g(CoordinatorLayout.C3460e c3460e) {
        if (c3460e.f14983h == 0) {
            c3460e.f14983h = 80;
        }
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24120b = new Rect();
        this.f24121c = new RectF();
        this.f24122d = new RectF();
        this.f24123e = new int[2];
    }
}
