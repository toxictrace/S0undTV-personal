package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.m3 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC5258m3 implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ C5015G f22537n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ C4982B6 f22538o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ BinderC5362z3 f22539p;

    RunnableC5258m3(BinderC5362z3 binderC5362z3, C5015G c5015g, C4982B6 c4982b6) {
        this.f22537n = c5015g;
        this.f22538o = c4982b6;
        Objects.requireNonNull(binderC5362z3);
        this.f22539p = binderC5362z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5015G c5015g = this.f22537n;
        C4982B6 c4982b6 = this.f22538o;
        BinderC5362z3 binderC5362z3 = this.f22539p;
        binderC5362z3.m26085l0(binderC5362z3.m26086m0(c5015g, c4982b6), c4982b6);
    }
}
