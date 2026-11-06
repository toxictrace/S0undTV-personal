package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.b6 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5173b6 extends AbstractC5136W5 {

    /* JADX INFO: renamed from: c */
    private boolean f22218c;

    AbstractC5173b6(C5293q6 c5293q6) {
        super(c5293q6);
        this.f22118b.m25654e0();
    }

    /* JADX INFO: renamed from: i */
    final boolean m25431i() {
        return this.f22218c;
    }

    /* JADX INFO: renamed from: j */
    protected final void m25432j() {
        if (!m25431i()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m25433k() {
        if (this.f22218c) {
            throw new IllegalStateException("Can't initialize twice");
        }
        mo25191l();
        this.f22118b.m25655f0();
        this.f22218c = true;
    }

    /* JADX INFO: renamed from: l */
    protected abstract boolean mo25191l();
}
