package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC4559G0;
import java.util.Objects;
import p358m4.InterfaceC6627A;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.A6 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4974A6 implements InterfaceC6627A {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4559G0 f21729a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ AppMeasurementDynamiteService f21730b;

    C4974A6(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC4559G0 interfaceC4559G0) {
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f21730b = appMeasurementDynamiteService;
        this.f21729a = interfaceC4559G0;
    }

    @Override // p358m4.InterfaceC6627A
    /* JADX INFO: renamed from: a */
    public final void mo25163a(String str, String str2, Bundle bundle, long j8) {
        try {
            this.f21729a.mo23575k(str, str2, bundle, j8);
        } catch (RemoteException e9) {
            C5140X2 c5140x2 = this.f21730b.f21731d;
            if (c5140x2 != null) {
                c5140x2.mo25154a().m25590r().m25571b("Event listener threw exception", e9);
            }
        }
    }
}
