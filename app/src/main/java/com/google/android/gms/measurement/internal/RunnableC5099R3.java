package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.R3 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC5099R3 implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f22042n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f22043o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ long f22044p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Bundle f22045q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ boolean f22046r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ boolean f22047s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ boolean f22048t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ String f22049u;

    /* JADX INFO: renamed from: v */
    final /* synthetic */ C5347x4 f22050v;

    RunnableC5099R3(C5347x4 c5347x4, String str, String str2, long j8, Bundle bundle, boolean z8, boolean z9, boolean z10, String str3) {
        this.f22042n = str;
        this.f22043o = str2;
        this.f22044p = j8;
        this.f22045q = bundle;
        this.f22046r = z8;
        this.f22047s = z9;
        this.f22048t = z10;
        this.f22049u = str3;
        Objects.requireNonNull(c5347x4);
        this.f22050v = c5347x4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f22050v.m26044v(this.f22042n, this.f22043o, this.f22044p, this.f22045q, this.f22046r, this.f22047s, this.f22048t, this.f22049u);
    }
}
