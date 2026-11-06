package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.D0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4532D0 extends AbstractC4639P implements InterfaceC4559G0 {
    C4532D0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4559G0
    /* JADX INFO: renamed from: e */
    public final int mo23574e() {
        Parcel parcelM23914a = m23914a(2, m23916h());
        int i8 = parcelM23914a.readInt();
        parcelM23914a.recycle();
        return i8;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4559G0
    /* JADX INFO: renamed from: k */
    public final void mo23575k(String str, String str2, Bundle bundle, long j8) {
        Parcel parcelM23916h = m23916h();
        parcelM23916h.writeString(str);
        parcelM23916h.writeString(str2);
        AbstractC4665S.m23985c(parcelM23916h, bundle);
        parcelM23916h.writeLong(j8);
        m23917i(1, parcelM23916h);
    }
}
