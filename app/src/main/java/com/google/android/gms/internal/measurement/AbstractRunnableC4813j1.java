package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractRunnableC4813j1 implements Runnable {

    /* JADX INFO: renamed from: n */
    final long f21414n;

    /* JADX INFO: renamed from: o */
    final long f21415o;

    /* JADX INFO: renamed from: p */
    final boolean f21416p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ C4912u1 f21417q;

    AbstractRunnableC4813j1(C4912u1 c4912u1, boolean z8) {
        Objects.requireNonNull(c4912u1);
        this.f21417q = c4912u1;
        this.f21414n = c4912u1.f21587b.mo23442a();
        this.f21415o = c4912u1.f21587b.mo23444c();
        this.f21416p = z8;
    }

    /* JADX INFO: renamed from: a */
    abstract void mo23847a();

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f21417q.m24948i()) {
            mo23918b();
            return;
        }
        try {
            mo23847a();
        } catch (Exception e9) {
            this.f21417q.m24946g(e9, false, this.f21416p);
            mo23918b();
        }
    }

    /* JADX INFO: renamed from: b */
    protected void mo23918b() {
    }
}
