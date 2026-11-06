package p226Z0;

import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: Z0.W */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3007W extends AbstractC2989D {

    /* JADX INFO: renamed from: b */
    private final long f12546b;

    public C3007W(InterfaceC3033t interfaceC3033t, long j8) {
        super(interfaceC3033t);
        AbstractC1315o.m5650d(interfaceC3033t.getPosition() >= j8);
        this.f12546b = j8;
    }

    @Override // p226Z0.AbstractC2989D, p226Z0.InterfaceC3033t
    /* JADX INFO: renamed from: b */
    public long mo13826b() {
        return super.mo13826b() - this.f12546b;
    }

    @Override // p226Z0.AbstractC2989D, p226Z0.InterfaceC3033t
    /* JADX INFO: renamed from: f */
    public long mo13830f() {
        return super.mo13830f() - this.f12546b;
    }

    @Override // p226Z0.AbstractC2989D, p226Z0.InterfaceC3033t
    public long getPosition() {
        return super.getPosition() - this.f12546b;
    }
}
