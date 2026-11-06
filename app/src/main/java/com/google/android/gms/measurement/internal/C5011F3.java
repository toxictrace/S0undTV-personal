package com.google.android.gms.measurement.internal;

import android.util.Log;
import java.util.Objects;
import p358m4.InterfaceC6654l;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.F3 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5011F3 implements InterfaceC6654l {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C5140X2 f21863a;

    C5011F3(C5019G3 c5019g3, C5140X2 c5140x2) {
        this.f21863a = c5140x2;
        Objects.requireNonNull(c5019g3);
    }

    @Override // p358m4.InterfaceC6654l
    /* JADX INFO: renamed from: a */
    public final boolean mo25254a() {
        return Log.isLoggable(this.f21863a.mo25154a().m25597z(), 3);
    }
}
