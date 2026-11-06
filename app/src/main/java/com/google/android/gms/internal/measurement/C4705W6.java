package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.W6 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4705W6 implements InterfaceC4697V6 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC4843m4 f21252a;

    static {
        C4789g4 c4789g4M24602b = new C4789g4(AbstractC4744b4.m24391a("com.google.android.gms.measurement")).m24601a().m24602b();
        c4789g4M24602b.m24604d("measurement.gbraid_campaign.gbraid.client", true);
        f21252a = c4789g4M24602b.m24604d("measurement.gbraid_campaign.stop_lgclid", false);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4697V6
    /* JADX INFO: renamed from: a */
    public final boolean mo24047a() {
        return ((Boolean) f21252a.m24667d()).booleanValue();
    }
}
