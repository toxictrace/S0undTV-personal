package androidx.appcompat.widget;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import p135P.AbstractC1883a0;
import p135P.AbstractC1892d0;

/* JADX INFO: renamed from: androidx.appcompat.widget.g0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class ViewOnLongClickListenerC3408g0 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: x */
    private static ViewOnLongClickListenerC3408g0 f14069x;

    /* JADX INFO: renamed from: y */
    private static ViewOnLongClickListenerC3408g0 f14070y;

    /* JADX INFO: renamed from: n */
    private final View f14071n;

    /* JADX INFO: renamed from: o */
    private final CharSequence f14072o;

    /* JADX INFO: renamed from: p */
    private final int f14073p;

    /* JADX INFO: renamed from: q */
    private final Runnable f14074q = new Runnable() { // from class: androidx.appcompat.widget.e0
        @Override // java.lang.Runnable
        public final void run() {
            this.f14062n.m15422h(false);
        }
    };

    /* JADX INFO: renamed from: r */
    private final Runnable f14075r = new Runnable() { // from class: androidx.appcompat.widget.f0
        @Override // java.lang.Runnable
        public final void run() {
            this.f14064n.m15421d();
        }
    };

    /* JADX INFO: renamed from: s */
    private int f14076s;

    /* JADX INFO: renamed from: t */
    private int f14077t;

    /* JADX INFO: renamed from: u */
    private C3410h0 f14078u;

    /* JADX INFO: renamed from: v */
    private boolean f14079v;

    /* JADX INFO: renamed from: w */
    private boolean f14080w;

    private ViewOnLongClickListenerC3408g0(View view, CharSequence charSequence) {
        this.f14071n = view;
        this.f14072o = charSequence;
        this.f14073p = AbstractC1892d0.m9124g(ViewConfiguration.get(view.getContext()));
        m15416c();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    /* JADX INFO: renamed from: b */
    private void m15415b() {
        this.f14071n.removeCallbacks(this.f14074q);
    }

    /* JADX INFO: renamed from: c */
    private void m15416c() {
        this.f14080w = true;
    }

    /* JADX INFO: renamed from: e */
    private void m15417e() {
        this.f14071n.postDelayed(this.f14074q, ViewConfiguration.getLongPressTimeout());
    }

    /* JADX INFO: renamed from: f */
    private static void m15418f(ViewOnLongClickListenerC3408g0 viewOnLongClickListenerC3408g0) {
        ViewOnLongClickListenerC3408g0 viewOnLongClickListenerC3408g1 = f14069x;
        if (viewOnLongClickListenerC3408g1 != null) {
            viewOnLongClickListenerC3408g1.m15415b();
        }
        f14069x = viewOnLongClickListenerC3408g0;
        if (viewOnLongClickListenerC3408g0 != null) {
            viewOnLongClickListenerC3408g0.m15417e();
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m15419g(View view, CharSequence charSequence) {
        ViewOnLongClickListenerC3408g0 viewOnLongClickListenerC3408g0 = f14069x;
        if (viewOnLongClickListenerC3408g0 != null && viewOnLongClickListenerC3408g0.f14071n == view) {
            m15418f(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new ViewOnLongClickListenerC3408g0(view, charSequence);
            return;
        }
        ViewOnLongClickListenerC3408g0 viewOnLongClickListenerC3408g1 = f14070y;
        if (viewOnLongClickListenerC3408g1 != null && viewOnLongClickListenerC3408g1.f14071n == view) {
            viewOnLongClickListenerC3408g1.m15421d();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    /* JADX INFO: renamed from: i */
    private boolean m15420i(MotionEvent motionEvent) {
        int x8 = (int) motionEvent.getX();
        int y8 = (int) motionEvent.getY();
        if (!this.f14080w && Math.abs(x8 - this.f14076s) <= this.f14073p && Math.abs(y8 - this.f14077t) <= this.f14073p) {
            return false;
        }
        this.f14076s = x8;
        this.f14077t = y8;
        this.f14080w = false;
        return true;
    }

    /* JADX INFO: renamed from: d */
    void m15421d() {
        if (f14070y == this) {
            f14070y = null;
            C3410h0 c3410h0 = this.f14078u;
            if (c3410h0 != null) {
                c3410h0.m15425c();
                this.f14078u = null;
                m15416c();
                this.f14071n.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f14069x == this) {
            m15418f(null);
        }
        this.f14071n.removeCallbacks(this.f14075r);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: h */
    public void m15422h(boolean z8) {
        long longPressTimeout;
        long j8;
        long j9;
        if (this.f14071n.isAttachedToWindow()) {
            m15418f(null);
            ViewOnLongClickListenerC3408g0 viewOnLongClickListenerC3408g0 = f14070y;
            if (viewOnLongClickListenerC3408g0 != null) {
                viewOnLongClickListenerC3408g0.m15421d();
            }
            f14070y = this;
            this.f14079v = z8;
            C3410h0 c3410h0 = new C3410h0(this.f14071n.getContext());
            this.f14078u = c3410h0;
            c3410h0.m15427e(this.f14071n, this.f14076s, this.f14077t, this.f14079v, this.f14072o);
            this.f14071n.addOnAttachStateChangeListener(this);
            if (this.f14079v) {
                j9 = 2500;
            } else {
                if ((AbstractC1883a0.m8963F(this.f14071n) & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j8 = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j8 = 15000;
                }
                j9 = j8 - longPressTimeout;
            }
            this.f14071n.removeCallbacks(this.f14075r);
            this.f14071n.postDelayed(this.f14075r, j9);
        }
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f14078u != null && this.f14079v) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f14071n.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                m15416c();
                m15421d();
            }
        } else if (this.f14071n.isEnabled() && this.f14078u == null && m15420i(motionEvent)) {
            m15418f(this);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f14076s = view.getWidth() / 2;
        this.f14077t = view.getHeight() / 2;
        m15422h(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        m15421d();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }
}
