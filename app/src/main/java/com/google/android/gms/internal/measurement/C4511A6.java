package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.A6 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4511A6 implements InterfaceC4962z6 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC4843m4 f20914a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC4843m4 f20915b;

    static {
        C4789g4 c4789g4M24602b = new C4789g4(AbstractC4744b4.m24391a("com.google.android.gms.measurement")).m24601a().m24602b();
        c4789g4M24602b.m24604d("measurement.set_default_event_parameters_with_backfill.client.dev", false);
        c4789g4M24602b.m24604d("measurement.set_default_event_parameters_with_backfill.service", true);
        c4789g4M24602b.m24603c("measurement.id.set_default_event_parameters.fix_service_request_ordering", 0L);
        f20914a = c4789g4M24602b.m24604d("measurement.set_default_event_parameters.fix_app_update_logging", true);
        f20915b = c4789g4M24602b.m24604d("measurement.set_default_event_parameters.fix_service_request_ordering", false);
        c4789g4M24602b.m24604d("measurement.set_default_event_parameters.fix_subsequent_launches", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4962z6
    /* JADX INFO: renamed from: a */
    public final boolean mo23527a() {
        return ((Boolean) f20914a.m24667d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4962z6
    /* JADX INFO: renamed from: c */
    public final boolean mo23528c() {
        return ((Boolean) f20915b.m24667d()).booleanValue();
    }
}
