package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.G4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC5020G4 implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ C5004E4 f21887n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ C5004E4 f21888o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ long f21889p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ boolean f21890q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ C5066M4 f21891r;

    RunnableC5020G4(C5066M4 c5066m4, C5004E4 c5004e4, C5004E4 c5004e5, long j8, boolean z8) {
        this.f21887n = c5004e4;
        this.f21888o = c5004e5;
        this.f21889p = j8;
        this.f21890q = z8;
        Objects.requireNonNull(c5066m4);
        this.f21891r = c5066m4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21891r.m25281B(this.f21887n, this.f21888o, this.f21889p, this.f21890q, null);
    }
}
