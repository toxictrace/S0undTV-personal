package com.google.android.material.bottomappbar;

import android.content.Context;
import android.graphics.Rect;
import android.support.v4.media.session.AbstractC3307b;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import java.lang.ref.WeakReference;
import p395q4.AbstractC6951a;
import p395q4.AbstractC6959i;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class BottomAppBar extends Toolbar {

    /* JADX INFO: renamed from: j0 */
    private static final int f23036j0 = AbstractC6959i.f30259g;

    /* JADX INFO: renamed from: k0 */
    private static final int f23037k0 = AbstractC6951a.f30091v;

    /* JADX INFO: renamed from: l0 */
    private static final int f23038l0 = AbstractC6951a.f30061C;

    /* JADX INFO: renamed from: O */
    static /* synthetic */ void m26267O(BottomAppBar bottomAppBar) {
        throw null;
    }

    /* JADX INFO: renamed from: P */
    static /* synthetic */ View m26268P(BottomAppBar bottomAppBar) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public static void m26270R(BottomAppBar bottomAppBar, View view) {
        ((CoordinatorLayout.C3460e) view.getLayoutParams()).f14979d = 17;
        throw null;
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* JADX INFO: renamed from: r */
        private final Rect f23039r;

        /* JADX INFO: renamed from: s */
        private WeakReference f23040s;

        /* JADX INFO: renamed from: t */
        private int f23041t;

        /* JADX INFO: renamed from: u */
        private final View.OnLayoutChangeListener f23042u;

        /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$Behavior$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class ViewOnLayoutChangeListenerC5383a implements View.OnLayoutChangeListener {
            ViewOnLayoutChangeListenerC5383a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
                AbstractC3307b.m14783a(Behavior.this.f23040s.get());
                view.removeOnLayoutChangeListener(this);
            }
        }

        public Behavior() {
            this.f23042u = new ViewOnLayoutChangeListenerC5383a();
            this.f23039r = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
        /* JADX INFO: renamed from: A */
        public /* bridge */ /* synthetic */ boolean mo15757A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i8, int i9) {
            AbstractC3307b.m14783a(view);
            return m26273W(coordinatorLayout, null, view2, view3, i8, i9);
        }

        /* JADX INFO: renamed from: V */
        public boolean m26272V(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, int i8) {
            this.f23040s = new WeakReference(bottomAppBar);
            View viewM26268P = BottomAppBar.m26268P(bottomAppBar);
            if (viewM26268P != null && !viewM26268P.isLaidOut()) {
                BottomAppBar.m26270R(bottomAppBar, viewM26268P);
                this.f23041t = ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C3460e) viewM26268P.getLayoutParams())).bottomMargin;
                viewM26268P.addOnLayoutChangeListener(this.f23042u);
                BottomAppBar.m26267O(bottomAppBar);
            }
            coordinatorLayout.m15740G(bottomAppBar, i8);
            return super.mo15772l(coordinatorLayout, bottomAppBar, i8);
        }

        /* JADX INFO: renamed from: W */
        public boolean m26273W(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, View view, View view2, int i8, int i9) {
            throw null;
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
        /* JADX INFO: renamed from: l */
        public /* bridge */ /* synthetic */ boolean mo15772l(CoordinatorLayout coordinatorLayout, View view, int i8) {
            AbstractC3307b.m14783a(view);
            return m26272V(coordinatorLayout, null, i8);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f23042u = new ViewOnLayoutChangeListenerC5383a();
            this.f23039r = new Rect();
        }
    }
}
