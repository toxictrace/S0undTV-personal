package com.google.android.material.floatingactionbutton;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.support.v4.media.session.AbstractC3307b;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.AbstractC5484o;
import java.util.List;
import p005A4.InterfaceC0022a;
import p059G4.InterfaceC0726p;
import p395q4.AbstractC6960j;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class FloatingActionButton extends AbstractC5484o implements InterfaceC0022a, InterfaceC0726p {

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* JADX INFO: renamed from: E */
        public /* bridge */ /* synthetic */ boolean mo27021E(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, Rect rect) {
            return super.mo27021E(coordinatorLayout, floatingActionButton, rect);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* JADX INFO: renamed from: I */
        public /* bridge */ /* synthetic */ boolean mo27022I(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            return super.mo27022I(coordinatorLayout, floatingActionButton, view);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* JADX INFO: renamed from: J */
        public /* bridge */ /* synthetic */ boolean mo27023J(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i8) {
            return super.mo27023J(coordinatorLayout, floatingActionButton, i8);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
        /* JADX INFO: renamed from: g */
        public /* bridge */ /* synthetic */ void mo15767g(CoordinatorLayout.C3460e c3460e) {
            super.mo15767g(c3460e);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    protected static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.AbstractC3457b {

        /* JADX INFO: renamed from: a */
        private boolean f23578a;

        public BaseBehavior() {
            this.f23578a = true;
        }

        /* JADX INFO: renamed from: F */
        private boolean m27017F(View view, FloatingActionButton floatingActionButton) {
            throw null;
        }

        /* JADX INFO: renamed from: G */
        private static boolean m27018G(View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C3460e) {
                return ((CoordinatorLayout.C3460e) layoutParams).m15794e() instanceof BottomSheetBehavior;
            }
            return false;
        }

        /* JADX INFO: renamed from: H */
        private void m27019H(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton) {
            throw null;
        }

        /* JADX INFO: renamed from: K */
        private boolean m27020K(View view, FloatingActionButton floatingActionButton) {
            if (m27017F(view, floatingActionButton)) {
                return false;
            }
            throw null;
        }

        /* JADX INFO: renamed from: E */
        public boolean mo27021E(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, Rect rect) {
            throw null;
        }

        /* JADX INFO: renamed from: I */
        public boolean mo27022I(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            if (!m27018G(view)) {
                return false;
            }
            m27020K(view, floatingActionButton);
            return false;
        }

        /* JADX INFO: renamed from: J */
        public boolean mo27023J(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i8) {
            List listM15751q = coordinatorLayout.m15751q(floatingActionButton);
            int size = listM15751q.size();
            for (int i9 = 0; i9 < size; i9++) {
                View view = (View) listM15751q.get(i9);
                if (m27018G(view) && m27020K(view, floatingActionButton)) {
                    break;
                }
            }
            coordinatorLayout.m15740G(floatingActionButton, i8);
            m27019H(coordinatorLayout, floatingActionButton);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
        /* JADX INFO: renamed from: b */
        public /* bridge */ /* synthetic */ boolean mo15762b(CoordinatorLayout coordinatorLayout, View view, Rect rect) {
            AbstractC3307b.m14783a(view);
            return mo27021E(coordinatorLayout, null, rect);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
        /* JADX INFO: renamed from: g */
        public void mo15767g(CoordinatorLayout.C3460e c3460e) {
            if (c3460e.f14983h == 0) {
                c3460e.f14983h = 80;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
        /* JADX INFO: renamed from: h */
        public /* bridge */ /* synthetic */ boolean mo15768h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            AbstractC3307b.m14783a(view);
            return mo27022I(coordinatorLayout, null, view2);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
        /* JADX INFO: renamed from: l */
        public /* bridge */ /* synthetic */ boolean mo15772l(CoordinatorLayout coordinatorLayout, View view, int i8) {
            AbstractC3307b.m14783a(view);
            return mo27023J(coordinatorLayout, null, i8);
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6960j.f30386S0);
            this.f23578a = typedArrayObtainStyledAttributes.getBoolean(AbstractC6960j.f30392T0, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
