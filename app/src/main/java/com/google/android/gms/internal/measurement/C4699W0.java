package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.W0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4699W0 extends AbstractRunnableC4813j1 {

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Runnable f21247r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ C4912u1 f21248s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C4699W0(C4912u1 c4912u1, Runnable runnable) {
        super(c4912u1, true);
        this.f21247r = runnable;
        Objects.requireNonNull(c4912u1);
        this.f21248s = c4912u1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC4813j1
    /* JADX INFO: renamed from: a */
    final void mo23847a() {
        ((InterfaceC4929w0) AbstractC3261n.m14643j(this.f21248s.m24949j())).retrieveAndUploadBatches(new BinderC4691V0(this, this.f21247r));
    }
}
