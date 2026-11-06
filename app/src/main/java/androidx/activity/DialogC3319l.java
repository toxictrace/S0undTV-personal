package androidx.activity;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.AbstractC3802a0;
import androidx.lifecycle.AbstractC3816m;
import androidx.lifecycle.C3823t;
import androidx.lifecycle.InterfaceC3820q;
import p209X1.AbstractC2793m;
import p209X1.C2786f;
import p209X1.C2788h;
import p209X1.InterfaceC2789i;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: androidx.activity.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class DialogC3319l extends Dialog implements InterfaceC3820q, InterfaceC3328u, InterfaceC2789i {

    /* JADX INFO: renamed from: n */
    private C3823t f13390n;

    /* JADX INFO: renamed from: o */
    private final C2788h f13391o;

    /* JADX INFO: renamed from: p */
    private final C3326s f13392p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC3319l(Context context, int i8) {
        super(context, i8);
        AbstractC6232n.m31003e(context, "context");
        this.f13391o = C2788h.f11725c.m13196b(this);
        this.f13392p = new C3326s(new Runnable() { // from class: androidx.activity.k
            @Override // java.lang.Runnable
            public final void run() {
                DialogC3319l.m14817e(this.f13389n);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    private final C3823t m14816c() {
        C3823t c3823t = this.f13390n;
        if (c3823t != null) {
            return c3823t;
        }
        C3823t c3823t2 = new C3823t(this);
        this.f13390n = c3823t2;
        return c3823t2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m14817e(DialogC3319l dialogC3319l) {
        AbstractC6232n.m31003e(dialogC3319l, "this$0");
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        AbstractC6232n.m31003e(view, "view");
        m14818d();
        super.addContentView(view, layoutParams);
    }

    @Override // androidx.activity.InterfaceC3328u
    /* JADX INFO: renamed from: b */
    public final C3326s mo14802b() {
        return this.f13392p;
    }

    /* JADX INFO: renamed from: d */
    public void m14818d() {
        Window window = getWindow();
        AbstractC6232n.m31000b(window);
        View decorView = window.getDecorView();
        AbstractC6232n.m31002d(decorView, "window!!.decorView");
        AbstractC3802a0.m18981a(decorView, this);
        Window window2 = getWindow();
        AbstractC6232n.m31000b(window2);
        View decorView2 = window2.getDecorView();
        AbstractC6232n.m31002d(decorView2, "window!!.decorView");
        AbstractC3331x.m14866a(decorView2, this);
        Window window3 = getWindow();
        AbstractC6232n.m31000b(window3);
        View decorView3 = window3.getDecorView();
        AbstractC6232n.m31002d(decorView3, "window!!.decorView");
        AbstractC2793m.m13205a(decorView3, this);
    }

    @Override // p209X1.InterfaceC2789i
    /* JADX INFO: renamed from: m */
    public C2786f mo13197m() {
        return this.f13391o.m13190b();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        this.f13392p.m14850k();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            C3326s c3326s = this.f13392p;
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            AbstractC6232n.m31002d(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            c3326s.m14851n(onBackInvokedDispatcher);
        }
        this.f13391o.m13192d(bundle);
        m14816c().m19038l(AbstractC3816m.a.ON_CREATE);
    }

    @Override // android.app.Dialog
    public Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        AbstractC6232n.m31002d(bundleOnSaveInstanceState, "super.onSaveInstanceState()");
        this.f13391o.m13193e(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        m14816c().m19038l(AbstractC3816m.a.ON_RESUME);
    }

    @Override // android.app.Dialog
    protected void onStop() {
        m14816c().m19038l(AbstractC3816m.a.ON_DESTROY);
        this.f13390n = null;
        super.onStop();
    }

    @Override // androidx.lifecycle.InterfaceC3820q
    /* JADX INFO: renamed from: s */
    public AbstractC3816m mo14807s() {
        return m14816c();
    }

    @Override // android.app.Dialog
    public void setContentView(int i8) {
        m14818d();
        super.setContentView(i8);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        AbstractC6232n.m31003e(view, "view");
        m14818d();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        AbstractC6232n.m31003e(view, "view");
        m14818d();
        super.setContentView(view, layoutParams);
    }
}
