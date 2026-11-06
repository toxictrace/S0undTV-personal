package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import p239a4.AbstractC3239c;
import p358m4.InterfaceC6646d;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.k2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5241k2 extends AbstractC3239c {
    public C5241k2(Context context, Looper looper, AbstractC3239c.a aVar, AbstractC3239c.b bVar) {
        super(context, looper, 93, aVar, bVar, null);
    }

    @Override // p239a4.AbstractC3239c
    /* JADX INFO: renamed from: E */
    protected final String mo14543E() {
        return "com.google.android.gms.measurement.internal.IMeasurementService";
    }

    @Override // p239a4.AbstractC3239c
    /* JADX INFO: renamed from: F */
    protected final String mo14544F() {
        return "com.google.android.gms.measurement.START";
    }

    @Override // p239a4.AbstractC3239c, p220Y3.C2954a.f
    /* JADX INFO: renamed from: l */
    public final int mo13714l() {
        return 12451000;
    }

    @Override // p239a4.AbstractC3239c
    /* JADX INFO: renamed from: s */
    public final /* synthetic */ IInterface mo14573s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC6646d ? (InterfaceC6646d) iInterfaceQueryLocalInterface : new C5193e2(iBinder);
    }
}
