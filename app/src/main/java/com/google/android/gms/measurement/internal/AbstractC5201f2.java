package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.f2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5201f2 extends AbstractC5001E1 {

    /* JADX INFO: renamed from: b */
    private boolean f22394b;

    AbstractC5201f2(C5140X2 c5140x2) {
        super(c5140x2);
        this.f21719a.m25415k();
    }

    /* JADX INFO: renamed from: i */
    final boolean m25483i() {
        return this.f22394b;
    }

    /* JADX INFO: renamed from: j */
    protected final void m25484j() {
        if (!m25483i()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m25485k() {
        if (this.f22394b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (mo25197m()) {
            return;
        }
        this.f21719a.m25416l();
        this.f22394b = true;
    }

    /* JADX INFO: renamed from: l */
    public final void m25486l() {
        if (this.f22394b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        mo25198n();
        this.f21719a.m25416l();
        this.f22394b = true;
    }

    /* JADX INFO: renamed from: m */
    protected abstract boolean mo25197m();

    /* JADX INFO: renamed from: n */
    protected void mo25198n() {
    }
}
