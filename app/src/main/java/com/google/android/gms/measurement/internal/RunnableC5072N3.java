package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.N3 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC5072N3 implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ C5347x4 f21978n;

    RunnableC5072N3(C5347x4 c5347x4) {
        Objects.requireNonNull(c5347x4);
        this.f21978n = c5347x4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21978n.f22872r.m25259a();
    }
}
