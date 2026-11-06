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
import com.google.android.material.button.MaterialButton;
import java.util.List;
import p395q4.AbstractC6960j;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ExtendedFloatingActionButton extends MaterialButton {

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    protected static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends CoordinatorLayout.AbstractC3457b {

        /* JADX INFO: renamed from: a */
        private boolean f23576a;

        /* JADX INFO: renamed from: b */
        private boolean f23577b;

        public ExtendedFloatingActionButtonBehavior() {
            this.f23576a = false;
            this.f23577b = true;
        }

        /* JADX INFO: renamed from: F */
        private static boolean m27011F(View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C3460e) {
                return ((CoordinatorLayout.C3460e) layoutParams).m15794e() instanceof BottomSheetBehavior;
            }
            return false;
        }

        /* JADX INFO: renamed from: I */
        private boolean m27012I(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            throw null;
        }

        /* JADX INFO: renamed from: J */
        private boolean m27013J(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (m27012I(view, extendedFloatingActionButton)) {
                throw null;
            }
            return false;
        }

        /* JADX INFO: renamed from: E */
        public boolean m27014E(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, Rect rect) {
            return super.mo15762b(coordinatorLayout, extendedFloatingActionButton, rect);
        }

        /* JADX INFO: renamed from: G */
        public boolean m27015G(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, View view) {
            if (!m27011F(view)) {
                return false;
            }
            m27013J(view, extendedFloatingActionButton);
            return false;
        }

        /* JADX INFO: renamed from: H */
        public boolean m27016H(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, int i8) {
            List listM15751q = coordinatorLayout.m15751q(extendedFloatingActionButton);
            int size = listM15751q.size();
            for (int i9 = 0; i9 < size; i9++) {
                View view = (View) listM15751q.get(i9);
                if (m27011F(view) && m27013J(view, extendedFloatingActionButton)) {
                    break;
                }
            }
            coordinatorLayout.m15740G(extendedFloatingActionButton, i8);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
        /* JADX INFO: renamed from: b */
        public /* bridge */ /* synthetic */ boolean mo15762b(CoordinatorLayout coordinatorLayout, View view, Rect rect) {
            AbstractC3307b.m14783a(view);
            return m27014E(coordinatorLayout, null, rect);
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
            return m27015G(coordinatorLayout, null, view2);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
        /* JADX INFO: renamed from: l */
        public /* bridge */ /* synthetic */ boolean mo15772l(CoordinatorLayout coordinatorLayout, View view, int i8) {
            AbstractC3307b.m14783a(view);
            return m27016H(coordinatorLayout, null, i8);
        }

        public ExtendedFloatingActionButtonBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6960j.f30362O0);
            this.f23576a = typedArrayObtainStyledAttributes.getBoolean(AbstractC6960j.f30368P0, false);
            this.f23577b = typedArrayObtainStyledAttributes.getBoolean(AbstractC6960j.f30374Q0, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
