package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.E7 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4548E7 implements InterfaceC4539D7 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC4843m4 f20950a;

    static {
        C4789g4 c4789g4M24602b = new C4789g4(AbstractC4744b4.m24391a("com.google.android.gms.measurement")).m24601a().m24602b();
        f20950a = c4789g4M24602b.m24604d("measurement.tcf.consent_fix", true);
        c4789g4M24602b.m24604d("measurement.tcf.client", true);
        c4789g4M24602b.m24604d("measurement.tcf.empty_pref_fix", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4539D7
    /* JADX INFO: renamed from: a */
    public final boolean mo23582a() {
        return ((Boolean) f20950a.m24667d()).booleanValue();
    }
}
