package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.transition.N */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4149N extends AbstractC4160k {

    /* JADX INFO: renamed from: a0 */
    private static final String[] f19352a0 = {"android:visibility:visibility", "android:visibility:parent"};

    /* JADX INFO: renamed from: Z */
    private int f19353Z = 3;

    /* JADX INFO: renamed from: androidx.transition.N$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a extends AnimatorListenerAdapter implements AbstractC4160k.f {

        /* JADX INFO: renamed from: a */
        private final View f19354a;

        /* JADX INFO: renamed from: b */
        private final int f19355b;

        /* JADX INFO: renamed from: c */
        private final ViewGroup f19356c;

        /* JADX INFO: renamed from: d */
        private final boolean f19357d;

        /* JADX INFO: renamed from: e */
        private boolean f19358e;

        /* JADX INFO: renamed from: f */
        boolean f19359f = false;

        a(View view, int i8, boolean z8) {
            this.f19354a = view;
            this.f19355b = i8;
            this.f19356c = (ViewGroup) view.getParent();
            this.f19357d = z8;
            m21759i(true);
        }

        /* JADX INFO: renamed from: h */
        private void m21758h() {
            if (!this.f19359f) {
                AbstractC4136A.m21717f(this.f19354a, this.f19355b);
                ViewGroup viewGroup = this.f19356c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            m21759i(false);
        }

        /* JADX INFO: renamed from: i */
        private void m21759i(boolean z8) {
            ViewGroup viewGroup;
            if (!this.f19357d || this.f19358e == z8 || (viewGroup = this.f19356c) == null) {
                return;
            }
            this.f19358e = z8;
            AbstractC4175z.m21875b(viewGroup, z8);
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: b */
        public void mo21761b(AbstractC4160k abstractC4160k) {
            m21759i(false);
            if (this.f19359f) {
                return;
            }
            AbstractC4136A.m21717f(this.f19354a, this.f19355b);
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void mo21762c(AbstractC4160k abstractC4160k, boolean z8) {
            AbstractC4161l.m21847a(this, abstractC4160k, z8);
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: d */
        public void mo21763d(AbstractC4160k abstractC4160k) {
            abstractC4160k.mo21820X(this);
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: f */
        public /* synthetic */ void mo21765f(AbstractC4160k abstractC4160k, boolean z8) {
            AbstractC4161l.m21848b(this, abstractC4160k, z8);
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: g */
        public void mo21766g(AbstractC4160k abstractC4160k) {
            m21759i(true);
            if (this.f19359f) {
                return;
            }
            AbstractC4136A.m21717f(this.f19354a, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f19359f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m21758h();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z8) {
            if (z8) {
                return;
            }
            m21758h();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z8) {
            if (z8) {
                AbstractC4136A.m21717f(this.f19354a, 0);
                ViewGroup viewGroup = this.f19356c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: a */
        public void mo21760a(AbstractC4160k abstractC4160k) {
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: e */
        public void mo21764e(AbstractC4160k abstractC4160k) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: androidx.transition.N$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class b extends AnimatorListenerAdapter implements AbstractC4160k.f {

        /* JADX INFO: renamed from: a */
        private final ViewGroup f19360a;

        /* JADX INFO: renamed from: b */
        private final View f19361b;

        /* JADX INFO: renamed from: c */
        private final View f19362c;

        /* JADX INFO: renamed from: d */
        private boolean f19363d = true;

        b(ViewGroup viewGroup, View view, View view2) {
            this.f19360a = viewGroup;
            this.f19361b = view;
            this.f19362c = view2;
        }

        /* JADX INFO: renamed from: h */
        private void m21767h() {
            this.f19362c.setTag(AbstractC4157h.f19425a, null);
            this.f19360a.getOverlay().remove(this.f19361b);
            this.f19363d = false;
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void mo21762c(AbstractC4160k abstractC4160k, boolean z8) {
            AbstractC4161l.m21847a(this, abstractC4160k, z8);
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: d */
        public void mo21763d(AbstractC4160k abstractC4160k) {
            abstractC4160k.mo21820X(this);
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: e */
        public void mo21764e(AbstractC4160k abstractC4160k) {
            if (this.f19363d) {
                m21767h();
            }
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: f */
        public /* synthetic */ void mo21765f(AbstractC4160k abstractC4160k, boolean z8) {
            AbstractC4161l.m21848b(this, abstractC4160k, z8);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m21767h();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f19360a.getOverlay().remove(this.f19361b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.f19361b.getParent() == null) {
                this.f19360a.getOverlay().add(this.f19361b);
            } else {
                AbstractC4149N.this.cancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z8) {
            if (z8) {
                this.f19362c.setTag(AbstractC4157h.f19425a, this.f19361b);
                this.f19360a.getOverlay().add(this.f19361b);
                this.f19363d = true;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z8) {
            if (z8) {
                return;
            }
            m21767h();
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: a */
        public void mo21760a(AbstractC4160k abstractC4160k) {
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: b */
        public void mo21761b(AbstractC4160k abstractC4160k) {
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: g */
        public void mo21766g(AbstractC4160k abstractC4160k) {
        }
    }

    /* JADX INFO: renamed from: androidx.transition.N$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c {

        /* JADX INFO: renamed from: a */
        boolean f19365a;

        /* JADX INFO: renamed from: b */
        boolean f19366b;

        /* JADX INFO: renamed from: c */
        int f19367c;

        /* JADX INFO: renamed from: d */
        int f19368d;

        /* JADX INFO: renamed from: e */
        ViewGroup f19369e;

        /* JADX INFO: renamed from: f */
        ViewGroup f19370f;

        c() {
        }
    }

    /* JADX INFO: renamed from: k0 */
    private void m21746k0(C4173x c4173x) {
        c4173x.f19498a.put("android:visibility:visibility", Integer.valueOf(c4173x.f19499b.getVisibility()));
        c4173x.f19498a.put("android:visibility:parent", c4173x.f19499b.getParent());
        int[] iArr = new int[2];
        c4173x.f19499b.getLocationOnScreen(iArr);
        c4173x.f19498a.put("android:visibility:screenLocation", iArr);
    }

    /* JADX INFO: renamed from: l0 */
    private c m21747l0(C4173x c4173x, C4173x c4173x2) {
        c cVar = new c();
        cVar.f19365a = false;
        cVar.f19366b = false;
        if (c4173x == null || !c4173x.f19498a.containsKey("android:visibility:visibility")) {
            cVar.f19367c = -1;
            cVar.f19369e = null;
        } else {
            cVar.f19367c = ((Integer) c4173x.f19498a.get("android:visibility:visibility")).intValue();
            cVar.f19369e = (ViewGroup) c4173x.f19498a.get("android:visibility:parent");
        }
        if (c4173x2 == null || !c4173x2.f19498a.containsKey("android:visibility:visibility")) {
            cVar.f19368d = -1;
            cVar.f19370f = null;
        } else {
            cVar.f19368d = ((Integer) c4173x2.f19498a.get("android:visibility:visibility")).intValue();
            cVar.f19370f = (ViewGroup) c4173x2.f19498a.get("android:visibility:parent");
        }
        if (c4173x != null && c4173x2 != null) {
            int i8 = cVar.f19367c;
            int i9 = cVar.f19368d;
            if (i8 != i9 || cVar.f19369e != cVar.f19370f) {
                if (i8 != i9) {
                    if (i8 == 0) {
                        cVar.f19366b = false;
                        cVar.f19365a = true;
                        return cVar;
                    }
                    if (i9 == 0) {
                        cVar.f19366b = true;
                        cVar.f19365a = true;
                        return cVar;
                    }
                } else {
                    if (cVar.f19370f == null) {
                        cVar.f19366b = false;
                        cVar.f19365a = true;
                        return cVar;
                    }
                    if (cVar.f19369e == null) {
                        cVar.f19366b = true;
                        cVar.f19365a = true;
                        return cVar;
                    }
                }
            }
        } else {
            if (c4173x == null && cVar.f19368d == 0) {
                cVar.f19366b = true;
                cVar.f19365a = true;
                return cVar;
            }
            if (c4173x2 == null && cVar.f19367c == 0) {
                cVar.f19366b = false;
                cVar.f19365a = true;
            }
        }
        return cVar;
    }

    @Override // androidx.transition.AbstractC4160k
    /* JADX INFO: renamed from: J */
    public String[] mo21748J() {
        return f19352a0;
    }

    @Override // androidx.transition.AbstractC4160k
    /* JADX INFO: renamed from: L */
    public boolean mo21749L(C4173x c4173x, C4173x c4173x2) {
        if (c4173x == null && c4173x2 == null) {
            return false;
        }
        if (c4173x != null && c4173x2 != null && c4173x2.f19498a.containsKey("android:visibility:visibility") != c4173x.f19498a.containsKey("android:visibility:visibility")) {
            return false;
        }
        c cVarM21747l0 = m21747l0(c4173x, c4173x2);
        return cVarM21747l0.f19365a && (cVarM21747l0.f19367c == 0 || cVarM21747l0.f19368d == 0);
    }

    @Override // androidx.transition.AbstractC4160k
    /* JADX INFO: renamed from: g */
    public void mo21750g(C4173x c4173x) {
        m21746k0(c4173x);
    }

    @Override // androidx.transition.AbstractC4160k
    /* JADX INFO: renamed from: j */
    public void mo21751j(C4173x c4173x) {
        m21746k0(c4173x);
    }

    /* JADX INFO: renamed from: m0 */
    public abstract Animator mo21752m0(ViewGroup viewGroup, View view, C4173x c4173x, C4173x c4173x2);

    /* JADX INFO: renamed from: n0 */
    public Animator m21753n0(ViewGroup viewGroup, C4173x c4173x, int i8, C4173x c4173x2, int i9) {
        if ((this.f19353Z & 1) != 1 || c4173x2 == null) {
            return null;
        }
        if (c4173x == null) {
            View view = (View) c4173x2.f19499b.getParent();
            if (m21747l0(m21844y(view, false), m21815K(view, false)).f19365a) {
                return null;
            }
        }
        return mo21752m0(viewGroup, c4173x2.f19499b, c4173x, c4173x2);
    }

    /* JADX INFO: renamed from: o0 */
    public abstract Animator mo21754o0(ViewGroup viewGroup, View view, C4173x c4173x, C4173x c4173x2);

    /* JADX WARN: Code duplicated, block: B:23:0x0036  */
    /* JADX INFO: renamed from: p0 */
    public Animator m21755p0(ViewGroup viewGroup, C4173x c4173x, int i8, C4173x c4173x2, int i9) {
        View view;
        boolean z8;
        View view2;
        boolean z9;
        if ((this.f19353Z & 2) != 2 || c4173x == null) {
            return null;
        }
        View view3 = c4173x.f19499b;
        View viewM21870a = c4173x2 != null ? c4173x2.f19499b : null;
        View view4 = (View) view3.getTag(AbstractC4157h.f19425a);
        if (view4 != null) {
            view2 = null;
            z9 = true;
        } else {
            if (viewM21870a == null || viewM21870a.getParent() == null) {
                if (viewM21870a != null) {
                    view = null;
                    z8 = false;
                } else {
                    viewM21870a = null;
                    view = null;
                    z8 = true;
                }
            } else if (i9 == 4 || view3 == viewM21870a) {
                view = viewM21870a;
                z8 = false;
                viewM21870a = null;
            } else {
                viewM21870a = null;
                view = null;
                z8 = true;
            }
            if (z8) {
                if (view3.getParent() != null) {
                    if (view3.getParent() instanceof View) {
                        View view5 = (View) view3.getParent();
                        if (m21747l0(m21815K(view5, true), m21844y(view5, true)).f19365a) {
                            int id = view5.getId();
                            if (view5.getParent() != null || id == -1 || viewGroup.findViewById(id) == null || !this.f19443J) {
                            }
                        } else {
                            viewM21870a = AbstractC4172w.m21870a(viewGroup, view3, view5);
                        }
                    }
                    View view6 = view;
                    view4 = viewM21870a;
                    view2 = view6;
                    z9 = false;
                }
                view2 = view;
                z9 = false;
                view4 = view3;
            } else {
                View view7 = view;
                view4 = viewM21870a;
                view2 = view7;
                z9 = false;
            }
        }
        if (view4 == null) {
            if (view2 == null) {
                return null;
            }
            int visibility = view2.getVisibility();
            AbstractC4136A.m21717f(view2, 0);
            Animator animatorMo21754o0 = mo21754o0(viewGroup, view2, c4173x, c4173x2);
            if (animatorMo21754o0 == null) {
                AbstractC4136A.m21717f(view2, visibility);
                return animatorMo21754o0;
            }
            a aVar = new a(view2, i9, true);
            animatorMo21754o0.addListener(aVar);
            m21809C().mo21823a(aVar);
            return animatorMo21754o0;
        }
        if (!z9) {
            int[] iArr = (int[]) c4173x.f19498a.get("android:visibility:screenLocation");
            int i10 = iArr[0];
            int i11 = iArr[1];
            int[] iArr2 = new int[2];
            viewGroup.getLocationOnScreen(iArr2);
            view4.offsetLeftAndRight((i10 - iArr2[0]) - view4.getLeft());
            view4.offsetTopAndBottom((i11 - iArr2[1]) - view4.getTop());
            viewGroup.getOverlay().add(view4);
        }
        Animator animatorMo21754o1 = mo21754o0(viewGroup, view4, c4173x, c4173x2);
        if (!z9) {
            if (animatorMo21754o1 == null) {
                viewGroup.getOverlay().remove(view4);
                return animatorMo21754o1;
            }
            view3.setTag(AbstractC4157h.f19425a, view4);
            b bVar = new b(viewGroup, view4, view3);
            animatorMo21754o1.addListener(bVar);
            animatorMo21754o1.addPauseListener(bVar);
            m21809C().mo21823a(bVar);
        }
        return animatorMo21754o1;
    }

    @Override // androidx.transition.AbstractC4160k
    /* JADX INFO: renamed from: q */
    public Animator mo21756q(ViewGroup viewGroup, C4173x c4173x, C4173x c4173x2) {
        c cVarM21747l0 = m21747l0(c4173x, c4173x2);
        if (!cVarM21747l0.f19365a) {
            return null;
        }
        if (cVarM21747l0.f19369e == null && cVarM21747l0.f19370f == null) {
            return null;
        }
        return cVarM21747l0.f19366b ? m21753n0(viewGroup, c4173x, cVarM21747l0.f19367c, c4173x2, cVarM21747l0.f19368d) : m21755p0(viewGroup, c4173x, cVarM21747l0.f19367c, c4173x2, cVarM21747l0.f19368d);
    }

    /* JADX INFO: renamed from: q0 */
    public void m21757q0(int i8) {
        if ((i8 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.f19353Z = i8;
    }
}
