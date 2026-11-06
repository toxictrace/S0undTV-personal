package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4928w implements InterfaceC4883r {
    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: b */
    public final String mo24541b() {
        return "undefined";
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: d */
    public final Double mo24542d() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: e */
    public final Iterator mo24543e() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj instanceof C4928w;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: f */
    public final Boolean mo24544f() {
        return Boolean.FALSE;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: m */
    public final InterfaceC4883r mo24546m() {
        return InterfaceC4883r.f21544c;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: o */
    public final InterfaceC4883r mo24548o(String str, C4676T1 c4676t1, List list) {
        throw new IllegalStateException(String.format("Undefined has no function %s", str));
    }
}
