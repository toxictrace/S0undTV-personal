package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x6 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4944x6 implements InterfaceC4935w6 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC4843m4 f21689a;

    static {
        C4789g4 c4789g4M24602b = new C4789g4(AbstractC4744b4.m24391a("com.google.android.gms.measurement")).m24601a().m24602b();
        c4789g4M24602b.m24604d("measurement.client.3p_consent_state_v1", true);
        f21689a = c4789g4M24602b.m24603c("measurement.service.storage_consent_support_version", 203600L);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4935w6
    /* JADX INFO: renamed from: a */
    public final long mo25066a() {
        return ((Long) f21689a.m24667d()).longValue();
    }
}
