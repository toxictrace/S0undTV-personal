package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c7 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4756c7 implements InterfaceC4747b7 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC4843m4 f21311a;

    static {
        C4789g4 c4789g4M24602b = new C4789g4(AbstractC4744b4.m24391a("com.google.android.gms.measurement")).m24601a().m24602b();
        c4789g4M24602b.m24604d("measurement.sdk.collection.enable_extend_user_property_size", true);
        f21311a = c4789g4M24602b.m24604d("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        c4789g4M24602b.m24603c("measurement.id.sdk.collection.last_deep_link_referrer2", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4747b7
    /* JADX INFO: renamed from: a */
    public final boolean mo24420a() {
        return ((Boolean) f21311a.m24667d()).booleanValue();
    }
}
