package com.google.android.gms.internal.measurement;

import android.support.v4.media.session.AbstractC3307b;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.F5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4555F5 implements InterfaceC4618M5 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4519B5 f20953a;

    /* JADX INFO: renamed from: b */
    private final AbstractC4712X5 f20954b;

    /* JADX INFO: renamed from: c */
    private final boolean f20955c = false;

    /* JADX INFO: renamed from: d */
    private final AbstractC4653Q4 f20956d;

    private C4555F5(AbstractC4712X5 abstractC4712X5, AbstractC4653Q4 abstractC4653Q4, InterfaceC4519B5 interfaceC4519B5) {
        this.f20954b = abstractC4712X5;
        this.f20956d = abstractC4653Q4;
        this.f20953a = interfaceC4519B5;
    }

    /* JADX INFO: renamed from: j */
    static C4555F5 m23653j(AbstractC4712X5 abstractC4712X5, AbstractC4653Q4 abstractC4653Q4, InterfaceC4519B5 interfaceC4519B5) {
        return new C4555F5(abstractC4712X5, abstractC4653Q4, interfaceC4519B5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4618M5
    /* JADX INFO: renamed from: a */
    public final Object mo23633a() {
        InterfaceC4519B5 interfaceC4519B5 = this.f20953a;
        return interfaceC4519B5 instanceof AbstractC4745b5 ? ((AbstractC4745b5) interfaceC4519B5).m24407l() : interfaceC4519B5.mo23560b().mo23525n();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4618M5
    /* JADX INFO: renamed from: b */
    public final int mo23634b(Object obj) {
        int iM24188g = ((AbstractC4745b5) obj).zzc.m24188g();
        if (!this.f20955c) {
            return iM24188g;
        }
        AbstractC3307b.m14783a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4618M5
    /* JADX INFO: renamed from: c */
    public final void mo23635c(Object obj, Object obj2) {
        AbstractC4636O5.m23890d(this.f20954b, obj, obj2);
        if (this.f20955c) {
            AbstractC4636O5.m23889c(this.f20956d, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4618M5
    /* JADX INFO: renamed from: d */
    public final int mo23636d(Object obj) {
        int iHashCode = ((AbstractC4745b5) obj).zzc.hashCode();
        if (!this.f20955c) {
            return iHashCode;
        }
        AbstractC3307b.m14783a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4618M5
    /* JADX INFO: renamed from: e */
    public final boolean mo23637e(Object obj) {
        AbstractC3307b.m14783a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4618M5
    /* JADX INFO: renamed from: f */
    public final void mo23638f(Object obj) {
        this.f20954b.mo24073b(obj);
        this.f20956d.mo23950a(obj);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4618M5
    /* JADX INFO: renamed from: g */
    public final void mo23639g(Object obj, byte[] bArr, int i8, int i9, C4924v4 c4924v4) {
        AbstractC4745b5 abstractC4745b5 = (AbstractC4745b5) obj;
        if (abstractC4745b5.zzc == C4720Y5.m24181a()) {
            abstractC4745b5.zzc = C4720Y5.m24182b();
        }
        AbstractC3307b.m14783a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4618M5
    /* JADX INFO: renamed from: h */
    public final void mo23640h(Object obj, InterfaceC4827k6 interfaceC4827k6) {
        AbstractC3307b.m14783a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4618M5
    /* JADX INFO: renamed from: i */
    public final boolean mo23641i(Object obj, Object obj2) {
        if (!((AbstractC4745b5) obj).zzc.equals(((AbstractC4745b5) obj2).zzc)) {
            return false;
        }
        if (!this.f20955c) {
            return true;
        }
        AbstractC3307b.m14783a(obj);
        throw null;
    }
}
