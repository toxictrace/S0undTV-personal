package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y7 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4954y7 implements InterfaceC4945x7 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC4843m4 f21694a;

    static {
        C4789g4 c4789g4M24602b = new C4789g4(AbstractC4744b4.m24391a("com.google.android.gms.measurement")).m24601a().m24602b();
        f21694a = c4789g4M24602b.m24604d("measurement.client.sessions.enable_fix_background_engagement", false);
        c4789g4M24602b.m24604d("measurement.client.sessions.enable_pause_engagement_in_background", true);
        c4789g4M24602b.m24603c("measurement.id.client.sessions.enable_fix_background_engagement", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4945x7
    /* JADX INFO: renamed from: a */
    public final boolean mo25079a() {
        return ((Boolean) f21694a.m24667d()).booleanValue();
    }
}
