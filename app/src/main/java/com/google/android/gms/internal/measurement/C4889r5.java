package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4889r5 implements InterfaceC4961z5 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4961z5[] f21556a;

    C4889r5(InterfaceC4961z5... interfaceC4961z5Arr) {
        this.f21556a = interfaceC4961z5Arr;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4961z5
    /* JADX INFO: renamed from: a */
    public final boolean mo24179a(Class cls) {
        for (int i8 = 0; i8 < 2; i8++) {
            if (this.f21556a[i8].mo24179a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4961z5
    /* JADX INFO: renamed from: b */
    public final InterfaceC4952y5 mo24180b(Class cls) {
        for (int i8 = 0; i8 < 2; i8++) {
            InterfaceC4961z5 interfaceC4961z5 = this.f21556a[i8];
            if (interfaceC4961z5.mo24179a(cls)) {
                return interfaceC4961z5.mo24180b(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
