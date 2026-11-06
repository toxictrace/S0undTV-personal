package p239a4;

import android.content.Intent;
import p229Z3.InterfaceC3094h;

/* JADX INFO: renamed from: a4.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3210A extends AbstractDialogInterfaceOnClickListenerC3211B {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Intent f13072n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ InterfaceC3094h f13073o;

    C3210A(Intent intent, InterfaceC3094h interfaceC3094h, int i8) {
        this.f13072n = intent;
        this.f13073o = interfaceC3094h;
    }

    @Override // p239a4.AbstractDialogInterfaceOnClickListenerC3211B
    /* JADX INFO: renamed from: a */
    public final void mo14491a() {
        Intent intent = this.f13072n;
        if (intent != null) {
            this.f13073o.startActivityForResult(intent, 2);
        }
    }
}
