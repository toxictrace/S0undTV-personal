package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.B3 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC4979B3 extends AbstractC4971A3 {

    /* JADX INFO: renamed from: b */
    private boolean f21746b;

    AbstractC4979B3(C5140X2 c5140x2) {
        super(c5140x2);
        this.f21719a.m25415k();
    }

    /* JADX INFO: renamed from: i */
    protected abstract boolean mo25148i();

    /* JADX INFO: renamed from: k */
    final boolean m25170k() {
        return this.f21746b;
    }

    /* JADX INFO: renamed from: l */
    protected final void m25171l() {
        if (!m25170k()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m25172m() {
        if (this.f21746b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (mo25148i()) {
            return;
        }
        this.f21719a.m25416l();
        this.f21746b = true;
    }

    /* JADX INFO: renamed from: n */
    public final void m25173n() {
        if (this.f21746b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        mo25169j();
        this.f21719a.m25416l();
        this.f21746b = true;
    }

    /* JADX INFO: renamed from: j */
    protected void mo25169j() {
    }
}
