package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: renamed from: com.google.android.material.appbar.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5370c extends CoordinatorLayout.AbstractC3457b {

    /* JADX INFO: renamed from: a */
    private C5371d f22967a;

    /* JADX INFO: renamed from: b */
    private int f22968b;

    /* JADX INFO: renamed from: c */
    private int f22969c;

    public AbstractC5370c() {
        this.f22968b = 0;
        this.f22969c = 0;
    }

    /* JADX INFO: renamed from: E */
    public int mo26187E() {
        C5371d c5371d = this.f22967a;
        if (c5371d != null) {
            return c5371d.m26211b();
        }
        return 0;
    }

    /* JADX INFO: renamed from: F */
    protected void mo26205F(CoordinatorLayout coordinatorLayout, View view, int i8) {
        coordinatorLayout.m15740G(view, i8);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: l */
    public boolean mo15772l(CoordinatorLayout coordinatorLayout, View view, int i8) {
        mo26205F(coordinatorLayout, view, i8);
        if (this.f22967a == null) {
            this.f22967a = new C5371d(view);
        }
        this.f22967a.m26212c();
        this.f22967a.m26210a();
        int i9 = this.f22968b;
        if (i9 != 0) {
            this.f22967a.m26214e(i9);
            this.f22968b = 0;
        }
        int i10 = this.f22969c;
        if (i10 == 0) {
            return true;
        }
        this.f22967a.m26213d(i10);
        this.f22969c = 0;
        return true;
    }

    public AbstractC5370c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22968b = 0;
        this.f22969c = 0;
    }
}
