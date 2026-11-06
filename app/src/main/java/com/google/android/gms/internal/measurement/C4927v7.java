package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v7 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4927v7 implements InterfaceC4918u7 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC4843m4 f21682a;

    static {
        C4789g4 c4789g4M24602b = new C4789g4(AbstractC4744b4.m24391a("com.google.android.gms.measurement")).m24601a().m24602b();
        f21682a = c4789g4M24602b.m24604d("measurement.session_stitching_token_enabled", false);
        c4789g4M24602b.m24604d("measurement.link_sst_to_sid", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4918u7
    /* JADX INFO: renamed from: a */
    public final boolean mo24982a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4918u7
    /* JADX INFO: renamed from: c */
    public final boolean mo24983c() {
        return ((Boolean) f21682a.m24667d()).booleanValue();
    }
}
