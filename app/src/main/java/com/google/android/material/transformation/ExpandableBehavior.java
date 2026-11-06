package com.google.android.material.transformation;

import android.content.Context;
import android.support.v4.media.session.AbstractC3307b;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.List;
import p005A4.InterfaceC0022a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class ExpandableBehavior extends CoordinatorLayout.AbstractC3457b {

    /* JADX INFO: renamed from: a */
    private int f24119a;

    public ExpandableBehavior() {
        this.f24119a = 0;
    }

    /* JADX INFO: renamed from: E */
    protected InterfaceC0022a m27728E(CoordinatorLayout coordinatorLayout, View view) {
        List listM15751q = coordinatorLayout.m15751q(view);
        int size = listM15751q.size();
        for (int i8 = 0; i8 < size; i8++) {
            View view2 = (View) listM15751q.get(i8);
            if (mo15765e(coordinatorLayout, view, view2)) {
                AbstractC3307b.m14783a(view2);
                return null;
            }
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: e */
    public abstract boolean mo15765e(CoordinatorLayout coordinatorLayout, View view, View view2);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: h */
    public boolean mo15768h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        AbstractC3307b.m14783a(view2);
        throw null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: l */
    public boolean mo15772l(CoordinatorLayout coordinatorLayout, View view, int i8) {
        if (view.isLaidOut()) {
            return false;
        }
        m27728E(coordinatorLayout, view);
        return false;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24119a = 0;
    }
}
