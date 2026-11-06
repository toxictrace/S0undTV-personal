package androidx.fragment.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.DialogC3319l;
import androidx.lifecycle.AbstractC3802a0;
import androidx.lifecycle.AbstractC3804b0;
import androidx.lifecycle.InterfaceC3777B;
import androidx.lifecycle.InterfaceC3820q;
import p209X1.AbstractC2793m;
import p327j0.AbstractC6400k;

/* JADX INFO: renamed from: androidx.fragment.app.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class DialogInterfaceOnCancelListenerC3593h extends ComponentCallbacksC3594i implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: B0 */
    private Dialog f15635B0;

    /* JADX INFO: renamed from: C0 */
    private boolean f15636C0;

    /* JADX INFO: renamed from: D0 */
    private boolean f15637D0;

    /* JADX INFO: renamed from: E0 */
    private boolean f15638E0;

    /* JADX INFO: renamed from: q0 */
    private Handler f15640q0;

    /* JADX INFO: renamed from: z0 */
    private boolean f15649z0;

    /* JADX INFO: renamed from: r0 */
    private Runnable f15641r0 = new a();

    /* JADX INFO: renamed from: s0 */
    private DialogInterface.OnCancelListener f15642s0 = new b();

    /* JADX INFO: renamed from: t0 */
    private DialogInterface.OnDismissListener f15643t0 = new c();

    /* JADX INFO: renamed from: u0 */
    private int f15644u0 = 0;

    /* JADX INFO: renamed from: v0 */
    private int f15645v0 = 0;

    /* JADX INFO: renamed from: w0 */
    private boolean f15646w0 = true;

    /* JADX INFO: renamed from: x0 */
    private boolean f15647x0 = true;

    /* JADX INFO: renamed from: y0 */
    private int f15648y0 = -1;

    /* JADX INFO: renamed from: A0 */
    private InterfaceC3777B f15634A0 = new d();

    /* JADX INFO: renamed from: F0 */
    private boolean f15639F0 = false;

    /* JADX INFO: renamed from: androidx.fragment.app.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DialogInterfaceOnCancelListenerC3593h.this.f15643t0.onDismiss(DialogInterfaceOnCancelListenerC3593h.this.f15635B0);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.h$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements DialogInterface.OnCancelListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            if (DialogInterfaceOnCancelListenerC3593h.this.f15635B0 != null) {
                DialogInterfaceOnCancelListenerC3593h dialogInterfaceOnCancelListenerC3593h = DialogInterfaceOnCancelListenerC3593h.this;
                dialogInterfaceOnCancelListenerC3593h.onCancel(dialogInterfaceOnCancelListenerC3593h.f15635B0);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.h$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c implements DialogInterface.OnDismissListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (DialogInterfaceOnCancelListenerC3593h.this.f15635B0 != null) {
                DialogInterfaceOnCancelListenerC3593h dialogInterfaceOnCancelListenerC3593h = DialogInterfaceOnCancelListenerC3593h.this;
                dialogInterfaceOnCancelListenerC3593h.onDismiss(dialogInterfaceOnCancelListenerC3593h.f15635B0);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.h$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class d implements InterfaceC3777B {
        d() {
        }

        @Override // androidx.lifecycle.InterfaceC3777B
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo17127a(InterfaceC3820q interfaceC3820q) {
            if (interfaceC3820q == null || !DialogInterfaceOnCancelListenerC3593h.this.f15647x0) {
                return;
            }
            View viewM17152E1 = DialogInterfaceOnCancelListenerC3593h.this.m17152E1();
            if (viewM17152E1.getParent() != null) {
                throw new IllegalStateException("DialogFragment can not be attached to a container view");
            }
            if (DialogInterfaceOnCancelListenerC3593h.this.f15635B0 != null) {
                if (AbstractC3602q.m17317H0(3)) {
                    Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + DialogInterfaceOnCancelListenerC3593h.this.f15635B0);
                }
                DialogInterfaceOnCancelListenerC3593h.this.f15635B0.setContentView(viewM17152E1);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.h$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class e extends AbstractC6400k {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ AbstractC6400k f15654n;

        e(AbstractC6400k abstractC6400k) {
            this.f15654n = abstractC6400k;
        }

        @Override // p327j0.AbstractC6400k
        /* JADX INFO: renamed from: e */
        public View mo17129e(int i8) {
            return this.f15654n.mo17130n() ? this.f15654n.mo17129e(i8) : DialogInterfaceOnCancelListenerC3593h.this.m17118d2(i8);
        }

        @Override // p327j0.AbstractC6400k
        /* JADX INFO: renamed from: n */
        public boolean mo17130n() {
            return this.f15654n.mo17130n() || DialogInterfaceOnCancelListenerC3593h.this.m17119e2();
        }
    }

    /* JADX INFO: renamed from: Z1 */
    private void m17110Z1(boolean z8, boolean z9, boolean z10) {
        if (this.f15637D0) {
            return;
        }
        this.f15637D0 = true;
        this.f15638E0 = false;
        Dialog dialog = this.f15635B0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f15635B0.dismiss();
            if (!z9) {
                if (Looper.myLooper() == this.f15640q0.getLooper()) {
                    onDismiss(this.f15635B0);
                } else {
                    this.f15640q0.post(this.f15641r0);
                }
            }
        }
        this.f15636C0 = true;
        if (this.f15648y0 >= 0) {
            if (z10) {
                m17181Q().m17393X0(this.f15648y0, 1);
            } else {
                m17181Q().m17390V0(this.f15648y0, 1, z8);
            }
            this.f15648y0 = -1;
            return;
        }
        AbstractC3609x abstractC3609xM17417n = m17181Q().m17417n();
        abstractC3609xM17417n.m17526p(true);
        abstractC3609xM17417n.mo17056m(this);
        if (z10) {
            abstractC3609xM17417n.mo17053i();
        } else if (z8) {
            abstractC3609xM17417n.mo17052h();
        } else {
            abstractC3609xM17417n.mo17051g();
        }
    }

    /* JADX INFO: renamed from: f2 */
    private void m17111f2(Bundle bundle) {
        if (this.f15647x0 && !this.f15639F0) {
            try {
                this.f15649z0 = true;
                Dialog dialogMo13392c2 = mo13392c2(bundle);
                this.f15635B0 = dialogMo13392c2;
                if (this.f15647x0) {
                    m17123i2(dialogMo13392c2, this.f15644u0);
                    Context contextM17145C = m17145C();
                    if (contextM17145C instanceof Activity) {
                        this.f15635B0.setOwnerActivity((Activity) contextM17145C);
                    }
                    this.f15635B0.setCancelable(this.f15646w0);
                    this.f15635B0.setOnCancelListener(this.f15642s0);
                    this.f15635B0.setOnDismissListener(this.f15643t0);
                    this.f15639F0 = true;
                } else {
                    this.f15635B0 = null;
                }
            } finally {
                this.f15649z0 = false;
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: G0 */
    public void mo17112G0() {
        super.mo17112G0();
        Dialog dialog = this.f15635B0;
        if (dialog != null) {
            this.f15636C0 = true;
            dialog.setOnDismissListener(null);
            this.f15635B0.dismiss();
            if (!this.f15637D0) {
                onDismiss(this.f15635B0);
            }
            this.f15635B0 = null;
            this.f15639F0 = false;
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: H0 */
    public void mo17113H0() {
        super.mo17113H0();
        if (!this.f15638E0 && !this.f15637D0) {
            this.f15637D0 = true;
        }
        m17211f0().m19061i(this.f15634A0);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: I0 */
    public LayoutInflater mo17114I0(Bundle bundle) {
        LayoutInflater layoutInflaterMo17114I0 = super.mo17114I0(bundle);
        if (this.f15647x0 && !this.f15649z0) {
            m17111f2(bundle);
            if (AbstractC3602q.m17317H0(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.f15635B0;
            if (dialog != null) {
                return layoutInflaterMo17114I0.cloneInContext(dialog.getContext());
            }
        } else if (AbstractC3602q.m17317H0(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.f15647x0) {
                Log.d("FragmentManager", "mShowsDialog = false: " + str);
                return layoutInflaterMo17114I0;
            }
            Log.d("FragmentManager", "mCreatingDialog = true: " + str);
        }
        return layoutInflaterMo17114I0;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: V0 */
    public void mo14118V0(Bundle bundle) {
        super.mo14118V0(bundle);
        Dialog dialog = this.f15635B0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i8 = this.f15644u0;
        if (i8 != 0) {
            bundle.putInt("android:style", i8);
        }
        int i9 = this.f15645v0;
        if (i9 != 0) {
            bundle.putInt("android:theme", i9);
        }
        boolean z8 = this.f15646w0;
        if (!z8) {
            bundle.putBoolean("android:cancelable", z8);
        }
        boolean z9 = this.f15647x0;
        if (!z9) {
            bundle.putBoolean("android:showsDialog", z9);
        }
        int i10 = this.f15648y0;
        if (i10 != -1) {
            bundle.putInt("android:backStackId", i10);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: W0 */
    public void mo14119W0() {
        super.mo14119W0();
        Dialog dialog = this.f15635B0;
        if (dialog != null) {
            this.f15636C0 = false;
            dialog.show();
            View decorView = this.f15635B0.getWindow().getDecorView();
            AbstractC3802a0.m18981a(decorView, this);
            AbstractC3804b0.m18982a(decorView, this);
            AbstractC2793m.m13205a(decorView, this);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: X0 */
    public void mo14120X0() {
        super.mo14120X0();
        Dialog dialog = this.f15635B0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: Z0 */
    public void mo17115Z0(Bundle bundle) {
        Bundle bundle2;
        super.mo17115Z0(bundle);
        if (this.f15635B0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f15635B0.onRestoreInstanceState(bundle2);
    }

    /* JADX INFO: renamed from: a2 */
    public Dialog m17116a2() {
        return this.f15635B0;
    }

    /* JADX INFO: renamed from: b2 */
    public int m17117b2() {
        return this.f15645v0;
    }

    /* JADX INFO: renamed from: c2 */
    public Dialog mo13392c2(Bundle bundle) {
        if (AbstractC3602q.m17317H0(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new DialogC3319l(m17150D1(), m17117b2());
    }

    /* JADX INFO: renamed from: d2 */
    View m17118d2(int i8) {
        Dialog dialog = this.f15635B0;
        if (dialog != null) {
            return dialog.findViewById(i8);
        }
        return null;
    }

    /* JADX INFO: renamed from: e2 */
    boolean m17119e2() {
        return this.f15639F0;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: g1 */
    void mo17120g1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.mo17120g1(layoutInflater, viewGroup, bundle);
        if (this.f15678V != null || this.f15635B0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f15635B0.onRestoreInstanceState(bundle2);
    }

    /* JADX INFO: renamed from: g2 */
    public final Dialog m17121g2() {
        Dialog dialogM17116a2 = m17116a2();
        if (dialogM17116a2 != null) {
            return dialogM17116a2;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    /* JADX INFO: renamed from: h2 */
    public void m17122h2(boolean z8) {
        this.f15647x0 = z8;
    }

    /* JADX INFO: renamed from: i2 */
    public void m17123i2(Dialog dialog, int i8) {
        if (i8 != 1 && i8 != 2) {
            if (i8 != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    /* JADX INFO: renamed from: j2 */
    public void mo13393j2(AbstractC3602q abstractC3602q, String str) {
        this.f15637D0 = false;
        this.f15638E0 = true;
        AbstractC3609x abstractC3609xM17417n = abstractC3602q.m17417n();
        abstractC3609xM17417n.m17526p(true);
        abstractC3609xM17417n.m17520d(this, str);
        abstractC3609xM17417n.mo17051g();
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f15636C0) {
            return;
        }
        if (AbstractC3602q.m17317H0(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        m17110Z1(true, true, false);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: q */
    AbstractC6400k mo17124q() {
        return new e(super.mo17124q());
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: t0 */
    public void mo17125t0(Bundle bundle) {
        super.mo17125t0(bundle);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: w0 */
    public void mo17126w0(Context context) {
        super.mo17126w0(context);
        m17211f0().m19058e(this.f15634A0);
        if (this.f15638E0) {
            return;
        }
        this.f15637D0 = false;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: z0 */
    public void mo14123z0(Bundle bundle) {
        super.mo14123z0(bundle);
        this.f15640q0 = new Handler();
        this.f15647x0 = this.f15668L == 0;
        if (bundle != null) {
            this.f15644u0 = bundle.getInt("android:style", 0);
            this.f15645v0 = bundle.getInt("android:theme", 0);
            this.f15646w0 = bundle.getBoolean("android:cancelable", true);
            this.f15647x0 = bundle.getBoolean("android:showsDialog", this.f15647x0);
            this.f15648y0 = bundle.getInt("android:backStackId", -1);
        }
    }

    public void onCancel(DialogInterface dialogInterface) {
    }
}
