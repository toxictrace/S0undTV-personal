package p229Z3;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicReference;
import p118N0.AbstractC1725j;
import p211X3.C2835b;
import p211X3.C2843j;
import p322i4.HandlerC6359i;

/* JADX INFO: renamed from: Z3.Y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractDialogInterfaceOnCancelListenerC3082Y extends AbstractC3093g implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: o */
    protected volatile boolean f12767o;

    /* JADX INFO: renamed from: p */
    protected final AtomicReference f12768p;

    /* JADX INFO: renamed from: q */
    private final Handler f12769q;

    /* JADX INFO: renamed from: r */
    protected final C2843j f12770r;

    AbstractDialogInterfaceOnCancelListenerC3082Y(InterfaceC3094h interfaceC3094h, C2843j c2843j) {
        super(interfaceC3094h);
        this.f12768p = new AtomicReference(null);
        this.f12769q = new HandlerC6359i(Looper.getMainLooper());
        this.f12770r = c2843j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final void m14077l(C2835b c2835b, int i8) {
        this.f12768p.set(null);
        mo14087m(c2835b, i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public final void m14078o() {
        this.f12768p.set(null);
        mo14088n();
    }

    /* JADX INFO: renamed from: p */
    private static final int m14079p(C3079V c3079v) {
        if (c3079v == null) {
            return -1;
        }
        return c3079v.m14075a();
    }

    @Override // p229Z3.AbstractC3093g
    /* JADX INFO: renamed from: e */
    public final void mo14082e(int i8, int i9, Intent intent) {
        C3079V c3079v = (C3079V) this.f12768p.get();
        if (i8 != 1) {
            if (i8 == 2) {
                int iMo13355g = this.f12770r.mo13355g(m14161b());
                if (iMo13355g == 0) {
                    m14078o();
                    return;
                } else {
                    if (c3079v == null) {
                        return;
                    }
                    if (c3079v.m14076b().m13338d() == 18 && iMo13355g == 18) {
                        return;
                    }
                }
            }
        } else if (i9 == -1) {
            m14078o();
            return;
        } else if (i9 == 0) {
            if (c3079v != null) {
                m14077l(new C2835b(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, c3079v.m14076b().toString()), m14079p(c3079v));
                return;
            }
            return;
        }
        if (c3079v != null) {
            m14077l(c3079v.m14076b(), c3079v.m14075a());
        }
    }

    @Override // p229Z3.AbstractC3093g
    /* JADX INFO: renamed from: f */
    public final void mo14083f(Bundle bundle) {
        super.mo14083f(bundle);
        if (bundle != null) {
            this.f12768p.set(bundle.getBoolean("resolving_error", false) ? new C3079V(new C2835b(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // p229Z3.AbstractC3093g
    /* JADX INFO: renamed from: i */
    public final void mo14084i(Bundle bundle) {
        super.mo14084i(bundle);
        C3079V c3079v = (C3079V) this.f12768p.get();
        if (c3079v == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", c3079v.m14075a());
        bundle.putInt("failed_status", c3079v.m14076b().m13338d());
        bundle.putParcelable("failed_resolution", c3079v.m14076b().m13340l());
    }

    @Override // p229Z3.AbstractC3093g
    /* JADX INFO: renamed from: j */
    public void mo14085j() {
        super.mo14085j();
        this.f12767o = true;
    }

    @Override // p229Z3.AbstractC3093g
    /* JADX INFO: renamed from: k */
    public void mo14086k() {
        super.mo14086k();
        this.f12767o = false;
    }

    /* JADX INFO: renamed from: m */
    protected abstract void mo14087m(C2835b c2835b, int i8);

    /* JADX INFO: renamed from: n */
    protected abstract void mo14088n();

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        m14077l(new C2835b(13, null), m14079p((C3079V) this.f12768p.get()));
    }

    /* JADX INFO: renamed from: s */
    public final void m14089s(C2835b c2835b, int i8) {
        AtomicReference atomicReference;
        C3079V c3079v = new C3079V(c2835b, i8);
        do {
            atomicReference = this.f12768p;
            if (AbstractC1725j.m8233a(atomicReference, null, c3079v)) {
                this.f12769q.post(new RunnableC3081X(this, c3079v));
                return;
            }
        } while (atomicReference.get() == null);
    }
}
