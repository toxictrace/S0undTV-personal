package com.google.android.gms.internal.measurement;

import android.app.Activity;
import java.util.Objects;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4876q1 extends AbstractRunnableC4813j1 {

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Activity f21533r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ BinderC4902t0 f21534s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ C4903t1 f21535t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C4876q1(C4903t1 c4903t1, Activity activity, BinderC4902t0 binderC4902t0) {
        super(c4903t1.f21574n, true);
        this.f21533r = activity;
        this.f21534s = binderC4902t0;
        Objects.requireNonNull(c4903t1);
        this.f21535t = c4903t1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC4813j1
    /* JADX INFO: renamed from: a */
    final void mo23847a() {
        ((InterfaceC4929w0) AbstractC3261n.m14643j(this.f21535t.f21574n.m24949j())).onActivitySaveInstanceStateByScionActivityInfo(C4604L0.m23760d(this.f21533r), this.f21534s, this.f21415o);
    }
}
