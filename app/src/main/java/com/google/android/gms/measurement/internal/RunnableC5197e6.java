package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.e6 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC5197e6 implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ C5301r6 f22390n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ C5293q6 f22391o;

    RunnableC5197e6(C5293q6 c5293q6, C5301r6 c5301r6) {
        this.f22390n = c5301r6;
        Objects.requireNonNull(c5293q6);
        this.f22391o = c5293q6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5293q6 c5293q6 = this.f22391o;
        c5293q6.m25685u0(this.f22390n);
        c5293q6.m25625A0();
    }
}
