package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC5358z implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f22906n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ long f22907o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ C4984C0 f22908p;

    RunnableC5358z(C4984C0 c4984c0, String str, long j8) {
        this.f22906n = str;
        this.f22907o = j8;
        Objects.requireNonNull(c4984c0);
        this.f22908p = c4984c0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f22908p.m25184m(this.f22906n, this.f22907o);
    }
}
