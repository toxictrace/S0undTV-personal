package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.I4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC5036I4 implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ long f21908n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ C5066M4 f21909o;

    RunnableC5036I4(C5066M4 c5066m4, long j8) {
        this.f21908n = j8;
        Objects.requireNonNull(c5066m4);
        this.f21909o = c5066m4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5066M4 c5066m4 = this.f21909o;
        c5066m4.f21719a.m25407M().m25182k(this.f21908n);
        c5066m4.f21965e = null;
    }
}
