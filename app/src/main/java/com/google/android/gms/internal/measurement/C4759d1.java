package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4759d1 extends AbstractRunnableC4813j1 {

    /* JADX INFO: renamed from: r */
    final /* synthetic */ String f21314r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ String f21315s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ boolean f21316t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ BinderC4902t0 f21317u;

    /* JADX INFO: renamed from: v */
    final /* synthetic */ C4912u1 f21318v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C4759d1(C4912u1 c4912u1, String str, String str2, boolean z8, BinderC4902t0 binderC4902t0) {
        super(c4912u1, true);
        this.f21314r = str;
        this.f21315s = str2;
        this.f21316t = z8;
        this.f21317u = binderC4902t0;
        Objects.requireNonNull(c4912u1);
        this.f21318v = c4912u1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC4813j1
    /* JADX INFO: renamed from: a */
    final void mo23847a() {
        ((InterfaceC4929w0) AbstractC3261n.m14643j(this.f21318v.m24949j())).getUserProperties(this.f21314r, this.f21315s, this.f21316t, this.f21317u);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC4813j1
    /* JADX INFO: renamed from: b */
    protected final void mo23918b() {
        this.f21317u.mo24848M(null);
    }
}
