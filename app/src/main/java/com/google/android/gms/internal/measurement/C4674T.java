package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.T */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4674T extends AbstractC4639P implements InterfaceC4690V {
    C4674T(IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4690V
    /* JADX INFO: renamed from: w */
    public final Bundle mo23995w(Bundle bundle) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23985c(parcelM23916h, bundle);
        Parcel parcelM23914a = m23914a(1, parcelM23916h);
        Bundle bundle2 = (Bundle) AbstractC4665S.m23984b(parcelM23914a, Bundle.CREATOR);
        parcelM23914a.recycle();
        return bundle2;
    }
}
