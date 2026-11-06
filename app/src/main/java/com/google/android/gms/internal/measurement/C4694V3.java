package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.V3 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4694V3 extends ContentObserver {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C4694V3(C4710X3 c4710x3, Handler handler) {
        super(null);
        Objects.requireNonNull(c4710x3);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z8) {
        AbstractC4843m4.m24666c();
    }
}
