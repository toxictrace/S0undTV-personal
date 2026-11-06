package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.F5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC5013F5 implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ long f21869n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ C5074N5 f21870o;

    RunnableC5013F5(C5074N5 c5074n5, long j8) {
        this.f21869n = j8;
        Objects.requireNonNull(c5074n5);
        this.f21870o = c5074n5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21870o.m25303s(this.f21869n);
    }
}
