package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.F4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC5012F4 implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Bundle f21864n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ C5004E4 f21865o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ C5004E4 f21866p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ long f21867q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ C5066M4 f21868r;

    RunnableC5012F4(C5066M4 c5066m4, Bundle bundle, C5004E4 c5004e4, C5004E4 c5004e5, long j8) {
        this.f21864n = bundle;
        this.f21865o = c5004e4;
        this.f21866p = c5004e5;
        this.f21867q = j8;
        Objects.requireNonNull(c5066m4);
        this.f21868r = c5066m4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21868r.m25280A(this.f21864n, this.f21865o, this.f21866p, this.f21867q);
    }
}
