package p239a4;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: renamed from: a4.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3277z extends AbstractDialogInterfaceOnClickListenerC3211B {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Intent f13245n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Activity f13246o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ int f13247p;

    C3277z(Intent intent, Activity activity, int i8) {
        this.f13245n = intent;
        this.f13246o = activity;
        this.f13247p = i8;
    }

    @Override // p239a4.AbstractDialogInterfaceOnClickListenerC3211B
    /* JADX INFO: renamed from: a */
    public final void mo14491a() {
        Intent intent = this.f13245n;
        if (intent != null) {
            this.f13246o.startActivityForResult(intent, this.f13247p);
        }
    }
}
