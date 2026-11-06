package com.google.android.gms.measurement.internal;

import java.util.Objects;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.Q2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5092Q2 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a */
    private final String f22028a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C5112T2 f22029b;

    public C5092Q2(C5112T2 c5112t2, String str) {
        Objects.requireNonNull(c5112t2);
        this.f22029b = c5112t2;
        AbstractC3261n.m14643j(str);
        this.f22028a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        this.f22029b.f21719a.mo25154a().m25587o().m25571b(this.f22028a, th);
    }
}
