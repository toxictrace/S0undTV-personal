package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.J6 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4592J6 implements InterfaceC4583I6 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC4843m4 f21002a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC4843m4 f21003b;

    static {
        C4789g4 c4789g4M24602b = new C4789g4(AbstractC4744b4.m24391a("com.google.android.gms.measurement")).m24601a().m24602b();
        c4789g4M24602b.m24604d("measurement.collection.event_safelist", true);
        f21002a = c4789g4M24602b.m24604d("measurement.service.store_null_safelist", true);
        f21003b = c4789g4M24602b.m24604d("measurement.service.store_safelist", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4583I6
    /* JADX INFO: renamed from: a */
    public final boolean mo23692a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4583I6
    /* JADX INFO: renamed from: b */
    public final boolean mo23693b() {
        return ((Boolean) f21003b.m24667d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4583I6
    /* JADX INFO: renamed from: c */
    public final boolean mo23694c() {
        return ((Boolean) f21002a.m24667d()).booleanValue();
    }
}
