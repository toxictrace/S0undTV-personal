package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.AbstractC3307b;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.ref.WeakReference;
import java.util.List;
import p081J.AbstractC1182a;
import p135P.AbstractC1883a0;
import p135P.C1882a;
import p144Q.C2031y;
import p189V.AbstractC2569a;
import p395q4.AbstractC6960j;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AppBarLayout extends LinearLayout {

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    protected static class BaseBehavior<T extends AppBarLayout> extends AbstractC5368a {

        /* JADX INFO: renamed from: k */
        private int f22935k;

        /* JADX INFO: renamed from: l */
        private int f22936l;

        /* JADX INFO: renamed from: m */
        private C5367b f22937m;

        /* JADX INFO: renamed from: n */
        private WeakReference f22938n;

        /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class C5366a extends C1882a {

            /* JADX INFO: renamed from: d */
            final /* synthetic */ CoordinatorLayout f22939d;

            C5366a(AppBarLayout appBarLayout, CoordinatorLayout coordinatorLayout) {
                this.f22939d = coordinatorLayout;
            }

            @Override // p135P.C1882a
            /* JADX INFO: renamed from: g */
            public void mo7233g(View view, C2031y c2031y) {
                super.mo7233g(view, c2031y);
                c2031y.m9575q0(ScrollView.class.getName());
                throw null;
            }

            @Override // p135P.C1882a
            /* JADX INFO: renamed from: j */
            public boolean mo7234j(View view, int i8, Bundle bundle) {
                if (i8 == 4096) {
                    throw null;
                }
                if (i8 != 8192) {
                    return super.mo7234j(view, i8, bundle);
                }
                if (BaseBehavior.this.mo26166L() == 0) {
                    return false;
                }
                if (BaseBehavior.this.m26161U(this.f22939d).canScrollVertically(-1)) {
                    throw null;
                }
                throw null;
            }
        }

        /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        protected static class C5367b extends AbstractC2569a {
            public static final Parcelable.Creator<C5367b> CREATOR = new a();

            /* JADX INFO: renamed from: p */
            boolean f22941p;

            /* JADX INFO: renamed from: q */
            boolean f22942q;

            /* JADX INFO: renamed from: r */
            int f22943r;

            /* JADX INFO: renamed from: s */
            float f22944s;

            /* JADX INFO: renamed from: t */
            boolean f22945t;

            /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$b$a */
            /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
            class a implements Parcelable.ClassLoaderCreator {
                a() {
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public C5367b createFromParcel(Parcel parcel) {
                    return new C5367b(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public C5367b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return new C5367b(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public C5367b[] newArray(int i8) {
                    return new C5367b[i8];
                }
            }

            public C5367b(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f22941p = parcel.readByte() != 0;
                this.f22942q = parcel.readByte() != 0;
                this.f22943r = parcel.readInt();
                this.f22944s = parcel.readFloat();
                this.f22945t = parcel.readByte() != 0;
            }

            @Override // p189V.AbstractC2569a, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i8) {
                super.writeToParcel(parcel, i8);
                parcel.writeByte(this.f22941p ? (byte) 1 : (byte) 0);
                parcel.writeByte(this.f22942q ? (byte) 1 : (byte) 0);
                parcel.writeInt(this.f22943r);
                parcel.writeFloat(this.f22944s);
                parcel.writeByte(this.f22945t ? (byte) 1 : (byte) 0);
            }
        }

        public BaseBehavior() {
        }

        /* JADX INFO: renamed from: S */
        private void m26160S(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            if (AbstractC1883a0.m8965H(coordinatorLayout)) {
                return;
            }
            AbstractC1883a0.m8991d0(coordinatorLayout, new C5366a(appBarLayout, coordinatorLayout));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: U */
        public View m26161U(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = coordinatorLayout.getChildAt(i8);
                if (((CoordinatorLayout.C3460e) childAt.getLayoutParams()).m15794e() instanceof ScrollingViewBehavior) {
                    return childAt;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: j0 */
        private void m26162j0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            throw null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
        /* JADX INFO: renamed from: A */
        public /* bridge */ /* synthetic */ boolean mo15757A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i8, int i9) {
            AbstractC3307b.m14783a(view);
            return mo26179e0(coordinatorLayout, null, view2, view3, i8, i9);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
        /* JADX INFO: renamed from: C */
        public /* bridge */ /* synthetic */ void mo15759C(CoordinatorLayout coordinatorLayout, View view, View view2, int i8) {
            AbstractC3307b.m14783a(view);
            mo26180f0(coordinatorLayout, null, view2, i8);
        }

        @Override // com.google.android.material.appbar.AbstractC5368a
        /* JADX INFO: renamed from: G */
        /* bridge */ /* synthetic */ boolean mo26163G(View view) {
            AbstractC3307b.m14783a(view);
            return m26169T(null);
        }

        @Override // com.google.android.material.appbar.AbstractC5368a
        /* JADX INFO: renamed from: J */
        /* bridge */ /* synthetic */ int mo26164J(View view) {
            AbstractC3307b.m14783a(view);
            return m26170V(null);
        }

        @Override // com.google.android.material.appbar.AbstractC5368a
        /* JADX INFO: renamed from: K */
        /* bridge */ /* synthetic */ int mo26165K(View view) {
            AbstractC3307b.m14783a(view);
            return m26171W(null);
        }

        @Override // com.google.android.material.appbar.AbstractC5368a
        /* JADX INFO: renamed from: L */
        int mo26166L() {
            return mo26187E() + this.f22935k;
        }

        @Override // com.google.android.material.appbar.AbstractC5368a
        /* JADX INFO: renamed from: M */
        /* bridge */ /* synthetic */ void mo26167M(CoordinatorLayout coordinatorLayout, View view) {
            AbstractC3307b.m14783a(view);
            m26172X(coordinatorLayout, null);
        }

        @Override // com.google.android.material.appbar.AbstractC5368a
        /* JADX INFO: renamed from: P */
        /* bridge */ /* synthetic */ int mo26168P(CoordinatorLayout coordinatorLayout, View view, int i8, int i9, int i10) {
            AbstractC3307b.m14783a(view);
            return m26183i0(coordinatorLayout, null, i8, i9, i10);
        }

        /* JADX INFO: renamed from: T */
        boolean m26169T(AppBarLayout appBarLayout) {
            WeakReference weakReference = this.f22938n;
            if (weakReference == null) {
                return true;
            }
            View view = (View) weakReference.get();
            return (view == null || !view.isShown() || view.canScrollVertically(-1)) ? false : true;
        }

        /* JADX INFO: renamed from: V */
        int m26170V(AppBarLayout appBarLayout) {
            throw null;
        }

        /* JADX INFO: renamed from: W */
        int m26171W(AppBarLayout appBarLayout) {
            throw null;
        }

        /* JADX INFO: renamed from: X */
        void m26172X(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            m26162j0(coordinatorLayout, appBarLayout);
            throw null;
        }

        /* JADX INFO: renamed from: Y */
        public boolean mo26173Y(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i8) {
            super.mo15772l(coordinatorLayout, appBarLayout, i8);
            throw null;
        }

        /* JADX INFO: renamed from: Z */
        public boolean mo26174Z(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i8, int i9, int i10, int i11) {
            throw null;
        }

        /* JADX INFO: renamed from: a0 */
        public void mo26175a0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i8, int i9, int[] iArr, int i10) {
            if (i9 != 0 && i9 >= 0) {
                throw null;
            }
            throw null;
        }

        /* JADX INFO: renamed from: b0 */
        public void mo26176b0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i8, int i9, int i10, int i11, int i12, int[] iArr) {
            if (i11 < 0) {
                throw null;
            }
            if (i11 == 0) {
                m26160S(coordinatorLayout, appBarLayout);
            }
        }

        /* JADX INFO: renamed from: c0 */
        public void mo26177c0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            if (parcelable instanceof C5367b) {
                m26181g0((C5367b) parcelable, true);
                super.mo15784x(coordinatorLayout, appBarLayout, this.f22937m.m12162a());
            } else {
                super.mo15784x(coordinatorLayout, appBarLayout, parcelable);
                this.f22937m = null;
            }
        }

        /* JADX INFO: renamed from: d0 */
        public Parcelable mo26178d0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            Parcelable parcelableMo15785y = super.mo15785y(coordinatorLayout, appBarLayout);
            C5367b c5367bM26182h0 = m26182h0(parcelableMo15785y, appBarLayout);
            return c5367bM26182h0 == null ? parcelableMo15785y : c5367bM26182h0;
        }

        /* JADX INFO: renamed from: e0 */
        public boolean mo26179e0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i8, int i9) {
            if ((i8 & 2) != 0) {
                throw null;
            }
            this.f22938n = null;
            this.f22936l = i9;
            return false;
        }

        /* JADX INFO: renamed from: f0 */
        public void mo26180f0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i8) {
            if (this.f22936l == 0 || i8 == 1) {
                m26162j0(coordinatorLayout, appBarLayout);
                throw null;
            }
            this.f22938n = new WeakReference(view);
        }

        /* JADX INFO: renamed from: g0 */
        void m26181g0(C5367b c5367b, boolean z8) {
            if (this.f22937m == null || z8) {
                this.f22937m = c5367b;
            }
        }

        /* JADX INFO: renamed from: h0 */
        C5367b m26182h0(Parcelable parcelable, AppBarLayout appBarLayout) {
            mo26187E();
            throw null;
        }

        /* JADX INFO: renamed from: i0 */
        int m26183i0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i8, int i9, int i10) {
            int iMo26166L = mo26166L();
            if (i9 == 0 || iMo26166L < i9 || iMo26166L > i10) {
                this.f22935k = 0;
            } else if (iMo26166L != AbstractC1182a.m5229b(i8, i9, i10)) {
                throw null;
            }
            m26160S(coordinatorLayout, appBarLayout);
            return 0;
        }

        @Override // com.google.android.material.appbar.AbstractC5370c, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
        /* JADX INFO: renamed from: l */
        public /* bridge */ /* synthetic */ boolean mo15772l(CoordinatorLayout coordinatorLayout, View view, int i8) {
            AbstractC3307b.m14783a(view);
            return mo26173Y(coordinatorLayout, null, i8);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
        /* JADX INFO: renamed from: m */
        public /* bridge */ /* synthetic */ boolean mo15773m(CoordinatorLayout coordinatorLayout, View view, int i8, int i9, int i10, int i11) {
            AbstractC3307b.m14783a(view);
            return mo26174Z(coordinatorLayout, null, i8, i9, i10, i11);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
        /* JADX INFO: renamed from: q */
        public /* bridge */ /* synthetic */ void mo15777q(CoordinatorLayout coordinatorLayout, View view, View view2, int i8, int i9, int[] iArr, int i10) {
            AbstractC3307b.m14783a(view);
            mo26175a0(coordinatorLayout, null, view2, i8, i9, iArr, i10);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
        /* JADX INFO: renamed from: t */
        public /* bridge */ /* synthetic */ void mo15780t(CoordinatorLayout coordinatorLayout, View view, View view2, int i8, int i9, int i10, int i11, int i12, int[] iArr) {
            AbstractC3307b.m14783a(view);
            mo26176b0(coordinatorLayout, null, view2, i8, i9, i10, i11, i12, iArr);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
        /* JADX INFO: renamed from: x */
        public /* bridge */ /* synthetic */ void mo15784x(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
            AbstractC3307b.m14783a(view);
            mo26177c0(coordinatorLayout, null, parcelable);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
        /* JADX INFO: renamed from: y */
        public /* bridge */ /* synthetic */ Parcelable mo15785y(CoordinatorLayout coordinatorLayout, View view) {
            AbstractC3307b.m14783a(view);
            return mo26178d0(coordinatorLayout, null);
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        @Override // com.google.android.material.appbar.AbstractC5368a, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
        /* JADX INFO: renamed from: D */
        public /* bridge */ /* synthetic */ boolean mo15760D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.mo15760D(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.AbstractC5370c
        /* JADX INFO: renamed from: E */
        public /* bridge */ /* synthetic */ int mo26187E() {
            return super.mo26187E();
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: Y */
        public /* bridge */ /* synthetic */ boolean mo26173Y(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i8) {
            return super.mo26173Y(coordinatorLayout, appBarLayout, i8);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: Z */
        public /* bridge */ /* synthetic */ boolean mo26174Z(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i8, int i9, int i10, int i11) {
            return super.mo26174Z(coordinatorLayout, appBarLayout, i8, i9, i10, i11);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: a0 */
        public /* bridge */ /* synthetic */ void mo26175a0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i8, int i9, int[] iArr, int i10) {
            super.mo26175a0(coordinatorLayout, appBarLayout, view, i8, i9, iArr, i10);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: b0 */
        public /* bridge */ /* synthetic */ void mo26176b0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i8, int i9, int i10, int i11, int i12, int[] iArr) {
            super.mo26176b0(coordinatorLayout, appBarLayout, view, i8, i9, i10, i11, i12, iArr);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: c0 */
        public /* bridge */ /* synthetic */ void mo26177c0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            super.mo26177c0(coordinatorLayout, appBarLayout, parcelable);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: d0 */
        public /* bridge */ /* synthetic */ Parcelable mo26178d0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            return super.mo26178d0(coordinatorLayout, appBarLayout);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: e0 */
        public /* bridge */ /* synthetic */ boolean mo26179e0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i8, int i9) {
            return super.mo26179e0(coordinatorLayout, appBarLayout, view, view2, i8, i9);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: f0 */
        public /* bridge */ /* synthetic */ void mo26180f0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i8) {
            super.mo26180f0(coordinatorLayout, appBarLayout, view, i8);
        }

        @Override // com.google.android.material.appbar.AbstractC5368a, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
        /* JADX INFO: renamed from: k */
        public /* bridge */ /* synthetic */ boolean mo15771k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.mo15771k(coordinatorLayout, view, motionEvent);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class ScrollingViewBehavior extends AbstractC5369b {
        public ScrollingViewBehavior() {
        }

        /* JADX INFO: renamed from: P */
        private void m26188P(View view, View view2) {
            CoordinatorLayout.AbstractC3457b abstractC3457bM15794e = ((CoordinatorLayout.C3460e) view2.getLayoutParams()).m15794e();
            if (abstractC3457bM15794e instanceof BaseBehavior) {
                AbstractC1883a0.m8973P(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) abstractC3457bM15794e).f22935k) + m26207K()) - m26206H(view2));
            }
        }

        @Override // com.google.android.material.appbar.AbstractC5369b
        /* JADX INFO: renamed from: G */
        /* bridge */ /* synthetic */ View mo26190G(List list) {
            m26193O(list);
            return null;
        }

        @Override // com.google.android.material.appbar.AbstractC5369b
        /* JADX INFO: renamed from: I */
        float mo26191I(View view) {
            return 0.0f;
        }

        @Override // com.google.android.material.appbar.AbstractC5369b
        /* JADX INFO: renamed from: J */
        int mo26192J(View view) {
            return super.mo26192J(view);
        }

        /* JADX INFO: renamed from: O */
        AppBarLayout m26193O(List list) {
            int size = list.size();
            for (int i8 = 0; i8 < size; i8++) {
            }
            return null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
        /* JADX INFO: renamed from: e */
        public boolean mo15765e(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
        /* JADX INFO: renamed from: h */
        public boolean mo15768h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            m26188P(view, view2);
            m26189Q(view, view2);
            return false;
        }

        @Override // com.google.android.material.appbar.AbstractC5370c, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
        /* JADX INFO: renamed from: l */
        public /* bridge */ /* synthetic */ boolean mo15772l(CoordinatorLayout coordinatorLayout, View view, int i8) {
            return super.mo15772l(coordinatorLayout, view, i8);
        }

        @Override // com.google.android.material.appbar.AbstractC5369b, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
        /* JADX INFO: renamed from: m */
        public /* bridge */ /* synthetic */ boolean mo15773m(CoordinatorLayout coordinatorLayout, View view, int i8, int i9, int i10, int i11) {
            return super.mo15773m(coordinatorLayout, view, i8, i9, i10, i11);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
        /* JADX INFO: renamed from: w */
        public boolean mo15783w(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z8) {
            m26193O(coordinatorLayout.m15751q(view));
            return false;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6960j.f30570t3);
            m26208M(typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC6960j.f30577u3, 0));
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: Q */
        private void m26189Q(View view, View view2) {
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
        /* JADX INFO: renamed from: i */
        public void mo15769i(CoordinatorLayout coordinatorLayout, View view, View view2) {
        }
    }
}
