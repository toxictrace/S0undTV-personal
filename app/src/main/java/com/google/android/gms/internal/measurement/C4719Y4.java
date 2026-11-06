package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.Y4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4719Y4 implements InterfaceC4961z5 {

    /* JADX INFO: renamed from: a */
    private static final C4719Y4 f21270a = new C4719Y4();

    private C4719Y4() {
    }

    /* JADX INFO: renamed from: c */
    public static C4719Y4 m24178c() {
        return f21270a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4961z5
    /* JADX INFO: renamed from: a */
    public final boolean mo24179a(Class cls) {
        return AbstractC4745b5.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4961z5
    /* JADX INFO: renamed from: b */
    public final InterfaceC4952y5 mo24180b(Class cls) {
        if (!AbstractC4745b5.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (InterfaceC4952y5) AbstractC4745b5.m24397t(cls.asSubclass(AbstractC4745b5.class)).mo23509E(3, null, null);
        } catch (Exception e9) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e9);
        }
    }
}
