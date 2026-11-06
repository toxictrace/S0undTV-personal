package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;

/* JADX INFO: renamed from: androidx.transition.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4151b extends AbstractC4160k {

    /* JADX INFO: renamed from: a0 */
    private static final String[] f19371a0 = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* JADX INFO: renamed from: b0 */
    private static final Property f19372b0 = new a(PointF.class, "topLeft");

    /* JADX INFO: renamed from: c0 */
    private static final Property f19373c0 = new b(PointF.class, "bottomRight");

    /* JADX INFO: renamed from: d0 */
    private static final Property f19374d0 = new c(PointF.class, "bottomRight");

    /* JADX INFO: renamed from: e0 */
    private static final Property f19375e0 = new d(PointF.class, "topLeft");

    /* JADX INFO: renamed from: f0 */
    private static final Property f19376f0 = new e(PointF.class, "position");

    /* JADX INFO: renamed from: g0 */
    private static final C4158i f19377g0 = new C4158i();

    /* JADX INFO: renamed from: Z */
    private boolean f19378Z = false;

    /* JADX INFO: renamed from: androidx.transition.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends Property {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(i iVar, PointF pointF) {
            iVar.m21782c(pointF);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends Property {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(i iVar, PointF pointF) {
            iVar.m21781a(pointF);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c extends Property {
        c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            AbstractC4136A.m21715d(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class d extends Property {
        d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            AbstractC4136A.m21715d(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class e extends Property {
        e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            int iRound = Math.round(pointF.x);
            int iRound2 = Math.round(pointF.y);
            AbstractC4136A.m21715d(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ i f19379a;
        private final i mViewBounds;

        f(i iVar) {
            this.f19379a = iVar;
            this.mViewBounds = iVar;
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class g extends AnimatorListenerAdapter implements AbstractC4160k.f {

        /* JADX INFO: renamed from: a */
        private final View f19381a;

        /* JADX INFO: renamed from: b */
        private final Rect f19382b;

        /* JADX INFO: renamed from: c */
        private final boolean f19383c;

        /* JADX INFO: renamed from: d */
        private final Rect f19384d;

        /* JADX INFO: renamed from: e */
        private final boolean f19385e;

        /* JADX INFO: renamed from: f */
        private final int f19386f;

        /* JADX INFO: renamed from: g */
        private final int f19387g;

        /* JADX INFO: renamed from: h */
        private final int f19388h;

        /* JADX INFO: renamed from: i */
        private final int f19389i;

        /* JADX INFO: renamed from: j */
        private final int f19390j;

        /* JADX INFO: renamed from: k */
        private final int f19391k;

        /* JADX INFO: renamed from: l */
        private final int f19392l;

        /* JADX INFO: renamed from: m */
        private final int f19393m;

        /* JADX INFO: renamed from: n */
        private boolean f19394n;

        g(View view, Rect rect, boolean z8, Rect rect2, boolean z9, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f19381a = view;
            this.f19382b = rect;
            this.f19383c = z8;
            this.f19384d = rect2;
            this.f19385e = z9;
            this.f19386f = i8;
            this.f19387g = i9;
            this.f19388h = i10;
            this.f19389i = i11;
            this.f19390j = i12;
            this.f19391k = i13;
            this.f19392l = i14;
            this.f19393m = i15;
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: b */
        public void mo21761b(AbstractC4160k abstractC4160k) {
            this.f19381a.setTag(AbstractC4157h.f19426b, this.f19381a.getClipBounds());
            this.f19381a.setClipBounds(this.f19385e ? null : this.f19384d);
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void mo21762c(AbstractC4160k abstractC4160k, boolean z8) {
            AbstractC4161l.m21847a(this, abstractC4160k, z8);
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: e */
        public void mo21764e(AbstractC4160k abstractC4160k) {
            this.f19394n = true;
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: f */
        public /* synthetic */ void mo21765f(AbstractC4160k abstractC4160k, boolean z8) {
            AbstractC4161l.m21848b(this, abstractC4160k, z8);
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: g */
        public void mo21766g(AbstractC4160k abstractC4160k) {
            Rect rect = (Rect) this.f19381a.getTag(AbstractC4157h.f19426b);
            this.f19381a.setTag(AbstractC4157h.f19426b, null);
            this.f19381a.setClipBounds(rect);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            onAnimationStart(animator, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z8) {
            if (this.f19394n) {
                return;
            }
            Rect rect = null;
            if (z8) {
                if (!this.f19383c) {
                    rect = this.f19382b;
                }
            } else if (!this.f19385e) {
                rect = this.f19384d;
            }
            this.f19381a.setClipBounds(rect);
            if (z8) {
                AbstractC4136A.m21715d(this.f19381a, this.f19386f, this.f19387g, this.f19388h, this.f19389i);
            } else {
                AbstractC4136A.m21715d(this.f19381a, this.f19390j, this.f19391k, this.f19392l, this.f19393m);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z8) {
            int iMax = Math.max(this.f19388h - this.f19386f, this.f19392l - this.f19390j);
            int iMax2 = Math.max(this.f19389i - this.f19387g, this.f19393m - this.f19391k);
            int i8 = z8 ? this.f19390j : this.f19386f;
            int i9 = z8 ? this.f19391k : this.f19387g;
            AbstractC4136A.m21715d(this.f19381a, i8, i9, iMax + i8, iMax2 + i9);
            this.f19381a.setClipBounds(z8 ? this.f19384d : this.f19382b);
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: a */
        public void mo21760a(AbstractC4160k abstractC4160k) {
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: d */
        public void mo21763d(AbstractC4160k abstractC4160k) {
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class h extends AbstractC4168s {

        /* JADX INFO: renamed from: a */
        boolean f19395a = false;

        /* JADX INFO: renamed from: b */
        final ViewGroup f19396b;

        h(ViewGroup viewGroup) {
            this.f19396b = viewGroup;
        }

        @Override // androidx.transition.AbstractC4168s, androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: b */
        public void mo21761b(AbstractC4160k abstractC4160k) {
            AbstractC4175z.m21875b(this.f19396b, false);
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: d */
        public void mo21763d(AbstractC4160k abstractC4160k) {
            if (!this.f19395a) {
                AbstractC4175z.m21875b(this.f19396b, false);
            }
            abstractC4160k.mo21820X(this);
        }

        @Override // androidx.transition.AbstractC4168s, androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: e */
        public void mo21764e(AbstractC4160k abstractC4160k) {
            AbstractC4175z.m21875b(this.f19396b, false);
            this.f19395a = true;
        }

        @Override // androidx.transition.AbstractC4168s, androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: g */
        public void mo21766g(AbstractC4160k abstractC4160k) {
            AbstractC4175z.m21875b(this.f19396b, true);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class i {

        /* JADX INFO: renamed from: a */
        private int f19397a;

        /* JADX INFO: renamed from: b */
        private int f19398b;

        /* JADX INFO: renamed from: c */
        private int f19399c;

        /* JADX INFO: renamed from: d */
        private int f19400d;

        /* JADX INFO: renamed from: e */
        private final View f19401e;

        /* JADX INFO: renamed from: f */
        private int f19402f;

        /* JADX INFO: renamed from: g */
        private int f19403g;

        i(View view) {
            this.f19401e = view;
        }

        /* JADX INFO: renamed from: b */
        private void m21780b() {
            AbstractC4136A.m21715d(this.f19401e, this.f19397a, this.f19398b, this.f19399c, this.f19400d);
            this.f19402f = 0;
            this.f19403g = 0;
        }

        /* JADX INFO: renamed from: a */
        void m21781a(PointF pointF) {
            this.f19399c = Math.round(pointF.x);
            this.f19400d = Math.round(pointF.y);
            int i8 = this.f19403g + 1;
            this.f19403g = i8;
            if (this.f19402f == i8) {
                m21780b();
            }
        }

        /* JADX INFO: renamed from: c */
        void m21782c(PointF pointF) {
            this.f19397a = Math.round(pointF.x);
            this.f19398b = Math.round(pointF.y);
            int i8 = this.f19402f + 1;
            this.f19402f = i8;
            if (i8 == this.f19403g) {
                m21780b();
            }
        }
    }

    /* JADX INFO: renamed from: k0 */
    private void m21769k0(C4173x c4173x) {
        View view = c4173x.f19499b;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        c4173x.f19498a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        c4173x.f19498a.put("android:changeBounds:parent", c4173x.f19499b.getParent());
        if (this.f19378Z) {
            c4173x.f19498a.put("android:changeBounds:clip", view.getClipBounds());
        }
    }

    @Override // androidx.transition.AbstractC4160k
    /* JADX INFO: renamed from: J */
    public String[] mo21748J() {
        return f19371a0;
    }

    @Override // androidx.transition.AbstractC4160k
    /* JADX INFO: renamed from: g */
    public void mo21750g(C4173x c4173x) {
        m21769k0(c4173x);
    }

    @Override // androidx.transition.AbstractC4160k
    /* JADX INFO: renamed from: j */
    public void mo21751j(C4173x c4173x) {
        Rect rect;
        m21769k0(c4173x);
        if (!this.f19378Z || (rect = (Rect) c4173x.f19499b.getTag(AbstractC4157h.f19426b)) == null) {
            return;
        }
        c4173x.f19498a.put("android:changeBounds:clip", rect);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.transition.AbstractC4160k
    /* JADX INFO: renamed from: q */
    public Animator mo21756q(ViewGroup viewGroup, C4173x c4173x, C4173x c4173x2) {
        int i8;
        int i9;
        Rect rect;
        ObjectAnimator objectAnimatorOfObject;
        Animator animatorM21872c;
        if (c4173x == null || c4173x2 == null) {
            return null;
        }
        Map map = c4173x.f19498a;
        Map map2 = c4173x2.f19498a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view = c4173x2.f19499b;
        Rect rect2 = (Rect) c4173x.f19498a.get("android:changeBounds:bounds");
        Rect rect3 = (Rect) c4173x2.f19498a.get("android:changeBounds:bounds");
        int i10 = rect2.left;
        int i11 = rect3.left;
        int i12 = rect2.top;
        int i13 = rect3.top;
        int i14 = rect2.right;
        int i15 = rect3.right;
        int i16 = rect2.bottom;
        int i17 = rect3.bottom;
        int i18 = i14 - i10;
        int i19 = i16 - i12;
        int i20 = i15 - i11;
        int i21 = i17 - i13;
        Rect rect4 = (Rect) c4173x.f19498a.get("android:changeBounds:clip");
        Rect rect5 = (Rect) c4173x2.f19498a.get("android:changeBounds:clip");
        if ((i18 == 0 || i19 == 0) && (i20 == 0 || i21 == 0)) {
            i8 = 0;
        } else {
            i8 = (i10 == i11 && i12 == i13) ? 0 : 1;
            if (i14 != i15 || i16 != i17) {
                i8++;
            }
        }
        if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
            i8++;
        }
        int i22 = i8;
        if (i22 <= 0) {
            return null;
        }
        if (this.f19378Z) {
            AbstractC4136A.m21715d(view, i10, i12, i10 + Math.max(i18, i20), i12 + Math.max(i19, i21));
            ObjectAnimator objectAnimatorM21789a = (i10 == i11 && i12 == i13) ? null : AbstractC4155f.m21789a(view, f19376f0, m21807A().mo21791a(i10, i12, i11, i13));
            boolean z8 = rect4 == null;
            if (z8) {
                i9 = 0;
                rect = new Rect(0, 0, i18, i19);
            } else {
                i9 = 0;
                rect = rect4;
            }
            int i23 = rect5 == null ? 1 : i9;
            Rect rect6 = i23 != 0 ? new Rect(i9, i9, i20, i21) : rect5;
            if (rect.equals(rect6)) {
                objectAnimatorOfObject = null;
            } else {
                view.setClipBounds(rect);
                C4158i c4158i = f19377g0;
                Object[] objArr = new Object[2];
                objArr[i9] = rect;
                objArr[1] = rect6;
                objectAnimatorOfObject = ObjectAnimator.ofObject(view, "clipBounds", c4158i, objArr);
                g gVar = new g(view, rect, z8, rect6, i23, i10, i12, i14, i16, i11, i13, i15, i17);
                objectAnimatorOfObject.addListener(gVar);
                mo21823a(gVar);
            }
            animatorM21872c = AbstractC4172w.m21872c(objectAnimatorM21789a, objectAnimatorOfObject);
        } else {
            AbstractC4136A.m21715d(view, i10, i12, i14, i16);
            if (i22 != 2) {
                animatorM21872c = (i10 == i11 && i12 == i13) ? AbstractC4155f.m21789a(view, f19374d0, m21807A().mo21791a(i14, i16, i15, i17)) : AbstractC4155f.m21789a(view, f19375e0, m21807A().mo21791a(i10, i12, i11, i13));
            } else if (i18 == i20 && i19 == i21) {
                animatorM21872c = AbstractC4155f.m21789a(view, f19376f0, m21807A().mo21791a(i10, i12, i11, i13));
            } else {
                i iVar = new i(view);
                ObjectAnimator objectAnimatorM21789a2 = AbstractC4155f.m21789a(iVar, f19372b0, m21807A().mo21791a(i10, i12, i11, i13));
                ObjectAnimator objectAnimatorM21789a3 = AbstractC4155f.m21789a(iVar, f19373c0, m21807A().mo21791a(i14, i16, i15, i17));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorM21789a2, objectAnimatorM21789a3);
                animatorSet.addListener(new f(iVar));
                animatorM21872c = animatorSet;
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            AbstractC4175z.m21875b(viewGroup4, true);
            m21809C().mo21823a(new h(viewGroup4));
        }
        return animatorM21872c;
    }
}
