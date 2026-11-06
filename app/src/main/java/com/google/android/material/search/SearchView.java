package com.google.android.material.search;

import android.content.Context;
import android.support.v4.media.session.AbstractC3307b;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class SearchView extends FrameLayout {

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class Behavior extends CoordinatorLayout.AbstractC3457b {
        public Behavior() {
        }

        /* JADX INFO: renamed from: E */
        public boolean m27252E(CoordinatorLayout coordinatorLayout, SearchView searchView, View view) {
            throw null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
        /* JADX INFO: renamed from: h */
        public /* bridge */ /* synthetic */ boolean mo15768h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            AbstractC3307b.m14783a(view);
            return m27252E(coordinatorLayout, null, view2);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }
}
