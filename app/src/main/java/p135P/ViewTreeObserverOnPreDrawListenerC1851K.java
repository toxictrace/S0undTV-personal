package p135P;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: P.K */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC1851K implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: n */
    private final View f8136n;

    /* JADX INFO: renamed from: o */
    private ViewTreeObserver f8137o;

    /* JADX INFO: renamed from: p */
    private final Runnable f8138p;

    private ViewTreeObserverOnPreDrawListenerC1851K(View view, Runnable runnable) {
        this.f8136n = view;
        this.f8137o = view.getViewTreeObserver();
        this.f8138p = runnable;
    }

    /* JADX INFO: renamed from: a */
    public static ViewTreeObserverOnPreDrawListenerC1851K m8900a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        ViewTreeObserverOnPreDrawListenerC1851K viewTreeObserverOnPreDrawListenerC1851K = new ViewTreeObserverOnPreDrawListenerC1851K(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC1851K);
        view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC1851K);
        return viewTreeObserverOnPreDrawListenerC1851K;
    }

    /* JADX INFO: renamed from: b */
    public void m8901b() {
        if (this.f8137o.isAlive()) {
            this.f8137o.removeOnPreDrawListener(this);
        } else {
            this.f8136n.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f8136n.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        m8901b();
        this.f8138p.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f8137o = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        m8901b();
    }
}
