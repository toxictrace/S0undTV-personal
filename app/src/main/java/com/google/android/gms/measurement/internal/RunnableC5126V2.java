package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.V2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC5126V2 implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ C5019G3 f22102n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ C5140X2 f22103o;

    RunnableC5126V2(C5140X2 c5140x2, C5019G3 c5019g3) {
        this.f22102n = c5019g3;
        Objects.requireNonNull(c5140x2);
        this.f22103o = c5140x2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5140X2 c5140x2 = this.f22103o;
        C5019G3 c5019g3 = this.f22102n;
        c5140x2.m25420p(c5019g3);
        c5140x2.m25421v(c5019g3.f21883d);
    }
}
