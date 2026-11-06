package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import p135P.AbstractC1883a0;
import p144Q.C2031y;
import p144Q.InterfaceC2006B;
import p198W.C2651c;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.AbstractC3457b {

    /* JADX INFO: renamed from: a */
    C2651c f23019a;

    /* JADX INFO: renamed from: b */
    private boolean f23020b;

    /* JADX INFO: renamed from: c */
    private boolean f23021c;

    /* JADX INFO: renamed from: e */
    private boolean f23023e;

    /* JADX INFO: renamed from: d */
    private float f23022d = 0.0f;

    /* JADX INFO: renamed from: f */
    int f23024f = 2;

    /* JADX INFO: renamed from: g */
    float f23025g = 0.5f;

    /* JADX INFO: renamed from: h */
    float f23026h = 0.0f;

    /* JADX INFO: renamed from: i */
    float f23027i = 0.5f;

    /* JADX INFO: renamed from: j */
    private final C2651c.d f23028j = new C5376a();

    /* JADX INFO: renamed from: com.google.android.material.behavior.SwipeDismissBehavior$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5376a extends C2651c.d {

        /* JADX INFO: renamed from: a */
        private int f23029a;

        /* JADX INFO: renamed from: b */
        private int f23030b = -1;

        C5376a() {
        }

        /* JADX INFO: renamed from: n */
        private boolean m26261n(View view, float f9) {
            if (f9 == 0.0f) {
                return Math.abs(view.getLeft() - this.f23029a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f23025g);
            }
            boolean z8 = view.getLayoutDirection() == 1;
            int i8 = SwipeDismissBehavior.this.f23024f;
            if (i8 == 2) {
                return true;
            }
            if (i8 == 0) {
                if (z8) {
                    return f9 < 0.0f;
                }
                return f9 > 0.0f;
            }
            if (i8 == 1) {
                if (z8) {
                    return f9 > 0.0f;
                }
                if (f9 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        @Override // p198W.C2651c.d
        /* JADX INFO: renamed from: a */
        public int mo12527a(View view, int i8, int i9) {
            int width;
            int width2;
            int width3;
            boolean z8 = view.getLayoutDirection() == 1;
            int i10 = SwipeDismissBehavior.this.f23024f;
            if (i10 == 0) {
                if (z8) {
                    width = this.f23029a - view.getWidth();
                    width2 = this.f23029a;
                } else {
                    width = this.f23029a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i10 != 1) {
                width = this.f23029a - view.getWidth();
                width2 = view.getWidth() + this.f23029a;
            } else if (z8) {
                width = this.f23029a;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.f23029a - view.getWidth();
                width2 = this.f23029a;
            }
            return SwipeDismissBehavior.m26253H(width, i8, width2);
        }

        @Override // p198W.C2651c.d
        /* JADX INFO: renamed from: b */
        public int mo12528b(View view, int i8, int i9) {
            return view.getTop();
        }

        @Override // p198W.C2651c.d
        /* JADX INFO: renamed from: d */
        public int mo12530d(View view) {
            return view.getWidth();
        }

        @Override // p198W.C2651c.d
        /* JADX INFO: renamed from: i */
        public void mo12535i(View view, int i8) {
            this.f23030b = i8;
            this.f23029a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                SwipeDismissBehavior.this.f23021c = true;
                parent.requestDisallowInterceptTouchEvent(true);
                SwipeDismissBehavior.this.f23021c = false;
            }
        }

        @Override // p198W.C2651c.d
        /* JADX INFO: renamed from: j */
        public void mo12536j(int i8) {
            SwipeDismissBehavior.this.getClass();
        }

        @Override // p198W.C2651c.d
        /* JADX INFO: renamed from: k */
        public void mo12537k(View view, int i8, int i9, int i10, int i11) {
            float width = view.getWidth() * SwipeDismissBehavior.this.f23026h;
            float width2 = view.getWidth() * SwipeDismissBehavior.this.f23027i;
            float fAbs = Math.abs(i8 - this.f23029a);
            if (fAbs <= width) {
                view.setAlpha(1.0f);
            } else if (fAbs >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.m26252G(0.0f, 1.0f - SwipeDismissBehavior.m26255J(width, width2, fAbs), 1.0f));
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001d  */
        @Override // p198W.C2651c.d
        /* JADX INFO: renamed from: l */
        public void mo12538l(View view, float f9, float f10) {
            int i8;
            boolean z8;
            this.f23030b = -1;
            int width = view.getWidth();
            if (m26261n(view, f9)) {
                if (f9 >= 0.0f) {
                    int left = view.getLeft();
                    int i9 = this.f23029a;
                    if (left < i9) {
                        i8 = this.f23029a - width;
                    } else {
                        i8 = i9 + width;
                    }
                } else {
                    i8 = this.f23029a - width;
                }
                z8 = true;
            } else {
                i8 = this.f23029a;
                z8 = false;
            }
            if (SwipeDismissBehavior.this.f23019a.m12515H(i8, view.getTop())) {
                view.postOnAnimation(new RunnableC5378c(view, z8));
            } else if (z8) {
                SwipeDismissBehavior.this.getClass();
            }
        }

        @Override // p198W.C2651c.d
        /* JADX INFO: renamed from: m */
        public boolean mo12539m(View view, int i8) {
            int i9 = this.f23030b;
            return (i9 == -1 || i9 == i8) && SwipeDismissBehavior.this.mo26257F(view);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.behavior.SwipeDismissBehavior$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5377b implements InterfaceC2006B {
        C5377b() {
        }

        @Override // p144Q.InterfaceC2006B
        /* JADX INFO: renamed from: a */
        public boolean mo4166a(View view, InterfaceC2006B.a aVar) {
            if (!SwipeDismissBehavior.this.mo26257F(view)) {
                return false;
            }
            boolean z8 = view.getLayoutDirection() == 1;
            int i8 = SwipeDismissBehavior.this.f23024f;
            AbstractC1883a0.m8972O(view, (!(i8 == 0 && z8) && (i8 != 1 || z8)) ? view.getWidth() : -view.getWidth());
            view.setAlpha(0.0f);
            SwipeDismissBehavior.this.getClass();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.behavior.SwipeDismissBehavior$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class RunnableC5378c implements Runnable {

        /* JADX INFO: renamed from: n */
        private final View f23033n;

        /* JADX INFO: renamed from: o */
        private final boolean f23034o;

        RunnableC5378c(View view, boolean z8) {
            this.f23033n = view;
            this.f23034o = z8;
        }

        @Override // java.lang.Runnable
        public void run() {
            C2651c c2651c = SwipeDismissBehavior.this.f23019a;
            if (c2651c != null && c2651c.m12521l(true)) {
                this.f23033n.postOnAnimation(this);
            } else if (this.f23034o) {
                SwipeDismissBehavior.this.getClass();
            }
        }
    }

    /* JADX INFO: renamed from: G */
    static float m26252G(float f9, float f10, float f11) {
        return Math.min(Math.max(f9, f10), f11);
    }

    /* JADX INFO: renamed from: H */
    static int m26253H(int i8, int i9, int i10) {
        return Math.min(Math.max(i8, i9), i10);
    }

    /* JADX INFO: renamed from: I */
    private void m26254I(ViewGroup viewGroup) {
        if (this.f23019a == null) {
            this.f23019a = this.f23023e ? C2651c.m12504m(viewGroup, this.f23022d, this.f23028j) : C2651c.m12505n(viewGroup, this.f23028j);
        }
    }

    /* JADX INFO: renamed from: J */
    static float m26255J(float f9, float f10, float f11) {
        return (f11 - f9) / (f10 - f9);
    }

    /* JADX INFO: renamed from: N */
    private void m26256N(View view) {
        AbstractC1883a0.m8981X(view, 1048576);
        if (mo26257F(view)) {
            AbstractC1883a0.m8983Z(view, C2031y.a.f8577y, null, new C5377b());
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: D */
    public boolean mo15760D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (this.f23019a == null) {
            return false;
        }
        if (this.f23021c && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f23019a.m12513A(motionEvent);
        return true;
    }

    /* JADX INFO: renamed from: F */
    public boolean mo26257F(View view) {
        return true;
    }

    /* JADX INFO: renamed from: K */
    public void m26258K(float f9) {
        this.f23027i = m26252G(0.0f, f9, 1.0f);
    }

    /* JADX INFO: renamed from: L */
    public void m26259L(float f9) {
        this.f23026h = m26252G(0.0f, f9, 1.0f);
    }

    /* JADX INFO: renamed from: M */
    public void m26260M(int i8) {
        this.f23024f = i8;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: k */
    public boolean mo15771k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zM15756z = this.f23020b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zM15756z = coordinatorLayout.m15756z(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f23020b = zM15756z;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f23020b = false;
        }
        if (zM15756z) {
            m26254I(coordinatorLayout);
            if (!this.f23021c && this.f23019a.m12516I(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: l */
    public boolean mo15772l(CoordinatorLayout coordinatorLayout, View view, int i8) {
        boolean zMo15772l = super.mo15772l(coordinatorLayout, view, i8);
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
            m26256N(view);
        }
        return zMo15772l;
    }
}
