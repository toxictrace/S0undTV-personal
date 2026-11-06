package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4938x0 extends AbstractC4639P implements InterfaceC4956z0 {
    C4938x0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4956z0
    /* JADX INFO: renamed from: M */
    public final void mo24848M(Bundle bundle) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23985c(parcelM23916h, bundle);
        m23917i(1, parcelM23916h);
    }
}
