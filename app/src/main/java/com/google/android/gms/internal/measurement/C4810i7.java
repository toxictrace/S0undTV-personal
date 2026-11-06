package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i7 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4810i7 implements InterfaceC4801h7 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC4843m4 f21403a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC4843m4 f21404b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC4843m4 f21405c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC4843m4 f21406d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC4843m4 f21407e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC4843m4 f21408f;

    /* JADX INFO: renamed from: g */
    public static final AbstractC4843m4 f21409g;

    /* JADX INFO: renamed from: h */
    public static final AbstractC4843m4 f21410h;

    static {
        C4789g4 c4789g4M24602b = new C4789g4(AbstractC4744b4.m24391a("com.google.android.gms.measurement")).m24601a().m24602b();
        c4789g4M24602b.m24604d("measurement.rb.attribution.ad_campaign_info", true);
        c4789g4M24602b.m24604d("measurement.rb.attribution.service.bundle_on_backgrounded", true);
        f21403a = c4789g4M24602b.m24604d("measurement.rb.attribution.client2", true);
        f21404b = c4789g4M24602b.m24604d("measurement.rb.attribution.followup1.service", false);
        c4789g4M24602b.m24604d("measurement.rb.attribution.client.get_trigger_uris_async", true);
        f21405c = c4789g4M24602b.m24604d("measurement.rb.attribution.service.trigger_uris_high_priority", true);
        c4789g4M24602b.m24604d("measurement.rb.attribution.index_out_of_bounds_fix", true);
        f21406d = c4789g4M24602b.m24604d("measurement.rb.attribution.service.enable_max_trigger_uris_queried_at_once", true);
        f21407e = c4789g4M24602b.m24604d("measurement.rb.attribution.retry_disposition", false);
        f21408f = c4789g4M24602b.m24604d("measurement.rb.attribution.service", true);
        f21409g = c4789g4M24602b.m24604d("measurement.rb.attribution.enable_trigger_redaction", true);
        f21410h = c4789g4M24602b.m24604d("measurement.rb.attribution.uuid_generation", true);
        c4789g4M24602b.m24603c("measurement.id.rb.attribution.retry_disposition", 0L);
        c4789g4M24602b.m24604d("measurement.rb.attribution.improved_retry", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4801h7
    /* JADX INFO: renamed from: a */
    public final boolean mo24631a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4801h7
    /* JADX INFO: renamed from: b */
    public final boolean mo24632b() {
        return ((Boolean) f21404b.m24667d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4801h7
    /* JADX INFO: renamed from: c */
    public final boolean mo24633c() {
        return ((Boolean) f21403a.m24667d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4801h7
    /* JADX INFO: renamed from: d */
    public final boolean mo24634d() {
        return ((Boolean) f21405c.m24667d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4801h7
    /* JADX INFO: renamed from: e */
    public final boolean mo24635e() {
        return ((Boolean) f21407e.m24667d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4801h7
    /* JADX INFO: renamed from: f */
    public final boolean mo24636f() {
        return ((Boolean) f21406d.m24667d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4801h7
    /* JADX INFO: renamed from: g */
    public final boolean mo24637g() {
        return ((Boolean) f21410h.m24667d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4801h7
    /* JADX INFO: renamed from: h */
    public final boolean mo24638h() {
        return ((Boolean) f21409g.m24667d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4801h7
    /* JADX INFO: renamed from: i */
    public final boolean mo24639i() {
        return ((Boolean) f21408f.m24667d()).booleanValue();
    }
}
