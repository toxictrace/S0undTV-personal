package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.V0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class BinderC4691V0 extends AbstractBinderC4514B0 {

    /* JADX INFO: renamed from: d */
    final /* synthetic */ Runnable f21192d;

    BinderC4691V0(C4699W0 c4699w0, Runnable runnable) {
        this.f21192d = runnable;
        Objects.requireNonNull(c4699w0);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4523C0
    /* JADX INFO: renamed from: f */
    public final void mo23506f() {
        this.f21192d.run();
    }
}
