package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import p362n.InterfaceC6685b;

/* JADX INFO: renamed from: androidx.appcompat.widget.M */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractViewOnTouchListenerC3369M implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: n */
    private final float f13768n;

    /* JADX INFO: renamed from: o */
    private final int f13769o;

    /* JADX INFO: renamed from: p */
    private final int f13770p;

    /* JADX INFO: renamed from: q */
    final View f13771q;

    /* JADX INFO: renamed from: r */
    private Runnable f13772r;

    /* JADX INFO: renamed from: s */
    private Runnable f13773s;

    /* JADX INFO: renamed from: t */
    private boolean f13774t;

    /* JADX INFO: renamed from: u */
    private int f13775u;

    /* JADX INFO: renamed from: v */
    private final int[] f13776v = new int[2];

    /* JADX INFO: renamed from: androidx.appcompat.widget.M$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = AbstractViewOnTouchListenerC3369M.this.f13771q.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.M$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractViewOnTouchListenerC3369M.this.m15169e();
        }
    }

    public AbstractViewOnTouchListenerC3369M(View view) {
        this.f13771q = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f13768n = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f13769o = tapTimeout;
        this.f13770p = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    /* JADX INFO: renamed from: a */
    private void m15162a() {
        Runnable runnable = this.f13773s;
        if (runnable != null) {
            this.f13771q.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f13772r;
        if (runnable2 != null) {
            this.f13771q.removeCallbacks(runnable2);
        }
    }

    /* JADX INFO: renamed from: f */
    private boolean m15163f(MotionEvent motionEvent) {
        AbstractC3367K abstractC3367K;
        View view = this.f13771q;
        InterfaceC6685b interfaceC6685bMo14874b = mo14874b();
        if (interfaceC6685bMo14874b != null && interfaceC6685bMo14874b.mo14906e() && (abstractC3367K = (AbstractC3367K) interfaceC6685bMo14874b.mo14908j()) != null && abstractC3367K.isShown()) {
            MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
            m15166i(view, motionEventObtainNoHistory);
            m15167j(abstractC3367K, motionEventObtainNoHistory);
            boolean zMo15152e = abstractC3367K.mo15152e(motionEventObtainNoHistory, this.f13775u);
            motionEventObtainNoHistory.recycle();
            int actionMasked = motionEvent.getActionMasked();
            boolean z8 = (actionMasked == 1 || actionMasked == 3) ? false : true;
            if (zMo15152e && z8) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX INFO: renamed from: g */
    private boolean m15164g(MotionEvent motionEvent) {
        View view = this.f13771q;
        if (!view.isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f13775u = motionEvent.getPointerId(0);
            if (this.f13772r == null) {
                this.f13772r = new a();
            }
            view.postDelayed(this.f13772r, this.f13769o);
            if (this.f13773s == null) {
                this.f13773s = new b();
            }
            view.postDelayed(this.f13773s, this.f13770p);
        } else if (actionMasked == 1) {
            m15162a();
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f13775u);
            if (iFindPointerIndex >= 0 && !m15165h(view, motionEvent.getX(iFindPointerIndex), motionEvent.getY(iFindPointerIndex), this.f13768n)) {
                m15162a();
                view.getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }
        } else if (actionMasked == 3) {
            m15162a();
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    private static boolean m15165h(View view, float f9, float f10, float f11) {
        float f12 = -f11;
        return f9 >= f12 && f10 >= f12 && f9 < ((float) (view.getRight() - view.getLeft())) + f11 && f10 < ((float) (view.getBottom() - view.getTop())) + f11;
    }

    /* JADX INFO: renamed from: i */
    private boolean m15166i(View view, MotionEvent motionEvent) {
        int[] iArr = this.f13776v;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(iArr[0], iArr[1]);
        return true;
    }

    /* JADX INFO: renamed from: j */
    private boolean m15167j(View view, MotionEvent motionEvent) {
        int[] iArr = this.f13776v;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(-iArr[0], -iArr[1]);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public abstract InterfaceC6685b mo14874b();

    /* JADX INFO: renamed from: c */
    protected abstract boolean mo14875c();

    /* JADX INFO: renamed from: d */
    protected boolean mo15168d() {
        InterfaceC6685b interfaceC6685bMo14874b = mo14874b();
        if (interfaceC6685bMo14874b == null || !interfaceC6685bMo14874b.mo14906e()) {
            return true;
        }
        interfaceC6685bMo14874b.dismiss();
        return true;
    }

    /* JADX INFO: renamed from: e */
    void m15169e() {
        m15162a();
        View view = this.f13771q;
        if (view.isEnabled() && !view.isLongClickable() && mo14875c()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            this.f13774t = true;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z8;
        boolean z9 = this.f13774t;
        if (z9) {
            z8 = m15163f(motionEvent) || !mo15168d();
        } else {
            z8 = m15164g(motionEvent) && mo14875c();
            if (z8) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f13771q.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f13774t = z8;
        return z8 || z9;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f13774t = false;
        this.f13775u = -1;
        Runnable runnable = this.f13772r;
        if (runnable != null) {
            this.f13771q.removeCallbacks(runnable);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }
}
