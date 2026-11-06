package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.g4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC5211g4 implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Boolean f22433n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ C5347x4 f22434o;

    RunnableC5211g4(C5347x4 c5347x4, Boolean bool) {
        this.f22433n = bool;
        Objects.requireNonNull(c5347x4);
        this.f22434o = c5347x4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f22434o.m26015W(this.f22433n, true);
    }
}
