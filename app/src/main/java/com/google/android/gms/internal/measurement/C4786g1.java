package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4786g1 extends AbstractRunnableC4813j1 {

    /* JADX INFO: renamed from: r */
    final /* synthetic */ String f21351r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ BinderC4902t0 f21352s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ C4912u1 f21353t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C4786g1(C4912u1 c4912u1, String str, BinderC4902t0 binderC4902t0) {
        super(c4912u1, true);
        this.f21351r = str;
        this.f21352s = binderC4902t0;
        Objects.requireNonNull(c4912u1);
        this.f21353t = c4912u1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC4813j1
    /* JADX INFO: renamed from: a */
    final void mo23847a() {
        ((InterfaceC4929w0) AbstractC3261n.m14643j(this.f21353t.m24949j())).getMaxUserProperties(this.f21351r, this.f21352s);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC4813j1
    /* JADX INFO: renamed from: b */
    protected final void mo23918b() {
        this.f21352s.mo24848M(null);
    }
}
