package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.j5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC5236j5 implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ComponentName f22497n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ServiceConnectionC5292q5 f22498o;

    RunnableC5236j5(ServiceConnectionC5292q5 serviceConnectionC5292q5, ComponentName componentName) {
        this.f22497n = componentName;
        Objects.requireNonNull(serviceConnectionC5292q5);
        this.f22498o = serviceConnectionC5292q5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f22498o.f22634c.m25949K(this.f22497n);
    }
}
