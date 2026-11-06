package p198W;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import java.util.ArrayList;
import java.util.List;
import p135P.AbstractC1883a0;
import p135P.C1882a;
import p144Q.AbstractC2005A;
import p144Q.C2031y;
import p144Q.C2032z;
import p408s.C7177q;

/* JADX INFO: renamed from: W.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2649a extends C1882a {

    /* JADX INFO: renamed from: n */
    private static final Rect f11136n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: renamed from: o */
    private static final AbstractC2650b.a f11137o = new a();

    /* JADX INFO: renamed from: p */
    private static final AbstractC2650b.b f11138p = new b();

    /* JADX INFO: renamed from: h */
    private final AccessibilityManager f11143h;

    /* JADX INFO: renamed from: i */
    private final View f11144i;

    /* JADX INFO: renamed from: j */
    private c f11145j;

    /* JADX INFO: renamed from: d */
    private final Rect f11139d = new Rect();

    /* JADX INFO: renamed from: e */
    private final Rect f11140e = new Rect();

    /* JADX INFO: renamed from: f */
    private final Rect f11141f = new Rect();

    /* JADX INFO: renamed from: g */
    private final int[] f11142g = new int[2];

    /* JADX INFO: renamed from: k */
    int f11146k = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: l */
    int f11147l = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: m */
    private int f11148m = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: W.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements AbstractC2650b.a {
        a() {
        }

        @Override // p198W.AbstractC2650b.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo12469a(C2031y c2031y, Rect rect) {
            c2031y.m9567m(rect);
        }
    }

    /* JADX INFO: renamed from: W.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements AbstractC2650b.b {
        b() {
        }

        @Override // p198W.AbstractC2650b.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public C2031y mo12471a(C7177q c7177q, int i8) {
            return (C2031y) c7177q.m33888l(i8);
        }

        @Override // p198W.AbstractC2650b.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int mo12472b(C7177q c7177q) {
            return c7177q.m33887j();
        }
    }

    /* JADX INFO: renamed from: W.a$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class c extends C2032z {
        c() {
        }

        @Override // p144Q.C2032z
        /* JADX INFO: renamed from: b */
        public C2031y mo9618b(int i8) {
            return C2031y.m9503f0(AbstractC2649a.this.m12453H(i8));
        }

        @Override // p144Q.C2032z
        /* JADX INFO: renamed from: d */
        public C2031y mo9620d(int i8) {
            int i9 = i8 == 2 ? AbstractC2649a.this.f11146k : AbstractC2649a.this.f11147l;
            if (i9 == Integer.MIN_VALUE) {
                return null;
            }
            return mo9618b(i9);
        }

        @Override // p144Q.C2032z
        /* JADX INFO: renamed from: f */
        public boolean mo9622f(int i8, int i9, Bundle bundle) {
            return AbstractC2649a.this.m12461P(i8, i9, bundle);
        }
    }

    public AbstractC2649a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f11144i = view;
        this.f11143h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    /* JADX INFO: renamed from: D */
    private static Rect m12433D(View view, int i8, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i8 == 17) {
            rect.set(width, 0, width, height);
            return rect;
        }
        if (i8 == 33) {
            rect.set(0, height, width, height);
            return rect;
        }
        if (i8 == 66) {
            rect.set(-1, 0, -1, height);
            return rect;
        }
        if (i8 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        rect.set(0, -1, width, -1);
        return rect;
    }

    /* JADX INFO: renamed from: E */
    private boolean m12434E(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f11144i.getWindowVisibility() != 0) {
            return false;
        }
        Object parent = this.f11144i.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    /* JADX INFO: renamed from: F */
    private static int m12435F(int i8) {
        if (i8 == 19) {
            return 33;
        }
        if (i8 != 21) {
            return i8 != 22 ? 130 : 66;
        }
        return 17;
    }

    /* JADX INFO: renamed from: G */
    private boolean m12436G(int i8, Rect rect) {
        C2031y c2031y;
        C7177q c7177qM12448y = m12448y();
        int i9 = this.f11147l;
        C2031y c2031y2 = i9 == Integer.MIN_VALUE ? null : (C2031y) c7177qM12448y.m33882d(i9);
        if (i8 == 1 || i8 == 2) {
            c2031y = (C2031y) AbstractC2650b.m12478d(c7177qM12448y, f11138p, f11137o, c2031y2, i8, this.f11144i.getLayoutDirection() == 1, false);
        } else {
            if (i8 != 17 && i8 != 33 && i8 != 66 && i8 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i10 = this.f11147l;
            if (i10 != Integer.MIN_VALUE) {
                m12449z(i10, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                m12433D(this.f11144i, i8, rect2);
            }
            c2031y = (C2031y) AbstractC2650b.m12477c(c7177qM12448y, f11138p, f11137o, c2031y2, rect2, i8);
        }
        return m12462T(c2031y != null ? c7177qM12448y.m33885h(c7177qM12448y.m33884g(c2031y)) : Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: Q */
    private boolean m12437Q(int i8, int i9, Bundle bundle) {
        if (i9 == 1) {
            return m12462T(i8);
        }
        if (i9 == 2) {
            return m12465o(i8);
        }
        if (i9 != 64) {
            return i9 != 128 ? mo12455J(i8, i9, bundle) : m12441n(i8);
        }
        return m12439S(i8);
    }

    /* JADX INFO: renamed from: R */
    private boolean m12438R(int i8, Bundle bundle) {
        return this.f11144i.performAccessibilityAction(i8, bundle);
    }

    /* JADX INFO: renamed from: S */
    private boolean m12439S(int i8) {
        int i9;
        if (!this.f11143h.isEnabled() || !this.f11143h.isTouchExplorationEnabled() || (i9 = this.f11146k) == i8) {
            return false;
        }
        if (i9 != Integer.MIN_VALUE) {
            m12441n(i9);
        }
        this.f11146k = i8;
        this.f11144i.invalidate();
        m12463U(i8, 32768);
        return true;
    }

    /* JADX INFO: renamed from: W */
    private void m12440W(int i8) {
        int i9 = this.f11148m;
        if (i9 == i8) {
            return;
        }
        this.f11148m = i8;
        m12463U(i8, 128);
        m12463U(i9, 256);
    }

    /* JADX INFO: renamed from: n */
    private boolean m12441n(int i8) {
        if (this.f11146k != i8) {
            return false;
        }
        this.f11146k = Integer.MIN_VALUE;
        this.f11144i.invalidate();
        m12463U(i8, 65536);
        return true;
    }

    /* JADX INFO: renamed from: p */
    private boolean m12442p() {
        int i8 = this.f11147l;
        return i8 != Integer.MIN_VALUE && mo12455J(i8, 16, null);
    }

    /* JADX INFO: renamed from: q */
    private AccessibilityEvent m12443q(int i8, int i9) {
        return i8 != -1 ? m12444r(i8, i9) : m12445s(i9);
    }

    /* JADX INFO: renamed from: r */
    private AccessibilityEvent m12444r(int i8, int i9) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i9);
        C2031y c2031yM12453H = m12453H(i8);
        accessibilityEventObtain.getText().add(c2031yM12453H.m9523G());
        accessibilityEventObtain.setContentDescription(c2031yM12453H.m9583v());
        accessibilityEventObtain.setScrollable(c2031yM12453H.m9552Z());
        accessibilityEventObtain.setPassword(c2031yM12453H.m9551Y());
        accessibilityEventObtain.setEnabled(c2031yM12453H.m9543R());
        accessibilityEventObtain.setChecked(c2031yM12453H.m9537O());
        m12457L(i8, accessibilityEventObtain);
        if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain.setClassName(c2031yM12453H.m9576r());
        AbstractC2005A.m9470c(accessibilityEventObtain, this.f11144i, i8);
        accessibilityEventObtain.setPackageName(this.f11144i.getContext().getPackageName());
        return accessibilityEventObtain;
    }

    /* JADX INFO: renamed from: s */
    private AccessibilityEvent m12445s(int i8) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i8);
        this.f11144i.onInitializeAccessibilityEvent(accessibilityEventObtain);
        return accessibilityEventObtain;
    }

    /* JADX INFO: renamed from: t */
    private C2031y m12446t(int i8) {
        C2031y c2031yM9501e0 = C2031y.m9501e0();
        c2031yM9501e0.m9584v0(true);
        c2031yM9501e0.m9588x0(true);
        c2031yM9501e0.m9575q0("android.view.View");
        Rect rect = f11136n;
        c2031yM9501e0.m9568m0(rect);
        c2031yM9501e0.m9570n0(rect);
        c2031yM9501e0.m9524G0(this.f11144i);
        mo12459N(i8, c2031yM9501e0);
        if (c2031yM9501e0.m9523G() == null && c2031yM9501e0.m9583v() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        c2031yM9501e0.m9566l(this.f11140e);
        c2031yM9501e0.m9567m(this.f11139d);
        if (this.f11140e.equals(rect) && this.f11139d.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds or screen bounds in populateNodeForVirtualViewId()");
        }
        int iM9564j = c2031yM9501e0.m9564j();
        if ((iM9564j & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((iM9564j & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        c2031yM9501e0.m9520E0(this.f11144i.getContext().getPackageName());
        c2031yM9501e0.m9534M0(this.f11144i, i8);
        if (this.f11146k == i8) {
            c2031yM9501e0.m9565k0(true);
            c2031yM9501e0.m9553a(128);
        } else {
            c2031yM9501e0.m9565k0(false);
            c2031yM9501e0.m9553a(64);
        }
        boolean z8 = this.f11147l == i8;
        if (z8) {
            c2031yM9501e0.m9553a(2);
        } else if (c2031yM9501e0.m9546T()) {
            c2031yM9501e0.m9553a(1);
        }
        c2031yM9501e0.m9589y0(z8);
        this.f11144i.getLocationOnScreen(this.f11142g);
        if (this.f11139d.equals(rect)) {
            m12464V(c2031yM9501e0, this.f11140e);
            c2031yM9501e0.m9567m(this.f11139d);
        }
        if (this.f11144i.getLocalVisibleRect(this.f11141f)) {
            this.f11141f.offset(this.f11142g[0] - this.f11144i.getScrollX(), this.f11142g[1] - this.f11144i.getScrollY());
            if (this.f11139d.intersect(this.f11141f)) {
                c2031yM9501e0.m9570n0(this.f11139d);
                if (m12434E(this.f11139d)) {
                    c2031yM9501e0.m9542Q0(true);
                }
            }
        }
        return c2031yM9501e0;
    }

    /* JADX INFO: renamed from: u */
    private C2031y m12447u() {
        C2031y c2031yM9505g0 = C2031y.m9505g0(this.f11144i);
        AbstractC1883a0.m8975R(this.f11144i, c2031yM9505g0);
        ArrayList arrayList = new ArrayList();
        mo12452C(arrayList);
        if (c2031yM9505g0.m9574q() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            c2031yM9505g0.m9557c(this.f11144i, ((Integer) arrayList.get(i8)).intValue());
        }
        return c2031yM9505g0;
    }

    /* JADX INFO: renamed from: y */
    private C7177q m12448y() {
        ArrayList arrayList = new ArrayList();
        mo12452C(arrayList);
        C7177q c7177q = new C7177q();
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            c7177q.m33886i(((Integer) arrayList.get(i8)).intValue(), m12446t(((Integer) arrayList.get(i8)).intValue()));
        }
        return c7177q;
    }

    /* JADX INFO: renamed from: z */
    private void m12449z(int i8, Rect rect) {
        m12453H(i8).m9567m(rect);
    }

    /* JADX INFO: renamed from: A */
    public final int m12450A() {
        return this.f11147l;
    }

    /* JADX INFO: renamed from: B */
    protected abstract int mo12451B(float f9, float f10);

    /* JADX INFO: renamed from: C */
    protected abstract void mo12452C(List list);

    /* JADX INFO: renamed from: H */
    C2031y m12453H(int i8) {
        return i8 == -1 ? m12447u() : m12446t(i8);
    }

    /* JADX INFO: renamed from: I */
    public final void m12454I(boolean z8, int i8, Rect rect) {
        int i9 = this.f11147l;
        if (i9 != Integer.MIN_VALUE) {
            m12465o(i9);
        }
        if (z8) {
            m12436G(i8, rect);
        }
    }

    /* JADX INFO: renamed from: J */
    protected abstract boolean mo12455J(int i8, int i9, Bundle bundle);

    /* JADX INFO: renamed from: M */
    protected abstract void mo12458M(C2031y c2031y);

    /* JADX INFO: renamed from: N */
    protected abstract void mo12459N(int i8, C2031y c2031y);

    /* JADX INFO: renamed from: O */
    protected abstract void mo12460O(int i8, boolean z8);

    /* JADX INFO: renamed from: P */
    boolean m12461P(int i8, int i9, Bundle bundle) {
        return i8 != -1 ? m12437Q(i8, i9, bundle) : m12438R(i9, bundle);
    }

    /* JADX INFO: renamed from: T */
    public final boolean m12462T(int i8) {
        int i9;
        if ((!this.f11144i.isFocused() && !this.f11144i.requestFocus()) || (i9 = this.f11147l) == i8) {
            return false;
        }
        if (i9 != Integer.MIN_VALUE) {
            m12465o(i9);
        }
        if (i8 == Integer.MIN_VALUE) {
            return false;
        }
        this.f11147l = i8;
        mo12460O(i8, true);
        m12463U(i8, 8);
        return true;
    }

    /* JADX INFO: renamed from: U */
    public final boolean m12463U(int i8, int i9) {
        ViewParent parent;
        if (i8 == Integer.MIN_VALUE || !this.f11143h.isEnabled() || (parent = this.f11144i.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.f11144i, m12443q(i8, i9));
    }

    /* JADX INFO: renamed from: V */
    public final void m12464V(C2031y c2031y, Rect rect) {
        c2031y.m9568m0(rect);
        Rect rect2 = new Rect();
        rect2.set(rect);
        if (c2031y.f8532b != -1) {
            C2031y c2031yM9501e0 = C2031y.m9501e0();
            Rect rect3 = new Rect();
            for (int i8 = c2031y.f8532b; i8 != -1; i8 = c2031yM9501e0.f8532b) {
                c2031yM9501e0.m9526H0(this.f11144i, -1);
                c2031yM9501e0.m9568m0(f11136n);
                mo12459N(i8, c2031yM9501e0);
                c2031yM9501e0.m9566l(rect3);
                rect2.offset(rect3.left, rect3.top);
            }
            c2031yM9501e0.m9563i0();
        }
        this.f11144i.getLocationOnScreen(this.f11142g);
        rect2.offset(this.f11142g[0] - this.f11144i.getScrollX(), this.f11142g[1] - this.f11144i.getScrollY());
        c2031y.m9570n0(rect2);
    }

    @Override // p135P.C1882a
    /* JADX INFO: renamed from: b */
    public C2032z mo8951b(View view) {
        if (this.f11145j == null) {
            this.f11145j = new c();
        }
        return this.f11145j;
    }

    @Override // p135P.C1882a
    /* JADX INFO: renamed from: f */
    public void mo8953f(View view, AccessibilityEvent accessibilityEvent) {
        super.mo8953f(view, accessibilityEvent);
        m12456K(accessibilityEvent);
    }

    @Override // p135P.C1882a
    /* JADX INFO: renamed from: g */
    public void mo7233g(View view, C2031y c2031y) {
        super.mo7233g(view, c2031y);
        mo12458M(c2031y);
    }

    /* JADX INFO: renamed from: o */
    public final boolean m12465o(int i8) {
        if (this.f11147l != i8) {
            return false;
        }
        this.f11147l = Integer.MIN_VALUE;
        mo12460O(i8, false);
        m12463U(i8, 8);
        return true;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m12466v(MotionEvent motionEvent) {
        if (this.f11143h.isEnabled() && this.f11143h.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action != 7 && action != 9) {
                if (action != 10 || this.f11148m == Integer.MIN_VALUE) {
                    return false;
                }
                m12440W(Integer.MIN_VALUE);
                return true;
            }
            int iMo12451B = mo12451B(motionEvent.getX(), motionEvent.getY());
            m12440W(iMo12451B);
            if (iMo12451B != Integer.MIN_VALUE) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    /* JADX INFO: renamed from: w */
    public final boolean m12467w(KeyEvent keyEvent) {
        int i8 = 0;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                int iM12435F = m12435F(keyCode);
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z8 = false;
                                while (i8 < repeatCount && m12436G(iM12435F, null)) {
                                    i8++;
                                    z8 = true;
                                }
                                return z8;
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                m12442p();
                                return true;
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    m12442p();
                    return true;
                }
            } else {
                if (keyEvent.hasNoModifiers()) {
                    return m12436G(2, null);
                }
                if (keyEvent.hasModifiers(1)) {
                    return m12436G(1, null);
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: x */
    public final int m12468x() {
        return this.f11146k;
    }

    /* JADX INFO: renamed from: K */
    protected void m12456K(AccessibilityEvent accessibilityEvent) {
    }

    /* JADX INFO: renamed from: L */
    protected void m12457L(int i8, AccessibilityEvent accessibilityEvent) {
    }
}
