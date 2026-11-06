package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import p292f4.InterfaceC6071a;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4911u0 extends AbstractC4639P implements InterfaceC4929w0 {
    C4911u0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public final void beginAdUnitExposure(String str, long j8) {
        Parcel parcelM23916h = m23916h();
        parcelM23916h.writeString(str);
        parcelM23916h.writeLong(j8);
        m23917i(23, parcelM23916h);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel parcelM23916h = m23916h();
        parcelM23916h.writeString(str);
        parcelM23916h.writeString(str2);
        AbstractC4665S.m23985c(parcelM23916h, bundle);
        m23917i(9, parcelM23916h);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public final void endAdUnitExposure(String str, long j8) {
        Parcel parcelM23916h = m23916h();
        parcelM23916h.writeString(str);
        parcelM23916h.writeLong(j8);
        m23917i(24, parcelM23916h);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public final void generateEventId(InterfaceC4956z0 interfaceC4956z0) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23986d(parcelM23916h, interfaceC4956z0);
        m23917i(22, parcelM23916h);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public final void getCachedAppInstanceId(InterfaceC4956z0 interfaceC4956z0) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23986d(parcelM23916h, interfaceC4956z0);
        m23917i(19, parcelM23916h);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public final void getConditionalUserProperties(String str, String str2, InterfaceC4956z0 interfaceC4956z0) {
        Parcel parcelM23916h = m23916h();
        parcelM23916h.writeString(str);
        parcelM23916h.writeString(str2);
        AbstractC4665S.m23986d(parcelM23916h, interfaceC4956z0);
        m23917i(10, parcelM23916h);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public final void getCurrentScreenClass(InterfaceC4956z0 interfaceC4956z0) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23986d(parcelM23916h, interfaceC4956z0);
        m23917i(17, parcelM23916h);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public final void getCurrentScreenName(InterfaceC4956z0 interfaceC4956z0) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23986d(parcelM23916h, interfaceC4956z0);
        m23917i(16, parcelM23916h);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public final void getGmpAppId(InterfaceC4956z0 interfaceC4956z0) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23986d(parcelM23916h, interfaceC4956z0);
        m23917i(21, parcelM23916h);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public final void getMaxUserProperties(String str, InterfaceC4956z0 interfaceC4956z0) {
        Parcel parcelM23916h = m23916h();
        parcelM23916h.writeString(str);
        AbstractC4665S.m23986d(parcelM23916h, interfaceC4956z0);
        m23917i(6, parcelM23916h);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public final void getUserProperties(String str, String str2, boolean z8, InterfaceC4956z0 interfaceC4956z0) {
        Parcel parcelM23916h = m23916h();
        parcelM23916h.writeString(str);
        parcelM23916h.writeString(str2);
        int i8 = AbstractC4665S.f21158b;
        parcelM23916h.writeInt(z8 ? 1 : 0);
        AbstractC4665S.m23986d(parcelM23916h, interfaceC4956z0);
        m23917i(5, parcelM23916h);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public final void initialize(InterfaceC6071a interfaceC6071a, C4586J0 c4586j0, long j8) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23986d(parcelM23916h, interfaceC6071a);
        AbstractC4665S.m23985c(parcelM23916h, c4586j0);
        parcelM23916h.writeLong(j8);
        m23917i(1, parcelM23916h);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public final void logEvent(String str, String str2, Bundle bundle, boolean z8, boolean z9, long j8) {
        Parcel parcelM23916h = m23916h();
        parcelM23916h.writeString(str);
        parcelM23916h.writeString(str2);
        AbstractC4665S.m23985c(parcelM23916h, bundle);
        parcelM23916h.writeInt(z8 ? 1 : 0);
        parcelM23916h.writeInt(z9 ? 1 : 0);
        parcelM23916h.writeLong(j8);
        m23917i(2, parcelM23916h);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public final void logHealthData(int i8, String str, InterfaceC6071a interfaceC6071a, InterfaceC6071a interfaceC6071a2, InterfaceC6071a interfaceC6071a3) {
        Parcel parcelM23916h = m23916h();
        parcelM23916h.writeInt(5);
        parcelM23916h.writeString(str);
        AbstractC4665S.m23986d(parcelM23916h, interfaceC6071a);
        AbstractC4665S.m23986d(parcelM23916h, interfaceC6071a2);
        AbstractC4665S.m23986d(parcelM23916h, interfaceC6071a3);
        m23917i(33, parcelM23916h);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public final void onActivityCreatedByScionActivityInfo(C4604L0 c4604l0, Bundle bundle, long j8) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23985c(parcelM23916h, c4604l0);
        AbstractC4665S.m23985c(parcelM23916h, bundle);
        parcelM23916h.writeLong(j8);
        m23917i(53, parcelM23916h);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public final void onActivityDestroyedByScionActivityInfo(C4604L0 c4604l0, long j8) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23985c(parcelM23916h, c4604l0);
        parcelM23916h.writeLong(j8);
        m23917i(54, parcelM23916h);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public final void onActivityPausedByScionActivityInfo(C4604L0 c4604l0, long j8) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23985c(parcelM23916h, c4604l0);
        parcelM23916h.writeLong(j8);
        m23917i(55, parcelM23916h);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public final void onActivityResumedByScionActivityInfo(C4604L0 c4604l0, long j8) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23985c(parcelM23916h, c4604l0);
        parcelM23916h.writeLong(j8);
        m23917i(56, parcelM23916h);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public final void onActivitySaveInstanceStateByScionActivityInfo(C4604L0 c4604l0, InterfaceC4956z0 interfaceC4956z0, long j8) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23985c(parcelM23916h, c4604l0);
        AbstractC4665S.m23986d(parcelM23916h, interfaceC4956z0);
        parcelM23916h.writeLong(j8);
        m23917i(57, parcelM23916h);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public final void onActivityStartedByScionActivityInfo(C4604L0 c4604l0, long j8) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23985c(parcelM23916h, c4604l0);
        parcelM23916h.writeLong(j8);
        m23917i(51, parcelM23916h);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public final void onActivityStoppedByScionActivityInfo(C4604L0 c4604l0, long j8) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23985c(parcelM23916h, c4604l0);
        parcelM23916h.writeLong(j8);
        m23917i(52, parcelM23916h);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public final void registerOnMeasurementEventListener(InterfaceC4559G0 interfaceC4559G0) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23986d(parcelM23916h, interfaceC4559G0);
        m23917i(35, parcelM23916h);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public final void retrieveAndUploadBatches(InterfaceC4523C0 interfaceC4523C0) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23986d(parcelM23916h, interfaceC4523C0);
        m23917i(58, parcelM23916h);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public final void setConditionalUserProperty(Bundle bundle, long j8) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23985c(parcelM23916h, bundle);
        parcelM23916h.writeLong(j8);
        m23917i(8, parcelM23916h);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public final void setCurrentScreenByScionActivityInfo(C4604L0 c4604l0, String str, String str2, long j8) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23985c(parcelM23916h, c4604l0);
        parcelM23916h.writeString(str);
        parcelM23916h.writeString(str2);
        parcelM23916h.writeLong(j8);
        m23917i(50, parcelM23916h);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public final void setDataCollectionEnabled(boolean z8) {
        Parcel parcelM23916h = m23916h();
        int i8 = AbstractC4665S.f21158b;
        parcelM23916h.writeInt(z8 ? 1 : 0);
        m23917i(39, parcelM23916h);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public final void setUserId(String str, long j8) {
        Parcel parcelM23916h = m23916h();
        parcelM23916h.writeString(str);
        parcelM23916h.writeLong(j8);
        m23917i(7, parcelM23916h);
    }
}
