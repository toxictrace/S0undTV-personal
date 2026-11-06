package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.S3 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC5106S3 implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f22062n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f22063o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Object f22064p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ long f22065q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ C5347x4 f22066r;

    RunnableC5106S3(C5347x4 c5347x4, String str, String str2, Object obj, long j8) {
        this.f22062n = str;
        this.f22063o = str2;
        this.f22064p = obj;
        this.f22065q = j8;
        Objects.requireNonNull(c5347x4);
        this.f22066r = c5347x4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f22066r.m25994B(this.f22062n, this.f22063o, this.f22064p, this.f22065q);
    }
}
