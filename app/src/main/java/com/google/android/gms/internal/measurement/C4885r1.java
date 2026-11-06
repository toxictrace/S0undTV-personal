package com.google.android.gms.internal.measurement;

import android.app.Activity;
import java.util.Objects;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4885r1 extends AbstractRunnableC4813j1 {

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Activity f21554r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ C4903t1 f21555s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C4885r1(C4903t1 c4903t1, Activity activity) {
        super(c4903t1.f21574n, true);
        this.f21554r = activity;
        Objects.requireNonNull(c4903t1);
        this.f21555s = c4903t1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC4813j1
    /* JADX INFO: renamed from: a */
    final void mo23847a() {
        ((InterfaceC4929w0) AbstractC3261n.m14643j(this.f21555s.f21574n.m24949j())).onActivityDestroyedByScionActivityInfo(C4604L0.m23760d(this.f21554r), this.f21415o);
    }
}
