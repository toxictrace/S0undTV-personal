package p229Z3;

import android.app.Dialog;
import android.app.PendingIntent;
import com.google.android.gms.common.api.GoogleApiActivity;
import p211X3.C2835b;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: Z3.X */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC3081X implements Runnable {

    /* JADX INFO: renamed from: n */
    private final C3079V f12765n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ AbstractDialogInterfaceOnCancelListenerC3082Y f12766o;

    RunnableC3081X(AbstractDialogInterfaceOnCancelListenerC3082Y abstractDialogInterfaceOnCancelListenerC3082Y, C3079V c3079v) {
        this.f12766o = abstractDialogInterfaceOnCancelListenerC3082Y;
        this.f12765n = c3079v;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f12766o.f12767o) {
            C2835b c2835bM14076b = this.f12765n.m14076b();
            if (c2835bM14076b.m13341m()) {
                AbstractDialogInterfaceOnCancelListenerC3082Y abstractDialogInterfaceOnCancelListenerC3082Y = this.f12766o;
                abstractDialogInterfaceOnCancelListenerC3082Y.f12810n.startActivityForResult(GoogleApiActivity.m23429a(abstractDialogInterfaceOnCancelListenerC3082Y.m14161b(), (PendingIntent) AbstractC3261n.m14643j(c2835bM14076b.m13340l()), this.f12765n.m14075a(), false), 1);
                return;
            }
            AbstractDialogInterfaceOnCancelListenerC3082Y abstractDialogInterfaceOnCancelListenerC3082Y2 = this.f12766o;
            if (abstractDialogInterfaceOnCancelListenerC3082Y2.f12770r.mo13352b(abstractDialogInterfaceOnCancelListenerC3082Y2.m14161b(), c2835bM14076b.m13338d(), null) != null) {
                AbstractDialogInterfaceOnCancelListenerC3082Y abstractDialogInterfaceOnCancelListenerC3082Y3 = this.f12766o;
                abstractDialogInterfaceOnCancelListenerC3082Y3.f12770r.m13368v(abstractDialogInterfaceOnCancelListenerC3082Y3.m14161b(), abstractDialogInterfaceOnCancelListenerC3082Y3.f12810n, c2835bM14076b.m13338d(), 2, this.f12766o);
                return;
            }
            if (c2835bM14076b.m13338d() != 18) {
                this.f12766o.m14077l(c2835bM14076b, this.f12765n.m14075a());
                return;
            }
            AbstractDialogInterfaceOnCancelListenerC3082Y abstractDialogInterfaceOnCancelListenerC3082Y4 = this.f12766o;
            Dialog dialogM13363q = abstractDialogInterfaceOnCancelListenerC3082Y4.f12770r.m13363q(abstractDialogInterfaceOnCancelListenerC3082Y4.m14161b(), abstractDialogInterfaceOnCancelListenerC3082Y4);
            AbstractDialogInterfaceOnCancelListenerC3082Y abstractDialogInterfaceOnCancelListenerC3082Y5 = this.f12766o;
            abstractDialogInterfaceOnCancelListenerC3082Y5.f12770r.m13364r(abstractDialogInterfaceOnCancelListenerC3082Y5.m14161b().getApplicationContext(), new C3080W(this, dialogM13363q));
        }
    }
}
