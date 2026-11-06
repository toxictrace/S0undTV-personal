package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.D6 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4538D6 implements InterfaceC4529C6 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC4843m4 f20933a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC4843m4 f20934b;

    static {
        C4789g4 c4789g4M24602b = new C4789g4(AbstractC4744b4.m24391a("com.google.android.gms.measurement")).m24601a().m24602b();
        f20933a = c4789g4M24602b.m24604d("measurement.set_default_event_parameters_propagate_clear.client.dev", true);
        f20934b = c4789g4M24602b.m24604d("measurement.set_default_event_parameters_propagate_clear.service", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4529C6
    /* JADX INFO: renamed from: a */
    public final boolean mo23570a() {
        return ((Boolean) f20933a.m24667d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4529C6
    /* JADX INFO: renamed from: c */
    public final boolean mo23571c() {
        return ((Boolean) f20934b.m24667d()).booleanValue();
    }
}
