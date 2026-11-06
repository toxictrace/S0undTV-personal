package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import java.util.Objects;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.O0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4631O0 extends AbstractRunnableC4813j1 {

    /* JADX INFO: renamed from: r */
    final /* synthetic */ String f21110r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ String f21111s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ Bundle f21112t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ C4912u1 f21113u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C4631O0(C4912u1 c4912u1, String str, String str2, Bundle bundle) {
        super(c4912u1, true);
        this.f21110r = str;
        this.f21111s = str2;
        this.f21112t = bundle;
        Objects.requireNonNull(c4912u1);
        this.f21113u = c4912u1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC4813j1
    /* JADX INFO: renamed from: a */
    final void mo23847a() {
        ((InterfaceC4929w0) AbstractC3261n.m14643j(this.f21113u.m24949j())).clearConditionalUserProperty(this.f21110r, this.f21111s, this.f21112t);
    }
}
