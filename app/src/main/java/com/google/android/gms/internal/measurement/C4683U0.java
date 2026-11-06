package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.U0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4683U0 extends AbstractRunnableC4813j1 {

    /* JADX INFO: renamed from: r */
    final /* synthetic */ String f21178r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ C4912u1 f21179s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C4683U0(C4912u1 c4912u1, String str) {
        super(c4912u1, true);
        this.f21178r = str;
        Objects.requireNonNull(c4912u1);
        this.f21179s = c4912u1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC4813j1
    /* JADX INFO: renamed from: a */
    final void mo23847a() {
        ((InterfaceC4929w0) AbstractC3261n.m14643j(this.f21179s.m24949j())).endAdUnitExposure(this.f21178r, this.f21415o);
    }
}
