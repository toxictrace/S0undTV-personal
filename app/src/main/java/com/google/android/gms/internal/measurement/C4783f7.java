package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f7 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4783f7 implements InterfaceC4774e7 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC4843m4 f21342a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC4843m4 f21343b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC4843m4 f21344c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC4843m4 f21345d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC4843m4 f21346e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC4843m4 f21347f;

    static {
        C4789g4 c4789g4M24602b = new C4789g4(AbstractC4744b4.m24391a("com.google.android.gms.measurement")).m24601a().m24602b();
        f21342a = c4789g4M24602b.m24604d("measurement.test.boolean_flag", false);
        f21343b = c4789g4M24602b.m24603c("measurement.test.cached_long_flag", -1L);
        f21344c = c4789g4M24602b.m24605e("measurement.test.double_flag", -3.0d);
        f21345d = c4789g4M24602b.m24603c("measurement.test.int_flag", -2L);
        f21346e = c4789g4M24602b.m24603c("measurement.test.long_flag", -1L);
        f21347f = c4789g4M24602b.m24606f("measurement.test.string_flag", "---");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4774e7
    /* JADX INFO: renamed from: a */
    public final boolean mo24530a() {
        return ((Boolean) f21342a.m24667d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4774e7
    /* JADX INFO: renamed from: b */
    public final double mo24531b() {
        return ((Double) f21344c.m24667d()).doubleValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4774e7
    /* JADX INFO: renamed from: c */
    public final long mo24532c() {
        return ((Long) f21343b.m24667d()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4774e7
    /* JADX INFO: renamed from: d */
    public final long mo24533d() {
        return ((Long) f21345d.m24667d()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4774e7
    /* JADX INFO: renamed from: e */
    public final String mo24534e() {
        return (String) f21347f.m24667d();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4774e7
    /* JADX INFO: renamed from: f */
    public final long mo24535f() {
        return ((Long) f21346e.m24667d()).longValue();
    }
}
