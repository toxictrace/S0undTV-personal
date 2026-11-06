package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.j4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC5235j4 implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ C5003E3 f22493n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ long f22494o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ boolean f22495p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ C5347x4 f22496q;

    RunnableC5235j4(C5347x4 c5347x4, C5003E3 c5003e3, long j8, boolean z8) {
        this.f22493n = c5003e3;
        this.f22494o = j8;
        this.f22495p = z8;
        Objects.requireNonNull(c5347x4);
        this.f22496q = c5347x4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5347x4 c5347x4 = this.f22496q;
        C5003E3 c5003e3 = this.f22493n;
        c5347x4.m26030o(c5003e3);
        c5347x4.m26016X(c5003e3, this.f22494o, false, this.f22495p);
    }
}
