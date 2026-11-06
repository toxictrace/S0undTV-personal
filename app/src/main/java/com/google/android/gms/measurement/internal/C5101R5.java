package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.util.InterfaceC4470e;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.R5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5101R5 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4470e f22053a;

    /* JADX INFO: renamed from: b */
    private long f22054b;

    public C5101R5(InterfaceC4470e interfaceC4470e) {
        AbstractC3261n.m14643j(interfaceC4470e);
        this.f22053a = interfaceC4470e;
    }

    /* JADX INFO: renamed from: a */
    public final void m25358a() {
        this.f22054b = this.f22053a.mo23444c();
    }

    /* JADX INFO: renamed from: b */
    public final void m25359b() {
        this.f22054b = 0L;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m25360c(long j8) {
        return this.f22054b == 0 || this.f22053a.mo23444c() - this.f22054b >= 3600000;
    }
}
