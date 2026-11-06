package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.M3 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4616M3 extends ContentObserver {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C4652Q3 f21029a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C4616M3(C4652Q3 c4652q3, Handler handler) {
        super(null);
        Objects.requireNonNull(c4652q3);
        this.f21029a = c4652q3;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z8) {
        this.f21029a.m23948d();
    }
}
