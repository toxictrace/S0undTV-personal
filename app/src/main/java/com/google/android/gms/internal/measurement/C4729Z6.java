package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.Z6 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4729Z6 implements InterfaceC4721Y6 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC4843m4 f21285a;

    static {
        C4789g4 c4789g4M24602b = new C4789g4(AbstractC4744b4.m24391a("com.google.android.gms.measurement")).m24601a().m24602b();
        c4789g4M24602b.m24604d("measurement.gmscore_feature_tracking", true);
        f21285a = c4789g4M24602b.m24604d("measurement.gmscore_client_telemetry", false);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4721Y6
    /* JADX INFO: renamed from: a */
    public final boolean mo24193a() {
        return ((Boolean) f21285a.m24667d()).booleanValue();
    }
}
