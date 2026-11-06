package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import p358m4.InterfaceC6627A;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class BinderC4822k1 extends AbstractBinderC4541E0 {

    /* JADX INFO: renamed from: d */
    private final InterfaceC6627A f21447d;

    BinderC4822k1(InterfaceC6627A interfaceC6627A) {
        this.f21447d = interfaceC6627A;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4559G0
    /* JADX INFO: renamed from: e */
    public final int mo23574e() {
        return System.identityHashCode(this.f21447d);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4559G0
    /* JADX INFO: renamed from: k */
    public final void mo23575k(String str, String str2, Bundle bundle, long j8) {
        this.f21447d.mo25163a(str, str2, bundle, j8);
    }
}
