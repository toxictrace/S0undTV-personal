package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import java.util.Objects;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4804i1 extends AbstractRunnableC4813j1 {

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Long f21371r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ String f21372s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ String f21373t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ Bundle f21374u;

    /* JADX INFO: renamed from: v */
    final /* synthetic */ boolean f21375v;

    /* JADX INFO: renamed from: w */
    final /* synthetic */ boolean f21376w;

    /* JADX INFO: renamed from: x */
    final /* synthetic */ C4912u1 f21377x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C4804i1(C4912u1 c4912u1, Long l8, String str, String str2, Bundle bundle, boolean z8, boolean z9) {
        super(c4912u1, true);
        this.f21371r = l8;
        this.f21372s = str;
        this.f21373t = str2;
        this.f21374u = bundle;
        this.f21375v = z8;
        this.f21376w = z9;
        Objects.requireNonNull(c4912u1);
        this.f21377x = c4912u1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC4813j1
    /* JADX INFO: renamed from: a */
    final void mo23847a() {
        Long l8 = this.f21371r;
        ((InterfaceC4929w0) AbstractC3261n.m14643j(this.f21377x.m24949j())).logEvent(this.f21372s, this.f21373t, this.f21374u, this.f21375v, this.f21376w, l8 == null ? this.f21414n : l8.longValue());
    }
}
