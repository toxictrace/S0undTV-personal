package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.M6 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4619M6 implements InterfaceC4610L6 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC4843m4 f21031a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC4843m4 f21032b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC4843m4 f21033c;

    static {
        C4789g4 c4789g4M24602b = new C4789g4(AbstractC4744b4.m24391a("com.google.android.gms.measurement")).m24601a().m24602b();
        c4789g4M24602b.m24604d("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        f21031a = c4789g4M24602b.m24604d("measurement.audience.refresh_event_count_filters_timestamp", false);
        f21032b = c4789g4M24602b.m24604d("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        f21033c = c4789g4M24602b.m24604d("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4610L6
    /* JADX INFO: renamed from: a */
    public final boolean mo23785a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4610L6
    /* JADX INFO: renamed from: b */
    public final boolean mo23786b() {
        return ((Boolean) f21032b.m24667d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4610L6
    /* JADX INFO: renamed from: c */
    public final boolean mo23787c() {
        return ((Boolean) f21031a.m24667d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4610L6
    /* JADX INFO: renamed from: d */
    public final boolean mo23788d() {
        return ((Boolean) f21033c.m24667d()).booleanValue();
    }
}
