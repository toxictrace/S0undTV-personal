package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.E5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC5005E5 implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ long f21855n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ C5074N5 f21856o;

    RunnableC5005E5(C5074N5 c5074n5, long j8) {
        this.f21855n = j8;
        Objects.requireNonNull(c5074n5);
        this.f21856o = c5074n5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21856o.m25302r(this.f21855n);
    }
}
