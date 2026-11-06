package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC4559G0;
import java.util.Objects;
import p358m4.InterfaceC6668z;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.j6 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5237j6 implements InterfaceC6668z {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4559G0 f22499a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ AppMeasurementDynamiteService f22500b;

    C5237j6(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC4559G0 interfaceC4559G0) {
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f22500b = appMeasurementDynamiteService;
        this.f22499a = interfaceC4559G0;
    }

    @Override // p358m4.InterfaceC6668z
    /* JADX INFO: renamed from: a */
    public final void mo25517a(String str, String str2, Bundle bundle, long j8) {
        try {
            this.f22499a.mo23575k(str, str2, bundle, j8);
        } catch (RemoteException e9) {
            C5140X2 c5140x2 = this.f22500b.f21731d;
            if (c5140x2 != null) {
                c5140x2.mo25154a().m25590r().m25571b("Event interceptor threw exception", e9);
            }
        }
    }
}
