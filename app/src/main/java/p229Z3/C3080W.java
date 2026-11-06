package p229Z3;

import android.app.Dialog;

/* JADX INFO: renamed from: Z3.W */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3080W extends AbstractC3063E {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Dialog f12763a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ RunnableC3081X f12764b;

    C3080W(RunnableC3081X runnableC3081X, Dialog dialog) {
        this.f12764b = runnableC3081X;
        this.f12763a = dialog;
    }

    @Override // p229Z3.AbstractC3063E
    /* JADX INFO: renamed from: a */
    public final void mo14053a() {
        this.f12764b.f12766o.m14078o();
        if (this.f12763a.isShowing()) {
            this.f12763a.dismiss();
        }
    }
}
