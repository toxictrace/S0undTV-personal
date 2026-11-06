package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.R0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4657R0 extends AbstractRunnableC4813j1 {

    /* JADX INFO: renamed from: r */
    final /* synthetic */ C4604L0 f21147r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ String f21148s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ String f21149t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ C4912u1 f21150u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C4657R0(C4912u1 c4912u1, C4604L0 c4604l0, String str, String str2) {
        super(c4912u1, true);
        this.f21147r = c4604l0;
        this.f21148s = str;
        this.f21149t = str2;
        Objects.requireNonNull(c4912u1);
        this.f21150u = c4912u1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC4813j1
    /* JADX INFO: renamed from: a */
    final void mo23847a() {
        ((InterfaceC4929w0) AbstractC3261n.m14643j(this.f21150u.m24949j())).setCurrentScreenByScionActivityInfo(this.f21147r, this.f21148s, this.f21149t, this.f21414n);
    }
}
