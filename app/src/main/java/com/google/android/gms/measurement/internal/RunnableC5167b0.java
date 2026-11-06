package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.b0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC5167b0 implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ long f22206n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ C4984C0 f22207o;

    RunnableC5167b0(C4984C0 c4984c0, long j8) {
        this.f22206n = j8;
        Objects.requireNonNull(c4984c0);
        this.f22207o = c4984c0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f22207o.m25185n(this.f22206n);
    }
}
