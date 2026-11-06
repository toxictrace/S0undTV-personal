package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC5158a implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f22193n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ long f22194o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ C4984C0 f22195p;

    RunnableC5158a(C4984C0 c4984c0, String str, long j8) {
        this.f22193n = str;
        this.f22194o = j8;
        Objects.requireNonNull(c4984c0);
        this.f22195p = c4984c0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f22195p.m25183l(this.f22193n, this.f22194o);
    }
}
