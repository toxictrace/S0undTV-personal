package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.H */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4567H implements InterfaceC4576I {

    /* JADX INFO: renamed from: a */
    private final C4676T1 f20965a;

    /* JADX INFO: renamed from: b */
    private final String f20966b;

    public C4567H(C4676T1 c4676t1, String str) {
        this.f20965a = c4676t1;
        this.f20966b = str;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4576I
    /* JADX INFO: renamed from: a */
    public final C4676T1 mo23659a(InterfaceC4883r interfaceC4883r) {
        C4676T1 c4676t1M23998c = this.f20965a.m23998c();
        c4676t1M23998c.m24001f(this.f20966b, interfaceC4883r);
        return c4676t1M23998c;
    }
}
